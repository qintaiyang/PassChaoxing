package com.chaoxing.mobile.note.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.note.NoteGroup;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import tg.C40300s;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.dao.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17336h extends C40300s {

    /* renamed from: b */
    public static C17336h f61879b;

    /* renamed from: c */
    public static final InterfaceC6764d<NoteGroup> f61880c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.dao.h$a */
    public class a extends AbstractC6762b<NoteGroup> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public NoteGroup mo4261a(Cursor cursor) throws SQLiteException {
            NoteGroup noteGroup = new NoteGroup();
            noteGroup.setId(m24590e(cursor, "id"));
            noteGroup.setPuid(m24593h(cursor, "puid"));
            noteGroup.setGroupId(m24593h(cursor, "group_id"));
            noteGroup.setName(m24593h(cursor, "name"));
            return noteGroup;
        }
    }

    /* renamed from: k */
    public final boolean m67282k(NoteGroup noteGroup) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                ContentValues contentValuesM67280g = m67280g(noteGroup);
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C17345q.f61972d, null, contentValuesM67280g) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C17345q.f61972d, null, contentValuesM67280g)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: l */
    public boolean m67283l(NoteGroup noteGroup) {
        synchronized (this) {
            try {
                if (exist(noteGroup.getPuid())) {
                    return m67284m(noteGroup);
                }
                return m67282k(noteGroup);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: m */
    public boolean m67284m(NoteGroup noteGroup) {
        synchronized (this) {
            try {
                if (m67281i(noteGroup.getPuid()) == null) {
                    return false;
                }
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                ContentValues contentValuesM67280g = m67280g(noteGroup);
                String strM67279j = m67279j();
                String[] strArr = {noteGroup.getPuid()};
                return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17345q.f61972d, contentValuesM67280g, strM67279j, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17345q.f61972d, contentValuesM67280g, strM67279j, strArr)) > 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: h */
    public static synchronized C17336h m67278h(Context context) {
        try {
            if (f61879b == null) {
                f61879b = new C17336h(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f61879b;
    }

    /* renamed from: j */
    private String m67279j() {
        return "puid = ?";
    }

    /* renamed from: g */
    public final ContentValues m67280g(NoteGroup noteInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(noteInfo.getId()));
        contentValues.put("puid", noteInfo.getPuid());
        contentValues.put("group_id", noteInfo.getGroupId());
        contentValues.put("name", noteInfo.getName());
        return contentValues;
    }

    /* renamed from: i */
    public NoteGroup m67281i(String puid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String strM67279j = m67279j();
        String[] strArr = {puid};
        return (NoteGroup) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17345q.f61972d, null, strM67279j, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17345q.f61972d, null, strM67279j, strArr, null, null, null), f61880c);
    }

    public C17336h(Context context) {
        super(context);
    }

    public boolean exist(String puid) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(puid)) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {"rowid"};
        String strM67279j = m67279j();
        String[] strArr2 = {puid};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(C17345q.f61972d, strArr, strM67279j, strArr2, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17345q.f61972d, strArr, strM67279j, strArr2, null, null, null);
        }
        try {
            try {
                int count = cursorQuery.getCount();
                if (count == 0) {
                    cursorQuery.close();
                    return false;
                }
                if (count > 1) {
                    SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                    int i11 = 0;
                    while (cursorQuery.moveToNext()) {
                        if (i11 < count - 1) {
                            String[] strArr3 = {cursorQuery.getLong(0) + ""};
                            if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
                                sQLiteDatabaseM163641i.delete(C17345q.f61972d, "rowid=?", strArr3);
                            } else {
                                NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C17345q.f61972d, "rowid=?", strArr3);
                            }
                        }
                        i11++;
                    }
                }
                cursorQuery.close();
                return true;
            } catch (Exception e11) {
                e11.printStackTrace();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return false;
            }
        } catch (Throwable th2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th2;
        }
    }
}
