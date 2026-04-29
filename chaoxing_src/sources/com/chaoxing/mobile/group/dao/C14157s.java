package com.chaoxing.mobile.group.dao;

import com.chaoxing.core.dao.AbstractC6770j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.dao.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14157s extends AbstractC6770j {

    /* renamed from: d */
    public static final String f48605d = "group_topic_reply";

    /* renamed from: e */
    public static final String f48606e = "groupId";

    /* renamed from: f */
    public static final String f48607f = "replyContent";

    /* renamed from: g */
    public static final String f48608g = "atTo";

    /* renamed from: h */
    public static final String f48609h = "images";

    /* renamed from: i */
    public static final String f48610i = "updateTime";

    /* renamed from: j */
    public static String[] f48611j = {"groupId", "replyContent", "atTo", "images", "updateTime"};

    /* renamed from: k */
    public static final String[] f48612k = {" text PRIMARY KEY", " text", " text", " text", " integer"};

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: b */
    public String[] mo4380b() {
        return null;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: a */
    public String[] mo4379a() {
        return f48611j;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f48605d;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f48612k;
    }
}
