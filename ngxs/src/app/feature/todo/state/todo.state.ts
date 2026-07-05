import { Action, State, StateContext } from '@ngxs/store';
import { TodoStateModel } from './todo.state.model';
import {AddTodo, ToggleTodo} from './todo.actions';
import { Injectable } from '@angular/core';

// Registered @State classes become part of the global Store.
//
// Consumers inject the Store rather than individual states.
// Dispatching an action is enough, NGXS automatically invokes the matching @Action handler.
@State<TodoStateModel>({
  name: 'todo',
  // Initial default value of the state model.
  defaults: {
    todos: [
      {
        id: Date.now(),
        title: 'Add more Todos',
        done: false,
      },
      {
        id: Date.now(),
        title: 'Add even more Todos',
        done: false,
      },
      {
        id: Date.now(),
        title: 'See completed Todos',
        done: false,
      },
    ],
  },
})
// Enable DI
@Injectable()
export class TodoState {

  // Handles the AddTodo action when it is dispatched.
  @Action(AddTodo)

  // The StateContext provides access to the state.
  // The action constructor parameter contains the dispatched payload.
  addTodo(ctx: StateContext<TodoStateModel>, action: AddTodo) {
    // Retrieves the current state snapshot.
    const state = ctx.getState();

    // Action method implementation.
    ctx.patchState({
      todos: [
        ...state.todos,
        {
          id: Date.now(),
          title: action.title,
          done: false,
        },
      ],
    });
  }

  @Action(ToggleTodo)
  toggleTodo(ctx: StateContext<TodoStateModel>, action: ToggleTodo) {
    const state = ctx.getState();
    state.todos.forEach(todo => {
      if (todo.id === action.todoId) {
        todo.done = !todo.done;
      }
    });

    ctx.patchState({
      todos: state.todos
    })
  }
}
