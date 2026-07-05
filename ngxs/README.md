# NGXS
NGXS is an Angular state management library that provides a single source of truth for application state and the logic that updates it.

## Consumers
- Read state through selectors.
- Dispatch actions to the Store.

## State
- **State Model** defines the structure of the state.
- **State** contains the data, selectors, and action handlers.
- **Selectors** expose the state data or derived values.
- **Actions** are classes with a static type identifier and an optional payload.
- **Action handlers** are implemented inside the State.

## Store
- Registers and manages states.
- Receives dispatched actions.
- Exposes application state to consumers.
