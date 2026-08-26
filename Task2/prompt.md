# Project Creation Prompt

I need to implement the following coding challenge as a Java Maven project.

## Task Title: Package Router Queue

Build a clean Java Maven project for a warehouse package router. The router must process a stream of packages containing `id` and `priority`, process higher-priority packages first, deterministically order equal priorities, de-duplicate package IDs including retries, assign each accepted package to a belt exactly once, and keep throughput metrics accurate. Print `ENQUEUE`, `DEQUEUE`, and `ASSIGNED BELT` events. Handle invalid input gracefully, include meaningful unit and edge-case tests, and provide `pom.xml`, `README.md`, `prompt.md`, and `.gitignore`. Use standard Java without Spring Boot or a database unless required by an existing project.

Subsequent prompts used during implementation, debugging, testing, and refinement can be appended below this line.