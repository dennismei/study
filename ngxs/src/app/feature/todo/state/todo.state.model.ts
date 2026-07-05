import { TodoModel } from '../model/todo.model';

// The State Model describe how the state should look like and what data it consists of.
export interface TodoStateModel {
  todos: TodoModel[],
}
