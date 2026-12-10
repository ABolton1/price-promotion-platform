# Design decisions

## Step 0 - Setup
- **Java 21 (LTS):** long-term support release, widely used in enterprise Java teams.
- **Maven over Gradle:** most common build tool in the enterprise roles I'm targeting; declarative pom.xml is easy to read.
- **Spring Boot 4:** current major version.
- **Single repo:** service, event simulator, Docker Compose, Terraform and CI live together so the whole system is reviewable in one place.
