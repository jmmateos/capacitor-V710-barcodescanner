package com.jmmateos.plugins.V710BarcodeScanner;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ClipData;
import android.content.ContentResolver;
import android.webkit.MimeTypeMap;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.getcapacitor.JSObject;
import com.getcapacitor.Logger;

/* interface CallbackScanningReceiver {
  void onScanningEvent(JSObject payload);
}

interface CallbackScanDataReceiver {
  void onScanDataEvent(JSObject payload);
} */

public class V710BarcodeScanner {

    interface ScanningReceiverListener {
        void onScanningEvent(JSObject payload);
    }

    interface ScanDataReceiverListener {
        void onScanDataEvent(JSObject payload);
    }    

    private static final String TAG = "V710BarcodeScanner: ";
    private static final String V710 = "V710";
    private static final String SEYPOS = "SEYPOS";    
    private final Context context;

    private final Map<String, BroadcastReceiver> broadcastReceiver = new HashMap<>();   
    @Nullable
    private ScanningReceiverListener scanningListener;
    @Nullable
    private ScanDataReceiverListener scanDataListener;

    public V710BarcodeScanner(Context context) {
        this.context = context;
    }
    public boolean available() {
        if (android.os.Build.MANUFACTURER.equals(V710)) {
            Logger.info(TAG + "available V710: " + android.os.Build.MANUFACTURER);
            return true;
        } else if (android.os.Build.MANUFACTURER.equals(SEYPOS)) {
            Logger.info(TAG + "available SEYPOS: " + android.os.Build.MANUFACTURER);
            return true;
        } else {
            Logger.info(TAG + "not available barcode scanner SE4710 is " + android.os.Build.MANUFACTURER);
            return false;
        }
    }     

    public void setScanningReceiverListener(@Nullable ScanningReceiverListener listener) {
        this.scanningListener = listener;
    }

    public void setScanDataReceiverListener(@Nullable ScanDataReceiverListener listener) {
        this.scanDataListener = listener;
    }

    public void registerScanningReceiver()  throws Exception {
        final String actionIntent =  "shmaker.android.intent.action.SCANER_SCANNING";
        BroadcastReceiver bcReceiver = this.broadcastReceiver.get(actionIntent);
        try
        {
            this.context.unregisterReceiver(bcReceiver);
        }
        catch (Exception ignored) {}   

        IntentFilter filter = new IntentFilter();
        Logger.info(TAG + "Registering broadcast receiver for filter: " + actionIntent);
        filter.addAction(actionIntent);

        bcReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                final String action = intent.getAction();
                Logger.info(TAG + "Broadcast call for filter: " + action);
                JSObject payload = new JSObject();
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    payload.put("active", extras.getBoolean("extra_scanning"));
                }
                scanningListener.onScanningEvent(payload);
            }
        };

        this.broadcastReceiver.put(actionIntent, bcReceiver);

        this.context.registerReceiver(bcReceiver, filter);

    }

    public void registerScanDataReceiver() throws Exception {
        final String actionIntent =  "shmaker.android.intent.action.SCANER_DECODE_DATA";
        BroadcastReceiver bcReceiver = this.broadcastReceiver.get(actionIntent);
        try
        {
            this.context.unregisterReceiver(bcReceiver);

        }
        catch (Exception ignored) {}   

        IntentFilter filter = new IntentFilter();
        Logger.info(TAG + "Registering broadcast receiver for filter: " + actionIntent);
        filter.addAction(actionIntent);

        bcReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                final String action = intent.getAction();
                Logger.info(TAG + "Broadcast call for filter: " + action);
                JSObject payload = new JSObject();
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    payload.put("prefix", extras.getString("extra_decode_data_prefix"));
                    payload.put("suffix", extras.getString("extra_decode_data_suffix"));
                    payload.put("additional", extras.getString("extra_decode_data_additional"));
                    payload.put("clear", extras.getBoolean("extra_decode_data_clear"));
                    payload.put("focusInput", extras.getBoolean("extra_decode_focus_input"));
                    payload.put("data", extras.getString("extra_decode_data"));
                    payload.put("type", extras.getString("extra_decode_type"));
                }
                scanDataListener.onScanDataEvent(payload);
            }
        };

        this.broadcastReceiver.put(actionIntent, bcReceiver);

        this.context.registerReceiver(bcReceiver, filter);

    }   

    public void unregisterScanningReceiver() {
        final String actionIntent =  "shmaker.android.intent.action.SCANER_SCANNING";
        unregisterBroadcastReceiver(actionIntent);
    }   

    public void unregisterScanDataReceiver() {
        final String actionIntent =  "shmaker.android.intent.action.SCANER_DECODE_DATA";
        unregisterBroadcastReceiver(actionIntent);
    }

    private void unregisterBroadcastReceiver(String action) {

        try
        {
            BroadcastReceiver bcReceiver = this.broadcastReceiver.get(action);
            this.context.unregisterReceiver(bcReceiver);
            Logger.info(TAG + "Unregister broadcast for filter: " + action);
        }
        catch (IllegalArgumentException e) {
            Logger.info(TAG + "Error unregister broadcast for filter: " + action);
        }    

    }    

    // Limpieza defensiva si el proceso es destruido

    public void unregisterAll() {
        try {
            this.broadcastReceiver.forEach((action, receiver) -> {
                this.context.unregisterReceiver(receiver);
            });
            this.broadcastReceiver.clear();
        } catch (Exception ignored) {}
    }

}
