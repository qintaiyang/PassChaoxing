package p188dw;

import android.provider.BaseColumns;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dw.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C5775b {

    /* renamed from: a */
    public static final String f18057a = "scholarship.sqlite3";

    /* renamed from: b */
    public static final int f18058b = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: dw.b$b */
    public static abstract class b implements BaseColumns {
        /* renamed from: a */
        public abstract String[] mo19340a();

        /* renamed from: b */
        public abstract String mo19341b();

        /* renamed from: c */
        public abstract String[] mo19342c();

        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: dw.b$c */
    public static final class c extends b {

        /* renamed from: a */
        public static final String f18059a = "search_history";

        /* renamed from: c */
        public static final String f18061c = "channel";

        /* renamed from: b */
        public static final String f18060b = "keyword";

        /* renamed from: d */
        public static final String f18062d = "count";

        /* renamed from: e */
        public static final String f18063e = "searchTime";

        /* renamed from: f */
        public static final String[] f18064f = {f18060b, "channel", f18062d, f18063e};

        /* renamed from: g */
        public static final String[] f18065g = {" text", " integer", " integer", " integer"};

        public c() {
            super();
        }

        @Override // p188dw.C5775b.b
        /* renamed from: a */
        public String[] mo19340a() {
            return f18064f;
        }

        @Override // p188dw.C5775b.b
        /* renamed from: b */
        public String mo19341b() {
            return f18059a;
        }

        @Override // p188dw.C5775b.b
        /* renamed from: c */
        public String[] mo19342c() {
            return f18065g;
        }
    }
}
