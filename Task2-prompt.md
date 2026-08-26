Prompt 1
I have the repository open. Please inspect the existing project structure first and tell me what technology this project uses, how it is currently organized, and which files are relevant to the Package Router Queue task. Don't modify anything yet.

Prompt 2
I need to implement the Package Router Queue coding challenge as a Java Maven project.

Prompt 3
Please create the project from scratch with a clean structure using `src/main/java`, `src/test/java`, `pom.xml`, `README.md`, `prompt.md`, and `.gitignore`.

Prompt 4
The application should accept packages with an `id` and `priority`, process higher-priority packages first, prevent duplicate IDs from being processed or assigned to belts more than once, and safely handle retry/re-enqueue scenarios.

Prompt 5
Please separate the main responsibilities into appropriate classes for the package model, queue/router processing, belt assignment, and throughput metrics. Keep the design simple and use standard Java collections without unnecessary frameworks.

Prompt 6
The application should print each processing step clearly, such as `ENQUEUE`, `DEQUEUE`, and `ASSIGNED BELT`, and the output should be deterministic so that a small scenario can be replayed easily.

Prompt 7
Please handle invalid or missing package data gracefully and make sure duplicate or retry attempts do not incorrectly increase the throughput metrics.

Prompt 8
Add JUnit tests covering normal processing, priority ordering, equal priorities, duplicate IDs, retry scenarios, empty input, invalid input, belt assignment, throughput metrics, and one complete end-to-end scenario.

Prompt 9
Also create a professional README with setup instructions, how to run the application, how to run tests, example input/output, project structure, design decisions, trade-offs, and future improvements.

Prompt 10
Create `prompt.md` in the root directory and add this prompt to it. Create a proper Java/Maven `.gitignore`.

Prompt 11
Before making changes, inspect the workspace so existing unrelated files are not overwritten. After implementation, run `mvn test`, fix any compilation or test failures, and give me a summary of the files created, implementation decisions, test results, and commands needed to run the project.

