package com.chaoxing.mobile.webapp.jsprotocal.note;

import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.dao.C17335g;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.List;
import p774n2.C37850f;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CHECK_SUMMARY_DRAFT")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23108b extends AbstractC22898a {

    /* renamed from: k */
    public C17335g f85269k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.b$a */
    public class a implements InterfaceC40499d<List<Note>> {
        public a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<Note> notes) {
            int size = (notes == null || notes.isEmpty()) ? 0 : notes.size();
            C23108b.this.m91916q("{\"has_draft\":" + size + C37850f.f139769d);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.b$b */
    public class b implements InterfaceC40498c<List<Note>> {
        public b() {
        }

        /* renamed from: a */
        public List<Note> m92632a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Note> listM67265o = C23108b.this.f85269k.m67265o();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM67265o;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<Note> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Note> listM92632a = m92632a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM92632a;
        }
    }

    public C23108b(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85269k = C17335g.m67238p(this.f84530a);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        C40496a.m164886b().mo31222a(new b()).mo31204a((LifecycleOwner) this.f84530a, new a());
    }
}
