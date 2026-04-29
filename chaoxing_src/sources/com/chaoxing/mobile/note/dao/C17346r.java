package com.chaoxing.mobile.note.dao;

import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.core.dao.AbstractC6770j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.dao.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17346r extends AbstractC6770j {

    /* renamed from: A */
    public static final String f61979A = "action";

    /* renamed from: B */
    public static final String f61980B = "is_normal_save";

    /* renamed from: C */
    public static final String f61981C = "resourcesType";

    /* renamed from: D */
    public static final String f61982D = "resourcesId";

    /* renamed from: E */
    public static final String f61983E = "extension";

    /* renamed from: F */
    public static final String f61984F = "category";

    /* renamed from: d */
    public static final String f61993d = "note2";

    /* renamed from: e */
    public static final String f61994e = "id";

    /* renamed from: f */
    public static final String f61995f = "local_id";

    /* renamed from: g */
    public static final String f61996g = "user_id";

    /* renamed from: h */
    public static final String f61997h = "notebook_local_id";

    /* renamed from: i */
    public static final String f61998i = "content";

    /* renamed from: j */
    public static final String f61999j = "create_time";

    /* renamed from: k */
    public static final String f62000k = "title";

    /* renamed from: l */
    public static final String f62001l = "version_code";

    /* renamed from: m */
    public static final String f62002m = "stick";

    /* renamed from: n */
    public static final String f62003n = "type";

    /* renamed from: o */
    public static final String f62004o = "edit_status";

    /* renamed from: p */
    public static final String f62005p = "update_time";

    /* renamed from: q */
    public static final String f62006q = "quoteInfo";

    /* renamed from: r */
    public static final String f62007r = "transInfo";

    /* renamed from: s */
    public static final String f62008s = "attachment";

    /* renamed from: u */
    public static final String f62010u = "sort";

    /* renamed from: v */
    public static final String f62011v = "temp_attachment";

    /* renamed from: x */
    public static final String f62013x = "tag";

    /* renamed from: y */
    public static final String f62014y = "editor_data_id";

    /* renamed from: z */
    public static final String f62015z = "is_rtf";

    /* renamed from: t */
    public static final String f62009t = "picture_uploaded";

    /* renamed from: w */
    public static final String f62012w = "relation_id";

    /* renamed from: G */
    public static final String f61985G = "attachTitles";

    /* renamed from: H */
    public static final String f61986H = "heji_cid";

    /* renamed from: I */
    public static final String f61987I = "coopResource";

    /* renamed from: K */
    public static final String f61989K = "isNewNote";

    /* renamed from: L */
    public static final String f61990L = "isCover";

    /* renamed from: J */
    public static final String f61988J = "additionResource";

    /* renamed from: M */
    public static final String[] f61991M = {"id", "title", "local_id", "notebook_local_id", "content", "version_code", "edit_status", "stick", "type", "user_id", "create_time", "update_time", "quoteInfo", "transInfo", "attachment", "sort", f62009t, "temp_attachment", f62012w, "tag", "editor_data_id", "is_rtf", "action", "is_normal_save", "resourcesType", "resourcesId", "extension", "category", f61985G, f61986H, f61987I, f61989K, f61990L, f61988J};

    /* renamed from: N */
    public static final String[] f61992N = {" integer", " text", " text", " text", " text", " integer", " integer", " integer", " integer", " text", " integer", " integer", " text", " text", " text", " text", " integer", " text", " text", " text", " text", " integer", " integer", " integer", " integer", " text", " text", " integer", " text", " text", " text", " integer", " integer", " text"};

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: b */
    public String[] mo4380b() {
        return null;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: a */
    public String[] mo4379a() {
        return f61991M;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f61993d;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f61992N;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: e */
    public boolean mo4383e(SQLiteDatabase db2, int oldVersion, int newVersion) {
        return super.mo4383e(db2, oldVersion, newVersion);
    }
}
