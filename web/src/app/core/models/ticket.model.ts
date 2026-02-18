// src/app/core/models/ticket.model.ts
export interface EventSummary {
  id: string;
  name: string;
  category: string;
  description: string;
}

export interface SeatAvailability {
  seatId: string;
  rowName: string;
  seatNumber: number;
  isBlocked: boolean;
  isAvailable: boolean;
}

export interface CreateBookingCommand {
  userId: string;
  showTimeId: string;
  seatId: string | null;
  ticketTypeId: string;
  price: number;
}

export interface TicketType {
  id: string;
  name: string;
  price: number;
}

export interface ShowTime {
  id: string;
  venueId: string;
  startTime: string;
  availableTickets: number;
  ticketTypes: TicketType[];
}

export interface EventDetail extends EventSummary {
  showTimes: ShowTime[];
}

export interface MyTicket {
  ticketId: string;
  eventName: string;
  eventDate: string;
  ticketNumber: string;
  qrCode: string; // El hash que generamos en el backend
  price: number;
  isValidated: boolean;
}
