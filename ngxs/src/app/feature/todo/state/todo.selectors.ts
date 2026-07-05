import { TodoState } from './todo.state';
import {createPropertySelectors, Selector} from '@ngxs/store';
import { TodoStateModel } from './todo.state.model';
import { TodoModel } from '../model/todo.model';

// State Selectors expose or derive data from the State
// Selectors can be outsourced to a dedicated selector file such as this one.
export class TodoSelectors {

  // createPropertySelectors maps state properties to reduce boilerplate.
  static getSlices = createPropertySelectors<TodoStateModel>(TodoState);

  // Use selectors to expose or derive values from the state.
  // The @Selector decorator specifies which state is passed to this method.
  @Selector([TodoState])
  static todos(state: TodoStateModel) {
    return state.todos;
  }

  // Selectors can accept other selectors as wel as arguments.
  @Selector([TodoSelectors.todos])
  static completed(todos: TodoModel[]) {
    return todos.filter(todo => todo.done);
  }
}
