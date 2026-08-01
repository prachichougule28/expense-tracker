# AI_NOTES.md

I used ChatGPT as a development assistant while building this project.

1. Which parts of the code were AI-generated vs. written by me

## AI-assisted

ChatGPT helped me with the following:

- Explained different data storage options, including an in-memory `ArrayList`, a local JSON file, and databases such as MongoDB or PostgreSQL. Since the assignment allowed in-memory storage, I chose to use an `ArrayList`.
- Explained why `List<Expense>` should be used instead of a single `Expense` object, so that multiple expenses could be stored instead of replacing the previous one.
- Suggested changing the return type of `getAllExpenses()` and `getByCategory()` from `Expense` to `List<Expense>` because these methods can return multiple expense records.
- Suggested using `equalsIgnoreCase()` while filtering expenses by category to make the search case-insensitive.
- Helped with the logic for calculating total expenses and total expenses by category.
- Explained the purpose of `@RequestBody` in the controller so that Spring Boot could automatically convert the incoming JSON request into an `Expense` object.
- Assisted in preparing the `README.md` and `AI_NOTES.md` with a clear, organized, and professional structure.

## Written by me

I completed the following work myself:

- Created the Spring Boot project.
- Designed and implemented the Expense model.
- Created the ExpenseRepository, ExpenseService, and ExpenseController classes.
- Implemented all required REST API endpoints.
- Applied the AI suggestions such as using `List<Expense>`, `@RequestBody`, `equalsIgnoreCase()`, and the total expense calculation logic.
- Tested all API endpoints using Postman.

2. What I validated, tested, or changed in the AI output, and why

I reviewed every AI suggestion before using it and made changes where necessary.

- Changed the implementation from storing a single `Expense` object to using `List<Expense>` so that multiple expenses could be stored.
- Updated the return types of `getAllExpenses()` and `getByCategory()` to `List<Expense>`.
- Verified that `equalsIgnoreCase()` correctly filtered categories regardless of letter case.
- Tested the total expense calculations using multiple expense records.
- Confirmed that `@RequestBody` correctly mapped JSON requests to Java objects.
- Tested all API endpoints (Add Expense, View All Expenses, Filter by Category, Calculate Total Expenses, Calculate Total Expenses by Category, and Delete Expense) using Postman.

3. AI suggestions not used, and why

ChatGPT suggested alternative storage options such as a local JSON file or databases such as MongoDB or PostgreSQL for storing expense data. I did not use those suggestions because the assignment allowed in-memory storage or a local JSON file, and I chose to implement the project using an `ArrayList`. This kept the project simple while satisfying the assignment requirements.
