package com.coralline.sea01;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.bangcle.everisk.core.RiskStubAPI;
import com.bangcle.everisk.core.Type;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25348r {

    /* renamed from: g */
    @SuppressLint({"StaticFieldLeak"})
    public static C25348r f96470g;

    /* renamed from: h */
    public static int f96471h;

    /* renamed from: a */
    public final Context f96472a;

    /* renamed from: b */
    public final String f96473b;

    /* renamed from: c */
    public final C25312f0 f96474c;

    /* renamed from: d */
    public int f96475d = 0;

    /* renamed from: e */
    public int f96476e = 0;

    /* renamed from: f */
    public Map f96477f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.coralline.sea01.r$a */
    public static class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f96478a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Context context) {
            this.f96478a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C25357u.m103650a(this.f96478a, C25348r.f96470g.f96474c.f96354c);
            C25327k.m103554d();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public String m103604a() {
        String str = this.f96474c.f96355d;
        return str == null ? this.f96472a.getPackageName() : str;
    }

    /* renamed from: d */
    public static String m103603d() {
        TextUtils.isEmpty("");
        return "";
    }

    /* renamed from: a */
    public void m103605a(int i11, int i12) {
        this.f96475d = i12;
        this.f96476e = i11;
    }

    /* renamed from: c */
    public Map m103608c() {
        return this.f96477f;
    }

    public C25348r(Context context, String str, String str2, Map map) {
        this.f96472a = context;
        this.f96474c = new C25312f0(context, str, str2);
        this.f96473b = str2;
        this.f96477f = map;
    }

    /* renamed from: a */
    public void m103606a(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("protol_type", "udid");
            jSONObject.put(Type.UDID.toString(), str);
            C25372z.m103706b(jSONObject);
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public List<String> m103607b() {
        List<String> listM103493a = C25304d0.m103493a();
        if (listM103493a != null && listM103493a.size() != 0) {
            if (C25304d0.m103498b()) {
                listM103493a.addAll(this.f96474c.f96353b);
            }
            return listM103493a;
        }
        return this.f96474c.f96353b;
    }

    /* renamed from: a */
    public static synchronized boolean m103602a(Context context, String str, Map map) {
        boolean zEquals;
        String strSubstring;
        int i11;
        try {
            C25342p.m103589a().m103592a(context, 504);
            int i12 = f96471h + 1;
            f96471h = i12;
            if (i12 != 1) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("-100");
                sb2.append("#");
                sb2.append(f96471h);
                C25334m0.m103569a(sb2.toString());
                return false;
            }
            if (context == null && str == null) {
                RiskStubAPI.Param param = RiskStubAPI.Param.CONTEXT;
                if (map.containsKey(param)) {
                    RiskStubAPI.Param param2 = RiskStubAPI.Param.KEY;
                    if (map.containsKey(param2)) {
                        context = (Context) map.get(param);
                        str = (String) map.get(param2);
                        map.put(param, context.getApplicationContext());
                    }
                }
            }
            Context applicationContext = context.getApplicationContext();
            String str2 = "";
            try {
                int iMyPid = Process.myPid();
                Iterator<ActivityManager.RunningAppProcessInfo> it = ((ActivityManager) applicationContext.getSystemService("activity")).getRunningAppProcesses().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ActivityManager.RunningAppProcessInfo next = it.next();
                    if (next.pid == iMyPid) {
                        str2 = next.processName;
                        break;
                    }
                }
                zEquals = applicationContext.getPackageName().equals(str2);
            } catch (Exception unused) {
                zEquals = false;
            }
            if (!zEquals) {
                C25334m0.m103569a("-101");
                return false;
            }
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            int i13 = 0;
            while (true) {
                if (i13 >= stackTrace.length) {
                    i13 = -1;
                    break;
                }
                if (stackTrace[i13].getClassName().startsWith(RiskStubAPI.class.getName())) {
                    break;
                }
                i13++;
            }
            if (i13 == -1 || (i11 = i13 + 1) >= stackTrace.length) {
                strSubstring = "N/A";
            } else {
                String className = stackTrace[i11].getClassName();
                int i14 = 0;
                int i15 = 0;
                while (i14 < className.length() && i15 < 3) {
                    if (className.charAt(i14) == '.') {
                        i15++;
                    }
                    i14++;
                }
                if (i14 != className.length()) {
                    i14--;
                }
                strSubstring = className.substring(0, i14);
            }
            C25348r c25348r = new C25348r(applicationContext, str, strSubstring, map);
            f96470g = c25348r;
            C25312f0 c25312f0 = c25348r.f96474c;
            if (c25312f0.f96354c && !c25312f0.f96356e) {
                C25334m0.m103569a("-106");
                return false;
            }
            C25300c0.f96317h.m103485a(f96470g.f96474c.f96354c);
            new Thread(new a(applicationContext), "Risk-Thread-LoaderAgent").start();
            return true;
        } catch (Exception e11) {
            C25334m0.m103569a("-102#" + e11.getMessage());
            return false;
        }
    }
}
