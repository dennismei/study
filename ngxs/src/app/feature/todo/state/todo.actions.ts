// Actions define events that can be dispatched to the state.
export class AddTodo {
  // Unique action identifier used by NGXS.
  static readonly type = '[Todo] Add';

  // Constructor parameters define the action's payload.
  constructor(public title: string) {}
}

export class ToggleTodo {
  static readonly type = '[Todo] Toggle';
  constructor(public todoId: number) {}
}
