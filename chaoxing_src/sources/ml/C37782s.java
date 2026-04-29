package ml;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.core.dao.AbstractC6770j;
import com.chaoxing.core.dao.C6761a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ml.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C37782s extends AbstractC6770j {

    /* renamed from: d */
    public static final String f139470d = "tb_res_system_app";

    /* renamed from: e */
    public static final String f139471e = "user_id";

    /* renamed from: f */
    public static final String f139472f = "cata_id";

    /* renamed from: g */
    public static final String f139473g = "key";

    /* renamed from: h */
    public static final String f139474h = "content";

    /* renamed from: i */
    public static final String f139475i = "folder_id";

    /* renamed from: j */
    public static final String f139476j = "res_order";

    /* renamed from: k */
    public static String[] f139477k = {"user_id", "cata_id", "key", "content", f139475i, f139476j};

    /* renamed from: l */
    public static final String[] f139478l = {" text", " text", " text", " text", " integer", " integer"};

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: b */
    public String[] mo4380b() {
        return null;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: a */
    public String[] mo4379a() {
        return f139477k;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f139470d;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f139478l;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: e */
    public boolean mo4383e(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
        if (oldVersion >= 51) {
            return false;
        }
        C6761a.m24578g(db2, f139470d);
        C6761a.m24577f(db2, this, f139470d);
        return true;
    }
}
