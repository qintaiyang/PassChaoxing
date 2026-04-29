package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.clientreport.data.EventClientReport;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.clientreport.manager.ClientReportClient;
import com.xiaomi.push.service.C32154ah;
import com.xiaomi.push.service.C32172az;
import com.xiaomi.push.service.C32175ba;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ds */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31968ds {

    /* renamed from: a */
    private static a f122457a;

    /* renamed from: a */
    private static Map<String, EnumC32046gp> f122458a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.ds$a */
    public interface a {
        void uploader(Context context, C32040gj c32040gj);
    }

    /* renamed from: a */
    public static int m129394a(int i11) {
        if (i11 > 0) {
            return i11 + 1000;
        }
        return -1;
    }

    /* renamed from: a */
    public static void m129408a(a aVar) {
        f122457a = aVar;
    }

    /* renamed from: a */
    private static void m129406a(Context context, C32040gj c32040gj) {
        if (m129409a(context.getApplicationContext())) {
            C32175ba.m130935a(context.getApplicationContext(), c32040gj);
            return;
        }
        a aVar = f122457a;
        if (aVar != null) {
            aVar.uploader(context, c32040gj);
        }
    }

    /* renamed from: a */
    public static EventClientReport m129398a(String str) {
        EventClientReport eventClientReport = new EventClientReport();
        eventClientReport.production = 1000;
        eventClientReport.reportType = 1001;
        eventClientReport.clientInterfaceId = str;
        return eventClientReport;
    }

    /* renamed from: a */
    public static PerfClientReport m129399a() {
        PerfClientReport perfClientReport = new PerfClientReport();
        perfClientReport.production = 1000;
        perfClientReport.reportType = 1000;
        perfClientReport.clientInterfaceId = "P100000";
        return perfClientReport;
    }

    /* renamed from: a */
    public static EventClientReport m129397a(Context context, String str, String str2, int i11, long j11, String str3) {
        EventClientReport eventClientReportM129398a = m129398a(str);
        eventClientReportM129398a.eventId = str2;
        eventClientReportM129398a.eventType = i11;
        eventClientReportM129398a.eventTime = j11;
        eventClientReportM129398a.eventContent = str3;
        return eventClientReportM129398a;
    }

    /* renamed from: a */
    public static PerfClientReport m129400a(Context context, int i11, long j11, long j12) {
        PerfClientReport perfClientReportM129399a = m129399a();
        perfClientReportM129399a.code = i11;
        perfClientReportM129399a.perfCounts = j11;
        perfClientReportM129399a.perfLatencies = j12;
        return perfClientReportM129399a;
    }

    /* renamed from: a */
    public static String m129403a(int i11) {
        if (i11 == 1000) {
            return "E100000";
        }
        if (i11 == 3000) {
            return "E100002";
        }
        if (i11 == 2000) {
            return "E100001";
        }
        if (i11 == 6000) {
            return "E100003";
        }
        return "";
    }

    /* renamed from: a */
    public static boolean m129409a(Context context) {
        return (context == null || TextUtils.isEmpty(context.getPackageName()) || !"com.xiaomi.xmsf".equals(context.getPackageName())) ? false : true;
    }

    /* renamed from: a */
    public static void m129407a(Context context, List<String> list) {
        if (list == null) {
            return;
        }
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                C32040gj c32040gjM129401a = m129401a(context, it.next());
                if (!C32172az.m130925a(c32040gjM129401a, false)) {
                    m129406a(context, c32040gjM129401a);
                }
            }
        } catch (Throwable th2) {
            AbstractC31818b.m128241d(th2.getMessage());
        }
    }

    /* renamed from: a */
    public static C32040gj m129401a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C32040gj c32040gj = new C32040gj();
        c32040gj.m129881d("category_client_report_data");
        c32040gj.m129862a("push_sdk_channel");
        c32040gj.m129861a(1L);
        c32040gj.m129873b(str);
        c32040gj.m129864a(true);
        c32040gj.m129872b(System.currentTimeMillis());
        c32040gj.m129889g(context.getPackageName());
        c32040gj.m129884e("com.xiaomi.xmsf");
        c32040gj.m129887f(C32172az.m130922a());
        c32040gj.m129877c("quality_support");
        return c32040gj;
    }

    /* renamed from: a */
    public static void m129405a(Context context, Config config) {
        ClientReportClient.init(context, config, new C31966dq(context), new C31967dr(context));
    }

    /* renamed from: a */
    public static void m129404a(Context context) {
        ClientReportClient.updateConfig(context, m129396a(context));
    }

    /* renamed from: a */
    public static Config m129396a(Context context) {
        boolean zM130817a = C32154ah.m130805a(context).m130817a(EnumC32041gk.PerfUploadSwitch.m129895a(), false);
        boolean zM130817a2 = C32154ah.m130805a(context).m130817a(EnumC32041gk.EventUploadNewSwitch.m129895a(), false);
        return Config.getBuilder().setEventUploadSwitchOpen(zM130817a2).setEventUploadFrequency(C32154ah.m130805a(context).m130809a(EnumC32041gk.EventUploadFrequency.m129895a(), 86400)).setPerfUploadSwitchOpen(zM130817a).setPerfUploadFrequency(C32154ah.m130805a(context).m130809a(EnumC32041gk.PerfUploadFrequency.m129895a(), 86400)).build(context);
    }

    /* renamed from: a */
    public static int m129395a(Enum r12) {
        if (r12 == null) {
            return -1;
        }
        if (r12 instanceof EnumC32036gf) {
            return r12.ordinal() + 1001;
        }
        if (r12 instanceof EnumC32046gp) {
            return r12.ordinal() + 2001;
        }
        if (r12 instanceof EnumC31980ed) {
            return r12.ordinal() + 3001;
        }
        return -1;
    }

    /* renamed from: a */
    public static EnumC32046gp m129402a(String str) {
        if (f122458a == null) {
            synchronized (EnumC32046gp.class) {
                try {
                    if (f122458a == null) {
                        f122458a = new HashMap();
                        for (EnumC32046gp enumC32046gp : EnumC32046gp.values()) {
                            f122458a.put(enumC32046gp.f123192a.toLowerCase(), enumC32046gp);
                        }
                    }
                } finally {
                }
            }
        }
        EnumC32046gp enumC32046gp2 = f122458a.get(str.toLowerCase());
        return enumC32046gp2 != null ? enumC32046gp2 : EnumC32046gp.Invalid;
    }
}
