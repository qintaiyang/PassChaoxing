package com.chaoxing.mobile.group.dao;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.core.dao.AbstractC6770j;
import com.chaoxing.core.dao.C6761a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.dao.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14138b0 extends AbstractC6770j {

    /* renamed from: d */
    public static final String f48522d = "newTopic";

    /* renamed from: e */
    public static final String f48523e = "uid";

    /* renamed from: f */
    public static final String f48524f = "groupId";

    /* renamed from: j */
    public static final String f48528j = "groupBBSId";

    /* renamed from: k */
    public static final String f48529k = "attachments";

    /* renamed from: l */
    public static final String f48530l = "temp_attachment";

    /* renamed from: m */
    public static final String f48531m = "uuid";

    /* renamed from: n */
    public static final String f48532n = "is_normal_save";

    /* renamed from: o */
    public static final String f48533o = "rtf_content";

    /* renamed from: r */
    public static final String f48536r = "tags";

    /* renamed from: s */
    public static final String f48537s = "chapterId";

    /* renamed from: y */
    public static final String f48543y = "folder_uuid";

    /* renamed from: g */
    public static final String f48525g = "topicTitle";

    /* renamed from: h */
    public static final String f48526h = "topicContent";

    /* renamed from: i */
    public static final String f48527i = "selectImg";

    /* renamed from: p */
    public static final String f48534p = "isrtf";

    /* renamed from: q */
    public static final String f48535q = "fordid";

    /* renamed from: t */
    public static final String f48538t = "describes";

    /* renamed from: u */
    public static final String f48539u = "createtime";

    /* renamed from: v */
    public static final String f48540v = "updatetime";

    /* renamed from: w */
    public static final String f48541w = "noteContent";

    /* renamed from: x */
    public static final String f48542x = "isEdit";

    /* renamed from: z */
    public static final String f48544z = "topicLabel";

    /* renamed from: A */
    public static final String f48517A = "topicSync";

    /* renamed from: B */
    public static final String f48518B = "topicState";

    /* renamed from: C */
    public static final String f48519C = "content_imgs";

    /* renamed from: D */
    public static final String[] f48520D = {"uid", "groupId", f48525g, f48526h, f48527i, "groupBBSId", "attachments", "temp_attachment", "uuid", "is_normal_save", "rtf_content", f48534p, f48535q, "tags", "chapterId", f48538t, f48539u, f48540v, f48541w, f48542x, "folder_uuid", f48544z, f48517A, f48518B, f48519C};

    /* renamed from: E */
    public static final String[] f48521E = {" text", " text", " text", " text", " text", " text", " text", " text", " text", " integer", " text", " integer", " text", " text", " text", " text", " integer", " integer", " text", " integer", " text", " text", " integer", " integer", " text"};

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: b */
    public String[] mo4380b() {
        return null;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: a */
    public String[] mo4379a() {
        return f48520D;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f48522d;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f48521E;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: e */
    public boolean mo4383e(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
        if (newVersion > 40) {
            return false;
        }
        C6761a.m24578g(db2, f48522d);
        C6761a.m24577f(db2, this, f48522d);
        return true;
    }
}
