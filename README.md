# CalculatorProject — Jenkins + Maven

A small Java Maven calculator project for the Jenkins Freestyle job.

## Run locally
From this folder, run:

    mvn clean install

JUnit XML reports are generated in `target/surefire-reports/`.

## Jenkins settings
- SCM: Git; branch: `*/main`
- Poll SCM: `H/5 * * * *`
- Build step: Invoke top-level Maven targets; goals: `clean install`
- Post-build action: Publish JUnit test result report
- Report pattern: `**/target/surefire-reports/*.xml`

Selenium Java is included as a test dependency for extending this project with browser automation. The included five JUnit tests do not require a browser, allowing the Jenkins Maven build to run without browser-driver setup.
