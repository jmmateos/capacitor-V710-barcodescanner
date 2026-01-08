// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapacitorV710Barcodescanner",
    platforms: [.iOS(.v15)],
    products: [
        .library(
            name: "CapacitorV710Barcodescanner",
            targets: ["V710BarcodeScannerPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor-swift-pm.git", from: "8.0.0")
    ],
    targets: [
        .target(
            name: "V710BarcodeScannerPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor-swift-pm"),
                .product(name: "Cordova", package: "capacitor-swift-pm")
            ],
            path: "ios/Sources/V710BarcodeScannerPlugin"),
        .testTarget(
            name: "V710BarcodeScannerPluginTests",
            dependencies: ["V710BarcodeScannerPlugin"],
            path: "ios/Tests/V710BarcodeScannerPluginTests")
    ]
)