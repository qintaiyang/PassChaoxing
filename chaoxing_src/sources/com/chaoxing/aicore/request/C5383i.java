package com.chaoxing.aicore.request;

import com.chaoxing.aicommon.async.AiCallData;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.config.preset.AiCoze;
import com.chaoxing.aicore.coze.C5178f;
import com.chaoxing.aicore.coze.CozeConMode;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.data.AiRelationQuestion;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.AiAnswerWaitMessage;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.prop.RequestExtra;
import java.util.List;
import p286n4.C6284a;
import p286n4.InterfaceC6285b;
import p286n4.InterfaceC6286c;
import p286n4.InterfaceC6287d;
import p288n6.C6292a;
import p363u5.AbstractC7375d;
import p363u5.C7376e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5383i extends AbstractC5404t {

    /* renamed from: c */
    public static volatile C5383i f15610c;

    /* renamed from: b */
    public InterfaceC6285b<Boolean> f15611b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.i$a */
    public class a implements InterfaceC6287d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC7375d f15612a;

        /* renamed from: b */
        public final /* synthetic */ String f15613b;

        /* renamed from: c */
        public final /* synthetic */ C5403s f15614c;

        public a(final AbstractC7375d val$askMessage, final String val$waitMsgId, final C5403s val$requestParam) {
            this.f15612a = val$askMessage;
            this.f15613b = val$waitMsgId;
            this.f15614c = val$requestParam;
        }

        @Override // p286n4.InterfaceC6287d
        public void onCancel() {
            C5383i.this.m16770l(this.f15613b, this.f15614c);
        }

        @Override // p286n4.InterfaceC6287d
        /* renamed from: a */
        public void mo1967a(AiCallData<Boolean> callData) {
            if (!callData.isSuccess() || !callData.getData().booleanValue()) {
                C5383i.this.m16771m(this.f15612a, this.f15613b, this.f15614c);
            } else {
                C5383i.this.m16765j(this.f15612a, this.f15613b, this.f15614c);
            }
        }
    }

    public C5383i() {
        super(RequesterType.coze_bridge);
    }

    /* renamed from: f */
    public static /* synthetic */ Boolean m16761f(C5403s c5403s, AiCozeConfig aiCozeConfig) {
        CozeConMode cozeConMode = c5403s.f15671d;
        if (AiCoze.m15817of(aiCozeConfig.getRobotId()) == AiCoze.relation_qa) {
            cozeConMode = CozeConMode.memory;
        }
        return Boolean.valueOf(C5178f.m15853k(aiCozeConfig, false, new CozeCourse(), cozeConMode));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m16765j(AbstractC7375d askMessage, String waitMsgId, C5403s param) {
        AiCoze aiCozeM15816of = AiCoze.m15816of(param.f15670c);
        if (AiCoze.relation_qa == aiCozeM15816of) {
            param.f15670c = aiCozeM15816of.config();
            param.f15673f = C5178f.m15852g().m15858i(aiCozeM15816of.getRobotId(), CozeConMode.memory);
            C5387m.m16810e0().mo16520e(askMessage, waitMsgId, param);
            return;
        }
        if (AiCoze.relation_question == aiCozeM15816of) {
            param.f15670c = aiCozeM15816of.config();
            param.f15673f = C5178f.m15852g().m15857h(aiCozeM15816of.getRobotId());
            C5385k.m16801Z(askMessage, waitMsgId, param);
            return;
        }
        if (AiCoze.photo_qa == aiCozeM15816of) {
            param.f15670c = aiCozeM15816of.config();
            param.f15673f = C5178f.m15852g().m15857h(aiCozeM15816of.getRobotId());
            m16769p(askMessage, param);
            C5398n.m16845Y().mo16520e(askMessage, waitMsgId, param);
            return;
        }
        if (AiCoze.summery_extraction == aiCozeM15816of) {
            param.f15670c = aiCozeM15816of.config();
            param.f15673f = C5178f.m15852g().m15858i(aiCozeM15816of.getRobotId(), CozeConMode.memory);
            C6292a.m20998X().mo16520e(askMessage, waitMsgId, param);
            return;
        }
        AiCozeConfig aiCozeConfig = param.f15670c;
        if (aiCozeConfig != null) {
            param.f15673f = C5178f.m15852g().m15857h(aiCozeConfig.getRobotId());
            m16769p(askMessage, param);
            C5398n.m16845Y().mo16520e(askMessage, waitMsgId, param);
        }
    }

    /* renamed from: k */
    public static C5383i m16766k() {
        if (f15610c == null) {
            synchronized (C5383i.class) {
                try {
                    if (f15610c == null) {
                        f15610c = new C5383i();
                    }
                } finally {
                }
            }
        }
        return f15610c;
    }

    /* renamed from: p */
    public static void m16769p(AbstractC7375d askMessage, C5403s param) {
        AiCozeConfig aiCozeConfig = param.f15670c;
        String str = param.f15673f;
        askMessage.m24693f0(aiCozeConfig.getRobotId());
        askMessage.m24716r0(str);
        MessageCenter.m16064q().m16069E(askMessage, new MessageSetting(false));
    }

    @Override // com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: a */
    public void mo16519a(Object... data) {
        InterfaceC6285b<Boolean> interfaceC6285b = this.f15611b;
        if (interfaceC6285b != null) {
            interfaceC6285b.cancel();
            this.f15611b = null;
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: e */
    public void mo16520e(AbstractC7375d askMessage, String waitMsgId, final C5403s requestParam) {
        final AiCozeConfig aiCozeConfig;
        if (requestParam == null || (aiCozeConfig = requestParam.f15670c) == null) {
            return;
        }
        InterfaceC6285b<Boolean> interfaceC6285bM20988a = C6284a.m20988a(new InterfaceC6286c() { // from class: com.chaoxing.aicore.request.h
            @Override // p286n4.InterfaceC6286c
            public final Object doInBackground() {
                return C5383i.m16761f(requestParam, aiCozeConfig);
            }
        });
        this.f15611b = interfaceC6285bM20988a;
        interfaceC6285bM20988a.mo20990a(new a(askMessage, waitMsgId, requestParam));
    }

    /* renamed from: l */
    public final void m16770l(String waitMsgId, C5403s param) {
        if (AiCoze.m15816of(param.f15670c) == AiCoze.summery_extraction) {
            C6292a.m21000Z(waitMsgId, param, "");
            return;
        }
        AiErrorMessage aiErrorMessageM16123c = C5281m.m16123c(AiErrorMessage.ErrorType.force_stop);
        aiErrorMessageM16123c.m24680Y(waitMsgId);
        MessageCenter.m16064q().m16078v(aiErrorMessageM16123c);
    }

    /* renamed from: m */
    public final void m16771m(AbstractC7375d askMessage, String waitMsgId, C5403s param) {
        AiCoze aiCozeM15816of = AiCoze.m15816of(param.f15670c);
        if (aiCozeM15816of == AiCoze.relation_question) {
            C5385k.m16799W(waitMsgId);
            return;
        }
        if (aiCozeM15816of != AiCoze.photo_qa) {
            if (aiCozeM15816of == AiCoze.summery_extraction) {
                C6292a.m21000Z(waitMsgId, param, "");
                return;
            } else {
                C5380f.m16717r().mo16520e(askMessage, waitMsgId, new C5403s());
                return;
            }
        }
        List<AiAnalysisFile> listM19915b = RequestExtra.f15430h.m19915b(param.f15675h);
        if (listM19915b == null || listM19915b.isEmpty()) {
            return;
        }
        AiErrorMessage aiErrorMessageM16123c = C5281m.m16123c(AiErrorMessage.ErrorType.request_error);
        aiErrorMessageM16123c.m24680Y(waitMsgId);
        MessageCenter.m16064q().m16078v(aiErrorMessageM16123c);
    }

    /* renamed from: n */
    public static void m16767n(String content, AiCoze coze) {
        C7376e c7376eM16138r = C5281m.m16138r(content);
        c7376eM16138r.m24672P(coze.getAppId());
        c7376eM16138r.m24693f0(coze.getRobotId());
        AiPlatform aiPlatform = AiPlatform.star;
        c7376eM16138r.m24687c0(aiPlatform);
        MessageCenter.m16064q().m16067B(c7376eM16138r);
        AiAnswerWaitMessage aiAnswerWaitMessageM16135o = C5281m.m16135o();
        aiAnswerWaitMessageM16135o.m24687c0(aiPlatform);
        MessageCenter.m16064q().m16067B(aiAnswerWaitMessageM16135o);
        C5403s c5403s = new C5403s();
        c5403s.f15670c = coze.config();
        c5403s.f15671d = CozeConMode.create;
        m16766k().mo16520e(c7376eM16138r, aiAnswerWaitMessageM16135o.m24700j(), c5403s);
    }

    /* renamed from: o */
    public static void m16768o(AiRelationQuestion relationQuestion) {
        C7376e c7376eM16138r = C5281m.m16138r(relationQuestion.getTitle());
        c7376eM16138r.m24693f0(relationQuestion.getRobotId());
        c7376eM16138r.m24672P(relationQuestion.getAppId());
        AiPlatform aiPlatform = AiPlatform.star;
        c7376eM16138r.m24687c0(aiPlatform);
        MessageCenter.m16064q().m16067B(c7376eM16138r);
        AiAnswerWaitMessage aiAnswerWaitMessageM16135o = C5281m.m16135o();
        aiAnswerWaitMessageM16135o.m24687c0(aiPlatform);
        MessageCenter.m16064q().m16067B(aiAnswerWaitMessageM16135o);
        AiCozeConfig aiCozeConfig = new AiCozeConfig();
        aiCozeConfig.setAppId(relationQuestion.getAppId());
        aiCozeConfig.setRobotId(relationQuestion.getRobotId());
        C5403s c5403s = new C5403s();
        c5403s.f15670c = aiCozeConfig;
        m16766k().mo16520e(c7376eM16138r, aiAnswerWaitMessageM16135o.m24700j(), c5403s);
    }
}
