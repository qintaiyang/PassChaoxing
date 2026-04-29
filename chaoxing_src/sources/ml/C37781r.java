package ml;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.core.dao.AbstractC6770j;
import com.chaoxing.core.dao.C6761a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ml.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C37781r extends AbstractC6770j {

    /* renamed from: d */
    public static final String f139459d = "tb_res_subject";

    /* renamed from: e */
    public static final String f139460e = "user_id";

    /* renamed from: f */
    public static final String f139461f = "cata_id";

    /* renamed from: g */
    public static final String f139462g = "key";

    /* renamed from: h */
    public static final String f139463h = "cfid";

    /* renamed from: i */
    public static final String f139464i = "content";

    /* renamed from: j */
    public static final String f139465j = "sn";

    /* renamed from: k */
    public static final String f139466k = "topsign";

    /* renamed from: l */
    public static String[] f139467l = {"user_id", "cata_id", "key", "content", "sn", "cfid", "topsign"};

    /* renamed from: m */
    public static final String[] f139468m = {" text", " text", " text", " text", " integer", " integer", " integer"};

    /* renamed from: n */
    public static final String[] f139469n = {" ", " ", " ", " ", " ", " -1", "0"};

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: b */
    public String[] mo4380b() {
        return null;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: a */
    public String[] mo4379a() {
        return f139467l;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f139459d;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f139468m;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: e */
    public boolean mo4383e(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
        if (oldVersion >= 51) {
            return false;
        }
        C6761a.m24578g(db2, f139459d);
        C6761a.m24577f(db2, this, f139459d);
        return true;
    }
}
