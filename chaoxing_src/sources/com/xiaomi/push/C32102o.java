package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32102o {

    /* renamed from: a */
    private static volatile C32102o f123804a;

    /* renamed from: a */
    private Context f123805a;

    /* renamed from: a */
    private Handler f123806a = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    private Map<String, Map<String, String>> f123807a = new HashMap();

    /* renamed from: b */
    private synchronized void m130589b(String str, String str2, String str3) {
        try {
            if (this.f123807a == null) {
                this.f123807a = new HashMap();
            }
            Map<String, String> map = this.f123807a.get(str);
            if (map == null) {
                map = new HashMap<>();
            }
            map.put(str2, str3);
            this.f123807a.put(str, map);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public static C32102o m130587a(Context context) {
        if (f123804a == null) {
            synchronized (C32102o.class) {
                try {
                    if (f123804a == null) {
                        f123804a = new C32102o(context);
                    }
                } finally {
                }
            }
        }
        return f123804a;
    }

    private C32102o(Context context) {
        this.f123805a = context;
    }

    /* renamed from: a */
    public synchronized void m130591a(final String str, final String str2, final String str3) {
        m130589b(str, str2, str3);
        this.f123806a.post(new Runnable() { // from class: com.xiaomi.push.o.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SharedPreferences.Editor editorEdit = C32102o.this.f123805a.getSharedPreferences(str, 4).edit();
                editorEdit.putString(str2, str3);
                editorEdit.commit();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: a */
    private synchronized String m130588a(String str, String str2) {
        if (this.f123807a != null && !TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str2)) {
                try {
                    Map<String, String> map = this.f123807a.get(str);
                    if (map != null) {
                        return map.get(str2);
                    }
                    return "";
                } catch (Throwable unused) {
                    return "";
                }
            }
        }
        return "";
    }

    /* renamed from: a */
    public synchronized String m130590a(String str, String str2, String str3) {
        String strM130588a = m130588a(str, str2);
        if (!TextUtils.isEmpty(strM130588a)) {
            return strM130588a;
        }
        return this.f123805a.getSharedPreferences(str, 4).getString(str2, str3);
    }
}
