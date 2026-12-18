# Smart Project Planner – Patrade

Eksamensprojekt på 2. semester af datamatikeruddannelsen på Erhvervsakademi København.

## Om projektet

Smart Project Planner er en webapplikation, som hjælper Patrades udviklingsteams med at planlægge projekter, estimere tid og fordele opgaver mellem medarbejdere.

## Funktioner

- Oprette, se, rette og slette projekter
- Oprette delprojekter, opgaver og delopgaver
- Estimere timer og se samlet og dagligt timebehov
- Give opgaver til medarbejdere og se deres arbejdsbelastning
- Dashboard med projektstatus, deadlines og overbelastede medarbejdere

## Teknologier

- Java 17 og Spring Boot (version 4.2.0 i `pom.xml`)
- Spring MVC, Thymeleaf, HTML og CSS
- MySQL, JDBC og JdbcTemplate
- Maven, Git og GitHub

## Sådan kører du projektet lokalt

1. Klon repositoryet med `git clone https://github.com/aishaabdelkarim67-lgtm/SmartProjectPlannerToPatrade.git` og gå ind i mappen med `cd SmartProjectPlannerToPatrade`.
2. Åbn projektet i IntelliJ som et Maven-projekt. Du skal have Java 17.
3. Start MySQL og opret databasen `smartprojectplannerr`. Hvis SQL-scriptet ikke ligger i repositoryet, så spørg den i gruppen, der har lavet databasen.
4. Skriv dine egne databaseoplysninger i `src/main/resources/application.properties`. Læg ikke adgangskoden i Git. Brug helst miljøvariabler til brugernavn og adgangskode.
5. Kør `SmartProjectPlannerApplication` i IntelliJ, eller skriv `./mvnw spring-boot:run` i projektmappen. Hvis det ikke virker, så brug `mvn spring-boot:run`, hvis du har Maven installeret.
6. Åbn http://localhost:8080 i browseren.

## Projektets opbygning

- `model`: klasserne med data, fx Project, SubProject og Task
- `controller`: tager imod requests fra browseren
- `service`: beregninger og validering
- `repository`: kommunikerer med MySQL
- `src/main/resources/templates`: Thymeleaf-siderne

## Status

Programmet er lavet til at køre lokalt. Vi nåede ikke at sætte CI/CD og deployment til Azure op.

## Lavet af

Aisha Osman, Bushra Said og Aisha Dirie.

Se [CONTRIBUTING.md](CONTRIBUTING.md) for, hvordan vi arbejder sammen.