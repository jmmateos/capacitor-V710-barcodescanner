import type { PluginListenerHandle } from '@capacitor/core';

export interface ScanData {
  prefix: string;
  suffix: string;
  additional: boolean;
  clear: boolean;
  focusInput: boolean;
  data: string;
  type: string;
}

export interface V710BarcodeScannerPlugin {
  /**
   * Indicates whether the hardware/SDK is available. 
   * By convention in Capacitor, we return { value }.
   * 
   * @since 1.0.0
   */
  available(): Promise<{ value: boolean }>;

  /** Registers the native receiver for scanner status. 
   * 
   * @since 1.0.0
  */
  registerScanningReceiver(): Promise<void>;

  /** Unregisters the native receiver for scanner status. 
   * 
   * @since 1.0.0
  */
  unregisterScanningReceiver(): Promise<void>;

  /** Registers the native receiver for scanner data. 
   * 
   * @since 1.0.0
  */
  registerScanDataReceiver(): Promise<void>;

  /** Unregisters the native receiver for scanner data. 
   * 
   * @since 1.0.0
  */
  unregisterScanDataReceiver(): Promise<void>;

  /** Listener to receive scanner status. 
   * 
   * @since 1.0.0
  */
  addListener(
    eventName: 'scanningReceiver',
    listenerFunc: (data: { active: boolean }) => void
  ): Promise<PluginListenerHandle>;

  /** Listener to receive scan data. 
   * 
   *  @since 1.0.0
  */
  addListener(
    eventName: 'scanData',
    listenerFunc: (data: ScanData) => void
  ): Promise<PluginListenerHandle>;

  /** Unregisters all native receivers. 
   * 
   * @since 1.0.0
  */
  unregisterAll(): Promise<void>;

  /** Removes all listeners for all events. 
   * 
   * @since 1.0.0
  */
  removeAllListeners(): Promise<void>
}
