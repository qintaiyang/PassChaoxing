package com.huawei.hms.hatool;

import android.content.Context;
import android.util.Pair;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.v0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27461v0 implements InterfaceRunnableC27420g {

    /* renamed from: a */
    private Context f103358a = AbstractC27451q0.m110400i();

    /* renamed from: b */
    private String f103359b;

    /* renamed from: c */
    private String f103360c;

    /* renamed from: d */
    private String f103361d;

    @Override // java.lang.Runnable
    public void run() {
        Map<String, List<C27407b1>> mapM110151a;
        C27460v.m110474c("hmsSdk", "eventReportTask is running");
        boolean zM110146a = C27409c0.m110146a(this.f103358a);
        if (zM110146a) {
            C27460v.m110474c("hmsSdk", "workKey is refresh,begin report all data");
            this.f103360c = "alltype";
        }
        try {
            try {
                mapM110151a = C27410c1.m110151a(this.f103358a, this.f103359b, this.f103360c);
            } catch (IllegalArgumentException e11) {
                C27460v.m110478e("hmsSdk", "readEventRecords handData IllegalArgumentException:" + e11.getMessage());
                if ("alltype".equals(this.f103360c)) {
                    C27411d.m110160a(this.f103358a, "stat_v2_1", new String[0]);
                    C27411d.m110160a(this.f103358a, "cached_v2_1", new String[0]);
                } else {
                    String strM110342a = AbstractC27443n1.m110342a(this.f103359b, this.f103360c);
                    C27411d.m110160a(this.f103358a, "stat_v2_1", strM110342a);
                    C27411d.m110160a(this.f103358a, "cached_v2_1", strM110342a);
                }
            } catch (Exception e12) {
                C27460v.m110478e("hmsSdk", "readEventRecords handData Exception:" + e12.getMessage());
                if ("alltype".equals(this.f103360c)) {
                    C27411d.m110160a(this.f103358a, "stat_v2_1", new String[0]);
                    C27411d.m110160a(this.f103358a, "cached_v2_1", new String[0]);
                } else {
                    String strM110342a2 = AbstractC27443n1.m110342a(this.f103359b, this.f103360c);
                    C27411d.m110160a(this.f103358a, "stat_v2_1", strM110342a2);
                    C27411d.m110160a(this.f103358a, "cached_v2_1", strM110342a2);
                }
            }
            if (mapM110151a.size() == 0) {
                C27460v.m110472b("hmsSdk", "no have events to report: tag:%s : type:%s", this.f103359b, this.f103360c);
                if ("alltype".equals(this.f103360c)) {
                    C27411d.m110160a(this.f103358a, "stat_v2_1", new String[0]);
                    C27411d.m110160a(this.f103358a, "cached_v2_1", new String[0]);
                    return;
                } else {
                    String strM110342a3 = AbstractC27443n1.m110342a(this.f103359b, this.f103360c);
                    C27411d.m110160a(this.f103358a, "stat_v2_1", strM110342a3);
                    C27411d.m110160a(this.f103358a, "cached_v2_1", strM110342a3);
                    return;
                }
            }
            for (Map.Entry<String, List<C27407b1>> entry : mapM110151a.entrySet()) {
                m110480a(entry.getKey(), entry.getValue());
            }
            if ("alltype".equals(this.f103360c)) {
                C27411d.m110160a(this.f103358a, "stat_v2_1", new String[0]);
                C27411d.m110160a(this.f103358a, "cached_v2_1", new String[0]);
            } else {
                String strM110342a4 = AbstractC27443n1.m110342a(this.f103359b, this.f103360c);
                C27411d.m110160a(this.f103358a, "stat_v2_1", strM110342a4);
                C27411d.m110160a(this.f103358a, "cached_v2_1", strM110342a4);
            }
            if (zM110146a) {
                C27460v.m110474c("hmsSdk", "refresh local key");
                C27445o0.m110359d().m110364b();
            }
        } catch (Throwable th2) {
            if ("alltype".equals(this.f103360c)) {
                C27411d.m110160a(this.f103358a, "stat_v2_1", new String[0]);
                C27411d.m110160a(this.f103358a, "cached_v2_1", new String[0]);
            } else {
                String strM110342a5 = AbstractC27443n1.m110342a(this.f103359b, this.f103360c);
                C27411d.m110160a(this.f103358a, "stat_v2_1", strM110342a5);
                C27411d.m110160a(this.f103358a, "cached_v2_1", strM110342a5);
            }
            throw th2;
        }
    }

    public C27461v0(String str, String str2, String str3) {
        this.f103359b = str;
        this.f103360c = str2;
        this.f103361d = str3;
    }

    /* renamed from: a */
    private void m110480a(String str, List<C27407b1> list) {
        Pair<String, String> pairM110340a = AbstractC27443n1.m110340a(str);
        new C27458u(list, (String) pairM110340a.first, (String) pairM110340a.second, this.f103361d).m110461a();
    }
}
