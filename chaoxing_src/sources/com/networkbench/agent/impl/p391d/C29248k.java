package com.networkbench.agent.impl.p391d;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.d.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29248k {

    /* renamed from: a */
    @NonNull
    private static C29248k f110326a = new C29248k();

    /* renamed from: b */
    private static final int f110327b = 2;

    /* renamed from: c */
    private final ThreadLocal<String> f110328c = new ThreadLocal<>();

    /* renamed from: d */
    private C29249l f110329d;

    /* renamed from: a */
    public C29248k m117514a(String str) {
        if (str != null) {
            this.f110328c.set(str);
        }
        return this;
    }

    /* renamed from: b */
    public void m117521b(@NonNull String str, @Nullable Object... objArr) {
        m117519a(null, str, objArr);
    }

    /* renamed from: c */
    public void m117522c(@NonNull String str, @Nullable Object... objArr) {
        m117512a(4, (Throwable) null, str, objArr);
    }

    /* renamed from: d */
    public void m117523d(@NonNull String str, @Nullable Object... objArr) {
        m117512a(2, (Throwable) null, str, objArr);
    }

    /* renamed from: e */
    public void m117524e(@NonNull String str, @Nullable Object... objArr) {
        m117512a(5, (Throwable) null, str, objArr);
    }

    /* renamed from: f */
    private String m117513f(@NonNull String str, Object... objArr) {
        return (objArr == null || objArr.length == 0) ? str : String.format(str, objArr);
    }

    /* renamed from: a */
    public void m117518a(@NonNull String str, @Nullable Object... objArr) {
        m117512a(3, (Throwable) null, str, objArr);
    }

    /* renamed from: b */
    public void m117520b(String str) {
        if (C29240c.m117434a((CharSequence) str)) {
            m117517a("Empty/Null json content");
            return;
        }
        try {
            String strTrim = str.trim();
            if (strTrim.startsWith("{")) {
                m117517a((Object) new JSONObject(strTrim).toString(2));
            } else if (strTrim.startsWith("[")) {
                m117517a((Object) new JSONArray(strTrim).toString(2));
            } else {
                m117521b("Invalid Json", new Object[0]);
            }
        } catch (JSONException unused) {
            m117521b("Invalid Json", new Object[0]);
        }
    }

    /* renamed from: a */
    public void m117517a(@Nullable Object obj) {
        m117512a(3, (Throwable) null, C29240c.m117432a(obj), new Object[0]);
    }

    /* renamed from: a */
    public void m117519a(@Nullable Throwable th2, @NonNull String str, @Nullable Object... objArr) {
        m117512a(6, th2, str, objArr);
    }

    /* renamed from: a */
    public synchronized void m117515a(int i11, String str, String str2, Throwable th2) {
        if (th2 != null && str2 != null) {
            try {
                str2 = str2 + "\n " + C29240c.m117433a(th2);
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (th2 != null && str2 == null) {
            str2 = C29240c.m117433a(th2);
        }
        if (C29240c.m117434a((CharSequence) str2)) {
            str2 = "Empty/NULL log message";
        }
        this.f110329d.m117535a(i11, str, str2);
    }

    /* renamed from: a */
    public void m117516a(@NonNull C29249l c29249l) {
        this.f110329d = c29249l;
    }

    /* renamed from: a */
    private synchronized void m117512a(int i11, Throwable th2, @NonNull String str, Object... objArr) {
        m117515a(i11, m117511a(), m117513f(str, objArr), th2);
    }

    /* renamed from: a */
    private String m117511a() {
        String str = this.f110328c.get();
        if (str == null) {
            return null;
        }
        this.f110328c.remove();
        return str;
    }
}
