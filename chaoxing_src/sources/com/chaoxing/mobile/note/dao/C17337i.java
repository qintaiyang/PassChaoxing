package com.chaoxing.mobile.note.dao;

import ae.C0133a;
import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.text.TextUtils;
import androidx.activity.C0264s;
import bw.C3030c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.libhtmleditor.dao.C7679a;
import com.chaoxing.libhtmleditor.dao.C7680b;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.util.C18589g;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import io.noties.markwon.image.C34306j;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import ne.C37914j;
import org.json.JSONArray;
import tg.C40300s;
import tg.C40302u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.dao.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17337i extends C40300s {

    /* renamed from: d */
    public static C17337i f61881d = null;

    /* renamed from: e */
    public static String f61882e = "SqliteNoteInfoDao";

    /* renamed from: f */
    public static final InterfaceC6764d<Note> f61883f = new a();

    /* renamed from: g */
    public static final InterfaceC6764d<Note> f61884g = new b();

    /* renamed from: h */
    public static final InterfaceC6764d<Note> f61885h = new c();

    /* renamed from: i */
    public static final InterfaceC6764d<Note> f61886i = new d();

    /* renamed from: b */
    public C40302u f61887b;

    /* renamed from: c */
    public Context f61888c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.dao.i$a */
    public class a extends AbstractC6762b<Note> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Note mo4261a(Cursor cursor) throws SQLiteException, NumberFormatException {
            double d11;
            Note note = new Note();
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
            note.setTransInfo(m24593h(cursor, "transInfo"));
            note.setUserId(m24593h(cursor, "user_id"));
            note.setCategory(m24590e(cursor, "category"));
            note.setAttachTitles(m24593h(cursor, C17346r.f61985G));
            note.setHejiCid(m24593h(cursor, C17346r.f61986H));
            note.setCoopResource(m24593h(cursor, C17346r.f61987I));
            note.setIsNewNote(m24590e(cursor, C17346r.f61989K));
            note.setIsCover(m24590e(cursor, C17346r.f61990L));
            note.setAdditionCoopResource(m24593h(cursor, C17346r.f61988J));
            return note;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.dao.i$b */
    public class b extends AbstractC6762b<Note> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Note mo4261a(Cursor cursor) throws SQLiteException, NumberFormatException {
            double d11;
            Note note = new Note();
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
            note.setTransInfo(m24593h(cursor, "transInfo"));
            note.setUserId(m24593h(cursor, "user_id"));
            note.setCategory(m24590e(cursor, "category"));
            note.setAttachTitles(m24593h(cursor, C17346r.f61985G));
            note.setHejiCid(m24593h(cursor, C17346r.f61986H));
            note.setCoopResource(m24593h(cursor, C17346r.f61987I));
            note.setIsNewNote(m24590e(cursor, C17346r.f61989K));
            note.setIsCover(m24590e(cursor, C17346r.f61990L));
            note.setAdditionCoopResource(m24593h(cursor, C17346r.f61988J));
            return note;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.dao.i$c */
    public class c extends AbstractC6762b<Note> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Note mo4261a(Cursor cursor) throws SQLiteException, NumberFormatException {
            double d11;
            Note note = new Note();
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
            note.setTransInfo(m24593h(cursor, "transInfo"));
            note.setUserId(m24593h(cursor, "user_id"));
            note.setCategory(m24590e(cursor, "category"));
            note.setAttachTitles(m24593h(cursor, C17346r.f61985G));
            note.setHejiCid(m24593h(cursor, C17346r.f61986H));
            note.setCoopResource(m24593h(cursor, C17346r.f61987I));
            note.setIsNewNote(m24590e(cursor, C17346r.f61989K));
            note.setIsCover(m24590e(cursor, C17346r.f61990L));
            note.setAdditionCoopResource(m24593h(cursor, C17346r.f61988J));
            return note;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.dao.i$d */
    public class d extends AbstractC6762b<Note> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Note mo4261a(Cursor cursor) throws SQLiteException, NumberFormatException {
            double d11;
            Note note = new Note();
            note.setCid(m24593h(cursor, "local_id"));
            try {
                d11 = Double.parseDouble(m24593h(cursor, "sort"));
            } catch (Exception unused) {
                d11 = 0.0d;
            }
            note.setSort(d11);
            return note;
        }
    }

    /* renamed from: D */
    private boolean m67288D(Note noteInfo, String threadInfo) {
        synchronized (this) {
            boolean z11 = false;
            if (noteInfo == null) {
                return false;
            }
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                if (TextUtils.isEmpty(noteInfo.getCid())) {
                    noteInfo.setCid(UUID.randomUUID().toString());
                }
                if (noteInfo.getCreateTime() <= 0) {
                    noteInfo.setCreateTime(System.currentTimeMillis());
                }
                noteInfo.setUpdateTime(System.currentTimeMillis());
                noteInfo.setAction(1);
                ContentValues contentValuesM67291i = m67291i(noteInfo, false);
                m67289E(sQLiteDatabaseM163641i, noteInfo, threadInfo);
                boolean zM29070o = noteInfo.getEditorData() != null ? C7680b.m29062k(this.f61888c).m29070o(noteInfo.getEditorData()) : true;
                if (zM29070o) {
                    long jInsertOrThrow = !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insertOrThrow(C17346r.f61993d, null, contentValuesM67291i) : NBSSQLiteInstrumentation.insertOrThrow(sQLiteDatabaseM163641i, C17346r.f61993d, null, contentValuesM67291i);
                    if (zM29070o && jInsertOrThrow > 0) {
                        z11 = true;
                    }
                } else {
                    z11 = zM29070o;
                }
            } catch (Exception e11) {
                C6335d.m22917b().m22960c("----SqliteNoteInfoDao-----insert===" + e11.getMessage());
            }
            return z11;
        }
    }

    /* renamed from: E */
    private boolean m67289E(SQLiteDatabase db2, Note note, String threadInfo) {
        try {
            m67290g(db2);
            ContentValues contentValuesM67291i = m67291i(note, false);
            contentValuesM67291i.put("version_code", Integer.valueOf(note.getVersion()));
            contentValuesM67291i.put("update_time", Long.valueOf(System.currentTimeMillis()));
            contentValuesM67291i.put(C17347s.f62017P, threadInfo);
            return (!C0264s.m968a(db2) ? db2.insert(C17347s.f62016O, null, contentValuesM67291i) : NBSSQLiteInstrumentation.insert(db2, C17347s.f62016O, null, contentValuesM67291i)) > 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().mo22907e(f61882e, "insertNoteHis error:" + e11.getMessage());
            return false;
        }
    }

    /* renamed from: i */
    private ContentValues m67291i(Note noteInfo, boolean sync) {
        return m67292j(noteInfo, sync, true);
    }

    /* renamed from: F */
    public boolean m67295F(Note noteInfo) {
        return m67296G(noteInfo, null);
    }

    /* renamed from: G */
    public boolean m67296G(Note noteInfo, String threadInfo) {
        synchronized (this) {
            try {
                if (exist(noteInfo.getCid())) {
                    return m67312W(noteInfo, true, threadInfo);
                }
                return m67288D(noteInfo, threadInfo);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: J */
    public final boolean m67299J(Note noteInfo) {
        long jInsert;
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                if (noteInfo.getCreateTime() <= 0) {
                    noteInfo.setCreateTime(System.currentTimeMillis());
                }
                noteInfo.setEditStatus(0);
                ContentValues contentValuesM67291i = m67291i(noteInfo, true);
                if (noteInfo.getEditorData() != null) {
                    C7680b.m29062k(this.f61888c).m29070o(noteInfo.getEditorData());
                }
                m67289E(sQLiteDatabaseM163641i, noteInfo, null);
                try {
                    jInsert = !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C17346r.f61993d, null, contentValuesM67291i) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C17346r.f61993d, null, contentValuesM67291i);
                } catch (Exception e11) {
                    C6335d.m22917b().m22960c("----SqliteNoteInfoDao-----insertSync===" + e11.getMessage());
                    jInsert = -1;
                }
                z11 = jInsert > 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    /* renamed from: K */
    public final boolean m67300K(Note noteInfo, SQLiteDatabase db2) {
        long jInsert;
        if (db2 == null) {
            return false;
        }
        if (noteInfo.getCreateTime() <= 0) {
            noteInfo.setCreateTime(System.currentTimeMillis());
        }
        noteInfo.setEditStatus(0);
        ContentValues contentValuesM67291i = m67291i(noteInfo, true);
        if (noteInfo.getEditorData() != null) {
            C7680b.m29062k(this.f61888c).m29070o(noteInfo.getEditorData());
        }
        try {
            jInsert = NBSSQLiteInstrumentation.insert(db2, C17346r.f61993d, null, contentValuesM67291i);
        } catch (Exception e11) {
            C6335d.m22917b().m22960c("----SqliteNoteInfoDao-----insertSync===" + e11.getMessage());
            jInsert = -1;
        }
        return jInsert > 0;
    }

    /* renamed from: L */
    public boolean m67301L(List<NoteInfo> noteList, String notebookcid, double maxSort) {
        SQLiteDatabase sQLiteDatabaseM163641i;
        synchronized (this) {
            if (noteList != null) {
                try {
                    if (!noteList.isEmpty()) {
                        sQLiteDatabaseM163641i = this.f146797a.m163641i();
                        sQLiteDatabaseM163641i.beginTransaction();
                        boolean z11 = true;
                        for (int i11 = 0; i11 < noteList.size(); i11++) {
                            NoteInfo noteInfo = noteList.get(i11);
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("notebook_local_id", notebookcid);
                            contentValues.put("edit_status", (Integer) 4);
                            contentValues.put("sort", Double.valueOf(i11 + maxSort + 1.0d));
                            contentValues.put("action", (Integer) 0);
                            z11 = z11 && NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17346r.f61993d, contentValues, m67287C(), new String[]{noteInfo.getCid()}) > 0;
                        }
                        sQLiteDatabaseM163641i.setTransactionSuccessful();
                        sQLiteDatabaseM163641i.endTransaction();
                        return z11;
                    }
                } catch (Throwable th2) {
                    sQLiteDatabaseM163641i.endTransaction();
                    throw th2;
                } finally {
                }
            }
            return true;
        }
    }

    /* renamed from: M */
    public boolean m67302M(List<Note> noteList, String notebookcid, double maxSort) {
        SQLiteDatabase sQLiteDatabaseM163641i;
        synchronized (this) {
            if (noteList != null) {
                try {
                    if (!noteList.isEmpty()) {
                        sQLiteDatabaseM163641i = this.f146797a.m163641i();
                        sQLiteDatabaseM163641i.beginTransaction();
                        boolean z11 = true;
                        for (int i11 = 0; i11 < noteList.size(); i11++) {
                            Note note = noteList.get(i11);
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("notebook_local_id", notebookcid);
                            contentValues.put("edit_status", (Integer) 4);
                            contentValues.put("sort", Double.valueOf(i11 + maxSort + 1.0d));
                            contentValues.put("action", (Integer) 0);
                            z11 = z11 && NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17346r.f61993d, contentValues, m67287C(), new String[]{note.getCid()}) > 0;
                        }
                        sQLiteDatabaseM163641i.setTransactionSuccessful();
                        sQLiteDatabaseM163641i.endTransaction();
                        return z11;
                    }
                } catch (Throwable th2) {
                    sQLiteDatabaseM163641i.endTransaction();
                    throw th2;
                } finally {
                }
            }
            return true;
        }
    }

    /* renamed from: N */
    public boolean m67303N(List<Note> noteList, String notebookcid) {
        synchronized (this) {
            boolean z11 = true;
            if (noteList != null) {
                try {
                    if (!noteList.isEmpty()) {
                        SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("local_id");
                        sb2.append(" in (");
                        for (int i11 = 0; i11 < noteList.size(); i11++) {
                            Note note = noteList.get(i11);
                            if (m67338z(note.getCid()) == 0) {
                                sb2.append("'");
                                sb2.append(note.getCid());
                                sb2.append("'");
                                if (i11 != noteList.size() - 1) {
                                    sb2.append(",");
                                }
                            } else {
                                m67317b0(note, notebookcid);
                            }
                        }
                        if (sb2.lastIndexOf(",") == sb2.length() - 1) {
                            sb2.deleteCharAt(sb2.length() - 1);
                        }
                        sb2.append(")");
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("notebook_local_id", notebookcid);
                        contentValues.put("edit_status", (Integer) 4);
                        contentValues.put("action", (Integer) 0);
                        String string = sb2.toString();
                        if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17346r.f61993d, contentValues, string, null) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17346r.f61993d, contentValues, string, null)) <= 0) {
                            z11 = false;
                        }
                        return z11;
                    }
                } finally {
                }
            }
            return true;
        }
    }

    /* renamed from: O */
    public boolean m67304O(List<NoteInfo> noteList, String notebookcid) {
        synchronized (this) {
            boolean z11 = true;
            if (noteList != null) {
                try {
                    if (!noteList.isEmpty()) {
                        SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("local_id");
                        sb2.append(" in (");
                        for (int i11 = 0; i11 < noteList.size(); i11++) {
                            NoteInfo noteInfo = noteList.get(i11);
                            if (m67338z(noteInfo.getCid()) == 0) {
                                sb2.append("'");
                                sb2.append(noteInfo.getCid());
                                sb2.append("'");
                                if (i11 != noteList.size() - 1) {
                                    sb2.append(",");
                                }
                            } else {
                                m67317b0(noteInfo, notebookcid);
                            }
                        }
                        if (sb2.lastIndexOf(",") == sb2.length() - 1) {
                            sb2.deleteCharAt(sb2.length() - 1);
                        }
                        sb2.append(")");
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("notebook_local_id", notebookcid);
                        contentValues.put("edit_status", (Integer) 4);
                        contentValues.put("action", (Integer) 0);
                        String string = sb2.toString();
                        if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17346r.f61993d, contentValues, string, null) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17346r.f61993d, contentValues, string, null)) <= 0) {
                            z11 = false;
                        }
                        return z11;
                    }
                } finally {
                }
            }
            return true;
        }
    }

    /* renamed from: R */
    public boolean m67307R(Note noteInfo) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                if (!TextUtils.isEmpty(noteInfo.getEditorId())) {
                    C7680b.m29062k(this.f61888c).m29071p(noteInfo.getEditorId());
                }
                String strM67287C = m67287C();
                String[] strArr = {noteInfo.getCid()};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C17346r.f61993d, strM67287C, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C17346r.f61993d, strM67287C, strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: V */
    public boolean m67311V(Note noteInfo, boolean changeContent) {
        return m67312W(noteInfo, changeContent, null);
    }

    /* renamed from: W */
    public boolean m67312W(Note noteInfo, boolean changeContent, String threadInfo) {
        synchronized (this) {
            try {
                Note noteM67335w = m67335w(noteInfo.getCid());
                boolean z11 = false;
                if (noteM67335w == null) {
                    return false;
                }
                if (noteInfo.equals(noteM67335w)) {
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
                if (changeContent || noteInfo.getUpdateTime() <= 0) {
                    noteInfo.setUpdateTime(System.currentTimeMillis());
                }
                Note note = new Note();
                note.setCid(noteInfo.getCid());
                note.setVersion(noteInfo.getVersion());
                note.setEditStatus(noteInfo.getEditStatus());
                note.setNotebookCid(noteInfo.getNotebookCid());
                note.setCreateTime(noteInfo.getCreateTime());
                note.setUpdateTime(noteInfo.getUpdateTime());
                C6335d.m22917b().m22960c("updateNote:note: " + C0133a.m642g(note));
                ContentValues contentValuesM67292j = m67292j(noteInfo, false, changeContent);
                boolean zM29070o = (noteInfo.getEditorData() == null || !changeContent) ? true : C7680b.m29062k(this.f61888c).m29070o(noteInfo.getEditorData());
                m67289E(sQLiteDatabaseM163641i, noteInfo, threadInfo);
                if (zM29070o) {
                    if (zM29070o) {
                        String strM67287C = m67287C();
                        String[] strArr = {noteInfo.getCid()};
                        if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17346r.f61993d, contentValuesM67292j, strM67287C, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17346r.f61993d, contentValuesM67292j, strM67287C, strArr)) > 0) {
                            z11 = true;
                        }
                    }
                    zM29070o = z11;
                }
                return zM29070o;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: X */
    public boolean m67313X(Note noteInfo) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                ContentValues contentValues = new ContentValues();
                contentValues.put(C17346r.f61985G, noteInfo.getAttachTitles());
                String strM67287C = m67287C();
                String[] strArr = {noteInfo.getCid()};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17346r.f61993d, contentValues, strM67287C, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17346r.f61993d, contentValues, strM67287C, strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: Y */
    public boolean m67314Y(Note noteInfo) {
        boolean z11;
        synchronized (this) {
            try {
                Note note = new Note();
                note.setCid(noteInfo.getCid());
                note.setVersion(noteInfo.getVersion());
                note.setEditStatus(noteInfo.getEditStatus());
                note.setNotebookCid(noteInfo.getNotebookCid());
                note.setCreateTime(noteInfo.getCreateTime());
                note.setUpdateTime(noteInfo.getUpdateTime());
                note.setAction(0);
                C6335d.m22917b().m22960c("updateEditStatus:note: " + C0133a.m642g(note));
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                ContentValues contentValuesM67324k = m67324k(noteInfo);
                String strM67287C = m67287C();
                String[] strArr = {noteInfo.getCid()};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17346r.f61993d, contentValuesM67324k, strM67287C, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17346r.f61993d, contentValuesM67324k, strM67287C, strArr)) > 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    /* renamed from: Z */
    public boolean m67315Z(Note noteInfo, String editorId) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                ContentValues contentValues = new ContentValues();
                contentValues.put("editor_data_id", editorId);
                String strM67287C = m67287C();
                String[] strArr = {noteInfo.getCid()};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17346r.f61993d, contentValues, strM67287C, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17346r.f61993d, contentValues, strM67287C, strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: a0 */
    public final boolean m67316a0(NoteImage serverNoteImage, SQLiteDatabase db2) {
        if (serverNoteImage == null || TextUtils.isEmpty(serverNoteImage.getCode())) {
            return true;
        }
        NoteImage noteImageM163667n = this.f61887b.m163667n(serverNoteImage.getCode(), db2);
        if (noteImageM163667n == null) {
            serverNoteImage.setLocalPath(C3030c.m4697f(serverNoteImage.getImgUrl()));
            return this.f61887b.m163677z(serverNoteImage, db2);
        }
        if (serverNoteImage.getImgUrl().equals(noteImageM163667n.getImgUrl())) {
            return true;
        }
        serverNoteImage.setLocalPath(noteImageM163667n.getLocalPath());
        return this.f61887b.m163677z(serverNoteImage, db2);
    }

    /* renamed from: b0 */
    public final boolean m67317b0(Note note, String notebookcid) {
        boolean z11;
        if (note == null) {
            return false;
        }
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                ContentValues contentValues = new ContentValues();
                contentValues.put("notebook_local_id", notebookcid);
                String str = "local_id in ('" + note.getCid() + "')";
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17346r.f61993d, contentValues, str, null) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17346r.f61993d, contentValues, str, null)) > 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    /* renamed from: c0 */
    public boolean m67318c0(Note note, SQLiteDatabase db2) {
        ArrayList<NoteImage> imgs;
        boolean z11;
        if (db2 == null) {
            return false;
        }
        if (note == null || (imgs = note.getImgs()) == null) {
            return true;
        }
        Iterator<NoteImage> it = imgs.iterator();
        while (true) {
            while (it.hasNext()) {
                z11 = z11 && m67316a0(it.next(), db2);
            }
            return z11;
        }
    }

    /* renamed from: e0 */
    public boolean m67320e0(Note noteInfo) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                ContentValues contentValues = new ContentValues();
                contentValues.put("sort", Double.valueOf(noteInfo.getSort()));
                contentValues.put("notebook_local_id", noteInfo.getNotebookCid());
                String strM67287C = m67287C();
                String[] strArr = {noteInfo.getCid()};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17346r.f61993d, contentValues, strM67287C, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17346r.f61993d, contentValues, strM67287C, strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: f0 */
    public final boolean m67321f0(Note noteInfo) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                noteInfo.setEditStatus(0);
                ContentValues contentValuesM67291i = m67291i(noteInfo, true);
                if (noteInfo.getEditorData() != null) {
                    C7680b.m29062k(this.f61888c).m29070o(noteInfo.getEditorData());
                }
                m67289E(sQLiteDatabaseM163641i, noteInfo, null);
                String strM67287C = m67287C();
                String[] strArr = {noteInfo.getCid()};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17346r.f61993d, contentValuesM67291i, strM67287C, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17346r.f61993d, contentValuesM67291i, strM67287C, strArr)) > 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    /* renamed from: g0 */
    public final boolean m67322g0(Note noteInfo, SQLiteDatabase db2) {
        if (db2 == null) {
            return false;
        }
        noteInfo.setEditStatus(0);
        ContentValues contentValuesM67291i = m67291i(noteInfo, true);
        if (noteInfo.getEditorData() != null) {
            C7680b.m29062k(this.f61888c).m29070o(noteInfo.getEditorData());
        }
        return NBSSQLiteInstrumentation.update(db2, C17346r.f61993d, contentValuesM67291i, m67287C(), new String[]{noteInfo.getCid()}) > 0;
    }

    /* renamed from: B */
    private String m67286B() {
        return C17346r.f61993d;
    }

    /* renamed from: C */
    private String m67287C() {
        return "local_id = ?";
    }

    /* renamed from: g */
    private void m67290g(SQLiteDatabase db2) {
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
            C6335d.m22919d().mo22907e(f61882e, "checkNoteHis error:" + e11.getMessage());
        }
    }

    /* renamed from: j */
    private ContentValues m67292j(Note noteInfo, boolean sync, boolean changeContent) {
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
        contentValues.put("transInfo", noteInfo.getTransInfo());
        contentValues.put("editor_data_id", noteInfo.getEditorId());
        if (sync) {
            contentValues.put("version_code", Integer.valueOf(noteInfo.getVersion()));
        }
        contentValues.put("is_normal_save", Integer.valueOf(noteInfo.getIsNormalSave()));
        contentValues.put("resourcesType", Integer.valueOf(noteInfo.getResourcesType()));
        contentValues.put("resourcesId", noteInfo.getResourcesId());
        contentValues.put("extension", noteInfo.getExtension());
        contentValues.put("category", Integer.valueOf(noteInfo.getCategory()));
        contentValues.put(C17346r.f61985G, noteInfo.getAttachTitles());
        contentValues.put(C17346r.f61986H, noteInfo.getHejiCid());
        contentValues.put(C17346r.f61987I, noteInfo.getCoopResource());
        contentValues.put(C17346r.f61989K, Integer.valueOf(noteInfo.getIsNewNote()));
        contentValues.put(C17346r.f61990L, Integer.valueOf(noteInfo.getIsCover()));
        contentValues.put(C17346r.f61988J, noteInfo.getAdditionCoopResource());
        return contentValues;
    }

    /* renamed from: t */
    public static synchronized C17337i m67293t(Context context) {
        try {
            if (f61881d == null) {
                f61881d = new C17337i(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f61881d;
    }

    /* renamed from: A */
    public List<Note> m67294A() throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {"0", "5", "0", "0", AccountManager.m97946E().m97969F().getUid()};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17346r.f61993d, null, "((edit_status != ? and edit_status != ?) or (edit_status = ? and picture_uploaded = ?)) and user_id =?", strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17346r.f61993d, null, "((edit_status != ? and edit_status != ?) or (edit_status = ? and picture_uploaded = ?)) and user_id =?", strArr, null, null, "update_time desc");
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        List<Note> listQuery = query(cursorQuery, f61885h);
        Collections.sort(listQuery);
        return listQuery;
    }

    /* renamed from: S */
    public List<Note> m67308S(String kw2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String str = C34306j.f129810a + kw2 + C34306j.f129810a;
        String[] strArr = {str, str, "2", "5", AccountManager.m97946E().m97969F().getUid()};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17346r.f61993d, null, "(title like ? or content like ? ) and edit_status != ? and edit_status != ? and user_id =?", strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17346r.f61993d, null, "(title like ? or content like ? ) and edit_status != ? and edit_status != ? and user_id =?", strArr, null, null, "update_time desc");
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return query(cursorQuery, f61884g);
    }

    /* renamed from: T */
    public List<Note> m67309T(String kw2, NoteBook mNoteBook) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String str = C34306j.f129810a + kw2 + C34306j.f129810a;
        String str2 = "(title like ? or content like ?  or attachTitles like ? ) and edit_status != ? and edit_status != ? and user_id =?";
        if (mNoteBook != null) {
            str2 = "(title like ? or content like ?  or attachTitles like ? ) and edit_status != ? and edit_status != ? and user_id =? and notebook_local_id = '" + mNoteBook.getCid() + "'";
        }
        String[] strArr = {str, str, str, "2", "5", AccountManager.m97946E().m97969F().getUid()};
        String str3 = str2;
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17346r.f61993d, null, str3, strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17346r.f61993d, null, str3, strArr, null, null, "update_time desc");
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return query(cursorQuery, f61884g);
    }

    /* renamed from: U */
    public List<Note> m67310U(String kw2, NoteBook mNoteBook) {
        String str;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String str2 = C34306j.f129810a + kw2 + C34306j.f129810a;
        if (mNoteBook != null) {
            str = "(title like ? or content like ? ) and edit_status != ? and edit_status != ? and user_id =? and notebook_local_id = '" + mNoteBook.getCid() + "'";
        } else {
            str = "(title like ? or content like ? ) and edit_status != ? and edit_status != ? and user_id =? and (notebook_local_id is null or notebook_local_id = '')";
        }
        String str3 = str;
        String[] strArr = {str2, str2, "2", "5", AccountManager.m97946E().m97969F().getUid()};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17346r.f61993d, null, str3, strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17346r.f61993d, null, str3, strArr, null, null, "update_time desc");
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return query(cursorQuery, f61884g);
    }

    /* renamed from: k */
    public final ContentValues m67324k(Note noteInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("edit_status", Integer.valueOf(noteInfo.getEditStatus()));
        return contentValues;
    }

    /* renamed from: n */
    public List<Note> m67327n() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getUid()};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17346r.f61993d, null, "user_id =?", strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17346r.f61993d, null, "user_id =?", strArr, null, null, "update_time desc");
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return query(cursorQuery, f61884g);
    }

    /* renamed from: o */
    public int m67328o() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getUid(), "5"};
        Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select count(1) from note2 where user_id =? and edit_status != ?", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select count(1) from note2 where user_id =? and edit_status != ?", strArr);
        int i11 = 0;
        if (cursorRawQuery != null && cursorRawQuery.moveToNext()) {
            i11 = cursorRawQuery.getInt(0);
        }
        cursorRawQuery.close();
        return i11;
    }

    /* renamed from: p */
    public List<Note> m67329p() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getUid(), "2", "5"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17346r.f61993d, null, "user_id =? and edit_status != ? and edit_status != ?", strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17346r.f61993d, null, "user_id =? and edit_status != ? and edit_status != ?", strArr, null, null, "update_time desc");
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return query(cursorQuery, f61884g);
    }

    /* renamed from: q */
    public List<Note> m67330q() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {"2", "1"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17346r.f61993d, null, "edit_status != ? and is_rtf = ? and local_id != editor_data_id", strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17346r.f61993d, null, "edit_status != ? and is_rtf = ? and local_id != editor_data_id", strArr, null, null, "update_time desc");
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return query(cursorQuery, f61885h);
    }

    /* renamed from: r */
    public List<Note> m67331r(int editStatus) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {editStatus + ""};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17346r.f61993d, null, "edit_status = ?", strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17346r.f61993d, null, "edit_status = ?", strArr, null, null, "update_time desc");
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return query(cursorQuery, f61883f);
    }

    /* renamed from: s */
    public List<Note> m67332s() throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {"2", "5", AccountManager.m97946E().m97969F().getUid()};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17346r.f61993d, null, "(notebook_local_id is null or notebook_local_id='' )and edit_status != ? and edit_status != ? and user_id =?", strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17346r.f61993d, null, "(notebook_local_id is null or notebook_local_id='' )and edit_status != ? and edit_status != ? and user_id =?", strArr, null, null, "update_time desc");
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        List<Note> listQuery = query(cursorQuery, f61884g);
        Collections.sort(listQuery);
        return listQuery;
    }

    /* renamed from: u */
    public double m67333u(String noteBookCid) throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String str = String.format("select * from %s where %s = ? and %s != ? and %s != ? and %s = ?", C17346r.f61993d, "notebook_local_id", "edit_status", "edit_status", "user_id");
        String[] strArr = {noteBookCid, "2", "5", AccountManager.m97946E().m97969F().getUid()};
        List<Note> listQuery = query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, strArr), f61886i);
        double sort = 0.0d;
        if (listQuery != null && !listQuery.isEmpty()) {
            for (Note note : listQuery) {
                if (note.getSort() > sort) {
                    sort = note.getSort();
                }
            }
        }
        return sort;
    }

    /* renamed from: v */
    public List<Note> m67334v(List<String> listCid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < listCid.size(); i11++) {
            sb2.append("'");
            sb2.append(listCid.get(i11));
            sb2.append("'");
            if (i11 < listCid.size() - 1) {
                sb2.append(",");
            }
        }
        String str = "local_id in (" + sb2.toString() + ") and user_id =?";
        String[] strArr = {AccountManager.m97946E().m97969F().getUid()};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17346r.f61993d, null, str, strArr, null, null, "update_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17346r.f61993d, null, str, strArr, null, null, "update_time desc");
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return query(cursorQuery, f61884g);
    }

    /* renamed from: w */
    public Note m67335w(String localId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (uid == null) {
            uid = "";
        }
        String str = m67287C() + "and user_id =?";
        String[] strArr = {localId, uid};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17346r.f61993d, null, str, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17346r.f61993d, null, str, strArr, null, null, null);
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        Note note = (Note) get(cursorQuery, f61885h);
        if (note != null && !TextUtils.isEmpty(note.getEditorId())) {
            note.setEditorData(C7680b.m29062k(this.f61888c).m29068j(note.getEditorId()));
        }
        return note;
    }

    /* renamed from: z */
    public int m67338z(String localId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (uid == null) {
            uid = "";
        }
        String[] strArr = {"edit_status"};
        String str = m67287C() + "and user_id =?";
        String[] strArr2 = {localId, uid};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17346r.f61993d, strArr, str, strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17346r.f61993d, strArr, str, strArr2, null, null, null);
        int i11 = 0;
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToNext()) {
                    i11 = cursorQuery.getInt(0);
                }
            } finally {
                cursorQuery.close();
            }
        }
        if (cursorQuery != null) {
        }
        return i11;
    }

    public C17337i(Context context) {
        super(context);
        this.f61888c = context;
        this.f61887b = C40302u.m163653k(context);
    }

    /* renamed from: H */
    public boolean m67297H(Note noteInfo) {
        if (AccountManager.m97946E().m98012c0()) {
            return false;
        }
        synchronized (this) {
            try {
                if (exist(noteInfo.getCid())) {
                    return m67321f0(noteInfo);
                }
                return m67299J(noteInfo);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x004c A[SYNTHETIC] */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m67298I(List<Note> noteInfos) {
        boolean z11;
        if (AccountManager.m97946E().m98012c0()) {
            return false;
        }
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                sQLiteDatabaseM163641i.beginTransaction();
                try {
                    while (true) {
                        z11 = true;
                        for (Note note : noteInfos) {
                            if (m67325l(note.getCid(), sQLiteDatabaseM163641i)) {
                                if (z11 && m67322g0(note, sQLiteDatabaseM163641i)) {
                                    if (!m67318c0(note, sQLiteDatabaseM163641i)) {
                                        break;
                                    }
                                }
                            } else if (z11 && m67300K(note, sQLiteDatabaseM163641i)) {
                                if (!m67318c0(note, sQLiteDatabaseM163641i)) {
                                }
                            }
                            z11 = false;
                        }
                        sQLiteDatabaseM163641i.setTransactionSuccessful();
                        sQLiteDatabaseM163641i.endTransaction();
                    }
                } catch (Throwable th2) {
                    sQLiteDatabaseM163641i.endTransaction();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return z11;
    }

    /* renamed from: P */
    public boolean m67305P(Note noteInfo) {
        if (noteInfo.getEditStatus() == 5) {
            return m67307R(noteInfo);
        }
        if (noteInfo.getEditStatus() == 3 && !TextUtils.isEmpty(noteInfo.getAttachments()) && noteInfo.getAttachments().length() > 65535) {
            return m67307R(noteInfo);
        }
        noteInfo.setEditStatus(2);
        return m67314Y(noteInfo);
    }

    /* renamed from: Q */
    public boolean m67306Q(String noteCid) {
        Note noteM67335w = m67335w(noteCid);
        if (noteM67335w == null) {
            return false;
        }
        if (noteM67335w.getEditStatus() == 5) {
            return m67307R(noteM67335w);
        }
        if (noteM67335w.getEditStatus() == 3 && !TextUtils.isEmpty(noteM67335w.getAttachments()) && noteM67335w.getAttachments().length() > 65535) {
            return m67307R(noteM67335w);
        }
        noteM67335w.setEditStatus(2);
        return m67314Y(noteM67335w);
    }

    /* renamed from: d0 */
    public void m67319d0() throws InterruptedException, SQLException {
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (TextUtils.isEmpty(uid)) {
            return;
        }
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
        String[] strArr = {uid, ""};
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            sQLiteDatabaseM163641i.execSQL("update note2 set user_id=? where user_id= ?", strArr);
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163641i, "update note2 set user_id=? where user_id= ?", strArr);
        }
    }

    public boolean exist(String localId) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(localId)) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String strM67286B = m67286B();
        String[] strArr = {"rowid"};
        String strM67287C = m67287C();
        String[] strArr2 = {localId};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(strM67286B, strArr, strM67287C, strArr2, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM67286B, strArr, strM67287C, strArr2, null, null, null);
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
                                sQLiteDatabaseM163641i.delete(C17346r.f61993d, "rowid=?", strArr3);
                            } else {
                                NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C17346r.f61993d, "rowid=?", strArr3);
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

    /* renamed from: l */
    public boolean m67325l(String localId, SQLiteDatabase db2) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(localId)) {
            return false;
        }
        String strM67286B = m67286B();
        String[] strArr = {"local_id"};
        String strM67287C = m67287C();
        String[] strArr2 = {localId};
        if (!C0264s.m968a(db2)) {
            cursorQuery = db2.query(strM67286B, strArr, strM67287C, strArr2, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(db2, strM67286B, strArr, strM67287C, strArr2, null, null, null);
        }
        return exist(cursorQuery);
    }

    /* renamed from: m */
    public boolean m67326m(String localId) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(localId)) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String strM67286B = m67286B();
        String[] strArr = {"local_id"};
        String[] strArr2 = {localId, "2"};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(strM67286B, strArr, "local_id = ? and edit_status != ?", strArr2, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM67286B, strArr, "local_id = ? and edit_status != ?", strArr2, null, null, null);
        }
        return exist(cursorQuery);
    }

    /* renamed from: x */
    public List<Note> m67336x(String noteBookLocalId) throws SQLiteException {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(noteBookLocalId)) {
            return m67332s();
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {noteBookLocalId, "2", "5"};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(C17346r.f61993d, null, "notebook_local_id =?  and edit_status != ? and edit_status != ?", strArr, null, null, "update_time desc");
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17346r.f61993d, null, "notebook_local_id =?  and edit_status != ? and edit_status != ?", strArr, null, null, "update_time desc");
        }
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        List<Note> listQuery = query(cursorQuery, f61884g);
        Collections.sort(listQuery);
        return listQuery;
    }

    /* renamed from: y */
    public List<Note> m67337y(String noteBookLocalId) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(noteBookLocalId)) {
            return m67332s();
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {noteBookLocalId, "2", "5"};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(C17346r.f61993d, null, "notebook_local_id =?  and edit_status != ? and edit_status != ?", strArr, null, null, "sort asc");
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17346r.f61993d, null, "notebook_local_id =?  and edit_status != ? and edit_status != ?", strArr, null, null, "sort asc");
        }
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return query(cursorQuery, f61884g);
    }

    /* renamed from: h */
    public void m67323h() {
    }
}
