package com.bfhl.service;

import com.bfhl.dto.BfhlRequest;
import com.bfhl.dto.BfhlResponse;

/**
 * Service interface for BFHL processing logic.
 * Implementation must be provided via {@link com.bfhl.service.impl.BfhlServiceImpl}.
 */
public interface BfhlService {

    /**
     * Processes the incoming data array and builds the response.
     *
     * @param request the incoming request containing the data array
     * @return a fully populated {@link BfhlResponse}
     */
    BfhlResponse processData(BfhlRequest request);
}
