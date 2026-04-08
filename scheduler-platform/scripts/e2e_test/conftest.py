"""
Pytest configuration and fixtures for E2E tests
"""
import os
import pytest
from utils.http_client import SchedulerHttpClient


# Configuration from environment variables
BASE_URL = os.getenv("SCHEDULER_BASE_URL", "http://localhost:8080")
ADMIN_URL = os.getenv("SCHEDULER_ADMIN_URL", "http://localhost:8081")


@pytest.fixture(scope="session")
def base_url():
    """Base URL for the scheduler API gateway."""
    return BASE_URL


@pytest.fixture(scope="session")
def admin_url():
    """Admin service URL."""
    return ADMIN_URL


@pytest.fixture(scope="session")
def http_client(base_url):
    """HTTP client for scheduler API."""
    client = SchedulerHttpClient(base_url)
    yield client
    # Cleanup: cancel any pending workloads
    client.cleanup_test_workloads()


@pytest.fixture(scope="session")
def admin_client(admin_url):
    """HTTP client for admin API."""
    return SchedulerHttpClient(admin_url)


@pytest.fixture
def workload_request():
    """Factory fixture for creating workload requests."""
    from utils.data_factory import WorkloadDataFactory
    factory = WorkloadDataFactory()
    return factory


@pytest.fixture
def node_request():
    """Factory fixture for creating node requests."""
    from utils.data_factory import NodeDataFactory
    factory = NodeDataFactory()
    return factory


@pytest.fixture(autouse=True)
def test_context(request):
    """Automatically inject test context for logging and tracing."""
    test_name = request.node.name
    print(f"\n[TEST START] {test_name}")
    yield
    print(f"\n[TEST END] {test_name}")


@pytest.fixture(scope="session")
def test_zone():
    """Provide a test zone ID for testing."""
    return "test-zone-001"


@pytest.fixture
def cleanup_workloads(http_client):
    """Fixture to track and cleanup created workloads."""
    created_workload_ids = []

    def track(workload_id):
        created_workload_ids.append(workload_id)
        return workload_id

    yield track

    # Cleanup after test
    for workload_id in created_workload_ids:
        try:
            http_client.delete_workload(workload_id)
        except Exception as e:
            print(f"Warning: Failed to cleanup workload {workload_id}: {e}")


@pytest.fixture
def cleanup_nodes(http_client):
    """Fixture to track and cleanup created nodes."""
    created_node_ids = []

    def track(node_id):
        created_node_ids.append(node_id)
        return node_id

    yield track

    # Cleanup after test
    for node_id in created_node_ids:
        try:
            http_client.delete_node(node_id)
        except Exception as e:
            print(f"Warning: Failed to cleanup node {node_id}: {e}")


# Pytest configuration
def pytest_configure(config):
    """Configure pytest with custom markers."""
    config.addinivalue_line(
        "markers", "smoke: mark test as smoke test"
    )
    config.addinivalue_line(
        "markers", "integration: mark test as integration test"
    )
    config.addinivalue_line(
        "markers", "slow: mark test as slow running"
    )
    config.addinivalue_line(
        "markers", "admin: mark test as admin API test"
    )


def pytest_html_report_title(report):
    """Set the HTML report title."""
    report.title = "Cloud Scheduler E2E Test Report"


def pytest_html_results_table_header(cells):
    """Customize HTML report table headers."""
    cells.insert(2, "<th>Description</th>")


def pytest_html_results_table_row(report, cells):
    """Add description column to HTML report."""
    cells.insert(2, f"<td>{report.description}</td>")


@pytest.hookimpl(hookwrapper=True)
def pytest_runtest_makereport(item, call):
    """Add description to test report."""
    outcome = yield
    report = outcome.get_result()
    report.description = item.function.__doc__