package com.securitate.security_scanner_service.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class MockScannerEngine {
    private final String[] POSSIBLE_STATUSES = {
            "SECURE: Nu au fost găsite porturi expuse public.",
            "VULNERABLE: Portul 22 (SSH) este deschis. S-a detectat o parolă implicită.",
            "WARNING: Portul 80 deschis. Server Apache neactualizat detectat.",
            "CRITICAL: Bază de date expusă pe internet fără autentificare."
    };

    @Async
    public void performScan(String ipOrDomain, String assetType) {
        try {
            System.out.println("  -> [START SCAN] Lansare pachete TCP către: " + ipOrDomain + " (" + assetType + ")...");
            int simulatedDelay = new Random().nextInt(3000) + 2000;
            Thread.sleep(simulatedDelay);
            String scanResult = POSSIBLE_STATUSES[new Random().nextInt(POSSIBLE_STATUSES.length)];

            System.out.println("  <- [RAPORT GENERAT] pentru " + ipOrDomain + " | Status: " + scanResult);

        } catch (InterruptedException e) {
            System.err.println("Eroare: Scanarea pentru " + ipOrDomain + " a fost întreruptă forțat!");
        }
    }
}