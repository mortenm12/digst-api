# digst-api

Java library, built with Gradle and JDK 21, publishable to GitHub Packages.

It depends on [mortenm12/memo](https://github.com/mortenm12/memo) (`dk.tinker:memo`),
which is also published to GitHub Packages.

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

`dk.tinker:memo:1.0.0` has not been published to GitHub Packages yet (the
[memo](https://github.com/mortenm12/memo) repository has no releases or
packages at the time of writing). The dependency is declared and ready to
use, but `./gradlew build` will fail to resolve it until memo is published.
