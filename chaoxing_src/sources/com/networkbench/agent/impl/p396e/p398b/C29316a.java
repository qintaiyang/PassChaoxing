package com.networkbench.agent.impl.p396e.p398b;

import com.networkbench.agent.impl.p374a.p375a.C29107b;
import com.networkbench.agent.impl.p396e.C29315b;
import com.networkbench.agent.impl.p396e.EnumC29327f;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.e.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29316a extends C29315b {

    /* renamed from: c */
    public long f110733c;

    /* renamed from: d */
    public String f110734d;

    /* renamed from: e */
    private C29107b f110735e;

    /* renamed from: f */
    private String f110736f;

    /* renamed from: g */
    private String f110737g;

    /* renamed from: a */
    public void m117987a(C29107b c29107b) {
        this.f110735e = c29107b;
    }

    public C29316a(C29107b c29107b) {
        super(EnumC29327f.Network);
        this.f110735e = c29107b;
        m117983a(c29107b.m116757B());
        m117988a(c29107b.m116767a());
        this.f110736f = "";
        this.f110737g = "";
    }

    /* renamed from: a */
    public void m117989a(String str, String str2) {
        if (str == null) {
            str = "";
        }
        this.f110736f = str;
        if (str2 == null) {
            str2 = "";
        }
        this.f110737g = str2;
    }

    /* renamed from: c */
    public C29107b m117990c() {
        return this.f110735e;
    }

    /* renamed from: d */
    public String m117991d() {
        return this.f110736f;
    }

    /* renamed from: e */
    public String m117992e() {
        return this.f110737g;
    }

    /* renamed from: f */
    public String m117993f() {
        String strM116807r = this.f110735e.m116807r();
        if (!C29682ag.m119682r(this.f110735e.m116784d())) {
            strM116807r = strM116807r + "?" + this.f110735e.m116784d();
        }
        if (!C29682ag.m119682r(strM116807r) && strM116807r.length() > 1024) {
            strM116807r = strM116807r.substring(0, 1024);
        }
        return strM116807r == null ? "" : strM116807r;
    }

    /* renamed from: g */
    public int m117994g() {
        return this.f110735e.m116808s();
    }

    @Override // com.networkbench.agent.impl.p396e.C29315b
    public String toString() {
        return "HttpActionMeasurement{" + this.f110735e.toString() + '}';
    }

    /* renamed from: a */
    public void m117988a(String str) {
        if (C29682ag.m119682r(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (!C29682ag.m119682r(this.f110735e.f109765a)) {
                jSONObject = new JSONObject(this.f110735e.f109765a);
            }
            jSONObject.put(C29705p.m119822v().f112308h, str);
            this.f110735e.f109765a = jSONObject.toString();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m117986a(int i11) {
        this.f110735e.m116794g(i11);
    }
}
