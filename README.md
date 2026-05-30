# DHDA

DHDA (Deep Habits, Directed Action) is now scaffolded as a **small Kotlin Multiplatform mobile app** (Android + iOS compatible) with a simple todo-list flow.

## Current app features

- Add a task
- Mark a task as completed
- Delete a task

## Project structure

- `/app/src/commonMain` shared todo logic and Compose UI
- `/app/src/androidMain` Android entry point (`MainActivity`)
- `/app/src/iosMain` iOS entry point (`MainViewController`)
- `/app/src/commonTest` tests for shared todo logic

## Run tests

```bash
gradle :app:allTests
```
