import { useState } from 'react';
import { Map } from './components/Map';
import { api } from './api/client';
import type { SegmentDto } from './types/trip';
import './App.css';

// Default coordinates: Toronto to Paris.
const DEFAULT_ORIGIN = { lat: 43.6532, lng: -79.3832 };
const DEFAULT_DEST = { lat: 48.8566, lng: 2.3522 };

export default function App() {
  const [originLat, setOriginLat] = useState(DEFAULT_ORIGIN.lat);
  const [originLng, setOriginLng] = useState(DEFAULT_ORIGIN.lng);
  const [destLat, setDestLat] = useState(DEFAULT_DEST.lat);
  const [destLng, setDestLng] = useState(DEFAULT_DEST.lng);
  const [segments, setSegments] = useState<SegmentDto[]>([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  const planTrip = async () => {
    setLoading(true);
    setError(null);
    try {
      const result = await api.planTrip({ originLat, originLng, destLat, destLng });
      setSegments(result);
    } catch (e) {
      setError(e instanceof Error ? e.message : 'Unknown error');
      setSegments([]);
    } finally {
      setLoading(false);
    }
  };

  const totalCents = segments.reduce((sum, s) => sum + (s.costCents ?? 0), 0);

  return (
    <div className="app">
      <aside className="sidebar">
        <h1>Travel Maps</h1>
        <p className="tagline">Plan a multimodal trip end to end.</p>

        <div className="field">
          <label>Origin lat</label>
          <input
            type="number"
            step="0.0001"
            value={originLat}
            onChange={(e) => setOriginLat(Number(e.target.value))}
          />
        </div>
        <div className="field">
          <label>Origin lng</label>
          <input
            type="number"
            step="0.0001"
            value={originLng}
            onChange={(e) => setOriginLng(Number(e.target.value))}
          />
        </div>
        <div className="field">
          <label>Destination lat</label>
          <input
            type="number"
            step="0.0001"
            value={destLat}
            onChange={(e) => setDestLat(Number(e.target.value))}
          />
        </div>
        <div className="field">
          <label>Destination lng</label>
          <input
            type="number"
            step="0.0001"
            value={destLng}
            onChange={(e) => setDestLng(Number(e.target.value))}
          />
        </div>

        <button onClick={planTrip} disabled={loading}>
          {loading ? 'Planning...' : 'Plan trip'}
        </button>

        {error && <p style={{ color: '#cf222e', marginTop: '0.5rem' }}>{error}</p>}

        <div className="segments">
          {segments.map((s) => (
            <div key={s.id} className="segment">
              <span className="cost">
                {s.costCents != null ? `$${(s.costCents / 100).toFixed(2)}` : '—'}
              </span>
              <div className="mode">{s.mode}</div>
              <div>{s.description}</div>
            </div>
          ))}
          {segments.length > 0 && (
            <div className="total">
              Total: ${(totalCents / 100).toFixed(2)}
            </div>
          )}
        </div>
      </aside>

      <div className="map-wrap">
        <Map
          origin={{ lat: originLat, lng: originLng }}
          destination={{ lat: destLat, lng: destLng }}
          segments={segments}
        />
      </div>
    </div>
  );
}
