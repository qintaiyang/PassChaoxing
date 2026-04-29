package p040dw;

import android.provider.BaseColumns;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dw.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2861b {

    /* renamed from: a */
    public static final String f3808a = "scholarship.sqlite3";

    /* renamed from: b */
    public static final int f3809b = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: dw.b$b */
    public static abstract class b implements BaseColumns {
        /* renamed from: a */
        public abstract String[] mo4093a();

        /* renamed from: b */
        public abstract String mo4094b();

        /* renamed from: c */
        public abstract String[] mo4095c();

        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: dw.b$c */
    public static final class c extends b {

        /* renamed from: a */
        public static final String f3810a = "search_history";

        /* renamed from: c */
        public static final String f3812c = "channel";

        /* renamed from: b */
        public static final String f3811b = "keyword";

        /* renamed from: d */
        public static final String f3813d = "count";

        /* renamed from: e */
        public static final String f3814e = "searchTime";

        /* renamed from: f */
        public static final String[] f3815f = {f3811b, "channel", f3813d, f3814e};

        /* renamed from: g */
        public static final String[] f3816g = {" text", " integer", " integer", " integer"};

        public c() {
            super();
        }

        @Override // p040dw.C2861b.b
        /* renamed from: a */
        public String[] mo4093a() {
            return f3815f;
        }

        @Override // p040dw.C2861b.b
        /* renamed from: b */
        public String mo4094b() {
            return f3810a;
        }

        @Override // p040dw.C2861b.b
        /* renamed from: c */
        public String[] mo4095c() {
            return f3816g;
        }
    }
}
