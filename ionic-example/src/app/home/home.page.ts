import { Component, OnInit } from '@angular/core';
import { ScanData, V710BarcodeScanner } from 'capacitor-v710-barcodescanner';
import { ToastController  } from '@ionic/angular';

@Component({
  selector: 'app-home',
  templateUrl: 'home.page.html',
  styleUrls: ['home.page.scss'],
  standalone: false,
})
export class HomePage implements OnInit {
  public disponible: boolean = false;
  public scanningEvent: ScanData | null = null;

  constructor(
    private toastCtr: ToastController
  ) { }

  ngOnInit() {
      V710BarcodeScanner.addListener('scanningReceiver', (data: { active: boolean; }) => {
        console.log("Scanning Receiver Event:", data);
        this.presentToast(`Scanning: ${data.active}`, 2000);
      });
      V710BarcodeScanner.addListener('scanData', (data: ScanData) => {
        this.scanningEvent = data;
        console.log("Scan Data Event:", JSON.stringify(data));
      });      
  }

  checkAvailability() {
    V710BarcodeScanner.available().then((result) => {
      console.log("Barcode scanner available:", result.value);
      this.disponible = result.value;
    }).catch((error) => {
      console.error("Error checking availability:", error);
      this.presentToast("Error checking availability: " + error.message, 3000, 'middle');
    });
  }

  registerScanningReceiver() {
    V710BarcodeScanner.registerScanningReceiver().then((algo) => {
      this.presentToast("Scanning receiver registered: " + algo, 2000);

    }).catch((error) => {
      console.error("Error registering scanning receiver:", error);
      this.presentToast("Error registering scanning receiver: " + error.message, 3000, 'middle');
    });
  }

  unregisterScanningReceiver() {
    V710BarcodeScanner.unregisterScanningReceiver().then(() => {
      this.presentToast("Scanning receiver unregistered", 2000);

    }).catch((error) => {
      console.error("Error unregistering scanning receiver:", error);
      this.presentToast("Error unregistering scanning receiver: " + error.message, 3000, 'middle');
    });
  }


  registerScanDataReceiver() {
    V710BarcodeScanner.registerScanDataReceiver().then((algo) => {
      this.presentToast("Scan data receiver registered: " + algo, 2000);

    }).catch((error) => {
      console.error("Error registering scan data receiver:", error);
      this.presentToast("Error registering scan data receiver: " + error.message, 3000, 'middle');
    });
  }

  unregisterScanDataReceiver() {
    V710BarcodeScanner.unregisterScanDataReceiver().then(() => {
      this.presentToast("Scan data receiver unregistered", 2000);
    }).catch((error) => {
      console.error("Error unregistering scan data receiver:", error);
      this.presentToast("Error unregistering scan data receiver: " + error.message, 3000, 'middle');
    });
  }

  clearEvents() {
    V710BarcodeScanner.unregisterAll();
    V710BarcodeScanner.removeAllListeners();
    this.scanningEvent = null;
  }
  async presentToast(message: string, duration: number = 1500, position?: 'top' | 'middle' | 'bottom') {
    const toast = await this.toastCtr.create({
      message: message,
      duration: duration,
      position: position || 'bottom',
    });

    await toast.present();
  }

}
