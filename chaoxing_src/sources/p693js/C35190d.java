package p693js;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.study.contacts.PersonGroup;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.List;
import tg.C40295n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: js.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C35190d extends C40295n {

    /* renamed from: b */
    public static C35190d f132891b;

    /* renamed from: c */
    public static final InterfaceC6764d<PersonGroup> f132892c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: js.d$a */
    public class a extends AbstractC6762b<PersonGroup> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public PersonGroup mo4261a(Cursor cursor) throws SQLiteException {
            PersonGroup personGroup = new PersonGroup();
            personGroup.setId(m24590e(cursor, "id"));
            personGroup.setName(m24593h(cursor, "name"));
            personGroup.setCnt(m24590e(cursor, C35196j.f132967g));
            personGroup.setNorder(m24590e(cursor, C35196j.f132968h));
            personGroup.setInserttime(m24591f(cursor, "insert_time"));
            personGroup.setUpdatetime(m24591f(cursor, "update_time"));
            return personGroup;
        }
    }

    /* renamed from: j */
    public static synchronized C35190d m139932j(Context context) {
        try {
            if (f132891b == null) {
                f132891b = new C35190d(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f132891b;
    }

    public boolean delete(String id2) {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        String[] strArr = {id2};
        if (C0264s.m968a(sQLiteDatabaseM163641i)) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C35196j.f132964d, "id=?", strArr);
            return true;
        }
        sQLiteDatabaseM163641i.delete(C35196j.f132964d, "id=?", strArr);
        return true;
    }

    /* renamed from: g */
    public final ContentValues m139933g(PersonGroup personInfoInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(personInfoInfo.getId()));
        contentValues.put("name", personInfoInfo.getName());
        contentValues.put(C35196j.f132967g, Integer.valueOf(personInfoInfo.getCnt()));
        contentValues.put(C35196j.f132968h, Integer.valueOf(personInfoInfo.getNorder()));
        contentValues.put("insert_time", Long.valueOf(personInfoInfo.getInserttime()));
        contentValues.put("update_time", Long.valueOf(personInfoInfo.getUpdatetime()));
        return contentValues;
    }

    /* renamed from: h */
    public boolean m139934h() {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        if (C0264s.m968a(sQLiteDatabaseM163641i)) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C35196j.f132964d, null, null);
            return true;
        }
        sQLiteDatabaseM163641i.delete(C35196j.f132964d, null, null);
        return true;
    }

    /* renamed from: i */
    public List<PersonGroup> m139935i() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C35196j.f132964d, null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C35196j.f132964d, null, null, null, null, null, null), f132892c);
    }

    /* renamed from: k */
    public PersonGroup m139936k(int id2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146792a.m163640h();
        String[] strArr = {id2 + ""};
        return (PersonGroup) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C35196j.f132964d, null, "id=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C35196j.f132964d, null, "id=?", strArr, null, null, null), f132892c);
    }

    /* renamed from: l */
    public boolean m139937l(PersonGroup personInfo) {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        ContentValues contentValuesM139933g = m139933g(personInfo);
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C35196j.f132964d, null, contentValuesM139933g) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C35196j.f132964d, null, contentValuesM139933g)) > 0;
    }

    /* renamed from: m */
    public boolean m139938m(List<PersonGroup> listPersonGroup) {
        if (listPersonGroup == null || listPersonGroup.isEmpty()) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        sQLiteDatabaseM163641i.beginTransaction();
        for (PersonGroup personGroup : listPersonGroup) {
            if (personGroup != null && personGroup.getId() != 0) {
                NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C35196j.f132964d, null, m139933g(personGroup));
            }
        }
        sQLiteDatabaseM163641i.setTransactionSuccessful();
        sQLiteDatabaseM163641i.endTransaction();
        return true;
    }

    /* renamed from: n */
    public boolean m139939n(PersonGroup personInfo) {
        if (personInfo == null) {
            return false;
        }
        return m139936k(personInfo.getId()) != null ? m139940o(personInfo) : m139937l(personInfo);
    }

    /* renamed from: o */
    public boolean m139940o(PersonGroup personGroup) {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146792a.m163641i();
        ContentValues contentValuesM139933g = m139933g(personGroup);
        String[] strArr = {personGroup.getId() + ""};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C35196j.f132964d, contentValuesM139933g, "id=?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C35196j.f132964d, contentValuesM139933g, "id=?", strArr)) > 0;
    }

    public C35190d(Context context) {
        super(context);
    }
}
