CREATE TABLE api_route (
    id BIGINT NOT NULL AUTO_INCREMENT,
    path VARCHAR(255),
    method VARCHAR(20),
    uri VARCHAR(500),
    PRIMARY KEY (id)
);

CREATE TABLE api_gateway (
    id BIGINT NOT NULL AUTO_INCREMENT,
    uri VARCHAR(500),
    service_name VARCHAR(255),
    PRIMARY KEY (id)
);

CREATE TABLE api_limiter (
    id BIGINT NOT NULL AUTO_INCREMENT,
    uri VARCHAR(500),
    path VARCHAR(255),
    method VARCHAR(20),
    rate_limit_type VARCHAR(50),
    global_replenish_rate INT,
    global_burst_capacity INT,
    user_replenish_rate INT,
    user_burst_capacity INT,
    ttl INT,
    active BOOLEAN,
    excluded BOOLEAN,
    PRIMARY KEY (id)
);

CREATE INDEX idx_api_limiter_path_method
ON api_limiter (path, method);

CREATE INDEX idx_api_limiter_uri
ON api_limiter (uri);

CREATE INDEX idx_api_gateway_uri
ON api_gateway (uri);