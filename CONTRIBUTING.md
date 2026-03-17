# Contributing to BankSystem

Thank you for considering contributing! Here's how to get started.

## Getting Started

1. Fork the repository on GitHub
2. Clone your fork locally:
   ```bash
   git clone https://github.com/your-username/BankSystem.git
   ```
3. Create a new branch for your change:
   ```bash
   git checkout -b feature/your-feature-name
   ```

## Making Changes

- Keep changes focused — one feature or fix per pull request
- Follow the existing code style (package-private access, `final` fields where applicable)
- Add comments where the logic isn't immediately obvious
- Test your changes manually before submitting

## Commit Message Format

Use clear, consistent commit messages:

```
Add: short description of what was added
Fix: short description of what was fixed
Refactor: short description of what was refactored
Docs: short description of documentation change
```

## Submitting a Pull Request

1. Push your branch: `git push origin feature/your-feature-name`
2. Open a Pull Request against the `main` branch
3. Fill in the PR description clearly
4. Wait for review — feedback will be given within a few days

## Code Style Guidelines

- Use `final` for fields that are never reassigned
- Keep methods short and single-purpose
- Use descriptive variable names (`account` over `a`)
- Always validate user input before processing

## Reporting Bugs

Use the [Bug Report](.github/ISSUE_TEMPLATE/bug_report.md) template when opening an issue.
