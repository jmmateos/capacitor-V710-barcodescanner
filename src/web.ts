
import { WebPlugin } from '@capacitor/core';

import type { V710BarcodeScannerPlugin } from './definitions';

export class V710BarcodeScannerWeb extends WebPlugin implements V710BarcodeScannerPlugin {
  async available(): Promise<{ value: boolean }> {
    console.warn('[V710BarcodeScanner] Web: disponible solo con mocks.');
    return { value: false };
  }

  async registerScanningReceiver(): Promise<void> {
    console.warn('[V710BarcodeScanner] Web: registerScanningReceiver no-op.');
  }

  async unregisterScanningReceiver(): Promise<void> {
    console.warn('[V710BarcodeScanner] Web: unregisterScanningReceiver no-op.');
  }

  async registerScanDataReceiver(): Promise<void> {
    console.warn('[V710BarcodeScanner] Web: registerScanDataReceiver no-op.');
  }

  async unregisterScanDataReceiver(): Promise<void> {
    console.warn('[V710BarcodeScanner] Web: unregisterScanDataReceiver no-op.');
  }

  async unregisterAll(): Promise<void> {
    console.warn('[V710BarcodeScanner] Web: unregisterAll no-op.');
  }
}
