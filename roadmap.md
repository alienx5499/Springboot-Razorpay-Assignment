# Roadmap (11 checkpoints)

Timeboxed plan (start 3:15, submit 4:45)  
- 3:15–3:20: Prep check (checkpoint 1 already done)  
- 3:20–3:35: Checkpoint 2 (config & error baseline) → Commit A  
- 3:35–3:50: Checkpoint 3 (domain models) → Commit B (with #4 if small)  
- 3:50–4:05: Checkpoint 4 (repositories) → Commit B (or C if large)  
- 4:05–4:20: Checkpoint 5 (DTOs + mappers) → Commit C  
- 4:20–4:35: Checkpoint 6 (product flow) → Commit D  
- 4:35–4:45: Checkpoint 7 (cart flow) → Commit E (order/payment follow next session)

- [x] 1) Project shell & naming  
  - Implement: Generate Spring Boot skeleton (Java 17) with base package `com.razorassign.core`, set dependency manager, `.gitignore`, README stub.  
  - Files/dirs: `pom.xml` (or `build.gradle`), `src/main/java/com/razorassign/core/Application.java`, `src/main/resources/application.yml`, `.gitignore`, `README.md`.

- [x] 2) Config & error baseline  
  - Implement: Env placeholders (Mongo URI, ports), logging pattern, global exception advice, error payload DTO.  
  - Files/dirs: `src/main/resources/application.yml`, `.../config/*`, `.../error/ApiProblem.java`, `.../error/GlobalErrorAdvice.java`.

- [ ] 3) Domain models (original names)  
  - Implement: `ShopUser`, `ShelfProduct`, `CartEntry`, `PurchaseOrder`, `PurchaseLine`, `PaymentRecord`; enums for order/payment status; base audit fields.  
  - Files/dirs: `src/main/java/com/razorassign/core/model/*`, `.../model/enums/*`.

- [ ] 4) Repository layer  
  - Implement: Spring Data Mongo repositories with targeted finders (cart by user, orders by user, payment by order).  
  - Files/dirs: `src/main/java/com/razorassign/core/repository/*`.

- [ ] 5) DTOs + validation + mappers  
  - Implement: Requests/responses (`NewProductInput`, `CartItemInput`, `OrderCreateInput`, `PaymentStartInput`, `WebhookSignalInput`), validation annotations, lightweight mappers.  
  - Files/dirs: `src/main/java/com/razorassign/core/dto/*`, `.../mapper/*`.

- [ ] 6) Product flow  
  - Implement: Product service/controller for create/list, stock guard helper, validation responses.  
  - Files/dirs: `src/main/java/com/razorassign/core/service/ProductFlowService.java`, `.../controller/ProductEntryController.java`.

- [ ] 7) Cart flow  
  - Implement: Cart service/controller to add/view/clear per user, quantity merge logic, product existence checks.  
  - Files/dirs: `src/main/java/com/razorassign/core/service/CartFlowService.java`, `.../controller/CartEntryController.java`.

- [ ] 8) Order creation flow  
  - Implement: Order service/controller to convert cart to order, total calculation, stock decrement, cart clear, return lines.  
  - Files/dirs: `src/main/java/com/razorassign/core/service/OrderAssemblyService.java`, `.../controller/OrderTrackController.java`.

- [ ] 9) Payment initiation (mock gateway)  
  - Implement: Payment orchestrator + controller to start payment, create PENDING record, call mock gateway client stub, store gateway refs.  
  - Files/dirs: `src/main/java/com/razorassign/core/service/PaymentOrchestrator.java`, `.../controller/PaymentStartController.java`, `.../client/MockGatewayClient.java`.

- [ ] 10) Webhook handling & status sync  
  - Implement: Webhook controller to process mock callback, placeholder signature check, idempotent payment/order status update.  
  - Files/dirs: `src/main/java/com/razorassign/core/controller/WebhookSignalController.java`, `.../service/PaymentSyncService.java`.

- [ ] 11) Testing assets & polish  
  - Implement: Postman collection with env vars, sample product seed JSON, README usage/testing notes, formatting tidy.  
  - Files/dirs: `postman/razorassign-collection.json`, `postman/env/local.postman_environment.json`, `sample-data/products.json`, `README.md` updates.
