package com.chaoxing.aicore.coze;

import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.config.preset.AiCoze;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.AiAnswerWaitMessage;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.C5383i;
import com.chaoxing.aicore.request.C5403s;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p247j5.C6080f;
import p247j5.C6081g;
import p333r6.AbstractC6767b;
import p333r6.InterfaceC6766a;
import p363u5.AbstractC7375d;
import p363u5.C7374c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.coze.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5181i implements InterfaceC6766a {

    /* renamed from: c */
    public static volatile C5181i f15237c;

    /* renamed from: a */
    public final Map<AiAnalysisFile, a> f15238a = new ConcurrentHashMap();

    /* renamed from: b */
    public final AbstractC6767b f15239b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.coze.i$a */
    public static class a {

        /* renamed from: a */
        public String f15240a;

        /* renamed from: b */
        public String f15241b;

        public a(String askId, String answerId) {
            this.f15240a = askId;
            this.f15241b = answerId;
        }
    }

    /* renamed from: f */
    public static C5181i m15881f() {
        if (f15237c == null) {
            synchronized (C5181i.class) {
                try {
                    if (f15237c == null) {
                        f15237c = new C5181i();
                    }
                } finally {
                }
            }
        }
        return f15237c;
    }

    @Override // p333r6.InterfaceC6766a
    /* renamed from: a */
    public void mo15882a(AiAnalysisFile analysisFile, String msg) {
        a aVarRemove = this.f15238a.remove(analysisFile);
        if (aVarRemove != null) {
            AiErrorMessage aiErrorMessageM16123c = C5281m.m16123c(AiErrorMessage.ErrorType.request_error);
            aiErrorMessageM16123c.m24680Y(aVarRemove.f15241b);
            MessageCenter.m16064q().m16078v(aiErrorMessageM16123c);
        }
    }

    @Override // p333r6.InterfaceC6766a
    /* renamed from: b */
    public void mo15883b(AiAnalysisFile analysisFile) {
        a aVarRemove = this.f15238a.remove(analysisFile);
        if (aVarRemove == null) {
            return;
        }
        AbstractC7375d abstractC7375dM16137q = analysisFile.m15671e() == AnalysisFileType.image ? C5281m.m16137q(analysisFile.m15670d()) : C5281m.m16136p(analysisFile.m15669c());
        abstractC7375dM16137q.m24611A0("讲解一下这道题");
        abstractC7375dM16137q.m24680Y(aVarRemove.f15240a);
        abstractC7375dM16137q.m24676U(System.currentTimeMillis());
        abstractC7375dM16137q.m24714q0(System.currentTimeMillis());
        AiCoze aiCoze = AiCoze.photo_qa;
        abstractC7375dM16137q.m24693f0(aiCoze.getRobotId());
        abstractC7375dM16137q.m24672P(aiCoze.getAppId());
        abstractC7375dM16137q.m24687c0(AiPlatform.star);
        C5403s c5403s = new C5403s();
        c5403s.f15670c = aiCoze.config();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(analysisFile);
        c5403s.f15675h.mo19909d(RequestExtra.f15430h, arrayList);
        c5403s.f15671d = CozeConMode.create;
        C5383i.m16766k().mo16520e(abstractC7375dM16137q, aVarRemove.f15241b, c5403s);
    }

    /* renamed from: e */
    public void m15886e() {
        this.f15239b.m22192b();
    }

    public C5181i() {
        C6080f c6080f = new C6080f();
        this.f15239b = c6080f;
        c6080f.m22198k(this);
    }

    /* renamed from: d */
    public void m15885d(AiAgentImage agentImage) {
        C7374c c7374cM16137q = C5281m.m16137q(agentImage);
        c7374cM16137q.m24676U(System.currentTimeMillis());
        c7374cM16137q.m24714q0(System.currentTimeMillis());
        AiCoze aiCoze = AiCoze.photo_qa;
        c7374cM16137q.m24693f0(aiCoze.getRobotId());
        c7374cM16137q.m24672P(aiCoze.getAppId());
        AiPlatform aiPlatform = AiPlatform.star;
        c7374cM16137q.m24687c0(aiPlatform);
        MessageCenter.m16064q().m16067B(c7374cM16137q);
        AiAnswerWaitMessage aiAnswerWaitMessageM16135o = C5281m.m16135o();
        aiAnswerWaitMessageM16135o.m24687c0(aiPlatform);
        MessageCenter.m16064q().m16067B(aiAnswerWaitMessageM16135o);
        AiAnalysisFile aiAnalysisFile = new AiAnalysisFile(agentImage, AnalysisFileType.image);
        this.f15238a.put(aiAnalysisFile, new a(c7374cM16137q.m24700j(), aiAnswerWaitMessageM16135o.m24700j()));
        this.f15239b.m22200m(aiAnalysisFile, new C6081g(aiCoze.getAppId()));
    }

    @Override // p333r6.InterfaceC6766a
    /* renamed from: c */
    public void mo15884c(AiAnalysisFile analysisFile, int progress) {
    }
}
