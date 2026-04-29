package com.chaoxing.mobile.note;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.manager.C17373o;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17357l {

    /* renamed from: a */
    public Context f62153a;

    /* renamed from: b */
    public Handler f62154b = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.l$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ NoteBook val$finalNoteBook;

        public a(final NoteBook val$finalNoteBook) {
            this.val$finalNoteBook = val$finalNoteBook;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17373o.m67576n(C17357l.this.f62153a).m67580k(this.val$finalNoteBook.getCid(), null);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.l$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ NoteBook val$finalNoteBook;

        public b(final NoteBook val$finalNoteBook) {
            this.val$finalNoteBook = val$finalNoteBook;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17373o.m67576n(C17357l.this.f62153a).m67580k(this.val$finalNoteBook.getCid(), null);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public NoteBook m67444b() {
        C17334f c17334fM67173u = C17334f.m67173u(this.f62153a);
        NoteBook noteBookM67177D = c17334fM67173u.m67177D(null, NoteBook.SHARE_TO_PUBLIC);
        if (noteBookM67177D == null) {
            noteBookM67177D = c17334fM67173u.m67177D(null, NoteBook.SHARE_TO_FRIEND);
        }
        if (noteBookM67177D != null) {
            if (noteBookM67177D.getOpenedState() != 3) {
                noteBookM67177D.setOpenedState(3);
                c17334fM67173u.m67206h0(noteBookM67177D);
                this.f62154b.post(new b(noteBookM67177D));
            }
            return noteBookM67177D;
        }
        NoteBook noteBook = new NoteBook();
        noteBook.setName(NoteBook.SHARE_TO_PUBLIC);
        noteBook.setOpenedState(3);
        c17334fM67173u.m67187P(noteBook);
        this.f62154b.post(new a(noteBook));
        return noteBook;
    }

    public C17357l(Context mContext) {
        this.f62153a = mContext;
    }
}
