package p1161zl;

import com.chaoxing.core.dao.AbstractC6770j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zl.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41948a {

    /* renamed from: a */
    public static final String f152320a = "rssCache.db";

    /* renamed from: b */
    public static final int f152321b = 2;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zl.a$a */
    public static final class a extends AbstractC6770j {

        /* renamed from: d */
        public static final String f152322d = "favorite";

        /* renamed from: e */
        public static final String f152323e = "cataID";

        /* renamed from: f */
        public static final String f152324f = "newsID";

        /* renamed from: g */
        public static final String f152325g = "title";

        /* renamed from: h */
        public static final String f152326h = "cover";

        /* renamed from: i */
        public static final String f152327i = "pubData";

        /* renamed from: j */
        public static final String f152328j = "article";

        /* renamed from: k */
        public static final String f152329k = "abstract";

        /* renamed from: l */
        public static final String f152330l = "insertTime";

        /* renamed from: m */
        public static final String f152331m = "resourceType";

        /* renamed from: n */
        public static final String f152332n = "owner";

        /* renamed from: o */
        public static final String f152333o = "author";

        /* renamed from: p */
        public static final String f152334p = "isbn";

        /* renamed from: r */
        public static final String f152336r = "source";

        /* renamed from: s */
        public static final String f152337s = "sourceUrl";

        /* renamed from: t */
        public static final String f152338t = "siteId";

        /* renamed from: u */
        public static final String f152339u = "version";

        /* renamed from: q */
        public static final String f152335q = "detailUrl";

        /* renamed from: v */
        public static String[] f152340v = {"cataID", "newsID", "title", "cover", "pubData", "article", "abstract", "resourceType", "insertTime", "owner", "author", "isbn", f152335q, "source", "sourceUrl", "siteId", "version"};

        /* renamed from: w */
        public static String[] f152341w = {" text", " text", " text", " text", " text", " text", " text", " integer", " integer not null", " text", " text", " text", " text", " text", " text", " text", " integer default 0"};

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: b */
        public String[] mo4380b() {
            return null;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: a */
        public String[] mo4379a() {
            return f152340v;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: c */
        public String mo4381c() {
            return f152322d;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: d */
        public String[] mo4382d() {
            return f152341w;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zl.a$b */
    public static final class b extends AbstractC6770j {

        /* renamed from: d */
        public static final String f152342d = "rss_action_history";

        /* renamed from: e */
        public static final String f152343e = "id";

        /* renamed from: f */
        public static final String f152344f = "uuid";

        /* renamed from: g */
        public static final String f152345g = "resourceType";

        /* renamed from: h */
        public static final String f152346h = "action";

        /* renamed from: i */
        public static final String f152347i = "owner";

        /* renamed from: j */
        public static final String[] f152348j = {"id", "uuid", "resourceType", "action", "owner"};

        /* renamed from: k */
        public static final String[] f152349k = {" integer primary key", " text", " integer", " integer", " text"};

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: b */
        public String[] mo4380b() {
            return null;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: a */
        public String[] mo4379a() {
            return f152348j;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: c */
        public String mo4381c() {
            return f152342d;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: d */
        public String[] mo4382d() {
            return f152349k;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zl.a$c */
    public static final class c extends AbstractC6770j {

        /* renamed from: d */
        public static final String f152350d = "scannedRecords";

        /* renamed from: f */
        public static final String f152352f = "title";

        /* renamed from: g */
        public static final String f152353g = "author";

        /* renamed from: h */
        public static final String f152354h = "isbn";

        /* renamed from: k */
        public static final String f152357k = "year";

        /* renamed from: l */
        public static final String f152358l = "publisher";

        /* renamed from: m */
        public static final String f152359m = "introduce";

        /* renamed from: n */
        public static final String f152360n = "owner";

        /* renamed from: o */
        public static final String f152361o = "insertTime";

        /* renamed from: e */
        public static final String f152351e = "ssnum";

        /* renamed from: i */
        public static final String f152355i = "dxid";

        /* renamed from: j */
        public static final String f152356j = "coverUrl";

        /* renamed from: p */
        public static String[] f152362p = {f152351e, "title", "author", "isbn", f152355i, f152356j, "year", "publisher", "introduce", "owner", "insertTime"};

        /* renamed from: q */
        public static String[] f152363q = {" text not null primary key", " text", " text", " text not null", " text not null", " text", " text", " text", " text", " text", " integer"};

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: b */
        public String[] mo4380b() {
            return null;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: a */
        public String[] mo4379a() {
            return f152362p;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: c */
        public String mo4381c() {
            return f152350d;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: d */
        public String[] mo4382d() {
            return f152363q;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zl.a$d */
    public static final class d extends AbstractC6770j {

        /* renamed from: d */
        public static final String f152364d = "site";

        /* renamed from: e */
        public static final String f152365e = "cataID";

        /* renamed from: f */
        public static final String f152366f = "newsID";

        /* renamed from: g */
        public static final String f152367g = "title";

        /* renamed from: h */
        public static final String f152368h = "cover";

        /* renamed from: i */
        public static final String f152369i = "pubData";

        /* renamed from: j */
        public static final String f152370j = "article";

        /* renamed from: k */
        public static final String f152371k = "abstract";

        /* renamed from: l */
        public static final String f152372l = "resourceType";

        /* renamed from: n */
        public static final String f152374n = "insertTime";

        /* renamed from: o */
        public static final String f152375o = "newsOrder";

        /* renamed from: q */
        public static final String f152377q = "source";

        /* renamed from: r */
        public static final String f152378r = "sourceUrl";

        /* renamed from: s */
        public static final String f152379s = "version";

        /* renamed from: p */
        public static final String f152376p = "articleLink";

        /* renamed from: m */
        public static final String f152373m = "alreadyreadedusers";

        /* renamed from: t */
        public static final String f152380t = "reversion";

        /* renamed from: u */
        public static final String[] f152381u = {"cataID", "newsID", "title", "cover", "pubData", "article", f152376p, "abstract", "resourceType", f152373m, "insertTime", "source", "sourceUrl", "version", f152380t};

        /* renamed from: v */
        public static final String[] f152382v = {" text", " text", " text", " text", " text", " text", " text", " text", " integer", " text default \"\"", " integer not null", " text", " text", " integer default 0", " text"};

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: b */
        public String[] mo4380b() {
            return null;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: a */
        public String[] mo4379a() {
            return f152381u;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: c */
        public String mo4381c() {
            return "site";
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: d */
        public String[] mo4382d() {
            return f152382v;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zl.a$e */
    public static final class e extends AbstractC6770j {

        /* renamed from: d */
        public static final String f152383d = "subscription";

        /* renamed from: e */
        public static final String f152384e = "siteId";

        /* renamed from: g */
        public static final String f152386g = "cateId";

        /* renamed from: i */
        public static final String f152388i = "owner";

        /* renamed from: j */
        public static final String f152389j = "unitId";

        /* renamed from: k */
        public static final String f152390k = "siteOrder";

        /* renamed from: l */
        public static final String f152391l = "logoUrl";

        /* renamed from: m */
        public static final String f152392m = "cover";

        /* renamed from: n */
        public static final String f152393n = "resourceType";

        /* renamed from: q */
        public static final String f152396q = "abstract";

        /* renamed from: f */
        public static final String f152385f = "siteName";

        /* renamed from: h */
        public static final String f152387h = "cateName";

        /* renamed from: o */
        public static final String f152394o = "readOffline";

        /* renamed from: p */
        public static final String f152395p = "audioepisode";

        /* renamed from: r */
        public static final String f152397r = "lastUpdate";

        /* renamed from: s */
        public static String[] f152398s = {"siteId", f152385f, "cateId", f152387h, "owner", "unitId", "siteOrder", "logoUrl", "cover", "resourceType", f152394o, f152395p, "abstract", f152397r};

        /* renamed from: t */
        public static String[] f152399t = {" text", " text", " text", " text", " text", " text", " integer", " text", " text", " integer", " integer", " integer", " text", " integer"};

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: b */
        public String[] mo4380b() {
            return null;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: a */
        public String[] mo4379a() {
            return f152398s;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: c */
        public String mo4381c() {
            return "subscription";
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: d */
        public String[] mo4382d() {
            return f152399t;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zl.a$f */
    public static final class f extends AbstractC6770j {

        /* renamed from: d */
        public static final String f152400d = "usersetting";

        /* renamed from: e */
        public static final String f152401e = "username";

        /* renamed from: f */
        public static final String f152402f = "wifi_only";

        /* renamed from: g */
        public static final String f152403g = "rss_updated";

        /* renamed from: h */
        public static final String f152404h = "favorite_update";

        /* renamed from: i */
        public static final String f152405i = "rss_font_level";

        /* renamed from: j */
        public static final String[] f152406j = {"username", f152402f, f152403g, f152404h, f152405i};

        /* renamed from: k */
        public static final String[] f152407k = {" text not null primary key", " integer default 0", " integer default 0 ", " integer default 0 ", " integer default 1 "};

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: b */
        public String[] mo4380b() {
            return null;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: a */
        public String[] mo4379a() {
            return f152406j;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: c */
        public String mo4381c() {
            return f152400d;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: d */
        public String[] mo4382d() {
            return f152407k;
        }
    }
}
