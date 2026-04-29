package sv;

import android.provider.BaseColumns;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sv.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40097a {

    /* renamed from: a */
    public static final String f146132a = "opds.sqlite3";

    /* renamed from: b */
    public static final int f146133b = 1;

    /* renamed from: c */
    public static final int f146134c = 2;

    /* renamed from: d */
    public static final int f146135d = 3;

    /* renamed from: e */
    public static final int f146136e = 16777216;

    /* renamed from: f */
    public static final int f146137f = 33554432;

    /* renamed from: g */
    public static final int f146138g = 50331652;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sv.a$b */
    public static abstract class b implements BaseColumns {
        /* renamed from: a */
        public abstract String[] mo163000a();

        /* renamed from: b */
        public abstract String mo163001b();

        /* renamed from: c */
        public abstract String[] mo163002c();

        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sv.a$c */
    public static final class c extends b {

        /* renamed from: a */
        public static final String f146139a = "libraries";

        /* renamed from: b */
        public static final String f146140b = "uuid";

        /* renamed from: c */
        public static final String f146141c = "title";

        /* renamed from: d */
        public static final String f146142d = "summary";

        /* renamed from: e */
        public static final String f146143e = "main";

        /* renamed from: f */
        public static final String f146144f = "search";

        /* renamed from: g */
        public static final String f146145g = "searchUrl";

        /* renamed from: h */
        public static final String f146146h = "morder";

        /* renamed from: i */
        public static final String[] f146147i = {"uuid", "title", "summary", "main", f146144f, f146145g, f146146h};

        /* renamed from: j */
        public static final String[] f146148j = {" text", " text", " text", " text", " text", " text", " text"};

        public c() {
            super();
        }

        @Override // sv.C40097a.b
        /* renamed from: a */
        public String[] mo163000a() {
            return f146147i;
        }

        @Override // sv.C40097a.b
        /* renamed from: b */
        public String mo163001b() {
            return f146139a;
        }

        @Override // sv.C40097a.b
        /* renamed from: c */
        public String[] mo163002c() {
            return f146148j;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sv.a$d */
    public static final class d extends b {

        /* renamed from: a */
        public static final String f146149a = "login_info";

        /* renamed from: b */
        public static final String f146150b = "uuid";

        /* renamed from: c */
        public static final String f146151c = "main";

        /* renamed from: d */
        public static final String f146152d = "username";

        /* renamed from: e */
        public static final String f146153e = "password";

        /* renamed from: f */
        public static String[] f146154f = {"uuid", "main", "username", "password"};

        /* renamed from: g */
        public static String[] f146155g = {" text", " text", " text", " text"};

        public d() {
            super();
        }

        @Override // sv.C40097a.b
        /* renamed from: a */
        public String[] mo163000a() {
            return f146154f;
        }

        @Override // sv.C40097a.b
        /* renamed from: b */
        public String mo163001b() {
            return "login_info";
        }

        @Override // sv.C40097a.b
        /* renamed from: c */
        public String[] mo163002c() {
            return f146155g;
        }
    }
}
