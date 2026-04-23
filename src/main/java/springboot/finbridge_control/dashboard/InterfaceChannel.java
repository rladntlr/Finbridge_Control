package springboot.finbridge_control.dashboard;

public record InterfaceChannel(
        long id,
        String name,
        String internalSystem,
        String externalPartner,
        ProtocolType protocol,
        InterfaceStatus status,
        double successRate,
        int averageLatencyMs,
        String lastExecutionAt,
        String ownerTeam,
        String businessDomain
) {
}
