import { TodoState } from './todo.state';
import { Selector } from '@ngxs/store';
import { TodoStateModel } from './todo.state.model';
import { TodoModel } from '../model/todo.model';

// We can outsource our selectors from the store to a dedicated file such as this one.
export class TodoSelectors {
  // Consumers can use this method to read the state.
  // Selectors in select files need to be provided with the state in question.
  @Selector([TodoState])
  static todos(state: TodoStateModel) {
    return state.todos;
  }

  // Selectors can accept other selectors as wel as arguments.
  @Selector([TodoSelectors.todos])
  // Do keep in mind to adjust method argument to the argument selectors return type.
  static completed(todos: TodoModel[]) {
    return todos.filter(todo => todo.done);
  }
}
