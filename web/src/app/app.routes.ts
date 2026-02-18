import { Routes } from '@angular/router';
import { EventList } from './core/pages/event-list/event-list';
import { EventDetail } from './core/pages/event-detail/event-detail';
import { Checkout } from './core/pages/checkout/checkout';
import { Payment } from './core/pages/payment/payment';
import { Tickets } from './core/pages/tickets/tickets';

export const routes: Routes = [
    {path: '', component: EventList},
    {path: 'event/:id', component: EventDetail},
    {path: 'checkout', component: Checkout},
    {path: 'payment', component: Payment},
    {path: 'tickets', component: Tickets}
];
