package com.chaoxing.mobile.note.dao;

import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.core.dao.AbstractC6770j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.dao.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17349u extends AbstractC6770j {

    /* renamed from: d */
    public static final String f62042d = "threadlog";

    /* renamed from: e */
    public static final String f62043e = "id";

    /* renamed from: f */
    public static final String f62044f = "msg";

    /* renamed from: g */
    public static final String f62045g = "puid";

    /* renamed from: h */
    public static final String f62046h = "create_time";

    /* renamed from: i */
    public static final String[] f62047i = {"id", "msg", "puid", "create_time"};

    /* renamed from: j */
    public static final String[] f62048j = {" text", " text", " text", " integer"};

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
        return f62047i;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f62042d;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f62048j;
    }
}
