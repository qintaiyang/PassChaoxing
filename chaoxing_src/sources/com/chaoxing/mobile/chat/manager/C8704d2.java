package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.common.C10880b;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32535s;
import java.io.IOException;
import java.util.List;
import p963tb.C40267b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.d2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8704d2 extends C10880b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.d2$a */
    public class a implements InterfaceC40499d<List<Attachment>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f28542a;

        public a(final InterfaceC26057a val$listener) {
            this.f28542a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<Attachment> attachments) {
            InterfaceC26057a interfaceC26057a = this.f28542a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(attachments);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC26057a interfaceC26057a = this.f28542a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.d2$b */
    public class b implements InterfaceC40498c<List<Attachment>> {

        /* renamed from: a */
        public final /* synthetic */ String f28544a;

        public b(final String val$groupId) {
            this.f28544a = val$groupId;
        }

        /* renamed from: a */
        public List<Attachment> m33034a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C39533e0<TData<List<Attachment>>> c39533e0Execute = ((InterfaceC41629a) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC41629a.class)).m168578h(this.f28544a).execute();
                if (c39533e0Execute != null && c39533e0Execute.m160413a() != null) {
                    List<Attachment> data = c39533e0Execute.m160413a().getData();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return data;
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<Attachment> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Attachment> listM33034a = m33034a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM33034a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.d2$c */
    public class c implements InterfaceC40499d<String> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f28546a;

        public c(final InterfaceC26057a val$listener) {
            this.f28546a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String s11) {
            InterfaceC26057a interfaceC26057a = this.f28546a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(s11);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC26057a interfaceC26057a = this.f28546a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.d2$d */
    public class d implements InterfaceC40498c<String> {

        /* renamed from: a */
        public final /* synthetic */ String f28548a;

        /* renamed from: b */
        public final /* synthetic */ int f28549b;

        public d(final String val$clazzid, final int val$offset) {
            this.f28548a = val$clazzid;
            this.f28549b = val$offset;
        }

        /* renamed from: a */
        public String m33036a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C39533e0<String> c39533e0Execute = ((InterfaceC41629a) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC41629a.class)).m168588p(this.f28548a, "20", this.f28549b + "").execute();
                if (c39533e0Execute != null && c39533e0Execute.m160413a() != null) {
                    String strM160413a = c39533e0Execute.m160413a();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return strM160413a;
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM33036a = m33036a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM33036a;
        }
    }

    public C8704d2(Context mContext) {
        super(mContext);
    }

    /* renamed from: a */
    public void m33031a(String groupId, final InterfaceC26057a listener) {
        if (C26117w.m106867s(groupId)) {
            return;
        }
        C40496a.m164887c().mo31222a(new b(groupId)).mo31205b(new a(listener));
    }

    /* renamed from: b */
    public void m33032b(final String clazzid, final int offset, final InterfaceC26057a listener) {
        if (C26117w.m106867s(clazzid)) {
            return;
        }
        C40496a.m164887c().mo31222a(new d(clazzid, offset)).mo31205b(new c(listener));
    }
}
