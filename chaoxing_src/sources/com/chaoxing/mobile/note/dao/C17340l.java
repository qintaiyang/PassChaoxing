package com.chaoxing.mobile.note.dao;

import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.core.dao.AbstractC6770j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.dao.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17340l extends AbstractC6770j {

    /* renamed from: d */
    public static final String f61899d = "edit_record";

    /* renamed from: e */
    public static final String f61900e = "id";

    /* renamed from: f */
    public static final String f61901f = "local_id";

    /* renamed from: i */
    public static final String f61904i = "create_time";

    /* renamed from: g */
    public static final String f61902g = "TYPE";

    /* renamed from: h */
    public static final String f61903h = "user_puid";

    /* renamed from: j */
    public static final String f61905j = "info_json";

    /* renamed from: k */
    public static final String[] f61906k = {"id", "local_id", f61902g, f61903h, "create_time", f61905j};

    /* renamed from: l */
    public static final String[] f61907l = {" integer", " text", " integer", " text", " integer", " text"};

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: b */
    public String[] mo4380b() {
        return null;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: e */
    public boolean mo4383e(SQLiteDatabase db2, int oldVersion, int newVersion) {
        return false;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: a */
    public String[] mo4379a() {
        return f61906k;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f61899d;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f61907l;
    }
}
