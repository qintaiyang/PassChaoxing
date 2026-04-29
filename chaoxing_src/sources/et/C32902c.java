package et;

import android.provider.BaseColumns;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: et.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32902c {

    /* renamed from: a */
    public static final String f126780a = "uploadCache.sqlite3";

    /* renamed from: b */
    public static final int f126781b = 1;

    /* renamed from: c */
    public static final int f126782c = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: et.c$b */
    public static abstract class b implements BaseColumns {
        /* renamed from: a */
        public abstract String[] mo133749a();

        /* renamed from: b */
        public abstract String mo133750b();

        /* renamed from: c */
        public abstract String[] mo133751c();

        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: et.c$c */
    public static final class c extends b {

        /* renamed from: a */
        public static final String f126783a = "upload";

        /* renamed from: b */
        public static final String f126784b = "uid";

        /* renamed from: c */
        public static final String f126785c = "title";

        /* renamed from: f */
        public static final String f126788f = "type";

        /* renamed from: d */
        public static final String f126786d = "autor";

        /* renamed from: e */
        public static final String f126787e = "localpath";

        /* renamed from: g */
        public static final String[] f126789g = {"uid", "title", f126786d, f126787e, "type"};

        /* renamed from: h */
        public static final String[] f126790h = {" text", " text", " text", " text", " integer default 1 "};

        public c() {
            super();
        }

        @Override // et.C32902c.b
        /* renamed from: a */
        public String[] mo133749a() {
            return f126789g;
        }

        @Override // et.C32902c.b
        /* renamed from: b */
        public String mo133750b() {
            return f126783a;
        }

        @Override // et.C32902c.b
        /* renamed from: c */
        public String[] mo133751c() {
            return f126790h;
        }
    }
}
