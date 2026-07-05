import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import {TodoPage} from './feature/todo/components/todo-page/todo-page';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, TodoPage],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('ngxs');
}
