package com.chaoxing.dao;

import com.chaoxing.core.dao.AbstractC6770j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.dao.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6835h {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.dao.h$a */
    public static class a extends AbstractC6770j {

        /* renamed from: d */
        public static final String f21319d = "commentTable";

        /* renamed from: e */
        public static final String f21320e = "CommentTable";

        /* renamed from: f */
        public static final String f21321f = "ssid";

        /* renamed from: g */
        public static final String f21322g = "title";

        /* renamed from: h */
        public static final String f21323h = "timer";

        /* renamed from: i */
        public static final String f21324i = "publisher";

        /* renamed from: j */
        public static final String f21325j = "CREATE TABLE CommentTable(ssid int , title TEXT ,timer TEXT ,publisher TEXT);";

        /* renamed from: k */
        public static String[] f21326k = {"ssid", "title", "timer", "publisher"};

        /* renamed from: l */
        public static String[] f21327l = {" TEXT", " TEXT", " TEXT", " TEXT"};

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: b */
        public String[] mo4380b() {
            return null;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: a */
        public String[] mo4379a() {
            return f21326k;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: c */
        public String mo4381c() {
            return "commentTable";
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: d */
        public String[] mo4382d() {
            return f21327l;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.dao.h$b */
    public static class b extends AbstractC6770j {

        /* renamed from: d */
        public static final String f21328d = "bookMark";

        /* renamed from: e */
        public static final String f21329e = "ssid";

        /* renamed from: f */
        public static final String f21330f = "title";

        /* renamed from: g */
        public static final String f21331g = "pageType";

        /* renamed from: h */
        public static final String f21332h = "pageNo";

        /* renamed from: i */
        public static final String f21333i = "remark";

        /* renamed from: j */
        public static final String f21334j = "bmType";

        /* renamed from: k */
        public static final String f21335k = "insertTime";

        /* renamed from: l */
        public static final String f21336l = "updateTime";

        /* renamed from: m */
        public static final String f21337m = "isDefault";

        /* renamed from: n */
        public static final String f21338n = "fontType";

        /* renamed from: o */
        public static final String f21339o = "fontNo";

        /* renamed from: p */
        public static final String f21340p = "readRecord";

        /* renamed from: q */
        public static final String f21341q = "fontTitle";

        /* renamed from: r */
        public static final String f21342r = "fontName";

        /* renamed from: s */
        public static String[] f21343s = {"ssid", "title", "pageType", "pageNo", "remark", "bmType", "insertTime", "updateTime", "fontType", "fontNo", "readRecord"};

        /* renamed from: t */
        public static String[] f21344t = {" TEXT NOT NULL", " TEXT", " INTEGER NOT NULL DEFAULT 0", " INTEGER NOT NULL DEFAULT 1", " TEXT", " INTEGER NOT NULL DEFAULT 0", " LONG", " LONG", " TEXT", " INTEGER NOT NULL DEFAULT 0", " TEXT"};

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: b */
        public String[] mo4380b() {
            return null;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: a */
        public String[] mo4379a() {
            return f21343s;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: c */
        public String mo4381c() {
            return "bookMark";
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: d */
        public String[] mo4382d() {
            return f21344t;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.dao.h$c */
    public static class c extends AbstractC6770j {

        /* renamed from: d */
        public static final String f21345d = "book_mark_cloud_log";

        /* renamed from: e */
        public static final String f21346e = "ssid";

        /* renamed from: f */
        public static final String f21347f = "user_name";

        /* renamed from: g */
        public static final String f21348g = "revision";

        /* renamed from: h */
        public static final String f21349h = "last_update_md5";

        /* renamed from: i */
        public static final String f21350i = "update_time";

        /* renamed from: j */
        public static String[] f21351j = {"ssid", "user_name", "revision", "last_update_md5", "update_time"};

        /* renamed from: k */
        public static String[] f21352k = {" TEXT", " TEXT", " int", " TEXT", " INTEGER"};

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: b */
        public String[] mo4380b() {
            return null;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: a */
        public String[] mo4379a() {
            return f21351j;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: c */
        public String mo4381c() {
            return "book_mark_cloud_log";
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: d */
        public String[] mo4382d() {
            return f21352k;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.dao.h$d */
    public static class d extends AbstractC6770j {

        /* renamed from: d */
        public static final String f21353d = "bookNote";

        /* renamed from: e */
        public static final String f21354e = "bookID";

        /* renamed from: f */
        public static final String f21355f = "fileID";

        /* renamed from: g */
        public static final String f21356g = "boffset";

        /* renamed from: h */
        public static final String f21357h = "eoffset";

        /* renamed from: i */
        public static final String f21358i = "note";

        /* renamed from: j */
        public static final String f21359j = "bcontentID";

        /* renamed from: k */
        public static final String f21360k = "econtentID";

        /* renamed from: l */
        public static final String f21361l = "type";

        /* renamed from: m */
        public static final String f21362m = "color";

        /* renamed from: n */
        public static final String f21363n = "time";

        /* renamed from: o */
        public static final String f21364o = "date";

        /* renamed from: p */
        public static String[] f21365p = {"bookID", "fileID", "boffset", "eoffset", "bcontentID", "econtentID", "note", "type", "color", "time", "date"};

        /* renamed from: q */
        public static String[] f21366q = {" TEXT", " INTEGER", " TEXT", " TEXT", " TEXT", " TEXT", " TEXT", " INTEGER", " INTEGER", " LONG", " LONG"};

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: b */
        public String[] mo4380b() {
            return null;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: a */
        public String[] mo4379a() {
            return f21365p;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: c */
        public String mo4381c() {
            return "bookNote";
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: d */
        public String[] mo4382d() {
            return f21366q;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.dao.h$e */
    public static class e extends AbstractC6770j {

        /* renamed from: d */
        public static final String f21367d = "cloud_settings";

        /* renamed from: e */
        public static final String f21368e = "auto_cloud";

        /* renamed from: f */
        public static final String f21369f = "cloud_note";

        /* renamed from: g */
        public static final String f21370g = "cloud_bookmark";

        /* renamed from: h */
        public static final String f21371h = "cloud_classify";

        /* renamed from: i */
        public static final String f21372i = "cloud_books";

        /* renamed from: j */
        public static String[] f21373j = {"auto_cloud", "cloud_note", "cloud_bookmark", "cloud_classify", "cloud_books"};

        /* renamed from: k */
        public static String[] f21374k = {" int", " int", " int", " int", " int"};

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: b */
        public String[] mo4380b() {
            return null;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: a */
        public String[] mo4379a() {
            return f21373j;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: c */
        public String mo4381c() {
            return "cloud_settings";
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: d */
        public String[] mo4382d() {
            return f21374k;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.dao.h$f */
    public static class f extends AbstractC6770j {

        /* renamed from: d */
        public static final String f21375d = "db_version";

        /* renamed from: e */
        public static final String f21376e = "version";

        /* renamed from: f */
        public static final String f21377f = "remark";

        /* renamed from: g */
        public static final String f21378g = "update_time";

        /* renamed from: h */
        public static String[] f21379h = {"version", "remark", "update_time"};

        /* renamed from: i */
        public static String[] f21380i = {" int", " TEXT", " INTEGER"};

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: b */
        public String[] mo4380b() {
            return null;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: a */
        public String[] mo4379a() {
            return f21379h;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: c */
        public String mo4381c() {
            return "db_version";
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: d */
        public String[] mo4382d() {
            return f21380i;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.dao.h$g */
    public static class g extends AbstractC6770j {

        /* renamed from: d */
        public static final String f21381d = "bookFont";

        /* renamed from: e */
        public static final String f21382e = "fontTitle";

        /* renamed from: f */
        public static final String f21383f = "fontName";

        /* renamed from: g */
        public static final String f21384g = "fontDefault";

        /* renamed from: h */
        public static final String f21385h = "insertTime";

        /* renamed from: i */
        public static final String f21386i = "updateTime";

        /* renamed from: j */
        public static String[] f21387j = {"fontTitle", "fontName", "fontDefault", "insertTime", "updateTime"};

        /* renamed from: k */
        public static String[] f21388k = {" TEXT", " TEXT", " INTEGER NOT NULL DEFAULT 0", " LONG", " LONG"};

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: b */
        public String[] mo4380b() {
            return null;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: a */
        public String[] mo4379a() {
            return f21387j;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: c */
        public String mo4381c() {
            return "bookFont";
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: d */
        public String[] mo4382d() {
            return f21388k;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.dao.h$h */
    public static class h extends AbstractC6770j {

        /* renamed from: d */
        public static final String f21389d = "note_cloud_log";

        /* renamed from: e */
        public static final String f21390e = "ssid";

        /* renamed from: f */
        public static final String f21391f = "user_name";

        /* renamed from: g */
        public static final String f21392g = "revision";

        /* renamed from: h */
        public static final String f21393h = "last_update_md5";

        /* renamed from: i */
        public static final String f21394i = "update_time";

        /* renamed from: j */
        public static String[] f21395j = {"ssid", "user_name", "revision", "last_update_md5", "update_time"};

        /* renamed from: k */
        public static String[] f21396k = {" TEXT", " TEXT", " int", " TEXT", " INTEGER"};

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: b */
        public String[] mo4380b() {
            return null;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: a */
        public String[] mo4379a() {
            return f21395j;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: c */
        public String mo4381c() {
            return "note_cloud_log";
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: d */
        public String[] mo4382d() {
            return f21396k;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.dao.h$i */
    public static class i extends AbstractC6770j {

        /* renamed from: d */
        public static final String f21397d = "read_settings";

        /* renamed from: e */
        public static final String f21398e = "font";

        /* renamed from: f */
        public static final String f21399f = "font_name";

        /* renamed from: g */
        public static final String f21400g = "font_path";

        /* renamed from: h */
        public static final String f21401h = "font_default";

        /* renamed from: i */
        public static final String f21402i = "font_size";

        /* renamed from: j */
        public static final String f21403j = "line_space";

        /* renamed from: k */
        public static final String f21404k = "word_space";

        /* renamed from: l */
        public static final String f21405l = "page_left_space";

        /* renamed from: m */
        public static final String f21406m = "page_right_space";

        /* renamed from: n */
        public static final String f21407n = "page_top_space";

        /* renamed from: o */
        public static final String f21408o = "page_bottom_space";

        /* renamed from: p */
        public static final String f21409p = "foreground_color";

        /* renamed from: q */
        public static final String f21410q = "background_color";

        /* renamed from: r */
        public static final String f21411r = "background";

        /* renamed from: s */
        public static final String f21412s = "page_turn_mode";

        /* renamed from: t */
        public static final String f21413t = "update_time";

        /* renamed from: u */
        public static String[] f21414u = {"font", "font_name", "font_path", "font_default", "font_size", "line_space", "word_space", "page_left_space", "page_right_space", "page_top_space", "page_bottom_space", "foreground_color", "background_color", "background", "page_turn_mode", "update_time"};

        /* renamed from: v */
        public static String[] f21415v = {" TEXT", " TEXT", " TEXT", " int", " int", " int", " int", " int", " int", " int", " int", " int", " int", " TEXT", " int", " INTEGER"};

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: b */
        public String[] mo4380b() {
            return null;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: a */
        public String[] mo4379a() {
            return f21414u;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: c */
        public String mo4381c() {
            return "read_settings";
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: d */
        public String[] mo4382d() {
            return f21415v;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.dao.h$j */
    public static class j extends AbstractC6770j {

        /* renamed from: d */
        public static final String f21416d = "share_records";

        /* renamed from: e */
        public static final String f21417e = "ssid";

        /* renamed from: f */
        public static final String f21418f = "user_name";

        /* renamed from: g */
        public static final String f21419g = "share";

        /* renamed from: h */
        public static final String f21420h = "data_type";

        /* renamed from: i */
        public static final String f21421i = "update_time";

        /* renamed from: j */
        public static String[] f21422j = {"ssid", "user_name", "share", "data_type", "update_time"};

        /* renamed from: k */
        public static String[] f21423k = {" TEXT", " TEXT", " int", " int", " INTEGER"};

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: b */
        public String[] mo4380b() {
            return null;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: a */
        public String[] mo4379a() {
            return f21422j;
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: c */
        public String mo4381c() {
            return "share_records";
        }

        @Override // com.chaoxing.core.dao.AbstractC6770j
        /* renamed from: d */
        public String[] mo4382d() {
            return f21423k;
        }
    }
}
