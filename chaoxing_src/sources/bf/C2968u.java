package bf;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.dao.AbstractC6770j;
import com.chaoxing.core.dao.C6761a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bf.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C2968u extends AbstractC6770j {

    /* renamed from: d */
    public static final String f3105d = "GroupChatInfo";

    /* renamed from: e */
    public static final String f3106e = "id";

    /* renamed from: f */
    public static final String f3107f = "circle_id";

    /* renamed from: g */
    public static final String f3108g = "circle_name";

    /* renamed from: h */
    public static final String f3109h = "lc_group_chat_type";

    /* renamed from: i */
    public static final String[] f3110i = {"id", f3107f, f3108g, f3109h};

    /* renamed from: j */
    public static final String[] f3111j = {" text", " integer", " text", " text"};

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: b */
    public String[] mo4380b() {
        return null;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: a */
    public String[] mo4379a() {
        return f3110i;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f3105d;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f3111j;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: e */
    public boolean mo4383e(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
        C6335d.m22919d().mo22954v("oldVersion == " + oldVersion);
        if (oldVersion < 216) {
            C6761a.m24578g(db2, mo4381c());
            C6761a.m24577f(db2, this, mo4381c());
            return true;
        }
        return false;
    }
}
