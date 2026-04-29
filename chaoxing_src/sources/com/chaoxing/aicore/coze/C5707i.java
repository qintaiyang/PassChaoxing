package com.chaoxing.aicore.coze;

import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.config.preset.AiCoze;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.AiAnswerWaitMessage;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.C5909i;
import com.chaoxing.aicore.request.C5929s;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p674j5.C35054f;
import p674j5.C35055g;
import p911r6.AbstractC39461b;
import p911r6.InterfaceC39460a;
import p978u5.AbstractC40445d;
import p978u5.C40444c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.coze.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5707i implements InterfaceC39460a {

    /* renamed from: c */
    public static volatile C5707i f16964c;

    /* renamed from: a */
    public final Map<AiAnalysisFile, a> f16965a = new ConcurrentHashMap();

    /* renamed from: b */
    public final AbstractC39461b f16966b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.coze.i$a */
    public static class a {

        /* renamed from: a */
        public String f16967a;

        /* renamed from: b */
        public String f16968b;

        public a(String askId, String answerId) {
            this.f16967a = askId;
            this.f16968b = answerId;
        }
    }

    /* renamed from: f */
    public static C5707i m19141f() {
        if (f16964c == null) {
            synchronized (C5707i.class) {
                try {
                    if (f16964c == null) {
                        f16964c = new C5707i();
                    }
                } finally {
                }
            }
        }
        return f16964c;
    }

    @Override // p911r6.InterfaceC39460a
    /* renamed from: a */
    public void mo19142a(AiAnalysisFile analysisFile, String msg) {
        a aVarRemove = this.f16965a.remove(analysisFile);
        if (aVarRemove != null) {
            AiErrorMessage aiErrorMessageM19383c = C5807m.m19383c(AiErrorMessage.ErrorType.request_error);
            aiErrorMessageM19383c.m164458Y(aVarRemove.f16968b);
            MessageCenter.m19324q().m19338v(aiErrorMessageM19383c);
        }
    }

    @Override // p911r6.InterfaceC39460a
    /* renamed from: b */
    public void mo19143b(AiAnalysisFile analysisFile) {
        a aVarRemove = this.f16965a.remove(analysisFile);
        if (aVarRemove == null) {
            return;
        }
        AbstractC40445d abstractC40445dM19397q = analysisFile.m18931e() == AnalysisFileType.image ? C5807m.m19397q(analysisFile.m18930d()) : C5807m.m19396p(analysisFile.m18929c());
        abstractC40445dM19397q.m164389A0("讲解一下这道题");
        abstractC40445dM19397q.m164458Y(aVarRemove.f16967a);
        abstractC40445dM19397q.m164454U(System.currentTimeMillis());
        abstractC40445dM19397q.m164492q0(System.currentTimeMillis());
        AiCoze aiCoze = AiCoze.photo_qa;
        abstractC40445dM19397q.m164471f0(aiCoze.getRobotId());
        abstractC40445dM19397q.m164450P(aiCoze.getAppId());
        abstractC40445dM19397q.m164465c0(AiPlatform.star);
        C5929s c5929s = new C5929s();
        c5929s.f17397c = aiCoze.config();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(analysisFile);
        c5929s.f17402h.mo134988d(RequestExtra.f17157h, arrayList);
        c5929s.f17398d = CozeConMode.create;
        C5909i.m20025k().mo4551e(abstractC40445dM19397q, aVarRemove.f16968b, c5929s);
    }

    /* renamed from: e */
    public void m19146e() {
        this.f16966b.m160247b();
    }

    public C5707i() {
        C35054f c35054f = new C35054f();
        this.f16966b = c35054f;
        c35054f.m160253k(this);
    }

    /* renamed from: d */
    public void m19145d(AiAgentImage agentImage) {
        C40444c c40444cM19397q = C5807m.m19397q(agentImage);
        c40444cM19397q.m164454U(System.currentTimeMillis());
        c40444cM19397q.m164492q0(System.currentTimeMillis());
        AiCoze aiCoze = AiCoze.photo_qa;
        c40444cM19397q.m164471f0(aiCoze.getRobotId());
        c40444cM19397q.m164450P(aiCoze.getAppId());
        AiPlatform aiPlatform = AiPlatform.star;
        c40444cM19397q.m164465c0(aiPlatform);
        MessageCenter.m19324q().m19327B(c40444cM19397q);
        AiAnswerWaitMessage aiAnswerWaitMessageM19395o = C5807m.m19395o();
        aiAnswerWaitMessageM19395o.m164465c0(aiPlatform);
        MessageCenter.m19324q().m19327B(aiAnswerWaitMessageM19395o);
        AiAnalysisFile aiAnalysisFile = new AiAnalysisFile(agentImage, AnalysisFileType.image);
        this.f16965a.put(aiAnalysisFile, new a(c40444cM19397q.m164478j(), aiAnswerWaitMessageM19395o.m164478j()));
        this.f16966b.m160255m(aiAnalysisFile, new C35055g(aiCoze.getAppId()));
    }

    @Override // p911r6.InterfaceC39460a
    /* renamed from: c */
    public void mo19144c(AiAnalysisFile analysisFile, int progress) {
    }
}
