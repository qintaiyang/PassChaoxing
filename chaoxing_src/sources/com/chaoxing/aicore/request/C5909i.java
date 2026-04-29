package com.chaoxing.aicore.request;

import com.chaoxing.aicommon.async.AiCallData;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.config.preset.AiCoze;
import com.chaoxing.aicore.coze.C5704f;
import com.chaoxing.aicore.coze.CozeConMode;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.data.AiRelationQuestion;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.AiAnswerWaitMessage;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.prop.RequestExtra;
import java.util.List;
import p776n4.C37868a;
import p776n4.InterfaceC37869b;
import p776n4.InterfaceC37870c;
import p776n4.InterfaceC37871d;
import p778n6.C37878a;
import p978u5.AbstractC40445d;
import p978u5.C40446e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5909i extends AbstractC5930t {

    /* renamed from: c */
    public static volatile C5909i f17337c;

    /* renamed from: b */
    public InterfaceC37869b<Boolean> f17338b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.i$a */
    public class a implements InterfaceC37871d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC40445d f17339a;

        /* renamed from: b */
        public final /* synthetic */ String f17340b;

        /* renamed from: c */
        public final /* synthetic */ C5929s f17341c;

        public a(final AbstractC40445d val$askMessage, final String val$waitMsgId, final C5929s val$requestParam) {
            this.f17339a = val$askMessage;
            this.f17340b = val$waitMsgId;
            this.f17341c = val$requestParam;
        }

        @Override // p776n4.InterfaceC37871d
        public void onCancel() {
            C5909i.this.m20029l(this.f17340b, this.f17341c);
        }

        @Override // p776n4.InterfaceC37871d
        /* renamed from: a */
        public void mo3996a(AiCallData<Boolean> callData) {
            if (!callData.isSuccess() || !callData.getData().booleanValue()) {
                C5909i.this.m20030m(this.f17339a, this.f17340b, this.f17341c);
            } else {
                C5909i.this.m20024j(this.f17339a, this.f17340b, this.f17341c);
            }
        }
    }

    public C5909i() {
        super(RequesterType.coze_bridge);
    }

    /* renamed from: f */
    public static /* synthetic */ Boolean m20020f(C5929s c5929s, AiCozeConfig aiCozeConfig) {
        CozeConMode cozeConMode = c5929s.f17398d;
        if (AiCoze.m19077of(aiCozeConfig.getRobotId()) == AiCoze.relation_qa) {
            cozeConMode = CozeConMode.memory;
        }
        return Boolean.valueOf(C5704f.m19113k(aiCozeConfig, false, new CozeCourse(), cozeConMode));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m20024j(AbstractC40445d askMessage, String waitMsgId, C5929s param) {
        AiCoze aiCozeM19076of = AiCoze.m19076of(param.f17397c);
        if (AiCoze.relation_qa == aiCozeM19076of) {
            param.f17397c = aiCozeM19076of.config();
            param.f17400f = C5704f.m19112g().m19118i(aiCozeM19076of.getRobotId(), CozeConMode.memory);
            C5913m.m20069e0().mo4551e(askMessage, waitMsgId, param);
            return;
        }
        if (AiCoze.relation_question == aiCozeM19076of) {
            param.f17397c = aiCozeM19076of.config();
            param.f17400f = C5704f.m19112g().m19117h(aiCozeM19076of.getRobotId());
            C5911k.m20060Z(askMessage, waitMsgId, param);
            return;
        }
        if (AiCoze.photo_qa == aiCozeM19076of) {
            param.f17397c = aiCozeM19076of.config();
            param.f17400f = C5704f.m19112g().m19117h(aiCozeM19076of.getRobotId());
            m20028p(askMessage, param);
            C5924n.m20104Y().mo4551e(askMessage, waitMsgId, param);
            return;
        }
        if (AiCoze.summery_extraction == aiCozeM19076of) {
            param.f17397c = aiCozeM19076of.config();
            param.f17400f = C5704f.m19112g().m19118i(aiCozeM19076of.getRobotId(), CozeConMode.memory);
            C37878a.m155864X().mo4551e(askMessage, waitMsgId, param);
            return;
        }
        AiCozeConfig aiCozeConfig = param.f17397c;
        if (aiCozeConfig != null) {
            param.f17400f = C5704f.m19112g().m19117h(aiCozeConfig.getRobotId());
            m20028p(askMessage, param);
            C5924n.m20104Y().mo4551e(askMessage, waitMsgId, param);
        }
    }

    /* renamed from: k */
    public static C5909i m20025k() {
        if (f17337c == null) {
            synchronized (C5909i.class) {
                try {
                    if (f17337c == null) {
                        f17337c = new C5909i();
                    }
                } finally {
                }
            }
        }
        return f17337c;
    }

    /* renamed from: p */
    public static void m20028p(AbstractC40445d askMessage, C5929s param) {
        AiCozeConfig aiCozeConfig = param.f17397c;
        String str = param.f17400f;
        askMessage.m164471f0(aiCozeConfig.getRobotId());
        askMessage.m164494r0(str);
        MessageCenter.m19324q().m19329E(askMessage, new MessageSetting(false));
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: a */
    public void mo19779a(Object... data) {
        InterfaceC37869b<Boolean> interfaceC37869b = this.f17338b;
        if (interfaceC37869b != null) {
            interfaceC37869b.cancel();
            this.f17338b = null;
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: e */
    public void mo4551e(AbstractC40445d askMessage, String waitMsgId, final C5929s requestParam) {
        final AiCozeConfig aiCozeConfig;
        if (requestParam == null || (aiCozeConfig = requestParam.f17397c) == null) {
            return;
        }
        InterfaceC37869b<Boolean> interfaceC37869bM155840a = C37868a.m155840a(new InterfaceC37870c() { // from class: com.chaoxing.aicore.request.h
            @Override // p776n4.InterfaceC37870c
            public final Object doInBackground() {
                return C5909i.m20020f(requestParam, aiCozeConfig);
            }
        });
        this.f17338b = interfaceC37869bM155840a;
        interfaceC37869bM155840a.mo155842a(new a(askMessage, waitMsgId, requestParam));
    }

    /* renamed from: l */
    public final void m20029l(String waitMsgId, C5929s param) {
        if (AiCoze.m19076of(param.f17397c) == AiCoze.summery_extraction) {
            C37878a.m155866Z(waitMsgId, param, "");
            return;
        }
        AiErrorMessage aiErrorMessageM19383c = C5807m.m19383c(AiErrorMessage.ErrorType.force_stop);
        aiErrorMessageM19383c.m164458Y(waitMsgId);
        MessageCenter.m19324q().m19338v(aiErrorMessageM19383c);
    }

    /* renamed from: m */
    public final void m20030m(AbstractC40445d askMessage, String waitMsgId, C5929s param) {
        AiCoze aiCozeM19076of = AiCoze.m19076of(param.f17397c);
        if (aiCozeM19076of == AiCoze.relation_question) {
            C5911k.m20058W(waitMsgId);
            return;
        }
        if (aiCozeM19076of != AiCoze.photo_qa) {
            if (aiCozeM19076of == AiCoze.summery_extraction) {
                C37878a.m155866Z(waitMsgId, param, "");
                return;
            } else {
                C5906f.m19976r().mo4551e(askMessage, waitMsgId, new C5929s());
                return;
            }
        }
        List<AiAnalysisFile> listM134994b = RequestExtra.f17157h.m134994b(param.f17402h);
        if (listM134994b == null || listM134994b.isEmpty()) {
            return;
        }
        AiErrorMessage aiErrorMessageM19383c = C5807m.m19383c(AiErrorMessage.ErrorType.request_error);
        aiErrorMessageM19383c.m164458Y(waitMsgId);
        MessageCenter.m19324q().m19338v(aiErrorMessageM19383c);
    }

    /* renamed from: n */
    public static void m20026n(String content, AiCoze coze) {
        C40446e c40446eM19398r = C5807m.m19398r(content);
        c40446eM19398r.m164450P(coze.getAppId());
        c40446eM19398r.m164471f0(coze.getRobotId());
        AiPlatform aiPlatform = AiPlatform.star;
        c40446eM19398r.m164465c0(aiPlatform);
        MessageCenter.m19324q().m19327B(c40446eM19398r);
        AiAnswerWaitMessage aiAnswerWaitMessageM19395o = C5807m.m19395o();
        aiAnswerWaitMessageM19395o.m164465c0(aiPlatform);
        MessageCenter.m19324q().m19327B(aiAnswerWaitMessageM19395o);
        C5929s c5929s = new C5929s();
        c5929s.f17397c = coze.config();
        c5929s.f17398d = CozeConMode.create;
        m20025k().mo4551e(c40446eM19398r, aiAnswerWaitMessageM19395o.m164478j(), c5929s);
    }

    /* renamed from: o */
    public static void m20027o(AiRelationQuestion relationQuestion) {
        C40446e c40446eM19398r = C5807m.m19398r(relationQuestion.getTitle());
        c40446eM19398r.m164471f0(relationQuestion.getRobotId());
        c40446eM19398r.m164450P(relationQuestion.getAppId());
        AiPlatform aiPlatform = AiPlatform.star;
        c40446eM19398r.m164465c0(aiPlatform);
        MessageCenter.m19324q().m19327B(c40446eM19398r);
        AiAnswerWaitMessage aiAnswerWaitMessageM19395o = C5807m.m19395o();
        aiAnswerWaitMessageM19395o.m164465c0(aiPlatform);
        MessageCenter.m19324q().m19327B(aiAnswerWaitMessageM19395o);
        AiCozeConfig aiCozeConfig = new AiCozeConfig();
        aiCozeConfig.setAppId(relationQuestion.getAppId());
        aiCozeConfig.setRobotId(relationQuestion.getRobotId());
        C5929s c5929s = new C5929s();
        c5929s.f17397c = aiCozeConfig;
        m20025k().mo4551e(c40446eM19398r, aiAnswerWaitMessageM19395o.m164478j(), c5929s);
    }
}
