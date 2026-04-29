package p708k6;

import com.chaoxing.aicommon.async.AiCallData;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.C5806l;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.request.C5905e;
import com.chaoxing.aicore.request.C5929s;
import com.chaoxing.aicore.request.model.AgentResult;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p1145z4.C41869a;
import p776n4.C37868a;
import p776n4.InterfaceC37869b;
import p776n4.InterfaceC37870c;
import p776n4.InterfaceC37871d;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k6.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C35266b {

    /* renamed from: b */
    public static volatile C35266b f133183b;

    /* renamed from: a */
    public final Map<String, InterfaceC37869b<?>> f133184a = new ConcurrentHashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k6.b$a */
    public class a implements InterfaceC37871d<AbstractC40454m> {

        /* renamed from: a */
        public final /* synthetic */ String f133185a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC40445d f133186b;

        public a(final String val$answerId, final AbstractC40445d val$askMessage) {
            this.f133185a = val$answerId;
            this.f133186b = val$askMessage;
        }

        @Override // p776n4.InterfaceC37871d
        public void onCancel() {
            AiErrorMessage aiErrorMessageM19383c = C5807m.m19383c(AiErrorMessage.ErrorType.force_stop);
            aiErrorMessageM19383c.m164458Y(this.f133185a);
            MessageCenter.m19324q().m19338v(aiErrorMessageM19383c);
        }

        @Override // p776n4.InterfaceC37871d
        /* renamed from: a */
        public void mo3996a(AiCallData<AbstractC40454m> data) {
            if (data.isSuccess() && data.getData() != null) {
                AbstractC40454m data2 = data.getData();
                data2.m164458Y(this.f133185a);
                MessageCenter.m19324q().m19338v(data2);
                return;
            }
            C5905e.m19954i(this.f133186b, this.f133185a, new C5929s());
        }
    }

    /* renamed from: d */
    public static C35266b m140346d() {
        if (f133183b == null) {
            synchronized (C35266b.class) {
                try {
                    if (f133183b == null) {
                        f133183b = new C35266b();
                    }
                } finally {
                }
            }
        }
        return f133183b;
    }

    /* renamed from: e */
    public static AbstractC40454m m140347e(AgentResult agentResult, AbstractC40445d askMessage, String answerId) {
        AiData aiData = new AiData();
        aiData.setAnswerType("TEXT");
        AiData.CmdAnswer cmdAnswer = new AiData.CmdAnswer();
        cmdAnswer.setCmd(agentResult.getUrl());
        aiData.setCmdAnswer(C41869a.m169307g(cmdAnswer));
        return C5806l.m19378c().mo19380b(askMessage, answerId, aiData);
    }

    /* renamed from: g */
    public static void m140348g() {
        if (f133183b != null) {
            f133183b.m140350c();
        }
        f133183b = null;
    }

    /* renamed from: b */
    public void m140349b(String msgId) {
        InterfaceC37869b<?> interfaceC37869bRemove = this.f133184a.remove(msgId);
        if (interfaceC37869bRemove != null) {
            interfaceC37869bRemove.cancel();
        }
    }

    /* renamed from: c */
    public void m140350c() {
        if (this.f133184a.isEmpty()) {
            return;
        }
        Iterator<String> it = this.f133184a.keySet().iterator();
        while (it.hasNext()) {
            m140349b(it.next());
        }
    }

    /* renamed from: f */
    public void m140351f(final AgentResult agentResult, final AbstractC40445d askMessage, final String answerId) {
        InterfaceC37869b<?> interfaceC37869bM155840a = C37868a.m155840a(new InterfaceC37870c() { // from class: k6.a
            @Override // p776n4.InterfaceC37870c
            public final Object doInBackground() {
                return C35266b.m140347e(agentResult, askMessage, answerId);
            }
        });
        interfaceC37869bM155840a.mo155842a(new a(answerId, askMessage));
        this.f133184a.put(answerId, interfaceC37869bM155840a);
    }
}
