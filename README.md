# capacitor-v710-barcodescanner

Capacitor plugin for V710 barcode scanner (Android).

## Install

```bash
npm install capacitor-v710-barcodescanner
npx cap sync
```

## API

<docgen-index>

* [`available()`](#available)
* [`registerScanningReceiver()`](#registerscanningreceiver)
* [`unregisterScanningReceiver()`](#unregisterscanningreceiver)
* [`registerScanDataReceiver()`](#registerscandatareceiver)
* [`unregisterScanDataReceiver()`](#unregisterscandatareceiver)
* [`addListener('scanningReceiver', ...)`](#addlistenerscanningreceiver-)
* [`addListener('scanData', ...)`](#addlistenerscandata-)
* [`unregisterAll()`](#unregisterall)
* [`removeAllListeners()`](#removealllisteners)
* [Interfaces](#interfaces)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### available()

```typescript
available() => Promise<{ value: boolean; }>
```

Indicates whether the hardware/SDK is available. 
By convention in Capacitor, we return { value }.

**Returns:** <code>Promise&lt;{ value: boolean; }&gt;</code>

**Since:** 1.0.0

--------------------


### registerScanningReceiver()

```typescript
registerScanningReceiver() => Promise<void>
```

Registers the native receiver for scanner status.

**Since:** 1.0.0

--------------------


### unregisterScanningReceiver()

```typescript
unregisterScanningReceiver() => Promise<void>
```

Unregisters the native receiver for scanner status.

**Since:** 1.0.0

--------------------


### registerScanDataReceiver()

```typescript
registerScanDataReceiver() => Promise<void>
```

Registers the native receiver for scanner data.

**Since:** 1.0.0

--------------------


### unregisterScanDataReceiver()

```typescript
unregisterScanDataReceiver() => Promise<void>
```

Unregisters the native receiver for scanner data.

**Since:** 1.0.0

--------------------


### addListener('scanningReceiver', ...)

```typescript
addListener(eventName: 'scanningReceiver', listenerFunc: (data: { active: boolean; }) => void) => Promise<PluginListenerHandle>
```

Listener to receive scanner status.

| Param              | Type                                                 |
| ------------------ | ---------------------------------------------------- |
| **`eventName`**    | <code>'scanningReceiver'</code>                      |
| **`listenerFunc`** | <code>(data: { active: boolean; }) =&gt; void</code> |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt;</code>

**Since:** 1.0.0

--------------------


### addListener('scanData', ...)

```typescript
addListener(eventName: 'scanData', listenerFunc: (data: ScanData) => void) => Promise<PluginListenerHandle>
```

Listener to receive scan data.

| Param              | Type                                                             |
| ------------------ | ---------------------------------------------------------------- |
| **`eventName`**    | <code>'scanData'</code>                                          |
| **`listenerFunc`** | <code>(data: <a href="#scandata">ScanData</a>) =&gt; void</code> |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt;</code>

**Since:** 1.0.0

--------------------


### unregisterAll()

```typescript
unregisterAll() => Promise<void>
```

Unregisters all native receivers.

**Since:** 1.0.0

--------------------


### removeAllListeners()

```typescript
removeAllListeners() => Promise<void>
```

Removes all listeners for all events.

**Since:** 1.0.0

--------------------


### Interfaces


#### PluginListenerHandle

| Prop         | Type                                      |
| ------------ | ----------------------------------------- |
| **`remove`** | <code>() =&gt; Promise&lt;void&gt;</code> |


#### ScanData

| Prop             | Type                 |
| ---------------- | -------------------- |
| **`prefix`**     | <code>string</code>  |
| **`suffix`**     | <code>string</code>  |
| **`additional`** | <code>boolean</code> |
| **`clear`**      | <code>boolean</code> |
| **`focusInput`** | <code>boolean</code> |
| **`data`**       | <code>string</code>  |
| **`type`**       | <code>string</code>  |

</docgen-api>
