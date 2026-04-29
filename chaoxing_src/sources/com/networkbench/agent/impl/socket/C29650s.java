package com.networkbench.agent.impl.socket;

import com.networkbench.agent.impl.util.C29685b;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.socket.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29650s {

    /* renamed from: a */
    private String f112026a;

    /* renamed from: b */
    private String f112027b;

    /* renamed from: c */
    private String f112028c = "/";

    /* renamed from: d */
    private a f112029d = null;

    /* renamed from: e */
    private int f112030e = -1;

    /* renamed from: f */
    private boolean f112031f = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.socket.s$a */
    public enum a {
        HTTP("http", 80),
        HTTPS("https", 443);


        /* renamed from: c */
        private String f112035c;

        /* renamed from: d */
        private int f112036d;

        /* renamed from: a */
        public String m119240a() {
            return this.f112035c;
        }

        /* renamed from: b */
        public int m119241b() {
            return this.f112036d;
        }

        a(String str, int i11) {
            this.f112035c = str;
            this.f112036d = i11;
        }
    }

    /* renamed from: a */
    public String m119225a() {
        return this.f112026a;
    }

    /* renamed from: b */
    public String m119230b() {
        return this.f112027b;
    }

    /* renamed from: c */
    public int m119232c() {
        return this.f112030e;
    }

    /* renamed from: d */
    public String m119234d() {
        return this.f112028c;
    }

    /* renamed from: g */
    private String m119224g() {
        String str = this.f112027b;
        return str != null ? str : "unknown-host";
    }

    /* renamed from: a */
    public void m119226a(int i11) {
        C29685b.m119723a(i11 > 0);
        if (i11 > 0) {
            this.f112030e = i11;
        }
    }

    /* renamed from: b */
    public void m119231b(String str) {
        this.f112027b = str;
    }

    /* renamed from: c */
    public void m119233c(String str) {
        if (str != null) {
            this.f112028c = str;
        }
    }

    /* renamed from: d */
    public boolean m119235d(String str) {
        if (str != null) {
            return str.regionMatches(true, 0, "http:", 0, 5) || str.regionMatches(true, 0, "https:", 0, 6);
        }
        return false;
    }

    /* renamed from: e */
    public a m119236e() {
        return this.f112029d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("hostAddress: " + this.f112026a);
        sb2.append("hostname: " + this.f112027b);
        sb2.append("httpPath: " + this.f112028c);
        sb2.append("scheme: " + this.f112029d);
        sb2.append("hostPort: " + this.f112030e);
        return sb2.toString();
    }

    /* renamed from: f */
    public String m119237f() {
        String str;
        a aVar;
        String strM119224g = m119224g();
        if (this.f112031f) {
            return m119223a(strM119224g, this.f112030e);
        }
        String str2 = this.f112028c;
        if (m119235d(str2)) {
            return str2;
        }
        String str3 = "";
        if (this.f112029d == null) {
            str = "";
        } else {
            str = "" + this.f112029d.f112035c + Constants.COLON_SEPARATOR;
        }
        if (str2.startsWith("//")) {
            return str + str2;
        }
        String str4 = str + "//";
        if (str2.startsWith(strM119224g)) {
            return str4 + str2;
        }
        if (this.f112030e > 0 && ((aVar = this.f112029d) == null || aVar.f112036d != this.f112030e)) {
            String str5 = Constants.COLON_SEPARATOR + this.f112030e;
            if (!strM119224g.endsWith(str5)) {
                str3 = str5;
            }
        }
        return str4 + strM119224g + str3 + str2;
    }

    /* renamed from: a */
    public void m119229a(boolean z11) {
        this.f112031f = z11;
    }

    /* renamed from: a */
    public void m119228a(String str) {
        this.f112026a = str;
    }

    /* renamed from: a */
    public void m119227a(a aVar) {
        this.f112029d = aVar;
    }

    /* renamed from: a */
    private String m119223a(String str, int i11) {
        if (i11 <= 0) {
            return str;
        }
        String str2 = Constants.COLON_SEPARATOR + i11;
        if (str.endsWith(str2)) {
            return str;
        }
        return str + str2;
    }
}
