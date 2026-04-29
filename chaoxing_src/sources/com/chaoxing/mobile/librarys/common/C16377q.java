package com.chaoxing.mobile.librarys.common;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.core.C6759c;
import com.chaoxing.libhtmleditor.dao.C7680b;
import com.chaoxing.libhtmleditor.dao.C7681c;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.util.C18593k;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import p862pp.C39121a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import p990uj.InterfaceC40534q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.librarys.common.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16377q implements InterfaceC40534q {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.q$a */
    public class a implements InterfaceC40499d<Object> {

        /* renamed from: a */
        public final /* synthetic */ Note f58496a;

        public a(final Note val$note) {
            this.f58496a = val$note;
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object object) {
            C17373o.m67576n(C6759c.m24570a()).m67579j(this.f58496a.getCid(), null);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.librarys.common.q$b */
    public class b implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ Note f58498a;

        public b(final Note val$note) {
            this.f58498a = val$note;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17337i.m67293t(C6759c.m24570a()).m67295F(this.f58498a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.q$c */
    public class c implements Observer<C32518b<TData<NoteInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f58500a;

        public c(final Observer val$observer) {
            this.f58500a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoteInfo>> tDataApiResponse) {
            Observer observer = this.f58500a;
            if (observer != null) {
                observer.onChanged(tDataApiResponse);
            }
        }
    }

    @Override // p990uj.InterfaceC40534q
    /* renamed from: d */
    public EditorData mo63335d(String editorId, boolean isDraft) {
        return isDraft ? C7681c.m29075k(C6759c.m24570a()).m29080j(editorId) : C7680b.m29062k(C6759c.m24570a()).m29068j(editorId);
    }

    @Override // p990uj.InterfaceC40534q
    /* renamed from: e */
    public void mo63336e(Activity mActivity, int maxWidth, String cid, int catagory, Observer observer) {
        C18593k.m73127x(mActivity, maxWidth, cid, catagory, new c(observer));
    }

    @Override // p990uj.InterfaceC40534q
    /* renamed from: b */
    public void mo63333b() {
        C39121a.m159276a();
    }

    @Override // p990uj.InterfaceC40534q
    /* renamed from: c */
    public void mo63334c(Note note) {
        C40496a.m164886b().mo31222a(new b(note)).mo31205b(new a(note));
    }

    @Override // p990uj.InterfaceC40534q
    /* renamed from: a */
    public void mo63332a(Context context, Bundle args) {
    }
}
