#!/usr/bin/env python3

import os
import json
import statistics
import matplotlib.pyplot as plt
from typing import List, Dict

class PerformanceBenchmarkReporter:
    def __init__(self, results_dir: str):
        self.results_dir = results_dir
        self.report = {
            "startup_times": {},
            "load_test_results": {}
        }

    def parse_startup_times(self) -> None:
        """Parse startup time results from text files."""
        startup_files = [
            f for f in os.listdir(self.results_dir) 
            if f.startswith("startup_times_") and f.endswith(".txt")
        ]
        
        for file in startup_files:
            version = file.replace("startup_times_", "").replace(".txt", "")
            with open(os.path.join(self.results_dir, file), 'r') as f:
                times = [float(line.split(':')[1].strip().split()[0]) for line in f]
                
                self.report["startup_times"][version] = {
                    "mean": statistics.mean(times),
                    "median": statistics.median(times),
                    "stdev": statistics.stdev(times) if len(times) > 1 else 0
                }

    def parse_jmeter_results(self) -> None:
        """Parse JMeter load test results."""
        jmeter_files = [
            f for f in os.listdir(self.results_dir) 
            if f.startswith("jmeter_results_") and f.endswith(".jtl")
        ]
        
        for file in jmeter_files:
            scenario = file.replace("jmeter_results_", "").replace(".jtl", "")
            # Implement JMeter JTL parsing logic here
            # This is a placeholder and would need actual JMeter result parsing
            self.report["load_test_results"][scenario] = {
                "avg_response_time": 0,
                "throughput": 0,
                "error_rate": 0
            }

    def generate_charts(self) -> None:
        """Generate performance comparison charts."""
        # Startup Time Comparison
        plt.figure(figsize=(10, 5))
        versions = list(self.report["startup_times"].keys())
        mean_times = [data["mean"] for data in self.report["startup_times"].values()]
        
        plt.bar(versions, mean_times)
        plt.title("Application Startup Time Comparison")
        plt.ylabel("Startup Time (seconds)")
        plt.tight_layout()
        plt.savefig(os.path.join(self.results_dir, "startup_time_comparison.png"))
        plt.close()

    def write_report(self) -> None:
        """Write performance report to JSON."""
        with open(os.path.join(self.results_dir, "performance_report.json"), 'w') as f:
            json.dump(self.report, f, indent=2)

    def generate_report(self) -> None:
        """Generate complete performance report."""
        self.parse_startup_times()
        self.parse_jmeter_results()
        self.generate_charts()
        self.write_report()

def main():
    results_dir = os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "benchmark-results")
    reporter = PerformanceBenchmarkReporter(results_dir)
    reporter.generate_report()
    print(f"Performance report generated in {results_dir}")

if __name__ == "__main__":
    main()
