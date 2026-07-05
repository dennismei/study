import { Action, State, StateContext } from '@ngxs/store';
import { TodoStateModel } from './todo.state.model';
import { AddTodo } from './todo.actions';
import { Injectable } from '@angular/core';

// Registered @State classes become part of the global Store.
//
// Consumers inject the Store rather than individual states.
// Dispatching an action is enough, NGXS automatically invokes the matching @Action handler.

// @State decorator adds additional information to the given Type.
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
// Makes this state class injectable by Angular's dependency injection system.
@Injectable()
export class TodoState {

  // Handles the AddTodo action when it is dispatched.
  @Action(AddTodo)
  // NGXS automatically provides ctx when the action is executed.
  // Action constructor define which parameters are available.
  addTodo(ctx: StateContext<TodoStateModel>, action: AddTodo) {
    // Retrieves the current state snapshot.
    const state = ctx.getState();

    // Action method implementation..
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

  // @Action(ToggleTodo)
}
