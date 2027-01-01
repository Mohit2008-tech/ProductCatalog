---
name: code-checklist
description: Checklist to verify code quality and best practices for this project.
---

# Code Quality Checklist

## Error Handling
- [ ] Entity not found → return `404 Not Found`
- [ ] External service call fails → return `503 Service Unavailable`
- [ ] Any unexpected exception → return `500 Internal Server Error` with a descriptive error message

## Mapping
- [ ] DTO ↔ Entity conversion is implemented in a dedicated mapper class
- [ ] Mapper is reused consistently — no duplicate mapping logic across services/controllers

## Lombok
- [ ] Use `@Getter` / `@Setter` on DTOs and models (no manual getters/setters)
- [ ] Use `@RequiredArgsConstructor` for constructor injection of `final` fields

## Dependency Injection
- [ ] All injected dependencies are `private final`
- [ ] Constructor injection only — no `@Autowired` field injection

## Model
- [ ] All fields in model/entity classes are `private`

## DTO
- [ ] All fields in DTO classes are `private`

## Properties
- [ ] All sensitive configuration (DB password, JWT secret) are read from environment variables
- [ ] There should be a `prod` profile and a `local` profile; default profile is `prod`, `local` is used for local development
- [ ] `ddl-auto` is `update` in local profile and `validate` in prod profile

## Security
- [ ] JWT tokens are signed with a strong secret key (≥32 chars for HS256)
- [ ] Before flagging `SecurityConfig.anyRequest().permitAll()` as an issue, check ALL filters registered in the security chain — authentication/authorization may be enforced in a custom filter (`OncePerRequestFilter`) registered before Spring Security's authorization layer
- [ ] Across all filters in the chain, the following rules must be enforced somewhere: `GET` passes through without auth; non-`GET` without a valid `Bearer` token returns `401`; `DELETE` without `ADMIN` role returns `403`
- [ ] Only flag missing auth as an issue if NO filter in the chain enforces it

## API Design
- [ ] All endpoints return `ResponseEntity` with appropriate HTTP status codes
- [ ] `GET` endpoints are read-only and do not mutate state
- [ ] `POST` returns `201 Created`, `DELETE` returns `204 No Content`
- [ ] `PUT` replaces the whole entity — any missing field is set to `null`
- [ ] `PATCH` updates only the fields provided — missing fields are unchanged

## Validation
- [ ] Request body fields are validated with `@Valid` and Bean Validation annotations (`@NotBlank`, `@NotNull`, etc.)
- [ ] Validation errors return `400 Bad Request` with a meaningful message

## Logging
- [ ] Use `@Slf4j` (Lombok) — no `System.out.println`
- [ ] Log at appropriate levels: `INFO` for key operations, `ERROR` for exceptions with stack trace
