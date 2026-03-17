# Changelog

All notable changes to this project will be documented here.

---

## [1.0.0] - 2025

### Added
- Normal bank account creation with random account number generation
- Savings account with configurable annual interest rate
- Deposit and withdrawal with input validation
- Fund transfer between accounts with history logging
- Transaction history per account
- List all accounts in the bank
- Monthly interest calculation for savings accounts
- Yearly balance projection for savings accounts
- Interactive console menu with clean separator formatting

### Changed
- Replaced box-drawing border characters with plain `=` separators for universal terminal compatibility
- Unified currency symbol to `Rs.` throughout
- Extracted repeated account-lookup logic into shared `promptForAccount()` helper

### Fixed
- Emoji rendering causing misaligned borders on Windows terminals — all emojis removed
- Redundant local variable in `addMonthlyInterest()`
- Inconsistent access modifiers across methods
