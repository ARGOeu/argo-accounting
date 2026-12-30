package org.accounting.system.templates;

import io.quarkus.qute.Template;
import io.quarkus.vertx.web.Route;
import io.vertx.ext.web.RoutingContext;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.openapi.annotations.Operation;

@ApplicationScoped
public class LandingRoute {

    @Inject
    Template index;

    @ConfigProperty(name = "api.html.oidc.client.url")
    String apiHtmlOidcClientUrl;

    @ConfigProperty(name = "api.html.swagger.documentation")
    String apiHtmlSwaggerDocumentation;

    @ConfigProperty(name = "api.accounting.ams.verification.hash")
    String hash;

    @Route(path = "/", methods = Route.HttpMethod.GET)
    @Operation(hidden = true)
    public void landing(RoutingContext rc) {
        rc
                .response()
                .putHeader("content-type", "text/html")
                .end(index.data("acc_oidc_client_url", apiHtmlOidcClientUrl, "acc_api_documentation", apiHtmlSwaggerDocumentation).render());
    }

    @Route(path = "/ams_verification_hash", methods = Route.HttpMethod.GET)
    @Operation(hidden = true)
    public void amsVerificationHash(RoutingContext rc) {
        rc
                .response()
                .putHeader("content-type", "text/plain")
                .end(hash);
    }
}