package com.networkbench.agent.impl.data;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29289j {

    /* renamed from: a */
    public static final int f110599a = 1024;

    /* renamed from: b */
    public static final int f110600b = 1024;

    /* renamed from: c */
    public static final C29289j f110601c = new C29289j();

    /* renamed from: d */
    private final String f110602d;

    /* renamed from: e */
    private final String f110603e;

    /* renamed from: f */
    private final long f110604f;

    /* renamed from: g */
    private final long f110605g;

    /* renamed from: h */
    private final long f110606h;

    /* renamed from: i */
    private final long f110607i;

    /* renamed from: j */
    private final int f110608j;

    /* renamed from: k */
    private final boolean f110609k;

    /* renamed from: l */
    private final int f110610l;

    /* renamed from: m */
    private final int f110611m;

    /* renamed from: n */
    private final int f110612n;

    /* renamed from: o */
    private final ArrayList<b> f110613o;

    /* renamed from: p */
    private final ArrayList<a> f110614p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.data.j$a */
    public static class a {

        /* renamed from: a */
        public int f110615a;

        /* renamed from: b */
        public String f110616b;

        /* renamed from: c */
        public String f110617c;

        public String toString() {
            return "matchMode:" + this.f110615a + ", rule:" + this.f110616b + ", errorCode:" + this.f110617c;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.data.j$b */
    public static class b {

        /* renamed from: a */
        public int f110618a;

        /* renamed from: b */
        public String f110619b;

        public String toString() {
            return "matchMode:" + this.f110618a + ", rule:" + this.f110619b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.data.j$c */
    public static class c {

        /* renamed from: a */
        public String[] f110620a;

        /* renamed from: b */
        public String[] f110621b;

        /* renamed from: c */
        public String[] f110622c;

        /* renamed from: d */
        public String[] f110623d;

        /* renamed from: e */
        public String[] f110624e = new String[0];

        /* renamed from: f */
        public String[] f110625f = new String[0];

        public String toString() {
            return C29289j.m117840b("getMethodParam:", this.f110620a) + C29289j.m117840b("postMethodParam:", this.f110621b) + C29289j.m117840b("headers:", this.f110622c) + C29289j.m117840b("reqBodys:", this.f110624e) + C29289j.m117840b("resBodys:", this.f110625f);
        }
    }

    private C29289j() {
        this.f110602d = null;
        this.f110603e = "";
        this.f110604f = 60L;
        this.f110605g = 480L;
        this.f110606h = 600L;
        this.f110607i = 1000L;
        this.f110608j = 50;
        this.f110611m = 1024;
        this.f110609k = true;
        this.f110610l = 10;
        this.f110612n = 0;
        this.f110613o = null;
        this.f110614p = null;
    }

    /* renamed from: b */
    public long m117842b() {
        return this.f110604f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m117840b(String str, String[] strArr) {
        StringBuilder sb2 = new StringBuilder();
        if (strArr != null && strArr.length > 0) {
            sb2.append(str);
            for (String str2 : strArr) {
                sb2.append(str2);
                sb2.append(',');
            }
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public String m117841a() {
        return this.f110603e;
    }

    /* renamed from: c */
    public long m117843c() {
        return TimeUnit.MILLISECONDS.convert(this.f110604f, TimeUnit.SECONDS);
    }

    /* renamed from: d */
    public long m117844d() {
        return this.f110605g;
    }

    /* renamed from: e */
    public long m117845e() {
        return TimeUnit.MILLISECONDS.convert(this.f110605g, TimeUnit.SECONDS);
    }

    /* renamed from: f */
    public long m117846f() {
        return this.f110606h;
    }

    /* renamed from: g */
    public String m117847g() {
        return this.f110602d;
    }

    /* renamed from: h */
    public long m117848h() {
        return this.f110607i;
    }

    /* renamed from: i */
    public int m117849i() {
        return this.f110608j;
    }

    /* renamed from: j */
    public int m117850j() {
        return this.f110611m;
    }

    /* renamed from: k */
    public boolean m117851k() {
        return this.f110609k;
    }

    /* renamed from: l */
    public int m117852l() {
        return this.f110610l;
    }

    /* renamed from: m */
    public int m117853m() {
        return this.f110612n;
    }

    /* renamed from: n */
    public ArrayList<b> m117854n() {
        return this.f110613o;
    }

    /* renamed from: o */
    public ArrayList<a> m117855o() {
        return this.f110614p;
    }

    public String toString() {
        return this.f110602d;
    }

    public C29289j(String str, String str2, long j11, long j12, long j13, long j14, int i11, int i12, boolean z11, int i13, int i14, ArrayList<b> arrayList, ArrayList<a> arrayList2) {
        this.f110602d = str;
        this.f110603e = str2;
        this.f110604f = j11;
        this.f110605g = j12;
        this.f110606h = j13;
        this.f110607i = j14;
        this.f110608j = i11;
        this.f110611m = i12;
        this.f110609k = z11;
        this.f110610l = i13;
        this.f110612n = i14;
        this.f110613o = arrayList;
        this.f110614p = arrayList2;
    }
}
