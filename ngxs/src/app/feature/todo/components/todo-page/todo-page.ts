import {Component, inject} from '@angular/core';
import {select, Store} from '@ngxs/store';
import {TodoSelectors} from '../../state/todo.selectors';
import {AddTodo, ToggleTodo} from '../../state/todo.actions';

@Component({
  selector: 'app-todo-page',
  templateUrl: './todo-page.html',
  styleUrl: './todo-page.css',
})
export class TodoPage {
  // Inject store to dispatch actions to the State
  private store = inject(Store);

  // Select slices and derived state as reactive signals.
  todos = select(TodoSelectors.getSlices.todos);
  completedTodos = select(TodoSelectors.completed);

  // Dispatch actions to update the state.
  onAddTodo(todoTitle: string) {
    this.store.dispatch(new AddTodo(todoTitle));
  }
  onToggleTodo(todoId: number) {
    this.store.dispatch(new ToggleTodo(todoId));
  }
}
