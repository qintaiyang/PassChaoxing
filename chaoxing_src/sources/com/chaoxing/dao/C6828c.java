package com.chaoxing.dao;

import com.chaoxing.core.dao.AbstractC6770j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.dao.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class C6828c {

    /* renamed from: a */
    public static final String f21239a = "ssreader_db_sqlite.sqlite";

    /* renamed from: b */
    public static final int f21240b = 1;

    /* renamed from: c */
    public static final int f21241c = 2;

    /* renamed from: d */
    public static final int f21242d = 3;

    /* renamed from: e */
    public static final int f21243e = 4;

    /* renamed from: f */
    public static final int f21244f = 5;

    /* renamed from: g */
    public static final int f21245g = 6;

    /* renamed from: h */
    public static final int f21246h = 10;

    /* renamed from: i */
    public static final int f21247i = 11;

    /* renamed from: j */
    public static final int f21248j = 12;

    /* renamed from: k */
    public static final int f21249k = 13;

    /* renamed from: l */
    public static final int f21250l = 14;

    /* renamed from: m */
    public static final int f21251m = 15;

    /* renamed from: n */
    public static final int f21252n = 15;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.dao.c$a */
    public static final class a extends AbstractC6770j {

        /* renamed from: d */
        public static final String f21253d = "tb_book_sync";

        /* renamed from: e */
        public static final String f21254e = "uid";

        /* renamed from: f */
        public static final String f21255f = "operate";

        /* renamed from: g */
        public static final String f21256g = "key";

        /* renamed from: h */
        public static final String f21257h = "source";

        /* renamed from: i */
        public static final String f21258i = "content";

        /* renamed from: j */
        public static final String[] f21259j = {"_id", "uid", "operate", "key", "source", "content"};

        /* renamed from: k */
        public static final String[] f21260k = {" INTEGER PRIMARY KEY", " TEXT", " INTEGER NOT NULL DEFAULT 0", " TEXT", " INTEGER", " TEXT"};

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: b */
        public String[] mo4380b() {
            return null;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: a */
        public String[] mo4379a() {
            return f21259j;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: c */
        public String mo4381c() {
            return "tb_book_sync";
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: d */
        public String[] mo4382d() {
            return f21260k;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.dao.c$b */
    public static final class b extends AbstractC6770j {

        /* renamed from: d */
        public static final String f21261d = "t_books";

        /* renamed from: e */
        public static final String f21262e = "title";

        /* renamed from: f */
        public static final String f21263f = "author";

        /* renamed from: g */
        public static final String f21264g = "publisher";

        /* renamed from: h */
        public static final String f21265h = "publishdate";

        /* renamed from: i */
        public static final String f21266i = "subject";

        /* renamed from: j */
        public static final String f21267j = "_id";

        /* renamed from: k */
        public static final String f21268k = "startPage";

        /* renamed from: l */
        public static final String f21269l = "pageNum";

        /* renamed from: m */
        public static final String f21270m = "bookType";

        /* renamed from: n */
        public static final String f21271n = "bookPath";

        /* renamed from: o */
        public static final String f21272o = "cover";

        /* renamed from: p */
        public static final String f21273p = "bookSource";

        /* renamed from: q */
        public static final String f21274q = "md5";

        /* renamed from: r */
        public static final String f21275r = "pageUrl";

        /* renamed from: s */
        public static final String f21276s = "extras";

        /* renamed from: t */
        public static final String[] f21277t = {"_id", "bookType", "bookPath", "title", "author", "subject", "publisher", "publishdate", "pageNum", "startPage", "bookSource", "cover", "md5", "pageUrl", "extras"};

        /* renamed from: u */
        public static final String[] f21278u = {" TEXT PRIMARY KEY", " INTEGER NOT NULL DEFAULT 0", " TEXT", " TEXT", " TEXT", " TEXT", " TEXT", " TEXT", " INTEGER NOT NULL DEFAULT 0", " INTEGER NOT NULL DEFAULT 0", " INTEGER NOT NULL DEFAULT 0", " TEXT", " TEXT", " TEXT", " TEXT"};

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: b */
        public String[] mo4380b() {
            return null;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: a */
        public String[] mo4379a() {
            return f21277t;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: c */
        public String mo4381c() {
            return "t_books";
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: d */
        public String[] mo4382d() {
            return f21278u;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.dao.c$c */
    public static final class c extends AbstractC6770j {

        /* renamed from: d */
        public static final String f21279d = "t_classifys";

        /* renamed from: e */
        public static final String f21280e = "uuid";

        /* renamed from: f */
        public static final String f21281f = "name";

        /* renamed from: g */
        public static final String f21282g = "orderBy";

        /* renamed from: h */
        public static final String f21283h = "type";

        /* renamed from: i */
        public static final String f21284i = "insertTime";

        /* renamed from: j */
        public static final String f21285j = "updateTime";

        /* renamed from: k */
        public static final String f21286k = "insertTime";

        /* renamed from: l */
        public static final String[] f21287l = {"_id", "uuid", "name", "orderBy", "insertTime", "updateTime"};

        /* renamed from: m */
        public static final String[] f21288m = {" INTEGER NOT NULL DEFAULT 0", " TEXT PRIMARY KEY", " TEXT NOT NULL", " INTEGER NOT NULL DEFAULT 0", " INTEGER NOT NULL", " INTEGER NOT NULL"};

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: b */
        public String[] mo4380b() {
            return null;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: a */
        public String[] mo4379a() {
            return f21287l;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: c */
        public String mo4381c() {
            return "t_classifys";
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: d */
        public String[] mo4382d() {
            return f21288m;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.dao.c$d */
    public static final class d extends AbstractC6770j {

        /* renamed from: d */
        public static final String f21289d = "t_recent";

        /* renamed from: e */
        public static final String f21290e = "ssid";

        /* renamed from: f */
        public static final String f21291f = "pageType";

        /* renamed from: g */
        public static final String f21292g = "pageNo";

        /* renamed from: h */
        public static final String f21293h = "fromType";

        /* renamed from: i */
        public static final String f21294i = "extInfo";

        /* renamed from: j */
        public static final String f21295j = "insertTime";

        /* renamed from: k */
        public static final String f21296k = "updateTime";

        /* renamed from: l */
        public static final String[] f21297l = {"ssid", "pageType", "pageNo", "fromType", "extInfo", "insertTime", "updateTime"};

        /* renamed from: m */
        public static final String[] f21298m = {" TEXT PRIMARY KEY", " INTEGER NOT NULL DEFAULT 0", " INTEGER NOT NULL DEFAULT 0", " INTEGER NOT NULL DEFAULT 0", " TEXT", " INTEGER NOT NULL", " INTEGER NOT NULL"};

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: b */
        public String[] mo4380b() {
            return null;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: a */
        public String[] mo4379a() {
            return f21297l;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: c */
        public String mo4381c() {
            return "t_recent";
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: d */
        public String[] mo4382d() {
            return f21298m;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.dao.c$e */
    public static final class e extends AbstractC6770j {

        /* renamed from: d */
        public static final String f21299d = "t_shelf";

        /* renamed from: e */
        public static final String f21300e = "_id";

        /* renamed from: f */
        public static final String f21301f = "completed";

        /* renamed from: g */
        public static final String f21302g = "classify";

        /* renamed from: h */
        public static final String f21303h = "bookProtocol";

        /* renamed from: i */
        public static final String f21304i = "orderBy";

        /* renamed from: j */
        public static final String f21305j = "insertTime";

        /* renamed from: k */
        public static final String f21306k = "updateTime";

        /* renamed from: n */
        public static final String f21309n = "orderBy desc";

        /* renamed from: o */
        public static final String f21310o = "updateTime desc";

        /* renamed from: l */
        public static final String f21307l = "downloadTime";

        /* renamed from: m */
        public static final String f21308m = "imported";

        /* renamed from: p */
        public static final String[] f21311p = {"_id", "completed", "bookProtocol", "classify", "orderBy", "insertTime", "updateTime", f21307l, f21308m};

        /* renamed from: q */
        public static final String[] f21312q = {" TEXT PRIMARY KEY", " INTEGER NOT NULL DEFAULT 0", " TEXT", " TEXT", " INTEGER NOT NULL DEFAULT 0", " INTEGER NOT NULL", " INTEGER NOT NULL", " TEXT", " INTEGER NOT NULL DEFAULT 0"};

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: b */
        public String[] mo4380b() {
            return null;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: a */
        public String[] mo4379a() {
            return f21311p;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: c */
        public String mo4381c() {
            return "t_shelf";
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: d */
        public String[] mo4382d() {
            return f21312q;
        }
    }
}
