package com.chaoxing.mobile.group.dao;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.core.dao.AbstractC6770j;
import com.chaoxing.core.dao.C6761a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.dao.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14163y extends AbstractC6770j {

    /* renamed from: d */
    public static final String f48653d = "topic_reply_cache";

    /* renamed from: e */
    public static final String f48654e = "uid";

    /* renamed from: f */
    public static final String f48655f = "groupId";

    /* renamed from: g */
    public static final String f48656g = "topicId";

    /* renamed from: j */
    public static final String f48659j = "replyContent";

    /* renamed from: k */
    public static final String f48660k = "atTo";

    /* renamed from: l */
    public static final String f48661l = "images";

    /* renamed from: m */
    public static final String f48662m = "updateTime";

    /* renamed from: h */
    public static final String f48657h = "parentId";

    /* renamed from: i */
    public static final String f48658i = "parentName";

    /* renamed from: n */
    public static String[] f48663n = {"uid", "groupId", "topicId", f48657h, f48658i, "replyContent", "atTo", "images", "updateTime"};

    /* renamed from: o */
    public static final String[] f48664o = {" text", " text", " integer", " integer", " text", " text", " text", " text", " integer"};

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: b */
    public String[] mo4380b() {
        return null;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: a */
    public String[] mo4379a() {
        return f48663n;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f48653d;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f48664o;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: e */
    public boolean mo4383e(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
        if (oldVersion > 47) {
            return false;
        }
        C6761a.m24578g(db2, f48653d);
        C6761a.m24577f(db2, this, f48653d);
        return true;
    }
}
