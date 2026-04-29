package p258k6;

import com.chaoxing.aicommon.async.AiCallData;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.C5280l;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.request.C5379e;
import com.chaoxing.aicore.request.C5403s;
import com.chaoxing.aicore.request.model.AgentResult;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p286n4.C6284a;
import p286n4.InterfaceC6285b;
import p286n4.InterfaceC6286c;
import p286n4.InterfaceC6287d;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7384m;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k6.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6101b {

    /* renamed from: b */
    public static volatile C6101b f18856b;

    /* renamed from: a */
    public final Map<String, InterfaceC6285b<?>> f18857a = new ConcurrentHashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k6.b$a */
    public class a implements InterfaceC6287d<AbstractC7384m> {

        /* renamed from: a */
        public final /* synthetic */ String f18858a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC7375d f18859b;

        public a(final String val$answerId, final AbstractC7375d val$askMessage) {
            this.f18858a = val$answerId;
            this.f18859b = val$askMessage;
        }

        @Override // p286n4.InterfaceC6287d
        public void onCancel() {
            AiErrorMessage aiErrorMessageM16123c = C5281m.m16123c(AiErrorMessage.ErrorType.force_stop);
            aiErrorMessageM16123c.m24680Y(this.f18858a);
            MessageCenter.m16064q().m16078v(aiErrorMessageM16123c);
        }

        @Override // p286n4.InterfaceC6287d
        /* renamed from: a */
        public void mo1967a(AiCallData<AbstractC7384m> data) {
            if (data.isSuccess() && data.getData() != null) {
                AbstractC7384m data2 = data.getData();
                data2.m24680Y(this.f18858a);
                MessageCenter.m16064q().m16078v(data2);
                return;
            }
            C5379e.m16695i(this.f18859b, this.f18858a, new C5403s());
        }
    }

    /* renamed from: d */
    public static C6101b m20458d() {
        if (f18856b == null) {
            synchronized (C6101b.class) {
                try {
                    if (f18856b == null) {
                        f18856b = new C6101b();
                    }
                } finally {
                }
            }
        }
        return f18856b;
    }

    /* renamed from: e */
    public static AbstractC7384m m20459e(AgentResult agentResult, AbstractC7375d askMessage, String answerId) {
        AiData aiData = new AiData();
        aiData.setAnswerType(C5281m.f15347c);
        AiData.CmdAnswer cmdAnswer = new AiData.CmdAnswer();
        cmdAnswer.setCmd(agentResult.getUrl());
        aiData.setCmdAnswer(C7905a.m26119g(cmdAnswer));
        return C5280l.m16118c().mo16120b(askMessage, answerId, aiData);
    }

    /* renamed from: g */
    public static void m20460g() {
        if (f18856b != null) {
            f18856b.m20462c();
        }
        f18856b = null;
    }

    /* renamed from: b */
    public void m20461b(String msgId) {
        InterfaceC6285b<?> interfaceC6285bRemove = this.f18857a.remove(msgId);
        if (interfaceC6285bRemove != null) {
            interfaceC6285bRemove.cancel();
        }
    }

    /* renamed from: c */
    public void m20462c() {
        if (this.f18857a.isEmpty()) {
            return;
        }
        Iterator<String> it = this.f18857a.keySet().iterator();
        while (it.hasNext()) {
            m20461b(it.next());
        }
    }

    /* renamed from: f */
    public void m20463f(final AgentResult agentResult, final AbstractC7375d askMessage, final String answerId) {
        InterfaceC6285b<?> interfaceC6285bM20988a = C6284a.m20988a(new InterfaceC6286c() { // from class: k6.a
            @Override // p286n4.InterfaceC6286c
            public final Object doInBackground() {
                return C6101b.m20459e(agentResult, askMessage, answerId);
            }
        });
        interfaceC6285bM20988a.mo20990a(new a(answerId, askMessage));
        this.f18857a.put(answerId, interfaceC6285bM20988a);
    }
}
