export type TransportMode =
  | 'FLIGHT'
  | 'DRIVE'
  | 'TRANSIT'
  | 'WALK'
  | 'STAY'
  | 'STOP';

export interface SegmentDto {
  id: string;
  orderIndex: number;
  mode: TransportMode;
  originLat: number;
  originLng: number;
  destLat: number;
  destLng: number;
  departTime: string | null;
  arriveTime: string | null;
  costCents: number | null;
  description: string | null;
  externalUrl: string | null;
}

export interface TripDto {
  id: string;
  name: string;
  originLat: number;
  originLng: number;
  destLat: number;
  destLng: number;
  createdAt: string;
  updatedAt: string;
  segments: SegmentDto[];
  totalCostCents: number;
}

export interface PlanTripRequest {
  originLat: number;
  originLng: number;
  destLat: number;
  destLng: number;
}
