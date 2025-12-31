#!/bin/bash

# Performance Benchmarking Script for Java 21 and Spring Boot 3.x Migration

set -e

# Configuration
JAVA_HOME_OLD="/path/to/java11"
JAVA_HOME_NEW="/path/to/java21"
PROJECT_DIR="$(pwd)"
RESULTS_DIR="${PROJECT_DIR}/benchmark-results"

# Create results directory
mkdir -p "${RESULTS_DIR}"

# Function to run startup time benchmark
benchmark_startup_time() {
    local java_home="$1"
    local version_label="$2"
    
    echo "Benchmarking Startup Time for ${version_label}"
    
    # Measure startup time (5 runs)
    for i in {1..5}; do
        "${java_home}/bin/java" \
            -XX:+UseParallelGC \
            -jar "${PROJECT_DIR}/target/application.jar" \
            & pid=$!
        
        start_time=$(date +%s.%N)
        
        # Wait for application to start (adjust timeout as needed)
        timeout 60s bash -c "while ! nc -z localhost 8080; do sleep 1; done"
        
        end_time=$(date +%s.%N)
        startup_time=$(echo "$end_time - $start_time" | bc)
        
        echo "Run $i Startup Time: $startup_time seconds" >> "${RESULTS_DIR}/startup_times_${version_label}.txt"
        
        # Terminate the application
        kill $pid
        wait $pid 2>/dev/null || true
    done
}

# Function to run JMeter load test
run_jmeter_load_test() {
    local test_scenario="$1"
    
    echo "Running JMeter Load Test: ${test_scenario}"
    
    jmeter \
        -n \
        -t "${PROJECT_DIR}/jmeter/load_test_${test_scenario}.jmx" \
        -l "${RESULTS_DIR}/jmeter_results_${test_scenario}.jtl" \
        -j "${RESULTS_DIR}/jmeter_log_${test_scenario}.log"
}

# Main Benchmarking Workflow
main() {
    echo "Starting Performance Benchmarking"
    
    # Startup Time Benchmarks
    benchmark_startup_time "${JAVA_HOME_OLD}" "Java11_SpringBoot2x"
    benchmark_startup_time "${JAVA_HOME_NEW}" "Java21_SpringBoot3x"
    
    # Load Testing Scenarios
    run_jmeter_load_test "light_load"
    run_jmeter_load_test "medium_load"
    run_jmeter_load_test "high_load"
    
    # Generate Performance Report
    python3 "${PROJECT_DIR}/scripts/generate_performance_report.py"
    
    echo "Benchmarking Complete. Results in ${RESULTS_DIR}"
}

# Execute main function
main

exit 0
