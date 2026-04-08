"""
HTTP Client for Cloud Scheduler API
"""
import json
import time
from typing import Any, Dict, List, Optional

import requests
from requests.adapters import HTTPAdapter
from urllib3.util.retry import Retry


class SchedulerHttpClient:
    """HTTP client for interacting with the Cloud Scheduler API."""

    def __init__(self, base_url: str, timeout: int = 30, max_retries: int = 3):
        """
        Initialize the HTTP client.

        Args:
            base_url: Base URL for the scheduler API
            timeout: Request timeout in seconds
            max_retries: Maximum number of retry attempts
        """
        self.base_url = base_url.rstrip("/")
        self.timeout = timeout

        # Configure session with retry strategy
        self.session = requests.Session()
        retry_strategy = Retry(
            total=max_retries,
            backoff_factor=0.5,
            status_forcelist=[429, 500, 502, 503, 504],
        )
        adapter = HTTPAdapter(max_retries=retry_strategy)
        self.session.mount("http://", adapter)
        self.session.mount("https://", adapter)

        # Default headers
        self.session.headers.update({
            "Content-Type": "application/json",
            "Accept": "application/json",
        })

    def _request(
        self,
        method: str,
        path: str,
        params: Optional[Dict] = None,
        json_data: Optional[Dict] = None,
        headers: Optional[Dict] = None,
    ) -> Dict[str, Any]:
        """
        Make an HTTP request.

        Args:
            method: HTTP method (GET, POST, PUT, DELETE)
            path: API path
            params: Query parameters
            json_data: JSON body
            headers: Additional headers

        Returns:
            Response JSON data

        Raises:
            requests.HTTPError: On HTTP errors
        """
        url = f"{self.base_url}{path}"
        request_headers = dict(self.session.headers)
        if headers:
            request_headers.update(headers)

        response = self.session.request(
            method=method,
            url=url,
            params=params,
            json=json_data,
            headers=request_headers,
            timeout=self.timeout,
        )
        response.raise_for_status()
        return response.json()

    # ==================== Workload API ====================

    def create_workload(self, workload_data: Dict) -> Dict:
        """
        Create a new workload.

        Args:
            workload_data: Workload creation request

        Returns:
            Created workload response
        """
        return self._request("POST", "/api/v1/workloads", json_data=workload_data)

    def get_workload(self, workload_id: str) -> Dict:
        """
        Get workload by ID.

        Args:
            workload_id: Workload ID

        Returns:
            Workload details
        """
        return self._request("GET", f"/api/v1/workloads/{workload_id}")

    def list_workloads(
        self,
        status: Optional[str] = None,
        workload_type: Optional[str] = None,
        page: int = 0,
        size: int = 20,
    ) -> Dict:
        """
        List workloads with optional filters.

        Args:
            status: Filter by status
            workload_type: Filter by type (VM, POD)
            page: Page number
            size: Page size

        Returns:
            Paginated workload list
        """
        params = {"page": page, "size": size}
        if status:
            params["status"] = status
        if workload_type:
            params["type"] = workload_type
        return self._request("GET", "/api/v1/workloads", params=params)

    def delete_workload(self, workload_id: str) -> Dict:
        """
        Delete a workload.

        Args:
            workload_id: Workload ID

        Returns:
            Deletion response
        """
        return self._request("DELETE", f"/api/v1/workloads/{workload_id}")

    def cancel_workload(self, workload_id: str) -> Dict:
        """
        Cancel a pending workload.

        Args:
            workload_id: Workload ID

        Returns:
            Cancellation response
        """
        return self._request("POST", f"/api/v1/workloads/{workload_id}/cancel")

    # ==================== Node API ====================

    def register_node(self, node_data: Dict) -> Dict:
        """
        Register a new node.

        Args:
            node_data: Node registration request

        Returns:
            Registered node response
        """
        return self._request("POST", "/api/v1/nodes", json_data=node_data)

    def get_node(self, node_id: str) -> Dict:
        """
        Get node by ID.

        Args:
            node_id: Node ID

        Returns:
            Node details
        """
        return self._request("GET", f"/api/v1/nodes/{node_id}")

    def list_nodes(
        self,
        zone_id: Optional[str] = None,
        status: Optional[str] = None,
        page: int = 0,
        size: int = 20,
    ) -> Dict:
        """
        List nodes with optional filters.

        Args:
            zone_id: Filter by zone
            status: Filter by status
            page: Page number
            size: Page size

        Returns:
            Paginated node list
        """
        params = {"page": page, "size": size}
        if zone_id:
            params["zoneId"] = zone_id
        if status:
            params["status"] = status
        return self._request("GET", "/api/v1/nodes", params=params)

    def update_node_status(self, node_id: str, status: str) -> Dict:
        """
        Update node status.

        Args:
            node_id: Node ID
            status: New status

        Returns:
            Updated node response
        """
        return self._request(
            "PUT",
            f"/api/v1/nodes/{node_id}/status",
            json_data={"status": status},
        )

    def heartbeat(self, node_id: str, resource_usage: Dict) -> Dict:
        """
        Send node heartbeat.

        Args:
            node_id: Node ID
            resource_usage: Current resource usage

        Returns:
            Heartbeat response
        """
        return self._request(
            "POST",
            f"/api/v1/nodes/{node_id}/heartbeat",
            json_data=resource_usage,
        )

    def delete_node(self, node_id: str) -> Dict:
        """
        Delete a node.

        Args:
            node_id: Node ID

        Returns:
            Deletion response
        """
        return self._request("DELETE", f"/api/v1/nodes/{node_id}")

    # ==================== Zone API ====================

    def get_zone(self, zone_id: str) -> Dict:
        """
        Get zone by ID.

        Args:
            zone_id: Zone ID

        Returns:
            Zone details
        """
        return self._request("GET", f"/api/v1/zones/{zone_id}")

    def list_zones(self, page: int = 0, size: int = 20) -> Dict:
        """
        List all zones.

        Args:
            page: Page number
            size: Page size

        Returns:
            Paginated zone list
        """
        return self._request("GET", "/api/v1/zones", params={"page": page, "size": size})

    def get_zone_capacity(self, zone_id: str) -> Dict:
        """
        Get zone capacity.

        Args:
            zone_id: Zone ID

        Returns:
            Zone capacity details
        """
        return self._request("GET", f"/api/v1/zones/{zone_id}/capacity")

    # ==================== Scheduling API ====================

    def get_bindings(
        self,
        workload_id: Optional[str] = None,
        node_id: Optional[str] = None,
        status: Optional[str] = None,
        page: int = 0,
        size: int = 20,
    ) -> Dict:
        """
        List bindings with optional filters.

        Args:
            workload_id: Filter by workload ID
            node_id: Filter by node ID
            status: Filter by status
            page: Page number
            size: Page size

        Returns:
            Paginated binding list
        """
        params = {"page": page, "size": size}
        if workload_id:
            params["workloadId"] = workload_id
        if node_id:
            params["nodeId"] = node_id
        if status:
            params["status"] = status
        return self._request("GET", "/api/v1/bindings", params=params)

    def confirm_binding(self, binding_id: str) -> Dict:
        """
        Confirm a binding.

        Args:
            binding_id: Binding ID

        Returns:
            Confirmation response
        """
        return self._request("POST", f"/api/v1/bindings/{binding_id}/confirm")

    def complete_binding(self, binding_id: str) -> Dict:
        """
        Complete a binding.

        Args:
            binding_id: Binding ID

        Returns:
            Completion response
        """
        return self._request("POST", f"/api/v1/bindings/{binding_id}/complete")

    # ==================== Admin API ====================

    def get_scoring_weights(self) -> Dict:
        """Get all scoring weights configurations."""
        return self._request("GET", "/api/v1/admin/scoring-weights")

    def update_scoring_weights(self, weights_id: str, weights_data: Dict) -> Dict:
        """
        Update scoring weights.

        Args:
            weights_id: Weights configuration ID
            weights_data: New weights data

        Returns:
            Updated weights response
        """
        return self._request(
            "PUT",
            f"/api/v1/admin/scoring-weights/{weights_id}",
            json_data=weights_data,
        )

    def get_scale_policies(self, zone_id: Optional[str] = None) -> Dict:
        """
        Get scale policies.

        Args:
            zone_id: Filter by zone ID

        Returns:
            Scale policies
        """
        params = {}
        if zone_id:
            params["zoneId"] = zone_id
        return self._request("GET", "/api/v1/admin/scale-policies", params=params)

    def update_scale_policy(self, policy_id: str, policy_data: Dict) -> Dict:
        """
        Update scale policy.

        Args:
            policy_id: Policy ID
            policy_data: New policy data

        Returns:
            Updated policy response
        """
        return self._request(
            "PUT",
            f"/api/v1/admin/scale-policies/{policy_id}",
            json_data=policy_data,
        )

    # ==================== Utility Methods ====================

    def wait_for_workload_status(
        self,
        workload_id: str,
        expected_status: str,
        timeout: int = 60,
        interval: int = 2,
    ) -> Dict:
        """
        Wait for workload to reach expected status.

        Args:
            workload_id: Workload ID
            expected_status: Expected status
            timeout: Timeout in seconds
            interval: Polling interval in seconds

        Returns:
            Final workload state

        Raises:
            TimeoutError: If timeout is reached
        """
        start_time = time.time()
        while time.time() - start_time < timeout:
            response = self.get_workload(workload_id)
            if response.get("data", {}).get("status") == expected_status:
                return response
            time.sleep(interval)

        raise TimeoutError(
            f"Workload {workload_id} did not reach status {expected_status} within {timeout}s"
        )

    def cleanup_test_workloads(self):
        """Cleanup any test workloads that may have been left behind."""
        try:
            response = self.list_workloads(status="PENDING", size=100)
            workloads = response.get("data", {}).get("content", [])
            for workload in workloads:
                if workload.get("id", "").startswith("test-"):
                    try:
                        self.cancel_workload(workload["id"])
                    except Exception:
                        pass
        except Exception:
            pass

    def health_check(self) -> bool:
        """
        Check API health.

        Returns:
            True if healthy, False otherwise
        """
        try:
            response = self._request("GET", "/actuator/health")
            return response.get("status") == "UP"
        except Exception:
            return False