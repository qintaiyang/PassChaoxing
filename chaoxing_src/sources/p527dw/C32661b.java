package p527dw;

import android.provider.BaseColumns;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dw.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C32661b {

    /* renamed from: a */
    public static final String f126127a = "scholarship.sqlite3";

    /* renamed from: b */
    public static final int f126128b = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: dw.b$b */
    public static abstract class b implements BaseColumns {
        /* renamed from: a */
        public abstract String[] mo132805a();

        /* renamed from: b */
        public abstract String mo132806b();

        /* renamed from: c */
        public abstract String[] mo132807c();

        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: dw.b$c */
    public static final class c extends b {

        /* renamed from: a */
        public static final String f126129a = "search_history";

        /* renamed from: b */
        public static final String f126130b = "keyword";

        /* renamed from: c */
        public static final String f126131c = "channel";

        /* renamed from: d */
        public static final String f126132d = "count";

        /* renamed from: e */
        public static final String f126133e = "searchTime";

        /* renamed from: f */
        public static final String[] f126134f = {"keyword", "channel", "count", "searchTime"};

        /* renamed from: g */
        public static final String[] f126135g = {" text", " integer", " integer", " integer"};

        public c() {
            super();
        }

        @Override // p527dw.C32661b.b
        /* renamed from: a */
        public String[] mo132805a() {
            return f126134f;
        }

        @Override // p527dw.C32661b.b
        /* renamed from: b */
        public String mo132806b() {
            return "search_history";
        }

        @Override // p527dw.C32661b.b
        /* renamed from: c */
        public String[] mo132807c() {
            return f126135g;
        }
    }
}
