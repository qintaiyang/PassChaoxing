package p693js;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.core.dao.AbstractC6770j;
import com.chaoxing.core.dao.C6761a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: js.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C35195i extends AbstractC6770j {

    /* renamed from: A */
    public static final String f132931A = "topsign";

    /* renamed from: B */
    public static final String f132932B = "insertTime";

    /* renamed from: C */
    public static final String f132933C = "attentionTime";

    /* renamed from: D */
    public static final String f132934D = "alias";

    /* renamed from: E */
    public static final String f132935E = "unitFid";

    /* renamed from: F */
    public static final String f132936F = "ppath";

    /* renamed from: G */
    public static final String f132937G = "description";

    /* renamed from: H */
    public static final String f132938H = "role";

    /* renamed from: d */
    public static final String f132941d = "ContactPersonInfo";

    /* renamed from: e */
    public static final String f132942e = "INDEX_ID";

    /* renamed from: f */
    public static final String f132943f = "id";

    /* renamed from: g */
    public static final String f132944g = "uid";

    /* renamed from: h */
    public static final String f132945h = "puid";

    /* renamed from: i */
    public static final String f132946i = "fid";

    /* renamed from: j */
    public static final String f132947j = "dxfid";

    /* renamed from: k */
    public static final String f132948k = "ppfid";

    /* renamed from: l */
    public static final String f132949l = "name";

    /* renamed from: m */
    public static final String f132950m = "nick";

    /* renamed from: n */
    public static final String f132951n = "cata";

    /* renamed from: o */
    public static final String f132952o = "phone";

    /* renamed from: p */
    public static final String f132953p = "email";

    /* renamed from: q */
    public static final String f132954q = "fullpinyin";

    /* renamed from: r */
    public static final String f132955r = "simplepinyin";

    /* renamed from: s */
    public static final String f132956s = "dept";

    /* renamed from: u */
    public static final String f132958u = "rights";

    /* renamed from: v */
    public static final String f132959v = "pic";

    /* renamed from: w */
    public static final String f132960w = "type";

    /* renamed from: x */
    public static final String f132961x = "sex";

    /* renamed from: y */
    public static final String f132962y = "status";

    /* renamed from: z */
    public static final String f132963z = "schoolname";

    /* renamed from: t */
    public static final String f132957t = "dept_id";

    /* renamed from: I */
    public static final String[] f132939I = {"id", "uid", "puid", "fid", "dxfid", "ppfid", "name", "nick", "cata", "phone", "email", "fullpinyin", "simplepinyin", "dept", f132957t, "rights", "pic", "type", "sex", "status", "schoolname", "topsign", "insertTime", "attentionTime", "alias", "unitFid", "ppath", "role", "description"};

    /* renamed from: J */
    public static final String[] f132940J = {" integer", " text", " text", " text", " text", " text", " text", " text", " integer", " text", " text", " text", " text", " text", " text", " text", " text", " integer", " integer", " integer", " text", " integer", " integer", " integer", " text", " text", " text", " text", " text"};

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: b */
    public String[] mo4380b() {
        return null;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: a */
    public String[] mo4379a() {
        return f132939I;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f132941d;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f132940J;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: e */
    public boolean mo4383e(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
        if (oldVersion >= 30) {
            return false;
        }
        C6761a.m24578g(db2, mo4381c());
        C6761a.m24577f(db2, this, mo4381c());
        return true;
    }
}
