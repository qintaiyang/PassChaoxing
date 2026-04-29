package cr;

import br.AbstractC3014b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cr.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C32294c {

    /* renamed from: a */
    public static final String f124572a = "ssreader_db_sqlite.sqlite";

    /* renamed from: b */
    public static final int f124573b = 1;

    /* renamed from: c */
    public static final int f124574c = 2;

    /* renamed from: d */
    public static final int f124575d = 3;

    /* renamed from: e */
    public static final int f124576e = 4;

    /* renamed from: f */
    public static final int f124577f = 5;

    /* renamed from: g */
    public static final int f124578g = 6;

    /* renamed from: h */
    public static final int f124579h = 10;

    /* renamed from: i */
    public static final int f124580i = 11;

    /* renamed from: j */
    public static final int f124581j = 12;

    /* renamed from: k */
    public static final int f124582k = 12;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cr.c$a */
    public static final class a extends AbstractC3014b {

        /* renamed from: d */
        public static final String f124583d = "tb_book_sync";

        /* renamed from: e */
        public static final String f124584e = "uid";

        /* renamed from: f */
        public static final String f124585f = "operate";

        /* renamed from: g */
        public static final String f124586g = "key";

        /* renamed from: h */
        public static final String f124587h = "source";

        /* renamed from: i */
        public static final String f124588i = "content";

        /* renamed from: j */
        public static final String[] f124589j = {"_id", "uid", "operate", "key", "source", "content"};

        /* renamed from: k */
        public static final String[] f124590k = {" INTEGER PRIMARY KEY", " TEXT", " INTEGER NOT NULL DEFAULT 0", " TEXT", " INTEGER", " TEXT"};

        @Override // br.AbstractC3014b
        /* renamed from: b */
        public String[] mo4581b() {
            return null;
        }

        @Override // br.AbstractC3014b
        /* renamed from: a */
        public String[] mo4580a() {
            return f124589j;
        }

        @Override // br.AbstractC3014b
        /* renamed from: c */
        public String mo4582c() {
            return "tb_book_sync";
        }

        @Override // br.AbstractC3014b
        /* renamed from: d */
        public String[] mo4583d() {
            return f124590k;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cr.c$b */
    public static final class b extends AbstractC3014b {

        /* renamed from: d */
        public static final String f124591d = "t_books";

        /* renamed from: e */
        public static final String f124592e = "title";

        /* renamed from: f */
        public static final String f124593f = "author";

        /* renamed from: g */
        public static final String f124594g = "publisher";

        /* renamed from: h */
        public static final String f124595h = "publishdate";

        /* renamed from: i */
        public static final String f124596i = "subject";

        /* renamed from: j */
        public static final String f124597j = "_id";

        /* renamed from: k */
        public static final String f124598k = "startPage";

        /* renamed from: l */
        public static final String f124599l = "pageNum";

        /* renamed from: m */
        public static final String f124600m = "bookType";

        /* renamed from: n */
        public static final String f124601n = "bookPath";

        /* renamed from: o */
        public static final String f124602o = "cover";

        /* renamed from: p */
        public static final String f124603p = "bookSource";

        /* renamed from: q */
        public static final String f124604q = "md5";

        /* renamed from: r */
        public static final String f124605r = "pageUrl";

        /* renamed from: s */
        public static final String[] f124606s = {"_id", "bookType", "bookPath", "title", "author", "subject", "publisher", "publishdate", "pageNum", "startPage", "bookSource", "cover", "md5", "pageUrl"};

        /* renamed from: t */
        public static final String[] f124607t = {" TEXT PRIMARY KEY", " INTEGER NOT NULL DEFAULT 0", " TEXT", " TEXT", " TEXT", " TEXT", " TEXT", " TEXT", " INTEGER NOT NULL DEFAULT 0", " INTEGER NOT NULL DEFAULT 0", " INTEGER NOT NULL DEFAULT 0", " TEXT", " TEXT", " TEXT"};

        @Override // br.AbstractC3014b
        /* renamed from: b */
        public String[] mo4581b() {
            return null;
        }

        @Override // br.AbstractC3014b
        /* renamed from: a */
        public String[] mo4580a() {
            return f124606s;
        }

        @Override // br.AbstractC3014b
        /* renamed from: c */
        public String mo4582c() {
            return "t_books";
        }

        @Override // br.AbstractC3014b
        /* renamed from: d */
        public String[] mo4583d() {
            return f124607t;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cr.c$c */
    public static final class c extends AbstractC3014b {

        /* renamed from: d */
        public static final String f124608d = "t_classifys";

        /* renamed from: e */
        public static final String f124609e = "uuid";

        /* renamed from: f */
        public static final String f124610f = "name";

        /* renamed from: g */
        public static final String f124611g = "orderBy";

        /* renamed from: h */
        public static final String f124612h = "type";

        /* renamed from: i */
        public static final String f124613i = "insertTime";

        /* renamed from: j */
        public static final String f124614j = "updateTime";

        /* renamed from: k */
        public static final String f124615k = "insertTime";

        /* renamed from: l */
        public static final String[] f124616l = {"_id", "uuid", "name", "orderBy", "insertTime", "updateTime"};

        /* renamed from: m */
        public static final String[] f124617m = {" INTEGER NOT NULL DEFAULT 0", " TEXT PRIMARY KEY", " TEXT NOT NULL", " INTEGER NOT NULL DEFAULT 0", " INTEGER NOT NULL", " INTEGER NOT NULL"};

        @Override // br.AbstractC3014b
        /* renamed from: b */
        public String[] mo4581b() {
            return null;
        }

        @Override // br.AbstractC3014b
        /* renamed from: a */
        public String[] mo4580a() {
            return f124616l;
        }

        @Override // br.AbstractC3014b
        /* renamed from: c */
        public String mo4582c() {
            return "t_classifys";
        }

        @Override // br.AbstractC3014b
        /* renamed from: d */
        public String[] mo4583d() {
            return f124617m;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cr.c$d */
    public static final class d extends AbstractC3014b {

        /* renamed from: d */
        public static final String f124618d = "t_recent";

        /* renamed from: e */
        public static final String f124619e = "ssid";

        /* renamed from: f */
        public static final String f124620f = "pageType";

        /* renamed from: g */
        public static final String f124621g = "pageNo";

        /* renamed from: h */
        public static final String f124622h = "fromType";

        /* renamed from: i */
        public static final String f124623i = "extInfo";

        /* renamed from: j */
        public static final String f124624j = "insertTime";

        /* renamed from: k */
        public static final String f124625k = "updateTime";

        /* renamed from: l */
        public static final String[] f124626l = {"ssid", "pageType", "pageNo", "fromType", "extInfo", "insertTime", "updateTime"};

        /* renamed from: m */
        public static final String[] f124627m = {" TEXT PRIMARY KEY", " INTEGER NOT NULL DEFAULT 0", " INTEGER NOT NULL DEFAULT 0", " INTEGER NOT NULL DEFAULT 0", " TEXT", " INTEGER NOT NULL", " INTEGER NOT NULL"};

        @Override // br.AbstractC3014b
        /* renamed from: b */
        public String[] mo4581b() {
            return null;
        }

        @Override // br.AbstractC3014b
        /* renamed from: a */
        public String[] mo4580a() {
            return f124626l;
        }

        @Override // br.AbstractC3014b
        /* renamed from: c */
        public String mo4582c() {
            return "t_recent";
        }

        @Override // br.AbstractC3014b
        /* renamed from: d */
        public String[] mo4583d() {
            return f124627m;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cr.c$e */
    public static final class e extends AbstractC3014b {

        /* renamed from: d */
        public static final String f124628d = "t_shelf";

        /* renamed from: e */
        public static final String f124629e = "_id";

        /* renamed from: f */
        public static final String f124630f = "completed";

        /* renamed from: g */
        public static final String f124631g = "classify";

        /* renamed from: h */
        public static final String f124632h = "bookProtocol";

        /* renamed from: i */
        public static final String f124633i = "orderBy";

        /* renamed from: j */
        public static final String f124634j = "insertTime";

        /* renamed from: k */
        public static final String f124635k = "updateTime";

        /* renamed from: l */
        public static final String f124636l = "orderBy desc";

        /* renamed from: m */
        public static final String f124637m = "updateTime desc";

        /* renamed from: n */
        public static final String[] f124638n = {"_id", "completed", "bookProtocol", "classify", "orderBy", "insertTime", "updateTime"};

        /* renamed from: o */
        public static final String[] f124639o = {" TEXT PRIMARY KEY", " INTEGER NOT NULL DEFAULT 0", " TEXT", " TEXT", " INTEGER NOT NULL DEFAULT 0", " INTEGER NOT NULL", " INTEGER NOT NULL"};

        @Override // br.AbstractC3014b
        /* renamed from: b */
        public String[] mo4581b() {
            return null;
        }

        @Override // br.AbstractC3014b
        /* renamed from: a */
        public String[] mo4580a() {
            return f124638n;
        }

        @Override // br.AbstractC3014b
        /* renamed from: c */
        public String mo4582c() {
            return "t_shelf";
        }

        @Override // br.AbstractC3014b
        /* renamed from: d */
        public String[] mo4583d() {
            return f124639o;
        }
    }
}
