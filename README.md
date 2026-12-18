<!-- Sonar Marketing hosts these approved brand assets on its Kentico Kontent CDN (assets-eu-01.kc-usercontent.com). Shared URLs are intentional; consult Marketing before replacing them. -->
<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="https://assets-eu-01.kc-usercontent.com/ef593040-b591-0198-9506-ed88b30bc023/a23fc7ba-23f0-489a-829d-ed88c0748521/Sonar_Logo_Dark%20Backgrounds.svg">
    <img src="https://assets-eu-01.kc-usercontent.com/ef593040-b591-0198-9506-ed88b30bc023/82c13eba-d95c-4bb8-8007-7ce77c14e043/Sonar_Logo_Light%20Backgrounds.svg" alt="Sonar logo" width="400">
  </picture>
</p>

[![Build](https://github.com/SonarSource/sonar-go-enterprise/actions/workflows/build.yml/badge.svg?branch=master)](https://github.com/SonarSource/sonar-go-enterprise/actions/workflows/build.yml)
[![Quality Gate Status](https://sonarcloud.io/api/project_badges/measure?project=SonarSource_sonar-go&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=SonarSource_sonar-go)
[![Coverage](https://sonarcloud.io/api/project_badges/measure?project=SonarSource_sonar-go&metric=coverage)](https://sonarcloud.io/summary/new_code?id=SonarSource_sonar-go)

<!-- sonar-marketing:start -->
<!-- Marketing maintains this section. For wording changes, consult the relevant Product Marketing Manager (PMM). Repository CODEOWNERS review accuracy and merge changes. -->

# SonarQube analyzer for Go

This repository contains Sonar's source-available analyzer for Go, used by SonarQube Server, SonarQube Cloud, and SonarQube for IDE. It reports reliability, maintainability, and security issues in Go code and imports coverage and `go vet` or golangci-lint reports.

Learn about [Go analysis with Sonar](https://www.sonarsource.com/knowledge/languages/go/).

<!-- sonar-marketing:end -->

## Developer documentation

This is a developer documentation. If you want to analyze source code in SonarQube read the [analysis of Go documentation](https://docs.sonarqube.org/latest/analysis/languages/go/).

We use the native Go parser to parse the Go language.

## Have questions or feedback?

To provide feedback (request a feature, report a bug, etc.) use the [SonarQube Community Forum](https://community.sonarsource.com/). Please do not forget to specify the language, plugin version, and SonarQube version.

## Building

### Requirements

* Java 21
* For the default build: a running Docker installation with Docker Buildx. On Apple Silicon and other ARM hosts, Docker must be able to run `linux/amd64` containers through emulation
* For a build without Docker: Go 1.27.5 and `golangci-lint` 2.4.0, with the Go tools directory (usually `$(go env GOPATH)/bin`) on `PATH`. The build script installs `go-licenses` during the build

Use the included Gradle wrapper (`./gradlew`); no separate Gradle installation is needed. The [Go converter README](sonar-go-to-slang/README.md) describes the Docker tasks in more detail.

### Setup

To configure build dependencies, run the following command:

```shell
git submodule update --init -- build-logic
```

To always get the latest version of the build logic during git operations, set the following configuration:

```shell
git config submodule.recurse true
```

For more information see [README.md](https://github.com/SonarSource/cloud-native-gradle-modules/blob/master/README.md) of cloud-native-gradle-modules.

For builds requiring a traffic-inspection certificate, see the [Go converter setup](sonar-go-to-slang/README.md#requirements). If you are on Windows, read the [Windows build instructions](sonar-go-to-slang/README.md#building-on-windows).

### Build
Build and run unit tests with Docker:

```shell
./gradlew build
```

Alternatively, run the full build without Docker:

```shell
CI=true ./gradlew build
```

`CI=true` selects the native Go build tasks instead of the Docker tasks; the Go toolchain and linter listed above must be available locally. The native build compiles only the host platform unless `GO_CROSS_COMPILE` is set.

### Fix license packaging issues
During the Gradle build, a license packaging check is executed.
This check can also be triggered manually with `./gradlew validateLicenseFiles`.
It checks if the license files of third party libraries are correctly packaged to the resource folder according to SonarSource standards.
Since sonar-go bundles a go binary, we are also including the licenses of all used go dependencies.

If your build failed, you can fix the license packaging by running:

```shell
./gradlew generateLicenseResources
```

Note that this overwrites your current license files in the `resources/licenses` folder.

#### Known issues
Due to a known bug in Gradle, `--write-verification-metadata` can still ignore some dependencies, especially BOMs.
In this case, one workaround is to remove directory `$GRADLE_USER_HOME/caches/modules-2/metadata-2.x` and then call the Gradle command again.
See [GitHub issue](https://github.com/gradle/gradle/issues/20194#issuecomment-1652095447) for more context.

Using Rancher as the docker container management platform is currently not supported and may lead to issues.

## License headers


License headers are automatically updated by the spotless plugin.

## License

Copyright 2012-2026 SonarSource.

SonarQube analyzers released after November 29, 2024, including patch fixes for prior versions,
are published under the [Sonar Source-Available License Version 1 (SSALv1)](LICENSE.txt).

See individual files for details that specify the license applicable to each file.
Files subject to the SSALv1 will be noted in their headers.
