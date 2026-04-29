package p012ab;

import android.provider.BaseColumns;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ab.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0119b {

    /* renamed from: a */
    public static final String f357a = "chaoxingdownload.sqlite3";

    /* renamed from: b */
    public static final int f358b = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ab.b$b */
    public static abstract class b implements BaseColumns {
        /* renamed from: a */
        public abstract String[] mo595a();

        /* renamed from: b */
        public abstract String mo596b();

        /* renamed from: c */
        public abstract String[] mo597c();

        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ab.b$c */
    public static final class c extends b {

        /* renamed from: a */
        public static final String f359a = "downloading";

        /* renamed from: b */
        public static final String f360b = "id";

        /* renamed from: c */
        public static final String f361c = "url";

        /* renamed from: d */
        public static final String f362d = "existLen";

        /* renamed from: e */
        public static final String f363e = "totalLen";

        /* renamed from: f */
        public static final String[] f364f = {"id", "url", f362d, f363e};

        /* renamed from: g */
        public static final String[] f365g = {" text", " text", " integer", " integer"};

        public c() {
            super();
        }

        @Override // p012ab.C0119b.b
        /* renamed from: a */
        public String[] mo595a() {
            return f364f;
        }

        @Override // p012ab.C0119b.b
        /* renamed from: b */
        public String mo596b() {
            return f359a;
        }

        @Override // p012ab.C0119b.b
        /* renamed from: c */
        public String[] mo597c() {
            return f365g;
        }
    }
}
