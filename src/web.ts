import { WebPlugin } from '@capacitor/core';

import type { V710BarcodeScannerPlugin } from './definitions';

export class V710BarcodeScannerWeb extends WebPlugin implements V710BarcodeScannerPlugin {
  async echo(options: { value: string }): Promise<{ value: string }> {
    console.log('ECHO', options);
    return options;
  }
}
