export interface V710BarcodeScannerPlugin {
  echo(options: { value: string }): Promise<{ value: string }>;
}
