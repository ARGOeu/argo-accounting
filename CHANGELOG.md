# Changelog

---

All notable changes to this project will be documented in this file.

According to [Keep a Changelog](https://keepachangelog.com/en/1.0.0/) , the
`Unreleased` section serves the following purposes:

- People can see what changes they might expect in upcoming releases.
- At release time, you can move the `Unreleased` section changes into a new
  release version section.

## Types of changes

---

- `Added` for new features.
- `Changed` for changes in existing functionality.
- `Removed` for now removed features.
- `Fixed` for any bug fixes.
- `Security` in case of vulnerabilities.
- `Deprecated` for soon-to-be removed features.

## Unreleased

---

## Unreleased - Added

- [#290](https://github.com/ARGOeu/argo-accounting/pull/290) - ACC-1873 Make
  credit management module optional via Maven profile.
- [#291](https://github.com/ARGOeu/argo-accounting/pull/291) - ACC-1866 Add
  rate-policy endpoint for installation metrics.
- [#292](https://github.com/ARGOeu/argo-accounting/pull/292) - ACC-1867 Get
  Current Rates for an Installation.
- [#293](https://github.com/ARGOeu/argo-accounting/pull/293) - ACC-1868 List
  All Rate Policy Entries for an Installation.
- [#294](https://github.com/ARGOeu/argo-accounting/pull/294) - ACC-1875 PATCH
  Rate for a Single Metric Definition on an Installation.
- [#295](https://github.com/ARGOeu/argo-accounting/pull/295) - ACC-1869 Credit
  Usage Report Across Installations for a Time Range.
- [#296](https://github.com/ARGOeu/argo-accounting/pull/296) - ACC-1871 Create
  Credit Allocation.
- [#297](https://github.com/ARGOeu/argo-accounting/pull/297) - ACC-1872 Get
  Current and Historical Allocations.
- [#298](https://github.com/ARGOeu/argo-accounting/pull/298) - ACC-1864 Generate
  Credits Balance Report.
- [#298](https://github.com/ARGOeu/argo-accounting/pull/298) - ACC-1874 Runtime
  Per-Project Enablement of Credit Management.
- [#307](https://github.com/ARGOeu/argo-accounting/pull/307) - ACC-1886 Rework
  balance endpoint to point-in-time, policy-anchored semantics.
- [#312](https://github.com/ARGOeu/argo-accounting/pull/312) - ACC-425 Separate
  client and system administrator endpoints in OpenAPI / Swagger UI.


## 1.8.1 - 2025-12-09

---

## 1.8.1 - Fixed

- Fix UI issues.

## 1.8.0 - 2025-12-02

---

## 1.8.0 - Removed

- [#233](https://github.com/ARGOeu/argo-accounting/pull/233) - ACC-370 Remove
  data concerning permissions in reports.

## 1.8.0 - Added

- [#234](https://github.com/ARGOeu/argo-accounting/pull/234) - ACC-373 Add
  "group by" feature in reports.
- [#235](https://github.com/ARGOeu/argo-accounting/pull/235) - ACC-375 When
  creating an installation, id should be overwritten.
- [#240](https://github.com/ARGOeu/argo-accounting/pull/240) - ACC-365
  Implement Code (ACC Agent) to Process Events and Translate to ACC Calls.
- [#242](https://github.com/ARGOeu/argo-accounting/pull/242) - ACC-227
  Implement the changes mentioned in the previous task.
- [#243](https://github.com/ARGOeu/argo-accounting/pull/243) - ACC-386
  Auto-CUD keycloak groups based on ACC actions.
- [#245](https://github.com/ARGOeu/argo-accounting/pull/245) - ACC-389
  Add a total aggregation to the provider representative report.
- [#248](https://github.com/ARGOeu/argo-accounting/pull/248) - ACC-397
  Add external id to the provider entity.
- [#250](https://github.com/ARGOeu/argo-accounting/pull/250) - ACC-402
  Add Namespace and Parent Group Attributes to Default OIDC and newcomers OIDCs.
- [#251](https://github.com/ARGOeu/argo-accounting/pull/251) - ACC-405
  Limit Auto-CUD groups to default OIDC.
- [#253](https://github.com/ARGOeu/argo-accounting/pull/253) - ACC-406
  Restrict Accounting System Admin Entitlement to Default OIDC.
- [#257](https://github.com/ARGOeu/argo-accounting/pull/257) - ACC-407
  Upgrade to Quarkus 3.27.0.
- [#258](https://github.com/ARGOeu/argo-accounting/pull/258) - ACC-408
  Database-Driven Entitlements in Accounting Interface.
- [#260](https://github.com/ARGOeu/argo-accounting/pull/260) - ACC-411
  Implement API endpoint to return all entitlements of a user.
- [#261](https://github.com/ARGOeu/argo-accounting/pull/261) - ACC-409
  Add API endpoints for aggregated reporting at group and user level.
- [#262](https://github.com/ARGOeu/argo-accounting/pull/262) - ACC-265
  Add Support for Capacity management.

## 1.8.0 - Fixed

- [#244](https://github.com/ARGOeu/argo-accounting/pull/244) - ACC-396
  External_id attribute is null.
- [#249](https://github.com/ARGOeu/argo-accounting/pull/249) - ACC-404
  Include the Provider's external_id in the hierarchical structure.

## 1.7.0 - 2025-07-25

---

## 1.7.0 - Added

- [#219](https://github.com/ARGOeu/argo-accounting/pull/219) - ACC-345 Sys Admin 
  should be able to manage all projects.
- [#221](https://github.com/ARGOeu/argo-accounting/pull/221) - ACC-355 Implement multitenancy 
  via supporting different OIDC providers.
- [#223](https://github.com/ARGOeu/argo-accounting/pull/223) - ACC-360 Installation
  Report.
- [#224](https://github.com/ARGOeu/argo-accounting/pull/224) - ACC-361 Provider
  Report.
- [#225](https://github.com/ARGOeu/argo-accounting/pull/225) - ACC-362 Project
  Report.
- [#226](https://github.com/ARGOeu/argo-accounting/pull/226) - ACC-369 Aggregated 
  Provider report.
- [#227](https://github.com/ARGOeu/argo-accounting/pull/227) - ACC-366 Add issuer 
  in the client's id.

## 1.6.1 - 2025-03-21

---

### 1.6.1 - Added

- [#211](https://github.com/ARGOeu/argo-accounting/pull/211) - ACC-319 Create 
  an admin-only endpoint to update user information.
- [#213](https://github.com/ARGOeu/argo-accounting/pull/213) - ACC-322 Fix Project 
  and Provider not to accept full stop in id when are generated.


## 1.6.0 - 2025-03-13

---

### 1.6.0 - Added

- [#190](https://github.com/ARGOeu/argo-accounting/pull/190) - ACC-256 Add
  start/end field in metrics retrieval API calls for user and group ids.
- [#192](https://github.com/ARGOeu/argo-accounting/pull/192) - ACC-250
  Additional Information for the Clients.
- [#197](https://github.com/ARGOeu/argo-accounting/pull/197) - ACC-287 Add
  version in API.
- [#200](https://github.com/ARGOeu/argo-accounting/pull/200) - ACC-245 Make
  field unit_of_access OPTIONAL.
- [#202](https://github.com/ARGOeu/argo-accounting/pull/202) - ACC-297 Add API
  call to delete a project.
- [#203](https://github.com/ARGOeu/argo-accounting/pull/203) - ACC-299 Add API
  call to delete a resource.
- [#206](https://github.com/ARGOeu/argo-accounting/pull/206) - ACC-317 API 
  to fetch Document Counts by Time Period in MongoDB.
- 
### 1.6.0 - Changed

- [#191](https://github.com/ARGOeu/argo-accounting/pull/191) - ACC-252
  Registered clients should not be visible to everyone.

### 1.6.0 - Fixed

- [#193](https://github.com/ARGOeu/argo-accounting/pull/193) - ACC-274 Update
  Group ID Path Name to Resolve Conflict with User ID Path.
- [#194](https://github.com/ARGOeu/argo-accounting/pull/194) - ACC-275 Fix
  Search of Metrics by Start or End Date.
- [#195](https://github.com/ARGOeu/argo-accounting/pull/195) - ACC-286 Project
  entry "lost" when updated.

## 1.5.1 - 2024-07-24

---

### 1.5.1 - Added

- [#187](https://github.com/ARGOeu/argo-accounting/pull/187) - ACC-248 Extract
  'sub' or 'client-id' from Token Introspection.

## 1.5.0 - 2024-07-15

---

### 1.5.0 - Added

- [#184](https://github.com/ARGOeu/argo-accounting/pull/184) - ACC-243 Add
  support for service account AAI.

## 1.4.0 - 2024-07-08

---

### 1.4.0 - Added

- [#178](https://github.com/ARGOeu/argo-accounting/pull/178) - ACC-237 Add API
  call to modify Project.
- [#179](https://github.com/ARGOeu/argo-accounting/pull/179) - ACC-239 Create a
  new API call that returns all metrics under a specific group id.
- [#180](https://github.com/ARGOeu/argo-accounting/pull/180) - ACC-242 New API
  call that returns all metrics under a specific user id.

## 1.3.0 - 2024-05-11

---

### 1.3.0 - Added

- [#173](https://github.com/ARGOeu/argo-accounting/pull/173) - ACC-228 Adapt
  Metric schema to add support for Groups and Users.
- [#174](https://github.com/ARGOeu/argo-accounting/pull/174) - ACC-235 Create
  New Endpoint for Project Creation.

## 1.2.1 - 2024-05-22

---

### 1.2.1 - Changed

- [#169](https://github.com/ARGOeu/argo-accounting/pull/169) - EOSC Resource Not
  Supported.

## 1.2.0 - 2024-05-10

---

### 1.2.0 - Added

- [#164](https://github.com/ARGOeu/argo-accounting/pull/164) - Upgrade quarkus
  version to 3.6.0.

## 1.1.0 - 2023-05-10

---

### 1.1.0 - Added

- [#153](https://github.com/ARGOeu/argo-accounting/pull/153) - Add Resource
  field in Metric entity.
- [#152](https://github.com/ARGOeu/argo-accounting/pull/152) - Add support for
  Resource.
- [#143](https://github.com/ARGOeu/argo-accounting/pull/143) - Add CITATION.cff,
  CODE_OF_CODUCT.md, CONTRIBUTING.md files.
- [#142](https://github.com/ARGOeu/argo-accounting/pull/142) - Enhance Metric
  Response.
- [#141](https://github.com/ARGOeu/argo-accounting/pull/141) - Accounting
  Service health checks.
- [#138](https://github.com/ARGOeu/argo-accounting/pull/138) - Docusaurus
  Guideline for managing Metric Definitions via UI.

### 1.1.0 - Changed

- [#139](https://github.com/ARGOeu/argo-accounting/pull/139) - Use another
  endpoint for retrieving the EOSC Providers.

### 1.1.0 - Removed

- [#144](https://github.com/ARGOeu/argo-accounting/pull/144) - Remove redundant
  endpoints.

## 1.0.0 - 2023-01-31

---

### 1.0.0 - Added

- [#2](https://github.com/ARGOeu/argo-accounting/pull/2) - Support of Metric
  Definitions.
- [#10](https://github.com/ARGOeu/argo-accounting/pull/10) - Support of Metrics.
- [#38](https://github.com/ARGOeu/argo-accounting/pull/38) - Support of
  Projects.
- [#39](https://github.com/ARGOeu/argo-accounting/pull/39) - Support of
  Providers.
- [#43](https://github.com/ARGOeu/argo-accounting/pull/43) - Support of
  Installations.
- [#52](https://github.com/ARGOeu/argo-accounting/pull/52) - Authentication in
  Accounting Service.
- [#57](https://github.com/ARGOeu/argo-accounting/pull/57) - Authorization in
  Accounting Service.
- [#96](https://github.com/ARGOeu/argo-accounting/pull/96) - Support Search on
  Metrics.
- [#123](https://github.com/ARGOeu/argo-accounting/pull/123) - Client's general
  permissions.
- [#129](https://github.com/ARGOeu/argo-accounting/pull/129) - Docusaurus
  Guideline of Setting up a Project.
- [#131](https://github.com/ARGOeu/argo-accounting/pull/131) - Add value's unit
  type info in Metric.
- [#132](https://github.com/ARGOeu/argo-accounting/pull/132) - Manage Unit Types
  through Accounting Service API.
- [#133](https://github.com/ARGOeu/argo-accounting/pull/133) - Manage Metric
  Types through Accounting Service API.

### 1.0.0 - Changed

- [#118](https://github.com/ARGOeu/argo-accounting/pull/118) - Change
  Infrastructure in Installation to optional.

### 1.0.0 - Deprecated

- [#132](https://github.com/ARGOeu/argo-accounting/pull/132) &
  [#133](https://github.com/ARGOeu/argo-accounting/pull/133) - The "unit-types"
  and "metric-types" actions, which belong to the Metric Definition endpoint,
  have been deprecated.
