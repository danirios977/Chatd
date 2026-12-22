import { Routes } from '@angular/router';
import { App } from './app';
import { ChatList } from './chatd/components/chat-list/chat-list';

export const routes: Routes = [
    {path: "inicio", component: App},
    {path: "chat-list", component: ChatList}
];
