import type { PlanTripRequest, SegmentDto, TripDto } from '../types/trip';

// Vite proxies /api -> http://localhost:8080 (see vite.config.ts).
const BASE = '/api';

async function json<T>(res: Response): Promise<T> {
  if (!res.ok) {
    throw new Error(`${res.status} ${res.statusText}`);
  }
  return res.json() as Promise<T>;
}

export const api = {
  health: () => fetch(`${BASE}/health`).then((r) => r.text()),

  planTrip: (req: PlanTripRequest) =>
    fetch(`${BASE}/trips/plan`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(req),
    }).then(json<SegmentDto[]>),

  listTrips: () => fetch(`${BASE}/trips`).then(json<TripDto[]>),

  getTrip: (id: string) => fetch(`${BASE}/trips/${id}`).then(json<TripDto>),
};
