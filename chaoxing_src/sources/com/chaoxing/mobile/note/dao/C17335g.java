package com.chaoxing.mobile.note.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.libhtmleditor.dao.C7679a;
import com.chaoxing.libhtmleditor.dao.C7681c;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.util.C18589g;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import io.noties.markwon.image.C34306j;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import ne.C37914j;
import org.json.JSONArray;
import tg.C40300s;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.dao.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17335g extends C40300s {

    /* renamed from: c */
    public static C17335g f61873c = null;

    /* renamed from: d */
    public static String f61874d = "SqliteNoteDraftDao";

    /* renamed from: e */
    public static final InterfaceC6764d<Note> f61875e = new a();

    /* renamed from: f */
    public static final InterfaceC6764d<Note> f61876f = new b();

    /* renamed from: g */
    public static final InterfaceC6764d<Note> f61877g = new c();

    /* renamed from: b */
    public Context f61878b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.dao.g$a */
    public class a extends AbstractC6762b<Note> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Note mo4261a(Cursor cursor) throws SQLiteException, NumberFormatException {
            double d11;
            Note note = new Note();
            note.setNote_uuid(m24593h(cursor, "note_uuid"));
            note.setContent(m24593h(cursor, "content"));
            note.setTitle(m24593h(cursor, "title"));
            note.setCreateTime(m24591f(cursor, "create_time"));
            note.setUpdateTime(m24591f(cursor, "update_time"));
            note.setCid(m24593h(cursor, "local_id"));
            note.setNotebookCid(m24593h(cursor, "notebook_local_id"));
            note.setVersion(m24590e(cursor, "version_code"));
            note.setEditStatus(m24590e(cursor, "edit_status"));
            note.setTop(m24590e(cursor, "stick"));
            note.setType(m24590e(cursor, "type"));
            try {
                d11 = Double.parseDouble(m24593h(cursor, "sort"));
            } catch (Exception unused) {
                d11 = 0.0d;
            }
            note.setSort(d11);
            note.setEditorId(m24593h(cursor, "editor_data_id"));
            String strM24593h = m24593h(cursor, "attachment");
            if ("null".equals(strM24593h) || TextUtils.isEmpty(strM24593h)) {
                note.setAttachments(null);
            } else {
                try {
                    strM24593h = C18589g.m73075b(strM24593h);
                } catch (UnsupportedEncodingException e11) {
                    e11.printStackTrace();
                }
                note.setAttachments(strM24593h);
            }
            String strM24593h2 = m24593h(cursor, "temp_attachment");
            if ("null".equals(strM24593h2)) {
                note.setTempAttachment_str(null);
            } else {
                note.setTempAttachment_str(strM24593h2);
            }
            note.setRelationId(m24593h(cursor, C17346r.f62012w));
            note.setTag(m24593h(cursor, "tag"));
            note.setIsRtf(m24590e(cursor, "is_rtf"));
            note.setAction(m24590e(cursor, "action"));
            note.setIsNormalSave(m24590e(cursor, "is_normal_save"));
            note.setResourcesType(m24590e(cursor, "resourcesType"));
            note.setResourcesId(m24593h(cursor, "resourcesId"));
            note.setExtension(m24593h(cursor, "extension"));
            note.setDelete(m24590e(cursor, "note_delete"));
            note.setAttachTitles(m24593h(cursor, C17346r.f61985G));
            note.setCategory(m24590e(cursor, "category"));
            note.setCoopResource(m24593h(cursor, C17346r.f61987I));
            note.setIsNewNote(m24590e(cursor, C17346r.f61989K));
            note.setIsCover(m24590e(cursor, C17346r.f61990L));
            note.setAdditionCoopResource(m24593h(cursor, C17346r.f61988J));
            return note;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.dao.g$b */
    public class b extends AbstractC6762b<Note> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Note mo4261a(Cursor cursor) throws SQLiteException, NumberFormatException {
            double d11;
            Note note = new Note();
            note.setNote_uuid(m24593h(cursor, "note_uuid"));
            note.setContent(m24593h(cursor, "content"));
            note.setTitle(m24593h(cursor, "title"));
            note.setCreateTime(m24591f(cursor, "create_time"));
            note.setUpdateTime(m24591f(cursor, "update_time"));
            note.setCid(m24593h(cursor, "local_id"));
            note.setNotebookCid(m24593h(cursor, "notebook_local_id"));
            note.setVersion(m24590e(cursor, "version_code"));
            note.setEditStatus(m24590e(cursor, "edit_status"));
            note.setTop(m24590e(cursor, "stick"));
            note.setType(m24590e(cursor, "type"));
            try {
                d11 = Double.parseDouble(m24593h(cursor, "sort"));
            } catch (Exception unused) {
                d11 = 0.0d;
            }
            note.setSort(d11);
            note.setEditorId(m24593h(cursor, "editor_data_id"));
            String strM24593h = m24593h(cursor, "attachment");
            if (!TextUtils.isEmpty(strM24593h) && !"null".equals(strM24593h)) {
                try {
                    strM24593h = C18589g.m73075b(strM24593h);
                } catch (UnsupportedEncodingException e11) {
                    e11.printStackTrace();
                }
                note.setAttachments(strM24593h);
            }
            if (!TextUtils.isEmpty(strM24593h) && !"null".equals(strM24593h)) {
                note.setAttachment(C37914j.m156011c(strM24593h));
            }
            String strM24593h2 = m24593h(cursor, "temp_attachment");
            if ("null".equals(strM24593h2)) {
                note.setTempAttachment_str(null);
            } else {
                note.setTempAttachment_str(strM24593h2);
            }
            if (!TextUtils.isEmpty(strM24593h2) && !"null".equals(strM24593h2)) {
                note.setTempAttachment(C37914j.m156009a(strM24593h2));
            }
            note.setRelationId(m24593h(cursor, C17346r.f62012w));
            note.setTag(m24593h(cursor, "tag"));
            note.setIsRtf(m24590e(cursor, "is_rtf"));
            note.setAction(m24590e(cursor, "action"));
            note.setIsNormalSave(m24590e(cursor, "is_normal_save"));
            note.setResourcesType(m24590e(cursor, "resourcesType"));
            note.setResourcesId(m24593h(cursor, "resourcesId"));
            note.setExtension(m24593h(cursor, "extension"));
            note.setDelete(m24590e(cursor, "note_delete"));
            note.setIsSync(m24590e(cursor, "is_sync"));
            note.setAttachTitles(m24593h(cursor, C17346r.f61985G));
            note.setCategory(m24590e(cursor, "category"));
            note.setCoopResource(m24593h(cursor, C17346r.f61987I));
            note.setIsNewNote(m24590e(cursor, C17346r.f61989K));
            note.setIsCover(m24590e(cursor, C17346r.f61990L));
            note.setAdditionCoopResource(m24593h(cursor, C17346r.f61988J));
            return note;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.dao.g$c */
    public class c extends AbstractC6762b<Note> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Note mo4261a(Cursor cursor) throws SQLiteException {
            Note note = new Note();
            note.setNote_uuid(m24593h(cursor, "note_uuid"));
            note.setCid(m24593h(cursor, "local_id"));
            return note;
        }
    }

    /* renamed from: C */
    public final boolean m67240C(Note noteInfo, String threadInfo) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                long jCurrentTimeMillis = System.currentTimeMillis();
                AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
                String str = f61874d;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("----insert----time=");
                sb2.append(jCurrentTimeMillis);
                sb2.append("--cid ==");
                sb2.append(noteInfo);
                abstractC6346oM22919d.mo22905d(str, sb2.toString() == null ? "" : noteInfo.getCid());
                if (TextUtils.isEmpty(noteInfo.getCid())) {
                    noteInfo.setCid(UUID.randomUUID().toString());
                }
                if (noteInfo.getCreateTime() <= 0) {
                    noteInfo.setCreateTime(jCurrentTimeMillis);
                }
                noteInfo.setUpdateTime(jCurrentTimeMillis);
                noteInfo.setAction(1);
                z11 = false;
                ContentValues contentValuesM67259i = m67259i(noteInfo, false);
                m67242E(sQLiteDatabaseM163641i, noteInfo, threadInfo);
                boolean zM29082o = noteInfo.getEditorData() != null ? C7681c.m29075k(this.f61878b).m29082o(noteInfo.getEditorData()) : true;
                if (zM29082o) {
                    try {
                        z11 = zM29082o && (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insertOrThrow(C17344p.f61966O, null, contentValuesM67259i) : NBSSQLiteInstrumentation.insertOrThrow(sQLiteDatabaseM163641i, C17344p.f61966O, null, contentValuesM67259i)) > 0;
                    } catch (Exception e11) {
                        C6335d.m22917b().m22960c("----SqliteNoteDraftDao-----insert===" + e11.getMessage());
                    }
                } else {
                    z11 = zM29082o;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m67241D(Note noteInfo) {
        boolean zM29082o;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                long jCurrentTimeMillis = System.currentTimeMillis();
                AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
                String str = f61874d;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("----insert4Trans----time=");
                sb2.append(jCurrentTimeMillis);
                sb2.append("--cid ==");
                sb2.append(noteInfo);
                abstractC6346oM22919d.mo22909i(str, sb2.toString() == null ? "" : noteInfo.getCid());
                if (TextUtils.isEmpty(noteInfo.getCid())) {
                    noteInfo.setCid(UUID.randomUUID().toString());
                }
                if (noteInfo.getCreateTime() <= 0) {
                    noteInfo.setCreateTime(jCurrentTimeMillis);
                }
                noteInfo.setUpdateTime(jCurrentTimeMillis);
                if (noteInfo.getEditStatus() != 5) {
                    noteInfo.setEditStatus(3);
                }
                boolean z11 = true;
                noteInfo.setAction(1);
                ContentValues contentValuesM67261k = m67261k(noteInfo, false);
                zM29082o = noteInfo.getEditorData() != null ? C7681c.m29075k(this.f61878b).m29082o(noteInfo.getEditorData()) : true;
                if (zM29082o) {
                    if (zM29082o) {
                        if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C17344p.f61966O, null, contentValuesM67261k) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C17344p.f61966O, null, contentValuesM67261k)) > 0) {
                        }
                        zM29082o = z11;
                    } else {
                        z11 = false;
                        zM29082o = z11;
                    }
                }
            } finally {
            }
        }
        return zM29082o;
    }

    /* renamed from: E */
    public final boolean m67242E(SQLiteDatabase db2, Note note, String threadInfo) {
        try {
            m67257g(db2);
            ContentValues contentValuesM67259i = m67259i(note, false);
            contentValuesM67259i.put("version_code", Integer.valueOf(note.getVersion()));
            contentValuesM67259i.put("update_time", Long.valueOf(System.currentTimeMillis()));
            contentValuesM67259i.put(C17347s.f62017P, threadInfo);
            return (!C0264s.m968a(db2) ? db2.insert(C17347s.f62016O, null, contentValuesM67259i) : NBSSQLiteInstrumentation.insert(db2, C17347s.f62016O, null, contentValuesM67259i)) > 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().mo22907e(f61874d, "insertNoteHis error:" + e11.getMessage());
            return false;
        }
    }

    /* renamed from: G */
    public boolean m67244G(Note noteInfo, String threadInfo) {
        synchronized (this) {
            try {
                if (exist(noteInfo.getCid())) {
                    return m67253P(noteInfo, true, threadInfo);
                }
                return m67240C(noteInfo, threadInfo);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: H */
    public boolean m67245H(Note note) {
        synchronized (this) {
            try {
                if (exist(note.getCid())) {
                    return m67254Q(note, true);
                }
                return m67241D(note);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: I */
    public boolean m67246I(Note noteInfo) {
        if (noteInfo == null) {
            return false;
        }
        noteInfo.setDelete(1);
        noteInfo.setEditStatus(5);
        noteInfo.setIsSync(0);
        C6335d.m22919d().mo22905d("SqliteNoteDraftDao", "----remove--cid ==" + noteInfo.getCid());
        return m67243F(noteInfo);
    }

    /* renamed from: K */
    public boolean m67248K() {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
                String strM67236A = m67236A();
                String[] strArr = {AccountManager.m97946E().m97969F().getUid()};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.delete(C17344p.f61966O, strM67236A, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163640h, C17344p.f61966O, strM67236A, strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: L */
    public boolean m67249L(Note noteInfo) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                if (!TextUtils.isEmpty(noteInfo.getEditorId())) {
                    C7681c.m29075k(this.f61878b).m29083p(noteInfo.getEditorId());
                }
                String strM67237B = m67237B();
                String[] strArr = {noteInfo.getCid()};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C17344p.f61966O, strM67237B, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C17344p.f61966O, strM67237B, strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: O */
    public boolean m67252O(Note noteInfo, boolean changeContent) {
        return m67253P(noteInfo, changeContent, null);
    }

    /* renamed from: P */
    public boolean m67253P(Note noteInfo, boolean changeContent, String threadInfo) {
        synchronized (this) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
                String str = f61874d;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("----update----time=");
                sb2.append(jCurrentTimeMillis);
                sb2.append("--cid ==");
                sb2.append(noteInfo);
                abstractC6346oM22919d.mo22905d(str, sb2.toString() == null ? "" : noteInfo.getCid());
                boolean z11 = false;
                if (m67270u(noteInfo.getCid()) == null) {
                    return false;
                }
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                if (noteInfo.getCreateTime() <= 0) {
                    noteInfo.setCreateTime(jCurrentTimeMillis);
                }
                if (changeContent || noteInfo.getUpdateTime() <= 0) {
                    noteInfo.setUpdateTime(jCurrentTimeMillis);
                }
                ContentValues contentValuesM67260j = m67260j(noteInfo, false, changeContent);
                boolean zM29082o = (noteInfo.getEditorData() == null || !changeContent) ? true : C7681c.m29075k(this.f61878b).m29082o(noteInfo.getEditorData());
                m67242E(sQLiteDatabaseM163641i, noteInfo, threadInfo);
                if (zM29082o) {
                    if (zM29082o) {
                        String strM67237B = m67237B();
                        String[] strArr = {noteInfo.getCid()};
                        if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17344p.f61966O, contentValuesM67260j, strM67237B, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17344p.f61966O, contentValuesM67260j, strM67237B, strArr)) > 0) {
                            z11 = true;
                        }
                    }
                    zM29082o = z11;
                }
                return zM29082o;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: Q */
    public boolean m67254Q(Note noteInfo, boolean changeContent) {
        synchronized (this) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
                String str = f61874d;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("----update4Trans----time=");
                sb2.append(jCurrentTimeMillis);
                sb2.append("--cid ==");
                sb2.append(noteInfo);
                abstractC6346oM22919d.mo22909i(str, sb2.toString() == null ? "" : noteInfo.getCid());
                Note noteM67270u = m67270u(noteInfo.getCid());
                boolean z11 = false;
                if (noteM67270u == null) {
                    return false;
                }
                if (noteInfo.equals(noteM67270u)) {
                    return true;
                }
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                noteInfo.setAction(1);
                if (noteInfo.getEditStatus() == 0) {
                    if (changeContent) {
                        noteInfo.setEditStatus(1);
                        noteInfo.setAction(1);
                    } else {
                        noteInfo.setEditStatus(4);
                        noteInfo.setAction(0);
                    }
                }
                if (noteInfo.getCreateTime() <= 0) {
                    noteInfo.setCreateTime(jCurrentTimeMillis);
                }
                if (changeContent || noteInfo.getUpdateTime() <= 0) {
                    noteInfo.setUpdateTime(jCurrentTimeMillis);
                }
                ContentValues contentValuesM67260j = m67260j(noteInfo, false, changeContent);
                boolean zM29082o = (noteInfo.getEditorData() == null || !changeContent) ? true : C7681c.m29075k(this.f61878b).m29082o(noteInfo.getEditorData());
                if (zM29082o) {
                    if (zM29082o) {
                        String strM67237B = m67237B();
                        String[] strArr = {noteInfo.getCid()};
                        if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17344p.f61966O, contentValuesM67260j, strM67237B, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17344p.f61966O, contentValuesM67260j, strM67237B, strArr)) > 0) {
                            z11 = true;
                        }
                    }
                    zM29082o = z11;
                }
                return zM29082o;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: R */
    public boolean m67255R(Note noteInfo) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                ContentValues contentValues = new ContentValues();
                contentValues.put(C17346r.f61985G, noteInfo.getAttachTitles());
                String strM67237B = m67237B();
                String[] strArr = {noteInfo.getCid()};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17344p.f61966O, contentValues, strM67237B, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17344p.f61966O, contentValues, strM67237B, strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: S */
    public boolean m67256S(int isSync, String noteCid) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                ContentValues contentValuesM67262l = m67262l(isSync);
                String strM67237B = m67237B();
                String[] strArr = {noteCid};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17344p.f61966O, contentValuesM67262l, strM67237B, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17344p.f61966O, contentValuesM67262l, strM67237B, strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: h */
    public boolean m67258h() {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
                String[] strArr = {"5"};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.delete(C17344p.f61966O, "edit_status != ?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163640h, C17344p.f61966O, "edit_status != ?", strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: i */
    public final ContentValues m67259i(Note noteInfo, boolean sync) {
        return m67260j(noteInfo, sync, true);
    }

    /* renamed from: A */
    private String m67236A() {
        return "user_id = ?";
    }

    /* renamed from: B */
    private String m67237B() {
        return "local_id = ?";
    }

    /* renamed from: p */
    public static synchronized C17335g m67238p(Context context) {
        try {
            if (f61873c == null) {
                f61873c = new C17335g(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f61873c;
    }

    /* renamed from: z */
    private String m67239z() {
        return C17344p.f61966O;
    }

    /* renamed from: F */
    public boolean m67243F(Note noteInfo) {
        if (noteInfo == null) {
            return false;
        }
        if (TextUtils.isEmpty(noteInfo.getNote_uuid())) {
            if (TextUtils.isEmpty(noteInfo.getCid())) {
                String string = UUID.randomUUID().toString();
                noteInfo.setNote_uuid(string);
                noteInfo.setCid(string);
            } else {
                noteInfo.setNote_uuid(noteInfo.getCid());
            }
        }
        return m67244G(noteInfo, null);
    }

    /* renamed from: M */
    public List<Note> m67250M(String kw2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String str = C34306j.f129810a + kw2 + C34306j.f129810a;
        String[] strArr = {str, str, "5", AccountManager.m97946E().m97969F().getUid()};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17344p.f61966O, null, "(title like ? or content like ? or attachTitles like ?) and edit_status = ? and user_id =?", strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17344p.f61966O, null, "(title like ? or content like ? or attachTitles like ?) and edit_status = ? and user_id =?", strArr, null, null, "update_time desc");
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return query(cursorQuery, f61875e);
    }

    /* renamed from: N */
    public List<Note> m67251N(String kw2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String str = C34306j.f129810a + kw2 + C34306j.f129810a;
        String[] strArr = {str, str, "5", AccountManager.m97946E().m97969F().getUid(), "2"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17344p.f61966O, null, "(title like ? or content like ? or attachTitles like ?) and edit_status = ? and user_id =? and category = ?", strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17344p.f61966O, null, "(title like ? or content like ? or attachTitles like ?) and edit_status = ? and user_id =? and category = ?", strArr, null, null, "update_time desc");
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return query(cursorQuery, f61875e);
    }

    /* renamed from: g */
    public final void m67257g(SQLiteDatabase db2) {
        try {
            Cursor cursorRawQuery = !C0264s.m968a(db2) ? db2.rawQuery("select min(update_time) from note_his", null) : NBSSQLiteInstrumentation.rawQuery(db2, "select min(update_time) from note_his", null);
            long j11 = cursorRawQuery.moveToNext() ? cursorRawQuery.getLong(0) : 0L;
            cursorRawQuery.close();
            if (j11 > 0 && j11 < System.currentTimeMillis() - 1036800000) {
                String str = "update_time<" + (System.currentTimeMillis() - 864000000);
                if (C0264s.m968a(db2)) {
                    NBSSQLiteInstrumentation.delete(db2, C17347s.f62016O, str, null);
                } else {
                    db2.delete(C17347s.f62016O, str, null);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().mo22907e(f61874d, "checkNoteHis error:" + e11.getMessage());
        }
    }

    /* renamed from: j */
    public final ContentValues m67260j(Note noteInfo, boolean sync, boolean changeContent) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("notebook_local_id", noteInfo.getNotebookCid());
        if (changeContent) {
            contentValues.put("content", noteInfo.getContent());
            contentValues.put("title", noteInfo.getTitle());
            String attachments = noteInfo.getAttachments();
            if (!TextUtils.isEmpty(attachments)) {
                try {
                    attachments = C18589g.m73074a(attachments);
                } catch (UnsupportedEncodingException e11) {
                    e11.printStackTrace();
                }
            }
            contentValues.put("attachment", attachments);
        }
        ArrayList<Attachment> attachment = noteInfo.getAttachment();
        if (attachment != null && !attachment.isEmpty() && TextUtils.isEmpty(noteInfo.getAttachTitles())) {
            JSONArray jSONArray = new JSONArray();
            Iterator<Attachment> it = attachment.iterator();
            while (it.hasNext()) {
                String strM31747b = C8280a.m31747b(it.next());
                if (!TextUtils.isEmpty(strM31747b)) {
                    jSONArray.put(strM31747b);
                }
            }
            if (jSONArray.length() > 0) {
                noteInfo.setAttachTitles(jSONArray.toString());
            }
        }
        contentValues.put("local_id", noteInfo.getCid());
        contentValues.put("edit_status", Integer.valueOf(noteInfo.getEditStatus()));
        contentValues.put("stick", Integer.valueOf(noteInfo.getTop()));
        contentValues.put("type", Integer.valueOf(noteInfo.getType()));
        contentValues.put("user_id", AccountManager.m97946E().m97969F().getUid());
        contentValues.put("create_time", Long.valueOf(noteInfo.getCreateTime()));
        contentValues.put("update_time", Long.valueOf(noteInfo.getUpdateTime()));
        contentValues.put("sort", String.valueOf(noteInfo.getSort()));
        contentValues.put("temp_attachment", noteInfo.getTempAttachment_str());
        contentValues.put(C17346r.f62012w, noteInfo.getRelationId());
        contentValues.put("tag", noteInfo.getTag());
        contentValues.put("is_rtf", Integer.valueOf(noteInfo.getIsRtf()));
        contentValues.put("action", Integer.valueOf(noteInfo.getAction()));
        contentValues.put("editor_data_id", noteInfo.getEditorId());
        if (sync) {
            contentValues.put("version_code", Integer.valueOf(noteInfo.getVersion()));
        }
        contentValues.put("is_normal_save", Integer.valueOf(noteInfo.getIsNormalSave()));
        contentValues.put("resourcesType", Integer.valueOf(noteInfo.getResourcesType()));
        contentValues.put("resourcesId", noteInfo.getResourcesId());
        contentValues.put("extension", noteInfo.getExtension());
        contentValues.put("transInfo", noteInfo.getTransInfo());
        contentValues.put("note_delete", Integer.valueOf(noteInfo.getDelete()));
        contentValues.put("note_uuid", noteInfo.getNote_uuid());
        contentValues.put("is_sync", Integer.valueOf(noteInfo.getIsSync()));
        contentValues.put(C17346r.f61985G, noteInfo.getAttachTitles());
        contentValues.put("category", Integer.valueOf(noteInfo.getCategory()));
        contentValues.put(C17346r.f61987I, noteInfo.getCoopResource());
        contentValues.put(C17346r.f61989K, Integer.valueOf(noteInfo.getIsNewNote()));
        contentValues.put(C17346r.f61990L, Integer.valueOf(noteInfo.getIsCover()));
        contentValues.put(C17346r.f61988J, noteInfo.getAdditionCoopResource());
        return contentValues;
    }

    /* renamed from: k */
    public final ContentValues m67261k(Note noteInfo, boolean sync) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("notebook_local_id", noteInfo.getNotebookCid());
        contentValues.put("content", noteInfo.getContent());
        contentValues.put("title", noteInfo.getTitle());
        String attachments = noteInfo.getAttachments();
        if (!TextUtils.isEmpty(attachments)) {
            try {
                attachments = C18589g.m73074a(attachments);
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
        }
        ArrayList<Attachment> attachment = noteInfo.getAttachment();
        if (attachment != null && !attachment.isEmpty() && TextUtils.isEmpty(noteInfo.getAttachTitles())) {
            JSONArray jSONArray = new JSONArray();
            Iterator<Attachment> it = attachment.iterator();
            while (it.hasNext()) {
                String strM31747b = C8280a.m31747b(it.next());
                if (!TextUtils.isEmpty(strM31747b)) {
                    jSONArray.put(strM31747b);
                }
            }
            if (jSONArray.length() > 0) {
                noteInfo.setAttachTitles(jSONArray.toString());
            }
        }
        contentValues.put("attachment", attachments);
        contentValues.put("local_id", noteInfo.getCid());
        contentValues.put("edit_status", Integer.valueOf(noteInfo.getEditStatus()));
        contentValues.put("stick", Integer.valueOf(noteInfo.getTop()));
        contentValues.put("type", Integer.valueOf(noteInfo.getType()));
        contentValues.put("user_id", noteInfo.getUserId());
        contentValues.put("create_time", Long.valueOf(noteInfo.getCreateTime()));
        contentValues.put("update_time", Long.valueOf(noteInfo.getUpdateTime()));
        contentValues.put("sort", String.valueOf(noteInfo.getSort()));
        contentValues.put("temp_attachment", noteInfo.getTempAttachment_str());
        contentValues.put(C17346r.f62012w, noteInfo.getRelationId());
        contentValues.put("tag", noteInfo.getTag());
        contentValues.put("is_rtf", Integer.valueOf(noteInfo.getIsRtf()));
        contentValues.put("action", Integer.valueOf(noteInfo.getAction()));
        contentValues.put("editor_data_id", noteInfo.getEditorId());
        if (sync) {
            contentValues.put("version_code", Integer.valueOf(noteInfo.getVersion()));
        }
        contentValues.put("is_normal_save", Integer.valueOf(noteInfo.getIsNormalSave()));
        contentValues.put("resourcesType", Integer.valueOf(noteInfo.getResourcesType()));
        contentValues.put("resourcesId", noteInfo.getResourcesId());
        contentValues.put("extension", noteInfo.getExtension());
        contentValues.put("transInfo", noteInfo.getTransInfo());
        contentValues.put(C17346r.f61985G, noteInfo.getAttachTitles());
        contentValues.put("category", Integer.valueOf(noteInfo.getCategory()));
        contentValues.put(C17346r.f61987I, noteInfo.getCoopResource());
        contentValues.put(C17346r.f61989K, Integer.valueOf(noteInfo.getIsNewNote()));
        contentValues.put(C17346r.f61990L, Integer.valueOf(noteInfo.getIsCover()));
        contentValues.put(C17346r.f61988J, noteInfo.getAdditionCoopResource());
        return contentValues;
    }

    /* renamed from: l */
    public final ContentValues m67262l(int isSync) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_sync", Integer.valueOf(isSync));
        return contentValues;
    }

    /* renamed from: n */
    public List<Note> m67264n() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getUid()};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17344p.f61966O, null, "user_id =?", strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17344p.f61966O, null, "user_id =?", strArr, null, null, "update_time desc");
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return query(cursorQuery, f61875e);
    }

    /* renamed from: o */
    public List<Note> m67265o() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {"1", "5", AccountManager.m97946E().m97969F().getUid(), "2"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17344p.f61966O, null, "note_delete != ? and edit_status = ? and user_id =? and category = ?", strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17344p.f61966O, null, "note_delete != ? and edit_status = ? and user_id =? and category = ?", strArr, null, null, "update_time desc");
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return query(cursorQuery, f61875e);
    }

    /* renamed from: q */
    public List<Note> m67266q(int editStatus) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {"1", editStatus + "", AccountManager.m97946E().m97969F().getUid()};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17344p.f61966O, null, "note_delete != ? and edit_status = ? and user_id =?", strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17344p.f61966O, null, "note_delete != ? and edit_status = ? and user_id =?", strArr, null, null, "update_time desc");
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return query(cursorQuery, f61875e);
    }

    /* renamed from: r */
    public List<Note> m67267r(int editStatus, String relation_id) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {"1", editStatus + "", AccountManager.m97946E().m97969F().getUid(), relation_id};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17344p.f61966O, null, "note_delete != ? and edit_status = ? and user_id =? and relation_id =?", strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17344p.f61966O, null, "note_delete != ? and edit_status = ? and user_id =? and relation_id =?", strArr, null, null, "update_time desc");
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return query(cursorQuery, f61875e);
    }

    /* renamed from: s */
    public List<Note> m67268s(int editStatus, String cid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {editStatus + "", AccountManager.m97946E().m97969F().getUid(), cid};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17344p.f61966O, null, "edit_status = ? and user_id =? and local_id =?", strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17344p.f61966O, null, "edit_status = ? and user_id =? and local_id =?", strArr, null, null, "update_time desc");
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return query(cursorQuery, f61875e);
    }

    /* renamed from: t */
    public int m67269t(int editStatus) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {"1", editStatus + "", AccountManager.m97946E().m97969F().getUid()};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17344p.f61966O, null, "note_delete != ? and edit_status = ? and user_id =?", strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17344p.f61966O, null, "note_delete != ? and edit_status = ? and user_id =?", strArr, null, null, "update_time desc"), f61877g).size();
    }

    /* renamed from: u */
    public Note m67270u(String localId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (uid == null) {
            uid = "";
        }
        String str = m67237B() + "and user_id =?";
        String[] strArr = {localId, uid};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17344p.f61966O, null, str, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17344p.f61966O, null, str, strArr, null, null, null);
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        Note note = (Note) get(cursorQuery, f61876f);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        if (note != null && !TextUtils.isEmpty(note.getEditorId())) {
            note.setEditorData(C7681c.m29075k(this.f61878b).m29080j(note.getEditorId()));
        }
        return note;
    }

    /* renamed from: v */
    public Note m67271v(String localId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (uid == null) {
            uid = "";
        }
        String str = m67237B() + "and user_id =? and note_delete !=?";
        String[] strArr = {localId, uid, "1"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17344p.f61966O, null, str, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17344p.f61966O, null, str, strArr, null, null, null);
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        Note note = (Note) get(cursorQuery, f61876f);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        if (note != null && !TextUtils.isEmpty(note.getEditorId())) {
            note.setEditorData(C7681c.m29075k(this.f61878b).m29080j(note.getEditorId()));
        }
        return note;
    }

    /* renamed from: w */
    public List<Note> m67272w() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {"1", "1", "5", AccountManager.m97946E().m97969F().getUid()};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17344p.f61966O, null, "(is_sync != ? or note_delete = ?)and edit_status = ? and user_id =?", strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17344p.f61966O, null, "(is_sync != ? or note_delete = ?)and edit_status = ? and user_id =?", strArr, null, null, "update_time desc");
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return query(cursorQuery, f61875e);
    }

    /* renamed from: x */
    public List<Note> m67273x() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {"5", AccountManager.m97946E().m97969F().getUid(), "1", "1", "2"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17344p.f61966O, null, "edit_status = ? and user_id =? and is_normal_save =? and note_delete !=? and category !=?", strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17344p.f61966O, null, "edit_status = ? and user_id =? and is_normal_save =? and note_delete !=? and category !=?", strArr, null, null, "update_time desc");
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return query(cursorQuery, f61875e);
    }

    /* renamed from: y */
    public int m67274y(int editStatus) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {"1", editStatus + "", AccountManager.m97946E().m97969F().getUid(), "2"};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17344p.f61966O, null, "note_delete != ? and edit_status = ? and user_id =? and category =?", strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17344p.f61966O, null, "note_delete != ? and edit_status = ? and user_id =? and category =?", strArr, null, null, "update_time desc"), f61877g).size();
    }

    public C17335g(Context context) {
        super(context);
        this.f61878b = context;
    }

    /* renamed from: J */
    public boolean m67247J(String noteCid) {
        Note noteM67270u = m67270u(noteCid);
        if (noteM67270u == null) {
            return false;
        }
        return m67249L(noteM67270u);
    }

    public boolean exist(String localId) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(localId)) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String strM67239z = m67239z();
        String[] strArr = {"rowid"};
        String strM67237B = m67237B();
        String[] strArr2 = {localId};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(strM67239z, strArr, strM67237B, strArr2, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM67239z, strArr, strM67237B, strArr2, null, null, null);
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
                                sQLiteDatabaseM163641i.delete(C17344p.f61966O, "rowid=?", strArr3);
                            } else {
                                NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C17344p.f61966O, "rowid=?", strArr3);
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

    /* renamed from: m */
    public boolean m67263m(String localId, SQLiteDatabase db2) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(localId)) {
            return false;
        }
        String strM67239z = m67239z();
        String strM67237B = m67237B();
        String[] strArr = {localId};
        if (!C0264s.m968a(db2)) {
            cursorQuery = db2.query(strM67239z, null, strM67237B, strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(db2, strM67239z, null, strM67237B, strArr, null, null, null);
        }
        return exist(cursorQuery);
    }
}
