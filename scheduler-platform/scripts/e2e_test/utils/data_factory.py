"""
Test Data Factory for Cloud Scheduler E2E Tests
"""
import random
import string
import uuid
from typing import Any, Dict, List, Optional


class DataFactory:
    """Base class for data factories."""

    @staticmethod
    def generate_id(prefix: str = "") -> str:
        """Generate a unique ID with optional prefix."""
        unique_id = str(uuid.uuid4())[:8]
        if prefix:
            return f"{prefix}-{unique_id}"
        return unique_id

    @staticmethod
    def random_string(length: int = 8) -> str:
        """Generate a random string."""
        return "".join(random.choices(string.ascii_lowercase + string.digits, k=length))


class WorkloadDataFactory(DataFactory):
    """Factory for creating workload test data."""

    def create_vm_workload(
        self,
        request_cpu: int = 1000,
        request_mem: int = 1073741824,  # 1GB
        request_gpu: int = 0,
        priority: int = 100,
        preemptible: bool = False,
        zone_id: Optional[str] = None,
        labels: Optional[Dict[str, str]] = None,
    ) -> Dict[str, Any]:
        """
        Create a VM workload request.

        Args:
            request_cpu: CPU request in millicores (default: 1000 = 1 core)
            request_mem: Memory request in bytes (default: 1GB)
            request_gpu: GPU request (default: 0)
            priority: Workload priority (default: 100)
            preemptible: Whether workload is preemptible (default: False)
            zone_id: Target zone constraint
            labels: Workload labels

        Returns:
            Workload creation request
        """
        constraints = {}
        if zone_id:
            constraints["zoneId"] = zone_id
        if labels:
            constraints["labels"] = labels

        return {
            "id": self.generate_id("test-vm"),
            "type": "VM",
            "requestCpu": request_cpu,
            "requestMem": request_mem,
            "requestGpu": request_gpu,
            "priority": priority,
            "preemptible": preemptible,
            "constraints": constraints,
        }

    def create_pod_workload(
        self,
        request_cpu: int = 500,
        request_mem: int = 536870912,  # 512MB
        request_gpu: int = 0,
        priority: int = 100,
        preemptible: bool = True,
        zone_id: Optional[str] = None,
        labels: Optional[Dict[str, str]] = None,
        node_affinity: Optional[List[str]] = None,
        node_anti_affinity: Optional[List[str]] = None,
    ) -> Dict[str, Any]:
        """
        Create a Pod workload request.

        Args:
            request_cpu: CPU request in millicores (default: 500 = 0.5 cores)
            request_mem: Memory request in bytes (default: 512MB)
            request_gpu: GPU request (default: 0)
            priority: Workload priority (default: 100)
            preemptible: Whether workload is preemptible (default: True)
            zone_id: Target zone constraint
            labels: Workload labels
            node_affinity: List of node IDs for affinity
            node_anti_affinity: List of node IDs for anti-affinity

        Returns:
            Workload creation request
        """
        constraints = {}
        if zone_id:
            constraints["zoneId"] = zone_id
        if labels:
            constraints["labels"] = labels
        if node_affinity:
            constraints["nodeAffinity"] = node_affinity
        if node_anti_affinity:
            constraints["nodeAntiAffinity"] = node_anti_affinity

        return {
            "id": self.generate_id("test-pod"),
            "type": "POD",
            "requestCpu": request_cpu,
            "requestMem": request_mem,
            "requestGpu": request_gpu,
            "priority": priority,
            "preemptible": preemptible,
            "constraints": constraints,
        }

    def create_high_priority_workload(
        self,
        workload_type: str = "VM",
        request_cpu: int = 2000,
        request_mem: int = 2147483648,  # 2GB
    ) -> Dict[str, Any]:
        """
        Create a high priority workload.

        Args:
            workload_type: Type of workload (VM or POD)
            request_cpu: CPU request in millicores
            request_mem: Memory request in bytes

        Returns:
            Workload creation request
        """
        if workload_type == "VM":
            return self.create_vm_workload(
                request_cpu=request_cpu,
                request_mem=request_mem,
                priority=200,
                preemptible=False,
            )
        else:
            return self.create_pod_workload(
                request_cpu=request_cpu,
                request_mem=request_mem,
                priority=200,
                preemptible=False,
            )

    def create_gpu_workload(
        self,
        workload_type: str = "VM",
        request_cpu: int = 4000,
        request_mem: int = 17179869184,  # 16GB
        request_gpu: int = 1,
    ) -> Dict[str, Any]:
        """
        Create a GPU workload.

        Args:
            workload_type: Type of workload (VM or POD)
            request_cpu: CPU request in millicores
            request_mem: Memory request in bytes
            request_gpu: GPU request

        Returns:
            Workload creation request
        """
        if workload_type == "VM":
            return self.create_vm_workload(
                request_cpu=request_cpu,
                request_mem=request_mem,
                request_gpu=request_gpu,
                priority=150,
            )
        else:
            return self.create_pod_workload(
                request_cpu=request_cpu,
                request_mem=request_mem,
                request_gpu=request_gpu,
                priority=150,
            )

    def create_batch_workloads(
        self,
        count: int = 10,
        workload_type: str = "POD",
        zone_id: Optional[str] = None,
    ) -> List[Dict[str, Any]]:
        """
        Create a batch of workloads for load testing.

        Args:
            count: Number of workloads to create
            workload_type: Type of workloads (VM or POD)
            zone_id: Target zone constraint

        Returns:
            List of workload creation requests
        """
        workloads = []
        for i in range(count):
            if workload_type == "VM":
                workload = self.create_vm_workload(
                    request_cpu=random.choice([500, 1000, 2000, 4000]),
                    request_mem=random.choice([
                        536870912,   # 512MB
                        1073741824,  # 1GB
                        2147483648,  # 2GB
                        4294967296,  # 4GB
                    ]),
                    zone_id=zone_id,
                )
            else:
                workload = self.create_pod_workload(
                    request_cpu=random.choice([250, 500, 1000]),
                    request_mem=random.choice([
                        134217728,   # 128MB
                        268435456,   # 256MB
                        536870912,   # 512MB
                        1073741824,  # 1GB
                    ]),
                    zone_id=zone_id,
                )
            workloads.append(workload)
        return workloads


class NodeDataFactory(DataFactory):
    """Factory for creating node test data."""

    def create_compute_node(
        self,
        zone_id: str,
        capacity_cpu: int = 16000,  # 16 cores
        capacity_mem: int = 68719476736,  # 64GB
        capacity_gpu: int = 0,
        labels: Optional[Dict[str, str]] = None,
        taints: Optional[List[Dict[str, str]]] = None,
    ) -> Dict[str, Any]:
        """
        Create a compute node registration request.

        Args:
            zone_id: Zone ID for the node
            capacity_cpu: CPU capacity in millicores
            capacity_mem: Memory capacity in bytes
            capacity_gpu: GPU capacity
            labels: Node labels
            taints: Node taints

        Returns:
            Node registration request
        """
        return {
            "id": self.generate_id("node"),
            "zoneId": zone_id,
            "type": "COMPUTE",
            "capacityCpu": capacity_cpu,
            "capacityMem": capacity_mem,
            "capacityGpu": capacity_gpu,
            "labels": labels or {},
            "taints": taints or [],
        }

    def create_gpu_node(
        self,
        zone_id: str,
        capacity_cpu: int = 32000,  # 32 cores
        capacity_mem: int = 137438953472,  # 128GB
        capacity_gpu: int = 8,
        labels: Optional[Dict[str, str]] = None,
    ) -> Dict[str, Any]:
        """
        Create a GPU node registration request.

        Args:
            zone_id: Zone ID for the node
            capacity_cpu: CPU capacity in millicores
            capacity_mem: Memory capacity in bytes
            capacity_gpu: GPU capacity
            labels: Node labels

        Returns:
            Node registration request
        """
        gpu_labels = {"gpu": "true", "gpu-type": "nvidia"}
        if labels:
            gpu_labels.update(labels)

        return {
            "id": self.generate_id("gpu-node"),
            "zoneId": zone_id,
            "type": "GPU",
            "capacityCpu": capacity_cpu,
            "capacityMem": capacity_mem,
            "capacityGpu": capacity_gpu,
            "labels": gpu_labels,
            "taints": [
                {"key": "gpu", "value": "true", "effect": "NO_SCHEDULE"}
            ],
        }

    def create_high_mem_node(
        self,
        zone_id: str,
        capacity_cpu: int = 32000,  # 32 cores
        capacity_mem: int = 274877906944,  # 256GB
    ) -> Dict[str, Any]:
        """
        Create a high memory node registration request.

        Args:
            zone_id: Zone ID for the node
            capacity_cpu: CPU capacity in millicores
            capacity_mem: Memory capacity in bytes

        Returns:
            Node registration request
        """
        return {
            "id": self.generate_id("highmem-node"),
            "zoneId": zone_id,
            "type": "HIGH_MEM",
            "capacityCpu": capacity_cpu,
            "capacityMem": capacity_mem,
            "capacityGpu": 0,
            "labels": {"high-mem": "true"},
            "taints": [],
        }

    def create_node_heartbeat(
        self,
        allocated_cpu: int = 0,
        allocated_mem: int = 0,
        allocated_gpu: int = 0,
    ) -> Dict[str, Any]:
        """
        Create a node heartbeat request.

        Args:
            allocated_cpu: Currently allocated CPU in millicores
            allocated_mem: Currently allocated memory in bytes
            allocated_gpu: Currently allocated GPU

        Returns:
            Heartbeat request
        """
        return {
            "allocatedCpu": allocated_cpu,
            "allocatedMem": allocated_mem,
            "allocatedGpu": allocated_gpu,
            "timestamp": None,  # Will be set by server
        }


class ZoneDataFactory(DataFactory):
    """Factory for zone-related test data."""

    def create_zone_capacity(
        self,
        zone_id: str,
        total_cpu: int = 160000,  # 160 cores
        total_mem: int = 687194767360,  # 640GB
        total_gpu: int = 0,
    ) -> Dict[str, Any]:
        """
        Create zone capacity data.

        Args:
            zone_id: Zone ID
            total_cpu: Total CPU in millicores
            total_mem: Total memory in bytes
            total_gpu: Total GPU

        Returns:
            Zone capacity data
        """
        return {
            "zoneId": zone_id,
            "totalCpu": total_cpu,
            "totalMem": total_mem,
            "totalGpu": total_gpu,
            "allocatedCpu": 0,
            "allocatedMem": 0,
            "allocatedGpu": 0,
        }


class ScoringWeightsDataFactory(DataFactory):
    """Factory for scoring weights test data."""

    def create_scoring_weights(
        self,
        name: str = "test-weights",
        cpu_weight: float = 0.30,
        mem_weight: float = 0.30,
        cost_weight: float = 0.20,
        affinity_weight: float = 0.10,
        anti_affinity_weight: float = 0.10,
        workload_type: Optional[str] = None,
    ) -> Dict[str, Any]:
        """
        Create scoring weights configuration.

        Args:
            name: Configuration name
            cpu_weight: CPU weight (0.0-1.0)
            mem_weight: Memory weight (0.0-1.0)
            cost_weight: Cost weight (0.0-1.0)
            affinity_weight: Affinity weight (0.0-1.0)
            anti_affinity_weight: Anti-affinity weight (0.0-1.0)
            workload_type: Optional workload type for specific weights

        Returns:
            Scoring weights configuration
        """
        return {
            "name": name,
            "cpuWeight": cpu_weight,
            "memWeight": mem_weight,
            "costWeight": cost_weight,
            "affinityWeight": affinity_weight,
            "antiAffinityWeight": anti_affinity_weight,
            "workloadType": workload_type,
            "isActive": False,
        }


class ScalePolicyDataFactory(DataFactory):
    """Factory for scale policy test data."""

    def create_scale_policy(
        self,
        zone_id: str,
        critical_scale_count: int = 3,
        pressure_scale_count: int = 1,
        pressure_threshold_minutes: int = 10,
        max_nodes: int = 100,
        node_spec_cpu: int = 16000,
        node_spec_mem: int = 68719476736,
        node_spec_gpu: int = 0,
        cooldown_minutes: int = 5,
    ) -> Dict[str, Any]:
        """
        Create scale policy configuration.

        Args:
            zone_id: Zone ID
            critical_scale_count: Number of nodes to add on critical scale
            pressure_scale_count: Number of nodes to add on pressure scale
            pressure_threshold_minutes: Threshold for pressure scale
            max_nodes: Maximum number of nodes
            node_spec_cpu: CPU spec for new nodes in millicores
            node_spec_mem: Memory spec for new nodes in bytes
            node_spec_gpu: GPU spec for new nodes
            cooldown_minutes: Cooldown period between scale events

        Returns:
            Scale policy configuration
        """
        return {
            "zoneId": zone_id,
            "enabled": True,
            "criticalScaleCount": critical_scale_count,
            "pressureScaleCount": pressure_scale_count,
            "pressureThresholdMinutes": pressure_threshold_minutes,
            "maxNodes": max_nodes,
            "nodeSpecCpu": node_spec_cpu,
            "nodeSpecMem": node_spec_mem,
            "nodeSpecGpu": node_spec_gpu,
            "cooldownMinutes": cooldown_minutes,
        }