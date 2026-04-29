package com.meizu.p351k;

import java.util.ArrayList;
import java.util.List;
import org.joda.time.DateTimeConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.k.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28965b {

    /* renamed from: a */
    private long f108973a;

    /* renamed from: b */
    private int f108974b;

    /* renamed from: c */
    private List<String> f108975c;

    /* renamed from: d */
    private List<String> f108976d;

    /* renamed from: e */
    private List<a> f108977e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.k.b$a */
    public static class a {

        /* renamed from: a */
        private String f108978a;

        /* renamed from: b */
        private String f108979b;

        /* renamed from: a */
        public String m115867a() {
            return this.f108978a;
        }

        /* renamed from: b */
        public String m115868b() {
            return this.f108979b;
        }

        public String toString() {
            return "ShieldConfig{mModel=" + this.f108978a + "mOs=" + this.f108979b + '}';
        }

        public a(String str, String str2) {
            this.f108978a = str;
            this.f108979b = str2;
        }
    }

    /* renamed from: a */
    public List<a> m115858a() {
        return this.f108977e;
    }

    /* renamed from: b */
    public List<String> m115863b() {
        return this.f108976d;
    }

    /* renamed from: a */
    public void m115859a(int i11) {
        this.f108974b = i11;
    }

    /* renamed from: b */
    public void m115864b(String str) {
        if (this.f108975c == null) {
            this.f108975c = new ArrayList();
        }
        this.f108975c.add(str);
    }

    /* renamed from: c */
    public List<String> m115865c() {
        return this.f108975c;
    }

    /* renamed from: d */
    public boolean m115866d() {
        int i11;
        long j11 = this.f108973a;
        return (j11 == 0 || (i11 = this.f108974b) == 0 || j11 + ((long) (i11 * DateTimeConstants.MILLIS_PER_HOUR)) <= System.currentTimeMillis()) ? false : true;
    }

    public String toString() {
        return "PushConfigInfo{mRequestTime=" + this.f108973a + "mIntervalHour=" + this.f108974b + "mShieldPackageList=" + this.f108976d + "mWhitePackageList=" + this.f108975c + "mShieldConfigList=" + this.f108977e + '}';
    }

    /* renamed from: a */
    public void m115860a(long j11) {
        this.f108973a = j11;
    }

    /* renamed from: a */
    public void m115861a(a aVar) {
        if (this.f108977e == null) {
            this.f108977e = new ArrayList();
        }
        this.f108977e.add(aVar);
    }

    /* renamed from: a */
    public void m115862a(String str) {
        if (this.f108976d == null) {
            this.f108976d = new ArrayList();
        }
        this.f108976d.add(str);
    }
}
