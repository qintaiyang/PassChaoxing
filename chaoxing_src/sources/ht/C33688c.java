package ht;

import android.provider.BaseColumns;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ht.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33688c {

    /* renamed from: a */
    public static final String f128899a = "ssvideo.db";

    /* renamed from: b */
    public static final int f128900b = 6;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ht.c$b */
    public static abstract class b implements BaseColumns {
        /* renamed from: a */
        public abstract String[] mo136341a();

        /* renamed from: b */
        public abstract String mo136342b();

        /* renamed from: c */
        public abstract String[] mo136343c();

        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ht.c$c */
    public static final class c extends b {

        /* renamed from: a */
        public static String f128901a = "download_data";

        /* renamed from: b */
        public static String f128902b = "video_id";

        /* renamed from: c */
        public static String f128903c = "thread_id";

        /* renamed from: d */
        public static String f128904d = "thread_pos";

        /* renamed from: e */
        public static String f128905e = "thread_total";

        /* renamed from: f */
        public static final String[] f128906f = {d.f128909b, CrashHianalyticsData.THREAD_ID, "thread_pos", "thread_total"};

        /* renamed from: g */
        public static final String[] f128907g = {" INTEGER NOT NULL", " TEXT NOT NULL", " INTEGER NOT NULL", " INTEGER NOT NULL"};

        public c() {
            super();
        }

        @Override // ht.C33688c.b
        /* renamed from: a */
        public String[] mo136341a() {
            return f128906f;
        }

        @Override // ht.C33688c.b
        /* renamed from: b */
        public String mo136342b() {
            return f128901a;
        }

        @Override // ht.C33688c.b
        /* renamed from: c */
        public String[] mo136343c() {
            return f128907g;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ht.c$d */
    public static final class d extends b {

        /* renamed from: a */
        public static final String f128908a = "play_list";

        /* renamed from: e */
        public static final String f128912e = "category_id";

        /* renamed from: m */
        public static final String f128920m = "series_id";

        /* renamed from: p */
        public static final String f128923p = "date";

        /* renamed from: r */
        public static final String f128925r = "scoreCount";

        /* renamed from: b */
        public static final String f128909b = "video_id";

        /* renamed from: c */
        public static final String f128910c = "video_name";

        /* renamed from: d */
        public static final String f128911d = "speaker";

        /* renamed from: f */
        public static final String f128913f = "cover_name";

        /* renamed from: g */
        public static final String f128914g = "video_file_name";

        /* renamed from: h */
        public static final String f128915h = "current_play_time";

        /* renamed from: i */
        public static final String f128916i = "video_type";

        /* renamed from: j */
        public static final String f128917j = "remote_cover_url";

        /* renamed from: k */
        public static final String f128918k = "video_local_path";

        /* renamed from: l */
        public static final String f128919l = "m3u8_url";

        /* renamed from: n */
        public static final String f128921n = "current_play";

        /* renamed from: o */
        public static final String f128922o = "playtimes";

        /* renamed from: q */
        public static final String f128924q = "score";

        /* renamed from: s */
        public static final String f128926s = "video_abstract";

        /* renamed from: t */
        public static final String f128927t = "last_play";

        /* renamed from: u */
        public static final String f128928u = "last_progress";

        /* renamed from: v */
        public static final String f128929v = "total_count";

        /* renamed from: w */
        public static final String f128930w = "module_id";

        /* renamed from: x */
        public static final String[] f128931x = {f128909b, f128910c, f128911d, "category_id", f128913f, f128914g, f128915h, f128916i, f128917j, f128918k, f128919l, "series_id", f128921n, f128922o, "date", f128924q, "scoreCount", f128926s, f128927t, f128928u, f128929v, f128930w};

        /* renamed from: y */
        public static final String[] f128932y = {" VARCHAR PRIMARY KEY", " VARCHAR", " VARCHAR", " VARCHAR", " VARCHAR", " VARCHAR", " INTEGER NOT NULL  DEFAULT 0", " INTEGER NOT NULL  DEFAULT 0", " VARCHAR NOT NULL  DEFAULT 0", " VARCHAR", " VARCHAR NOT NULL  DEFAULT 0", " VARCHAR NOT NULL  DEFAULT 0", " INTEGER NOT NULL  DEFAULT 0", " VARCHAR", " VARCHAR", " VARCHAR DEFAULT 0", " VARCHAR DEFAULT 0", " VARCHAR", " INTEGER", " INTEGER", " INTEGER", " INTEGER"};

        public d() {
            super();
        }

        @Override // ht.C33688c.b
        /* renamed from: a */
        public String[] mo136341a() {
            return f128931x;
        }

        @Override // ht.C33688c.b
        /* renamed from: b */
        public String mo136342b() {
            return f128908a;
        }

        @Override // ht.C33688c.b
        /* renamed from: c */
        public String[] mo136343c() {
            return f128932y;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ht.c$e */
    public static final class e extends b {

        /* renamed from: a */
        public static final String f128933a = "play_record";

        /* renamed from: b */
        public static final String f128934b = "series_id";

        /* renamed from: c */
        public static final String f128935c = "video_episode";

        /* renamed from: d */
        public static final String f128936d = "play_length";

        /* renamed from: e */
        public static final String f128937e = "total_length";

        /* renamed from: f */
        public static final String f128938f = "last_update";

        /* renamed from: g */
        public static final String[] f128939g = {"series_id", f128935c, f128936d, f128937e, f128938f};

        /* renamed from: h */
        public static final String[] f128940h = {" VARCHAR", " VARCHAR", " VARCHAR", " VARCHAR", " LONG NOT NULL  DEFAULT 0"};

        public e() {
            super();
        }

        @Override // ht.C33688c.b
        /* renamed from: a */
        public String[] mo136341a() {
            return f128939g;
        }

        @Override // ht.C33688c.b
        /* renamed from: b */
        public String mo136342b() {
            return f128933a;
        }

        @Override // ht.C33688c.b
        /* renamed from: c */
        public String[] mo136343c() {
            return f128940h;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ht.c$f */
    public static final class f extends b {

        /* renamed from: a */
        public static String f128941a = "local_video";

        /* renamed from: b */
        public static String f128942b = "series_id";

        /* renamed from: c */
        public static String f128943c = "video_id";

        /* renamed from: d */
        public static String f128944d = "video_name";

        /* renamed from: e */
        public static String f128945e = "video_file_length";

        /* renamed from: f */
        public static String f128946f = "speaker";

        /* renamed from: g */
        public static String f128947g = "category_id";

        /* renamed from: h */
        public static String f128948h = "cover_name";

        /* renamed from: i */
        public static String f128949i = "video_file_name";

        /* renamed from: j */
        public static String f128950j = "video_local_path";

        /* renamed from: k */
        public static String f128951k = "video_download_status";

        /* renamed from: l */
        public static String f128952l = "video_download_progress";

        /* renamed from: m */
        public static String f128953m = "video_download_remote_file_url";

        /* renamed from: n */
        public static String f128954n = "video_download_remote_cover_url";

        /* renamed from: o */
        public static String f128955o = "video_abstract";

        /* renamed from: p */
        public static String f128956p = "module_id";

        /* renamed from: q */
        public static final String[] f128957q = {"series_id", d.f128909b, d.f128910c, "video_file_length", d.f128911d, "category_id", d.f128913f, d.f128914g, d.f128918k, "video_download_status", "video_download_progress", "video_download_remote_file_url", "video_download_remote_cover_url", d.f128926s, d.f128930w};

        /* renamed from: r */
        public static final String[] f128958r = {" VARCHAR ", " VARCHAR ", " INTEGER NOT NULL DEFAULT 0", " VARCHAR", " VARCHAR", " VARCHAR", " VARCHAR", " VARCHAR", " VARCHAR", " INTEGER NOT NULL  DEFAULT 0", " INTEGER NOT NULL  DEFAULT 0", " VARCHAR DEFAULT 0", " VARCHAR DEFAULT 0", " VARCHAR", " INTEGER"};

        public f() {
            super();
        }

        @Override // ht.C33688c.b
        /* renamed from: a */
        public String[] mo136341a() {
            return f128957q;
        }

        @Override // ht.C33688c.b
        /* renamed from: b */
        public String mo136342b() {
            return f128941a;
        }

        @Override // ht.C33688c.b
        /* renamed from: c */
        public String[] mo136343c() {
            return f128958r;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ht.c$g */
    public static final class g extends b {

        /* renamed from: a */
        public static final String f128959a = "video_category";

        /* renamed from: b */
        public static final String f128960b = "category_id";

        /* renamed from: c */
        public static final String f128961c = "category_name";

        /* renamed from: d */
        public static final String[] f128962d = {"category_id", f128961c};

        /* renamed from: e */
        public static final String[] f128963e = {" VARCHAR PRIMARY KEY", " VARCHAR"};

        public g() {
            super();
        }

        @Override // ht.C33688c.b
        /* renamed from: a */
        public String[] mo136341a() {
            return f128962d;
        }

        @Override // ht.C33688c.b
        /* renamed from: b */
        public String mo136342b() {
            return f128959a;
        }

        @Override // ht.C33688c.b
        /* renamed from: c */
        public String[] mo136343c() {
            return f128963e;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ht.c$h */
    public static final class h extends b {

        /* renamed from: a */
        public static String f128964a = "video_series";

        /* renamed from: b */
        public static String f128965b = "cateId";

        /* renamed from: c */
        public static String f128966c = "id";

        /* renamed from: d */
        public static String f128967d = "title";

        /* renamed from: e */
        public static String f128968e = "keywords";

        /* renamed from: f */
        public static String f128969f = "searchTag";

        /* renamed from: g */
        public static String f128970g = "institution";

        /* renamed from: h */
        public static String f128971h = "lecturer";

        /* renamed from: i */
        public static String f128972i = "lecturerPos";

        /* renamed from: j */
        public static String f128973j = "lecturerImg";

        /* renamed from: k */
        public static String f128974k = "lecturerIntro";

        /* renamed from: l */
        public static String f128975l = "source";

        /* renamed from: m */
        public static String f128976m = "summary";

        /* renamed from: n */
        public static String f128977n = "cover";

        /* renamed from: o */
        public static String f128978o = "coverLarge";

        /* renamed from: p */
        public static final String[] f128979p = {"cateId", "id", "title", "keywords", "searchTag", "institution", "lecturer", "lecturerPos", "lecturerImg", "lecturerIntro", "source", "summary", "cover", "coverLarge"};

        /* renamed from: q */
        public static final String[] f128980q = {" text", " text", " text", " text", " text", " text", " text", " text", " text", " text", " text", " text", " text", " text"};

        public h() {
            super();
        }

        @Override // ht.C33688c.b
        /* renamed from: a */
        public String[] mo136341a() {
            return f128979p;
        }

        @Override // ht.C33688c.b
        /* renamed from: b */
        public String mo136342b() {
            return f128964a;
        }

        @Override // ht.C33688c.b
        /* renamed from: c */
        public String[] mo136343c() {
            return f128980q;
        }
    }
}
