import { V710BarcodeScanner } from 'capacitor-v710-barcodescanner';

window.testEcho = () => {
    const inputValue = document.getElementById("echoInput").value;
    V710BarcodeScanner.echo({ value: inputValue })
}
