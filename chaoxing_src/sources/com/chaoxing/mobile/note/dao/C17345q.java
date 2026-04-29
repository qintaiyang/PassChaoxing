package com.chaoxing.mobile.note.dao;

import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.core.dao.AbstractC6770j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.dao.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17345q extends AbstractC6770j {

    /* renamed from: d */
    public static final String f61972d = "note_group";

    /* renamed from: e */
    public static final String f61973e = "id";

    /* renamed from: f */
    public static final String f61974f = "puid";

    /* renamed from: g */
    public static final String f61975g = "group_id";

    /* renamed from: h */
    public static final String f61976h = "name";

    /* renamed from: i */
    public static final String[] f61977i = {"id", "puid", "group_id", "name"};

    /* renamed from: j */
    public static final String[] f61978j = {" integer", " text", " text", " text"};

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
        return f61977i;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f61972d;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f61978j;
    }
}
