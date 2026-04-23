package springboot.finbridge_control.dashboard;

import java.util.List;

public record DashboardPayload(
        String projectName,
        String objective,
        String primaryScope,
        String expansionScope,
        KpiSnapshot kpis,
        List<InterfaceChannel> interfaces,
        List<ProtocolGuide> protocolGuides,
        List<NextPhaseItem> nextPhaseItems
) {
}
