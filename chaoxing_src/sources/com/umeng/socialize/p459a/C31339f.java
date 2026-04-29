package com.umeng.socialize.p459a;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.socialize.utils.ContextUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.socialize.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31339f {

    /* renamed from: a */
    private static final String f120546a = "Prefs";

    /* renamed from: c */
    private static volatile C31339f f120547c;

    /* renamed from: b */
    private final Context f120548b;

    /* renamed from: d */
    private final a f120549d = new a("AZX");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.socialize.a.f$a */
    public class a {

        /* renamed from: b */
        private final String f120551b;

        /* renamed from: b */
        private String m126991b(String str) {
            return this.f120551b + str;
        }

        /* renamed from: c */
        private String m126992c(String str, String str2) {
            try {
                if (C31336c.m126973a(ContextUtil.getContext())) {
                    return C31335b.m126964a().m126968b(str, str2);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            return str2;
        }

        /* renamed from: a */
        public void m126997a(String str, int i11) {
            m126994d(m126991b(str), String.valueOf(i11));
        }

        public a(String str) {
            if (!TextUtils.isEmpty(str)) {
                str = str + "_";
            }
            this.f120551b = str;
        }

        /* renamed from: a */
        public void m126998a(String str, long j11) {
            m126994d(m126991b(str), String.valueOf(j11));
        }

        /* renamed from: b */
        public int m127002b(String str, int i11) {
            try {
                return Integer.parseInt(m126992c(m126991b(str), String.valueOf(i11)));
            } catch (Exception unused) {
                return i11;
            }
        }

        /* renamed from: d */
        private void m126994d(String str, String str2) {
            try {
                if (C31336c.m126973a(ContextUtil.getContext())) {
                    C31335b.m126964a().m126967a(str, str2);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        /* renamed from: a */
        public void m126996a(String str, float f11) {
            m126994d(m126991b(str), String.valueOf(f11));
        }

        /* renamed from: a */
        public void m126999a(String str, String str2) {
            m126994d(m126991b(str), String.valueOf(str2));
        }

        /* renamed from: b */
        public long m127003b(String str, long j11) {
            try {
                return Long.parseLong(m126992c(m126991b(str), String.valueOf(j11)));
            } catch (Exception unused) {
                return j11;
            }
        }

        /* renamed from: a */
        public void m127000a(String str, boolean z11) {
            m126994d(m126991b(str), String.valueOf(z11));
        }

        /* renamed from: c */
        private void m126993c(String str) {
            try {
                if (C31336c.m126973a(ContextUtil.getContext())) {
                    C31335b.m126964a().m126966a(str);
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }

        /* renamed from: a */
        public void m126995a(String str) {
            m126993c(m126991b(str));
        }

        /* renamed from: b */
        public float m127001b(String str, float f11) {
            try {
                return Float.parseFloat(m126992c(m126991b(str), String.valueOf(f11)));
            } catch (Exception unused) {
                return f11;
            }
        }

        /* renamed from: b */
        public boolean m127005b(String str, boolean z11) {
            try {
                return Boolean.parseBoolean(m126992c(m126991b(str), String.valueOf(z11)));
            } catch (Exception unused) {
                return z11;
            }
        }

        /* renamed from: b */
        public String m127004b(String str, String str2) {
            return m126992c(m126991b(str), str2);
        }
    }

    /* renamed from: a */
    public static C31339f m126980a(Context context) {
        if (f120547c == null) {
            synchronized (C31339f.class) {
                try {
                    if (f120547c == null) {
                        f120547c = new C31339f(context);
                    }
                } finally {
                }
            }
        }
        return f120547c;
    }

    /* renamed from: b */
    public boolean m126987b() {
        return m126982a(C31334a.f120533f);
    }

    /* renamed from: b */
    private void m126983b(String str) {
        this.f120549d.m126995a(str + "interval");
        this.f120549d.m126995a(str + "ts");
    }

    /* renamed from: c */
    public int m126988c() {
        return this.f120549d.m127002b(C31334a.f120534g, 0);
    }

    /* renamed from: d */
    public long m126989d() {
        return this.f120549d.m127003b(C31334a.f120532e, 0L);
    }

    /* renamed from: e */
    public void m126990e() {
        if (C31336c.m126973a(this.f120548b)) {
            this.f120549d.m126998a(C31334a.f120532e, m126989d() + 1);
        }
    }

    private C31339f(Context context) {
        this.f120548b = context.getApplicationContext();
    }

    /* renamed from: a */
    public void m126986a(long j11) {
        m126981a(C31334a.f120533f, j11);
    }

    /* renamed from: a */
    public long m126984a() {
        return this.f120549d.m127003b("smart_ts", 0L);
    }

    /* renamed from: a */
    public void m126985a(int i11) {
        this.f120549d.m126997a(C31334a.f120534g, i11);
    }

    /* renamed from: a */
    private void m126981a(String str, long j11) {
        this.f120549d.m126998a(str + "interval", j11);
        this.f120549d.m126998a(str + "ts", System.currentTimeMillis());
    }

    /* renamed from: a */
    private boolean m126982a(String str) {
        long jM127003b = this.f120549d.m127003b(str + "interval", 0L);
        if (jM127003b <= 0) {
            return true;
        }
        a aVar = this.f120549d;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("ts");
        return Math.abs(System.currentTimeMillis() - aVar.m127003b(sb2.toString(), 0L)) / 1000 >= jM127003b;
    }
}
