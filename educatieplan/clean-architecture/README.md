# Clean Architecture

## Description

Clean architecture is a guideline from Robert C. Martin in an attempt to collectively represent different software architecture models.

## Rules

- All layers should have only dependencies from a layer below it

## Structure

### Level 4: entity

The entity layer consists of models and business rules of the application.
The business rules (entity) are distinguishable from the system rules (usecase) by asking the question:
`Can the entity answer the question on it's own?`. If yes, then this rule should be in the entity layer because it does not need external information.

### Level 3: usecase

The use case layer is where services sit, it should only serve as an gateway to and from the entity layer, orchestration the flow of the data being passed.

### Level 2: adapter
