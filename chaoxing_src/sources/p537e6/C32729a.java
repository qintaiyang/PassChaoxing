package p537e6;

import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.AiAnswerWaitMessage;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.C5929s;
import com.chaoxing.aicore.request.agent.HuoshanRequester;
import java.util.ArrayList;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import p567f6.C32978c;
import p567f6.C32979d;
import p911r6.AbstractC39461b;
import p911r6.InterfaceC39460a;
import p978u5.C40444c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32729a implements InterfaceC39460a {

    /* renamed from: c */
    public static volatile C32729a f126303c;

    /* renamed from: a */
    public final Map<AiAnalysisFile, a> f126304a = new ConcurrentHashMap();

    /* renamed from: b */
    public final AbstractC39461b f126305b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e6.a$a */
    public static class a {

        /* renamed from: a */
        public String f126306a;

        /* renamed from: b */
        public String f126307b;

        /* renamed from: c */
        public String f126308c;

        public a(String askId, String answerId, String question) {
            this.f126306a = askId;
            this.f126307b = answerId;
            this.f126308c = question;
        }
    }

    /* renamed from: f */
    public static C32729a m133107f() {
        if (f126303c == null) {
            synchronized (C32729a.class) {
                try {
                    if (f126303c == null) {
                        f126303c = new C32729a();
                    }
                } finally {
                }
            }
        }
        return f126303c;
    }

    @Override // p911r6.InterfaceC39460a
    /* renamed from: a */
    public void mo19142a(AiAnalysisFile analysisFile, String msg) {
        a aVarRemove = this.f126304a.remove(analysisFile);
        if (aVarRemove != null) {
            AiErrorMessage aiErrorMessageM19383c = C5807m.m19383c(AiErrorMessage.ErrorType.request_error);
            aiErrorMessageM19383c.m164458Y(aVarRemove.f126307b);
            MessageCenter.m19324q().m19338v(aiErrorMessageM19383c);
        }
    }

    @Override // p911r6.InterfaceC39460a
    /* renamed from: b */
    public void mo19143b(AiAnalysisFile analysisFile) {
        a aVarRemove = this.f126304a.remove(analysisFile);
        if (aVarRemove == null) {
            return;
        }
        C40444c c40444cM19397q = C5807m.m19397q(analysisFile.m18930d());
        c40444cM19397q.m164389A0(aVarRemove.f126308c);
        c40444cM19397q.m164458Y(aVarRemove.f126306a);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(analysisFile);
        C5929s c5929s = new C5929s();
        c5929s.f17402h.mo134988d(RequestExtra.f17157h, arrayList);
        HuoshanRequester.m19817u().mo4551e(c40444cM19397q, aVarRemove.f126307b, c5929s);
    }

    /* renamed from: e */
    public void m133109e() {
        this.f126305b.m160247b();
    }

    public C32729a() {
        C32978c c32978c = new C32978c();
        this.f126305b = c32978c;
        c32978c.m160253k(this);
    }

    /* renamed from: d */
    public void m133108d(String content, AiAgentImage agentImage) {
        MessageCenter.m19324q().m19327B(C5807m.m19398r(content));
        C40444c c40444cM19397q = C5807m.m19397q(agentImage);
        c40444cM19397q.m164454U(System.currentTimeMillis() + 10);
        c40444cM19397q.m164492q0(System.currentTimeMillis() + 10);
        MessageCenter.m19324q().m19327B(c40444cM19397q);
        AiAnswerWaitMessage aiAnswerWaitMessageM19395o = C5807m.m19395o();
        c40444cM19397q.m164454U(System.currentTimeMillis() + 20);
        c40444cM19397q.m164492q0(System.currentTimeMillis() + 20);
        MessageCenter.m19324q().m19338v(aiAnswerWaitMessageM19395o);
        AiAnalysisFile aiAnalysisFile = new AiAnalysisFile(agentImage, AnalysisFileType.image);
        this.f126304a.put(aiAnalysisFile, new a(c40444cM19397q.m164478j(), aiAnswerWaitMessageM19395o.m164478j(), content));
        this.f126305b.m160255m(aiAnalysisFile, new C32979d(UUID.randomUUID().toString()));
    }

    @Override // p911r6.InterfaceC39460a
    /* renamed from: c */
    public void mo19144c(AiAnalysisFile analysisFile, int progress) {
    }
}
