package com.chaoxing.mobile.note.manager;

import android.content.Context;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.note.Note;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.manager.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17370l extends C10880b {

    /* renamed from: b */
    public static Executor f62249b = C10881c.m41487g();

    /* renamed from: c */
    public static Executor f62250c = C10881c.m41487g();

    /* renamed from: d */
    public static C17370l f62251d;

    /* renamed from: a */
    public static C17370l m67545a(Context context) {
        if (f62251d == null) {
            f62251d = new C17370l(context.getApplicationContext());
        }
        return f62251d;
    }

    /* renamed from: b */
    public void m67546b(Note noteData, EditorData editorData) {
        if (noteData == null || editorData == null) {
            return;
        }
        noteData.setEditorData(editorData);
        noteData.setEditorId(editorData.getId());
        noteData.setTitle(editorData.getTitle());
        noteData.setAttachment(editorData.getAttachmentList());
        noteData.setAttachTitles(editorData.getAttachTitles());
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (noteData.getCreateTime() <= 0) {
            noteData.setCreateTime(jCurrentTimeMillis);
        }
        if (noteData.getUpdateTime() <= 0) {
            noteData.setUpdateTime(jCurrentTimeMillis);
        }
        noteData.setContent(editorData.getNoteContent());
    }

    public C17370l(Context mContext) {
        super(mContext);
    }
}
