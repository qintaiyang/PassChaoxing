package com.meizu.p358n0;

import android.content.Context;
import android.os.Build;
import com.meizu.p362p0.C29005c;
import com.meizu.p362p0.C29007e;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.n0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28992c {

    /* renamed from: d */
    private static final String f109110d = "c";

    /* renamed from: a */
    private final HashMap<String, String> f109111a;

    /* renamed from: b */
    private final HashMap<String, Object> f109112b;

    /* renamed from: c */
    private final HashMap<String, String> f109113c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.n0.c$b */
    public static class b {

        /* renamed from: a */
        private Context f109114a = null;

        /* renamed from: a */
        public b m116058a(Context context) {
            this.f109114a = context;
            return this;
        }

        /* renamed from: a */
        public C28992c m116059a() {
            return new C28992c(this);
        }
    }

    private C28992c(b bVar) {
        this.f109111a = new HashMap<>();
        this.f109112b = new HashMap<>();
        this.f109113c = new HashMap<>();
        m116050f();
        m116051g();
        m116048d();
        m116049e();
        if (bVar.f109114a != null) {
            m116055b(bVar.f109114a);
        }
        C29005c.m116086c(f109110d, "Subject created successfully.", new Object[0]);
    }

    /* renamed from: a */
    public Map<String, String> m116052a() {
        return this.f109111a;
    }

    /* renamed from: b */
    public Map<String, Object> m116054b() {
        return this.f109112b;
    }

    /* renamed from: d */
    private void m116048d() {
        m116047a("dm", Build.MODEL);
    }

    /* renamed from: e */
    private void m116049e() {
        m116047a("df", Build.MANUFACTURER);
    }

    /* renamed from: f */
    private void m116050f() {
        m116047a("ot", "android-" + Build.VERSION.RELEASE);
    }

    /* renamed from: g */
    private void m116051g() {
        m116047a("ov", Build.DISPLAY);
    }

    /* renamed from: a */
    public void m116053a(Context context) {
        String strM116093a = C29007e.m116093a(context);
        if (strM116093a != null) {
            m116047a("ca", strM116093a);
        }
    }

    /* renamed from: b */
    public void m116055b(Context context) {
        m116053a(context);
    }

    /* renamed from: c */
    public Map<String, String> m116056c() {
        return this.f109113c;
    }

    /* renamed from: a */
    private void m116047a(String str, String str2) {
        if (str == null || str2 == null || str.isEmpty() || str2.isEmpty()) {
            return;
        }
        this.f109113c.put(str, str2);
    }
}
