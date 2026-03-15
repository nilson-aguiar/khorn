# Project Workflow

## Guiding Principles

1. **The Plan is the Source of Truth:** All work must be tracked in `plan.md`
2. **The Tech Stack is Deliberate:** Changes to the tech stack must be documented in `tech-stack.md` *before* implementation
3. **Test-Driven Development:** Write unit tests before implementing functionality
4. **Targeted Code Coverage:** Aim for >70% code coverage for all modules
5. **User Experience First:** Every decision should prioritize user experience
6. **Non-Interactive & CI-Aware:** Prefer non-interactive commands. Use `CI=true` for watch-mode tools (tests, linters) to ensure single execution.

## Task Workflow

All tasks follow a strict lifecycle:

### Standard Task Workflow

1. **Select Task:** Choose the next available task from `plan.md` in sequential order

2. **Mark In Progress:** Before beginning work, edit `plan.md` and change the task from `[ ]` to `[~]`

3. **Write Failing Tests (Red Phase):**
   - Create a new test file for the feature or bug fix.
   - Write one or more unit tests that clearly define the expected behavior and acceptance criteria for the task.
   - **CRITICAL:** Run the tests and confirm that they fail as expected. This is the "Red" phase of TDD. Do not proceed until you have failing tests.

4. **Implement to Pass Tests (Green Phase):**
   - Write the minimum amount of application code necessary to make the failing tests pass.
   - Run the test suite again and confirm that all tests now pass. This is the "Green" phase.

5. **Refactor (Optional but Recommended):**
   - With the safety of passing tests, refactor the implementation code and the test code to improve clarity, remove duplication, and enhance performance without changing the external behavior.
   - Rerun tests to ensure they still pass after refactoring.

6. **Verify Coverage:** Run coverage reports using the project's chosen tools. For example, in a Kotlin project with Maven:
   ```bash
   mvn jacoco:report
   ```
   Target: >70% coverage for new code.

7. **Document Deviations:** If implementation differs from tech stack:
   - **STOP** implementation
   - Update `tech-stack.md` with new design
   - Add dated note explaining the change
   - Resume implementation

8. **Mark Task as Complete in Plan:**
   - **Step 8.1: Update Plan:** Read `plan.md`, find the line for the completed task, and update its status from `[~]` to `[x]`.
   - **Step 8.2: Write Plan:** Write the updated content back to `plan.md`.

9. **Collect Task Summary:**
   - Draft a detailed summary for the completed task, including the task name, a summary of changes, and a list of all created/modified files. This will be included in the phase's checkpoint commit message.

### Phase Completion Verification and Checkpointing Protocol

**Trigger:** This protocol is executed immediately after all tasks in a phase are completed in `plan.md`.

1.  **Announce Protocol Start:** Inform the user that the phase is complete and the verification and checkpointing protocol has begun.

2.  **Ensure Test Coverage for Phase Changes:**
    -   **Step 2.1: Determine Phase Scope:** Identify the files changed in this phase since the last checkpoint.
    -   **Step 2.2: List Changed Files:** Execute `git diff --name-only <previous_checkpoint_sha> HEAD` (if a previous checkpoint exists).
    -   **Step 2.3: Verify and Create Tests:** For each code file, verify a corresponding test file exists. Create missing tests as needed, following the project's conventions.

3.  **Execute Automated Tests with Proactive Debugging:**
    -   Announce and run the automated test suite (e.g., `mvn test`).
    -   If tests fail, debug and fix (maximum of two attempts before stopping for guidance).

4.  **Propose a Detailed, Actionable Manual Verification Plan:**
    -   Generate a step-by-step plan for manual verification based on the phase's goals.
    -   Present the plan to the user for confirmation.

5.  **Await Explicit User Feedback:**
    -   **PAUSE** and await the user's response. Do not proceed without an explicit yes or confirmation.

6.  **Create Checkpoint Commit (Including Task Summaries):**
    -   Stage all changes.
    -   **Commit Message:** Create a detailed commit message that includes a high-level summary of the phase AND the individual task summaries collected during the phase.
    -   **Format:** `conductor(checkpoint): <Phase Name> - <Short Summary>` followed by the detailed task-by-task breakdowns in the body.
    -   Perform the commit.

7.  **Get and Record Phase Checkpoint SHA:**
    -   **Step 7.1: Get Commit Hash:** Obtain the hash of the *just-created checkpoint commit* (`git log -1 --format="%H"`).
    -   **Step 7.2: Update Plan:** Read `plan.md`, find the heading for the completed phase, and append the first 7 characters of the commit hash in the format `[checkpoint: <sha>]`.
    -   **Step 8.3: Write Plan:** Write the updated content back to `plan.md`.

8. **Commit Plan Update:**
    - **Action:** Stage and commit the modified `plan.md` file.

9.  **Announce Completion:** Inform the user that the phase is complete and the checkpoint has been created.

### Quality Gates

Before marking any task complete, verify:

- [ ] All tests pass
- [ ] Code coverage meets requirements (>70%)
- [ ] Code follows project's code style guidelines
- [ ] Documentation updated if needed
- [ ] No security vulnerabilities introduced

## Development Commands

### Setup
```bash
# Standard Maven setup
mvn install
```

### Daily Development
```bash
# Run tests
mvn test
# Run application
mvn compile exec:java
```

### Before Committing (Phase End)
```bash
# Run all checks
mvn clean verify
```

## Definition of Done

A task is complete when:

1. All code implemented to specification
2. Unit tests written and passing
3. Code coverage meets project requirements (>70%)
4. Changes documented in the task summary
5. Status updated in `plan.md`
