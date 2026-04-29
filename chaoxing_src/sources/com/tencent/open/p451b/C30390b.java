package com.tencent.open.p451b;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.connect.common.Constants;
import com.tencent.open.log.SLog;
import com.tencent.open.p450a.C30385f;
import com.tencent.open.utils.C30419g;
import com.tencent.open.utils.C30420h;
import com.tencent.open.utils.C30424l;
import com.tencent.open.utils.C30425m;
import com.tencent.open.utils.C30426n;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30390b {

    /* renamed from: a */
    private static C30390b f115671a;

    /* renamed from: b */
    private String f115672b = "";

    /* renamed from: c */
    private String f115673c = "";

    /* renamed from: d */
    private String f115674d = "";

    /* renamed from: e */
    private String f115675e = "";

    /* renamed from: f */
    private String f115676f = "";

    /* renamed from: g */
    private String f115677g = "";

    /* renamed from: h */
    private String f115678h = "";

    /* renamed from: i */
    private List<Serializable> f115679i = Collections.synchronizedList(new ArrayList());

    /* renamed from: j */
    private List<Serializable> f115680j = Collections.synchronizedList(new ArrayList());

    /* renamed from: k */
    private Executor f115681k = C30425m.m123264b();

    /* renamed from: l */
    private boolean f115682l;

    /* renamed from: a */
    public static synchronized C30390b m123057a() {
        try {
            if (f115671a == null) {
                f115671a = new C30390b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f115671a;
    }

    /* renamed from: b */
    private C30391c m123060b(String str, String str2, Object obj, Map<String, Object> map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map2 = new HashMap();
        map2.put("attaid", "09400051119");
        map2.put("token", "9389887874");
        map2.put("time_appid_openid", jCurrentTimeMillis + "_" + this.f115672b + "_" + this.f115674d);
        map2.put("time", String.valueOf(jCurrentTimeMillis));
        map2.put("openid", this.f115674d);
        map2.put("appid", this.f115672b);
        map2.put("app_name", this.f115673c);
        map2.put(Constants.PARAM_APP_VER, this.f115675e);
        map2.put(Constants.PARAM_PKG_NAME, this.f115676f);
        map2.put("os", "AND");
        map2.put("os_ver", Build.VERSION.RELEASE);
        map2.put("sdk_ver", Constants.SDK_VERSION);
        map2.put(Constants.PARAM_MN, C30419g.m123206a().m123211c());
        map2.put("interface_name", str);
        map2.put("interface_data", str2);
        map2.put("interface_result", obj == null ? "" : obj.toString());
        map2.put("qq_install", this.f115677g);
        map2.put(Constants.PARAM_QQ_VER, this.f115678h);
        if (map != null && !map.isEmpty()) {
            Object obj2 = map.get("reserve1");
            map2.put("reserve1", obj2 == null ? "" : obj2.toString());
            Object obj3 = map.get("reserve2");
            map2.put("reserve2", obj3 == null ? "" : obj3.toString());
            Object obj4 = map.get("reserve3");
            map2.put("reserve3", obj4 == null ? "" : obj4.toString());
            Object obj5 = map.get("reserve4");
            map2.put("reserve4", obj5 != null ? obj5.toString() : "");
        }
        return new C30391c((HashMap<String, String>) map2);
    }

    /* renamed from: c */
    private void m123064c() {
        while (!this.f115680j.isEmpty()) {
            C30391c c30391c = (C30391c) this.f115680j.remove(0);
            c30391c.f115685a.put("appid", this.f115672b);
            c30391c.f115685a.put("app_name", this.f115673c);
            c30391c.f115685a.put(Constants.PARAM_APP_VER, this.f115675e);
            c30391c.f115685a.put(Constants.PARAM_PKG_NAME, this.f115676f);
            c30391c.f115685a.put("qq_install", this.f115677g);
            c30391c.f115685a.put(Constants.PARAM_QQ_VER, this.f115678h);
            c30391c.f115685a.put("openid", this.f115674d);
            c30391c.f115685a.put("time_appid_openid", c30391c.f115685a.get("time") + "_" + this.f115672b + "_" + this.f115674d);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("fixDirtyData--------------------------");
            sb2.append(c30391c);
            SLog.m123118i("AttaReporter", sb2.toString());
            this.f115679i.add(c30391c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m123065d() {
        SLog.m123118i("AttaReporter", "attaReportAtSubThread");
        if (!this.f115682l) {
            List<Serializable> listM123084b = C30395g.m123084b("report_atta");
            this.f115682l = listM123084b.isEmpty();
            this.f115679i.addAll(listM123084b);
            Iterator<Serializable> it = listM123084b.iterator();
            while (it.hasNext()) {
                SLog.m123118i("AttaReporter", "attaReportAtSubThread from db = " + it.next());
            }
        }
        ArrayList arrayList = new ArrayList();
        while (!this.f115679i.isEmpty()) {
            C30391c c30391c = (C30391c) this.f115679i.remove(0);
            if (!m123063b(c30391c)) {
                arrayList.add(c30391c);
            }
        }
        if (arrayList.isEmpty()) {
            if (this.f115682l) {
                return;
            }
            SLog.m123118i("AttaReporter", "attaReportAtSubThread clear db");
            C30395g.m123082a("report_atta");
            this.f115682l = true;
            return;
        }
        SLog.m123118i("AttaReporter", "attaReportAtSubThread fail size=" + arrayList.size());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            SLog.m123118i("AttaReporter", "attaReportAtSubThread fail cache to db, " + ((C30391c) ((Serializable) it2.next())));
        }
        C30395g.m123083a("report_atta", arrayList);
        this.f115682l = false;
    }

    private C30390b() {
    }

    /* renamed from: a */
    public void m123067a(String str, Context context) {
        SLog.m123118i("AttaReporter", "init");
        this.f115672b = str;
        this.f115673c = C30424l.m123242a(context);
        this.f115675e = C30426n.m123303d(context, C30420h.m123216b());
        this.f115676f = C30420h.m123216b();
        this.f115677g = C30424l.m123252b(context) ? "1" : "0";
        this.f115678h = C30426n.m123300c(context, "com.tencent.mobileqq");
        m123064c();
        C30395g.m123081a();
    }

    /* renamed from: a */
    public void m123066a(String str) {
        SLog.m123118i("AttaReporter", "updateOpenId");
        if (str == null) {
            str = "";
        }
        this.f115674d = str;
    }

    /* renamed from: a */
    public void m123069a(String str, String str2) {
        m123071a(str, str2, null);
    }

    /* renamed from: a */
    public void m123071a(String str, String str2, Map<String, Object> map) {
        m123070a(str, str2, "", map);
    }

    /* renamed from: a */
    public void m123068a(String str, Object obj) {
        m123070a(str, "", obj, null);
    }

    /* renamed from: a */
    public void m123070a(String str, String str2, Object obj, Map<String, Object> map) {
        C30391c c30391cM123060b = m123060b(str, str2, obj, map);
        if (!TextUtils.isEmpty(this.f115672b) && !TextUtils.isEmpty(this.f115673c) && C30420h.m123213a() != null) {
            m123059a(c30391cM123060b);
            return;
        }
        SLog.m123118i("AttaReporter", "attaReport cancel appid=" + this.f115672b + ", mAppName=" + this.f115673c + ", context=" + C30420h.m123213a() + ", " + c30391cM123060b);
        this.f115680j.add(c30391cM123060b);
    }

    /* renamed from: a */
    private void m123059a(final C30391c c30391c) {
        this.f115681k.execute(new Runnable() { // from class: com.tencent.open.b.b.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C30390b.this.f115679i.add(c30391c);
                if (C30426n.m123297b(C30420h.m123213a())) {
                    try {
                        C30390b.this.m123065d();
                    } catch (Exception e11) {
                        SLog.m123117e("AttaReporter", "Exception", e11);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                SLog.m123118i("AttaReporter", "attaReport net disconnect, " + c30391c);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: b */
    private boolean m123063b(C30391c c30391c) {
        int i11 = 0;
        do {
            i11++;
            try {
                SLog.m123118i("AttaReporter", "doAttaReportItem post " + c30391c);
                return C30385f.m123036a().m123044b("https://h.trace.qq.com/kv", c30391c.f115685a).mo123033d() == 200;
            } catch (Exception e11) {
                SLog.m123119i("AttaReporter", "Exception", e11);
            }
        } while (i11 < 2);
        return false;
    }

    /* renamed from: b */
    public static String m123061b() {
        return m123057a().f115672b;
    }
}
