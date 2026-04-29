package com.chaoxing.mobile.note.dao;

import ae.C0133a;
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
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.note.C17385s;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import io.noties.markwon.image.C34306j;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import tg.C40300s;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.dao.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17334f extends C40300s {

    /* renamed from: d */
    public static C17334f f61867d;

    /* renamed from: e */
    public static final InterfaceC6764d<NoteBook> f61868e = new a();

    /* renamed from: f */
    public static final InterfaceC6764d<NoteBook> f61869f = new b();

    /* renamed from: g */
    public static Comparator<NoteBook> f61870g = new c();

    /* renamed from: b */
    public Context f61871b;

    /* renamed from: c */
    public C17385s f61872c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.dao.f$a */
    public class a extends AbstractC6762b<NoteBook> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public NoteBook mo4261a(Cursor cursor) throws SQLiteException, NumberFormatException {
            double d11;
            NoteBook noteBook = new NoteBook();
            noteBook.setCid(m24593h(cursor, "local_id"));
            noteBook.setName(m24593h(cursor, "name"));
            noteBook.setIntroduce(m24593h(cursor, "introduce"));
            noteBook.setVersion(m24590e(cursor, "version_code"));
            noteBook.setEditStatus(m24590e(cursor, "edit_status"));
            noteBook.setOpenedState(m24590e(cursor, "open"));
            noteBook.setTop(m24590e(cursor, "stick"));
            noteBook.setFriendsGroupIds(m24593h(cursor, "friends_groupid"));
            noteBook.setCircleGroupIds(m24593h(cursor, "circle_groupids"));
            noteBook.setGroupInfos(m24593h(cursor, "group_infos"));
            noteBook.setPcid(m24593h(cursor, "p_cid"));
            try {
                d11 = Double.parseDouble(m24593h(cursor, "sort"));
            } catch (Exception e11) {
                e11.printStackTrace();
                d11 = 0.0d;
            }
            noteBook.setSort(d11);
            noteBook.setLevel(m24590e(cursor, "level"));
            if (noteBook.getLevel() < 1) {
                noteBook.setLevel(1);
            }
            noteBook.setSubNoteBookCount(m24590e(cursor, "subFolderCount"));
            noteBook.setCreateTime(m24591f(cursor, "create_time"));
            noteBook.setUpdateTime(m24591f(cursor, "update_time"));
            noteBook.setUsersGroupId(m24593h(cursor, C17342n.f61941v));
            noteBook.setDeptIds(m24593h(cursor, C17342n.f61942w));
            noteBook.setTag(m24593h(cursor, "tag"));
            noteBook.setCanSync(m24590e(cursor, C17342n.f61944y));
            noteBook.setOperable(m24590e(cursor, C17342n.f61945z));
            noteBook.setDisplayable(m24590e(cursor, C17342n.f61917A));
            noteBook.setLogo(m24593h(cursor, "logo"));
            noteBook.setAuthorName(m24593h(cursor, C17342n.f61919C));
            noteBook.setCategory(m24590e(cursor, "category"));
            noteBook.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
            return noteBook;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.dao.f$b */
    public class b extends AbstractC6762b<NoteBook> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public NoteBook mo4261a(Cursor cursor) throws SQLiteException, NumberFormatException {
            double d11;
            NoteBook noteBook = new NoteBook();
            noteBook.setCid(m24593h(cursor, "local_id"));
            noteBook.setPcid(m24593h(cursor, "p_cid"));
            noteBook.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
            try {
                d11 = Double.parseDouble(m24593h(cursor, "sort"));
            } catch (Exception e11) {
                e11.printStackTrace();
                d11 = 0.0d;
            }
            noteBook.setSort(d11);
            return noteBook;
        }
    }

    /* renamed from: X */
    public static boolean m67172X(double data1, double data2) {
        return Math.abs(data2 - data1) < Math.pow(10.0d, -12.0d);
    }

    /* renamed from: J */
    public List<NoteBook> m67183J() {
        return m67184K(false);
    }

    /* renamed from: K */
    public List<NoteBook> m67184K(boolean containDel) {
        return m67185L(containDel, null);
    }

    /* renamed from: M */
    public List<NoteBook> m67186M() {
        return m67230x(null);
    }

    /* renamed from: P */
    public boolean m67187P(NoteBook noteBook) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                if (TextUtils.isEmpty(noteBook.getCid())) {
                    noteBook.setCid(UUID.randomUUID().toString());
                }
                if (noteBook.getCreateTime() <= 0) {
                    noteBook.setCreateTime(System.currentTimeMillis());
                }
                if (noteBook.getCategory() != 6) {
                    double dM67703j = this.f61872c.m67703j(noteBook.getPcid(), false);
                    if (dM67703j == 0.0d) {
                        noteBook.setSort(0.0d);
                    } else {
                        noteBook.setSort((dM67703j + 1.0d) / 2.0d);
                    }
                } else if (noteBook.getSort() == 0.0d) {
                    double dM67702i = this.f61872c.m67702i(noteBook.getPcid(), false);
                    if (dM67702i == 0.0d) {
                        noteBook.setSort(1.0d);
                    } else {
                        noteBook.setSort(dM67702i + 1.0d);
                    }
                }
                noteBook.setUpdateTime(System.currentTimeMillis());
                noteBook.setEditStatus(3);
                ContentValues contentValuesM67205h = m67205h(noteBook);
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C17342n.f61923d, null, contentValuesM67205h) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C17342n.f61923d, null, contentValuesM67205h)) > 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    /* renamed from: T */
    public final boolean m67191T(NoteBook noteBook) {
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                if (TextUtils.isEmpty(noteBook.getCid())) {
                    return false;
                }
                if (noteBook.getCreateTime() <= 0) {
                    noteBook.setCreateTime(System.currentTimeMillis());
                }
                noteBook.setEditStatus(0);
                ContentValues contentValuesM67205h = m67205h(noteBook);
                return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C17342n.f61923d, null, contentValuesM67205h) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C17342n.f61923d, null, contentValuesM67205h)) > 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a0 */
    public boolean m67197a0(NoteBook noteBook) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                String strM67171O = m67171O();
                String[] strArr = {noteBook.getCid()};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C17342n.f61923d, strM67171O, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C17342n.f61923d, strM67171O, strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: b0 */
    public boolean m67198b0(NoteBook noteBook, SQLiteDatabase db2) {
        boolean z11;
        synchronized (this) {
            try {
                String strM67171O = m67171O();
                String[] strArr = {noteBook.getCid()};
                z11 = (!C0264s.m968a(db2) ? db2.delete(C17342n.f61923d, strM67171O, strArr) : NBSSQLiteInstrumentation.delete(db2, C17342n.f61923d, strM67171O, strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: c0 */
    public boolean m67199c0(String noteBookCid) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                z11 = true;
                List<NoteBook> listM67193V = m67193V(noteBookCid, true);
                if (listM67193V != null && !listM67193V.isEmpty()) {
                    Iterator<NoteBook> it = listM67193V.iterator();
                    while (it.hasNext()) {
                        m67198b0(it.next(), sQLiteDatabaseM163641i);
                    }
                }
                String strM67171O = m67171O();
                String[] strArr = {noteBookCid};
                if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C17342n.f61923d, strM67171O, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C17342n.f61923d, strM67171O, strArr)) <= 0) {
                    z11 = false;
                }
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: e0 */
    public List<NoteBook> m67201e0(String kw2) {
        return m67202f0(kw2, null);
    }

    /* renamed from: g */
    public boolean m67203g(String localId, int hejiLevel) {
        if (hejiLevel >= 3) {
            return false;
        }
        List<NoteBook> listM67178E = m67178E(localId);
        if (listM67178E != null && !listM67178E.isEmpty()) {
            if (hejiLevel >= 2) {
                return false;
            }
            boolean z11 = false;
            for (NoteBook noteBook : listM67178E) {
                if (noteBook.getCategory() == 5) {
                    return false;
                }
                List<NoteBook> listM67178E2 = m67178E(noteBook.getCid());
                if (listM67178E2 != null && !listM67178E2.isEmpty()) {
                    if (hejiLevel >= 1) {
                        return false;
                    }
                    if (!z11) {
                        z11 = true;
                    }
                    for (NoteBook noteBook2 : listM67178E2) {
                        if (noteBook.getCategory() == 5) {
                            return false;
                        }
                        List<NoteBook> listM67178E3 = m67178E(noteBook2.getCid());
                        if (listM67178E3 != null && !listM67178E3.isEmpty()) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: h0 */
    public boolean m67206h0(NoteBook noteBook) {
        synchronized (this) {
            try {
                NoteBook noteBookM67176C = m67176C(noteBook.getCid());
                if (noteBook.equals(noteBookM67176C)) {
                    return false;
                }
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                sQLiteDatabaseM163641i.beginTransaction();
                noteBook.setEditStatus(1);
                noteBook.setUpdateTime(System.currentTimeMillis());
                boolean z11 = NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17342n.f61923d, m67205h(noteBook), m67171O(), new String[]{noteBook.getCid()}) > 0;
                if (z11) {
                    if (noteBook.isChangChildState(noteBookM67176C)) {
                        m67216m0(sQLiteDatabaseM163641i, noteBook);
                    }
                    sQLiteDatabaseM163641i.setTransactionSuccessful();
                }
                sQLiteDatabaseM163641i.endTransaction();
                return z11;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: j0 */
    public boolean m67210j0(NoteBook noteBook) {
        synchronized (this) {
            try {
                NoteBook noteBookM67176C = m67176C(noteBook.getCid());
                if (noteBook.equals(noteBookM67176C)) {
                    return false;
                }
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                sQLiteDatabaseM163641i.beginTransaction();
                noteBook.setEditStatus(1);
                noteBook.setUpdateTime(System.currentTimeMillis());
                boolean z11 = NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17342n.f61923d, m67207i(noteBook), m67171O(), new String[]{noteBook.getCid()}) > 0;
                if (z11) {
                    if (noteBook.isChangChildState(noteBookM67176C)) {
                        m67216m0(sQLiteDatabaseM163641i, noteBook);
                    }
                    sQLiteDatabaseM163641i.setTransactionSuccessful();
                }
                sQLiteDatabaseM163641i.endTransaction();
                return z11;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: k */
    public boolean m67211k() {
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C17342n.f61923d, null, null);
                } else {
                    sQLiteDatabaseM163641i.delete(C17342n.f61923d, null, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* renamed from: n0 */
    public boolean m67218n0(NoteBook noteBook) {
        synchronized (this) {
            try {
                if (noteBook.equals(m67176C(noteBook.getCid()))) {
                    return false;
                }
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                ContentValues contentValues = new ContentValues();
                contentValues.put("edit_status", (Integer) 1);
                contentValues.put("stick", Integer.valueOf(noteBook.getTop()));
                contentValues.put("sort", String.valueOf(noteBook.getSort()));
                contentValues.put("update_time", Long.valueOf(System.currentTimeMillis()));
                String strM67171O = m67171O();
                String[] strArr = {noteBook.getCid()};
                return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17342n.f61923d, contentValues, strM67171O, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17342n.f61923d, contentValues, strM67171O, strArr)) > 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: o0 */
    public boolean m67220o0(NoteBook noteBook) {
        synchronized (this) {
            try {
                if (noteBook.equals(m67176C(noteBook.getCid()))) {
                    return false;
                }
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                ContentValues contentValues = new ContentValues();
                contentValues.put("stick", Integer.valueOf(noteBook.getTop()));
                contentValues.put("p_cid", noteBook.getPcid());
                contentValues.put("sort", String.valueOf(noteBook.getSort()));
                contentValues.put("update_time", Long.valueOf(System.currentTimeMillis()));
                String strM67171O = m67171O();
                String[] strArr = {noteBook.getCid()};
                return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17342n.f61923d, contentValues, strM67171O, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17342n.f61923d, contentValues, strM67171O, strArr)) > 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: p0 */
    public boolean m67222p0(List<NoteBook> list) {
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                sQLiteDatabaseM163641i.beginTransaction();
                ContentValues contentValues = new ContentValues();
                contentValues.put("edit_status", (Integer) 1);
                contentValues.put("update_time", Long.valueOf(System.currentTimeMillis()));
                for (NoteBook noteBook : list) {
                    contentValues.put("sort", String.valueOf(noteBook.getSort()));
                    NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17342n.f61923d, contentValues, m67171O(), new String[]{noteBook.getCid()});
                }
                sQLiteDatabaseM163641i.setTransactionSuccessful();
                sQLiteDatabaseM163641i.endTransaction();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* renamed from: q0 */
    public final boolean m67224q0(NoteBook noteBook) {
        boolean z11;
        synchronized (this) {
            try {
                noteBook.setEditStatus(0);
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                ContentValues contentValuesM67205h = m67205h(noteBook);
                String strM67171O = m67171O();
                String[] strArr = {noteBook.getCid()};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17342n.f61923d, contentValuesM67205h, strM67171O, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17342n.f61923d, contentValuesM67205h, strM67171O, strArr)) > 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    /* renamed from: t */
    public int m67227t(NoteBook noteBook) throws SQLiteException {
        int iM67181H = 0;
        if (noteBook == null) {
            return 0;
        }
        List<NoteBook> listM67193V = m67193V(noteBook.getCid(), true);
        if (listM67193V == null) {
            listM67193V = new ArrayList<>();
        }
        listM67193V.add(noteBook);
        if (!listM67193V.isEmpty()) {
            Iterator<NoteBook> it = listM67193V.iterator();
            while (it.hasNext()) {
                iM67181H += m67181H(it.next().getCid());
            }
        }
        return iM67181H;
    }

    /* renamed from: v */
    public List<NoteBook> m67228v(String pcid) {
        return m67229w(pcid, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.dao.f$c */
    public class c implements Comparator<NoteBook> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(NoteBook lhs, NoteBook rhs) {
            int top2 = lhs.getTop();
            int top3 = rhs.getTop();
            if (top2 != top3) {
                return Integer.compare(top3, top2);
            }
            double sort = lhs.getSort();
            double sort2 = rhs.getSort();
            if (sort != sort2) {
                if (sort == 0.0d) {
                    return 1;
                }
                if (sort2 == 0.0d || sort < sort2) {
                    return -1;
                }
                return 1;
            }
            long updateTime = lhs.getUpdateTime();
            long updateTime2 = rhs.getUpdateTime();
            if (updateTime != updateTime2) {
                if (updateTime > updateTime2) {
                    return -1;
                }
                return 1;
            }
            return 0;
        }
    }

    /* renamed from: N */
    private String m67170N() {
        return C17342n.f61923d;
    }

    /* renamed from: O */
    private String m67171O() {
        return "local_id = ?";
    }

    /* renamed from: u */
    public static synchronized C17334f m67173u(Context context) {
        try {
            if (f61867d == null) {
                f61867d = new C17334f(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f61867d;
    }

    /* renamed from: B */
    public NoteBook m67175B(String friendGroupId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {friendGroupId, "2", "4", AccountManager.m97946E().m97969F().getUid()};
        return (NoteBook) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17342n.f61923d, null, "friends_groupid=? and edit_status!=? and edit_status!=? and user_id=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17342n.f61923d, null, "friends_groupid=? and edit_status!=? and edit_status!=? and user_id=?", strArr, null, null, null), f61868e);
    }

    /* renamed from: D */
    public NoteBook m67177D(String pcid, String name) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        if (TextUtils.isEmpty(pcid)) {
            String str = String.format("%s=? and %s!=? and %s!=? and %s=? and (%s is null or %s=?)", "name", "edit_status", "edit_status", "user_id", "p_cid", "p_cid");
            String[] strArr = {name, "2", "4", AccountManager.m97946E().m97969F().getUid(), ""};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17342n.f61923d, null, str, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17342n.f61923d, null, str, strArr, null, null, null);
        } else {
            String str2 = String.format("%s=? and %s!=? and %s!=? and %s=? and  %s=?", "name", "edit_status", "edit_status", "user_id", "p_cid");
            String[] strArr2 = {name, "2", "4", AccountManager.m97946E().m97969F().getUid(), pcid};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17342n.f61923d, null, str2, strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17342n.f61923d, null, str2, strArr2, null, null, null);
        }
        return (NoteBook) get(cursorQuery, f61868e);
    }

    /* renamed from: F */
    public int m67179F(String noteBookCid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String str = String.format("select count(1),max(%s) from %s where %s = ? and %s != ? and %s = ?", "update_time", C17342n.f61923d, "p_cid", "edit_status", "user_id");
        String[] strArr = {noteBookCid, "2", AccountManager.m97946E().m97969F().getUid()};
        Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, strArr);
        int i11 = cursorRawQuery.moveToNext() ? cursorRawQuery.getInt(0) : 0;
        cursorRawQuery.close();
        return i11;
    }

    /* renamed from: G */
    public Map<String, NoteBook> m67180G(List<Note> listUid) {
        HashMap map = new HashMap();
        if (listUid != null && !listUid.isEmpty()) {
            try {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("(");
                for (int i11 = 0; i11 < listUid.size(); i11++) {
                    Note note = listUid.get(i11);
                    if (note != null && !TextUtils.isEmpty(note.getNotebookCid())) {
                        sb2.append("'");
                        sb2.append(note.getNotebookCid());
                        sb2.append("'");
                        if (i11 < listUid.size() - 1) {
                            sb2.append(",");
                        }
                    }
                }
                sb2.append(")");
                SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
                String str = "local_id in " + sb2.toString() + " and user_id=?";
                String[] strArr = {AccountManager.m97946E().m97969F().getUid()};
                Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17342n.f61923d, null, str, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17342n.f61923d, null, str, strArr, null, null, null);
                while (cursorQuery != null) {
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    NoteBook noteBookMo4261a = f61868e.mo4261a(cursorQuery);
                    if (noteBookMo4261a != null) {
                        map.put(noteBookMo4261a.getCid(), noteBookMo4261a);
                    }
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22954v("getNoteBookByLocalId e = " + e11);
            }
        }
        return map;
    }

    /* renamed from: H */
    public int m67181H(String noteBookCid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String str = String.format("select count(1),max(%s) from %s where %s = ? and %s != ? and %s != ? and %s = ?", "update_time", C17346r.f61993d, "notebook_local_id", "edit_status", "edit_status", "user_id");
        String[] strArr = {noteBookCid, "2", "5", AccountManager.m97946E().m97969F().getUid()};
        Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, strArr);
        int i11 = cursorRawQuery.moveToNext() ? cursorRawQuery.getInt(0) : 0;
        cursorRawQuery.close();
        return i11;
    }

    /* renamed from: L */
    public List<NoteBook> m67185L(boolean containDel, String kw2) {
        String str;
        String[] strArr;
        Cursor cursorQuery;
        String str2;
        String[] strArr2;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        if (containDel) {
            if (TextUtils.isEmpty(kw2)) {
                String[] strArr3 = {AccountManager.m97946E().m97969F().getUid(), "", "0", "5"};
                str2 = String.format("%s=? and (%s is null or %s=?) and IFNULL(%s, ?)!= ?", "user_id", "p_cid", "p_cid", "category");
                strArr2 = strArr3;
            } else {
                str2 = String.format("%s=? and (%s is null or %s=?) and %s like ?", "user_id", "p_cid", "p_cid", "name");
                strArr2 = new String[]{AccountManager.m97946E().m97969F().getUid(), "", C34306j.f129810a + kw2 + C34306j.f129810a};
            }
            String str3 = str2;
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17342n.f61923d, null, str3, strArr2, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17342n.f61923d, null, str3, strArr2, null, null, "update_time desc");
        } else {
            if (TextUtils.isEmpty(kw2)) {
                String[] strArr4 = {AccountManager.m97946E().m97969F().getUid(), "2", "", "0", "5"};
                str = String.format("%s=? and %s!=? and (%s is null or %s=?) and IFNULL(%s, ?)!= ?", "user_id", "edit_status", "p_cid", "p_cid", "category");
                strArr = strArr4;
            } else {
                str = String.format("%s=? and %s!=? and (%s is null or %s=?) and %s like ?", "user_id", "edit_status", "p_cid", "p_cid", "name");
                strArr = new String[]{AccountManager.m97946E().m97969F().getUid(), "2", "", C34306j.f129810a + kw2 + C34306j.f129810a};
            }
            String str4 = str;
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17342n.f61923d, null, str4, strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17342n.f61923d, null, str4, strArr, null, null, "update_time desc");
        }
        return query(cursorQuery, f61868e);
    }

    /* renamed from: Q */
    public boolean m67188Q(List<NoteBook> list_noteBook) throws InterruptedException {
        boolean z11;
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
        sQLiteDatabaseM163641i.beginTransaction();
        Iterator<NoteBook> it = list_noteBook.iterator();
        while (true) {
            if (!it.hasNext()) {
                z11 = true;
                break;
            }
            if (NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C17342n.f61923d, null, m67205h(it.next())) <= 0) {
                z11 = false;
                break;
            }
        }
        if (z11) {
            sQLiteDatabaseM163641i.setTransactionSuccessful();
        }
        sQLiteDatabaseM163641i.endTransaction();
        return z11;
    }

    /* renamed from: U */
    public boolean m67192U(String noteBookCid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String str = String.format("select count(1),max(%s) from %s where %s = ? and %s != ? and %s = ?", "update_time", C17342n.f61923d, "p_cid", "edit_status", "user_id");
        String[] strArr = {noteBookCid, "2", AccountManager.m97946E().m97969F().getUid()};
        Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, strArr);
        int i11 = cursorRawQuery.moveToNext() ? cursorRawQuery.getInt(0) : 0;
        cursorRawQuery.close();
        return i11 > 0;
    }

    /* renamed from: V */
    public List<NoteBook> m67193V(String noteBookCid, boolean selectHeji) throws SQLiteException {
        String str;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {noteBookCid};
        if (selectHeji) {
            str = "p_cid=?";
        } else {
            strArr = new String[]{noteBookCid, "0", "5"};
            str = "p_cid=? and IFNULL(category,?) !=?";
        }
        String str2 = str;
        String[] strArr2 = strArr;
        List<NoteBook> listQuery = query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17342n.f61923d, null, str2, strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17342n.f61923d, null, str2, strArr2, null, null, null), f61868e);
        if (!listQuery.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator<NoteBook> it = listQuery.iterator();
            while (it.hasNext()) {
                arrayList.addAll(m67193V(it.next().getCid(), selectHeji));
            }
            listQuery.addAll(arrayList);
        }
        return listQuery;
    }

    /* renamed from: W */
    public List<NoteBook> m67194W(String noteBookCid, boolean isRoot) throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {noteBookCid, "0", "6"};
        if (!isRoot) {
            strArr = new String[]{noteBookCid, "0", "5"};
        }
        String[] strArr2 = strArr;
        List<NoteBook> listQuery = query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17342n.f61923d, null, "p_cid=? and IFNULL(category,?) !=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17342n.f61923d, null, "p_cid=? and IFNULL(category,?) !=?", strArr2, null, null, null), f61868e);
        if (!listQuery.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator<NoteBook> it = listQuery.iterator();
            while (it.hasNext()) {
                arrayList.addAll(m67194W(it.next().getCid(), isRoot));
            }
            listQuery.addAll(arrayList);
        }
        return listQuery;
    }

    /* renamed from: Z */
    public boolean m67196Z(NoteBook noteBook) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
        sQLiteDatabaseM163641i.beginTransaction();
        try {
            boolean zM67195Y = m67195Y(sQLiteDatabaseM163641i, noteBook);
            if (zM67195Y) {
                sQLiteDatabaseM163641i.setTransactionSuccessful();
            }
            return zM67195Y;
        } finally {
            sQLiteDatabaseM163641i.endTransaction();
        }
    }

    /* renamed from: d0 */
    public List<NoteBook> m67200d0(int category, String kw2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        if (TextUtils.isEmpty(kw2)) {
            return new ArrayList();
        }
        String str = String.format("%s=? and %s=?".concat(" and (%s like ? or %s like ?)"), "user_id", "category", "name", C17342n.f61919C);
        String[] strArr = {AccountManager.m97946E().m97969F().getUid(), category + "", C34306j.f129810a + kw2 + C34306j.f129810a, C34306j.f129810a + kw2 + C34306j.f129810a};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17342n.f61923d, null, str, strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17342n.f61923d, null, str, strArr, null, null, "update_time desc"), f61868e);
    }

    /* renamed from: f0 */
    public List<NoteBook> m67202f0(String kw2, NoteBook mNoteBook) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        ArrayList arrayList = new ArrayList();
        arrayList.add(AccountManager.m97946E().m97969F().getUid());
        String str = "select t1.*,(select count(1) from note_book2 t2 where t2.p_cid = t1.local_id) as subFolderCount from note_book2 t1 where t1.edit_status!='2' and t1.user_id=? and IFNULL(t1.category, '0') !='6'";
        if (mNoteBook != null) {
            str = "select t1.*,(select count(1) from note_book2 t2 where t2.p_cid = t1.local_id) as subFolderCount from note_book2 t1 where t1.edit_status!='2' and t1.user_id=? and IFNULL(t1.category, '0') !='6' and IFNULL(t1.category, '0') !='5' and t1.p_cid =?";
            arrayList.add(mNoteBook.getCid());
        }
        if (!TextUtils.isEmpty(kw2)) {
            str = str + " and t1.name like ?";
            arrayList.add(C34306j.f129810a + kw2 + C34306j.f129810a);
        }
        String str2 = str + " order by t1.sort";
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str2, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str2, strArr), f61868e);
    }

    /* renamed from: h */
    public final ContentValues m67205h(NoteBook noteBook) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", noteBook.getName());
        contentValues.put("introduce", noteBook.getIntroduce());
        contentValues.put("local_id", noteBook.getCid());
        contentValues.put("version_code", Integer.valueOf(noteBook.getVersion()));
        contentValues.put("edit_status", Integer.valueOf(noteBook.getEditStatus()));
        contentValues.put("open", Integer.valueOf(noteBook.getOpenedState()));
        contentValues.put("friends_groupid", noteBook.getFriendsGroupIds());
        contentValues.put("circle_groupids", noteBook.getCircleGroupIds());
        contentValues.put("group_infos", noteBook.getGroupInfos());
        contentValues.put("stick", Integer.valueOf(noteBook.getTop()));
        contentValues.put("user_id", AccountManager.m97946E().m97969F().getUid());
        contentValues.put("sort", String.valueOf(noteBook.getSort()));
        contentValues.put("create_time", Long.valueOf(noteBook.getCreateTime()));
        contentValues.put("update_time", Long.valueOf(noteBook.getUpdateTime()));
        contentValues.put(C17342n.f61941v, noteBook.getUsersGroupId());
        contentValues.put(C17342n.f61942w, noteBook.getDeptIds());
        contentValues.put("p_cid", noteBook.getPcid());
        contentValues.put("tag", noteBook.getTag());
        contentValues.put(C17342n.f61944y, Integer.valueOf(noteBook.getCanSync()));
        contentValues.put(C17342n.f61945z, Integer.valueOf(noteBook.getOperable()));
        contentValues.put(C17342n.f61917A, Integer.valueOf(noteBook.getDisplayable()));
        contentValues.put("logo", noteBook.getLogo());
        contentValues.put(C17342n.f61919C, noteBook.getAuthorName());
        contentValues.put("category", Integer.valueOf(noteBook.getCategory()));
        return contentValues;
    }

    /* renamed from: i */
    public final ContentValues m67207i(NoteBook noteBook) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("introduce", noteBook.getIntroduce());
        contentValues.put("edit_status", Integer.valueOf(noteBook.getEditStatus()));
        contentValues.put("open", Integer.valueOf(noteBook.getOpenedState()));
        contentValues.put("friends_groupid", noteBook.getFriendsGroupIds());
        contentValues.put("circle_groupids", noteBook.getCircleGroupIds());
        contentValues.put("group_infos", noteBook.getGroupInfos());
        contentValues.put("user_id", AccountManager.m97946E().m97969F().getUid());
        contentValues.put("sort", String.valueOf(noteBook.getSort()));
        contentValues.put("update_time", Long.valueOf(noteBook.getUpdateTime()));
        contentValues.put(C17342n.f61941v, noteBook.getUsersGroupId());
        contentValues.put(C17342n.f61942w, noteBook.getDeptIds());
        contentValues.put("p_cid", noteBook.getPcid());
        contentValues.put("tag", noteBook.getTag());
        contentValues.put(C17342n.f61945z, Integer.valueOf(noteBook.getOperable()));
        contentValues.put("logo", noteBook.getLogo());
        contentValues.put(C17342n.f61917A, Integer.valueOf(noteBook.getDisplayable()));
        contentValues.put("category", Integer.valueOf(noteBook.getCategory()));
        return contentValues;
    }

    /* renamed from: i0 */
    public boolean m67208i0(NoteBook noteBook) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
        ContentValues contentValuesM67205h = m67205h(noteBook);
        String strM67171O = m67171O();
        String[] strArr = {noteBook.getCid()};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17342n.f61923d, contentValuesM67205h, strM67171O, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17342n.f61923d, contentValuesM67205h, strM67171O, strArr)) > 0;
    }

    /* renamed from: j */
    public final ContentValues m67209j(NoteBook noteBook) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("edit_status", Integer.valueOf(noteBook.getEditStatus()));
        return contentValues;
    }

    /* renamed from: l */
    public int m67213l() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getUid()};
        Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select count(1) from note_book2 where user_id =?", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select count(1) from note_book2 where user_id =?", strArr);
        int i11 = 0;
        if (cursorRawQuery != null && cursorRawQuery.moveToNext()) {
            i11 = cursorRawQuery.getInt(0);
        }
        cursorRawQuery.close();
        return i11;
    }

    /* renamed from: l0 */
    public List<NoteBook> m67214l0(String friendGroupId) throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getUid(), C34306j.f129810a + friendGroupId + ",%"};
        List<NoteBook> listQuery = query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17342n.f61923d, null, "user_id=? and friends_groupid like ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17342n.f61923d, null, "user_id=? and friends_groupid like ?", strArr, null, null, null), f61868e);
        if (listQuery == null || listQuery.isEmpty()) {
            return null;
        }
        for (NoteBook noteBook : listQuery) {
            String friendsGroupIds = noteBook.getFriendsGroupIds();
            if (!TextUtils.isEmpty(friendsGroupIds)) {
                noteBook.setFriendsGroupIds(friendsGroupIds.replace(friendGroupId + ",", ""));
                m67206h0(noteBook);
            }
        }
        return listQuery;
    }

    /* renamed from: m */
    public List<NoteBook> m67215m(String kw2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {"2", AccountManager.m97946E().m97969F().getUid(), "5"};
        String str = "edit_status!=? and user_id=? and category=?";
        if (!TextUtils.isEmpty(kw2)) {
            str = "edit_status!=? and user_id=? and category=? and name like ?";
            strArr = new String[]{"2", AccountManager.m97946E().m97969F().getUid(), "5", C34306j.f129810a + kw2 + C34306j.f129810a};
        }
        String[] strArr2 = strArr;
        String str2 = str;
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17342n.f61923d, null, str2, strArr2, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17342n.f61923d, null, str2, strArr2, null, null, "update_time desc"), f61868e);
    }

    /* renamed from: n */
    public int m67217n() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String str = String.format("select count(1),max(%s) from %s where %s = ? and %s != ? and %s = ?", "update_time", C17342n.f61923d, "category", "edit_status", "user_id");
        String[] strArr = {"5", "2", AccountManager.m97946E().m97969F().getUid()};
        Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, strArr);
        int i11 = cursorRawQuery.moveToNext() ? cursorRawQuery.getInt(0) : 0;
        cursorRawQuery.close();
        return i11;
    }

    /* renamed from: o */
    public List<NoteBook> m67219o() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String str = String.format("%s=?", "user_id");
        String[] strArr = {AccountManager.m97946E().m97969F().getUid()};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17342n.f61923d, null, str, strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17342n.f61923d, null, str, strArr, null, null, "update_time desc"), f61868e);
    }

    /* renamed from: p */
    public List<NoteBook> m67221p(int canSync) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String str = String.format("%s=? and %s=?", "user_id", C17342n.f61944y);
        String[] strArr = {AccountManager.m97946E().m97969F().getUid(), canSync + ""};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17342n.f61923d, null, str, strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17342n.f61923d, null, str, strArr, null, null, "update_time desc"), f61868e);
    }

    /* renamed from: q */
    public List<NoteBook> m67223q(int category) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String str = String.format("%s=? and %s=?", "user_id", "category");
        String[] strArr = {AccountManager.m97946E().m97969F().getUid(), category + ""};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17342n.f61923d, null, str, strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17342n.f61923d, null, str, strArr, null, null, "update_time desc"), f61868e);
    }

    /* renamed from: r */
    public List<NoteBook> m67225r(String pcid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String str = String.format("%s=? and %s=?", "user_id", "p_cid");
        String[] strArr = {AccountManager.m97946E().m97969F().getUid(), pcid};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17342n.f61923d, null, str, strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17342n.f61923d, null, str, strArr, null, null, "update_time desc"), f61868e);
    }

    /* renamed from: s */
    public List<NoteBook> m67226s(String pcid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String str = String.format("%s=? and %s=? and %s!=?", "user_id", "p_cid", "edit_status");
        String[] strArr = {AccountManager.m97946E().m97969F().getUid(), pcid, "2"};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17342n.f61923d, null, str, strArr, null, null, "sort asc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17342n.f61923d, null, str, strArr, null, null, "sort asc"), f61868e);
    }

    /* renamed from: y */
    public List<NoteBook> m67231y(String pcid, boolean canSelectHeji) {
        String str;
        String str2;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String str3 = canSelectHeji ? "select t1.*,(select count(1) from note_book2 t2 where t2.p_cid = t1.local_id) as subFolderCount from note_book2 t1 where t1.edit_status !='2' and t1.user_id=?" : "select t1.*,(select count(1) from note_book2 t2 where t2.p_cid = t1.local_id and ((t2.category !='5' and t2.category !='6') or t2.category is null)) as subFolderCount from note_book2 t1 where t1.edit_status !='2' and t1.user_id=? and ((t1.category !='5' and t1.category !='6') or t1.category is null)";
        if (TextUtils.isEmpty(pcid)) {
            str2 = str3 + " and (t1.p_cid is null or t1.p_cid=?)";
            str = "";
        } else {
            str = pcid;
            str2 = str3 + " and t1.p_cid=?";
        }
        String str4 = str2 + " order by t1.sort";
        String[] strArr = {AccountManager.m97946E().m97969F().getUid(), str};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str4, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str4, strArr), f61868e);
    }

    /* renamed from: z */
    public double m67232z(String noteBookCid) throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String str = String.format("select * from %s where %s = ? and %s != ? and %s = ?", C17342n.f61923d, "p_cid", "edit_status", "user_id");
        String[] strArr = {noteBookCid, "2", AccountManager.m97946E().m97969F().getUid()};
        List<NoteBook> listQuery = query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, strArr), f61869f);
        double sort = 0.0d;
        if (listQuery != null && !listQuery.isEmpty()) {
            for (NoteBook noteBook : listQuery) {
                if (noteBook.getSort() > sort) {
                    sort = noteBook.getSort();
                }
            }
        }
        return sort;
    }

    public C17334f(Context context) {
        super(context);
        this.f61871b = context.getApplicationContext();
        this.f61872c = new C17385s(context.getApplicationContext());
    }

    /* renamed from: A */
    public NoteBook m67174A(String localId) throws SQLiteException {
        Cursor cursorRawQuery;
        NoteBook noteBook = null;
        if (TextUtils.isEmpty(localId)) {
            return null;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String str = String.format("select * from %s where %s = ? and %s != ? and %s = ?", C17342n.f61923d, "p_cid", "edit_status", "user_id");
        String[] strArr = {localId, "2", AccountManager.m97946E().m97969F().getUid()};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorRawQuery = sQLiteDatabaseM163640h.rawQuery(str, strArr);
        } else {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, strArr);
        }
        List<NoteBook> listQuery = query(cursorRawQuery, f61868e);
        if (listQuery != null && !listQuery.isEmpty()) {
            double sort = 0.0d;
            for (NoteBook noteBook2 : listQuery) {
                if (noteBook2.getSort() > sort) {
                    sort = noteBook2.getSort();
                    noteBook = noteBook2;
                }
            }
        }
        return noteBook;
    }

    /* renamed from: C */
    public NoteBook m67176C(String localId) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(localId)) {
            return null;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String str = m67171O() + " and user_id=?";
        String[] strArr = {localId, AccountManager.m97946E().m97969F().getUid()};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(C17342n.f61923d, null, str, strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17342n.f61923d, null, str, strArr, null, null, null);
        }
        return (NoteBook) get(cursorQuery, f61868e);
    }

    /* renamed from: E */
    public List<NoteBook> m67178E(String localId) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(localId)) {
            return null;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {localId, AccountManager.m97946E().m97969F().getUid(), "2"};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(C17342n.f61923d, null, "p_cid=? and user_id=? and edit_status !=?", strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17342n.f61923d, null, "p_cid=? and user_id=? and edit_status !=?", strArr, null, null, null);
        }
        return query(cursorQuery, f61868e);
    }

    /* renamed from: I */
    public NoteBook m67182I(String localId) {
        List<NoteBook> listM67178E;
        if (TextUtils.isEmpty(localId) || (listM67178E = m67178E(localId)) == null || listM67178E.size() != 1) {
            return null;
        }
        NoteBook noteBook = listM67178E.get(0);
        if (noteBook != null && m67192U(noteBook.getCid())) {
            return null;
        }
        return noteBook;
    }

    /* renamed from: R */
    public boolean m67189R(NoteBook noteBook) {
        if (exist(noteBook.getCid())) {
            return m67206h0(noteBook);
        }
        return m67187P(noteBook);
    }

    /* renamed from: S */
    public boolean m67190S(NoteBook noteBook) {
        if (exist(noteBook.getCid())) {
            return m67224q0(noteBook);
        }
        return m67191T(noteBook);
    }

    /* renamed from: Y */
    public boolean m67195Y(SQLiteDatabase db2, NoteBook noteBook) throws SQLiteException {
        int iUpdate;
        String[] strArr = {noteBook.getCid(), "5"};
        if (!C0264s.m968a(db2)) {
            db2.delete(C17346r.f61993d, "notebook_local_id=? and edit_status!=?", strArr);
        } else {
            NBSSQLiteInstrumentation.delete(db2, C17346r.f61993d, "notebook_local_id=? and edit_status!=?", strArr);
        }
        C6335d.m22917b().m22960c("remove noteBook: " + C0133a.m642g(noteBook));
        noteBook.setEditStatus(2);
        ContentValues contentValuesM67209j = m67209j(noteBook);
        List<NoteBook> listM67193V = m67193V(noteBook.getCid(), true);
        if (listM67193V != null && !listM67193V.isEmpty()) {
            Iterator<NoteBook> it = listM67193V.iterator();
            while (it.hasNext()) {
                m67198b0(it.next(), db2);
            }
        }
        String strM67171O = m67171O();
        String[] strArr2 = {noteBook.getCid()};
        if (!C0264s.m968a(db2)) {
            iUpdate = db2.update(C17342n.f61923d, contentValuesM67209j, strM67171O, strArr2);
        } else {
            iUpdate = NBSSQLiteInstrumentation.update(db2, C17342n.f61923d, contentValuesM67209j, strM67171O, strArr2);
        }
        if (iUpdate > 0) {
            return true;
        }
        return false;
    }

    public boolean exist(String localId) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(localId)) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String strM67170N = m67170N();
        String strM67171O = m67171O();
        String[] strArr = {localId};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(strM67170N, null, strM67171O, strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM67170N, null, strM67171O, strArr, null, null, null);
        }
        return exist(cursorQuery);
    }

    /* renamed from: g0 */
    public List<NoteBook> m67204g0(String noteBookCid, String kw2) throws SQLiteException {
        List<NoteBook> listM67194W = m67194W(noteBookCid, TextUtils.isEmpty(noteBookCid));
        if (listM67194W.isEmpty()) {
            return listM67194W;
        }
        ArrayList arrayList = new ArrayList();
        for (NoteBook noteBook : listM67194W) {
            if (!TextUtils.isEmpty(noteBook.getName()) && noteBook.getName().contains(kw2)) {
                arrayList.add(noteBook);
            }
        }
        return arrayList;
    }

    /* renamed from: k0 */
    public void m67212k0() throws InterruptedException, SQLException {
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (TextUtils.isEmpty(uid)) {
            return;
        }
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
        String[] strArr = {uid, ""};
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            sQLiteDatabaseM163641i.execSQL("update note_book2 set user_id=? where user_id=?", strArr);
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163641i, "update note_book2 set user_id=? where user_id=?", strArr);
        }
    }

    /* renamed from: m0 */
    public void m67216m0(SQLiteDatabase db2, NoteBook pNoteBook) {
        List<NoteBook> listM67228v = m67228v(pNoteBook.getCid());
        if (listM67228v != null && !listM67228v.isEmpty()) {
            for (NoteBook noteBook : listM67228v) {
                noteBook.setOpenedState(pNoteBook.getOpenedState());
                noteBook.setFriendsGroupIds(pNoteBook.getFriendsGroupIds());
                noteBook.setCircleGroupIds(pNoteBook.getCircleGroupIds());
                noteBook.setUsersGroupId(pNoteBook.getUsersGroupId());
                noteBook.setDeptIds(pNoteBook.getDeptIds());
                noteBook.setGroupInfos(pNoteBook.getGroupInfos());
                noteBook.setEditStatus(1);
                noteBook.setIntroduce(pNoteBook.getIntroduce());
                noteBook.setUpdateTime(System.currentTimeMillis());
                if (pNoteBook.getCategory() == 5) {
                    noteBook.setCategory(6);
                } else {
                    noteBook.setCategory(pNoteBook.getCategory());
                }
                ContentValues contentValuesM67205h = m67205h(noteBook);
                String strM67171O = m67171O();
                String[] strArr = {noteBook.getCid()};
                if (!C0264s.m968a(db2)) {
                    db2.update(C17342n.f61923d, contentValuesM67205h, strM67171O, strArr);
                } else {
                    NBSSQLiteInstrumentation.update(db2, C17342n.f61923d, contentValuesM67205h, strM67171O, strArr);
                }
                m67216m0(db2, noteBook);
            }
        }
    }

    /* renamed from: w */
    public List<NoteBook> m67229w(String pcid, String kw2) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(pcid)) {
            return m67185L(false, kw2);
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {"2", AccountManager.m97946E().m97969F().getUid(), pcid, "0", "5"};
        String str = "edit_status!=? and user_id=? and p_cid=? and IFNULL(category,?) !=?";
        if (!TextUtils.isEmpty(kw2)) {
            str = "edit_status!=? and user_id=? and p_cid=? and IFNULL(category,?) !=? and name like ?";
            strArr = new String[]{"2", AccountManager.m97946E().m97969F().getUid(), pcid, C34306j.f129810a + kw2 + C34306j.f129810a};
        }
        String[] strArr2 = strArr;
        String str2 = str;
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(C17342n.f61923d, null, str2, strArr2, null, null, "update_time desc");
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17342n.f61923d, null, str2, strArr2, null, null, "update_time desc");
        }
        return query(cursorQuery, f61868e);
    }

    /* renamed from: x */
    public List<NoteBook> m67230x(String pcid) {
        List<NoteBook> listM67228v = m67228v(pcid);
        if (listM67228v != null && !listM67228v.isEmpty()) {
            for (NoteBook noteBook : listM67228v) {
                int iM67181H = m67181H(noteBook.getCid());
                List<NoteBook> listM67230x = m67230x(noteBook.getCid());
                if (listM67230x != null && !listM67230x.isEmpty()) {
                    Iterator<NoteBook> it = listM67230x.iterator();
                    while (it.hasNext()) {
                        iM67181H += it.next().getNumCount();
                    }
                }
                noteBook.setNumCount(iM67181H);
            }
        }
        return listM67228v;
    }
}
