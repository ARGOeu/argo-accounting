package org.accounting.system.endpoints;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.quarkus.smallrye.openapi.runtime.OpenApiDocumentService;
import io.smallrye.openapi.runtime.io.Format;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.openapi.annotations.Operation;

import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.fasterxml.jackson.dataformat.yaml.YAMLGenerator;

@Path("/")
public class PublicOpenApiResource {

    private static final ObjectMapper YAML = new ObjectMapper(
            new YAMLFactory()
                    .disable(YAMLGenerator.Feature.WRITE_DOC_START_MARKER)
                    .enable(YAMLGenerator.Feature.MINIMIZE_QUOTES));


    private static final Set<String> HTTP_METHODS =
            Set.of("get", "put", "post", "delete", "options", "head", "patch", "trace");

    @Inject
    OpenApiDocumentService documentService;

    @Inject
    ObjectMapper mapper;

    @ConfigProperty(name = "quarkus.rest.path", defaultValue = "/")
    String restPath;

    @ConfigProperty(name = "openapi.client.title", defaultValue = "Public API")
    String publicTitle;

    @ConfigProperty(name = "openapi.client.description")
    Optional<String> clientDescription;

    @ConfigProperty(name = "openapi.client.exclude-tags")
    Optional<List<String>> excludeTags;

    @ConfigProperty(name = "openapi.client.exclude-endpoints")
    Optional<List<String>> excludeEndpoints;


    @GET
    @Path("/open-api-client")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(hidden = true)
    public ObjectNode get() throws IOException {
        return buildPublicDocument();
    }

    @GET
    @Path("/open-api-client.yaml")
    @Produces("application/yaml")
    @Operation(hidden = true)
    public Response downloadYaml() throws IOException {
        String yaml = YAML.writeValueAsString(buildPublicDocument());
        return Response.ok(yaml)
                .header("Content-Disposition",
                        "attachment; filename=\"accounting-system-client-openapi.yaml\"")
                .build();
    }

    private ObjectNode buildPublicDocument() throws IOException {
        ObjectNode root = (ObjectNode) mapper.readTree(documentService.getDocument(Format.JSON));

        Set<String> tagsToRemove = new HashSet<>(excludeTags.orElse(List.of()));
        Set<String> usedTags = new HashSet<>();

        filterPaths(root, tagsToRemove, usedTags);
        filterTags(root, usedTags);
        updateInfo(root);

        return root;
    }


    private void filterPaths(ObjectNode root, Set<String> tagsToRemove, Set<String> usedTags) {
        JsonNode pathsNode = root.get("paths");
        if (!(pathsNode instanceof ObjectNode paths)) {
            return;
        }

        Iterator<Map.Entry<String, JsonNode>> pathIt = paths.fields();
        while (pathIt.hasNext()) {
            Map.Entry<String, JsonNode> pathEntry = pathIt.next();
            String path = stripRestPath(pathEntry.getKey());
            ObjectNode pathItem = (ObjectNode) pathEntry.getValue();

            Iterator<Map.Entry<String, JsonNode>> opIt = pathItem.fields();
            while (opIt.hasNext()) {
                Map.Entry<String, JsonNode> opEntry = opIt.next();
                String method = opEntry.getKey();
                if (!HTTP_METHODS.contains(method)) {
                    continue; // parameters, summary, servers κ.λπ.
                }

                JsonNode op = opEntry.getValue();
                if (shouldRemove(op, method, path, tagsToRemove)) {
                    opIt.remove();
                } else {
                    op.path("tags").forEach(t -> usedTags.add(t.asText()));
                }
            }

            boolean hasOperations = pathItem.properties().stream()
                    .anyMatch(e -> HTTP_METHODS.contains(e.getKey()));
            if (!hasOperations) {
                pathIt.remove();
            }
        }
    }

    private boolean shouldRemove(JsonNode op, String method, String path, Set<String> tagsToRemove) {
        return hasExcludedTag(op, tagsToRemove)
                || isExcludedEndpoint(method, path);
    }

    private void filterTags(ObjectNode root, Set<String> usedTags) {
        if (root.get("tags") instanceof ArrayNode tagArray) {
            Iterator<JsonNode> tagIt = tagArray.iterator();
            while (tagIt.hasNext()) {
                if (!usedTags.contains(tagIt.next().path("name").asText())) {
                    tagIt.remove();
                }
            }
        }
    }

    private void updateInfo(ObjectNode root) {
        ObjectNode info = root.with("info");
        info.put("title", publicTitle);
        clientDescription.ifPresent(d -> info.put("description", d));
    }

    private boolean hasExcludedTag(JsonNode op, Set<String> tagsToRemove) {
        for (JsonNode t : op.path("tags")) {
            if (tagsToRemove.contains(t.asText())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Rules:
     * "DELETE /x" -> only this method,
     * "/x"        -> all path methods,
     * "/x/*"      -> starts with /x/
     */
    private boolean isExcludedEndpoint(String method, String path) {
        for (String rule : excludeEndpoints.orElse(List.of())) {
            String r = rule.trim();
            String ruleMethod = null;

            int space = r.indexOf(' ');
            if (space > 0) {
                ruleMethod = r.substring(0, space).toLowerCase();
                r = r.substring(space + 1).trim();
            }
            if (ruleMethod != null && !ruleMethod.equals(method)) {
                continue;
            }

            boolean match = r.endsWith("/*")
                    ? path.startsWith(r.substring(0, r.length() - 1))
                    : path.equals(r);
            if (match) {
                return true;
            }
        }
        return false;
    }

    /** "/accounting-system/v1/x" -> "/v1/x" */
    private String stripRestPath(String path) {
        String prefix = restPath.endsWith("/") ? restPath.substring(0, restPath.length() - 1) : restPath;
        return !prefix.isEmpty() && path.startsWith(prefix + "/") ? path.substring(prefix.length()) : path;
    }
}