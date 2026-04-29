package com.huawei.hms.framework.network.grs.p311g;

import android.content.Context;
import com.huawei.hms.framework.common.ExceptionCode;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import com.huawei.hms.framework.common.hianalytics.LinkedHashMapPack;
import com.huawei.hms.framework.network.grs.p311g.p313j.C27386a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.g.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27381e {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.framework.network.grs.g.e$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ long f103129a;

        /* renamed from: b */
        final /* synthetic */ ArrayList f103130b;

        /* renamed from: c */
        final /* synthetic */ JSONArray f103131c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(long j11, ArrayList arrayList, JSONArray jSONArray) {
            this.f103129a = j11;
            this.f103130b = arrayList;
            this.f103131c = jSONArray;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C27386a c27386a = new C27386a();
            c27386a.put("total_time", this.f103129a);
            Iterator it = this.f103130b.iterator();
            while (it.hasNext()) {
                C27380d c27380d = (C27380d) it.next();
                if (c27380d.m110031o() || c27380d.m110029m()) {
                    c27386a.put(C27381e.m110034b(c27380d));
                    it.remove();
                    break;
                }
            }
            if (this.f103130b.size() > 0) {
                ArrayList arrayList = this.f103130b;
                C27380d c27380d2 = (C27380d) arrayList.get(arrayList.size() - 1);
                c27386a.put(C27381e.m110034b(c27380d2));
                this.f103130b.remove(c27380d2);
            }
            if (this.f103130b.size() > 0) {
                Iterator it2 = this.f103130b.iterator();
                while (it2.hasNext()) {
                    this.f103131c.put(new JSONObject((Map) C27381e.m110034b((C27380d) it2.next())));
                }
            }
            if (this.f103131c.length() > 0) {
                c27386a.put("failed_info", this.f103131c.toString());
            }
            Logger.m109874d("HaReportHelper", "grssdk report data to aiops is: %s", new JSONObject((Map) c27386a.get()));
            HianalyticsHelper.getInstance().onEvent(c27386a.get(), "grs_request");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static void m110033a(ArrayList<C27380d> arrayList, long j11, JSONArray jSONArray, Context context) {
        if (context == null || arrayList == null || arrayList.size() <= 0 || !HianalyticsHelper.getInstance().isEnableReport(context)) {
            return;
        }
        HianalyticsHelper.getInstance().getReportExecutor().submit(new a(j11, arrayList, jSONArray));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static LinkedHashMap<String, String> m110034b(C27380d c27380d) {
        LinkedHashMapPack linkedHashMapPack = new LinkedHashMapPack();
        Exception excM110020d = c27380d.m110020d();
        if (excM110020d != null) {
            linkedHashMapPack.put("error_code", ExceptionCode.getErrorCodeFromException(excM110020d));
            linkedHashMapPack.put(CrashHianalyticsData.EXCEPTION_NAME, excM110020d.getClass().getSimpleName());
            linkedHashMapPack.put("message", StringUtils.anonymizeMessage(excM110020d.getMessage()));
        } else {
            linkedHashMapPack.put("error_code", c27380d.m110016b());
            linkedHashMapPack.put(CrashHianalyticsData.EXCEPTION_NAME, c27380d.m110019c());
        }
        try {
            linkedHashMapPack.put("domain", new URL(c27380d.m110028l()).getHost());
        } catch (MalformedURLException e11) {
            Logger.m109883w("HaReportHelper", "report host MalformedURLException", e11);
        }
        linkedHashMapPack.put("req_start_time", c27380d.m110024h());
        linkedHashMapPack.put("req_end_time", c27380d.m110023g());
        linkedHashMapPack.put("req_total_time", c27380d.m110025i());
        return linkedHashMapPack.getAll();
    }
}
