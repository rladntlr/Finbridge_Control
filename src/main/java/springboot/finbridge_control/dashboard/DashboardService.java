package springboot.finbridge_control.dashboard;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    public DashboardPayload getDashboard() {
        List<InterfaceChannel> interfaces = List.of(
                new InterfaceChannel(101L, "청약 REST 게이트웨이", "Core Insurance", "제휴 GA", ProtocolType.REST_API,
                        InterfaceStatus.RUNNING, 99.8, 180, "2026-04-22 22:34", "채널연계팀", "청약"),
                new InterfaceChannel(102L, "금감원 보고 SOAP 연계", "Compliance Hub", "금감원", ProtocolType.SOAP,
                        InterfaceStatus.WARNING, 97.1, 540, "2026-04-22 22:28", "대외연계팀", "대외보고"),
                new InterfaceChannel(103L, "계정계 MQ 이벤트 브릿지", "Policy Admin", "내부 정산계", ProtocolType.MQ,
                        InterfaceStatus.RUNNING, 99.4, 95, "2026-04-22 22:36", "플랫폼운영팀", "계약/정산"),
                new InterfaceChannel(104L, "일마감 Batch 송신", "Batch Scheduler", "DW", ProtocolType.BATCH,
                        InterfaceStatus.PAUSED, 100.0, 0, "2026-04-21 23:55", "정보계운영팀", "배치"),
                new InterfaceChannel(105L, "보험금 SFTP 파일수신", "Claim System", "손해사정사", ProtocolType.SFTP,
                        InterfaceStatus.FAILED, 92.6, 0, "2026-04-22 21:58", "보상연계팀", "보험금"),
                new InterfaceChannel(106L, "공동인증 FTP 수신", "Legacy File Hub", "외부기관", ProtocolType.FTP,
                        InterfaceStatus.RUNNING, 98.3, 720, "2026-04-22 22:10", "대외연계팀", "증빙")
        );

        KpiSnapshot kpis = new KpiSnapshot(
                interfaces.size(),
                (int) interfaces.stream().filter(item -> item.status() == InterfaceStatus.RUNNING).count(),
                (int) interfaces.stream().filter(item -> item.status() == InterfaceStatus.WARNING).count(),
                (int) interfaces.stream().filter(item -> item.status() == InterfaceStatus.FAILED).count(),
                18420,
                interfaces.stream().mapToDouble(InterfaceChannel::successRate).average().orElse(0.0)
        );

        List<ProtocolGuide> protocolGuides = List.of(
                new ProtocolGuide("REST API", "실시간 API", "HTTP 기반 요청/응답 방식으로 시스템 간 데이터를 주고받는 표준 인터페이스", "청약, 계약조회, 고객정보 연동"),
                new ProtocolGuide("SOAP", "표준 XML 메시지", "정형화된 XML 규격과 계약(WSDL)을 사용하는 기관 연계용 인터페이스", "금감원/레거시 대외기관 연동"),
                new ProtocolGuide("MQ", "메시지 큐", "시스템 간 메시지를 큐에 적재해 비동기로 안정 전달하는 방식", "계정계 이벤트, 승인 결과 전파"),
                new ProtocolGuide("Batch", "일괄 처리", "정해진 시간에 대량 데이터를 한 번에 처리하는 스케줄 기반 연계", "일마감, 정산, 보고자료 생성"),
                new ProtocolGuide("SFTP/FTP", "파일 전송", "파일 단위 송수신으로 대용량 데이터를 교환하는 방식", "보험금 증빙, 외부기관 파일 수수신")
        );

        List<NextPhaseItem> nextPhaseItems = List.of(
                new NextPhaseItem("세무 마스터 연계", "1번 인터페이스 허브 위에 세무 기준정보와 거래원장을 연결해 3번 세무파트로 확장", "1번 완료 후 바로 착수 가능"),
                new NextPhaseItem("세무 검증 워크플로우", "매수-평가-매도 단계별 세무 검증 규칙을 인터페이스 실행 결과와 함께 관리", "중기"),
                new NextPhaseItem("감사 추적 통합", "인터페이스 로그와 세무 검증 로그를 하나의 감사 추적으로 통합", "중기")
        );

        return new DashboardPayload(
                "FinBridge Control",
                "보험사 내부 핵심 시스템과 외부 기관 인터페이스를 단일 화면에서 통합 관리하는 운영 포털",
                "1단계는 보험사 금융 IT 인터페이스 통합관리시스템 구축",
                "2단계는 세무파트 기능을 같은 플랫폼 위에 확장",
                kpis,
                interfaces,
                protocolGuides,
                nextPhaseItems
        );
    }
}
