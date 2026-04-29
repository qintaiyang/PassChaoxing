package com.chaoxing.mobile.note.dao;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.dao.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17344p extends C17346r {

    /* renamed from: O */
    public static final String f61966O = "note_draft";

    /* renamed from: P */
    public static final String f61967P = "note_uuid";

    /* renamed from: Q */
    public static final String f61968Q = "note_delete";

    /* renamed from: R */
    public static final String f61969R = "is_sync";

    /* renamed from: S */
    public static final String[] f61970S = {"id", "note_uuid", "title", "local_id", "notebook_local_id", "content", "version_code", "edit_status", "stick", "type", "user_id", "create_time", "update_time", "quoteInfo", "transInfo", "attachment", "sort", C17346r.f62009t, "temp_attachment", C17346r.f62012w, "tag", "editor_data_id", "is_rtf", "action", "is_normal_save", "resourcesType", "resourcesId", "extension", "note_delete", "is_sync", "category", C17346r.f61985G, C17346r.f61986H, C17346r.f61987I, C17346r.f61989K, C17346r.f61990L, C17346r.f61988J};

    /* renamed from: T */
    public static final String[] f61971T = {" integer", " text", " text", " text", " text", " text", " integer", " integer", " integer", " integer", " text", " integer", " integer", " text", " text", " text", " text", " integer", " text", " text", " text", " text", " integer", " integer", " integer", " integer", " text", " text", " integer", " integer", " integer", " text", " text", " text", " integer", " integer", " text"};

    @Override // com.chaoxing.mobile.note.dao.C17346r, com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: e */
    public boolean mo4383e(SQLiteDatabase db2, int oldVersion, int newVersion) {
        return false;
    }

    @Override // com.chaoxing.mobile.note.dao.C17346r, com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: a */
    public String[] mo4379a() {
        return f61970S;
    }

    @Override // com.chaoxing.mobile.note.dao.C17346r, com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f61966O;
    }

    @Override // com.chaoxing.mobile.note.dao.C17346r, com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f61971T;
    }
}
