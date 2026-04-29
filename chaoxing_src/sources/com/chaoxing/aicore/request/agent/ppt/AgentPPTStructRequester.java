package com.chaoxing.aicore.request.agent.ppt;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ax.C2815a;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.AiAnswerWaitMessage;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.platform.star.session.AiSession;
import com.chaoxing.aicore.platform.star.session.C5869a;
import com.chaoxing.aicore.platform.star.session.C5871c;
import com.chaoxing.aicore.platform.star.session.CustomSessionData;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.AbstractC5930t;
import com.chaoxing.aicore.request.C5929s;
import com.chaoxing.aicore.request.RequesterType;
import com.chaoxing.aicore.request.agent.bean.AgentResponse;
import com.chaoxing.aicore.request.agent.bean.PPTTask;
import com.chaoxing.aicore.request.agent.bean.PPTTemplate;
import com.chaoxing.android.log.C6335d;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.sse.RealEventSource;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import org.json.JSONException;
import org.json.JSONObject;
import p1145z4.C41869a;
import p735l6.C37335c;
import p761m6.C37667e;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;
import p978u5.C40446e;
import p978u5.C40451j;
import p978u5.C40457p;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AgentPPTStructRequester extends AbstractC5930t {

    /* renamed from: d */
    public static final AgentPPTStructRequester f17255d = new AgentPPTStructRequester();

    /* renamed from: b */
    public InterfaceC39530d<AgentResponse<PPTTask>> f17256b;

    /* renamed from: c */
    public RealEventSource f17257c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum State {
        non,
        message,
        close,
        error,
        filter
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.ppt.AgentPPTStructRequester$a */
    public class C5891a implements InterfaceC39534f<AgentResponse<PPTTask>> {

        /* renamed from: a */
        public final /* synthetic */ String f17258a;

        /* renamed from: b */
        public final /* synthetic */ C5929s f17259b;

        public C5891a(final String val$answerId, final C5929s val$requestParam) {
            this.f17258a = val$answerId;
            this.f17259b = val$requestParam;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<AgentResponse<PPTTask>> call, Throwable throwable) {
            if (call.isCanceled()) {
                AgentPPTStructRequester.this.m19868r(this.f17258a, AiErrorMessage.ErrorType.force_stop, null);
            } else {
                AgentPPTStructRequester.this.m19868r(this.f17258a, AiErrorMessage.ErrorType.request_error, "[创建任务失败]");
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<AgentResponse<PPTTask>> call, C39533e0<AgentResponse<PPTTask>> response) {
            if (!response.m160417g()) {
                AgentPPTStructRequester.this.m19873y(this.f17258a, response.m160415e());
                return;
            }
            if (response.m160413a() == null || response.m160413a().getCode() != 1 || response.m160413a().getData() == null) {
                AgentPPTStructRequester.this.m19868r(this.f17258a, AiErrorMessage.ErrorType.request_error, "[创建任务失败]");
                return;
            }
            PPTTask data = response.m160413a().getData();
            C6335d.m22919d().m23008u().mo22905d(C5900c.f17279a, "create task:" + data.getId());
            AgentPPTStructRequester.this.m19874z(data, this.f17258a, this.f17259b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.ppt.AgentPPTStructRequester$b */
    public class C5892b extends C2815a<AgentResponse<String>> {
        public C5892b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.ppt.AgentPPTStructRequester$c */
    public class C5893c extends EventSourceListener {

        /* renamed from: a */
        public final /* synthetic */ AtomicReference f17262a;

        /* renamed from: b */
        public final /* synthetic */ PPTTask f17263b;

        /* renamed from: c */
        public final /* synthetic */ String f17264c;

        /* renamed from: d */
        public final /* synthetic */ C5929s f17265d;

        public C5893c(final AtomicReference val$stateRef, final PPTTask val$pptTask, final String val$answerId, final C5929s val$requestParam) {
            this.f17262a = val$stateRef;
            this.f17263b = val$pptTask;
            this.f17264c = val$answerId;
            this.f17265d = val$requestParam;
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onClosed(@NonNull EventSource eventSource) {
            super.onClosed(eventSource);
            AgentPPTStructRequester.this.m19866w(this.f17264c);
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onEvent(@NonNull EventSource eventSource, @Nullable String id2, @Nullable String type, @NonNull String data) {
            State stateM19864p = AgentPPTStructRequester.m19864p(type);
            if (this.f17262a.get() == State.non && stateM19864p == State.message) {
                AgentPPTStructRequester.this.m19870t(this.f17263b, this.f17264c, this.f17265d);
            }
            this.f17262a.set(stateM19864p);
            if (stateM19864p == State.message) {
                AgentPPTStructRequester.this.m19871u(this.f17264c, this.f17265d, data);
                return;
            }
            if (stateM19864p == State.close) {
                AgentPPTStructRequester.this.m19869s(this.f17264c, this.f17265d);
            } else if (stateM19864p == State.error || this.f17262a.get() == State.filter) {
                AgentPPTStructRequester.this.m19872v(this.f17264c);
            }
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onFailure(@NonNull EventSource eventSource, @Nullable Throwable t11, @Nullable Response response) {
            super.onFailure(eventSource, t11, response);
            AgentPPTStructRequester.this.m19867x(this.f17264c, eventSource);
        }
    }

    /* renamed from: u */
    public final void m19871u(String answerId, C5929s param, String data) {
        String strOptString = null;
        try {
            strOptString = new JSONObject(data).optString("content", null);
        } catch (JSONException unused) {
        }
        if (strOptString == null) {
            return;
        }
        MessageCenter.m19326u().m19533l(answerId, strOptString);
    }

    /* renamed from: y */
    public final void m19873y(String answerId, ResponseBody body) {
        String message = null;
        try {
            AgentResponse agentResponse = (AgentResponse) C41869a.m169302b(body.string(), new C5892b().m2969g());
            if (agentResponse.getCode() == 1000 && !TextUtils.isEmpty(agentResponse.getMessage())) {
                message = agentResponse.getMessage();
            }
        } catch (Exception unused) {
        }
        if (TextUtils.isEmpty(message)) {
            m19868r(answerId, AiErrorMessage.ErrorType.request_error, "[创建任务失败]");
            return;
        }
        m19868r(answerId, AiErrorMessage.ErrorType.request_error, "[" + message + "]");
    }

    public AgentPPTStructRequester() {
        super(RequesterType.agent_ppt_cn);
    }

    /* renamed from: o */
    public static void m19863o(AbstractC40454m message) {
        MessageExtra messageExtra = new MessageExtra();
        messageExtra.setSessionStatus(1);
        messageExtra.setSessionName("PPT创作");
        message.m164457X(messageExtra);
        AiSession aiSessionM19661h = C5869a.m19661h(4);
        aiSessionM19661h.setSessionId(message.m164439A());
        CustomSessionData customSessionData = new CustomSessionData();
        customSessionData.setId(CustomSessionData.ID_AI_PPT);
        customSessionData.setName("PPT创作");
        aiSessionM19661h.setCustomSessionData(customSessionData);
        C5871c.m19677n(aiSessionM19661h);
    }

    /* renamed from: p */
    public static State m19864p(String type) {
        return TextUtils.equals(type, "message") ? State.message : TextUtils.equals(type, "close") ? State.close : TextUtils.equals(type, "error") ? State.error : TextUtils.equals(type, "filter") ? State.filter : State.non;
    }

    /* renamed from: q */
    public static AgentPPTStructRequester m19865q() {
        return f17255d;
    }

    /* renamed from: A */
    public static void m19853A(String content, String sceneId, PPTTemplate template) {
        String string = UUID.randomUUID().toString();
        C40446e c40446eM19398r = C5807m.m19398r("帮我生成ppt：" + content);
        c40446eM19398r.m164389A0(content);
        c40446eM19398r.m164494r0(string);
        AiPlatform aiPlatform = AiPlatform.star;
        c40446eM19398r.m164465c0(aiPlatform);
        MessageCenter.m19324q().m19327B(c40446eM19398r);
        AiAnswerWaitMessage aiAnswerWaitMessageM19395o = C5807m.m19395o();
        aiAnswerWaitMessageM19395o.m164465c0(aiPlatform);
        MessageCenter.m19324q().m19338v(aiAnswerWaitMessageM19395o);
        C5929s c5929s = new C5929s();
        c5929s.f17400f = string;
        c5929s.f17402h.mo134988d(RequestExtra.f17159j, sceneId);
        c5929s.f17402h.mo134988d(RequestExtra.f17160k, template);
        m19865q().mo4551e(c40446eM19398r, aiAnswerWaitMessageM19395o.m164478j(), c5929s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public void m19866w(String answerId) {
        C40451j c40451jM19506e = MessageCenter.m19312D().m19506e(answerId);
        if (c40451jM19506e != null && c40451jM19506e.m164497t() != MessageStreamState.end) {
            MessageCenter.m19312D().m19507f(answerId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public void m19867x(String answerId, EventSource eventSource) {
        if (MessageCenter.m19326u().m19523b(answerId)) {
            MessageCenter.m19326u().m19526e(answerId);
        } else if (m20158b(eventSource)) {
            m19868r(answerId, AiErrorMessage.ErrorType.force_stop, null);
        } else {
            m19868r(answerId, AiErrorMessage.ErrorType.request_error, "创建任务失败");
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: a */
    public void mo19779a(Object... data) {
        MessageCenter.m19326u().m19527f();
        InterfaceC39530d<AgentResponse<PPTTask>> interfaceC39530d = this.f17256b;
        if (interfaceC39530d != null) {
            interfaceC39530d.cancel();
            this.f17256b = null;
        }
        RealEventSource realEventSource = this.f17257c;
        if (realEventSource != null) {
            realEventSource.cancel();
            this.f17257c = null;
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: e */
    public void mo4551e(AbstractC40445d askMessage, String answerId, C5929s requestParam) {
        InterfaceC39530d<AgentResponse<PPTTask>> interfaceC39530dM153601d = C37335c.m153601d(askMessage.mo164391w0());
        this.f17256b = interfaceC39530dM153601d;
        interfaceC39530dM153601d.mo160392i(new C5891a(answerId, requestParam));
    }

    /* renamed from: r */
    public final void m19868r(String answerId, AiErrorMessage.ErrorType errorType, String errorMsg) {
        if (!TextUtils.isEmpty(answerId)) {
            AiErrorMessage aiErrorMessageM19383c = C5807m.m19383c(errorType);
            aiErrorMessageM19383c.m164458Y(answerId);
            aiErrorMessageM19383c.m19438z0(errorMsg);
            MessageCenter.m19324q().m19338v(aiErrorMessageM19383c);
        }
        C6335d.m22919d().m23008u().mo22905d(C5900c.f17279a, "err:" + errorMsg);
    }

    /* renamed from: s */
    public final void m19869s(String answerId, C5929s param) {
        MessageCenter.m19326u().m19524c(answerId, "");
    }

    /* renamed from: t */
    public final void m19870t(PPTTask pptTask, String answerId, C5929s param) {
        C40457p c40457pM19532k = MessageCenter.m19326u().m19532k(answerId);
        c40457pM19532k.m164509A0().setId(pptTask.getId());
        c40457pM19532k.m164509A0().setName(pptTask.getTitle());
        c40457pM19532k.m164496s0(pptTask.getId());
        c40457pM19532k.m164494r0(param.f17400f);
        c40457pM19532k.m164509A0().setSceneId(RequestExtra.f17159j.m134994b(param.f17402h));
        PPTTemplate pPTTemplateM134994b = RequestExtra.f17160k.m134994b(param.f17402h);
        if (pPTTemplateM134994b != null) {
            c40457pM19532k.m164509A0().setTemplateId(pPTTemplateM134994b.getId());
            c40457pM19532k.m164509A0().setTemplateImg(pPTTemplateM134994b.getCover_img());
        }
        m19863o(c40457pM19532k);
        MessageCenter.m19324q().m19338v(c40457pM19532k);
    }

    /* renamed from: v */
    public final void m19872v(String answerId) {
        if (MessageCenter.m19326u().m19525d(answerId) != null) {
            MessageCenter.m19326u().m19526e(answerId);
        } else {
            m19868r(answerId, AiErrorMessage.ErrorType.request_error, "生成大纲失败");
        }
    }

    /* renamed from: z */
    public final void m19874z(PPTTask pptTask, String answerId, C5929s requestParam) {
        String string;
        String id2 = pptTask.getId();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("task_id", id2);
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = "";
        }
        RealEventSource realEventSource = new RealEventSource(new Request.Builder().url("https://agent.chaoxing.com/ali-text-search/aipptcn/api/ai/chat/network").post(RequestBody.create(MediaType.parse("application/json; charset=utf-8"), string)).build(), new C5893c(new AtomicReference(State.non), pptTask, answerId, requestParam));
        this.f17257c = realEventSource;
        realEventSource.connect(C37667e.m154746c());
    }
}
