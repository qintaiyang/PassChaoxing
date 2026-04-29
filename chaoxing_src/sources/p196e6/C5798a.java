package p196e6;

import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.AiAnswerWaitMessage;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.C5403s;
import com.chaoxing.aicore.request.agent.HuoshanRequester;
import java.util.ArrayList;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import p207f6.C5847c;
import p207f6.C5848d;
import p333r6.AbstractC6767b;
import p333r6.InterfaceC6766a;
import p363u5.C7374c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5798a implements InterfaceC6766a {

    /* renamed from: c */
    public static volatile C5798a f18200c;

    /* renamed from: a */
    public final Map<AiAnalysisFile, a> f18201a = new ConcurrentHashMap();

    /* renamed from: b */
    public final AbstractC6767b f18202b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e6.a$a */
    public static class a {

        /* renamed from: a */
        public String f18203a;

        /* renamed from: b */
        public String f18204b;

        /* renamed from: c */
        public String f18205c;

        public a(String askId, String answerId, String question) {
            this.f18203a = askId;
            this.f18204b = answerId;
            this.f18205c = question;
        }
    }

    /* renamed from: f */
    public static C5798a m19532f() {
        if (f18200c == null) {
            synchronized (C5798a.class) {
                try {
                    if (f18200c == null) {
                        f18200c = new C5798a();
                    }
                } finally {
                }
            }
        }
        return f18200c;
    }

    @Override // p333r6.InterfaceC6766a
    /* renamed from: a */
    public void mo15882a(AiAnalysisFile analysisFile, String msg) {
        a aVarRemove = this.f18201a.remove(analysisFile);
        if (aVarRemove != null) {
            AiErrorMessage aiErrorMessageM16123c = C5281m.m16123c(AiErrorMessage.ErrorType.request_error);
            aiErrorMessageM16123c.m24680Y(aVarRemove.f18204b);
            MessageCenter.m16064q().m16078v(aiErrorMessageM16123c);
        }
    }

    @Override // p333r6.InterfaceC6766a
    /* renamed from: b */
    public void mo15883b(AiAnalysisFile analysisFile) {
        a aVarRemove = this.f18201a.remove(analysisFile);
        if (aVarRemove == null) {
            return;
        }
        C7374c c7374cM16137q = C5281m.m16137q(analysisFile.m15670d());
        c7374cM16137q.m24611A0(aVarRemove.f18205c);
        c7374cM16137q.m24680Y(aVarRemove.f18203a);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(analysisFile);
        C5403s c5403s = new C5403s();
        c5403s.f15675h.mo19909d(RequestExtra.f15430h, arrayList);
        HuoshanRequester.m16558u().mo16520e(c7374cM16137q, aVarRemove.f18204b, c5403s);
    }

    /* renamed from: e */
    public void m19534e() {
        this.f18202b.m22192b();
    }

    public C5798a() {
        C5847c c5847c = new C5847c();
        this.f18202b = c5847c;
        c5847c.m22198k(this);
    }

    /* renamed from: d */
    public void m19533d(String content, AiAgentImage agentImage) {
        MessageCenter.m16064q().m16067B(C5281m.m16138r(content));
        C7374c c7374cM16137q = C5281m.m16137q(agentImage);
        c7374cM16137q.m24676U(System.currentTimeMillis() + 10);
        c7374cM16137q.m24714q0(System.currentTimeMillis() + 10);
        MessageCenter.m16064q().m16067B(c7374cM16137q);
        AiAnswerWaitMessage aiAnswerWaitMessageM16135o = C5281m.m16135o();
        c7374cM16137q.m24676U(System.currentTimeMillis() + 20);
        c7374cM16137q.m24714q0(System.currentTimeMillis() + 20);
        MessageCenter.m16064q().m16078v(aiAnswerWaitMessageM16135o);
        AiAnalysisFile aiAnalysisFile = new AiAnalysisFile(agentImage, AnalysisFileType.image);
        this.f18201a.put(aiAnalysisFile, new a(c7374cM16137q.m24700j(), aiAnswerWaitMessageM16135o.m24700j(), content));
        this.f18202b.m22200m(aiAnalysisFile, new C5848d(UUID.randomUUID().toString()));
    }

    @Override // p333r6.InterfaceC6766a
    /* renamed from: c */
    public void mo15884c(AiAnalysisFile analysisFile, int progress) {
    }
}
