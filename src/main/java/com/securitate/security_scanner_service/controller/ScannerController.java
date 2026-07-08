package com.securitate.security_scanner_service.controller;


import com.securitate.security_scanner_service.service.ScannerOrchestrator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/scan")
public class ScannerController {

    private final ScannerOrchestrator orchestrator;

    @Autowired
    public ScannerController(ScannerOrchestrator orchestrator) {
        this.orchestrator = orchestrator;
    }

    @GetMapping("/trigger")
    public String triggerScan() {
        orchestrator.fetchAndScanTargets();
        return "Success";
    }
}
