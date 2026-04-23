async function loadDashboard() {
    const response = await fetch("/api/dashboard");
    const data = await response.json();

    renderKpis(data.kpis);
    renderInterfaces(data.interfaces);
    renderProtocols(data.protocolGuides);
    renderRoadmap(data.nextPhaseItems);
}

function renderKpis(kpis) {
    const container = document.getElementById("kpis");
    const items = [
        ["총 인터페이스", `${kpis.totalInterfaces}개`],
        ["정상", `${kpis.stableInterfaces}개`],
        ["주의", `${kpis.warningInterfaces}개`],
        ["장애", `${kpis.failedInterfaces}개`],
        ["오늘 처리량", `${kpis.todayTransactions.toLocaleString()}건`],
        ["평균 성공률", `${kpis.averageSuccessRate.toFixed(1)}%`]
    ];

    container.innerHTML = items.map(([label, value]) => `
        <article class="card kpi-card">
            <div class="kpi-label">${label}</div>
            <div class="kpi-value">${value}</div>
        </article>
    `).join("");
}

function renderInterfaces(interfaces) {
    const table = document.getElementById("interface-table");
    table.innerHTML = interfaces.map(item => `
        <tr>
            <td>
                <strong>${item.name}</strong>
                <span class="subtle">${item.ownerTeam} · ${item.businessDomain}</span>
            </td>
            <td>${item.internalSystem}</td>
            <td>${item.externalPartner}</td>
            <td>${formatProtocol(item.protocol)}</td>
            <td><span class="status-badge ${statusClass(item.status)}">${formatStatus(item.status)}</span></td>
            <td>${item.successRate.toFixed(1)}%</td>
            <td>${item.averageLatencyMs === 0 ? "-" : `${item.averageLatencyMs}ms`}</td>
            <td>${item.lastExecutionAt}</td>
        </tr>
    `).join("");
}

function renderProtocols(protocols) {
    const container = document.getElementById("protocol-list");
    container.innerHTML = protocols.map(item => `
        <article class="protocol-card">
            <h3>${item.label} <span class="subtle">(${item.code})</span></h3>
            <p>${item.meaning}</p>
            <p><strong>예시:</strong> ${item.example}</p>
        </article>
    `).join("");
}

function renderRoadmap(items) {
    const container = document.getElementById("roadmap-list");
    container.innerHTML = items.map(item => `
        <article class="roadmap-card">
            <h3>${item.title}</h3>
            <p>${item.description}</p>
            <p><strong>준비도:</strong> ${item.readiness}</p>
        </article>
    `).join("");
}

function formatProtocol(protocol) {
    return protocol.replace("_", " ");
}

function formatStatus(status) {
    const labels = {
        RUNNING: "정상",
        WARNING: "주의",
        FAILED: "장애",
        PAUSED: "중지"
    };
    return labels[status] || status;
}

function statusClass(status) {
    const classes = {
        RUNNING: "running",
        WARNING: "warning",
        FAILED: "failed",
        PAUSED: "paused"
    };
    return classes[status] || "paused";
}

loadDashboard().catch(error => {
    console.error("Dashboard loading failed", error);
    document.getElementById("kpis").innerHTML = `
        <article class="card kpi-card">
            <div class="kpi-label">오류</div>
            <div class="kpi-value">데이터 로드 실패</div>
        </article>
    `;
});
