package springboot.finbridge_control.dashboard;

public record KpiSnapshot(
        int totalInterfaces,
        int stableInterfaces,
        int warningInterfaces,
        int failedInterfaces,
        int todayTransactions,
        double averageSuccessRate
) {
}
