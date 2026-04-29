package p1071x2;

import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import java.util.HashMap;
import java.util.Map;
import p871q2.C39171a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41282b {
    /* renamed from: a */
    public static DataReportRequest m167077a(C41284d c41284d) {
        DataReportRequest dataReportRequest = new DataReportRequest();
        if (c41284d == null) {
            return null;
        }
        dataReportRequest.f9819os = c41284d.f150007a;
        dataReportRequest.rpcVersion = c41284d.f150016j;
        dataReportRequest.bizType = "1";
        HashMap map = new HashMap();
        dataReportRequest.bizData = map;
        map.put("apdid", c41284d.f150008b);
        dataReportRequest.bizData.put("apdidToken", c41284d.f150009c);
        dataReportRequest.bizData.put("umidToken", c41284d.f150010d);
        dataReportRequest.bizData.put("dynamicKey", c41284d.f150011e);
        dataReportRequest.deviceData = c41284d.f150012f;
        return dataReportRequest;
    }

    /* renamed from: b */
    public static C41283c m167078b(DataReportResult dataReportResult) {
        C41283c c41283c = new C41283c();
        if (dataReportResult == null) {
            return null;
        }
        c41283c.f149991a = dataReportResult.success;
        c41283c.f149992b = dataReportResult.resultCode;
        Map<String, String> map = dataReportResult.resultData;
        if (map != null) {
            c41283c.f149998c = map.get("apdid");
            c41283c.f149999d = map.get("apdidToken");
            c41283c.f150002g = map.get("dynamicKey");
            c41283c.f150003h = map.get("timeInterval");
            c41283c.f150004i = map.get("webrtcUrl");
            c41283c.f150005j = "";
            String str = map.get("drmSwitch");
            if (C39171a.m159574g(str)) {
                if (str.length() > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str.charAt(0));
                    c41283c.f150000e = sb2.toString();
                }
                if (str.length() >= 3) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(str.charAt(2));
                    c41283c.f150001f = sb3.toString();
                }
            }
            if (map.containsKey("apse_degrade")) {
                c41283c.f150006k = map.get("apse_degrade");
            }
        }
        return c41283c;
    }
}
