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
import com.chaoxing.study.contacts.C24136a;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.PersonsDeptsInfo;
import com.chaoxing.study.contacts.p267ui.ContactPersonFragment;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import io.noties.markwon.image.C34306j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import tg.C40295n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: js.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C35192f extends C40295n {

    /* renamed from: e */
    public static final String f132896e = "SqlitePersonsDeptsDao";

    /* renamed from: f */
    public static C35192f f132897f;

    /* renamed from: g */
    public static final InterfaceC6764d<PersonsDeptsInfo> f132898g = new a();

    /* renamed from: h */
    public static final InterfaceC6764d<String> f132899h = new b();

    /* renamed from: b */
    public String f132900b;

    /* renamed from: c */
    public String f132901c;

    /* renamed from: d */
    public String f132902d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: js.f$a */
    public class a extends AbstractC6762b<PersonsDeptsInfo> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public PersonsDeptsInfo mo4261a(Cursor cursor) throws SQLiteException {
            PersonsDeptsInfo personsDeptsInfo = new PersonsDeptsInfo();
            personsDeptsInfo.setUid(m24593h(cursor, "uid"));
            personsDeptsInfo.setDeptid(m24590e(cursor, C35198l.f133005g));
            personsDeptsInfo.setFid(m24590e(cursor, "fid"));
            personsDeptsInfo.setRootDeptid(m24590e(cursor, C35198l.f133007i));
            personsDeptsInfo.setPpath(m24593h(cursor, "ppath"));
            personsDeptsInfo.setUnitFid(m24593h(cursor, "unitFid"));
            personsDeptsInfo.setCategory(m24593h(cursor, "category"));
            return personsDeptsInfo;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: js.f$b */
    public class b extends AbstractC6762b<String> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public String mo4261a(Cursor cursor) throws SQLiteException {
            return cursor.getString(0);
        }
    }

    public C35192f(Context context) throws InterruptedException {
        super(context);
        this.f132900b = "";
        this.f132901c = "";
        this.f132902d = "";
        this.f146792a.m163641i();
    }

    /* renamed from: g */
    public static void m139959g() {
        f132897f = null;
    }

    /* renamed from: B */
    public final boolean m139962B(PersonsDeptsInfo personsDeptsInfo, String unitFid) {
        boolean z11;
        if (personsDeptsInfo == null) {
            return false;
        }
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
                ContentValues contentValuesM139970i = m139970i(personsDeptsInfo, unitFid);
                String str = this.f132900b;
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(str, null, contentValuesM139970i) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, str, null, contentValuesM139970i)) > 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    /* renamed from: C */
    public boolean m139963C(List<PersonsDeptsInfo> list, String unitfid, boolean isAnalys) {
        synchronized (this) {
            if (list != null) {
                if (!list.isEmpty()) {
                    SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
                    sQLiteDatabaseM163641i.beginTransaction();
                    String str = "";
                    boolean z11 = true;
                    try {
                        try {
                            Iterator<PersonsDeptsInfo> it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                PersonsDeptsInfo next = it.next();
                                str = next.getUid() + "_" + next.getDeptid();
                                if (NBSSQLiteInstrumentation.replace(sQLiteDatabaseM163641i, this.f132900b, null, m139970i(next, unitfid)) < 0) {
                                    C6335d.m22919d().m23008u().mo22907e(f132896e, "insertAll replace =" + str);
                                    z11 = false;
                                    break;
                                }
                            }
                            if (z11) {
                                sQLiteDatabaseM163641i.setTransactionSuccessful();
                            }
                        } catch (SQLException e11) {
                            C6335d.m22919d().m23008u().mo22907e(f132896e, "insertAll userId" + str + ",e==" + e11);
                            if (isAnalys) {
                                String message = e11.getMessage();
                                if (!TextUtils.isEmpty(message) && message.length() > 500) {
                                    message = message.substring(0, 500);
                                }
                                C24136a.m98221d().m98222a(this.f132900b, str, message);
                            }
                        }
                        sQLiteDatabaseM163641i.endTransaction();
                        return z11;
                    } catch (Throwable th2) {
                        sQLiteDatabaseM163641i.endTransaction();
                        throw th2;
                    }
                }
            }
            return false;
        }
    }

    /* renamed from: j */
    public boolean m139971j(PersonsDeptsInfo personsDeptsInfo, String unitfid) throws InterruptedException {
        if (personsDeptsInfo == null) {
            return false;
        }
        C6335d.m22919d().m23008u().mo22909i(f132896e, "delete = " + unitfid + "; deptid = " + personsDeptsInfo.getDeptid() + "; uid = " + personsDeptsInfo.getUid());
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132900b;
        String uid = personsDeptsInfo.getUid();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(personsDeptsInfo.getDeptid());
        sb2.append("");
        String[] strArr = {uid, sb2.toString(), unitfid};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(str, "uid=? and deptid=? and unitFid=?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str, "uid=? and deptid=? and unitFid=?", strArr)) > 0;
    }

    /* renamed from: t */
    public static synchronized C35192f m139960t(Context context) {
        try {
            String puid = AccountManager.m97946E().m97969F().getPuid();
            C35192f c35192f = f132897f;
            if (c35192f == null || !TextUtils.equals(c35192f.f132902d, puid)) {
                f132897f = new C35192f(context.getApplicationContext(), puid);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f132897f;
    }

    /* renamed from: A */
    public List<ContactsDepartmentInfo> m139961A(String uid, List<ContactsDepartmentInfo> selectedDeptItems) throws SQLiteException {
        ArrayList arrayList = new ArrayList();
        if (selectedDeptItems != null && !selectedDeptItems.isEmpty()) {
            SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
            String str = this.f132900b;
            String[] strArr = {uid};
            List listQuery = query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, null, "uid=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "uid=?", strArr, null, null, null), f132898g);
            if (listQuery != null && listQuery.size() > 0) {
                for (int i11 = 0; i11 < selectedDeptItems.size(); i11++) {
                    String id2 = selectedDeptItems.get(i11).getId();
                    if (selectedDeptItems.get(i11).getOpen() == 2) {
                        for (int i12 = 0; i12 < listQuery.size(); i12++) {
                            if (id2.equals(((PersonsDeptsInfo) listQuery.get(i12)).getDeptid() + "")) {
                                arrayList.add(selectedDeptItems.get(i11));
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: E */
    public boolean m139965E(String uid, int deptid, String unitfid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = this.f132900b;
        String[] strArr = {uid, deptid + "", unitfid};
        return exist(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, null, "uid=? and deptid=? and unitFid=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "uid=? and deptid=? and unitFid=?", strArr, null, null, null));
    }

    /* renamed from: F */
    public boolean m139966F(String puid, int deptid, String unitfid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = this.f132900b;
        String[] strArr = {puid, deptid + "", unitfid};
        return exist(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, null, "puid=? and deptid=? and unitFid=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "puid=? and deptid=? and unitFid=?", strArr, null, null, null));
    }

    /* renamed from: G */
    public void m139967G(PersonsDeptsInfo personInfo, String unitFid) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        ContentValues contentValuesM139970i = m139970i(personInfo, unitFid);
        String str = this.f132900b;
        String[] strArr = {personInfo.getUid(), personInfo.getDeptid() + "", unitFid};
        if (C0264s.m968a(sQLiteDatabaseM163641i)) {
            NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, str, contentValuesM139970i, "uid=? and deptid=? and unitFid=?", strArr);
        } else {
            sQLiteDatabaseM163641i.update(str, contentValuesM139970i, "uid=? and deptid=? and unitFid=?", strArr);
        }
    }

    /* renamed from: H */
    public void m139968H(ContactsDepartmentInfo dept, List<ContactPersonInfo> pList, String ufid) {
        if (dept == null) {
            return;
        }
        String id2 = dept.getId();
        String ppath = dept.getPpath();
        if (pList == null || pList.isEmpty()) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f132896e, "updatePersonsDeptRel...ufid=" + ufid + " deptid = " + id2 + " pList = " + pList.size());
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < pList.size(); i11++) {
            ContactPersonInfo contactPersonInfo = pList.get(i11);
            if (contactPersonInfo != null) {
                PersonsDeptsInfo personsDeptsInfo = new PersonsDeptsInfo();
                if (!TextUtils.isEmpty(contactPersonInfo.getUid())) {
                    personsDeptsInfo.setUid(contactPersonInfo.getUid());
                }
                if (!TextUtils.isEmpty(id2)) {
                    personsDeptsInfo.setDeptid(Integer.parseInt(id2));
                }
                if (!TextUtils.isEmpty(contactPersonInfo.getFid())) {
                    personsDeptsInfo.setFid(Integer.parseInt(contactPersonInfo.getFid()));
                }
                if (!TextUtils.isEmpty(id2)) {
                    personsDeptsInfo.setRootDeptid(Integer.parseInt(id2));
                }
                if (!TextUtils.isEmpty(ppath)) {
                    personsDeptsInfo.setPpath(ppath);
                }
                if (!TextUtils.isEmpty(contactPersonInfo.getUnitFid())) {
                    personsDeptsInfo.setUnitFid(contactPersonInfo.getUnitFid());
                }
                if (!TextUtils.isEmpty(contactPersonInfo.getCategory())) {
                    personsDeptsInfo.setCategory(contactPersonInfo.getCategory());
                }
                arrayList.add(personsDeptsInfo);
            }
        }
        m139963C(arrayList, ufid, false);
    }

    /* renamed from: h */
    public Map<String, Integer> m139969h(String unitFid) {
        TreeMap treeMap = new TreeMap();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
                String str = this.f132900b;
                String[] strArr = {C35198l.f133005g, "count(*) as num"};
                String[] strArr2 = {unitFid};
                cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, strArr, "unitFid=?", strArr2, C35198l.f133005g, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, strArr, "unitFid=?", strArr2, C35198l.f133005g, null, null);
                while (cursorQuery.moveToNext()) {
                    treeMap.put(String.valueOf(cursorQuery.getInt(0)), Integer.valueOf(cursorQuery.getInt(1)));
                }
                cursorQuery.close();
                return treeMap;
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22907e(f132896e, "countDeptsPersonByFid  e = " + e11);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return treeMap;
            }
        } finally {
        }
    }

    /* renamed from: i */
    public final ContentValues m139970i(PersonsDeptsInfo personsDeptsInfo, String unitFid) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("uid", personsDeptsInfo.getUid());
        contentValues.put(C35198l.f133005g, Integer.valueOf(personsDeptsInfo.getDeptid()));
        contentValues.put("fid", Integer.valueOf(personsDeptsInfo.getFid()));
        contentValues.put(C35198l.f133007i, Integer.valueOf(personsDeptsInfo.getRootDeptid()));
        contentValues.put("ppath", personsDeptsInfo.getPpath());
        if (!TextUtils.isEmpty(unitFid)) {
            contentValues.put("unitFid", unitFid);
        }
        if (!TextUtils.isEmpty(personsDeptsInfo.getCategory())) {
            contentValues.put("category", personsDeptsInfo.getCategory());
        }
        return contentValues;
    }

    /* renamed from: m */
    public boolean m139974m(int unitFid) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132900b;
        String[] strArr = {unitFid + ""};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(str, "unitFid=?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str, "unitFid=?", strArr)) > 0;
    }

    /* renamed from: p */
    public List<PersonsDeptsInfo> m139977p(String deptid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = this.f132900b;
        String[] strArr = {"uid", "category"};
        String[] strArr2 = {deptid, ""};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, strArr, "deptid=? and category!=?", strArr2, null, null, "category asc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, strArr, "deptid=? and category!=?", strArr2, null, null, "category asc"), f132898g);
    }

    /* renamed from: q */
    public List<PersonsDeptsInfo> m139978q(String fids) throws SQLException {
        String str = "".replace(" ", C34306j.f129810a) + C34306j.f129810a;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        if (C0264s.m968a(sQLiteDatabaseM163640h)) {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163640h, "PRAGMA case_sensitive_like = 1");
        } else {
            sQLiteDatabaseM163640h.execSQL("PRAGMA case_sensitive_like = 1");
        }
        String str2 = this.f132900b;
        String[] strArr = {str, fids + ""};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str2, null, "ppath like ? and unitFidin ( ? )", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str2, null, "ppath like ? and unitFidin ( ? )", strArr, null, null, null), f132898g);
    }

    /* renamed from: r */
    public List<PersonsDeptsInfo> m139979r(String ppath, String unitfid) throws SQLException {
        String str = ppath.replace(" ", C34306j.f129810a) + C34306j.f129810a;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        if (C0264s.m968a(sQLiteDatabaseM163640h)) {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163640h, "PRAGMA case_sensitive_like = 1");
        } else {
            sQLiteDatabaseM163640h.execSQL("PRAGMA case_sensitive_like = 1");
        }
        String str2 = this.f132900b;
        String[] strArr = {str, unitfid + ""};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str2, null, "ppath like ? and unitFid=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str2, null, "ppath like ? and unitFid=?", strArr, null, null, null), f132898g);
    }

    /* renamed from: u */
    public List<PersonsDeptsInfo> m139981u(String puid, String unitfid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = this.f132900b;
        String[] strArr = {puid, unitfid};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, null, "puid=? and unitFid=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "puid=? and unitFid=?", strArr, null, null, null), f132898g);
    }

    /* renamed from: v */
    public List<PersonsDeptsInfo> m139982v(String uid, String unitfid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = this.f132900b;
        String[] strArr = {uid, unitfid};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, null, "uid=? and unitFid=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "uid=? and unitFid=?", strArr, null, null, null), f132898g);
    }

    /* renamed from: x */
    public List<PersonsDeptsInfo> m139984x(String deptid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = this.f132900b;
        String[] strArr = {deptid};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, null, "deptid=? ", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "deptid=? ", strArr, null, null, null), f132898g);
    }

    /* renamed from: y */
    public List<String> m139985y(String deptid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        C6335d.m22919d().mo22905d(ContactPersonFragment.class.getSimpleName(), "start=getPersonsByDeptId===================:" + System.currentTimeMillis());
        String str = this.f132900b;
        String[] strArr = {"uid"};
        String[] strArr2 = {deptid};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, strArr, "deptid=? ", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, strArr, "deptid=? ", strArr2, null, null, null);
        C6335d.m22919d().mo22905d(ContactPersonFragment.class.getSimpleName(), "end=getPersonsByDeptId===================:" + System.currentTimeMillis() + Constants.COLON_SEPARATOR + cursorQuery.getCount());
        return query(cursorQuery, f132899h);
    }

    /* renamed from: z */
    public List<String> m139986z(String unitFid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = this.f132900b;
        String[] strArr = {"uid"};
        String[] strArr2 = {unitFid};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, strArr, "unitFid=? ", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, strArr, "unitFid=? ", strArr2, null, null, null), f132899h);
    }

    /* renamed from: D */
    public boolean m139964D(PersonsDeptsInfo personsDeptsInfo, String unitfid) throws InterruptedException {
        String str;
        boolean zM139965E;
        boolean zM139966F = false;
        if (AccountManager.m97946E().m98012c0()) {
            C6335d.m22919d().m23008u().mo22911w(f132896e, "insertOrUpdate no account,return");
            return false;
        }
        if (personsDeptsInfo == null) {
            C6335d.m22919d().m23008u().mo22911w(f132896e, "insertOrUpdate per empty,return");
            return false;
        }
        if (!TextUtils.isEmpty(unitfid)) {
            str = unitfid;
        } else {
            str = "0";
        }
        if (!TextUtils.isEmpty(personsDeptsInfo.getUid())) {
            zM139965E = m139965E(personsDeptsInfo.getUid(), personsDeptsInfo.getDeptid(), str);
        } else {
            zM139965E = false;
        }
        if (!TextUtils.isEmpty(personsDeptsInfo.getPuid())) {
            zM139966F = m139966F(personsDeptsInfo.getPuid(), personsDeptsInfo.getDeptid(), str);
        }
        if (!zM139965E && !zM139966F) {
            boolean zM139962B = m139962B(personsDeptsInfo, unitfid);
            C6335d.m22919d().m23008u().mo22909i(f132896e, "insertOrUpdate = " + unitfid + "; insert = " + zM139962B + ";uid = " + personsDeptsInfo.getUid());
            return zM139962B;
        }
        m139967G(personsDeptsInfo, unitfid);
        return true;
    }

    /* renamed from: k */
    public boolean m139972k() throws InterruptedException {
        int iDelete;
        C6335d.m22919d().m23008u().mo22909i(f132896e, "deleteAll");
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132900b;
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            iDelete = sQLiteDatabaseM163641i.delete(str, null, null);
        } else {
            iDelete = NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str, null, null);
        }
        if (iDelete > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: l */
    public boolean m139973l(String deptId) throws InterruptedException {
        int iDelete;
        C6335d.m22919d().m23008u().mo22909i(f132896e, "deleteByDeptId = " + deptId);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132900b;
        String[] strArr = {deptId + ""};
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            iDelete = sQLiteDatabaseM163641i.delete(str, "deptid=?", strArr);
        } else {
            iDelete = NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str, "deptid=?", strArr);
        }
        if (iDelete > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: n */
    public int m139975n(List<ContactsDepartmentInfo> listDept_team) throws SQLException {
        if (AccountManager.m97946E().m98012c0()) {
            return 0;
        }
        StringBuffer stringBuffer = new StringBuffer();
        ArrayList arrayList = new ArrayList();
        stringBuffer.append("unitFid");
        stringBuffer.append(" = ?");
        arrayList.add("-1");
        if (listDept_team != null && !listDept_team.isEmpty()) {
            for (int i11 = 0; i11 < listDept_team.size(); i11++) {
                String ppath = listDept_team.get(i11).getPpath();
                if (!TextUtils.isEmpty(ppath)) {
                    String str = ppath.replace(" ", C34306j.f129810a) + C34306j.f129810a;
                    stringBuffer.append(" and ");
                    stringBuffer.append("ppath");
                    stringBuffer.append(" not like ?");
                    arrayList.add(str);
                }
            }
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            sQLiteDatabaseM163640h.execSQL("PRAGMA case_sensitive_like = 1");
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163640h, "PRAGMA case_sensitive_like = 1");
        }
        C6335d.m22919d().m23008u().mo22909i(f132896e, "deleteContactPersonNotInTeamByPpath = " + ((Object) stringBuffer));
        String str2 = this.f132900b;
        String string = stringBuffer.toString();
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            return sQLiteDatabaseM163640h.delete(str2, string, strArr);
        }
        return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163640h, str2, string, strArr);
    }

    /* renamed from: o */
    public boolean m139976o(String fids) throws InterruptedException {
        int iDelete;
        if (TextUtils.isEmpty(fids)) {
            return true;
        }
        C6335d.m22919d().m23008u().mo22909i(f132896e, "deleteNotExistDeptByFid = " + fids);
        if (fids.endsWith(",")) {
            fids = fids.substring(0, fids.length() - 1);
        }
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132900b;
        String str2 = "unitFid not in (" + fids + ")";
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            iDelete = sQLiteDatabaseM163641i.delete(str, str2, null);
        } else {
            iDelete = NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str, str2, null);
        }
        if (iDelete > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: s */
    public List<PersonsDeptsInfo> m139980s(List<ContactsDepartmentInfo> listDept_team) throws SQLException {
        Cursor cursorQuery;
        if (AccountManager.m97946E().m98012c0()) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        ArrayList arrayList = new ArrayList();
        stringBuffer.append("unitFid");
        stringBuffer.append(" = ?");
        arrayList.add("-1");
        if (listDept_team != null && !listDept_team.isEmpty()) {
            for (int i11 = 0; i11 < listDept_team.size(); i11++) {
                String ppath = listDept_team.get(i11).getPpath();
                if (!TextUtils.isEmpty(ppath)) {
                    String str = ppath.replace(" ", C34306j.f129810a) + C34306j.f129810a;
                    stringBuffer.append(" and ");
                    stringBuffer.append("ppath");
                    stringBuffer.append(" not like ?");
                    arrayList.add(str);
                }
            }
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            sQLiteDatabaseM163640h.execSQL("PRAGMA case_sensitive_like = 1");
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163640h, "PRAGMA case_sensitive_like = 1");
        }
        String str2 = this.f132900b;
        String string = stringBuffer.toString();
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(str2, null, string, strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str2, null, string, strArr, null, null, null);
        }
        return query(cursorQuery, f132898g);
    }

    /* renamed from: w */
    public int m139983w(String uid) {
        Cursor cursorRawQuery;
        if (AccountManager.m97946E().m98012c0()) {
            return -1;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("select count(1) from ");
        stringBuffer.append(this.f132900b + " where uid = " + uid);
        String string = stringBuffer.toString();
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorRawQuery = sQLiteDatabaseM163640h.rawQuery(string, null);
        } else {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, string, null);
        }
        try {
            cursorRawQuery.moveToFirst();
            return cursorRawQuery.getInt(0);
        } finally {
            cursorRawQuery.close();
        }
    }

    public C35192f(Context context, String puid) throws InterruptedException, SQLException {
        super(context);
        this.f132900b = "";
        this.f132901c = "";
        this.f132902d = "";
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        this.f132900b = "persons_depts_" + puid;
        this.f132901c = "idx_dept_" + puid;
        this.f132902d = puid;
        if (C6761a.m24584m(sQLiteDatabaseM163641i, this.f132900b)) {
            C6761a.m24574c(sQLiteDatabaseM163641i, new C35198l(), this.f132900b);
        } else {
            C6761a.m24577f(sQLiteDatabaseM163641i, new C35198l(), this.f132900b);
        }
        try {
            String str = String.format("create index if not exists %s on %s(deptid)", this.f132901c, this.f132900b);
            if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163641i, str);
            } else {
                sQLiteDatabaseM163641i.execSQL(str);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
