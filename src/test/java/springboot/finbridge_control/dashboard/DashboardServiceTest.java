package springboot.finbridge_control.dashboard;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DashboardServiceTest {

    @Autowired
    private DashboardService dashboardService;

    @Test
    void dashboardPayloadContainsPrototypeScope() {
        DashboardPayload payload = dashboardService.getDashboard();

        assertThat(payload.projectName()).isEqualTo("FinBridge Control");
        assertThat(payload.interfaces()).hasSize(6);
        assertThat(payload.protocolGuides()).hasSize(5);
        assertThat(payload.nextPhaseItems()).isNotEmpty();
    }
}
