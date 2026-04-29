package com.chaoxing.mobile.rklive;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.core.dao.AbstractC6770j;
import com.chaoxing.core.dao.C6761a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.rklive.w1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21763w1 extends AbstractC6770j {

    /* renamed from: d */
    public static final String f80291d = "tb_cc_course";

    /* renamed from: e */
    public static final String f80292e = "id";

    /* renamed from: f */
    public static final String f80293f = "classify";

    /* renamed from: g */
    public static final String f80294g = "course_name";

    /* renamed from: i */
    public static final String f80296i = "expiry_time";

    /* renamed from: j */
    public static final String f80297j = "chapter_count";

    /* renamed from: k */
    public static final String f80298k = "time_stamp";

    /* renamed from: l */
    public static final String f80299l = "share";

    /* renamed from: m */
    public static final String f80300m = "puid";

    /* renamed from: h */
    public static final String f80295h = "cover_img";

    /* renamed from: n */
    public static String[] f80301n = {"id", "classify", "course_name", f80295h, "expiry_time", "chapter_count", "time_stamp", "share", "puid"};

    /* renamed from: o */
    public static final String[] f80302o = {" integer", " text", " text", " text", " text", " integer", " text", " text", " text"};

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: b */
    public String[] mo4380b() {
        return null;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: a */
    public String[] mo4379a() {
        return f80301n;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f80291d;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f80302o;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: e */
    public boolean mo4383e(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
        if (oldVersion >= 51) {
            return false;
        }
        C6761a.m24578g(db2, f80291d);
        C6761a.m24577f(db2, this, f80291d);
        return true;
    }
}
