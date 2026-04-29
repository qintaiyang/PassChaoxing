package me;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.C6761a;
import com.chaoxing.core.dao.C6768h;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.app.AppInfo;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p1161zl.C41949b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: me.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37736a extends C6768h {

    /* renamed from: c */
    public static Map<String, C37736a> f139164c;

    /* renamed from: d */
    public static final InterfaceC6764d<AppInfo> f139165d = new a();

    /* renamed from: a */
    public C41949b f139166a;

    /* renamed from: b */
    public String f139167b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: me.a$a */
    public class a extends AbstractC6762b<AppInfo> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public AppInfo mo4261a(Cursor cursor) throws SQLiteException {
            AppInfo appInfo = new AppInfo();
            appInfo.setAid(m24593h(cursor, C37737b.f139171e));
            appInfo.setAppId(m24593h(cursor, C37737b.f139172f));
            appInfo.setName(m24593h(cursor, "appName"));
            appInfo.setCataId(m24593h(cursor, "cataId"));
            appInfo.setOwner(m24593h(cursor, "owner"));
            appInfo.setUnitId(m24593h(cursor, "unitId"));
            appInfo.setOrder(m24590e(cursor, "siteOrder"));
            appInfo.setUrl(m24593h(cursor, C37737b.f139178l));
            appInfo.setAvailable(m24590e(cursor, "available"));
            appInfo.setResourceType(m24590e(cursor, "resourceType"));
            appInfo.setDescription(m24593h(cursor, "description"));
            appInfo.setFocus(m24590e(cursor, C37737b.f139182p));
            appInfo.setLoginId(m24590e(cursor, "loginId"));
            appInfo.setLogoUrl(m24593h(cursor, "logoUrl"));
            appInfo.setLoginUrl(m24593h(cursor, "loginUrl"));
            appInfo.setNeedLogin(m24590e(cursor, "needLogin"));
            appInfo.setProperties(m24593h(cursor, C37737b.f139187u));
            appInfo.setUseClientTool(m24590e(cursor, C37737b.f139188v));
            appInfo.setOtherConfig(m24593h(cursor, "otherConfig"));
            appInfo.setAdded(m24590e(cursor, C37737b.f139190x) == 1);
            appInfo.setUpdateTime(m24591f(cursor, "updateTime"));
            appInfo.setJsonStr(m24593h(cursor, C37737b.f139192z));
            return appInfo;
        }
    }

    /* renamed from: l */
    public List<AppInfo> m155217l(String owner, String unitId) {
        return m155218m(owner, unitId, false);
    }

    /* renamed from: q */
    public synchronized boolean m155221q(AppInfo app) {
        SQLiteDatabase sQLiteDatabaseM169845i;
        ContentValues contentValuesM155212g;
        String str;
        try {
            sQLiteDatabaseM169845i = this.f139166a.m169845i();
            contentValuesM155212g = m155212g(app);
            int order = app.getOrder();
            if (order == 0) {
                order = Math.max(m155220p(app.getOwner(), app.getUnitId()), 0) + 1;
            }
            contentValuesM155212g.put("siteOrder", Integer.valueOf(order));
            str = "app" + this.f139167b;
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabaseM169845i) ? sQLiteDatabaseM169845i.insert(str, null, contentValuesM155212g) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM169845i, str, null, contentValuesM155212g)) > 0;
    }

    /* renamed from: u */
    public synchronized boolean m155225u(AppInfo app) {
        SQLiteDatabase sQLiteDatabaseM169845i;
        ContentValues contentValuesM155212g;
        String str;
        String[] strArr;
        try {
            sQLiteDatabaseM169845i = this.f139166a.m169845i();
            contentValuesM155212g = m155212g(app);
            str = "app" + this.f139167b;
            strArr = new String[]{app.getAid(), app.getOwner(), app.getUnitId()};
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabaseM169845i) ? sQLiteDatabaseM169845i.update(str, contentValuesM155212g, "aId = ? and owner = ? and unitId = ?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM169845i, str, contentValuesM155212g, "aId = ? and owner = ? and unitId = ?", strArr)) > 0;
    }

    /* renamed from: v */
    public synchronized boolean m155226v(List<String> list, String str, String str2) {
        try {
            SQLiteDatabase sQLiteDatabaseM169845i = this.f139166a.m169845i();
            boolean z11 = false;
            int i11 = 0;
            if (!sQLiteDatabaseM169845i.isOpen()) {
                return false;
            }
            if (list != null && !C26115u.m106829l(str2)) {
                sQLiteDatabaseM169845i.beginTransaction();
                try {
                    try {
                        boolean zM155227w = false;
                        for (String str3 : list) {
                            try {
                                if (!C26115u.m106829l(str3) && !(zM155227w = m155227w(str3, str2, str, (i11 = i11 + 1)))) {
                                    break;
                                }
                            } catch (Exception unused) {
                                z11 = zM155227w;
                            }
                        }
                        z11 = zM155227w;
                        if (z11) {
                            sQLiteDatabaseM169845i.setTransactionSuccessful();
                        }
                    } catch (Exception unused2) {
                    }
                    sQLiteDatabaseM169845i.endTransaction();
                    return z11;
                } catch (Throwable th2) {
                    sQLiteDatabaseM169845i.endTransaction();
                    throw th2;
                }
            }
            return false;
        } finally {
        }
    }

    /* renamed from: w */
    public synchronized boolean m155227w(String appId, String owner, String unitId, int order) {
        SQLiteDatabase sQLiteDatabaseM169845i;
        ContentValues contentValues;
        String str;
        String[] strArr;
        try {
            sQLiteDatabaseM169845i = this.f139166a.m169845i();
            contentValues = new ContentValues();
            contentValues.put("siteOrder", Integer.valueOf(order));
            str = "app" + this.f139167b;
            strArr = new String[]{appId, owner, unitId};
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabaseM169845i) ? sQLiteDatabaseM169845i.update(str, contentValues, "appId = ? and owner = ? and unitId = ?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM169845i, str, contentValues, "appId = ? and owner = ? and unitId = ?", strArr)) > 0;
    }

    /* renamed from: o */
    public static synchronized C37736a m155211o(Context context, String cataId) {
        C37736a c37736a;
        try {
            if (f139164c == null) {
                f139164c = new HashMap();
            }
            c37736a = f139164c.get(cataId);
            if (c37736a == null) {
                c37736a = new C37736a(context, cataId);
                f139164c.put(cataId, c37736a);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return c37736a;
    }

    public boolean exist(String aid) {
        SQLiteDatabase sQLiteDatabaseM169844h = this.f139166a.m169844h();
        String str = "app" + this.f139167b;
        String[] strArr = {aid};
        return exist(!C0264s.m968a(sQLiteDatabaseM169844h) ? sQLiteDatabaseM169844h.query(str, null, "aId = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, str, null, "aId = ?", strArr, null, null, null));
    }

    /* renamed from: g */
    public final ContentValues m155212g(AppInfo app) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(C37737b.f139171e, app.getAid());
        contentValues.put(C37737b.f139172f, app.getAppId());
        contentValues.put("appName", app.getName());
        contentValues.put("cataId", app.getCataId());
        contentValues.put("owner", app.getOwner());
        contentValues.put("unitId", app.getUnitId());
        contentValues.put("siteOrder", Integer.valueOf(app.getOrder()));
        contentValues.put(C37737b.f139178l, app.getUrl());
        contentValues.put("available", Integer.valueOf(app.getAvailable()));
        contentValues.put("resourceType", Integer.valueOf(app.getResourceType()));
        contentValues.put("description", app.getDescription());
        contentValues.put(C37737b.f139182p, Integer.valueOf(app.getFocus()));
        contentValues.put("loginId", Integer.valueOf(app.getLoginId()));
        contentValues.put("logoUrl", app.getLogoUrl());
        contentValues.put("loginUrl", app.getLoginUrl());
        contentValues.put("needLogin", Integer.valueOf(app.getNeedLogin()));
        contentValues.put(C37737b.f139187u, app.getProperties());
        contentValues.put(C37737b.f139188v, Integer.valueOf(app.getUseClientTool()));
        contentValues.put("otherConfig", app.getOtherConfig());
        contentValues.put(C37737b.f139190x, (Integer) 1);
        contentValues.put("updateTime", Long.valueOf(System.currentTimeMillis()));
        contentValues.put(C37737b.f139192z, app.getJsonStr());
        return contentValues;
    }

    /* renamed from: h */
    public boolean m155213h(String aid, String owner, String unitId) {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f139166a.m169845i();
        String str = "app" + this.f139167b;
        String[] strArr = {aid, owner, unitId};
        return (!C0264s.m968a(sQLiteDatabaseM169845i) ? sQLiteDatabaseM169845i.delete(str, "aId = ? and owner = ? and unitId = ?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM169845i, str, "aId = ? and owner = ? and unitId = ?", strArr)) > 0;
    }

    /* renamed from: i */
    public boolean m155214i() {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f139166a.m169845i();
        String str = "app" + this.f139167b;
        return (!C0264s.m968a(sQLiteDatabaseM169845i) ? sQLiteDatabaseM169845i.delete(str, null, null) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM169845i, str, null, null)) > 0;
    }

    /* renamed from: j */
    public AppInfo m155215j(String aid, String owner, String unitId) {
        SQLiteDatabase sQLiteDatabaseM169844h = this.f139166a.m169844h();
        String str = "app" + this.f139167b;
        String[] strArr = {aid, owner, unitId};
        return (AppInfo) get(!C0264s.m968a(sQLiteDatabaseM169844h) ? sQLiteDatabaseM169844h.query(str, null, "aId = ? and owner = ? and unitId = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, str, null, "aId = ? and owner = ? and unitId = ?", strArr, null, null, null), f139165d);
    }

    /* renamed from: k */
    public AppInfo m155216k(String appId) {
        SQLiteDatabase sQLiteDatabaseM169844h = this.f139166a.m169844h();
        String str = "app" + this.f139167b;
        String[] strArr = {appId};
        return (AppInfo) get(!C0264s.m968a(sQLiteDatabaseM169844h) ? sQLiteDatabaseM169844h.query(str, null, "appId = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, str, null, "appId = ?", strArr, null, null, null), f139165d);
    }

    /* renamed from: m */
    public List<AppInfo> m155218m(String owner, String unitId, boolean isDesc) {
        SQLiteDatabase sQLiteDatabaseM169844h = this.f139166a.m169844h();
        String str = "app" + this.f139167b;
        String[] strArr = {owner, unitId};
        StringBuilder sb2 = new StringBuilder();
        sb2.append("siteOrder");
        sb2.append(isDesc ? " desc" : "");
        String string = sb2.toString();
        return query(!C0264s.m968a(sQLiteDatabaseM169844h) ? sQLiteDatabaseM169844h.query(str, null, "owner = ? and unitId = ?", strArr, null, null, string) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, str, null, "owner = ? and unitId = ?", strArr, null, null, string), f139165d);
    }

    /* renamed from: n */
    public AppInfo m155219n(String url) {
        SQLiteDatabase sQLiteDatabaseM169844h = this.f139166a.m169844h();
        String str = "app" + this.f139167b;
        String[] strArr = {url};
        return (AppInfo) get(!C0264s.m968a(sQLiteDatabaseM169844h) ? sQLiteDatabaseM169844h.query(str, null, "appUrl = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, str, null, "appUrl = ?", strArr, null, null, null), f139165d);
    }

    /* renamed from: p */
    public int m155220p(String owner, String unitId) {
        String str;
        String str2;
        SQLiteDatabase sQLiteDatabaseM169844h = this.f139166a.m169844h();
        int i11 = 2147483646;
        if (sQLiteDatabaseM169844h.isOpen()) {
            ArrayList arrayList = new ArrayList();
            if (C26117w.m106865q(owner)) {
                str = "owner is null";
            } else {
                arrayList.add(owner);
                str = "owner = ?";
            }
            if (C26117w.m106865q(unitId)) {
                str2 = "";
            } else {
                arrayList.add(unitId);
                str2 = " and unitId = ?";
            }
            Cursor cursorRawQuery = null;
            try {
                try {
                    cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM169844h, "select max(siteOrder) from app" + this.f139167b + " where " + str + str2, (String[]) arrayList.toArray(new String[arrayList.size()]));
                    if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                        i11 = cursorRawQuery.getInt(0);
                    }
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return i11;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                }
            } catch (Throwable th2) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th2;
            }
        }
        return 2147483646;
    }

    /* renamed from: r */
    public boolean m155222r(String aid, String owner, String unitId) {
        try {
            SQLiteDatabase sQLiteDatabaseM169844h = this.f139166a.m169844h();
            String str = "app" + this.f139167b;
            String[] strArr = {aid, owner, unitId};
            return exist(!C0264s.m968a(sQLiteDatabaseM169844h) ? sQLiteDatabaseM169844h.query(str, null, "aId = ? and owner = ? and unitId = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, str, null, "aId = ? and owner = ? and unitId = ?", strArr, null, null, null));
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: s */
    public boolean m155223s(String appId, String owner, String unitId) {
        SQLiteDatabase sQLiteDatabaseM169844h = this.f139166a.m169844h();
        String str = "app" + this.f139167b;
        String[] strArr = {appId, owner, unitId};
        return exist(!C0264s.m968a(sQLiteDatabaseM169844h) ? sQLiteDatabaseM169844h.query(str, null, "appId = ? and owner = ? and unitId = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, str, null, "appId = ? and owner = ? and unitId = ?", strArr, null, null, null));
    }

    /* renamed from: t */
    public boolean m155224t(String appUrl, String owner, String unitId) {
        SQLiteDatabase sQLiteDatabaseM169844h = this.f139166a.m169844h();
        String str = "app" + this.f139167b;
        String[] strArr = {appUrl, owner, unitId};
        return exist(!C0264s.m968a(sQLiteDatabaseM169844h) ? sQLiteDatabaseM169844h.query(str, null, "appUrl = ? and owner = ? and unitId = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, str, null, "appUrl = ? and owner = ? and unitId = ?", strArr, null, null, null));
    }

    public C37736a(Context context, String cataId) throws SQLException {
        this.f139167b = cataId;
        C41949b c41949bM169838g = C41949b.m169838g(context);
        this.f139166a = c41949bM169838g;
        C6761a.m24577f(c41949bM169838g.m169845i(), new C37737b(), "app" + cataId);
    }
}
