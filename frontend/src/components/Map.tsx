import { useMemo } from 'react';
import MapGL, { Marker, Source, Layer } from 'react-map-gl/maplibre';
import 'maplibre-gl/dist/maplibre-gl.css';
import type { SegmentDto } from '../types/trip';

const OSM_STYLE = {
  version: 8 as const,
  sources: {
    osm: {
      type: 'raster' as const,
      tiles: ['https://tile.openstreetmap.org/{z}/{x}/{y}.png'],
      tileSize: 256,
      attribution: '&copy; OpenStreetMap contributors',
    },
  },
  layers: [{ id: 'osm', type: 'raster' as const, source: 'osm' }],
};

interface MapProps {
  origin: { lat: number; lng: number } | null;
  destination: { lat: number; lng: number } | null;
  segments: SegmentDto[];
}

export function Map({ origin, destination, segments }: MapProps) {
  // GeoJSON LineString joining each segment's endpoints in order. Straight-line
  // geometry is used here; routed polylines (great-circle arcs for flights,
  // road-network paths for ground transport) can be substituted in later.
  const lineGeoJson = useMemo(() => {
    if (segments.length === 0) return null;
    const coords: [number, number][] = [];
    for (const s of segments) {
      coords.push([s.originLng, s.originLat]);
      coords.push([s.destLng, s.destLat]);
    }
    return {
      type: 'Feature' as const,
      geometry: { type: 'LineString' as const, coordinates: coords },
      properties: {},
    };
  }, [segments]);

  return (
    <MapGL
      initialViewState={{ longitude: -40, latitude: 45, zoom: 2.5 }}
      style={{ width: '100%', height: '100%' }}
      mapStyle={OSM_STYLE}
    >
      {origin && (
        <Marker longitude={origin.lng} latitude={origin.lat} color="#1a7f37" />
      )}
      {destination && (
        <Marker longitude={destination.lng} latitude={destination.lat} color="#cf222e" />
      )}
      {lineGeoJson && (
        <Source id="trip-line" type="geojson" data={lineGeoJson}>
          <Layer
            id="trip-line-layer"
            type="line"
            paint={{ 'line-color': '#1a1a1a', 'line-width': 2, 'line-dasharray': [2, 2] }}
          />
        </Source>
      )}
    </MapGL>
  );
}
