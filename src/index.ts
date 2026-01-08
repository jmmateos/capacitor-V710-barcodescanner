import { registerPlugin } from '@capacitor/core';

import type { V710BarcodeScannerPlugin } from './definitions';

const V710BarcodeScanner = registerPlugin<V710BarcodeScannerPlugin>('V710BarcodeScanner', {
  web: () => import('./web').then((m) => new m.V710BarcodeScannerWeb()),
});

export * from './definitions';
export { V710BarcodeScanner };
