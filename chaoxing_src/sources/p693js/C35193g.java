package p693js;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.core.dao.AbstractC6770j;
import com.chaoxing.core.dao.C6761a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: js.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C35193g extends AbstractC6770j {

    /* renamed from: d */
    public static final String f132903d = "contact_department";

    /* renamed from: e */
    public static final String f132904e = "INDEX_ID";

    /* renamed from: f */
    public static final String f132905f = "id";

    /* renamed from: g */
    public static final String f132906g = "name";

    /* renamed from: h */
    public static final String f132907h = "level";

    /* renamed from: i */
    public static final String f132908i = "pid";

    /* renamed from: j */
    public static final String f132909j = "type";

    /* renamed from: k */
    public static final String f132910k = "custom";

    /* renamed from: n */
    public static final String f132913n = "config";

    /* renamed from: o */
    public static final String f132914o = "fid";

    /* renamed from: p */
    public static final String f132915p = "open";

    /* renamed from: q */
    public static final String f132916q = "unit";

    /* renamed from: r */
    public static final String f132917r = "fullpinyin";

    /* renamed from: s */
    public static final String f132918s = "simplepinyin";

    /* renamed from: t */
    public static final String f132919t = "ppath";

    /* renamed from: v */
    public static final String f132921v = "category";

    /* renamed from: w */
    public static final String f132922w = "sort";

    /* renamed from: l */
    public static final String f132911l = "creatorid";

    /* renamed from: m */
    public static final String f132912m = "usercount";

    /* renamed from: u */
    public static final String f132920u = "hideUser";

    /* renamed from: x */
    public static final String[] f132923x = {"id", "name", "level", "pid", "type", "custom", f132911l, f132912m, "config", "fid", "open", "unit", "fullpinyin", "simplepinyin", "ppath", f132920u, "category", "sort"};

    /* renamed from: y */
    public static final String[] f132924y = {" integer", " text", " integer", " integer", " integer", " integer", " integer", " integer", " text", " text", " text", " text", " text", " text", " text", " integer", " text", " text"};

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: b */
    public String[] mo4380b() {
        return null;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: a */
    public String[] mo4379a() {
        return f132923x;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f132903d;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f132924y;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: e */
    public boolean mo4383e(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
        if (oldVersion >= 14) {
            return false;
        }
        C6761a.m24578g(db2, mo4381c());
        C6761a.m24577f(db2, this, mo4381c());
        return true;
    }
}
