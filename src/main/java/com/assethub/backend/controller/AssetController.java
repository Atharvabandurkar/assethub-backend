package com.assethub.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.assethub.backend.repository.AssetRepository;
import com.assethub.backend.model.Asset;

import java.util.List;

@RestController
@RequestMapping("/api/assets")
@CrossOrigin("*")
public class AssetController {

    @Autowired
    private AssetRepository repo;

    // GET all assets
    @GetMapping
    public List<Asset> getAllAssets() {
        return repo.findAll();
    }

    // POST new asset
    @PostMapping
    public Asset createAsset(@RequestBody Asset asset) {
        return repo.save(asset);
    }
}