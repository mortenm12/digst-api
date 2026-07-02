# digst-api

Java client library for the [Digital Post API](https://test.digitalpost.dk/api/swagger-ui/index.html)
(digitaliseringsstyrelsen), built with Gradle and JDK 21, publishable to GitHub Packages.

All ~140 operations across the 98 paths of the API (Mailboxes, Messages, Documents, Files,
Folders, Accesses, Contacts, Identities, Privileges, Organisations, MeMos, Receipts, Events,
OAuth, and more) are generated at build time from the vendored OpenAPI spec in
`lib/src/main/openapi/digital-post-api.json`, using the
[OpenAPI Generator Gradle plugin](https://github.com/OpenAPITools/openapi-generator) (`java`
generator, `native` library — JDK's own `java.net.http.HttpClient`, Jackson for JSON). See
`DigstApiClient` for a single configured entry point that hands out one typed `*Api` instance
per resource.

It also depends on [mortenm12/memo](https://github.com/mortenm12/memo) (`dk.tinker:memo`),
which is also published to GitHub Packages and models the same specification's MeMo document
format — use it when building message content for `sendMemo`/`sendMemoBulk`.

## Usage

```java
DigstApiClient api = DigstApiClient.create() // defaults to the test environment
        .withBearerToken(myOidcAccessToken);

Mailbox mailbox = api.mailboxes().fetchMailbox(mailboxId);
api.messages().createMessage(mailboxId, new MessageCommand()/* ... */);
```

Pass a custom base URI to `DigstApiClient.create(String)` to target the production
environment instead of `test.digitalpost.dk`.

## Requirements

- JDK 21
- A GitHub personal access token with `read:packages` scope (and `write:packages`
  to publish), since both consuming `dk.tinker:memo` and publishing `dk.tinker:digst-api`
  go through the GitHub Packages Maven registry, which requires authentication even
  for public repositories.

## Building locally

Provide credentials either as environment variables:

```bash
export GITHUB_ACTOR=<your-github-username>
export GITHUB_TOKEN=<your-personal-access-token>
```

or in `~/.gradle/gradle.properties`:

```properties
gpr.user=<your-github-username>
gpr.key=<your-personal-access-token>
```

Then build:

```bash
./gradlew :lib:build
```

## Publishing

Pushes to `main` and tags matching `v*` are built and published to GitHub
Packages automatically by `.github/workflows/publish.yml`. To publish
manually:

```bash
./gradlew :lib:publish
```

## Note on the memo dependency

`dk.tinker:memo:1.0.1` has not been published to GitHub Packages yet (the
[memo](https://github.com/mortenm12/memo) repository has no releases or
packages at the time of writing). The dependency is declared and ready to
use, but `./gradlew build` will fail to resolve it until memo is published.

## Regenerating the client

The generated sources live in `build/generated/openapi` and are not committed. To pick up
a newer version of the Digital Post API, replace `lib/src/main/openapi/digital-post-api.json`
with the updated spec and rebuild — `compileJava` depends on the `openApiGenerate` task, so
this happens automatically. Note that the vendored spec has two small hand-applied fixes on
top of what `test.digitalpost.dk` serves, both needed for the generator to produce compilable
code:

- The six `/oauth/*` endpoints tagged `Authorization Server` all share the operationId
  `null-authorization-server` in the upstream spec (Spring Authorization Server's default
  endpoints don't get distinct ids); these were given unique operationIds
  (`getToken`, `authorize`, `revokeToken`, `getOpenidConfiguration`, `getUserinfo`, `logout`).
- `POST /oauth/check_session`'s `application/json` body was `type: string, format: uuid`,
  which the `native` library's request-body handling can't compile for JSON bodies (it emits
  `BodyPublishers.ofString(uuid)`); the `format: uuid` was dropped so the parameter is a plain
  `String`.
