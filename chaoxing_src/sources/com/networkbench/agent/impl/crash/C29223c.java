package com.networkbench.agent.impl.crash;

import android.content.Context;
import android.os.Looper;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.crash.oom.C29232b;
import com.networkbench.agent.impl.crash.oom.C29234d;
import com.networkbench.agent.impl.crash.oom.C29237g;
import com.networkbench.agent.impl.data.C29250a;
import com.networkbench.agent.impl.data.p392a.C29258h;
import com.networkbench.agent.impl.data.type.C29297f;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.ScreenNameManager;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl;
import com.networkbench.agent.impl.util.C29655a;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29692c;
import com.networkbench.agent.impl.util.C29697h;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonParser;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.io.File;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.crash.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29223c extends HarvestableArray {

    /* renamed from: b */
    private static final String f110220b = "NBSAgent.NBSCrash";

    /* renamed from: d */
    private int f110222d;

    /* renamed from: e */
    private Throwable f110223e;

    /* renamed from: f */
    private String f110224f;

    /* renamed from: g */
    private long f110225g;

    /* renamed from: h */
    private SecureRandom f110226h;

    /* renamed from: i */
    private String f110227i;

    /* renamed from: j */
    private final Context f110228j;

    /* renamed from: k */
    private String f110229k;

    /* renamed from: l */
    private String f110230l;

    /* renamed from: m */
    private JsonArray f110231m;

    /* renamed from: n */
    private HashMap<String, JsonObject> f110232n;

    /* renamed from: o */
    private JsonArray f110233o;

    /* renamed from: p */
    private JsonArray f110234p;

    /* renamed from: q */
    private Map f110235q;

    /* renamed from: r */
    private int f110236r;

    /* renamed from: s */
    private C29232b f110237s;

    /* renamed from: t */
    private String f110238t;

    /* renamed from: c */
    private static InterfaceC29242e f110221c = C29243f.m117462a();

    /* renamed from: a */
    public static String f110219a = "";

    public C29223c(Throwable th2, long j11, JsonArray jsonArray, JsonArray jsonArray2, Map<Thread, StackTraceElement[]> map, String str) {
        this.f110226h = C29682ag.m119599a();
        this.f110228j = C29705p.m119822v().m119833K();
        this.f110230l = null;
        this.f110231m = null;
        this.f110229k = C29258h.m117592a();
        this.f110227i = m117331c(th2);
        this.f110224f = str;
        this.f110225g = j11;
        this.f110223e = th2;
        int stackDepth = Harvest.getInstance().getConfiguration().getStackDepth();
        this.f110222d = stackDepth;
        if (stackDepth == 0) {
            this.f110222d = 100;
        }
        this.f110232n = new HashMap<>();
        f110221c.mo117459c("stackDepth is " + this.f110222d);
        this.f110233o = jsonArray;
        this.f110234p = jsonArray2;
        this.f110235q = C29705p.m119822v().m119922f();
        m117329b(th2);
        this.f110237s = new C29232b(C29297f.f110663a.m117918d());
        m117327a(th2);
        m117330b(map);
    }

    /* renamed from: a */
    public String m117336a() {
        return this.f110229k;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        if (!C29713x.m120074c(this.f110238t)) {
            return m117326a(this.f110238t);
        }
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119921f(this.f110225g))));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119921f(m117333k()))));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(C29682ag.m119656g())));
        jsonArray.add(new JsonPrimitive(new UUID(C29682ag.m119599a().nextLong(), C29682ag.m119599a().nextLong()).toString()));
        String str = this.f110227i;
        if (str == null) {
            str = "";
        }
        jsonArray.add(new JsonPrimitive(str));
        JsonArray jsonArray2 = this.f110231m;
        if (jsonArray2 == null) {
            jsonArray2 = new JsonArray();
        }
        jsonArray.add(jsonArray2);
        jsonArray.add(new JsonPrimitive(ScreenNameManager.getCurrentScreenName()));
        jsonArray.add(this.f110233o);
        jsonArray.add(this.f110234p);
        if (this.f110230l == null) {
            this.f110230l = C29682ag.m119587a(this.f110228j, true);
        }
        String str2 = this.f110230l;
        if (str2 == null) {
            str2 = "";
        }
        jsonArray.add(new JsonPrimitive(str2));
        jsonArray.add(new JsonPrimitive(""));
        jsonArray.add(null);
        if (C29705p.f112229r) {
            jsonArray.add(new JsonPrimitive("logcats :" + f110219a));
        } else {
            jsonArray.add(new JsonPrimitive(""));
            f110221c.mo117454a("logcats collect  is  not turned on !");
        }
        if (C29682ag.m119624b(this.f110228j) && Harvest.isUI_enabled()) {
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(C29297f.f110663a.m117913a())));
        } else {
            jsonArray.add(new JsonPrimitive((Number) 0));
        }
        String str3 = this.f110229k;
        if (str3 == null) {
            str3 = "";
        }
        jsonArray.add(new JsonPrimitive(str3));
        HashMap<String, JsonObject> map = this.f110232n;
        if (map != null) {
            jsonArray.add(C29682ag.m119629c((Map<String, JsonObject>) map));
        } else {
            jsonArray.add(new JsonObject());
        }
        if (C29705p.m119822v().m119844V()) {
            String str4 = this.f110224f;
            jsonArray.add(new JsonPrimitive(str4 != null ? str4 : ""));
            jsonArray.add(new JsonPrimitive(new C29250a(C29705p.m119822v(), NBSBitmapBeansControl.getInstance().getSessionId()).asJsonObject().toString()));
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110236r)));
            jsonArray.add(new JsonPrimitive(this.f110237s.asJson().toString()));
        }
        return jsonArray;
    }

    /* renamed from: b */
    public String m117339b() {
        return this.f110227i;
    }

    /* renamed from: c */
    public JsonArray m117341c() {
        return this.f110231m;
    }

    /* renamed from: b */
    private void m117329b(Throwable th2) {
        if (th2 == null) {
            this.f110236r = 1;
        } else if (th2 instanceof OutOfMemoryError) {
            this.f110236r = 2;
        } else {
            this.f110236r = 0;
        }
    }

    /* renamed from: c */
    private String m117331c(Throwable th2) {
        if (th2 == null) {
            return "";
        }
        String strM119631c = C29682ag.m119631c(th2);
        f110221c.mo117454a("className:" + th2.getClass().getName() + ", throwable message is " + strM119631c);
        return strM119631c == null ? "" : strM119631c;
    }

    /* renamed from: a */
    public void m117338a(C29232b c29232b) {
        this.f110237s = c29232b;
    }

    /* renamed from: d */
    public HashMap<String, JsonObject> m117342d() {
        return this.f110232n;
    }

    /* renamed from: e */
    public int m117343e() {
        return this.f110236r;
    }

    /* renamed from: f */
    public String m117344f() {
        return this.f110238t;
    }

    /* renamed from: h */
    public String m117346h() {
        return this.f110225g + "";
    }

    /* renamed from: i */
    public String m117347i() {
        return this.f110224f.toString();
    }

    /* renamed from: a */
    private void m117327a(Throwable th2) {
        if (th2 == null || !(th2 instanceof OutOfMemoryError)) {
            return;
        }
        try {
            File fileM117414a = new C29234d(new C29692c(C29705p.m119822v().m119833K())).m117414a();
            if (fileM117414a == null || !fileM117414a.exists() || fileM117414a.length() <= 0 || !C29655a.f112053a.m119282c(C29237g.m117424a(fileM117414a.getName()))) {
                return;
            }
            this.f110237s.m117406a(C29697h.m119796b(fileM117414a));
            fileM117414a.delete();
            File file = new File(fileM117414a.getAbsolutePath().replace(".json", ".content"));
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable th3) {
            Logger.error(f110220b, "error configOOMHprofReport", th3);
        }
    }

    /* renamed from: j */
    private String m117332j() {
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        for (Thread thread : allStackTraces.keySet()) {
            if (thread.getName().equals(Looper.getMainLooper().getThread().getName())) {
                StackTraceElement[] stackTraceElementArr = allStackTraces.get(thread);
                StringBuilder sb2 = new StringBuilder();
                int length = stackTraceElementArr.length;
                int i11 = this.f110222d;
                if (i11 < length) {
                    length = i11;
                }
                for (int i12 = 0; i12 < length; i12++) {
                    sb2.append("\tat " + stackTraceElementArr[i12] + "\n");
                }
                return sb2.toString();
            }
        }
        return null;
    }

    /* renamed from: k */
    private long m117333k() {
        long jM119841S = C29705p.m119822v().m119841S();
        if (jM119841S <= 0) {
            return this.f110225g;
        }
        return jM119841S;
    }

    /* renamed from: l */
    private String m117334l() {
        if (NBSAgent.getImpl() != null && NBSAgent.getImpl().m119277o() != null) {
            return NBSAgent.getImpl().m119277o();
        }
        return "";
    }

    /* renamed from: g */
    public boolean m117345g() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        return false;
    }

    /* renamed from: b */
    private void m117330b(Map<Thread, StackTraceElement[]> map) {
        if (this.f110230l == null) {
            this.f110230l = C29682ag.m119587a(this.f110228j, true);
        }
        if (this.f110236r == 1) {
            this.f110231m = new JsonArray();
        } else {
            this.f110231m = m117335a(map);
        }
    }

    /* renamed from: b */
    public StringBuilder m117340b(int i11) {
        if (this.f110223e == null) {
            return new StringBuilder(1);
        }
        StringBuilder sb2 = new StringBuilder();
        Throwable cause = this.f110223e.getCause();
        if (cause == null) {
            cause = this.f110223e;
        }
        int i12 = 0;
        while (cause != null) {
            sb2.append("Caused by: " + cause.toString() + "\n");
            StackTraceElement[] stackTrace = cause.getStackTrace();
            int i13 = 0;
            while (true) {
                if (i13 >= stackTrace.length) {
                    break;
                }
                if (i12 >= i11) {
                    sb2.append("\t... ");
                    sb2.append(stackTrace.length - i13);
                    sb2.append(" more");
                    f110221c.mo117454a("sDepth is" + i12);
                    break;
                }
                i12++;
                sb2.append("\tat " + stackTrace[i13] + "\n");
                i13++;
            }
            cause = cause.getCause();
        }
        return sb2;
    }

    /* renamed from: a */
    public JsonArray m117335a(Map<Thread, StackTraceElement[]> map) {
        JsonArray jsonArray = new JsonArray();
        if (C29682ag.m119626b(this.f110223e)) {
            jsonArray.add(m117325a(Thread.currentThread().getId(), "com.facebook.react.JavaScript", C29682ag.m119597a(this.f110223e).toString()));
        }
        if (m117345g()) {
            f110221c.mo117459c("user crash thread is UIThread");
            jsonArray.add(m117325a(Thread.currentThread().getId(), Thread.currentThread().getName(), m117337a(this.f110222d).toString()));
        } else {
            f110221c.mo117459c("user crash thread is not UIThread");
            Thread threadCurrentThread = Thread.currentThread();
            jsonArray.add(m117325a(threadCurrentThread.getId(), threadCurrentThread.getName(), m117337a(this.f110222d).toString()));
        }
        m117328a(C29682ag.m119653f(map), jsonArray);
        return jsonArray;
    }

    public C29223c(String str) {
        this.f110226h = C29682ag.m119599a();
        this.f110228j = C29705p.m119822v().m119833K();
        this.f110230l = null;
        this.f110231m = null;
        try {
            this.f110238t = str;
            this.f110237s = new C29232b();
        } catch (Throwable th2) {
            Logger.error(f110220b, "nbscrash init from content failed", th2);
        }
    }

    /* renamed from: a */
    private void m117328a(List<Map.Entry<Thread, StackTraceElement[]>> list, JsonArray jsonArray) {
        if (list != null) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : list) {
                if (!entry.getKey().getName().equals(Thread.currentThread().getName())) {
                    StackTraceElement[] value = entry.getValue();
                    if (value.length > 0) {
                        StringBuilder sb2 = new StringBuilder();
                        for (int i11 = 0; i11 < value.length; i11++) {
                            if (i11 <= this.f110222d) {
                                sb2.append("\tat " + value[i11] + "\n");
                            }
                        }
                        jsonArray.add(m117325a(entry.getKey().getId(), entry.getKey().getName(), sb2.toString()));
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private JsonArray m117325a(long j11, String str, String str2) {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(j11)));
        jsonArray.add(new JsonPrimitive(str));
        if (str2 == null) {
            str2 = "";
        }
        jsonArray.add(new JsonPrimitive(str2));
        return jsonArray;
    }

    /* renamed from: a */
    private JsonArray m117326a(String str) {
        JsonArray asJsonArray = new JsonParser().parse(str).getAsJsonArray();
        JsonArray jsonArray = new JsonArray();
        for (int i11 = 0; i11 < asJsonArray.size(); i11++) {
            if (i11 != asJsonArray.size() - 1) {
                jsonArray.add(asJsonArray.get(i11));
            }
        }
        jsonArray.add(new JsonPrimitive(this.f110237s.m117405a(new JsonParser().parse(asJsonArray.get(asJsonArray.size() - 1).getAsString()).getAsJsonObject().get("memory").getAsJsonObject()).toString()));
        return jsonArray;
    }

    /* renamed from: a */
    public StringBuilder m117337a(int i11) {
        return m117340b(i11);
    }
}
