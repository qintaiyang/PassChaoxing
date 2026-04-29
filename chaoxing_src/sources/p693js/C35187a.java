package p693js;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.C6761a;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import io.noties.markwon.image.C34306j;
import java.util.Iterator;
import java.util.List;
import p1063wv.C41243d;
import tg.C40295n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: js.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C35187a extends C40295n {

    /* renamed from: d */
    public static final String f132871d = "SqliteContactDepartmentInfoDao";

    /* renamed from: e */
    public static C35187a f132872e;

    /* renamed from: f */
    public static final InterfaceC6764d<ContactsDepartmentInfo> f132873f = new a();

    /* renamed from: b */
    public String f132874b;

    /* renamed from: c */
    public String f132875c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: js.a$a */
    public class a extends AbstractC6762b<ContactsDepartmentInfo> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public ContactsDepartmentInfo mo4261a(Cursor cursor) throws SQLiteException, NumberFormatException {
            double d11;
            ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
            contactsDepartmentInfo.setId(m24593h(cursor, "id"));
            contactsDepartmentInfo.setName(m24593h(cursor, "name"));
            contactsDepartmentInfo.setLevel(m24590e(cursor, "level"));
            contactsDepartmentInfo.setPid(m24593h(cursor, "pid"));
            contactsDepartmentInfo.setType(m24590e(cursor, "type"));
            contactsDepartmentInfo.setCustom(m24590e(cursor, "custom"));
            contactsDepartmentInfo.setCreatorid(m24590e(cursor, C35193g.f132911l));
            contactsDepartmentInfo.setUsercount(m24590e(cursor, C35193g.f132912m));
            contactsDepartmentInfo.setDeptConfigJson(m24593h(cursor, "config"));
            contactsDepartmentInfo.setFid(m24593h(cursor, "fid"));
            contactsDepartmentInfo.setOpen(m24590e(cursor, "open"));
            contactsDepartmentInfo.setUnit(m24593h(cursor, "unit"));
            contactsDepartmentInfo.setFullpinyin(m24593h(cursor, "fullpinyin"));
            contactsDepartmentInfo.setSimplepinyin(m24593h(cursor, "simplepinyin"));
            contactsDepartmentInfo.setPpath(m24593h(cursor, "ppath"));
            contactsDepartmentInfo.setHideUser(m24590e(cursor, C35193g.f132920u));
            contactsDepartmentInfo.setCategory(m24593h(cursor, "category"));
            try {
                d11 = Double.parseDouble(m24593h(cursor, "sort"));
            } catch (Exception e11) {
                e11.printStackTrace();
                d11 = 0.0d;
            }
            contactsDepartmentInfo.setSort(d11);
            return contactsDepartmentInfo;
        }
    }

    public C35187a(Context context) {
        super(context);
        this.f132874b = "";
        this.f132875c = "";
    }

    /* renamed from: g */
    public static void m139802g() {
        f132872e = null;
    }

    /* renamed from: C */
    public List<ContactsDepartmentInfo> m139805C(String fid) {
        List<ContactsDepartmentInfo> listQuery;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
                String str = this.f132874b;
                String[] strArr = {fid, "1", "2"};
                listQuery = query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, null, "fid=? and custom!=? and open!=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "fid=? and custom!=? and open!=?", strArr, null, null, null), f132873f);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return listQuery;
    }

    /* renamed from: E */
    public boolean m139806E(ContactsDepartmentInfo departmentInfo) {
        synchronized (this) {
            try {
                if (departmentInfo == null) {
                    return false;
                }
                C6335d.m22919d().m23008u().mo22909i(f132871d, "insert.." + departmentInfo.getFid() + "; deptid=" + departmentInfo.getId());
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
                ContentValues contentValuesM139812h = m139812h(departmentInfo);
                String str = this.f132874b;
                return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(str, null, contentValuesM139812h) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, str, null, contentValuesM139812h)) > 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
    
        com.chaoxing.android.log.C6335d.m22919d().m23008u().mo22911w(p693js.C35187a.f132871d, "insertAll..info=" + r4.getId());
     */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m139807F(List<ContactsDepartmentInfo> list_contactsInfo) {
        boolean z11 = false;
        if (list_contactsInfo == null || list_contactsInfo.isEmpty()) {
            C6335d.m22919d().m23008u().mo22911w(f132871d, "insertAll..empty");
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        sQLiteDatabaseM163641i.beginTransaction();
        boolean z12 = true;
        try {
            try {
                Iterator<ContactsDepartmentInfo> it = list_contactsInfo.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z11 = true;
                        break;
                    }
                    ContactsDepartmentInfo next = it.next();
                    if (NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, this.f132874b, null, m139812h(next)) <= 0) {
                        break;
                    }
                }
                if (z11) {
                    try {
                        sQLiteDatabaseM163641i.setTransactionSuccessful();
                    } catch (Exception e11) {
                        e = e11;
                        z12 = z11;
                        C6335d.m22919d().m23008u().mo22907e(f132871d, "insertAll..e=" + e);
                        return z12;
                    }
                }
                return z11;
            } catch (Exception e12) {
                e = e12;
            }
        } finally {
            sQLiteDatabaseM163641i.endTransaction();
        }
    }

    /* renamed from: J */
    public boolean m139811J(ContactsDepartmentInfo departmentInfo) {
        synchronized (this) {
            try {
                if (departmentInfo == null) {
                    return false;
                }
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
                ContentValues contentValuesM139812h = m139812h(departmentInfo);
                String str = this.f132874b;
                String strM139801D = m139801D();
                String[] strArr = {departmentInfo.getId()};
                return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(str, contentValuesM139812h, strM139801D, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, str, contentValuesM139812h, strM139801D, strArr)) > 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: w */
    public List<ContactsDepartmentInfo> m139826w(boolean isUnitContact) {
        Cursor cursorQuery;
        List<ContactsDepartmentInfo> listQuery;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
                if (isUnitContact) {
                    String str = this.f132874b;
                    String[] strArr = {"1", "1"};
                    cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, null, "level=? and custom!=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "level=? and custom!=?", strArr, null, null, null);
                } else {
                    String str2 = this.f132874b;
                    String[] strArr2 = {"1", "1"};
                    cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str2, null, "level=? and custom=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str2, null, "level=? and custom=?", strArr2, null, null, null);
                }
                listQuery = query(cursorQuery, f132873f);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return listQuery;
    }

    /* renamed from: B */
    private String m139800B() {
        return this.f132874b;
    }

    /* renamed from: D */
    private String m139801D() {
        return "id = ?";
    }

    /* renamed from: v */
    public static synchronized C35187a m139803v(Context context) {
        try {
            String puid = AccountManager.m97946E().m97969F().getPuid();
            C35187a c35187a = f132872e;
            if (c35187a == null || !TextUtils.equals(c35187a.f132875c, puid)) {
                f132872e = new C35187a(context.getApplicationContext(), puid);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f132872e;
    }

    /* renamed from: A */
    public List<ContactsDepartmentInfo> m139804A(String keyWord, boolean isUnitContact) {
        Cursor cursorQuery;
        String str = C34306j.f129810a + keyWord.replace(" ", C34306j.f129810a) + C34306j.f129810a;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        if (isUnitContact) {
            String str2 = this.f132874b;
            String[] strArr = {"1", "2", str, str, str};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str2, null, "custom!=? and open!=? and (name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? )", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str2, null, "custom!=? and open!=? and (name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? )", strArr, null, null, null);
        } else {
            String str3 = this.f132874b;
            String[] strArr2 = {"1", "2", str, str, str};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str3, null, "custom =? and open!=? and (name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? )", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str3, null, "custom =? and open!=? and (name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? )", strArr2, null, null, null);
        }
        return query(cursorQuery, f132873f);
    }

    /* renamed from: I */
    public String m139810I() {
        return "create unique index if not exists INDEX_ID on " + this.f132874b + "(" + C35193g.f132911l + ",id,fid)";
    }

    public boolean exist(String id2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String strM139800B = m139800B();
        String strM139801D = m139801D();
        String[] strArr = {id2};
        return exist(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(strM139800B, null, strM139801D, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM139800B, null, strM139801D, strArr, null, null, null));
    }

    /* renamed from: h */
    public final ContentValues m139812h(ContactsDepartmentInfo contactsInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", contactsInfo.getId());
        contentValues.put("name", contactsInfo.getName());
        contentValues.put("level", Integer.valueOf(contactsInfo.getLevel()));
        contentValues.put("pid", contactsInfo.getPid());
        contentValues.put("type", Integer.valueOf(contactsInfo.getType()));
        contentValues.put("custom", Integer.valueOf(contactsInfo.getCustom()));
        contentValues.put(C35193g.f132911l, Integer.valueOf(contactsInfo.getCreatorid()));
        contentValues.put(C35193g.f132912m, Integer.valueOf(contactsInfo.getUsercount()));
        contentValues.put("config", C41243d.m166798a().m107913D(contactsInfo.getDeptConfig()));
        contentValues.put("fid", contactsInfo.getFid());
        contentValues.put("open", Integer.valueOf(contactsInfo.getOpen()));
        contentValues.put("unit", contactsInfo.getUnit());
        contentValues.put("fullpinyin", contactsInfo.getFullpinyin());
        contentValues.put("simplepinyin", contactsInfo.getSimplepinyin());
        contentValues.put("ppath", contactsInfo.getPpath());
        contentValues.put(C35193g.f132920u, Integer.valueOf(contactsInfo.getHideUser()));
        contentValues.put("category", contactsInfo.getCategory());
        contentValues.put("sort", String.valueOf(contactsInfo.getSort()));
        return contentValues;
    }

    /* renamed from: k */
    public final String m139815k() {
        return "delete from " + this.f132874b + " where rowid not in(select max(rowid) from " + this.f132874b + " group by creatorid, id, fid)";
    }

    /* renamed from: l */
    public boolean m139816l() throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132874b;
        String[] strArr = {"1"};
        if (C0264s.m968a(sQLiteDatabaseM163641i)) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str, "custom=?", strArr);
            return true;
        }
        sQLiteDatabaseM163641i.delete(str, "custom=?", strArr);
        return true;
    }

    /* renamed from: p */
    public List<ContactsDepartmentInfo> m139820p() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = this.f132874b;
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, null, null, null, null, null), f132873f);
    }

    /* renamed from: q */
    public ContactsDepartmentInfo m139821q(String contactId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = this.f132874b;
        String strM139801D = m139801D();
        String[] strArr = {contactId};
        return (ContactsDepartmentInfo) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, null, strM139801D, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, strM139801D, strArr, null, null, null), f132873f);
    }

    /* renamed from: r */
    public List<ContactsDepartmentInfo> m139822r(String id2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = this.f132874b;
        String[] strArr = {id2};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, null, "id=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "id=?", strArr, null, null, null), f132873f);
    }

    /* renamed from: s */
    public List<ContactsDepartmentInfo> m139823s(String pid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = this.f132874b;
        String[] strArr = {pid};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, null, "pid=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "pid=?", strArr, null, null, null), f132873f);
    }

    /* renamed from: t */
    public List<ContactsDepartmentInfo> m139824t(String keyWord) {
        String str = C34306j.f129810a + keyWord.replace(" ", C34306j.f129810a) + C34306j.f129810a;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        Cursor cursorQuery = null;
        try {
            if (!TextUtils.isEmpty(keyWord)) {
                String str2 = this.f132874b;
                String[] strArr = {"1", "2", str, str, str};
                cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str2, null, "custom=? and open!=? and (name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? )", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str2, null, "custom=? and open!=? and (name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? )", strArr, null, null, null);
            }
        } catch (Exception unused) {
        }
        return query(cursorQuery, f132873f);
    }

    /* renamed from: u */
    public List<ContactsDepartmentInfo> m139825u(String keyWord) {
        Cursor cursorQuery;
        String str = C34306j.f129810a + keyWord.replace(" ", C34306j.f129810a) + C34306j.f129810a;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        if (TextUtils.isEmpty(keyWord)) {
            String str2 = this.f132874b;
            String[] strArr = {"2"};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str2, null, "open=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str2, null, "open=?", strArr, null, null, null);
        } else {
            String str3 = this.f132874b;
            String[] strArr2 = {"2", str, str, str};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str3, null, "open=? and (name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? )", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str3, null, "open=? and (name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? )", strArr2, null, null, null);
        }
        return query(cursorQuery, f132873f);
    }

    /* renamed from: x */
    public List<ContactsDepartmentInfo> m139827x(boolean isUnitContact, String fid) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        if (isUnitContact) {
            String str = this.f132874b;
            String[] strArr = {"1", "1", fid, "2"};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, null, "level=? and custom!=? and fid=? and open!=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "level=? and custom!=? and fid=? and open!=?", strArr, null, null, null);
        } else {
            String str2 = this.f132874b;
            String[] strArr2 = {"1", "1", "2"};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str2, null, "level=? and custom=?  and open!=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str2, null, "level=? and custom=?  and open!=?", strArr2, null, null, null);
        }
        return query(cursorQuery, f132873f);
    }

    /* renamed from: y */
    public List<ContactsDepartmentInfo> m139828y(String keyWord, boolean isUnitContact, String ppath) {
        Cursor cursorQuery;
        String str = C34306j.f129810a + keyWord.replace(" ", C34306j.f129810a) + C34306j.f129810a;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        if (isUnitContact) {
            String str2 = this.f132874b;
            String[] strArr = {"1", "2", str, str, str};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str2, null, "custom!=? and open!=? and (name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? )", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str2, null, "custom!=? and open!=? and (name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? )", strArr, null, null, null);
        } else if (TextUtils.isEmpty(ppath)) {
            String str3 = this.f132874b;
            String[] strArr2 = {"1", "2", str, str, str};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str3, null, "custom=? and open!=? and (name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? )", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str3, null, "custom=? and open!=? and (name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? )", strArr2, null, null, null);
        } else {
            String str4 = C34306j.f129810a + ppath.replace(" ", C34306j.f129810a) + C34306j.f129810a;
            String str5 = this.f132874b;
            String[] strArr3 = {"1", "2", str, str, str, str4, ppath};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str5, null, "custom=? and open!=? and (name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? ) and ppath like ? and (ppath != ? or ppath is null)", strArr3, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str5, null, "custom=? and open!=? and (name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? ) and ppath like ? and (ppath != ? or ppath is null)", strArr3, null, null, null);
        }
        return query(cursorQuery, f132873f);
    }

    /* renamed from: z */
    public List<ContactsDepartmentInfo> m139829z(String keyWord, boolean isUnitContact, String fid, String ppath) {
        String str;
        String string;
        Cursor cursorQuery;
        String str2 = C34306j.f129810a + keyWord.replace(" ", C34306j.f129810a) + C34306j.f129810a;
        if (TextUtils.isEmpty(ppath)) {
            str = ppath;
            string = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C34306j.f129810a);
            str = ppath;
            sb2.append(str.replace(" ", C34306j.f129810a));
            sb2.append(C34306j.f129810a);
            string = sb2.toString();
        }
        String str3 = string;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        if (!isUnitContact) {
            String str4 = this.f132874b;
            String[] strArr = {"1", "2", str2, str2, str2};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str4, null, "custom=? and open!=? and (name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? )", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str4, null, "custom=? and open!=? and (name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? )", strArr, null, null, null);
        } else if (TextUtils.isEmpty(str)) {
            String str5 = this.f132874b;
            String[] strArr2 = {"1", "2", fid, str2, str2, str2};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str5, null, "custom!=? and open!=? and fid=? and (name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? )", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str5, null, "custom!=? and open!=? and fid=? and (name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? )", strArr2, null, null, null);
        } else {
            String str6 = this.f132874b;
            String[] strArr3 = {"1", "2", fid, str2, str2, str2, str3, str};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str6, null, "custom!=? and open!=? and fid=? and (name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? ) and ppath like ? and (ppath != ? or ppath is null)", strArr3, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str6, null, "custom!=? and open!=? and fid=? and (name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? ) and ppath like ? and (ppath != ? or ppath is null)", strArr3, null, null, null);
        }
        return query(cursorQuery, f132873f);
    }

    /* renamed from: G */
    public boolean m139808G(ContactsDepartmentInfo contactsInfo) {
        if (!AccountManager.m97946E().m98012c0() && contactsInfo != null) {
            synchronized (this) {
                try {
                    if (exist(contactsInfo.getId())) {
                        return m139811J(contactsInfo);
                    }
                    return m139806E(contactsInfo);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C6335d.m22919d().m23008u().mo22909i(f132871d, "insertOrUpdate..null..");
        return false;
    }

    /* renamed from: H */
    public boolean m139809H(String departmentId) {
        int iDelete;
        C6335d.m22919d().m23008u().mo22909i(f132871d, "removeById..." + departmentId);
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = this.f132874b;
        String strM139801D = m139801D();
        String[] strArr = {departmentId};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            iDelete = sQLiteDatabaseM163640h.delete(str, strM139801D, strArr);
        } else {
            iDelete = NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163640h, str, strM139801D, strArr);
        }
        if (iDelete > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: i */
    public boolean m139813i() throws InterruptedException {
        C6335d.m22919d().m23008u().mo22909i(f132871d, "deleteAll...");
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132874b;
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            sQLiteDatabaseM163641i.delete(str, null, null);
            return true;
        }
        NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str, null, null);
        return true;
    }

    /* renamed from: j */
    public boolean m139814j(String fids) throws InterruptedException {
        if (TextUtils.isEmpty(fids)) {
            return true;
        }
        if (fids.endsWith(",")) {
            fids = fids.substring(0, fids.length() - 1);
        }
        C6335d.m22919d().m23008u().mo22909i(f132871d, "deleteNotExistDept.." + fids);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132874b;
        String str2 = "fid not in (" + fids + ")";
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            sQLiteDatabaseM163641i.delete(str, str2, null);
        } else {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str, str2, null);
        }
        return true;
    }

    /* renamed from: m */
    public boolean m139817m() throws InterruptedException {
        C6335d.m22919d().m23008u().mo22909i(f132871d, "deleteStairSelfDept..");
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132874b;
        String[] strArr = {"1", "-1"};
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            sQLiteDatabaseM163641i.delete(str, "custom=?  and pid=?", strArr);
            return true;
        }
        NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str, "custom=?  and pid=?", strArr);
        return true;
    }

    /* renamed from: n */
    public boolean m139818n() throws InterruptedException {
        C6335d.m22919d().m23008u().mo22909i(f132871d, "deleteUnitAllDept...");
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132874b;
        String[] strArr = {"1"};
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            sQLiteDatabaseM163641i.delete(str, "custom!=?", strArr);
            return true;
        }
        NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str, "custom!=?", strArr);
        return true;
    }

    /* renamed from: o */
    public boolean m139819o(String fid) {
        int iDelete;
        C6335d.m22919d().m23008u().mo22909i(f132871d, "deleteUnitDept fid = " + fid);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132874b;
        String[] strArr = {"1", fid};
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            iDelete = sQLiteDatabaseM163641i.delete(str, "custom!=?  and fid=?", strArr);
        } else {
            iDelete = NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str, "custom!=?  and fid=?", strArr);
        }
        if (iDelete > 0) {
            return true;
        }
        return false;
    }

    public C35187a(Context context, String puid) throws InterruptedException, SQLException {
        super(context);
        this.f132874b = "";
        this.f132875c = "";
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        this.f132874b = "contact_department_" + puid;
        this.f132875c = puid;
        C6335d.m22919d().mo22909i(C35187a.class.getSimpleName(), "SqliteContactDepartmentInfoDao = " + this.f132874b);
        if (C6761a.m24584m(sQLiteDatabaseM163641i, this.f132874b)) {
            C6761a.m24574c(sQLiteDatabaseM163641i, new C35193g(), this.f132874b);
        } else {
            C6761a.m24577f(sQLiteDatabaseM163641i, new C35193g(), this.f132874b);
        }
        try {
            String strM139815k = m139815k();
            if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163641i, strM139815k);
            } else {
                sQLiteDatabaseM163641i.execSQL(strM139815k);
            }
            String strM139810I = m139810I();
            if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163641i, strM139810I);
            } else {
                sQLiteDatabaseM163641i.execSQL(strM139810I);
            }
        } catch (Exception e11) {
            C6335d.m22919d().mo22954v("Exception = " + e11.toString());
        }
    }
}
