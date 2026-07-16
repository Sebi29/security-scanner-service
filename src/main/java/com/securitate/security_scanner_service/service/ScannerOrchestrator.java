package com.securitate.security_scanner_service.service;

import com.securitate.security_scanner_service.dto.AssetTargetDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class ScannerOrchestrator {

    private final RestTemplate restTemplate;
    private final MockScannerEngine scannerEngine;
    private final String INVENTORY_API_URL = "http://localhost:8080/api/assets";

    @Autowired
    public ScannerOrchestrator(RestTemplate restTemplate, MockScannerEngine scannerEngine) {
        this.restTemplate = restTemplate;
        this.scannerEngine = scannerEngine;
    }

    public void fetchAndScanTargets() {
        System.out.println("Initiating inter-service communication");

        AssetTargetDTO[] targetsArray = restTemplate.getForObject(INVENTORY_API_URL, AssetTargetDTO[].class);

        if (targetsArray != null && targetsArray.length > 0) {
            List<AssetTargetDTO> targets = Arrays.asList(targetsArray);
            System.out.println("Succesfully retrived " + targets.size() + " IP adresses from the Inventory Service");

            for (AssetTargetDTO target : targets) {
                System.out.println("Ready for scanning: " + target.getIpOrDomain() + " (" + target.getAssetType() + ")");
                scannerEngine.performScan(target.getIpOrDomain(), target.getAssetType());
            }
        } else {
            System.out.println("No assets found");
        }
    }
}
