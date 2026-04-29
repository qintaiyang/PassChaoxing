package cr;

import br.AbstractC3014b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cr.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32297f {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cr.f$a */
    public static class a extends AbstractC3014b {

        /* renamed from: d */
        public static final String f124643d = "commentTable";

        /* renamed from: e */
        public static final String f124644e = "CommentTable";

        /* renamed from: f */
        public static final String f124645f = "ssid";

        /* renamed from: g */
        public static final String f124646g = "title";

        /* renamed from: h */
        public static final String f124647h = "timer";

        /* renamed from: i */
        public static final String f124648i = "publisher";

        /* renamed from: j */
        public static final String f124649j = "CREATE TABLE CommentTable(ssid int , title TEXT ,timer TEXT ,publisher TEXT);";

        /* renamed from: k */
        public static String[] f124650k = {"ssid", "title", "timer", "publisher"};

        /* renamed from: l */
        public static String[] f124651l = {" TEXT", " TEXT", " TEXT", " TEXT"};

        @Override // br.AbstractC3014b
        /* renamed from: b */
        public String[] mo4581b() {
            return null;
        }

        @Override // br.AbstractC3014b
        /* renamed from: a */
        public String[] mo4580a() {
            return f124650k;
        }

        @Override // br.AbstractC3014b
        /* renamed from: c */
        public String mo4582c() {
            return "commentTable";
        }

        @Override // br.AbstractC3014b
        /* renamed from: d */
        public String[] mo4583d() {
            return f124651l;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cr.f$b */
    public static class b extends AbstractC3014b {

        /* renamed from: d */
        public static final String f124652d = "bookMark";

        /* renamed from: e */
        public static final String f124653e = "ssid";

        /* renamed from: f */
        public static final String f124654f = "title";

        /* renamed from: g */
        public static final String f124655g = "pageType";

        /* renamed from: h */
        public static final String f124656h = "pageNo";

        /* renamed from: i */
        public static final String f124657i = "remark";

        /* renamed from: j */
        public static final String f124658j = "bmType";

        /* renamed from: k */
        public static final String f124659k = "insertTime";

        /* renamed from: l */
        public static final String f124660l = "updateTime";

        /* renamed from: m */
        public static final String f124661m = "isDefault";

        /* renamed from: n */
        public static final String f124662n = "fontType";

        /* renamed from: o */
        public static final String f124663o = "fontNo";

        /* renamed from: p */
        public static final String f124664p = "readRecord";

        /* renamed from: q */
        public static final String f124665q = "fontTitle";

        /* renamed from: r */
        public static final String f124666r = "fontName";

        /* renamed from: s */
        public static String[] f124667s = {"ssid", "title", "pageType", "pageNo", "remark", "bmType", "insertTime", "updateTime", "fontType", "fontNo", "readRecord"};

        /* renamed from: t */
        public static String[] f124668t = {" TEXT NOT NULL", " TEXT", " INTEGER NOT NULL DEFAULT 0", " INTEGER NOT NULL DEFAULT 1", " TEXT", " INTEGER NOT NULL DEFAULT 0", " LONG", " LONG", " TEXT", " INTEGER NOT NULL DEFAULT 0", " TEXT"};

        @Override // br.AbstractC3014b
        /* renamed from: b */
        public String[] mo4581b() {
            return null;
        }

        @Override // br.AbstractC3014b
        /* renamed from: a */
        public String[] mo4580a() {
            return f124667s;
        }

        @Override // br.AbstractC3014b
        /* renamed from: c */
        public String mo4582c() {
            return "bookMark";
        }

        @Override // br.AbstractC3014b
        /* renamed from: d */
        public String[] mo4583d() {
            return f124668t;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cr.f$c */
    public static class c extends AbstractC3014b {

        /* renamed from: d */
        public static final String f124669d = "book_mark_cloud_log";

        /* renamed from: e */
        public static final String f124670e = "ssid";

        /* renamed from: f */
        public static final String f124671f = "user_name";

        /* renamed from: g */
        public static final String f124672g = "revision";

        /* renamed from: h */
        public static final String f124673h = "last_update_md5";

        /* renamed from: i */
        public static final String f124674i = "update_time";

        /* renamed from: j */
        public static String[] f124675j = {"ssid", "user_name", "revision", "last_update_md5", "update_time"};

        /* renamed from: k */
        public static String[] f124676k = {" TEXT", " TEXT", " int", " TEXT", " INTEGER"};

        @Override // br.AbstractC3014b
        /* renamed from: b */
        public String[] mo4581b() {
            return null;
        }

        @Override // br.AbstractC3014b
        /* renamed from: a */
        public String[] mo4580a() {
            return f124675j;
        }

        @Override // br.AbstractC3014b
        /* renamed from: c */
        public String mo4582c() {
            return "book_mark_cloud_log";
        }

        @Override // br.AbstractC3014b
        /* renamed from: d */
        public String[] mo4583d() {
            return f124676k;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cr.f$d */
    public static class d extends AbstractC3014b {

        /* renamed from: d */
        public static final String f124677d = "bookNote";

        /* renamed from: e */
        public static final String f124678e = "bookID";

        /* renamed from: f */
        public static final String f124679f = "fileID";

        /* renamed from: g */
        public static final String f124680g = "boffset";

        /* renamed from: h */
        public static final String f124681h = "eoffset";

        /* renamed from: i */
        public static final String f124682i = "note";

        /* renamed from: j */
        public static final String f124683j = "bcontentID";

        /* renamed from: k */
        public static final String f124684k = "econtentID";

        /* renamed from: l */
        public static final String f124685l = "type";

        /* renamed from: m */
        public static final String f124686m = "color";

        /* renamed from: n */
        public static final String f124687n = "time";

        /* renamed from: o */
        public static final String f124688o = "date";

        /* renamed from: p */
        public static String[] f124689p = {"bookID", "fileID", "boffset", "eoffset", "bcontentID", "econtentID", "note", "type", "color", "time", "date"};

        /* renamed from: q */
        public static String[] f124690q = {" TEXT", " INTEGER", " TEXT", " TEXT", " TEXT", " TEXT", " TEXT", " INTEGER", " INTEGER", " LONG", " LONG"};

        @Override // br.AbstractC3014b
        /* renamed from: b */
        public String[] mo4581b() {
            return null;
        }

        @Override // br.AbstractC3014b
        /* renamed from: a */
        public String[] mo4580a() {
            return f124689p;
        }

        @Override // br.AbstractC3014b
        /* renamed from: c */
        public String mo4582c() {
            return "bookNote";
        }

        @Override // br.AbstractC3014b
        /* renamed from: d */
        public String[] mo4583d() {
            return f124690q;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cr.f$e */
    public static class e extends AbstractC3014b {

        /* renamed from: d */
        public static final String f124691d = "cloud_settings";

        /* renamed from: e */
        public static final String f124692e = "auto_cloud";

        /* renamed from: f */
        public static final String f124693f = "cloud_note";

        /* renamed from: g */
        public static final String f124694g = "cloud_bookmark";

        /* renamed from: h */
        public static final String f124695h = "cloud_classify";

        /* renamed from: i */
        public static final String f124696i = "cloud_books";

        /* renamed from: j */
        public static String[] f124697j = {"auto_cloud", "cloud_note", "cloud_bookmark", "cloud_classify", "cloud_books"};

        /* renamed from: k */
        public static String[] f124698k = {" int", " int", " int", " int", " int"};

        @Override // br.AbstractC3014b
        /* renamed from: b */
        public String[] mo4581b() {
            return null;
        }

        @Override // br.AbstractC3014b
        /* renamed from: a */
        public String[] mo4580a() {
            return f124697j;
        }

        @Override // br.AbstractC3014b
        /* renamed from: c */
        public String mo4582c() {
            return "cloud_settings";
        }

        @Override // br.AbstractC3014b
        /* renamed from: d */
        public String[] mo4583d() {
            return f124698k;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cr.f$f */
    public static class f extends AbstractC3014b {

        /* renamed from: d */
        public static final String f124699d = "db_version";

        /* renamed from: e */
        public static final String f124700e = "version";

        /* renamed from: f */
        public static final String f124701f = "remark";

        /* renamed from: g */
        public static final String f124702g = "update_time";

        /* renamed from: h */
        public static String[] f124703h = {"version", "remark", "update_time"};

        /* renamed from: i */
        public static String[] f124704i = {" int", " TEXT", " INTEGER"};

        @Override // br.AbstractC3014b
        /* renamed from: b */
        public String[] mo4581b() {
            return null;
        }

        @Override // br.AbstractC3014b
        /* renamed from: a */
        public String[] mo4580a() {
            return f124703h;
        }

        @Override // br.AbstractC3014b
        /* renamed from: c */
        public String mo4582c() {
            return "db_version";
        }

        @Override // br.AbstractC3014b
        /* renamed from: d */
        public String[] mo4583d() {
            return f124704i;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cr.f$g */
    public static class g extends AbstractC3014b {

        /* renamed from: d */
        public static final String f124705d = "bookFont";

        /* renamed from: e */
        public static final String f124706e = "fontTitle";

        /* renamed from: f */
        public static final String f124707f = "fontName";

        /* renamed from: g */
        public static final String f124708g = "fontDefault";

        /* renamed from: h */
        public static final String f124709h = "insertTime";

        /* renamed from: i */
        public static final String f124710i = "updateTime";

        /* renamed from: j */
        public static String[] f124711j = {"fontTitle", "fontName", "fontDefault", "insertTime", "updateTime"};

        /* renamed from: k */
        public static String[] f124712k = {" TEXT", " TEXT", " INTEGER NOT NULL DEFAULT 0", " LONG", " LONG"};

        @Override // br.AbstractC3014b
        /* renamed from: b */
        public String[] mo4581b() {
            return null;
        }

        @Override // br.AbstractC3014b
        /* renamed from: a */
        public String[] mo4580a() {
            return f124711j;
        }

        @Override // br.AbstractC3014b
        /* renamed from: c */
        public String mo4582c() {
            return "bookFont";
        }

        @Override // br.AbstractC3014b
        /* renamed from: d */
        public String[] mo4583d() {
            return f124712k;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cr.f$h */
    public static class h extends AbstractC3014b {

        /* renamed from: d */
        public static final String f124713d = "note_cloud_log";

        /* renamed from: e */
        public static final String f124714e = "ssid";

        /* renamed from: f */
        public static final String f124715f = "user_name";

        /* renamed from: g */
        public static final String f124716g = "revision";

        /* renamed from: h */
        public static final String f124717h = "last_update_md5";

        /* renamed from: i */
        public static final String f124718i = "update_time";

        /* renamed from: j */
        public static String[] f124719j = {"ssid", "user_name", "revision", "last_update_md5", "update_time"};

        /* renamed from: k */
        public static String[] f124720k = {" TEXT", " TEXT", " int", " TEXT", " INTEGER"};

        @Override // br.AbstractC3014b
        /* renamed from: b */
        public String[] mo4581b() {
            return null;
        }

        @Override // br.AbstractC3014b
        /* renamed from: a */
        public String[] mo4580a() {
            return f124719j;
        }

        @Override // br.AbstractC3014b
        /* renamed from: c */
        public String mo4582c() {
            return "note_cloud_log";
        }

        @Override // br.AbstractC3014b
        /* renamed from: d */
        public String[] mo4583d() {
            return f124720k;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cr.f$i */
    public static class i extends AbstractC3014b {

        /* renamed from: d */
        public static final String f124721d = "read_settings";

        /* renamed from: e */
        public static final String f124722e = "font";

        /* renamed from: f */
        public static final String f124723f = "font_name";

        /* renamed from: g */
        public static final String f124724g = "font_path";

        /* renamed from: h */
        public static final String f124725h = "font_default";

        /* renamed from: i */
        public static final String f124726i = "font_size";

        /* renamed from: j */
        public static final String f124727j = "line_space";

        /* renamed from: k */
        public static final String f124728k = "word_space";

        /* renamed from: l */
        public static final String f124729l = "page_left_space";

        /* renamed from: m */
        public static final String f124730m = "page_right_space";

        /* renamed from: n */
        public static final String f124731n = "page_top_space";

        /* renamed from: o */
        public static final String f124732o = "page_bottom_space";

        /* renamed from: p */
        public static final String f124733p = "foreground_color";

        /* renamed from: q */
        public static final String f124734q = "background_color";

        /* renamed from: r */
        public static final String f124735r = "background";

        /* renamed from: s */
        public static final String f124736s = "page_turn_mode";

        /* renamed from: t */
        public static final String f124737t = "update_time";

        /* renamed from: u */
        public static String[] f124738u = {"font", "font_name", "font_path", "font_default", "font_size", "line_space", "word_space", "page_left_space", "page_right_space", "page_top_space", "page_bottom_space", "foreground_color", "background_color", "background", "page_turn_mode", "update_time"};

        /* renamed from: v */
        public static String[] f124739v = {" TEXT", " TEXT", " TEXT", " int", " int", " int", " int", " int", " int", " int", " int", " int", " int", " TEXT", " int", " INTEGER"};

        @Override // br.AbstractC3014b
        /* renamed from: b */
        public String[] mo4581b() {
            return null;
        }

        @Override // br.AbstractC3014b
        /* renamed from: a */
        public String[] mo4580a() {
            return f124738u;
        }

        @Override // br.AbstractC3014b
        /* renamed from: c */
        public String mo4582c() {
            return "read_settings";
        }

        @Override // br.AbstractC3014b
        /* renamed from: d */
        public String[] mo4583d() {
            return f124739v;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cr.f$j */
    public static class j extends AbstractC3014b {

        /* renamed from: d */
        public static final String f124740d = "share_records";

        /* renamed from: e */
        public static final String f124741e = "ssid";

        /* renamed from: f */
        public static final String f124742f = "user_name";

        /* renamed from: g */
        public static final String f124743g = "share";

        /* renamed from: h */
        public static final String f124744h = "data_type";

        /* renamed from: i */
        public static final String f124745i = "update_time";

        /* renamed from: j */
        public static String[] f124746j = {"ssid", "user_name", "share", "data_type", "update_time"};

        /* renamed from: k */
        public static String[] f124747k = {" TEXT", " TEXT", " int", " int", " INTEGER"};

        @Override // br.AbstractC3014b
        /* renamed from: b */
        public String[] mo4581b() {
            return null;
        }

        @Override // br.AbstractC3014b
        /* renamed from: a */
        public String[] mo4580a() {
            return f124746j;
        }

        @Override // br.AbstractC3014b
        /* renamed from: c */
        public String mo4582c() {
            return "share_records";
        }

        @Override // br.AbstractC3014b
        /* renamed from: d */
        public String[] mo4583d() {
            return f124747k;
        }
    }
}
