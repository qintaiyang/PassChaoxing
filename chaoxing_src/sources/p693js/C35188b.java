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
import com.chaoxing.study.contacts.MultipleUnitsInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.Iterator;
import java.util.List;
import tg.C40295n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: js.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C35188b extends C40295n {

    /* renamed from: d */
    public static final String f132876d = "SqliteContactMultipUnitsDao";

    /* renamed from: e */
    public static C35188b f132877e;

    /* renamed from: f */
    public static final InterfaceC6764d<MultipleUnitsInfo> f132878f = new a();

    /* renamed from: b */
    public String f132879b;

    /* renamed from: c */
    public String f132880c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: js.b$a */
    public class a extends AbstractC6762b<MultipleUnitsInfo> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public MultipleUnitsInfo mo4261a(Cursor cursor) throws SQLiteException {
            MultipleUnitsInfo multipleUnitsInfo = new MultipleUnitsInfo();
            multipleUnitsInfo.setName(m24593h(cursor, "name"));
            multipleUnitsInfo.setFid(m24593h(cursor, "fid"));
            multipleUnitsInfo.setIsOpenUnit(m24593h(cursor, C35194h.f132928g));
            return multipleUnitsInfo;
        }
    }

    public C35188b(Context context) {
        super(context);
        this.f132879b = "";
        this.f132880c = "";
    }

    /* renamed from: g */
    public static void m139831g() {
        f132877e = null;
    }

    /* renamed from: m */
    public boolean m139837m(MultipleUnitsInfo personInfo) throws InterruptedException {
        if (personInfo == null) {
            return false;
        }
        C6335d.m22919d().m23008u().mo22909i(f132876d, "insert..." + personInfo.getFid() + " ; " + personInfo.getName());
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        ContentValues contentValuesM139833h = m139833h(personInfo);
        String str = this.f132879b;
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(str, null, contentValuesM139833h) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, str, null, contentValuesM139833h)) > 0;
    }

    /* renamed from: p */
    public boolean m139840p(MultipleUnitsInfo personGroup) throws InterruptedException {
        if (personGroup == null) {
            return true;
        }
        C6335d.m22919d().m23008u().mo22909i(f132876d, "update..." + personGroup.getFid() + " ; " + personGroup.getName());
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        ContentValues contentValuesM139833h = m139833h(personGroup);
        String str = this.f132879b;
        String[] strArr = {personGroup.getFid() + ""};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(str, contentValuesM139833h, "fid=?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, str, contentValuesM139833h, "fid=?", strArr)) > 0;
    }

    /* renamed from: k */
    public static synchronized C35188b m139832k(Context context) {
        try {
            String puid = AccountManager.m97946E().m97969F().getPuid();
            C35188b c35188b = f132877e;
            if (c35188b == null || !TextUtils.equals(c35188b.f132880c, puid)) {
                f132877e = new C35188b(context.getApplicationContext(), puid);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f132877e;
    }

    /* renamed from: h */
    public final ContentValues m139833h(MultipleUnitsInfo personInfoInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", personInfoInfo.getName());
        contentValues.put("fid", personInfoInfo.getFid());
        contentValues.put(C35194h.f132928g, personInfoInfo.getIsOpenUnit());
        return contentValues;
    }

    /* renamed from: i */
    public boolean m139834i() throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132879b;
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(str, null, null) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str, null, null)) > 0;
    }

    /* renamed from: j */
    public List<MultipleUnitsInfo> m139835j() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = this.f132879b;
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(str, null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, null, null, null, null, null), f132878f);
    }

    /* renamed from: n */
    public boolean m139838n(List<MultipleUnitsInfo> listPersonGroup) throws InterruptedException {
        if (listPersonGroup == null || listPersonGroup.isEmpty()) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        sQLiteDatabaseM163641i.beginTransaction();
        try {
            try {
                Iterator<MultipleUnitsInfo> it = listPersonGroup.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        sQLiteDatabaseM163641i.setTransactionSuccessful();
                        break;
                    }
                    MultipleUnitsInfo next = it.next();
                    if (next != null && !next.getFid().equals("0")) {
                        if (NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, this.f132879b, null, m139833h(next)) <= 0) {
                            C6335d.m22919d().m23008u().mo22911w(f132876d, "insertAll..fid=" + next.getFid());
                            break;
                        }
                    }
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22907e(f132876d, "insertAll..e=" + e11);
            }
            sQLiteDatabaseM163641i.endTransaction();
            return true;
        } catch (Throwable th2) {
            sQLiteDatabaseM163641i.endTransaction();
            throw th2;
        }
    }

    /* renamed from: o */
    public boolean m139839o(MultipleUnitsInfo personInfo) {
        if (personInfo == null) {
            return false;
        }
        if (m139836l(personInfo.getFid()) == null) {
            C6335d.m22919d().m23008u().mo22909i(f132876d, "insertOrUpdate insert");
            return m139837m(personInfo);
        }
        C6335d.m22919d().m23008u().mo22909i(f132876d, "insertOrUpdate update" + personInfo.getFid() + " ; " + personInfo.getName());
        return m139840p(personInfo);
    }

    public boolean delete(String id2) throws InterruptedException {
        C6335d.m22919d().m23008u().mo22909i(f132876d, "delete... = " + id2);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String str = this.f132879b;
        String[] strArr = {id2};
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            sQLiteDatabaseM163641i.delete(str, "fid=?", strArr);
            return true;
        }
        NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, str, "fid=?", strArr);
        return true;
    }

    /* renamed from: l */
    public MultipleUnitsInfo m139836l(String id2) {
        Cursor cursorQuery;
        C6335d.m22919d().m23008u().mo22909i(f132876d, "getPersonGroupById..." + id2);
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String str = this.f132879b;
        String[] strArr = {id2 + ""};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(str, null, "fid=?", strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, str, null, "fid=?", strArr, null, null, null);
        }
        return (MultipleUnitsInfo) get(cursorQuery, f132878f);
    }

    public C35188b(Context context, String puid) throws InterruptedException, SQLException {
        super(context);
        this.f132879b = "";
        this.f132880c = "";
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        this.f132879b = "contact_multipunits_" + puid;
        this.f132880c = puid;
        C6335d.m22919d().mo22909i(C35188b.class.getSimpleName(), "SqliteContactMultipUnitsDao = " + this.f132879b);
        if (C6761a.m24584m(sQLiteDatabaseM163641i, this.f132879b)) {
            C6761a.m24574c(sQLiteDatabaseM163641i, new C35194h(), this.f132879b);
        } else {
            C6761a.m24577f(sQLiteDatabaseM163641i, new C35194h(), this.f132879b);
        }
    }
}
