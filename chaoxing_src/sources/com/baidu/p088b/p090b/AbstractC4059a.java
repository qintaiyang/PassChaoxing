package com.baidu.p088b.p090b;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.p088b.C4098h;
import com.baidu.p088b.p097e.C4092a;
import java.util.Comparator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.baidu.b.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4059a {

    /* renamed from: a */
    public static Comparator f8279a = new C4060b();

    /* renamed from: b */
    protected a f8280b;

    /* renamed from: c */
    protected C4092a.a f8281c;

    /* renamed from: d */
    private final String f8282d;

    /* renamed from: e */
    private long f8283e;

    /* renamed from: com.baidu.b.b.a$a */
    public static class a {

        /* renamed from: a */
        public Context f8284a;

        /* renamed from: b */
        public C4092a f8285b;
    }

    /* renamed from: com.baidu.b.b.a$b */
    public static abstract class b {

        /* renamed from: a */
        private C4092a.a f8286a;

        /* renamed from: b */
        private String f8287b;

        /* renamed from: c */
        private String f8288c;

        /* renamed from: d */
        private boolean f8289d = true;

        /* renamed from: a */
        public abstract void mo9129a(JSONObject jSONObject) throws JSONException;

        /* renamed from: a */
        public void m9130a(boolean z9) {
            this.f8289d = z9;
        }

        /* renamed from: b */
        public abstract void mo9132b(JSONObject jSONObject) throws JSONException;

        /* renamed from: b */
        public boolean m9133b() {
            if (this.f8289d) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    mo9132b(jSONObject);
                    this.f8286a.m9283a(this.f8288c, jSONObject.toString(), true);
                    m9130a(false);
                    return true;
                } catch (Exception unused) {
                }
            }
            return false;
        }

        /* renamed from: a */
        public boolean m9131a() {
            String strM9281a = this.f8286a.m9281a(this.f8288c, true);
            if (!TextUtils.isEmpty(strM9281a)) {
                try {
                    mo9129a(new JSONObject(strM9281a));
                    m9130a(false);
                    return true;
                } catch (Exception unused) {
                }
            }
            return false;
        }

        public b(C4092a.a aVar, String str) {
            this.f8286a = aVar;
            this.f8287b = str;
            this.f8288c = "target-pkg-" + Base64.encodeToString(str.getBytes(), 3);
        }
    }

    /* renamed from: com.baidu.b.b.a$c */
    public static class c {
    }

    /* renamed from: com.baidu.b.b.a$d */
    public static class d {

        /* renamed from: a */
        public boolean f8290a;
    }

    /* renamed from: com.baidu.b.b.a$e */
    public static class e {

        /* renamed from: a */
        public C4098h.a f8291a;

        /* renamed from: b */
        public int f8292b;

        /* renamed from: c */
        public Exception f8293c;

        /* renamed from: a */
        public static e m9134a() {
            return new e(-1, null, null);
        }

        /* renamed from: a */
        public static e m9135a(int i9) {
            return new e(i9, null, null);
        }

        /* renamed from: b */
        public boolean m9137b() {
            return this.f8292b == 0;
        }

        public e(int i9, C4098h.a aVar, Exception exc) {
            this.f8292b = i9;
            this.f8291a = aVar;
            this.f8293c = exc;
        }

        /* renamed from: a */
        public static e m9136a(C4098h.a aVar) {
            return new e(0, aVar, null);
        }
    }

    /* renamed from: a */
    public abstract e mo9124a(String str, d dVar);

    /* renamed from: a */
    public String m9125a() {
        return this.f8282d;
    }

    /* renamed from: a */
    public abstract void mo9127a(c cVar);

    /* renamed from: a */
    public final void m9126a(a aVar) {
        this.f8280b = aVar;
        this.f8281c = aVar.f8285b.m9278b().m9280a("cs");
    }

    /* renamed from: b */
    public long m9128b() {
        return this.f8283e;
    }

    public AbstractC4059a(String str, long j9) {
        this.f8282d = str;
        this.f8283e = j9;
    }
}
