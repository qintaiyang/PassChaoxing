package ml;

import com.chaoxing.core.dao.AbstractC6770j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: ml.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C37774k extends AbstractC6770j {

    /* renamed from: d */
    public static final String f139365d = "tb_home_recommend";

    /* renamed from: e */
    public static final String f139366e = "user_id";

    /* renamed from: f */
    public static final String f139367f = "cataid";

    /* renamed from: g */
    public static final String f139368g = "resource_key";

    /* renamed from: h */
    public static final String f139369h = "resource_json";

    /* renamed from: i */
    public static final String f139370i = "update_time";

    /* renamed from: j */
    public static final String f139371j = "top_sign";

    /* renamed from: k */
    public static final String f139372k = "order_number";

    /* renamed from: l */
    public static final String f139373l = "record_count";

    /* renamed from: m */
    public static final String f139374m = "recommend_count";

    /* renamed from: n */
    public static final String f139375n = "recommend_version";

    /* renamed from: o */
    public static final String[] f139376o = {"user_id", "cataid", "resource_key", "resource_json", "update_time", "top_sign", "order_number", "record_count", f139374m, f139375n};

    /* renamed from: p */
    public static final String[] f139377p = {" text", " text", " text", " text", " integer", " integer", " integer", " integer", " integer", " integer"};

    /* renamed from: q */
    public static final String[] f139378q = {" ", " ", " ", " ", " DEFAULT 0", " DEFAULT 0", " DEFAULT 0", " DEFAULT 0", " DEFAULT 0", " DEFAULT 1"};

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: a */
    public String[] mo4379a() {
        return f139376o;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: b */
    public String[] mo4380b() {
        return f139378q;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f139365d;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f139377p;
    }
}
