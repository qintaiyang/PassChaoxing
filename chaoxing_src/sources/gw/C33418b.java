package gw;

import android.provider.BaseColumns;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gw.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33418b {

    /* renamed from: a */
    public static final String f128052a = "statistics.sqlite";

    /* renamed from: b */
    public static final int f128053b = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: gw.b$b */
    public static abstract class b implements BaseColumns {
        /* renamed from: a */
        public abstract String[] mo135380a();

        /* renamed from: b */
        public abstract String mo135381b();

        /* renamed from: c */
        public abstract String[] mo135382c();

        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: gw.b$c */
    public static class c extends b {

        /* renamed from: c */
        public static final String f128054c = "t_statistics";

        /* renamed from: d */
        public static final String f128055d = "id";

        /* renamed from: e */
        public static final String f128056e = "url";

        /* renamed from: f */
        public static final String f128057f = "method";

        /* renamed from: g */
        public static final String f128058g = "params";

        /* renamed from: h */
        public static final String f128059h = "username";

        /* renamed from: i */
        public static final String f128060i = "schoolId";

        /* renamed from: a */
        public String[] f128061a;

        /* renamed from: b */
        public String[] f128062b;

        public c() {
            super();
            this.f128061a = new String[]{"id", "url", "method", "params", "username", f128060i};
            this.f128062b = new String[]{" integer primary key autoincrement", " text", " text", " text", " text", " text"};
        }

        @Override // gw.C33418b.b
        /* renamed from: a */
        public String[] mo135380a() {
            return this.f128061a;
        }

        @Override // gw.C33418b.b
        /* renamed from: b */
        public String mo135381b() {
            return f128054c;
        }

        @Override // gw.C33418b.b
        /* renamed from: c */
        public String[] mo135382c() {
            return this.f128062b;
        }
    }
}
