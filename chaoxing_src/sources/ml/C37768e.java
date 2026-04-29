package ml;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.C6761a;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ml.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C37768e extends C40293l {

    /* renamed from: g */
    public static C37768e f139341g;

    /* renamed from: h */
    public static final InterfaceC6764d<Resource> f139342h = new a();

    /* renamed from: b */
    public String f139343b;

    /* renamed from: c */
    public String f139344c;

    /* renamed from: d */
    public String f139345d;

    /* renamed from: e */
    public String f139346e;

    /* renamed from: f */
    public String f139347f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ml.e$a */
    public class a extends AbstractC6762b<Resource> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Resource mo4261a(Cursor cursor) throws SQLiteException {
            Resource resource = new Resource();
            resource.setOwner(m24593h(cursor, "user_id"));
            resource.setCataid(m24593h(cursor, "cata_id"));
            resource.setKey(m24593h(cursor, "key"));
            resource.setContent(m24593h(cursor, "content"));
            resource.setOrder(m24590e(cursor, "sn"));
            resource.setCfid(m24591f(cursor, "cfid"));
            resource.setTopsign(m24590e(cursor, "top_sign"));
            resource.setPersonId(m24593h(cursor, C37780q.f139454l));
            resource.setCourseId(m24593h(cursor, "courseId"));
            return resource;
        }
    }

    /* renamed from: q */
    public static C37768e m155323q(Context context) {
        if (f139341g == null) {
            f139341g = new C37768e(context.getApplicationContext());
        }
        return f139341g;
    }

    /* renamed from: h */
    public void m155325h(List<Resource> courseList) throws InterruptedException {
        String str;
        String cpi;
        ArrayList arrayList = new ArrayList();
        for (Resource resource : courseList) {
            Object contents = resource.getContents();
            if (contents instanceof Course) {
                Course course = (Course) contents;
                cpi = course.cpi;
                str = course.f23564id;
            } else if (contents instanceof Clazz) {
                Clazz clazz = (Clazz) contents;
                cpi = clazz.cpi;
                Course course2 = clazz.course;
                str = course2 != null ? course2.f23564id : "";
            } else if (contents instanceof FolderInfo) {
                cpi = ((FolderInfo) contents).getCpi();
            } else {
                str = "";
                cpi = str;
            }
            resource.setPersonId(cpi);
            resource.setCourseId(str);
            arrayList.add(m155338v(resource));
        }
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        sQLiteDatabaseM163641i.beginTransaction();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C37780q.f139446d, null, (ContentValues) it.next());
        }
        sQLiteDatabaseM163641i.setTransactionSuccessful();
        sQLiteDatabaseM163641i.endTransaction();
    }

    /* renamed from: i */
    public int m155326i(String userId) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String str = this.f139343b;
        String[] strArr = {userId};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C37780q.f139446d, str, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C37780q.f139446d, str, strArr);
    }

    /* renamed from: j */
    public int m155327j(String userId, String cataId, String key, String personId) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String str = this.f139344c;
        String[] strArr = {userId, cataId, key, personId};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C37780q.f139446d, str, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C37780q.f139446d, str, strArr);
    }

    /* renamed from: k */
    public boolean m155328k(String userId, String cataId, String key, String personId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String str = this.f139344c;
        String[] strArr = {userId, cataId, key, personId};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C37780q.f139446d, null, str, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C37780q.f139446d, null, str, strArr, null, null, null);
        boolean z11 = false;
        if (cursorQuery != null) {
            try {
                try {
                    if (cursorQuery.getCount() > 0) {
                        z11 = true;
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    cursorQuery.close();
                    return false;
                }
            } catch (Throwable th2) {
                cursorQuery.close();
                throw th2;
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return z11;
    }

    /* renamed from: l */
    public List<String> m155329l() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            try {
                try {
                    SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
                    String[] strArr = {AccountManager.m97946E().m97969F().getUid()};
                    cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("SELECT cata_id, courseId FROM tb_res_course WHERE user_id = ? ", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "SELECT cata_id, courseId FROM tb_res_course WHERE user_id = ? ", strArr);
                    while (cursorRawQuery != null) {
                        if (!cursorRawQuery.moveToNext()) {
                            break;
                        }
                        arrayList.add(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("courseId")));
                    }
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                        return arrayList;
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            return arrayList;
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            }
            throw th2;
        }
    }

    /* renamed from: m */
    public Resource m155330m(String userId, String cataId, String key, String personId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String str = this.f139344c;
        String[] strArr = {userId, cataId, key, personId};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C37780q.f139446d, null, str, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C37780q.f139446d, null, str, strArr, null, null, null);
        Resource resourceMo4261a = cursorQuery.moveToNext() ? f139342h.mo4261a(cursorQuery) : null;
        cursorQuery.close();
        return resourceMo4261a;
    }

    /* renamed from: n */
    public List<Resource> m155331n(String userId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String str = this.f139343b;
        String[] strArr = {userId};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C37780q.f139446d, null, str, strArr, null, null, "sn ASC") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C37780q.f139446d, null, str, strArr, null, null, "sn ASC"), f139342h);
    }

    /* renamed from: r */
    public int m155334r(String userId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String str = "SELECT * FROM tb_res_course WHERE " + this.f139347f + " ORDER BY sn ASC";
        String[] strArr = {userId, "0"};
        Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, strArr);
        Resource resourceMo4261a = cursorRawQuery.moveToNext() ? f139342h.mo4261a(cursorRawQuery) : null;
        cursorRawQuery.close();
        if (resourceMo4261a == null) {
            return 0;
        }
        return resourceMo4261a.getOrder() - 1;
    }

    /* renamed from: s */
    public int m155335s(String userId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String str = "SELECT * FROM tb_res_course WHERE " + this.f139347f + " ORDER BY sn ASC";
        String[] strArr = {userId, "1"};
        Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, strArr);
        Resource resourceMo4261a = cursorRawQuery.moveToNext() ? f139342h.mo4261a(cursorRawQuery) : null;
        cursorRawQuery.close();
        if (resourceMo4261a == null) {
            return 0;
        }
        return resourceMo4261a.getOrder() - 1;
    }

    /* renamed from: u */
    public void m155337u(String userId, List<Resource> courseList) {
        String str;
        String cpi;
        ArrayList arrayList = new ArrayList();
        for (Resource resource : courseList) {
            Object contents = resource.getContents();
            if (contents instanceof Course) {
                Course course = (Course) contents;
                cpi = course.cpi;
                str = course.f23564id;
            } else if (contents instanceof Clazz) {
                Clazz clazz = (Clazz) contents;
                cpi = clazz.cpi;
                Course course2 = clazz.course;
                str = course2 != null ? course2.f23564id : "";
            } else if (contents instanceof FolderInfo) {
                cpi = ((FolderInfo) contents).getCpi();
            } else {
                str = "";
                cpi = str;
            }
            resource.setPersonId(cpi);
            resource.setCourseId(str);
            arrayList.add(m155338v(resource));
        }
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        sQLiteDatabaseM163641i.beginTransaction();
        NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C37780q.f139446d, this.f139343b, new String[]{userId});
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C37780q.f139446d, null, (ContentValues) it.next());
        }
        sQLiteDatabaseM163641i.setTransactionSuccessful();
        sQLiteDatabaseM163641i.endTransaction();
    }

    /* renamed from: v */
    public final ContentValues m155338v(Resource course) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("user_id", course.getOwner());
        contentValues.put("cata_id", course.getCataid());
        contentValues.put("key", course.getKey());
        contentValues.put("content", course.getContent());
        contentValues.put("sn", Integer.valueOf(course.getOrder()));
        contentValues.put("cfid", Long.valueOf(course.getCfid()));
        contentValues.put("top_sign", Integer.valueOf(course.getTopsign()));
        contentValues.put(C37780q.f139454l, course.getPersonId());
        contentValues.put("courseId", course.getCourseId());
        return contentValues;
    }

    /* renamed from: x */
    public int m155340x(Resource course) {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("sn", Integer.valueOf(course.getTopsign() == 1 ? m155335s(course.getOwner()) : 0));
        contentValues.put("top_sign", Integer.valueOf(course.getTopsign()));
        String str = this.f139344c;
        String[] strArr = {course.getOwner(), course.getCataid(), course.getKey(), course.getPersonId()};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C37780q.f139446d, contentValues, str, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C37780q.f139446d, contentValues, str, strArr);
    }

    public C37768e(Context context) throws SQLException {
        super(context);
        this.f139343b = "user_id = ? ";
        this.f139344c = "user_id = ? AND cata_id = ? AND key = ? AND personid = ? ";
        this.f139345d = "user_id = ? AND cata_id = ? AND key = ? ";
        this.f139346e = "user_id = ? AND cata_id = ? AND key = ? ";
        this.f139347f = "user_id = ? AND top_sign = ? ";
        C6761a.m24577f(this.f146790a.m163641i(), new C37780q(), C37780q.f139446d);
    }

    /* renamed from: g */
    public long m155324g(Resource course) throws InterruptedException {
        String str;
        String cpi;
        Object contents = course.getContents();
        if (contents instanceof Course) {
            Course course2 = (Course) contents;
            cpi = course2.cpi;
            str = course2.f23564id;
        } else if (contents instanceof Clazz) {
            Clazz clazz = (Clazz) contents;
            cpi = clazz.cpi;
            Course course3 = clazz.course;
            str = course3 != null ? course3.f23564id : "";
        } else if (!(contents instanceof FolderInfo)) {
            str = "";
            cpi = str;
        } else {
            cpi = ((FolderInfo) contents).getCpi();
        }
        course.setPersonId(cpi);
        course.setCourseId(str);
        ContentValues contentValuesM155338v = m155338v(course);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            return sQLiteDatabaseM163641i.insert(C37780q.f139446d, null, contentValuesM155338v);
        }
        return NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C37780q.f139446d, null, contentValuesM155338v);
    }

    /* renamed from: o */
    public String m155332o(String userId, String key) throws SQLiteException {
        Cursor cursorQuery;
        Resource resourceMo4261a;
        if (C26117w.m106867s(userId) || C26117w.m106867s(key)) {
            return "";
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String str = this.f139346e;
        String[] strArr = {userId, "100000002", key};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(C37780q.f139446d, null, str, strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C37780q.f139446d, null, str, strArr, null, null, null);
        }
        if (cursorQuery.moveToNext()) {
            resourceMo4261a = f139342h.mo4261a(cursorQuery);
        } else {
            resourceMo4261a = null;
        }
        cursorQuery.close();
        if (resourceMo4261a == null || C26117w.m106867s(resourceMo4261a.getPersonId())) {
            return "";
        }
        return resourceMo4261a.getPersonId();
    }

    /* renamed from: p */
    public String m155333p(String userId, String key) {
        Cursor cursorQuery;
        Resource resourceMo4261a;
        if (C26117w.m106867s(userId) || C26117w.m106867s(key)) {
            return "";
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String str = this.f139346e;
        String[] strArr = {userId, "100000002", "tea_" + key};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(C37780q.f139446d, null, str, strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C37780q.f139446d, null, str, strArr, null, null, null);
        }
        if (cursorQuery.moveToNext()) {
            resourceMo4261a = f139342h.mo4261a(cursorQuery);
        } else {
            resourceMo4261a = null;
        }
        cursorQuery.close();
        if (resourceMo4261a == null || C26117w.m106867s(resourceMo4261a.getPersonId())) {
            return "";
        }
        return resourceMo4261a.getPersonId();
    }

    /* renamed from: t */
    public Resource m155336t(String key) {
        Cursor cursorQuery;
        Resource resourceMo4261a = null;
        if (C26117w.m106867s(key)) {
            return null;
        }
        String uid = AccountManager.m97946E().m97969F().getUid();
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String str = this.f139346e;
        String[] strArr = {uid, "100000002", key};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(C37780q.f139446d, null, str, strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C37780q.f139446d, null, str, strArr, null, null, null);
        }
        if (cursorQuery.moveToNext()) {
            resourceMo4261a = f139342h.mo4261a(cursorQuery);
        }
        cursorQuery.close();
        return resourceMo4261a;
    }

    /* renamed from: w */
    public int m155339w(Resource course) throws InterruptedException {
        String str;
        String cpi;
        Object contents = course.getContents();
        String str2 = "";
        if (contents instanceof Course) {
            Course course2 = (Course) contents;
            cpi = course2.cpi;
            str = course2.f23564id;
        } else if (contents instanceof Clazz) {
            Clazz clazz = (Clazz) contents;
            cpi = clazz.cpi;
            Course course3 = clazz.course;
            str = course3 != null ? course3.f23564id : "";
        } else if (!(contents instanceof FolderInfo)) {
            str = "";
            cpi = str;
        } else {
            cpi = ((FolderInfo) contents).getCpi();
        }
        if (C26117w.m106867s(cpi)) {
            Resource resourceM155336t = m155336t(course.getKey());
            if (resourceM155336t == null) {
                return 0;
            }
            Object contents2 = resourceM155336t.getContents();
            if (contents2 instanceof Course) {
                Course course4 = (Course) contents2;
                cpi = course4.cpi;
                str = course4.f23564id;
            } else if (contents2 instanceof Clazz) {
                Clazz clazz2 = (Clazz) contents2;
                cpi = clazz2.cpi;
                Course course5 = clazz2.course;
                if (course5 != null) {
                    str2 = course5.f23564id;
                }
                str = str2;
            } else if (contents2 instanceof FolderInfo) {
                cpi = ((FolderInfo) contents2).getCpi();
            }
        }
        course.setPersonId(cpi);
        course.setCourseId(str);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM155338v = m155338v(course);
        String str3 = this.f139344c;
        String[] strArr = {course.getOwner(), course.getCataid(), course.getKey(), cpi};
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            return sQLiteDatabaseM163641i.update(C37780q.f139446d, contentValuesM155338v, str3, strArr);
        }
        return NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C37780q.f139446d, contentValuesM155338v, str3, strArr);
    }
}
