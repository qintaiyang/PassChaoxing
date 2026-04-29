package com.chaoxing.mobile.group.dao;

import com.chaoxing.core.dao.AbstractC6770j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.dao.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14155q extends AbstractC6770j {

    /* renamed from: d */
    public static final String f48592d = "tb_group_message_tip";

    /* renamed from: e */
    public static final String f48593e = "user_id";

    /* renamed from: f */
    public static final String f48594f = "group_id";

    /* renamed from: g */
    public static final String f48595g = "group_bbs_id";

    /* renamed from: h */
    public static final String f48596h = "last_update_time";

    /* renamed from: i */
    public static final String f48597i = "suppress_tip";

    /* renamed from: j */
    public static final String[] f48598j = {"user_id", "group_id", f48595g, f48596h, f48597i};

    /* renamed from: k */
    public static final String[] f48599k = {" text", " text", " text", " integer", " integer"};

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: b */
    public String[] mo4380b() {
        return null;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: a */
    public String[] mo4379a() {
        return f48598j;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f48592d;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f48599k;
    }
}
