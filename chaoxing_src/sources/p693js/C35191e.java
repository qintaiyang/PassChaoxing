package p693js;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.study.contacts.C24201q;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;
import tg.C40295n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: js.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C35191e extends C40295n {

    /* renamed from: b */
    public static final String f132893b = "SqlitePersonInGroupDao";

    /* renamed from: c */
    public static C35191e f132894c;

    /* renamed from: d */
    public static final InterfaceC6764d<ContactPersonInfo> f132895d = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: js.e$a */
    public class a extends AbstractC6762b<ContactPersonInfo> {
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
            contactPersonInfo.setGid(m24590e(cursor, C35197k.f132975C));
            contactPersonInfo.setEachother(m24590e(cursor, C35197k.f132976D));
            return contactPersonInfo;
        }
    }

    /* renamed from: k */
    public synchronized boolean m139947k(boolean onlyAttention) {
        try {
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
            if (onlyAttention) {
                if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C35197k.f132979d, "gid=0", null);
                } else {
                    sQLiteDatabaseM163641i.delete(C35197k.f132979d, "gid=0", null);
                }
            } else if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C35197k.f132979d, "gid!=0", null);
            } else {
                sQLiteDatabaseM163641i.delete(C35197k.f132979d, "gid!=0", null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return true;
    }

    /* renamed from: q */
    public synchronized boolean m139952q(List<ContactPersonInfo> list_personInfo) {
        if (list_personInfo != null) {
            try {
                if (!list_personInfo.isEmpty()) {
                    SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
                    sQLiteDatabaseM163641i.beginTransaction();
                    for (ContactPersonInfo contactPersonInfo : list_personInfo) {
                        if (contactPersonInfo != null && !TextUtils.isEmpty(contactPersonInfo.getUid())) {
                            NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C35197k.f132979d, null, m139943g(contactPersonInfo));
                        }
                    }
                    sQLiteDatabaseM163641i.setTransactionSuccessful();
                    sQLiteDatabaseM163641i.endTransaction();
                    return true;
                }
            } finally {
            }
        }
        return false;
    }

    /* renamed from: u */
    public boolean m139956u(List<ContactPersonInfo> list_personInfo) {
        m139947k(true);
        return m139952q(list_personInfo);
    }

    /* renamed from: v */
    public boolean m139957v(List<ContactPersonInfo> list_personInfo) {
        m139947k(false);
        return m139952q(list_personInfo);
    }

    /* renamed from: m */
    public static synchronized C35191e m139942m(Context context) {
        try {
            if (f132894c == null) {
                f132894c = new C35191e(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f132894c;
    }

    /* renamed from: g */
    public final ContentValues m139943g(ContactPersonInfo personInfoInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(personInfoInfo.getId()));
        contentValues.put("uid", personInfoInfo.getUid());
        contentValues.put("puid", personInfoInfo.getPuid());
        contentValues.put("fid", personInfoInfo.getFid());
        contentValues.put("dxfid", personInfoInfo.getDxfid());
        contentValues.put("ppfid", personInfoInfo.getPpfid());
        contentValues.put("name", personInfoInfo.getName());
        contentValues.put("nick", personInfoInfo.getNick());
        contentValues.put("cata", Integer.valueOf(personInfoInfo.getCata()));
        contentValues.put("phone", personInfoInfo.getPhone());
        contentValues.put("email", personInfoInfo.getEmail());
        contentValues.put("fullpinyin", personInfoInfo.getFullpinyin());
        contentValues.put("simplepinyin", personInfoInfo.getSimplepinyin());
        contentValues.put("dept", personInfoInfo.getDept());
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
        contentValues.put(C35197k.f132975C, Integer.valueOf(personInfoInfo.getGid()));
        contentValues.put(C35197k.f132976D, Integer.valueOf(personInfoInfo.getEachother()));
        return contentValues;
    }

    /* renamed from: h */
    public boolean m139944h(ContactPersonInfo personInfo) {
        if (personInfo == null) {
            return false;
        }
        return m139945i(personInfo.getUid(), personInfo.getPuid(), personInfo.getGid() + "");
    }

    /* renamed from: i */
    public boolean m139945i(String uid, String puid, String gid) throws InterruptedException {
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(puid)) {
            sb2.append("puid");
            sb2.append("=? and ");
            arrayList.add(puid);
        }
        if (!TextUtils.isEmpty(uid)) {
            sb2.append("uid");
            sb2.append("=? and ");
            arrayList.add(uid);
        }
        sb2.append(C35197k.f132975C);
        sb2.append("=? ");
        arrayList.add(gid);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String string = sb2.toString();
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C35197k.f132979d, string, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C35197k.f132979d, string, strArr)) > 0;
    }

    /* renamed from: j */
    public boolean m139946j() throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        if (C0264s.m968a(sQLiteDatabaseM163641i)) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C35197k.f132979d, null, null);
            return true;
        }
        sQLiteDatabaseM163641i.delete(C35197k.f132979d, null, null);
        return true;
    }

    /* renamed from: l */
    public List<ContactPersonInfo> m139948l(boolean onlyAttention) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        return query(onlyAttention ? !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C35197k.f132979d, null, "gid = 0 ", null, null, null, "fullpinyin , name") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C35197k.f132979d, null, "gid = 0 ", null, null, null, "fullpinyin , name") : !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C35197k.f132979d, null, "gid != 0 ", null, null, null, "fullpinyin , name") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C35197k.f132979d, null, "gid != 0 ", null, null, null, "fullpinyin , name"), f132895d);
    }

    /* renamed from: o */
    public ContactPersonInfo m139950o(String uid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String[] strArr = {uid};
        return (ContactPersonInfo) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C35197k.f132979d, null, "uid=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C35197k.f132979d, null, "uid=?", strArr, null, null, null), f132895d);
    }

    /* renamed from: r */
    public boolean m139953r(ContactPersonInfo personInfo) {
        if (personInfo == null) {
            return false;
        }
        return m139954s(personInfo);
    }

    public C35191e(Context context) {
        super(context);
    }

    /* renamed from: n */
    public ContactPersonInfo m139949n(String uid, int gid) {
        Cursor cursorQuery;
        ContactPersonInfo contactPersonInfoM98629e = C24201q.m98625c().m98629e(uid);
        if (contactPersonInfoM98629e == null) {
            SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
            String[] strArr = {uid, gid + ""};
            if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
                cursorQuery = sQLiteDatabaseM163640h.query(C35197k.f132979d, null, "uid=? and gid=?", strArr, null, null, null);
            } else {
                cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C35197k.f132979d, null, "uid=? and gid=?", strArr, null, null, null);
            }
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) get(cursorQuery, f132895d);
            C24201q.m98625c().m98633i(contactPersonInfo);
            return contactPersonInfo;
        }
        return contactPersonInfoM98629e;
    }

    /* renamed from: p */
    public boolean m139951p(ContactPersonInfo personInfo) throws InterruptedException {
        long jInsert;
        C24201q.m98625c().m98633i(personInfo);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        ContentValues contentValuesM139943g = m139943g(personInfo);
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            jInsert = sQLiteDatabaseM163641i.insert(C35197k.f132979d, null, contentValuesM139943g);
        } else {
            jInsert = NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C35197k.f132979d, null, contentValuesM139943g);
        }
        if (jInsert > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: s */
    public boolean m139954s(ContactPersonInfo personInfo) throws InterruptedException {
        long jReplace;
        C24201q.m98625c().m98633i(personInfo);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        ContentValues contentValuesM139943g = m139943g(personInfo);
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            jReplace = sQLiteDatabaseM163641i.replace(C35197k.f132979d, null, contentValuesM139943g);
        } else {
            jReplace = NBSSQLiteInstrumentation.replace(sQLiteDatabaseM163641i, C35197k.f132979d, null, contentValuesM139943g);
        }
        if (jReplace > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: t */
    public boolean m139955t(ContactPersonInfo personInfo) throws InterruptedException {
        int iUpdate;
        C24201q.m98625c().m98633i(personInfo);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        ContentValues contentValuesM139943g = m139943g(personInfo);
        String[] strArr = {personInfo.getUid()};
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            iUpdate = sQLiteDatabaseM163641i.update(C35197k.f132979d, contentValuesM139943g, "uid=?", strArr);
        } else {
            iUpdate = NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C35197k.f132979d, contentValuesM139943g, "uid=?", strArr);
        }
        if (iUpdate > 0) {
            return true;
        }
        return false;
    }
}
