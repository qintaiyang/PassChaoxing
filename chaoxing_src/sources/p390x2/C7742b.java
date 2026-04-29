package p390x2;

import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import java.util.HashMap;
import java.util.Map;
import p319q2.C6671a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7742b {
    /* renamed from: a */
    public static DataReportRequest m25370a(C7744d c7744d) {
        DataReportRequest dataReportRequest = new DataReportRequest();
        if (c7744d == null) {
            return null;
        }
        dataReportRequest.f8092os = c7744d.f23788a;
        dataReportRequest.rpcVersion = c7744d.f23797j;
        dataReportRequest.bizType = "1";
        HashMap map = new HashMap();
        dataReportRequest.bizData = map;
        map.put("apdid", c7744d.f23789b);
        dataReportRequest.bizData.put("apdidToken", c7744d.f23790c);
        dataReportRequest.bizData.put("umidToken", c7744d.f23791d);
        dataReportRequest.bizData.put("dynamicKey", c7744d.f23792e);
        dataReportRequest.deviceData = c7744d.f23793f;
        return dataReportRequest;
    }

    /* renamed from: b */
    public static C7743c m25371b(DataReportResult dataReportResult) {
        C7743c c7743c = new C7743c();
        if (dataReportResult == null) {
            return null;
        }
        c7743c.f23772a = dataReportResult.success;
        c7743c.f23773b = dataReportResult.resultCode;
        Map<String, String> map = dataReportResult.resultData;
        if (map != null) {
            c7743c.f23779c = map.get("apdid");
            c7743c.f23780d = map.get("apdidToken");
            c7743c.f23783g = map.get("dynamicKey");
            c7743c.f23784h = map.get("timeInterval");
            c7743c.f23785i = map.get("webrtcUrl");
            c7743c.f23786j = "";
            String str = map.get("drmSwitch");
            if (C6671a.m22036g(str)) {
                if (str.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str.charAt(0));
                    c7743c.f23781e = sb.toString();
                }
                if (str.length() >= 3) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str.charAt(2));
                    c7743c.f23782f = sb2.toString();
                }
            }
            if (map.containsKey("apse_degrade")) {
                c7743c.f23787k = map.get("apse_degrade");
            }
        }
        return c7743c;
    }
}
