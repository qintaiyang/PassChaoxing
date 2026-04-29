package com.chaoxing.mobile.rklive;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.core.dao.AbstractC6770j;
import com.chaoxing.core.dao.C6761a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.rklive.v1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21760v1 extends AbstractC6770j {

    /* renamed from: d */
    public static final String f80262d = "tb_cc_chapter";

    /* renamed from: e */
    public static final String f80263e = "id";

    /* renamed from: k */
    public static final String f80269k = "teacher";

    /* renamed from: l */
    public static final String f80270l = "classify";

    /* renamed from: m */
    public static final String f80271m = "time_stamp";

    /* renamed from: r */
    public static final String f80276r = "file_path";

    /* renamed from: s */
    public static final String f80277s = "course_name";

    /* renamed from: t */
    public static final String f80278t = "share";

    /* renamed from: u */
    public static final String f80279u = "expiry_time";

    /* renamed from: x */
    public static final String f80282x = "puid";

    /* renamed from: f */
    public static final String f80264f = "course_id";

    /* renamed from: g */
    public static final String f80265g = "live_id";

    /* renamed from: h */
    public static final String f80266h = "record_id";

    /* renamed from: i */
    public static final String f80267i = "room_id";

    /* renamed from: j */
    public static final String f80268j = "chapter_name";

    /* renamed from: n */
    public static final String f80272n = "download_status";

    /* renamed from: o */
    public static final String f80273o = "chapter_index";

    /* renamed from: p */
    public static final String f80274p = "current_size";

    /* renamed from: q */
    public static final String f80275q = "total_size";

    /* renamed from: v */
    public static final String f80280v = "is_start_download";

    /* renamed from: w */
    public static final String f80281w = "download_url";

    /* renamed from: y */
    public static final String f80283y = "sub_room_id";

    /* renamed from: z */
    public static final String f80284z = "unzip_status";

    /* renamed from: A */
    public static String[] f80260A = {"id", f80264f, f80265g, f80266h, f80267i, f80268j, "teacher", "classify", "time_stamp", f80272n, f80273o, f80274p, f80275q, "file_path", "course_name", "share", "expiry_time", f80280v, f80281w, "puid", f80283y, f80284z};

    /* renamed from: B */
    public static final String[] f80261B = {" integer", " integer", " text", " text", " text", " text", " text", " text", " text", " integer", " integer", " integer", " integer", " text", " text", " text", " text", " integer", " text", " text", " text", " integer"};

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: b */
    public String[] mo4380b() {
        return null;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: a */
    public String[] mo4379a() {
        return f80260A;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f80262d;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f80261B;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: e */
    public boolean mo4383e(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
        if (oldVersion >= 51) {
            return false;
        }
        C6761a.m24578g(db2, f80262d);
        C6761a.m24577f(db2, this, f80262d);
        return true;
    }
}
