package com.chaoxing.mobile.note.dao;

import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.core.dao.AbstractC6770j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.dao.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17342n extends AbstractC6770j {

    /* renamed from: B */
    public static final String f61918B = "logo";

    /* renamed from: D */
    public static final String f61920D = "category";

    /* renamed from: d */
    public static final String f61923d = "note_book2";

    /* renamed from: e */
    public static final String f61924e = "id";

    /* renamed from: f */
    public static final String f61925f = "local_id";

    /* renamed from: g */
    public static final String f61926g = "p_cid";

    /* renamed from: h */
    public static final String f61927h = "user_id";

    /* renamed from: i */
    public static final String f61928i = "name";

    /* renamed from: j */
    public static final String f61929j = "introduce";

    /* renamed from: k */
    public static final String f61930k = "version_code";

    /* renamed from: l */
    public static final String f61931l = "edit_status";

    /* renamed from: m */
    public static final String f61932m = "open";

    /* renamed from: n */
    public static final String f61933n = "friends_groupid";

    /* renamed from: o */
    public static final String f61934o = "stick";

    /* renamed from: p */
    public static final String f61935p = "sort";

    /* renamed from: q */
    public static final String f61936q = "circle_groupids";

    /* renamed from: r */
    public static final String f61937r = "group_infos";

    /* renamed from: s */
    public static final String f61938s = "level";

    /* renamed from: t */
    public static final String f61939t = "create_time";

    /* renamed from: u */
    public static final String f61940u = "update_time";

    /* renamed from: x */
    public static final String f61943x = "tag";

    /* renamed from: v */
    public static final String f61941v = "usersGroupId";

    /* renamed from: w */
    public static final String f61942w = "deptIds";

    /* renamed from: y */
    public static final String f61944y = "canSync";

    /* renamed from: z */
    public static final String f61945z = "operable";

    /* renamed from: A */
    public static final String f61917A = "displayable";

    /* renamed from: C */
    public static final String f61919C = "authorName";

    /* renamed from: E */
    public static final String[] f61921E = {"id", "local_id", "p_cid", "name", "introduce", "friends_groupid", "circle_groupids", "group_infos", "version_code", "edit_status", "open", "stick", "user_id", "sort", "level", "create_time", "update_time", f61941v, f61942w, "tag", f61944y, f61945z, f61917A, "logo", f61919C, "category"};

    /* renamed from: F */
    public static final String[] f61922F = {" integer", " text", " text", " text", " text", " text", " text", " text", " integer", " integer", " integer", " integer", " text", " text", " integer", " integer", " integer", " text", " text", " text", " integer", " integer", " integer", " text", " text", " text"};

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: b */
    public String[] mo4380b() {
        return null;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: a */
    public String[] mo4379a() {
        return f61921E;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f61923d;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f61922F;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: e */
    public boolean mo4383e(SQLiteDatabase db2, int oldVersion, int newVersion) {
        return super.mo4383e(db2, oldVersion, newVersion);
    }
}
