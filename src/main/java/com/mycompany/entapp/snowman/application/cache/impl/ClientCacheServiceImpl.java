package com.mycompany.entapp.snowman.application.cache.impl;

import com.mycompany.entapp.snowman.application.cache.ClientCacheService;
import com.mycompany.entapp.snowman.infrastructure.cache.ClientCachePort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ClientCacheServiceImpl implements ClientCacheService {
    private static final Logger logger = LoggerFactory.getLogger(ClientCacheServiceImpl.class);
    
    private final ClientCachePort clientCachePort;

    // Constructor injection replaces @Autowired
    public ClientCacheServiceImpl(ClientCachePort clientCachePort) {
        this.clientCachePort = clientCachePort;
    }

    // Existing methods remain the same
}
