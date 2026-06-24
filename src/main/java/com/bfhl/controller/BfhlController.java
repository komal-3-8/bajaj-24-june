package com.bfhl.controller;

import com.bfhl.dto.BfhlRequest;
import com.bfhl.dto.BfhlResponse;
import com.bfhl.service.BfhlService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for the BFHL endpoint.
 *
 * <pre>
 * POST /bfhl  – processes data array and returns categorised results
 * </pre>
 */
@RestController
@RequestMapping("/bfhl")
public class BfhlController {

    private final BfhlService bfhlService;

    public BfhlController(BfhlService bfhlService) {
        this.bfhlService = bfhlService;
    }

    /**
     * Accepts a JSON body with a {@code data} array, processes it, and returns
     * HTTP 200 with the full response on success.
     *
     * @param request the incoming request body
     * @return 200 OK with {@link BfhlResponse}
     */
    @PostMapping
    public ResponseEntity<BfhlResponse> processData(@RequestBody BfhlRequest request) {

        if (request == null || request.getData() == null) {
            throw new IllegalArgumentException("Request body must contain a non-null 'data' array.");
        }

        BfhlResponse response = bfhlService.processData(request);
        return ResponseEntity.ok(response);
    }
}
