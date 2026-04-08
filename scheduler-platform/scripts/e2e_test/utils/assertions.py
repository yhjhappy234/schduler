"""
Custom assertions for Cloud Scheduler E2E Tests
"""
from typing import Any, Dict, List, Optional


class SchedulerAssertions:
    """Custom assertion methods for scheduler tests."""

    @staticmethod
    def assert_success_response(response: Dict, message: str = "API call should succeed") -> None:
        """
        Assert that the API response indicates success.

        Args:
            response: API response dictionary
            message: Custom error message
        """
        assert response is not None, f"{message}: Response is None"
        assert "code" in response, f"{message}: Response missing 'code' field"
        assert response["code"] == 200, (
            f"{message}: Expected code 200, got {response['code']}. "
            f"Message: {response.get('message', 'N/A')}"
        )

    @staticmethod
    def assert_error_response(
        response: Dict,
        expected_code: Optional[int] = None,
        message: str = "API call should fail"
    ) -> None:
        """
        Assert that the API response indicates an error.

        Args:
            response: API response dictionary
            expected_code: Expected error code (optional)
            message: Custom error message
        """
        assert response is not None, f"{message}: Response is None"
        assert "code" in response, f"{message}: Response missing 'code' field"
        assert response["code"] != 200, f"{message}: Expected error but got success"
        if expected_code is not None:
            assert response["code"] == expected_code, (
                f"{message}: Expected code {expected_code}, got {response['code']}"
            )

    @staticmethod
    def assert_response_has_data(response: Dict, message: str = "Response should have data") -> None:
        """
        Assert that the API response contains data.

        Args:
            response: API response dictionary
            message: Custom error message
        """
        SchedulerAssertions.assert_success_response(response, message)
        assert "data" in response, f"{message}: Response missing 'data' field"
        assert response["data"] is not None, f"{message}: Data field is None"

    @staticmethod
    def assert_workload_created(response: Dict, workload_id: str) -> None:
        """
        Assert that a workload was created successfully.

        Args:
            response: API response dictionary
            workload_id: Expected workload ID
        """
        SchedulerAssertions.assert_response_has_data(response, "Workload creation should succeed")
        data = response["data"]
        assert data["id"] == workload_id, f"Workload ID mismatch: expected {workload_id}, got {data.get('id')}"
        assert data["status"] == "PENDING", f"New workload should be PENDING, got {data.get('status')}"

    @staticmethod
    def assert_workload_status(response: Dict, expected_status: str) -> None:
        """
        Assert that workload has expected status.

        Args:
            response: API response dictionary
            expected_status: Expected workload status
        """
        SchedulerAssertions.assert_response_has_data(response, "Workload query should succeed")
        data = response["data"]
        actual_status = data.get("status")
        assert actual_status == expected_status, (
            f"Workload status mismatch: expected {expected_status}, got {actual_status}"
        )

    @staticmethod
    def assert_workload_has_resources(
        response: Dict,
        expected_cpu: Optional[int] = None,
        expected_mem: Optional[int] = None,
        expected_gpu: Optional[int] = None,
    ) -> None:
        """
        Assert that workload has expected resources.

        Args:
            response: API response dictionary
            expected_cpu: Expected CPU in millicores
            expected_mem: Expected memory in bytes
            expected_gpu: Expected GPU count
        """
        SchedulerAssertions.assert_response_has_data(response, "Workload query should succeed")
        data = response["data"]

        if expected_cpu is not None:
            assert data.get("requestCpu") == expected_cpu, (
                f"CPU mismatch: expected {expected_cpu}, got {data.get('requestCpu')}"
            )
        if expected_mem is not None:
            assert data.get("requestMem") == expected_mem, (
                f"Memory mismatch: expected {expected_mem}, got {data.get('requestMem')}"
            )
        if expected_gpu is not None:
            assert data.get("requestGpu") == expected_gpu, (
                f"GPU mismatch: expected {expected_gpu}, got {data.get('requestGpu')}"
            )

    @staticmethod
    def assert_node_registered(response: Dict, node_id: str) -> None:
        """
        Assert that a node was registered successfully.

        Args:
            response: API response dictionary
            node_id: Expected node ID
        """
        SchedulerAssertions.assert_response_has_data(response, "Node registration should succeed")
        data = response["data"]
        assert data["id"] == node_id, f"Node ID mismatch: expected {node_id}, got {data.get('id')}"
        assert data["status"] == "READY", f"New node should be READY, got {data.get('status')}"

    @staticmethod
    def assert_node_status(response: Dict, expected_status: str) -> None:
        """
        Assert that node has expected status.

        Args:
            response: API response dictionary
            expected_status: Expected node status
        """
        SchedulerAssertions.assert_response_has_data(response, "Node query should succeed")
        data = response["data"]
        actual_status = data.get("status")
        assert actual_status == expected_status, (
            f"Node status mismatch: expected {expected_status}, got {actual_status}"
        )

    @staticmethod
    def assert_node_has_capacity(
        response: Dict,
        expected_cpu: Optional[int] = None,
        expected_mem: Optional[int] = None,
        expected_gpu: Optional[int] = None,
    ) -> None:
        """
        Assert that node has expected capacity.

        Args:
            response: API response dictionary
            expected_cpu: Expected CPU capacity in millicores
            expected_mem: Expected memory capacity in bytes
            expected_gpu: Expected GPU capacity
        """
        SchedulerAssertions.assert_response_has_data(response, "Node query should succeed")
        data = response["data"]

        if expected_cpu is not None:
            assert data.get("capacityCpu") == expected_cpu, (
                f"CPU capacity mismatch: expected {expected_cpu}, got {data.get('capacityCpu')}"
            )
        if expected_mem is not None:
            assert data.get("capacityMem") == expected_mem, (
                f"Memory capacity mismatch: expected {expected_mem}, got {data.get('capacityMem')}"
            )
        if expected_gpu is not None:
            assert data.get("capacityGpu") == expected_gpu, (
                f"GPU capacity mismatch: expected {expected_gpu}, got {data.get('capacityGpu')}"
            )

    @staticmethod
    def assert_binding_created(response: Dict, workload_id: str) -> None:
        """
        Assert that a binding was created successfully.

        Args:
            response: API response dictionary
            workload_id: Expected workload ID
        """
        SchedulerAssertions.assert_response_has_data(response, "Binding creation should succeed")
        data = response["data"]
        assert data["workloadId"] == workload_id, (
            f"Binding workload ID mismatch: expected {workload_id}, got {data.get('workloadId')}"
        )

    @staticmethod
    def assert_binding_status(response: Dict, expected_status: str) -> None:
        """
        Assert that binding has expected status.

        Args:
            response: API response dictionary
            expected_status: Expected binding status
        """
        SchedulerAssertions.assert_response_has_data(response, "Binding query should succeed")
        data = response["data"]
        actual_status = data.get("status")
        assert actual_status == expected_status, (
            f"Binding status mismatch: expected {expected_status}, got {actual_status}"
        )

    @staticmethod
    def assert_zone_capacity(
        response: Dict,
        min_available_cpu: Optional[int] = None,
        min_available_mem: Optional[int] = None,
        min_available_gpu: Optional[int] = None,
    ) -> None:
        """
        Assert that zone has minimum available capacity.

        Args:
            response: API response dictionary
            min_available_cpu: Minimum available CPU in millicores
            min_available_mem: Minimum available memory in bytes
            min_available_gpu: Minimum available GPU
        """
        SchedulerAssertions.assert_response_has_data(response, "Zone capacity query should succeed")
        data = response["data"]

        if min_available_cpu is not None:
            assert data.get("availableCpu", 0) >= min_available_cpu, (
                f"Available CPU {data.get('availableCpu')} is less than minimum {min_available_cpu}"
            )
        if min_available_mem is not None:
            assert data.get("availableMem", 0) >= min_available_mem, (
                f"Available memory {data.get('availableMem')} is less than minimum {min_available_mem}"
            )
        if min_available_gpu is not None:
            assert data.get("availableGpu", 0) >= min_available_gpu, (
                f"Available GPU {data.get('availableGpu')} is less than minimum {min_available_gpu}"
            )

    @staticmethod
    def assert_paginated_response(
        response: Dict,
        expected_page: Optional[int] = None,
        expected_size: Optional[int] = None,
        min_total_elements: int = 0,
    ) -> None:
        """
        Assert that response is a valid paginated response.

        Args:
            response: API response dictionary
            expected_page: Expected page number
            expected_size: Expected page size
            min_total_elements: Minimum expected total elements
        """
        SchedulerAssertions.assert_response_has_data(response, "Paginated query should succeed")
        data = response["data"]

        assert "content" in data, "Paginated response missing 'content' field"
        assert "totalElements" in data, "Paginated response missing 'totalElements' field"
        assert "totalPages" in data, "Paginated response missing 'totalPages' field"

        if expected_page is not None:
            assert data.get("number") == expected_page, (
                f"Page number mismatch: expected {expected_page}, got {data.get('number')}"
            )
        if expected_size is not None:
            assert data.get("size") == expected_size, (
                f"Page size mismatch: expected {expected_size}, got {data.get('size')}"
            )

        assert data.get("totalElements", 0) >= min_total_elements, (
            f"Total elements {data.get('totalElements')} is less than minimum {min_total_elements}"
        )

    @staticmethod
    def assert_list_contains_item(
        items: List[Dict],
        key: str,
        expected_value: Any,
        message: str = "List should contain item"
    ) -> None:
        """
        Assert that a list contains an item with specified key-value pair.

        Args:
            items: List of dictionaries
            key: Key to check
            expected_value: Expected value
            message: Custom error message
        """
        for item in items:
            if item.get(key) == expected_value:
                return
        raise AssertionError(
            f"{message}: No item with {key}={expected_value} found in list"
        )

    @staticmethod
    def assert_timestamp_within_range(
        timestamp: str,
        before_time: str,
        after_time: str,
        message: str = "Timestamp should be within range"
    ) -> None:
        """
        Assert that a timestamp is within expected range.

        Args:
            timestamp: Timestamp to check (ISO format)
            before_time: Upper bound timestamp
            after_time: Lower bound timestamp
            message: Custom error message
        """
        from datetime import datetime

        ts = datetime.fromisoformat(timestamp.replace("Z", "+00:00"))
        before = datetime.fromisoformat(before_time.replace("Z", "+00:00"))
        after = datetime.fromisoformat(after_time.replace("Z", "+00:00"))

        assert after <= ts <= before, (
            f"{message}: Timestamp {timestamp} not in range [{after_time}, {before_time}]"
        )


# Convenience function to create assertion helper
def assert_response(response: Dict) -> SchedulerAssertions:
    """
    Create assertion helper for a response.

    Args:
        response: API response dictionary

    Returns:
        SchedulerAssertions instance
    """
    return SchedulerAssertions()