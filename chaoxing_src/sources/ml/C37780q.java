package ml;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.core.dao.AbstractC6770j;
import com.chaoxing.core.dao.C6761a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ml.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C37780q extends AbstractC6770j {

    /* renamed from: d */
    public static final String f139446d = "tb_res_course";

    /* renamed from: e */
    public static final String f139447e = "user_id";

    /* renamed from: f */
    public static final String f139448f = "cata_id";

    /* renamed from: g */
    public static final String f139449g = "key";

    /* renamed from: h */
    public static final String f139450h = "cfid";

    /* renamed from: i */
    public static final String f139451i = "content";

    /* renamed from: j */
    public static final String f139452j = "sn";

    /* renamed from: k */
    public static final String f139453k = "top_sign";

    /* renamed from: m */
    public static final String f139455m = "courseId";

    /* renamed from: l */
    public static final String f139454l = "personid";

    /* renamed from: n */
    public static String[] f139456n = {"user_id", "cata_id", "key", "content", "sn", "cfid", "top_sign", f139454l, "courseId"};

    /* renamed from: o */
    public static final String[] f139457o = {" text", " text", " text", " text", " integer", " integer", " integer", " text", " text"};

    /* renamed from: p */
    public static final String[] f139458p = {" ", " ", " ", " ", " ", " -1", "0", ""};

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: b */
    public String[] mo4380b() {
        return null;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: a */
    public String[] mo4379a() {
        return f139456n;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f139446d;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f139457o;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: e */
    public boolean mo4383e(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
        if (oldVersion >= 51) {
            return false;
        }
        C6761a.m24578g(db2, f139446d);
        C6761a.m24577f(db2, this, f139446d);
        return true;
    }
}
