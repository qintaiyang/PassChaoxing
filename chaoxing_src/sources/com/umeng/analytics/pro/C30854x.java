package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.C30841k;
import com.umeng.analytics.vshelper.InterfaceC30867a;
import com.umeng.analytics.vshelper.PageNameMonitor;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30854x {

    /* renamed from: c */
    private static final int f118693c = 5;

    /* renamed from: d */
    private static JSONArray f118694d = new JSONArray();

    /* renamed from: e */
    private static Object f118695e = new Object();

    /* renamed from: f */
    private final Map<String, Long> f118698f = new HashMap();

    /* renamed from: a */
    Stack<String> f118696a = new Stack<>();

    /* renamed from: b */
    InterfaceC30867a f118697b = PageNameMonitor.getInstance();

    /* renamed from: a */
    public int mo125681a() {
        return 2;
    }

    /* renamed from: b */
    public void m125824b(String str) {
        Long l11;
        Context appContext;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!this.f118698f.containsKey(str)) {
            if (UMConfigure.isDebugLog() && this.f118696a.size() == 0) {
                UMLog.m125948aq(C30842l.f118501G, 0, "\\|", new String[]{"@"}, new String[]{str}, null, null);
                return;
            }
            return;
        }
        synchronized (this.f118698f) {
            l11 = this.f118698f.get(str);
            this.f118698f.remove(str);
        }
        if (l11 == null) {
            return;
        }
        if (UMConfigure.isDebugLog() && this.f118696a.size() > 0 && str.equals(this.f118696a.peek())) {
            this.f118696a.pop();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - l11.longValue();
        synchronized (f118695e) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C30836f.f118395v, str);
                jSONObject.put("duration", jCurrentTimeMillis);
                jSONObject.put(C30836f.f118397x, l11);
                jSONObject.put("type", mo125681a());
                f118694d.put(jSONObject);
                if (f118694d.length() >= 5 && (appContext = UMGlobalContext.getAppContext(null)) != null) {
                    UMWorkDispatch.sendEvent(appContext, 4099, CoreProtocol.getInstance(appContext), null);
                }
            } catch (Throwable unused) {
            }
        }
        if (!UMConfigure.isDebugLog() || this.f118696a.size() == 0) {
            return;
        }
        UMLog.m125948aq(C30842l.f118499E, 0, "\\|", new String[]{"@"}, new String[]{str}, null, null);
    }

    /* renamed from: a */
    public static void m125821a(Context context) {
        String string;
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                synchronized (f118695e) {
                    string = f118694d.toString();
                    f118694d = new JSONArray();
                }
                if (string.length() > 0) {
                    jSONObject.put("__a", new JSONArray(string));
                    if (jSONObject.length() > 0) {
                        C30841k.m125646a(context).m125665a(C30853w.m125803a().m125817c(), jSONObject, C30841k.a.PAGE);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public void m125822a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (UMConfigure.isDebugLog() && this.f118696a.size() != 0) {
            String[] strArr = {this.f118696a.peek()};
            UMLog.m125948aq(C30842l.f118500F, 0, "\\|", new String[]{"@"}, strArr, null, null);
        }
        this.f118697b.customPageBegin(str);
        synchronized (this.f118698f) {
            try {
                this.f118698f.put(str, Long.valueOf(System.currentTimeMillis()));
                if (UMConfigure.isDebugLog()) {
                    this.f118696a.push(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public void m125823b() {
        String key;
        synchronized (this.f118698f) {
            try {
                key = null;
                long j11 = 0;
                for (Map.Entry<String, Long> entry : this.f118698f.entrySet()) {
                    if (entry.getValue().longValue() > j11) {
                        long jLongValue = entry.getValue().longValue();
                        key = entry.getKey();
                        j11 = jLongValue;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (key != null) {
            m125824b(key);
        }
    }
}
