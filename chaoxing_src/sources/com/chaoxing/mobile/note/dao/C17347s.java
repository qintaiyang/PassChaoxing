package com.chaoxing.mobile.note.dao;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.dao.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17347s extends C17346r {

    /* renamed from: O */
    public static final String f62016O = "note_his";

    /* renamed from: Q */
    public static final String f62018Q = "note_uuid";

    /* renamed from: R */
    public static final String f62019R = "note_delete";

    /* renamed from: S */
    public static final String f62020S = "is_sync";

    /* renamed from: P */
    public static final String f62017P = "thread_info";

    /* renamed from: T */
    public static final String[] f62021T = {"id", "note_uuid", "title", "local_id", "notebook_local_id", "content", "version_code", "edit_status", "stick", "type", "user_id", "create_time", "update_time", "quoteInfo", "transInfo", "attachment", "sort", C17346r.f62009t, "temp_attachment", C17346r.f62012w, f62017P, "tag", "editor_data_id", "is_rtf", "action", "is_normal_save", "resourcesType", "resourcesId", "extension", "category", "note_delete", "is_sync", C17346r.f61985G, C17346r.f61986H, C17346r.f61987I, C17346r.f61989K, C17346r.f61990L, C17346r.f61988J};

    /* renamed from: U */
    public static final String[] f62022U = {" integer", " text", " text", " text", " text", " text", " integer", " integer", " integer", " integer", " text", " integer", " integer", " text", " text", " text", " text", " integer", " text", " text", " text", " text", " text", " integer", " integer", " integer", " integer", " text", " text", " integer", " integer", " integer", " text", " text", " text", " integer", " integer", " text"};

    @Override // com.chaoxing.mobile.note.dao.C17346r, com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: a */
    public String[] mo4379a() {
        return f62021T;
    }

    @Override // com.chaoxing.mobile.note.dao.C17346r, com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f62016O;
    }

    @Override // com.chaoxing.mobile.note.dao.C17346r, com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f62022U;
    }
}
