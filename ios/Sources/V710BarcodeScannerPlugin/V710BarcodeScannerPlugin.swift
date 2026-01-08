import Foundation
import Capacitor

/**
 * Please read the Capacitor iOS Plugin Development Guide
 * here: https://capacitorjs.com/docs/plugins/ios
 */
@objc(V710BarcodeScannerPlugin)
public class V710BarcodeScannerPlugin: CAPPlugin, CAPBridgedPlugin {
    public let identifier = "V710BarcodeScannerPlugin"
    public let jsName = "V710BarcodeScanner"
    public let pluginMethods: [CAPPluginMethod] = [
        CAPPluginMethod(name: "echo", returnType: CAPPluginReturnPromise)
    ]
    private let implementation = V710BarcodeScanner()

    @objc func echo(_ call: CAPPluginCall) {
        let value = call.getString("value") ?? ""
        call.resolve([
            "value": implementation.echo(value)
        ])
    }
}
