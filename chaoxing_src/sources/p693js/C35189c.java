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
import com.chaoxing.core.C6759c;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.C6761a;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.group.DeptDesc;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24201q;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import io.noties.markwon.image.C34306j;
import is.C34957c;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.greenrobot.eventbus.EventBus;
import p723ks.C37263h;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tg.C40295n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: js.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C35189c extends C40295n {

    /* renamed from: d */
    public static final String f132881d = "ContactPersonInfoDao";

    /* renamed from: e */
    public static C35189c f132882e;

    /* renamed from: f */
    public static final InterfaceC6764d<ContactPersonInfo> f132883f = new c();

    /* renamed from: g */
    public static final InterfaceC6764d<ContactPersonInfo> f132884g = new d();

    /* renamed from: b */
    public String f132885b;

    /* renamed from: c */
    public String f132886c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: js.c$a */
    public class a implements InterfaceC40499d<String> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f132887a;

        public a(final InterfaceC26057a val$listener) {
            this.f132887a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String pS) {
            InterfaceC26057a interfaceC26057a = this.f132887a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(pS);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: js.c$b */
    public class b implements InterfaceC40498c<String> {

        /* renamed from: a */
        public final /* synthetic */ List f132889a;

        public b(final List val$listUid) {
            this.f132889a = val$listUid;
        }

        /* renamed from: a */
        public String m139929a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            long jCurrentTimeMillis = System.currentTimeMillis();
            List<ContactPersonInfo> listM139879V = C35189c.this.m139879V(this.f132889a);
            Iterator<ContactPersonInfo> it = listM139879V.iterator();
            while (it.hasNext()) {
                C24201q.m98625c().m98633i(it.next());
            }
            Iterator it2 = this.f132889a.iterator();
            while (it2.hasNext()) {
                C24201q.m98625c().m98636l((String) it2.next());
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C6335d.m22919d().mo22905d(C35189c.f132881d, "loadPersonListByUidsForConversation:" + (jCurrentTimeMillis2 - jCurrentTimeMillis) + ";   listSize:" + this.f132889a.size() + ";" + listM139879V.size());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM139929a = m139929a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM139929a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: js.c$c */
    public class c extends AbstractC6762b<ContactPersonInfo> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public ContactPersonInfo mo4261a(Cursor cursor) throws SQLiteException {
            ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
            contactPersonInfo.setId(m24590e(cursor, "id"));
            contactPersonInfo.setUid(m24593h(cursor, "uid"));
            contactPersonInfo.setPuid(m24593h(cursor, "puid"));
            contactPersonInfo.setFid(m24593h(cursor, "fid"));
            contactPersonInfo.setDxfid(m24593h(cursor, "dxfid"));
            contactPersonInfo.setPpfid(m24593h(cursor, "ppfid"));
            contactPersonInfo.setName(m24593h(cursor, "name"));
            contactPersonInfo.setNick(m24593h(cursor, "nick"));
            contactPersonInfo.setCata(m24590e(cursor, "cata"));
            contactPersonInfo.setPhone(m24593h(cursor, "phone"));
            contactPersonInfo.setEmail(m24593h(cursor, "email"));
            contactPersonInfo.setFullpinyin(m24593h(cursor, "fullpinyin"));
            contactPersonInfo.setSimplepinyin(m24593h(cursor, "simplepinyin"));
            contactPersonInfo.setDept(m24593h(cursor, "dept"));
            contactPersonInfo.setDeptID(m24593h(cursor, C35195i.f132957t));
            contactPersonInfo.setRights(m24593h(cursor, "rights"));
            contactPersonInfo.setPic(m24593h(cursor, "pic"));
            contactPersonInfo.setType(m24590e(cursor, "type"));
            contactPersonInfo.setSex(m24590e(cursor, "sex"));
            contactPersonInfo.setStatus(m24590e(cursor, "status"));
            contactPersonInfo.setSchoolname(m24593h(cursor, "schoolname"));
            contactPersonInfo.setTopsign(m24590e(cursor, "topsign"));
            contactPersonInfo.setInsertTime(m24591f(cursor, "insertTime"));
            contactPersonInfo.setAttentionTime(m24591f(cursor, "attentionTime"));
            contactPersonInfo.setAlias(m24593h(cursor, "alias"));
            contactPersonInfo.setPpath(m24593h(cursor, "ppath"));
            contactPersonInfo.setUnitFid(m24593h(cursor, "unitFid"));
            contactPersonInfo.setDescription(m24593h(cursor, "description"));
            contactPersonInfo.setRole(m24593h(cursor, "role"));
            return contactPersonInfo;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: js.c$d */
    public class d extends AbstractC6762b<ContactPersonInfo> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public ContactPersonInfo mo4261a(Cursor cursor) throws SQLiteException {
            ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
            contactPersonInfo.setUid(m24593h(cursor, "uid"));
            contactPersonInfo.setPuid(m24593h(cursor, "puid"));
            contactPersonInfo.setName(m24593h(cursor, "name"));
            contactPersonInfo.setNick(m24593h(cursor, "nick"));
            contactPersonInfo.setDept(m24593h(cursor, "dept"));
            contactPersonInfo.setRole(m24593h(cursor, "role"));
            contactPersonInfo.setPic(m24593h(cursor, "pic"));
            contactPersonInfo.setCata(m24590e(cursor, "cata"));
            contactPersonInfo.setSchoolname(m24593h(cursor, "schoolname"));
            contactPersonInfo.setFid(m24593h(cursor, "fid"));
            contactPersonInfo.setUnitFid(m24593h(cursor, "unitFid"));
            contactPersonInfo.setFullpinyin(m24593h(cursor, "fullpinyin"));
            contactPersonInfo.setDescription(m24593h(cursor, "description"));
            return contactPersonInfo;
        }
    }

    public C35189c(Context context) {
        super(context);
        this.f132885b = "";
        this.f132886c = "";
    }

    /* renamed from: h */
    public static void m139843h() {
        f132882e = null;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0034: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:52), block:B:18:0x0034 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0042  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<ContactPersonInfo> m139863J() throws Throwable {
        Cursor cursorQuery;
        Cursor cursor;
        Cursor cursor2 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
                String str = this.f132885b;
                cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, null, "cata is null or cata = 0", null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "cata is null or cata = 0", null, null, null, null);
                try {
                    List<ContactPersonInfo> listQuery = query(cursorQuery, f132883f);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return listQuery;
                } catch (Exception e11) {
                    e = e11;
                    e.printStackTrace();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (Exception e12) {
            e = e12;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor2 != null) {
            }
            throw th;
        }
    }

    /* renamed from: M */
    public int m139869M(boolean isUnitContact) {
        Cursor cursorRawQuery;
        Cursor cursor = null;
        int i11 = 0;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
                if (isUnitContact) {
                    String str = "select count(1) from " + this.f132885b + " where cata=?";
                    String[] strArr = {"1"};
                    cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, strArr);
                } else {
                    String str2 = "select count(1) from " + this.f132885b + " where cata=? or cata=?";
                    String[] strArr2 = {"2", "4"};
                    cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str2, strArr2) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str2, strArr2);
                }
                cursor = cursorRawQuery;
                if (cursor != null && cursor.moveToNext()) {
                    i11 = cursor.getInt(0);
                }
                if (cursor != null) {
                    cursor.close();
                }
                return i11;
            } catch (Exception e11) {
                e11.printStackTrace();
                if (cursor != null) {
                    cursor.close();
                }
                return 0;
            }
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    /* renamed from: N0 */
    public boolean m139871N0(int pUid, String name) throws InterruptedException {
        if (pUid > 0 && !TextUtils.isEmpty(name)) {
            C6335d.m22919d().m23008u().mo22909i(f132881d, pUid + " = updateUserNameByPUid = " + name);
            ContactPersonInfo contactPersonInfoM98631g = C24201q.m98625c().m98631g(pUid + "");
            if (contactPersonInfoM98631g != null) {
                contactPersonInfoM98631g.setName(name);
                C24201q.m98625c().m98633i(contactPersonInfoM98631g);
            }
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", name);
            String str = this.f132885b;
            String[] strArr = {pUid + "", name};
            if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(str, contentValues, "puid =? and name !=?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, str, contentValues, "puid =? and name !=?", strArr)) > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: o0 */
    public synchronized boolean m139906o0(int cata, List<ContactPersonInfo> list_personInfo, String type) {
        return m139908p0(cata, list_personInfo, null, type);
    }

    /* renamed from: p0 */
    public synchronized boolean m139908p0(int cata, List<ContactPersonInfo> list_personInfo, InterfaceC40499d<List<ContactPersonInfo>> callback, String type) {
        if (list_personInfo != null) {
            if (!list_personInfo.isEmpty()) {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
                sQLiteDatabaseM163641i.beginTransaction();
                boolean z11 = true;
                try {
                    try {
                        ArrayList arrayList = new ArrayList();
                        for (ContactPersonInfo contactPersonInfo : list_personInfo) {
                            if (contactPersonInfo != null && !TextUtils.isEmpty(contactPersonInfo.getUid())) {
                                contactPersonInfo.setCata(cata);
                                ContentValues contentValuesM139899l = m139899l(contactPersonInfo, "", type);
                                NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, this.f132885b, "uid=? and cata =8", new String[]{contactPersonInfo.getUid()});
                                ContactPersonInfo contactPersonInfoM139877T = m139877T(contactPersonInfo.getUid());
                                if (contactPersonInfoM139877T != null) {
                                    if (!TextUtils.isEmpty(contactPersonInfo.getUnitFid())) {
                                        C6335d.m22919d().m23008u().mo22911w(f132881d, contactPersonInfo.getUid() + ",---update--," + contactPersonInfoM139877T.getUnitFid() + "," + contactPersonInfo.getUnitFid());
                                    }
                                    m139862I0(contactPersonInfo, type);
                                } else if (NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, this.f132885b, null, contentValuesM139899l) <= 0) {
                                    C6335d.m22919d().m23008u().mo22907e(f132881d, "数据插入失败713 = " + contactPersonInfo.getUid());
                                    z11 = false;
                                } else {
                                    arrayList.add(contactPersonInfo);
                                }
                            }
                        }
                        if (z11) {
                            sQLiteDatabaseM163641i.setTransactionSuccessful();
                        }
                        if (callback != null) {
                            callback.onComplete(arrayList);
                        }
                    } catch (Exception e11) {
                        C6335d.m22919d().m23008u().mo22907e(f132881d, "SCPID insertAll e713 = " + e11);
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

    /* renamed from: q0 */
    public boolean m139909q0(List<ContactPersonInfo> list_personInfo, String cata, String deptID, String unitFid, String type) {
        synchronized (this) {
            boolean z11 = false;
            if (list_personInfo != null) {
                if (!list_personInfo.isEmpty()) {
                    SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
                    sQLiteDatabaseM163641i.beginTransaction();
                    boolean z12 = true;
                    try {
                        try {
                            for (ContactPersonInfo contactPersonInfo : list_personInfo) {
                                try {
                                    if (contactPersonInfo != null && !TextUtils.isEmpty(contactPersonInfo.getUid())) {
                                        String uid = contactPersonInfo.getUid();
                                        ContentValues contentValuesM139899l = m139899l(contactPersonInfo, unitFid, type);
                                        NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, this.f132885b, "uid=? and dept_id=? and cata =?", new String[]{contactPersonInfo.getUid(), deptID, cata});
                                        if (NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, this.f132885b, null, contentValuesM139899l) <= 0) {
                                            try {
                                                C6335d.m22919d().m23008u().mo22907e(f132881d, "insertAll2-flag-数据插入失败713 = " + uid + ",ca--" + cata);
                                                z12 = false;
                                            } catch (Exception e11) {
                                                e = e11;
                                                C6335d.m22919d().m23008u().mo22907e(f132881d, "insertAll2数据插入失败713 ca--" + cata + ",ee--" + e);
                                                sQLiteDatabaseM163641i.endTransaction();
                                                z12 = z11;
                                                return z12;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    z11 = z12;
                                }
                            }
                            if (z12) {
                                sQLiteDatabaseM163641i.setTransactionSuccessful();
                            }
                        } finally {
                            sQLiteDatabaseM163641i.endTransaction();
                        }
                    } catch (Exception e13) {
                        e = e13;
                        z11 = true;
                    }
                    return z12;
                }
            }
            return false;
        }
    }

    /* renamed from: s0 */
    public synchronized void m139913s0(int cata, List<ContactPersonInfo> list_personInfo, InterfaceC40499d<List<ContactPersonInfo>> callback) {
        if (list_personInfo != null) {
            if (!list_personInfo.isEmpty()) {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
                sQLiteDatabaseM163641i.beginTransaction();
                try {
                    try {
                        ArrayList arrayList = new ArrayList();
                        boolean z11 = true;
                        for (ContactPersonInfo contactPersonInfo : list_personInfo) {
                            if (contactPersonInfo != null && !TextUtils.isEmpty(contactPersonInfo.getUid())) {
                                contactPersonInfo.setCata(cata);
                                ContentValues contentValuesM139901m = m139901m(contactPersonInfo, "", contactPersonInfo.getCata());
                                NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, this.f132885b, "uid=? and cata =8", new String[]{contactPersonInfo.getUid()});
                                ContactPersonInfo contactPersonInfoM139877T = m139877T(contactPersonInfo.getUid());
                                if (contactPersonInfoM139877T != null) {
                                    if (!TextUtils.isEmpty(contactPersonInfo.getUnitFid())) {
                                        C6335d.m22919d().m23008u().mo22911w(f132881d, contactPersonInfo.getUid() + ",---insertAllNoDescription update--," + contactPersonInfoM139877T.getUnitFid() + "," + contactPersonInfo.getUnitFid());
                                    }
                                    m139868L0(contactPersonInfo);
                                } else if (NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, this.f132885b, null, contentValuesM139901m) <= 0) {
                                    C6335d.m22919d().m23008u().mo22907e(f132881d, "insertAllNoDescription 数据插入失败 = " + contactPersonInfo.getUid());
                                    z11 = false;
                                } else {
                                    arrayList.add(contactPersonInfo);
                                }
                            }
                        }
                        if (z11) {
                            sQLiteDatabaseM163641i.setTransactionSuccessful();
                        }
                        if (callback != null) {
                            callback.onComplete(arrayList);
                        }
                    } catch (Exception e11) {
                        C6335d.m22919d().m23008u().mo22908e(f132881d, "insertAllNoDescription insertAll e = ", e11);
                    }
                    sQLiteDatabaseM163641i.endTransaction();
                } catch (Throwable th2) {
                    sQLiteDatabaseM163641i.endTransaction();
                    throw th2;
                }
            }
        }
    }

    /* renamed from: x0 */
    public boolean m139923x0(ContactPersonInfo personInfo, String unitFid, String type) {
        synchronized (this) {
            boolean zM139904n0 = false;
            if (personInfo != null) {
                try {
                } catch (Exception e11) {
                    C6335d.m22919d().m23008u().mo22907e(f132881d, "insertOrUpdateByUnitFid e=" + e11);
                } finally {
                }
                if (!TextUtils.isEmpty(unitFid)) {
                    int cata = personInfo.getCata();
                    ContactPersonInfo contactPersonInfoM139876S = m139876S(personInfo.getUid(), unitFid, cata);
                    if (contactPersonInfoM139876S != null) {
                        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
                        ContentValues contentValuesM139899l = m139899l(personInfo, unitFid, type);
                        String str = this.f132885b;
                        String[] strArr = {personInfo.getUid(), unitFid, cata + ""};
                        if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(str, contentValuesM139899l, "uid=? and unitFid=? and cata=?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, str, contentValuesM139899l, "uid=? and unitFid=? and cata=?", strArr)) > 0) {
                            zM139904n0 = true;
                        }
                    } else {
                        zM139904n0 = m139904n0(personInfo, unitFid, type);
                    }
                    if (!zM139904n0) {
                        C6335d.m22919d().m23008u().mo22911w(f132881d, "insertOrUpdateByUnitFid ioru=" + contactPersonInfoM139876S + ",u=" + personInfo.getUid());
                    }
                    return zM139904n0;
                }
            }
            C6335d.m22919d().m23008u().mo22911w(f132881d, "insertOrUpdateByUnitFid is empty,return false");
            return false;
        }
    }

    /* renamed from: N */
    public static synchronized C35189c m139842N(Context context) {
        if (context == null) {
            try {
                context = C8104e.m30969l().m30979m();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        C35189c c35189c = f132882e;
        if (c35189c == null || !TextUtils.equals(c35189c.f132886c, puid)) {
            f132882e = new C35189c(context.getApplicationContext(), puid);
        }
        return f132882e;
    }

    /* renamed from: q */
    private String m139844q() {
        return "delete from " + this.f132885b + " where rowid not in(select max(rowid) from " + this.f132885b + " group by uid, unitFid, cata)";
    }

    /* renamed from: B */
    public List<ContactPersonInfo> m139847B() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = this.f132885b;
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, null, "id is not null ", null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "id is not null ", null, null, null, null), f132883f);
    }

    /* renamed from: D */
    public List<ContactPersonInfo> m139851D(String where, String[] selectionArgs) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String[] strArr = {"uid", "name", "id", "fid", "puid", "nick", "phone", "email", "fullpinyin", "pic", "simplepinyin", "sex", "status", "dept", "schoolname", "description"};
        StringBuilder sb2 = new StringBuilder();
        sb2.append("select ");
        for (int i11 = 0; i11 < 16; i11++) {
            sb2.append(strArr[i11]);
            sb2.append(",");
        }
        sb2.append("unitFid");
        sb2.append(",");
        sb2.append("sum(");
        sb2.append("cata");
        sb2.append(") as ");
        sb2.append("cata");
        sb2.append(" from ");
        sb2.append(this.f132885b);
        sb2.append(" where ");
        sb2.append(where);
        sb2.append(" group by ");
        for (int i12 = 0; i12 < 16; i12++) {
            sb2.append(strArr[i12]);
            if (i12 < 15) {
                sb2.append(",");
            }
        }
        String string = sb2.toString();
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(string, selectionArgs) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, string, selectionArgs), f132883f);
    }

    /* renamed from: D0 */
    public long m139852D0(SQLiteDatabase db2, ContactPersonInfo personInfo, String unitFid, int cata) throws SQLException {
        if (personInfo == null || TextUtils.isEmpty(unitFid) || db2 == null) {
            return -2L;
        }
        return NBSSQLiteInstrumentation.replace(db2, this.f132885b, null, m139897k(personInfo, unitFid, cata, "replaceContact"));
    }

    /* renamed from: E */
    public List<ContactPersonInfo> m139853E(String where, String[] selectionArgs) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = "select * from " + this.f132885b + " where " + where + " group by uid";
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str, selectionArgs) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, selectionArgs), f132884g);
    }

    /* renamed from: E0 */
    public String m139854E0() {
        return "create unique index if not exists INDEX_ID on " + this.f132885b + "(uid,fid,cata)";
    }

    /* renamed from: F */
    public List<ContactPersonInfo> m139855F(int cata) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = this.f132885b;
        String[] strArr = {cata + ""};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, null, "cata=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "cata=?", strArr, null, null, null), f132883f);
    }

    /* renamed from: F0 */
    public String m139856F0() {
        return "create unique index if not exists INDEX_ID on " + this.f132885b + "(uid,unitFid,cata)";
    }

    /* renamed from: G0 */
    public String m139858G0() {
        return "drop index if exists INDEX_ID";
    }

    /* renamed from: I */
    public List<ContactPersonInfo> m139861I(String where, String[] selectionArgs) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = "select * from " + this.f132885b + " where " + where + " group by " + new String[]{"uid"}[0];
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str, selectionArgs) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, selectionArgs), f132883f);
    }

    /* renamed from: J0 */
    public boolean m139864J0(String uid, String alias) throws InterruptedException {
        ContentValues contentValues = new ContentValues();
        contentValues.put("alias", alias);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132885b;
        String[] strArr = {uid};
        boolean z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(str, contentValues, "uid=?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, str, contentValues, "uid=?", strArr)) > 0;
        if (z11) {
            String str2 = this.f132885b;
            String[] strArr2 = {uid};
            C24201q.m98625c().m98633i((ContactPersonInfo) get(!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.query(str2, null, "uid=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163641i, str2, null, "uid=?", strArr2, null, null, null), f132883f));
        }
        return z11;
    }

    /* renamed from: K */
    public List<ContactPersonInfo> m139865K() {
        return m139851D("cata<8", null);
    }

    /* renamed from: L */
    public List<ContactPersonInfo> m139867L(boolean isUnitContact) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        if (!isUnitContact) {
            return m139851D("cata=? or cata=?", new String[]{"2", "4"});
        }
        String str = "select *  from " + this.f132885b + " where cata=?";
        String[] strArr = {"1"};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, strArr), f132883f);
    }

    /* renamed from: M0 */
    public boolean m139870M0(String puid, String alias) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("alias", alias);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132885b;
        String[] strArr = {puid};
        boolean z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(str, contentValues, "puid=?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, str, contentValues, "puid=?", strArr)) > 0;
        String[] strArr2 = {puid};
        if (C0264s.m968a(sQLiteDatabaseM163641i)) {
            NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C35197k.f132979d, contentValues, "puid=?", strArr2);
        } else {
            sQLiteDatabaseM163641i.update(C35197k.f132979d, contentValues, "puid=?", strArr2);
        }
        if (z11) {
            String str2 = this.f132885b;
            String[] strArr3 = {puid};
            C24201q.m98625c().m98633i((ContactPersonInfo) get(!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.query(str2, null, "puid=?", strArr3, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163641i, str2, null, "puid=?", strArr3, null, null, null), f132883f));
        }
        return z11;
    }

    /* renamed from: U */
    public List<ContactPersonInfo> m139878U(List<String> listPuid) {
        if (listPuid == null || listPuid.isEmpty()) {
            return new ArrayList();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(");
        for (int i11 = 0; i11 < listPuid.size(); i11++) {
            String str = listPuid.get(i11);
            sb2.append("'");
            sb2.append(str);
            sb2.append("'");
            if (i11 < listPuid.size() - 1) {
                sb2.append(",");
            }
        }
        sb2.append(")");
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str2 = this.f132885b;
        String str3 = "puid in " + sb2.toString();
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str2, null, str3, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str2, null, str3, null, null, null, null), f132883f);
    }

    /* renamed from: V */
    public List<ContactPersonInfo> m139879V(List<String> listUid) {
        if (listUid == null || listUid.isEmpty()) {
            return new ArrayList();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(");
        for (int i11 = 0; i11 < listUid.size(); i11++) {
            String str = listUid.get(i11);
            sb2.append("'");
            sb2.append(str);
            sb2.append("'");
            if (i11 < listUid.size() - 1) {
                sb2.append(",");
            }
        }
        sb2.append(")");
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str2 = this.f132885b;
        String str3 = "uid in " + sb2.toString();
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str2, null, str3, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str2, null, str3, null, null, null, null), f132883f);
    }

    /* renamed from: W */
    public Map<String, ContactPersonInfo> m139880W(List<String> listUid) {
        HashMap map = new HashMap();
        if (listUid != null && !listUid.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("(");
            for (int i11 = 0; i11 < listUid.size(); i11++) {
                String str = listUid.get(i11);
                sb2.append("'");
                sb2.append(str);
                sb2.append("'");
                if (i11 < listUid.size() - 1) {
                    sb2.append(",");
                }
            }
            sb2.append(")");
            try {
                SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
                String str2 = this.f132885b;
                String str3 = "uid in " + sb2.toString();
                Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str2, null, str3, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str2, null, str3, null, null, null, null);
                while (cursorQuery != null) {
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    ContactPersonInfo contactPersonInfoMo4261a = f132883f.mo4261a(cursorQuery);
                    if (contactPersonInfoMo4261a != null) {
                        map.put(contactPersonInfoMo4261a.getUid(), contactPersonInfoMo4261a);
                    }
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22907e(f132881d, "getPersonMapByUids e = " + e11.toString());
            }
        }
        return map;
    }

    /* renamed from: X */
    public List<ContactPersonInfo> m139881X(String name) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = this.f132885b;
        String[] strArr = {name};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, null, "name=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "name=?", strArr, null, null, null), f132883f);
    }

    /* renamed from: Y */
    public List<ContactPersonInfo> m139882Y(String pinyinName) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = this.f132885b;
        String[] strArr = {pinyinName};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, null, "fullpinyin=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "fullpinyin=?", strArr, null, null, null), f132883f);
    }

    /* renamed from: g */
    public long m139890g() {
        try {
            String str = "select count(*) from " + this.f132885b;
            SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
            Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str, null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, null);
            cursorRawQuery.moveToFirst();
            long j11 = cursorRawQuery.getLong(0);
            cursorRawQuery.close();
            return j11;
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* renamed from: i */
    public final ContentValues m139893i(UserProfile userProfile, int cata) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("uid", userProfile.getUid());
        contentValues.put("puid", userProfile.getPuid());
        contentValues.put("fid", userProfile.getFid());
        contentValues.put("name", userProfile.getName());
        contentValues.put("nick", userProfile.getNick());
        if (cata > 0) {
            contentValues.put("cata", Integer.valueOf(cata));
        }
        contentValues.put("phone", "");
        contentValues.put("email", userProfile.getEmail());
        contentValues.put("dept", userProfile.getDept());
        contentValues.put("rights", Long.valueOf(userProfile.getRights()));
        contentValues.put("pic", userProfile.getPic());
        contentValues.put("sex", Integer.valueOf(userProfile.getSex()));
        contentValues.put("status", Integer.valueOf(userProfile.getStatus()));
        contentValues.put("schoolname", userProfile.getSchoolname());
        contentValues.put("role", userProfile.getRole());
        contentValues.put("fullpinyin", userProfile.getFullpinyin());
        return contentValues;
    }

    /* renamed from: j */
    public final ContentValues m139895j(ContactPersonInfo personInfoInfo, String type) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(personInfoInfo.getId()));
        contentValues.put("uid", personInfoInfo.getUid());
        contentValues.put("puid", personInfoInfo.getPuid());
        contentValues.put("fid", personInfoInfo.getFid());
        contentValues.put("dxfid", personInfoInfo.getDxfid());
        contentValues.put("ppfid", personInfoInfo.getPpfid());
        contentValues.put("name", personInfoInfo.getName());
        contentValues.put("nick", personInfoInfo.getNick());
        contentValues.put("phone", "");
        contentValues.put("email", personInfoInfo.getEmail());
        contentValues.put("fullpinyin", personInfoInfo.getFullpinyin());
        contentValues.put("simplepinyin", personInfoInfo.getSimplepinyin());
        contentValues.put("rights", personInfoInfo.getRights());
        contentValues.put("pic", personInfoInfo.getPic());
        contentValues.put("sex", Integer.valueOf(personInfoInfo.getSex()));
        contentValues.put("insertTime", Long.valueOf(personInfoInfo.getInsertTime()));
        contentValues.put("attentionTime", Long.valueOf(personInfoInfo.getAttentionTime()));
        contentValues.put("alias", personInfoInfo.getAlias());
        contentValues.put("ppath", personInfoInfo.getPpath());
        contentValues.put("role", personInfoInfo.getRole());
        if (!TextUtils.isEmpty(personInfoInfo.getUnitFid())) {
            contentValues.put("unitFid", personInfoInfo.getUnitFid());
        }
        if (!TextUtils.isEmpty(personInfoInfo.getDescription())) {
            m139860H0(personInfoInfo.getDescription(), type);
            contentValues.put("description", personInfoInfo.getDescription());
            return contentValues;
        }
        if (!TextUtils.isEmpty(personInfoInfo.getDeptDesc())) {
            m139860H0(personInfoInfo.getDeptDesc(), type);
            contentValues.put("description", personInfoInfo.getDeptDesc());
        }
        return contentValues;
    }

    /* renamed from: k */
    public final ContentValues m139897k(ContactPersonInfo personInfoInfo, String unitFid, int cata, String type) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(personInfoInfo.getId()));
        contentValues.put("uid", personInfoInfo.getUid());
        contentValues.put("puid", personInfoInfo.getPuid());
        contentValues.put("fid", personInfoInfo.getFid());
        contentValues.put("dxfid", personInfoInfo.getDxfid());
        contentValues.put("ppfid", personInfoInfo.getPpfid());
        contentValues.put("name", personInfoInfo.getName());
        contentValues.put("nick", personInfoInfo.getNick());
        contentValues.put("cata", Integer.valueOf(cata));
        contentValues.put("phone", "");
        contentValues.put("email", personInfoInfo.getEmail());
        contentValues.put("fullpinyin", personInfoInfo.getFullpinyin());
        contentValues.put("simplepinyin", personInfoInfo.getSimplepinyin());
        contentValues.put("dept", personInfoInfo.getDept());
        contentValues.put(C35195i.f132957t, personInfoInfo.getDeptID());
        contentValues.put("rights", personInfoInfo.getRights());
        contentValues.put("pic", personInfoInfo.getPic());
        contentValues.put("type", Integer.valueOf(personInfoInfo.getType()));
        contentValues.put("sex", Integer.valueOf(personInfoInfo.getSex()));
        contentValues.put("status", Integer.valueOf(personInfoInfo.getStatus()));
        contentValues.put("schoolname", personInfoInfo.getSchoolname());
        contentValues.put("topsign", Integer.valueOf(personInfoInfo.getTopsign()));
        contentValues.put("insertTime", Long.valueOf(personInfoInfo.getInsertTime()));
        contentValues.put("attentionTime", Long.valueOf(personInfoInfo.getAttentionTime()));
        contentValues.put("alias", personInfoInfo.getAlias());
        contentValues.put("unitFid", unitFid);
        contentValues.put("ppath", personInfoInfo.getPpath());
        String description = personInfoInfo.getDescription();
        if (TextUtils.isEmpty(description)) {
            description = personInfoInfo.getDeptDesc();
        }
        if (TextUtils.isEmpty(description)) {
            C6335d.m22919d().m23008u().mo22911w(f132881d, " createContentValues description is empty... " + personInfoInfo.getPuid());
        }
        m139860H0(description, type);
        contentValues.put("description", description);
        contentValues.put("role", personInfoInfo.getRole());
        return contentValues;
    }

    /* renamed from: k0 */
    public List<ContactPersonInfo> m139898k0(String type, String deptListUid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = "select *  from " + this.f132885b + " where uid in (" + deptListUid + ") group by uid";
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str, null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, null), f132883f);
    }

    /* renamed from: m */
    public final ContentValues m139901m(ContactPersonInfo personInfoInfo, String unitFid, int cata) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(personInfoInfo.getId()));
        contentValues.put("uid", personInfoInfo.getUid());
        contentValues.put("puid", personInfoInfo.getPuid());
        contentValues.put("fid", personInfoInfo.getFid());
        contentValues.put("dxfid", personInfoInfo.getDxfid());
        contentValues.put("ppfid", personInfoInfo.getPpfid());
        contentValues.put("name", personInfoInfo.getName());
        contentValues.put("nick", personInfoInfo.getNick());
        contentValues.put("cata", Integer.valueOf(cata));
        contentValues.put("phone", "");
        contentValues.put("email", personInfoInfo.getEmail());
        contentValues.put("fullpinyin", personInfoInfo.getFullpinyin());
        contentValues.put("simplepinyin", personInfoInfo.getSimplepinyin());
        contentValues.put("dept", personInfoInfo.getDept());
        contentValues.put(C35195i.f132957t, personInfoInfo.getDeptID());
        contentValues.put("rights", personInfoInfo.getRights());
        contentValues.put("pic", personInfoInfo.getPic());
        contentValues.put("type", Integer.valueOf(personInfoInfo.getType()));
        contentValues.put("sex", Integer.valueOf(personInfoInfo.getSex()));
        contentValues.put("status", Integer.valueOf(personInfoInfo.getStatus()));
        contentValues.put("schoolname", personInfoInfo.getSchoolname());
        contentValues.put("topsign", Integer.valueOf(personInfoInfo.getTopsign()));
        contentValues.put("insertTime", Long.valueOf(personInfoInfo.getInsertTime()));
        contentValues.put("attentionTime", Long.valueOf(personInfoInfo.getAttentionTime()));
        contentValues.put("alias", personInfoInfo.getAlias());
        contentValues.put("unitFid", unitFid);
        contentValues.put("ppath", personInfoInfo.getPpath());
        contentValues.put("role", personInfoInfo.getRole());
        return contentValues;
    }

    /* renamed from: n */
    public final ContentValues m139903n(ContactPersonInfo personInfoInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(personInfoInfo.getId()));
        contentValues.put("uid", personInfoInfo.getUid());
        contentValues.put("puid", personInfoInfo.getPuid());
        contentValues.put("fid", personInfoInfo.getFid());
        contentValues.put("dxfid", personInfoInfo.getDxfid());
        contentValues.put("ppfid", personInfoInfo.getPpfid());
        contentValues.put("name", personInfoInfo.getName());
        contentValues.put("nick", personInfoInfo.getNick());
        contentValues.put("phone", "");
        contentValues.put("email", personInfoInfo.getEmail());
        contentValues.put("fullpinyin", personInfoInfo.getFullpinyin());
        contentValues.put("simplepinyin", personInfoInfo.getSimplepinyin());
        contentValues.put("rights", personInfoInfo.getRights());
        contentValues.put("pic", personInfoInfo.getPic());
        contentValues.put("sex", Integer.valueOf(personInfoInfo.getSex()));
        contentValues.put("insertTime", Long.valueOf(personInfoInfo.getInsertTime()));
        contentValues.put("attentionTime", Long.valueOf(personInfoInfo.getAttentionTime()));
        contentValues.put("alias", personInfoInfo.getAlias());
        contentValues.put("ppath", personInfoInfo.getPpath());
        contentValues.put("role", personInfoInfo.getRole());
        if (!TextUtils.isEmpty(personInfoInfo.getUnitFid())) {
            contentValues.put("unitFid", personInfoInfo.getUnitFid());
        }
        return contentValues;
    }

    /* renamed from: p */
    public final void m139907p() throws Throwable {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        List<ContactPersonInfo> listM139863J = m139863J();
        if (listM139863J != null) {
            for (int i11 = 0; i11 < listM139863J.size(); i11++) {
                if (listM139863J.get(i11) != null) {
                    C6335d.m22919d().m23008u().mo22911w(f132881d, "cata deleteErrorData =" + listM139863J.get(i11).getPuid() + "," + listM139863J.get(i11).getUnitFid());
                }
            }
            try {
                String str = "delete from " + this.f132885b + " where cata is null or cata = 0";
                if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163641i, str);
                } else {
                    sQLiteDatabaseM163641i.execSQL(str);
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22907e(f132881d, "deleteErrorData = " + e11);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0062, code lost:
    
        com.chaoxing.android.log.C6335d.m22919d().m23008u().mo22907e(p693js.C35189c.f132881d, "insertAllContactOrFriends-flag713 = " + r10 + ",unitFid=" + r20 + ",=" + r21);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0091, code lost:
    
        r2 = false;
     */
    /* renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m139911r0(List<ContactPersonInfo> list_personInfo, String unitFid, int cata) throws InterruptedException {
        boolean z11;
        boolean z12 = true;
        if (list_personInfo == null || list_personInfo.isEmpty()) {
            C6335d.m22919d().m23008u().mo22909i(f132881d, "insertAllContactOrFriends listPerson empty return true");
            return true;
        }
        StringBuilder sb2 = new StringBuilder();
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        sQLiteDatabaseM163641i.beginTransaction();
        String uid = "";
        int i11 = 0;
        while (true) {
            try {
                try {
                    if (i11 >= list_personInfo.size()) {
                        z11 = true;
                        break;
                    }
                    ContactPersonInfo contactPersonInfo = list_personInfo.get(i11);
                    if (contactPersonInfo != null && !TextUtils.isEmpty(contactPersonInfo.getUid())) {
                        uid = contactPersonInfo.getUid();
                        sb2.append("\"");
                        sb2.append(uid);
                        sb2.append("\"");
                        sb2.append(",");
                        if (m139852D0(sQLiteDatabaseM163641i, contactPersonInfo, unitFid, cata) < 0) {
                            break;
                        }
                    }
                    i11++;
                } catch (SQLException e11) {
                    e = e11;
                }
            } finally {
                sQLiteDatabaseM163641i.endTransaction();
            }
        }
        if (z11) {
            try {
                if (sb2.length() > 0) {
                    if (sb2.substring(sb2.length() - 1, sb2.length()).equals(",")) {
                        sb2.deleteCharAt(sb2.length() - 1);
                    }
                    sb2.insert(0, "(").append(")");
                    NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, this.f132885b, "cata =8 and uid in " + sb2.toString(), null);
                }
            } catch (SQLException e12) {
                e = e12;
                z12 = z11;
                C6335d.m22919d().m23008u().mo22907e(f132881d, "insertAllContactOrFriends713+" + uid + ":e=" + e);
                return z12;
            }
        }
        if (z11) {
            sQLiteDatabaseM163641i.setTransactionSuccessful();
        }
        return z11;
    }

    /* renamed from: t */
    public boolean m139914t(String fids) throws SQLiteException, InterruptedException {
        String strSubstring = fids;
        C6335d.m22919d().m23008u().mo22909i(f132881d, "deleteUnitContactNotUserByFid = " + strSubstring);
        if (TextUtils.isEmpty(strSubstring)) {
            return true;
        }
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        if (strSubstring.endsWith(",")) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        String str = this.f132885b;
        String str2 = "unitFid not in (" + strSubstring + ") and cata != ? or cata is null";
        String[] strArr = {"8"};
        List<ContactPersonInfo> listQuery = query(!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.query(str, null, str2, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163641i, str, null, str2, strArr, null, null, null), f132883f);
        if (listQuery.size() > 0) {
            for (ContactPersonInfo contactPersonInfo : listQuery) {
                if (contactPersonInfo != null) {
                    C6335d.m22919d().m23008u().mo22911w(f132881d, contactPersonInfo.getUnitFid() + "deleteUnitContactNotUserByFid " + contactPersonInfo.getPuid());
                }
            }
            String str3 = this.f132885b;
            String str4 = "unitFid not in (" + strSubstring + ") and cata != ? or cata is null";
            String[] strArr2 = {"8"};
            if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str3, str4, strArr2);
            } else {
                sQLiteDatabaseM163641i.delete(str3, str4, strArr2);
            }
        }
        return true;
    }

    /* renamed from: v */
    public boolean m139918v(String fid, int cata) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132885b;
        String[] strArr = {cata + "", fid, ""};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(str, "cata=? and (unitFid=? or unitFid=? or unitFid is NULL)", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str, "cata=? and (unitFid=? or unitFid=? or unitFid is NULL)", strArr)) > 0;
    }

    /* renamed from: v0 */
    public boolean m139919v0(ContactPersonInfo personInfo, String type) throws Throwable {
        if (personInfo == null) {
            return false;
        }
        ContactPersonInfo contactPersonInfoM139877T = m139877T(personInfo.getUid());
        if (contactPersonInfoM139877T == null) {
            return m139904n0(personInfo, "", type);
        }
        if (!TextUtils.isEmpty(personInfo.getUnitFid())) {
            C6335d.m22919d().m23008u().mo22911w(f132881d, personInfo.getUid() + ",-----update------," + contactPersonInfoM139877T.getUnitFid() + "," + personInfo.getUnitFid());
        }
        return m139862I0(personInfo, type);
    }

    /* renamed from: w */
    public boolean m139920w(String listUids) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132885b;
        String str2 = "uid in (" + listUids + ")  and cata=?";
        String[] strArr = {"1"};
        if (C0264s.m968a(sQLiteDatabaseM163641i)) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str, str2, strArr);
            return true;
        }
        sQLiteDatabaseM163641i.delete(str, str2, strArr);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0129  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* renamed from: w0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m139921w0(String name, String imUsername, String avatarUrl) throws Throwable {
        String str;
        SQLiteDatabase sQLiteDatabaseM163641i;
        Cursor cursor;
        ContentValues contentValues;
        Cursor cursorQuery;
        boolean z11 = true;
        try {
            sQLiteDatabaseM163641i = this.f146792a.m163641i();
            try {
                try {
                    String str2 = this.f132885b;
                    String[] strArr = {imUsername};
                    if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                        cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163641i, str2, null, "uid=?", strArr, null, null, null);
                    } else {
                        try {
                            cursorQuery = sQLiteDatabaseM163641i.query(str2, null, "uid=?", strArr, null, null, null);
                        } catch (Exception unused) {
                            str = imUsername;
                            cursor = null;
                            contentValues = cursor;
                            if (cursor != null) {
                                if (cursor.getCount() > 0) {
                                    String str3 = this.f132885b;
                                    String[] strArr2 = {str};
                                    if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(str3, contentValues, "uid=?", strArr2) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, str3, contentValues, "uid=?", strArr2)) <= 0) {
                                        z11 = false;
                                    }
                                } else {
                                    contentValues.put("cata", (Integer) 8);
                                    String str4 = this.f132885b;
                                    if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(str4, null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, str4, null, contentValues)) <= 0) {
                                    }
                                }
                                cursor.close();
                                return z11;
                            }
                            return false;
                        }
                    }
                    cursor = cursorQuery;
                    try {
                        contentValues = new ContentValues();
                        str = imUsername;
                        try {
                            contentValues.put("uid", str);
                            contentValues.put("name", name);
                            contentValues.put("pic", avatarUrl);
                            if (cursor != null) {
                                if (cursor.getCount() > 0) {
                                    String str5 = this.f132885b;
                                    String[] strArr3 = {str};
                                    if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(str5, contentValues, "uid=?", strArr3) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, str5, contentValues, "uid=?", strArr3)) <= 0) {
                                        z11 = false;
                                    }
                                } else {
                                    contentValues.put("cata", (Integer) 8);
                                    String str6 = this.f132885b;
                                    if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(str6, null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, str6, null, contentValues)) <= 0) {
                                    }
                                }
                                cursor.close();
                                return z11;
                            }
                        } catch (Exception unused2) {
                            if (cursor != null) {
                            }
                            return false;
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursor != null) {
                            }
                        }
                    } catch (Exception unused3) {
                        str = imUsername;
                        contentValues = null;
                    } catch (Throwable th3) {
                        th = th3;
                        str = imUsername;
                        contentValues = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    str = imUsername;
                    cursor = null;
                    contentValues = cursor;
                    if (cursor != null) {
                        throw th;
                    }
                    if (cursor.getCount() > 0) {
                        String str7 = this.f132885b;
                        String[] strArr4 = {str};
                        if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(str7, contentValues, "uid=?", strArr4) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, str7, contentValues, "uid=?", strArr4)) <= 0) {
                            z11 = false;
                        }
                    } else {
                        contentValues.put("cata", (Integer) 8);
                        String str8 = this.f132885b;
                        if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(str8, null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, str8, null, contentValues)) <= 0) {
                        }
                    }
                    cursor.close();
                    return z11;
                }
            } catch (Exception unused4) {
                str = imUsername;
            }
        } catch (Exception unused5) {
            str = imUsername;
            sQLiteDatabaseM163641i = null;
            cursor = null;
        } catch (Throwable th5) {
            th = th5;
            str = imUsername;
            sQLiteDatabaseM163641i = null;
            cursor = null;
        }
        return false;
    }

    /* renamed from: x */
    public boolean m139922x(String puid, String unitFid) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        C6335d.m22919d().m23008u().mo22909i(f132881d, "deleteUnitPersonByUid...fid=" + unitFid + ";puid =" + puid);
        String str = this.f132885b;
        String[] strArr = {puid, unitFid};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(str, "puid=? and unitFid=?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str, "puid=? and unitFid=?", strArr)) > 0;
    }

    /* renamed from: y */
    public boolean m139924y(String uid, String unitFid) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        C6335d.m22919d().m23008u().mo22909i(f132881d, "deleteUnitPersonByUid...fid=" + unitFid + ";uid =" + uid);
        String str = this.f132885b;
        String[] strArr = {uid, unitFid};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(str, "uid=? and unitFid=?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str, "uid=? and unitFid=?", strArr)) > 0;
    }

    /* renamed from: y0 */
    public void m139925y0(ContactPersonInfo personInfo) {
        if (personInfo == null) {
            return;
        }
        ContactPersonInfo contactPersonInfoM139877T = m139877T(personInfo.getUid());
        if (contactPersonInfoM139877T == null) {
            m139915t0(personInfo, "");
            return;
        }
        if (!TextUtils.isEmpty(personInfo.getUnitFid())) {
            C6335d.m22919d().m23008u().mo22911w(f132881d, personInfo.getUid() + ",-----insertOrUpdateNoDescription update------," + contactPersonInfoM139877T.getUnitFid() + "," + personInfo.getUnitFid());
        }
        m139868L0(personInfo);
    }

    /* renamed from: z */
    public void m139926z(String cata, String uids, String unitFid) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132885b;
        String str2 = "uid in (" + uids + ") and cata =?  and  unitFid =?";
        String[] strArr = {cata, unitFid};
        int iDelete = !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(str, str2, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str, str2, strArr);
        C6335d.m22919d().m23008u().mo22909i(f132881d, "deleteUnitPersonbyUnitFid = " + unitFid + ",us=" + uids + ",delete=" + iDelete);
    }

    /* renamed from: A */
    public String m139845A(String uid) throws SQLiteException {
        Cursor cursorQuery;
        ContactPersonInfo contactPersonInfoM98629e = C24201q.m98625c().m98629e(uid);
        if (contactPersonInfoM98629e != null) {
            if (TextUtils.isEmpty(contactPersonInfoM98629e.getAlias())) {
                contactPersonInfoM98629e = null;
            } else {
                return contactPersonInfoM98629e.getAlias();
            }
        }
        if (contactPersonInfoM98629e == null) {
            SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
            String str = this.f132885b;
            String[] strArr = {uid};
            if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
                cursorQuery = sQLiteDatabaseM163640h.query(str, null, "uid=?", strArr, null, null, null);
            } else {
                cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "uid=?", strArr, null, null, null);
            }
            List<ContactPersonInfo> listQuery = query(cursorQuery, f132883f);
            if (listQuery != null) {
                contactPersonInfo = null;
                for (ContactPersonInfo contactPersonInfo : listQuery) {
                    if (!TextUtils.isEmpty(contactPersonInfo.getAlias())) {
                        C24201q.m98625c().m98633i(contactPersonInfo);
                        return contactPersonInfo.getAlias();
                    }
                }
            } else {
                contactPersonInfo = null;
            }
            if (contactPersonInfo != null) {
                C24201q.m98625c().m98633i(contactPersonInfo);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v8, types: [com.chaoxing.study.contacts.ContactPersonInfo] */
    /* renamed from: A0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m139846A0(String puid, String unitFid) throws Throwable {
        Throwable th2;
        Exception exc;
        Cursor cursor;
        Cursor cursorQuery;
        if (TextUtils.isEmpty(puid) || TextUtils.isEmpty(unitFid)) {
            return false;
        }
        Cursor cursor2 = null;
        try {
            SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
            String str = this.f132885b;
            String[] strArr = {puid, unitFid};
            if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
                cursorQuery = sQLiteDatabaseM163640h.query(str, null, "puid=? and unitFid=?", strArr, null, null, null);
            } else {
                cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "puid=? and unitFid=?", strArr, null, null, null);
            }
            try {
                ?? r14 = (ContactPersonInfo) get(cursorQuery, f132883f);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                cursor2 = r14;
            } catch (Exception e11) {
                cursor = cursorQuery;
                exc = e11;
                try {
                    exc.printStackTrace();
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (cursor2 != null) {
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    cursor2 = cursor;
                    if (cursor2 == null) {
                        cursor2.close();
                        throw th2;
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                cursor2 = cursorQuery;
                th2 = th4;
                if (cursor2 == null) {
                }
            }
        } catch (Exception e12) {
            exc = e12;
            cursor = null;
        } catch (Throwable th5) {
            th2 = th5;
        }
        if (cursor2 != null) {
            return false;
        }
        return true;
    }

    /* renamed from: B0 */
    public List<ContactPersonInfo> m139848B0(final List<String> listUid) {
        for (int size = listUid.size() - 1; size >= 0; size--) {
            String str = listUid.get(size);
            if (C24201q.m98625c().m98629e(str) == null && !C24201q.m98625c().m98635k(str)) {
                C24201q.m98625c().m98634j(str);
            } else {
                listUid.remove(size);
            }
        }
        if (listUid.isEmpty()) {
            return null;
        }
        List<ContactPersonInfo> listM139879V = m139879V(listUid);
        Iterator<ContactPersonInfo> it = listM139879V.iterator();
        while (it.hasNext()) {
            C24201q.m98625c().m98633i(it.next());
        }
        Iterator<String> it2 = listUid.iterator();
        while (it2.hasNext()) {
            C24201q.m98625c().m98636l(it2.next());
        }
        return listM139879V;
    }

    /* renamed from: C */
    public List<ContactPersonInfo> m139849C(String keyWord) {
        if (TextUtils.isEmpty(keyWord)) {
            return null;
        }
        String str = C34306j.f129810a + keyWord.replace(" ", C34306j.f129810a) + C34306j.f129810a;
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        sb2.append("name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? or ");
        arrayList.add(str);
        arrayList.add(str);
        arrayList.add(str);
        if (keyWord.length() > 3) {
            sb2.append("phone like ? or ");
            arrayList.add(str);
            sb2.append("email like ?  or ");
            arrayList.add(str);
        }
        sb2.append("alias like ?");
        arrayList.add(str);
        return m139853E(sb2.toString(), (String[]) arrayList.toArray(new String[0]));
    }

    /* renamed from: C0 */
    public void m139850C0(final List<String> listUid, final InterfaceC26057a listener, Executor exec) {
        for (int size = listUid.size() - 1; size >= 0; size--) {
            String str = listUid.get(size);
            if (C24201q.m98625c().m98629e(str) == null && !C24201q.m98625c().m98635k(str)) {
                C24201q.m98625c().m98634j(str);
            } else {
                listUid.remove(size);
            }
        }
        if (listUid.isEmpty()) {
            return;
        }
        C40496a.m164886b().mo31222a(new b(listUid)).mo31205b(new a(listener));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[SYNTHETIC] */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ContactPersonInfo m139857G(String uid) throws Throwable {
        Exception exc;
        Cursor cursor;
        Throwable th2;
        Cursor cursorQuery;
        Cursor cursor2 = null;
        if (TextUtils.isEmpty(uid)) {
            return null;
        }
        try {
            SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
            String str = this.f132885b;
            String[] strArr = {uid};
            if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
                cursorQuery = sQLiteDatabaseM163640h.query(str, null, "uid = ? and cata in (1, 16)", strArr, "uid", null, null);
            } else {
                cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "uid = ? and cata in (1, 16)", strArr, "uid", null, null);
            }
            try {
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) get(cursorQuery, f132883f);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return contactPersonInfo;
            } catch (Exception e11) {
                cursor = cursorQuery;
                exc = e11;
                try {
                    exc.printStackTrace();
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                } catch (Throwable th3) {
                    th2 = th3;
                    cursor2 = cursor;
                    if (cursor2 == null) {
                        cursor2.close();
                        throw th2;
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                th = th4;
                cursor2 = cursorQuery;
                th2 = th;
                if (cursor2 == null) {
                }
            }
        } catch (Exception e12) {
            exc = e12;
            cursor = null;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[SYNTHETIC] */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<ContactPersonInfo> m139859H(String uid) throws Throwable {
        Exception exc;
        Cursor cursor;
        Throwable th2;
        Cursor cursorQuery;
        Cursor cursor2 = null;
        if (TextUtils.isEmpty(uid)) {
            return null;
        }
        try {
            SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
            String str = this.f132885b;
            String[] strArr = {uid};
            if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
                cursorQuery = sQLiteDatabaseM163640h.query(str, null, "uid = ?", strArr, null, null, null);
            } else {
                cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "uid = ?", strArr, null, null, null);
            }
            try {
                List<ContactPersonInfo> listQuery = query(cursorQuery, f132883f);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return listQuery;
            } catch (Exception e11) {
                cursor = cursorQuery;
                exc = e11;
                try {
                    C6335d.m22919d().m23008u().mo22908e(f132881d, "getContactPersonListByUid e = ", exc);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                } catch (Throwable th3) {
                    th2 = th3;
                    cursor2 = cursor;
                    if (cursor2 == null) {
                        cursor2.close();
                        throw th2;
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                th = th4;
                cursor2 = cursorQuery;
                th2 = th;
                if (cursor2 == null) {
                }
            }
        } catch (Exception e12) {
            exc = e12;
            cursor = null;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* renamed from: H0 */
    public final void m139860H0(String description, String type) {
        if (!TextUtils.isEmpty(description) && !TextUtils.isEmpty(type) && description.contains("{")) {
            C6335d.m22919d().m23008u().mo22909i(f132881d, "upLoadLogs description = " + description + ", type = " + type);
            C34957c.m138837f().m138846j();
        }
    }

    /* renamed from: I0 */
    public boolean m139862I0(ContactPersonInfo personInfo, String type) throws InterruptedException {
        int iUpdate;
        C24201q.m98625c().m98633i(personInfo);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        ContentValues contentValuesM139895j = m139895j(personInfo, type);
        String str = this.f132885b;
        String[] strArr = {personInfo.getUid()};
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            iUpdate = sQLiteDatabaseM163641i.update(str, contentValuesM139895j, "uid=?", strArr);
        } else {
            iUpdate = NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, str, contentValuesM139895j, "uid=?", strArr);
        }
        if (iUpdate > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: K0 */
    public final void m139866K0(final UserProfile userProfile, String type) throws InterruptedException {
        List<DeptDesc> deptDesc;
        if (!TextUtils.isEmpty(userProfile.getUid()) && (deptDesc = userProfile.getDeptDesc()) != null && deptDesc.size() != 0) {
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
            try {
                for (DeptDesc deptDesc2 : deptDesc) {
                    ContentValues contentValues = new ContentValues();
                    m139860H0(deptDesc2.getDeptDesc(), type);
                    contentValues.put("description", deptDesc2.getDeptDesc());
                    String str = this.f132885b;
                    String[] strArr = {userProfile.getUid(), deptDesc2.getFid()};
                    if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
                        sQLiteDatabaseM163641i.update(str, contentValues, "uid=? and unitFid=?", strArr);
                    } else {
                        NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, str, contentValues, "uid=? and unitFid=?", strArr);
                    }
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22907e(f132881d, "updateDescriptionForUnits ex" + e11);
            }
        }
    }

    /* renamed from: L0 */
    public void m139868L0(ContactPersonInfo personInfo) throws InterruptedException {
        C24201q.m98625c().m98633i(personInfo);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        ContentValues contentValuesM139903n = m139903n(personInfo);
        String str = this.f132885b;
        String[] strArr = {personInfo.getUid()};
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            sQLiteDatabaseM163641i.update(str, contentValuesM139903n, "uid=?", strArr);
        } else {
            NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, str, contentValuesM139903n, "uid=?", strArr);
        }
    }

    /* renamed from: O */
    public ContactPersonInfo m139872O(String name) {
        Cursor cursorQuery;
        ContactPersonInfo contactPersonInfoM98630f = C24201q.m98625c().m98630f(name);
        if (contactPersonInfoM98630f == null) {
            SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
            String str = this.f132885b;
            String[] strArr = {name};
            if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
                cursorQuery = sQLiteDatabaseM163640h.query(str, null, "name=?", strArr, null, null, null);
            } else {
                cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "name=?", strArr, null, null, null);
            }
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) get(cursorQuery, f132883f);
            C24201q.m98625c().m98633i(contactPersonInfo);
            return contactPersonInfo;
        }
        return contactPersonInfoM98630f;
    }

    /* renamed from: P */
    public ContactPersonInfo m139873P(String puid) {
        Cursor cursorQuery;
        ContactPersonInfo contactPersonInfo;
        ContactPersonInfo contactPersonInfoM98631g = C24201q.m98625c().m98631g(puid);
        if (contactPersonInfoM98631g == null) {
            Cursor cursor = null;
            try {
                try {
                    SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
                    String str = this.f132885b;
                    String[] strArr = {puid};
                    if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
                        cursorQuery = sQLiteDatabaseM163640h.query(str, null, "puid=?", strArr, null, null, null);
                    } else {
                        cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "puid=?", strArr, null, null, null);
                    }
                    cursor = cursorQuery;
                    contactPersonInfo = (ContactPersonInfo) get(cursor, f132883f);
                } catch (Exception e11) {
                    e = e11;
                }
                try {
                    C24201q.m98625c().m98633i(contactPersonInfo);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return contactPersonInfo;
                } catch (Exception e12) {
                    e = e12;
                    contactPersonInfoM98631g = contactPersonInfo;
                    e.printStackTrace();
                    if (cursor != null) {
                        cursor.close();
                    }
                    return contactPersonInfoM98631g;
                }
            } finally {
            }
        } else {
            return contactPersonInfoM98631g;
        }
    }

    /* renamed from: Q */
    public ContactPersonInfo m139874Q(String uid) {
        if (TextUtils.isEmpty(uid)) {
            return null;
        }
        ContactPersonInfo contactPersonInfoM98629e = C24201q.m98625c().m98629e(uid);
        if (contactPersonInfoM98629e == null) {
            String uid2 = AccountManager.m97946E().m97969F().getUid();
            if (!TextUtils.isEmpty(uid2)) {
                if (uid.contains(uid2 + "/") && (contactPersonInfoM98629e = m139877T(uid2)) != null) {
                    return contactPersonInfoM98629e;
                }
            }
        }
        if (contactPersonInfoM98629e == null) {
            ContactPersonInfo contactPersonInfoM139877T = m139877T(uid);
            if (contactPersonInfoM139877T != null) {
                C24201q.m98625c().m98633i(contactPersonInfoM139877T);
            }
            return contactPersonInfoM139877T;
        }
        return contactPersonInfoM98629e;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[SYNTHETIC] */
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ContactPersonInfo m139875R(String uid, int cata) throws Throwable {
        Throwable th2;
        Exception exc;
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursor2 = null;
        if (TextUtils.isEmpty(uid)) {
            return null;
        }
        try {
            SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
            String str = this.f132885b;
            String[] strArr = {uid, cata + ""};
            if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
                cursorQuery = sQLiteDatabaseM163640h.query(str, null, "uid=? and cata=?", strArr, null, null, null);
            } else {
                cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "uid=? and cata=?", strArr, null, null, null);
            }
            try {
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) get(cursorQuery, f132883f);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return contactPersonInfo;
            } catch (Exception e11) {
                cursor = cursorQuery;
                exc = e11;
                try {
                    exc.printStackTrace();
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                } catch (Throwable th3) {
                    th2 = th3;
                    cursor2 = cursor;
                    if (cursor2 == null) {
                        cursor2.close();
                        throw th2;
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                cursor2 = cursorQuery;
                th2 = th4;
                if (cursor2 == null) {
                }
            }
        } catch (Exception e12) {
            exc = e12;
            cursor = null;
        } catch (Throwable th5) {
            th2 = th5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[SYNTHETIC] */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ContactPersonInfo m139876S(String uid, String unitFid, int cata) throws Throwable {
        Throwable th2;
        Exception exc;
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursor2 = null;
        if (!TextUtils.isEmpty(uid) && !TextUtils.isEmpty(unitFid)) {
            try {
                SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
                String str = this.f132885b;
                String[] strArr = {uid, unitFid, cata + ""};
                if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
                    cursorQuery = sQLiteDatabaseM163640h.query(str, null, "uid=? and unitFid=? and cata=?", strArr, null, null, null);
                } else {
                    cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "uid=? and unitFid=? and cata=?", strArr, null, null, null);
                }
                try {
                    ContactPersonInfo contactPersonInfo = (ContactPersonInfo) get(cursorQuery, f132883f);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return contactPersonInfo;
                } catch (Exception e11) {
                    cursor = cursorQuery;
                    exc = e11;
                    try {
                        C6335d.m22919d().m23008u().mo22907e(f132881d, "getPersonByUidAndUnitFid e=" + exc);
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        cursor2 = cursor;
                        if (cursor2 == null) {
                            cursor2.close();
                            throw th2;
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    cursor2 = cursorQuery;
                    th2 = th4;
                    if (cursor2 == null) {
                    }
                }
            } catch (Exception e12) {
                exc = e12;
                cursor = null;
            } catch (Throwable th5) {
                th2 = th5;
            }
        } else {
            C6335d.m22919d().m23008u().mo22911w(f132881d, "getPersonByUidAndUnitFid is empty，return");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[SYNTHETIC] */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ContactPersonInfo m139877T(String uid) throws Throwable {
        Exception exc;
        Cursor cursor;
        Throwable th2;
        Cursor cursorQuery;
        Cursor cursor2 = null;
        if (TextUtils.isEmpty(uid)) {
            return null;
        }
        try {
            SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
            String str = this.f132885b;
            String[] strArr = {uid};
            if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
                cursorQuery = sQLiteDatabaseM163640h.query(str, null, "uid=?", strArr, null, null, null);
            } else {
                cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "uid=?", strArr, null, null, null);
            }
        } catch (Exception e11) {
            exc = e11;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) get(cursorQuery, f132883f);
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return contactPersonInfo;
        } catch (Exception e12) {
            cursor = cursorQuery;
            exc = e12;
            try {
                exc.printStackTrace();
                if (cursor != null) {
                    cursor.close();
                }
                return null;
            } catch (Throwable th4) {
                th2 = th4;
                cursor2 = cursor;
                if (cursor2 == null) {
                    cursor2.close();
                    throw th2;
                }
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            cursor2 = cursorQuery;
            th2 = th;
            if (cursor2 == null) {
            }
        }
    }

    /* renamed from: Z */
    public String m139883Z(String puid) throws SQLiteException {
        Cursor cursorQuery;
        Cursor cursorQuery2;
        if (TextUtils.isEmpty(puid)) {
            return null;
        }
        ContactPersonInfo contactPersonInfoM98784I = C24207u.m98746M(C6759c.m24570a()).m98784I(puid);
        if (contactPersonInfoM98784I != null) {
            if (TextUtils.isEmpty(contactPersonInfoM98784I.getAlias())) {
                contactPersonInfoM98784I = null;
            } else {
                return contactPersonInfoM98784I.getAlias();
            }
        }
        if (contactPersonInfoM98784I == null) {
            SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
            String[] strArr = {puid};
            if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
                cursorQuery = sQLiteDatabaseM163640h.query(C35197k.f132979d, null, "puid=?", strArr, null, null, null);
            } else {
                cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C35197k.f132979d, null, "puid=?", strArr, null, null, null);
            }
            List<ContactPersonInfo> listQuery = query(cursorQuery, f132883f);
            if (listQuery != null) {
                contactPersonInfo = null;
                for (ContactPersonInfo contactPersonInfo : listQuery) {
                    if (!TextUtils.isEmpty(contactPersonInfo.getAlias())) {
                        C24201q.m98625c().m98633i(contactPersonInfo);
                        return contactPersonInfo.getAlias();
                    }
                }
                contactPersonInfo = contactPersonInfo;
            } else {
                contactPersonInfo = null;
            }
            String str = this.f132885b;
            String[] strArr2 = {puid};
            if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
                cursorQuery2 = sQLiteDatabaseM163640h.query(str, null, "puid=?", strArr2, null, null, null);
            } else {
                cursorQuery2 = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "puid=?", strArr2, null, null, null);
            }
            List<ContactPersonInfo> listQuery2 = query(cursorQuery2, f132883f);
            if (listQuery2 != null) {
                for (ContactPersonInfo contactPersonInfo2 : listQuery2) {
                    if (!TextUtils.isEmpty(contactPersonInfo2.getAlias())) {
                        C24201q.m98625c().m98633i(contactPersonInfo2);
                        return contactPersonInfo2.getAlias();
                    }
                }
            }
            if (contactPersonInfo2 != null) {
                C24201q.m98625c().m98633i(contactPersonInfo2);
            }
        }
        return null;
    }

    /* renamed from: a0 */
    public List<ContactPersonInfo> m139884a0(String keyWord, String deptListUid, boolean isUnitContact, String unitFid) {
        if (!TextUtils.isEmpty(keyWord) && !TextUtils.isEmpty(deptListUid)) {
            String str = C34306j.f129810a + keyWord.replace(" ", C34306j.f129810a) + C34306j.f129810a;
            StringBuilder sb2 = new StringBuilder();
            if (!TextUtils.isEmpty(deptListUid)) {
                sb2.append(" uid in (" + deptListUid + ") and (");
            }
            ArrayList arrayList = new ArrayList();
            if (isUnitContact) {
                sb2.append("(cata =1 or cata =16) and ");
                if (!TextUtils.isEmpty(unitFid)) {
                    sb2.append("unitFid =? and ");
                    arrayList.add(unitFid);
                }
            } else {
                sb2.append("(cata =2 or cata =4 or cata =17) and ");
            }
            sb2.append("name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? or ");
            arrayList.add(str);
            arrayList.add(str);
            arrayList.add(str);
            if (keyWord.length() > 3) {
                sb2.append("phone like ? or ");
                arrayList.add(str);
                sb2.append("email like ?  or ");
                arrayList.add(str);
            }
            sb2.append("alias like ?");
            if (!TextUtils.isEmpty(deptListUid)) {
                sb2.append(")");
            }
            arrayList.add(str);
            return m139861I(sb2.toString(), (String[]) arrayList.toArray(new String[0]));
        }
        return null;
    }

    /* renamed from: b0 */
    public List<ContactPersonInfo> m139885b0(String keyWord, String fids) {
        if (TextUtils.isEmpty(keyWord)) {
            return new ArrayList();
        }
        String str = C34306j.f129810a + keyWord.replace(" ", C34306j.f129810a) + C34306j.f129810a;
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        sb2.append(" (cata =1 or cata =16) and unitFid in(" + fids + ") and (");
        sb2.append("name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? or ");
        arrayList.add(str);
        arrayList.add(str);
        arrayList.add(str);
        if (keyWord.length() > 3) {
            sb2.append("phone like ? or ");
            arrayList.add(str);
            sb2.append("email like ?  or ");
            arrayList.add(str);
        }
        sb2.append("alias like ?)");
        arrayList.add(str);
        return m139851D(sb2.toString(), (String[]) arrayList.toArray(new String[0]));
    }

    /* renamed from: c0 */
    public List<ContactPersonInfo> m139886c0(String keyWord) {
        if (TextUtils.isEmpty(keyWord)) {
            return null;
        }
        String str = C34306j.f129810a + keyWord.replace(" ", C34306j.f129810a) + C34306j.f129810a;
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        sb2.append("cata<8 and (name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? or ");
        arrayList.add(str);
        arrayList.add(str);
        arrayList.add(str);
        if (keyWord.length() > 3) {
            sb2.append("phone like ? or ");
            arrayList.add(str);
            sb2.append("email like ?  or ");
            arrayList.add(str);
        }
        sb2.append("alias like ?)");
        arrayList.add(str);
        return m139851D(sb2.toString(), (String[]) arrayList.toArray(new String[0]));
    }

    /* renamed from: d0 */
    public List<ContactPersonInfo> m139887d0(String keyWord, boolean isUnitContact) {
        if (TextUtils.isEmpty(keyWord)) {
            return null;
        }
        String str = C34306j.f129810a + keyWord.replace(" ", C34306j.f129810a) + C34306j.f129810a;
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        if (isUnitContact) {
            sb2.append("(cata =1 or cata =16) and (");
        } else {
            sb2.append("(cata =2 or cata =4 or cata=17) and (");
        }
        sb2.append("name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? or ");
        arrayList.add(str);
        arrayList.add(str);
        arrayList.add(str);
        if (keyWord.length() > 3) {
            sb2.append("phone like ? or ");
            arrayList.add(str);
            sb2.append("email like ?  or ");
            arrayList.add(str);
        }
        sb2.append("alias like ?)");
        arrayList.add(str);
        return m139851D(sb2.toString(), (String[]) arrayList.toArray(new String[0]));
    }

    /* renamed from: e0 */
    public List<ContactPersonInfo> m139888e0(String keyWord, boolean isUnitContact, int type, String deptID) {
        if (TextUtils.isEmpty(keyWord)) {
            return null;
        }
        String str = C34306j.f129810a + keyWord.replace(" ", C34306j.f129810a) + C34306j.f129810a;
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        if (isUnitContact) {
            if (type == 1) {
                sb2.append("(cata =1 or cata =16) and unitFid=" + deptID + " and (");
            } else {
                sb2.append("(cata =1 or cata =16) and dept_id=" + deptID + " and (");
            }
        } else {
            sb2.append("(cata =2 or cata =4 or cata =17) and dept_id=" + deptID + " and (");
        }
        sb2.append("name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? or ");
        arrayList.add(str);
        arrayList.add(str);
        arrayList.add(str);
        if (keyWord.length() > 3) {
            sb2.append("phone like ? or ");
            arrayList.add(str);
            sb2.append("email like ?  or ");
            arrayList.add(str);
        }
        sb2.append("alias like ?)");
        arrayList.add(str);
        return m139851D(sb2.toString(), (String[]) arrayList.toArray(new String[0]));
    }

    /* renamed from: f0 */
    public List<ContactPersonInfo> m139889f0(String keyWord, boolean isUnitContact, int type, String deptID, String listUid) {
        if (!TextUtils.isEmpty(keyWord) && !TextUtils.isEmpty(listUid)) {
            String str = C34306j.f129810a + keyWord.replace(" ", C34306j.f129810a) + C34306j.f129810a;
            StringBuilder sb2 = new StringBuilder();
            if (!TextUtils.isEmpty(listUid)) {
                sb2.append(" uid in (" + listUid + ") and ");
            }
            ArrayList arrayList = new ArrayList();
            if (isUnitContact) {
                if (type == 1) {
                    sb2.append("(cata =1 or cata =16) and unitFid=" + deptID + " and (");
                } else {
                    sb2.append("(cata =1 or cata =16) and dept_id=" + deptID + " and (");
                }
            } else {
                sb2.append("(cata =2 or cata =4 or cata =17) and dept_id=" + deptID + " and (");
            }
            sb2.append("name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? or ");
            arrayList.add(str);
            arrayList.add(str);
            arrayList.add(str);
            if (keyWord.length() > 3) {
                sb2.append("phone like ? or ");
                arrayList.add(str);
                sb2.append("email like ?  or ");
                arrayList.add(str);
            }
            sb2.append("alias like ?)");
            arrayList.add(str);
            return m139851D(sb2.toString(), (String[]) arrayList.toArray(new String[0]));
        }
        return null;
    }

    /* renamed from: g0 */
    public List<ContactPersonInfo> m139891g0(String keyWord) {
        Cursor cursorRawQuery;
        if (TextUtils.isEmpty(keyWord)) {
            return null;
        }
        String str = C34306j.f129810a + keyWord.replace(" ", C34306j.f129810a) + C34306j.f129810a;
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        sb2.append("(");
        sb2.append("name like ? or simplepinyin like ? or replace(fullpinyin,' ','') like ? or ");
        arrayList.add(str);
        arrayList.add(str);
        arrayList.add(str);
        if (keyWord.length() > 3) {
            sb2.append("phone like ? or ");
            arrayList.add(str);
            sb2.append("email like ?  or ");
            arrayList.add(str);
        }
        sb2.append("alias like ?");
        sb2.append(") and  (");
        sb2.append("cata");
        sb2.append("=1 or ");
        sb2.append("cata");
        sb2.append("=16 or ");
        sb2.append("cata");
        sb2.append("=17 or ");
        sb2.append("cata");
        sb2.append("=2)");
        arrayList.add(str);
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str2 = "select min(cata) as cata,* from " + this.f132885b + " where " + sb2.toString() + " group by uid order by cata";
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorRawQuery = sQLiteDatabaseM163640h.rawQuery(str2, strArr);
        } else {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str2, strArr);
        }
        return query(cursorRawQuery, f132884g);
    }

    /* renamed from: h0 */
    public List<ContactPersonInfo> m139892h0(String keyWord) {
        Cursor cursorRawQuery;
        if (TextUtils.isEmpty(keyWord)) {
            return null;
        }
        String str = C34306j.f129810a + keyWord.replace(" ", C34306j.f129810a) + C34306j.f129810a;
        C6335d.m22919d().mo22935D("kw = " + str);
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        sb2.append("(");
        sb2.append("simplepinyin like ? or replace(name,' ','') like ? or replace(fullpinyin,' ','') like ? or ");
        arrayList.add(str);
        arrayList.add(str);
        arrayList.add(str);
        if (keyWord.length() > 3) {
            sb2.append("phone like ? or ");
            arrayList.add(str);
            sb2.append("email like ?  or ");
            arrayList.add(str);
        }
        sb2.append("alias like ?");
        sb2.append(") and  (");
        sb2.append("cata");
        sb2.append("=1 or ");
        sb2.append("cata");
        sb2.append("=16 or ");
        sb2.append("cata");
        sb2.append("=17 or ");
        sb2.append("cata");
        sb2.append("=2)");
        arrayList.add(str);
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        StringBuilder sb3 = new StringBuilder();
        sb3.append("select * from ");
        sb3.append(this.f132885b);
        sb3.append(" where ");
        sb3.append(sb2.toString());
        sb3.append(" order by fullpinyin , name");
        String string = sb3.toString();
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorRawQuery = sQLiteDatabaseM163640h.rawQuery(string, strArr);
        } else {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, string, strArr);
        }
        C6335d.m22919d().mo22952m("sql = " + sb3.toString());
        return query(cursorRawQuery, f132884g);
    }

    /* renamed from: i0 */
    public List<ContactPersonInfo> m139894i0(String keyWord) {
        Cursor cursorRawQuery;
        if (TextUtils.isEmpty(keyWord)) {
            return null;
        }
        String str = C34306j.f129810a + keyWord.replace(" ", C34306j.f129810a) + C34306j.f129810a;
        String strReplace = keyWord.replace(" ", C34306j.f129810a);
        C6335d.m22919d().mo22935D("kw = " + str + " kwFullMatch = " + strReplace);
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        sb2.append("(");
        sb2.append("simplepinyin = ? or replace(name,' ','') = ? or replace(fullpinyin,' ','') = ? or ");
        arrayList.add(strReplace);
        arrayList.add(strReplace);
        arrayList.add(strReplace);
        if (keyWord.length() > 3) {
            sb2.append("phone like ? or ");
            arrayList.add(str);
            sb2.append("email like ?  or ");
            arrayList.add(str);
        }
        sb2.append("alias like ?");
        sb2.append(") and  (");
        sb2.append("cata");
        sb2.append("=1 or ");
        sb2.append("cata");
        sb2.append("=16 or ");
        sb2.append("cata");
        sb2.append("=17 or ");
        sb2.append("cata");
        sb2.append("=2)");
        arrayList.add(str);
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        StringBuilder sb3 = new StringBuilder();
        sb3.append("select * from ");
        sb3.append(this.f132885b);
        sb3.append(" where ");
        sb3.append(sb2.toString());
        sb3.append(" order by fullpinyin , name");
        String string = sb3.toString();
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorRawQuery = sQLiteDatabaseM163640h.rawQuery(string, strArr);
        } else {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, string, strArr);
        }
        C6335d.m22919d().mo22952m("sql = " + sb3.toString());
        return query(cursorRawQuery, f132884g);
    }

    /* renamed from: j0 */
    public List<ContactPersonInfo> m139896j0(String keyWord) {
        Cursor cursorRawQuery;
        if (TextUtils.isEmpty(keyWord)) {
            return null;
        }
        String str = C34306j.f129810a + keyWord.replace(" ", C34306j.f129810a) + C34306j.f129810a;
        C6335d.m22919d().mo22935D("kw = " + str);
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        sb2.append("(");
        sb2.append("simplepinyin like ? or replace(name,' ','') like ? or replace(fullpinyin,' ','') like ? or ");
        arrayList.add(str);
        arrayList.add(str);
        arrayList.add(str);
        if (keyWord.length() > 3) {
            sb2.append("phone like ? or ");
            arrayList.add(str);
            sb2.append("email like ?  or ");
            arrayList.add(str);
        }
        sb2.append("alias like ?");
        sb2.append(") and  (");
        sb2.append("cata");
        sb2.append("=16 or ");
        sb2.append("cata");
        sb2.append("=17 or ");
        sb2.append("cata");
        sb2.append("=2)");
        arrayList.add(str);
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        StringBuilder sb3 = new StringBuilder();
        sb3.append("select * from ");
        sb3.append(this.f132885b);
        sb3.append(" where ");
        sb3.append(sb2.toString());
        sb3.append(" order by fullpinyin , name");
        String string = sb3.toString();
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorRawQuery = sQLiteDatabaseM163640h.rawQuery(string, strArr);
        } else {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, string, strArr);
        }
        C6335d.m22919d().mo22952m("sql = " + sb3.toString());
        return query(cursorRawQuery, f132884g);
    }

    /* renamed from: l */
    public final ContentValues m139899l(ContactPersonInfo personInfoInfo, String unitFid, String type) {
        return m139897k(personInfoInfo, unitFid, personInfoInfo.getCata(), type);
    }

    /* renamed from: l0 */
    public List<ContactPersonInfo> m139900l0(String deptid) {
        Cursor cursorRawQuery;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = "select *  from " + this.f132885b + " where uid in (select uid from  " + C35198l.f133002d + "_" + puid + " where deptid = ?) group by uid";
        String[] strArr = {deptid};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorRawQuery = sQLiteDatabaseM163640h.rawQuery(str, strArr);
        } else {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, strArr);
        }
        return query(cursorRawQuery, f132883f);
    }

    /* renamed from: m0 */
    public List<ContactPersonInfo> m139902m0(String deptid, int cata, String unitfid) {
        Cursor cursorRawQuery;
        String strValueOf = String.valueOf(cata);
        String puid = AccountManager.m97946E().m97969F().getPuid();
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = "select *  from " + this.f132885b + " where uid in (select uid from  " + C35198l.f133002d + "_" + puid + " where deptid = ?) and cata = ? and unitFid = ?  group by uid";
        String[] strArr = {deptid, strValueOf, unitfid};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorRawQuery = sQLiteDatabaseM163640h.rawQuery(str, strArr);
        } else {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, strArr);
        }
        return query(cursorRawQuery, f132883f);
    }

    /* renamed from: n0 */
    public boolean m139904n0(ContactPersonInfo personInfo, String unitFid, String type) throws InterruptedException {
        long jInsert;
        boolean z11;
        C24201q.m98625c().m98633i(personInfo);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        ContentValues contentValuesM139899l = m139899l(personInfo, unitFid, type);
        String str = this.f132885b;
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            jInsert = sQLiteDatabaseM163641i.insert(str, null, contentValuesM139899l);
        } else {
            jInsert = NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, str, null, contentValuesM139899l);
        }
        if (jInsert > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            C24201q.m98625c().m98633i(personInfo);
        }
        return z11;
    }

    /* renamed from: o */
    public boolean m139905o() throws IllegalAccessException, InterruptedException, IllegalArgumentException, InvocationTargetException {
        C6335d.m22919d().m23008u().mo22909i(f132881d, "deleteAllContactPerson...");
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132885b;
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            sQLiteDatabaseM163641i.delete(str, null, null);
        } else {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str, null, null);
        }
        C22775j0.m91372k(this.f146792a.m163639f(), C24207u.f91215e);
        return true;
    }

    /* renamed from: r */
    public boolean m139910r(String puid, String deptID) throws InterruptedException {
        int iDelete;
        C6335d.m22919d().m23008u().mo22911w(f132881d, deptID + " deleteTeamOwnPerson " + puid);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132885b;
        String[] strArr = {puid, deptID};
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            iDelete = sQLiteDatabaseM163641i.delete(str, "puid=? and dept_id=? and cata=17", strArr);
        } else {
            iDelete = NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str, "puid=? and dept_id=? and cata=17", strArr);
        }
        if (iDelete > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: s */
    public boolean m139912s(String uid, String unitFid) throws InterruptedException {
        int iDelete;
        if (AccountManager.m97946E().m98012c0()) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132885b;
        String[] strArr = {uid, unitFid};
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            iDelete = sQLiteDatabaseM163641i.delete(str, "uid=? and unitFid=?", strArr);
        } else {
            iDelete = NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str, "uid=? and unitFid=?", strArr);
        }
        if (iDelete <= 0) {
            return false;
        }
        return true;
    }

    /* renamed from: t0 */
    public void m139915t0(ContactPersonInfo personInfo, String unitFid) throws InterruptedException {
        long jInsert;
        C24201q.m98625c().m98633i(personInfo);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        ContentValues contentValuesM139901m = m139901m(personInfo, unitFid, personInfo.getCata());
        String str = this.f132885b;
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            jInsert = sQLiteDatabaseM163641i.insert(str, null, contentValuesM139901m);
        } else {
            jInsert = NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, str, null, contentValuesM139901m);
        }
        if (jInsert > 0) {
            C24201q.m98625c().m98633i(personInfo);
        }
    }

    /* renamed from: u */
    public boolean m139916u() throws InterruptedException {
        C6335d.m22919d().m23008u().mo22909i(f132881d, "deleteUnitContactPerson...");
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132885b;
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            sQLiteDatabaseM163641i.delete(str, "cata =1", null);
            return true;
        }
        NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str, "cata =1", null);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b5 A[Catch: Exception -> 0x0087, TryCatch #0 {Exception -> 0x0087, blocks: (B:11:0x003d, B:13:0x0043, B:15:0x0072, B:17:0x0078, B:19:0x0082, B:22:0x008b, B:24:0x00a6, B:25:0x00ab, B:38:0x00d5, B:40:0x00ec, B:42:0x00f5, B:41:0x00f1, B:44:0x0114, B:29:0x00b5, B:31:0x00c2, B:32:0x00c7), top: B:48:0x003d }] */
    /* renamed from: u0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m139917u0(UserProfile userProfile, String type) throws InterruptedException {
        Cursor cursorQuery;
        boolean z11;
        int iUpdate;
        Cursor cursorQuery2;
        long jInsert;
        if (TextUtils.isEmpty(userProfile.getUid())) {
            return false;
        }
        m139866K0(userProfile, type);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132885b;
        String[] strArr = {userProfile.getUid()};
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            cursorQuery = sQLiteDatabaseM163641i.query(str, null, "uid=?", strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163641i, str, null, "uid=?", strArr, null, null, null);
        }
        boolean z12 = true;
        int i11 = 8;
        if (cursorQuery != null) {
            try {
                if (cursorQuery.getCount() > 0) {
                    C6335d.m22919d().m23008u().mo22909i(f132881d, "iandU count=" + cursorQuery.getCount() + ",uid=" + userProfile.getUid());
                    loop0: while (true) {
                        z11 = false;
                        while (cursorQuery.moveToNext()) {
                            int columnIndex = cursorQuery.getColumnIndex("cata");
                            if (columnIndex != -1) {
                                i11 = cursorQuery.getInt(columnIndex);
                            }
                            ContentValues contentValuesM139893i = m139893i(userProfile, i11);
                            String str2 = this.f132885b;
                            String[] strArr2 = {userProfile.getUid(), Integer.toString(i11)};
                            if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
                                iUpdate = sQLiteDatabaseM163641i.update(str2, contentValuesM139893i, "uid=? and cata=?", strArr2);
                            } else {
                                iUpdate = NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, str2, contentValuesM139893i, "uid=? and cata=?", strArr2);
                            }
                            if (iUpdate > 0) {
                                z11 = true;
                            }
                        }
                    }
                    z12 = z11;
                } else {
                    ContentValues contentValuesM139893i2 = m139893i(userProfile, 8);
                    String str3 = this.f132885b;
                    if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
                        jInsert = sQLiteDatabaseM163641i.insert(str3, null, contentValuesM139893i2);
                    } else {
                        jInsert = NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, str3, null, contentValuesM139893i2);
                    }
                    if (jInsert <= 0) {
                        z12 = false;
                    }
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(f132881d, "insertOrUpdate = e ", e11);
                return false;
            }
        }
        if (z12) {
            String str4 = this.f132885b;
            String[] strArr3 = {userProfile.getUid()};
            if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
                cursorQuery2 = sQLiteDatabaseM163641i.query(str4, null, "uid=?", strArr3, null, null, null);
            } else {
                cursorQuery2 = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163641i, str4, null, "uid=?", strArr3, null, null, null);
            }
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) get(cursorQuery2, f132883f);
            C24201q.m98625c().m98633i(contactPersonInfo);
            EventBus.getDefault().post(new C37263h(contactPersonInfo));
            cursorQuery2.close();
            return z12;
        }
        C6335d.m22919d().m23008u().mo22907e(f132881d, "insertOrUpdate = false ,uid=" + userProfile.getUid());
        return z12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v8, types: [com.chaoxing.study.contacts.ContactPersonInfo] */
    /* renamed from: z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m139927z0(String uid, String unitFid) throws Throwable {
        Throwable th2;
        Exception exc;
        Cursor cursor;
        Cursor cursorQuery;
        if (TextUtils.isEmpty(uid) || TextUtils.isEmpty(unitFid)) {
            return false;
        }
        Cursor cursor2 = null;
        try {
            SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
            String str = this.f132885b;
            String[] strArr = {uid, unitFid};
            if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
                cursorQuery = sQLiteDatabaseM163640h.query(str, null, "uid=? and unitFid=?", strArr, null, null, null);
            } else {
                cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "uid=? and unitFid=?", strArr, null, null, null);
            }
            try {
                ?? r14 = (ContactPersonInfo) get(cursorQuery, f132883f);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                cursor2 = r14;
            } catch (Exception e11) {
                cursor = cursorQuery;
                exc = e11;
                try {
                    exc.printStackTrace();
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (cursor2 != null) {
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    cursor2 = cursor;
                    if (cursor2 == null) {
                        cursor2.close();
                        throw th2;
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                cursor2 = cursorQuery;
                th2 = th4;
                if (cursor2 == null) {
                }
            }
        } catch (Exception e12) {
            exc = e12;
            cursor = null;
        } catch (Throwable th5) {
            th2 = th5;
        }
        if (cursor2 != null) {
            return false;
        }
        return true;
    }

    public C35189c(Context context, String puid) throws Throwable {
        super(context);
        this.f132885b = "";
        this.f132886c = "";
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        this.f132885b = "ContactPersonInfo_" + puid;
        this.f132886c = puid;
        C6335d.m22919d().mo22909i(C35189c.class.getSimpleName(), "SqliteContactPersonInfoDao = " + this.f132885b);
        if (C6761a.m24584m(sQLiteDatabaseM163641i, this.f132885b)) {
            C6761a.m24574c(sQLiteDatabaseM163641i, new C35195i(), this.f132885b);
        } else {
            C6761a.m24577f(sQLiteDatabaseM163641i, new C35195i(), this.f132885b);
        }
        m139907p();
        try {
            String strM139844q = m139844q();
            if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163641i, strM139844q);
            } else {
                sQLiteDatabaseM163641i.execSQL(strM139844q);
            }
            String strM139858G0 = m139858G0();
            if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163641i, strM139858G0);
            } else {
                sQLiteDatabaseM163641i.execSQL(strM139858G0);
            }
            String strM139856F0 = m139856F0();
            if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163641i, strM139856F0);
            } else {
                sQLiteDatabaseM163641i.execSQL(strM139856F0);
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f132881d, "SqliteContactPersonInfoDao", e11);
        }
    }
}
