package com.jmmateos.plugins.V710BarcodeScanner;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

import com.getcapacitor.Logger;


@CapacitorPlugin(name = "V710BarcodeScanner")
public class V710BarcodeScannerPlugin extends Plugin {
    private static final String TAG = "V710BarcodeScanner: ";
    private V710BarcodeScanner implementation;

    @Override
    public void load() {
        // implementation = new V710BarcodeScanner(this.getActivity().getApplicationContext());
        implementation = new V710BarcodeScanner(getContext());
        
        V710BarcodeScanner.ScanningReceiverListener scanningListener = (payload) -> {
            notifyListeners("scanningReceiver", payload);
        };
        implementation.setScanningReceiverListener(scanningListener);

        V710BarcodeScanner.ScanDataReceiverListener scanDataListener = (payload) -> {
            notifyListeners("scanData", payload);
        };
        implementation.setScanDataReceiverListener(scanDataListener);
    }

    @PluginMethod
    public void available(PluginCall call) {
        JSObject ret = new JSObject();
        ret.put("value", implementation.available());
        call.resolve(ret);
    }    

    @PluginMethod
    public void registerScanningReceiver(PluginCall call) {
        try {
            implementation.registerScanningReceiver();
        } catch (Exception e) {
            Logger.error(TAG + "Error registering scanning receiver: " + e.getMessage());
            call.reject(e.getMessage());
            return;
        }
        call.resolve();
    }

    @PluginMethod
    public void registerScanDataReceiver(PluginCall call) {
        try {
            implementation.registerScanDataReceiver();
        } catch (Exception e) {
            Logger.error(TAG + "Error registering scan data receiver: " + e.getMessage());
            call.reject(e.getMessage());
            return; 
        }
        call.resolve();
    }

    @PluginMethod
    public void unregisterScanningReceiver(PluginCall call) {
        implementation.unregisterScanningReceiver();
        call.resolve();
    }    

    @PluginMethod
    public void unregisterScanDataReceiver(PluginCall call) {
        implementation.unregisterScanDataReceiver();
        call.resolve();
    }    

    @PluginMethod
    public void unregisterAll(PluginCall call) { 
        try {
            implementation.unregisterAll();
        } catch (Exception e) {
            Logger.error(TAG + "Error unregistering all receivers: " + e.getMessage());
            call.reject(e.getMessage());
            return; 
        }
        call.resolve();
    }

    // Limpieza defensiva si el proceso es destruido
    @Override
    protected void handleOnDestroy() {
        super.handleOnDestroy();
        try {
            implementation.unregisterAll();
        } catch (Exception ignored) {}
    }

}
