package com.chaoxing.aicore.request;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicommon.utils.C5668m;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.data.AiDataModel;
import com.chaoxing.aicore.data.AiLLMData;
import com.chaoxing.aicore.data.TaskInfo;
import com.chaoxing.aicore.persistent.message.AiAgent;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5806l;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.platform.robot.C5852a;
import com.chaoxing.aicore.platform.robot.model.RobotDataModel;
import com.chaoxing.aicore.platform.robot.repository.C5861d;
import com.chaoxing.aicore.platform.star.session.C5871c;
import com.chaoxing.aicore.prop.RequestExtra;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import me.C37737b;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal.sse.RealEventSource;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import org.json.JSONException;
import org.json.JSONObject;
import p006a5.C0094d;
import p1145z4.C41869a;
import p566f5.C32966b;
import p761m6.C37667e;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;
import p978u5.C40447f;
import p978u5.C40451j;
import p978u5.C40453l;
import p978u5.C40455n;
import p978u5.C40460s;
import p978u5.C40461t;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5906f extends AbstractC5930t {

    /* renamed from: e */
    public static final String f17313e = "这个问题我还在学习中，换个问题试试吧~";

    /* renamed from: f */
    public static final String f17314f = "<think>";

    /* renamed from: g */
    public static final String f17315g = "</think>";

    /* renamed from: h */
    public static final C5906f f17316h = new C5906f();

    /* renamed from: b */
    public final Map<String, AbstractC40454m> f17317b;

    /* renamed from: c */
    public final Map<String, c> f17318c;

    /* renamed from: d */
    public RealEventSource f17319d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.f$a */
    public class a extends EventSourceListener {

        /* renamed from: a */
        public final /* synthetic */ AtomicBoolean f17320a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC40445d f17321b;

        /* renamed from: c */
        public final /* synthetic */ String f17322c;

        /* renamed from: d */
        public final /* synthetic */ C5929s f17323d;

        public a(final AtomicBoolean val$isMessageCreate, final AbstractC40445d val$askMessage, final String val$waitMsgId, final C5929s val$requestParam) {
            this.f17320a = val$isMessageCreate;
            this.f17321b = val$askMessage;
            this.f17322c = val$waitMsgId;
            this.f17323d = val$requestParam;
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onClosed(@NonNull EventSource eventSource) {
            super.onClosed(eventSource);
            C5906f.this.m19992L(this.f17322c);
            C5906f.this.f17317b.remove(this.f17322c);
            C5906f.this.m19988H(this.f17322c);
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onEvent(@NonNull EventSource eventSource, @Nullable String id2, @Nullable String type, @NonNull String data) {
            super.onEvent(eventSource, id2, type, data);
            if (this.f17320a.get()) {
                C5906f.this.m19986F(this.f17321b, this.f17322c, this.f17323d, data);
                return;
            }
            C5906f.this.m19987G(this.f17321b, this.f17322c, this.f17323d, (AiDataModel) C41869a.m169301a(data, AiDataModel.class));
            this.f17320a.set(true);
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onFailure(@NonNull EventSource eventSource, @Nullable Throwable t11, @Nullable Response response) {
            super.onFailure(eventSource, t11, response);
            C5906f.this.m19992L(this.f17322c);
            C5906f.this.f17317b.remove(this.f17322c);
            C5906f.this.m19989I(this.f17322c, this.f17323d, eventSource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.f$c */
    public static class c {

        /* renamed from: a */
        public String f17325a;

        /* renamed from: b */
        public String f17326b;

        /* renamed from: c */
        public String f17327c;
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: e */
    public void mo4551e(AbstractC40445d askMessage, String waitMsgId, C5929s requestParam) {
        mo19779a(Boolean.FALSE);
        String strMo164391w0 = askMessage.mo164391w0();
        AiRobotConfig aiRobotConfigM134027m = requestParam.f17396b;
        if (aiRobotConfigM134027m == null) {
            aiRobotConfigM134027m = C0094d.m405e().m134027m();
        }
        requestParam.f17396b = aiRobotConfigM134027m;
        askMessage.m164456W(aiRobotConfigM134027m.getRobotName());
        if (!MessageCenter.m19325s(askMessage)) {
            m19967N(askMessage, aiRobotConfigM134027m.getRobotId(), requestParam.f17400f);
        }
        RealEventSource realEventSource = new RealEventSource(m19974o(strMo164391w0, requestParam, askMessage.m164392x0()), new a(new AtomicBoolean(false), askMessage, waitMsgId, requestParam));
        this.f17319d = realEventSource;
        realEventSource.connect(C37667e.m154746c());
    }

    public C5906f() {
        super(RequesterType.robot);
        this.f17317b = new ConcurrentHashMap();
        this.f17318c = new ConcurrentHashMap();
    }

    /* renamed from: k */
    private void m19972k() {
        if (this.f17318c.isEmpty()) {
            return;
        }
        Iterator<String> it = this.f17318c.keySet().iterator();
        while (it.hasNext()) {
            c cVarRemove = this.f17318c.remove(it.next());
            if (cVarRemove != null) {
                m19973l(cVarRemove);
            }
        }
    }

    /* renamed from: l */
    public static void m19973l(c activeChat) {
        C5861d.m19639c(activeChat.f17325a, activeChat.f17326b, activeChat.f17327c).mo160392i(new b());
    }

    /* renamed from: o */
    public static Request m19974o(String question, C5929s requestParam, boolean isJson) throws NoSuchAlgorithmException {
        String string;
        JSONObject jSONObject;
        AiRobotConfig aiRobotConfig = requestParam.f17396b;
        String robotAppId = aiRobotConfig.getRobotAppId();
        String robotId = aiRobotConfig.getRobotId();
        String robotAppKey = aiRobotConfig.getRobotAppKey();
        String str = System.currentTimeMillis() + "";
        String strM134994b = RequestExtra.f17161l.m134994b(requestParam.f17402h);
        CozeCourse cozeCourseM134994b = RequestExtra.f17153d.m134994b(requestParam.f17402h);
        String uid = AiAccountManager.m18917c().m18919d().getUid();
        if (TextUtils.isEmpty(uid)) {
            uid = UUID.randomUUID().toString().replaceAll("\\-", "");
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (isJson) {
                jSONObject = new JSONObject(question);
            } else {
                jSONObject = new JSONObject();
                jSONObject.put("content", question);
            }
            jSONObject2.put("question", jSONObject);
            jSONObject2.put(C37737b.f139172f, robotAppId);
            jSONObject2.put("robotId", robotId);
            jSONObject2.put("timestamp", str);
            if (cozeCourseM134994b != null && !TextUtils.isEmpty(cozeCourseM134994b.getCourseId())) {
                uid = (cozeCourseM134994b.isTeacher() ? "lc_t_" : "lc_") + uid;
            }
            jSONObject2.put("uid", uid);
            if (!TextUtils.isEmpty(strM134994b)) {
                jSONObject2.put("extParams", strM134994b);
            }
            string = jSONObject2.toString();
        } catch (JSONException unused) {
            string = "";
        }
        String strM18904c = C5668m.m18904c(str + robotId + uid + robotAppKey);
        return new Request.Builder().url("https://robot.chaoxing.com/v1/api/sse/chat").addHeader("signature", TextUtils.isEmpty(strM18904c) ? "" : strM18904c).post(RequestBody.create(MediaType.parse("application/json; charset=utf-8"), string)).build();
    }

    /* renamed from: p */
    public static String m19975p(String robotId, TaskInfo taskInfo) {
        return robotId + "_" + taskInfo.getTaskId();
    }

    /* renamed from: r */
    public static C5906f m19976r() {
        return f17316h;
    }

    /* renamed from: t */
    public static boolean m19978t(String content) {
        try {
            new JSONObject(content);
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }

    /* renamed from: u */
    public static boolean m19979u(AbstractC40454m message, AiData data) {
        if ((message instanceof C40447f) || (message instanceof C40453l) || (message instanceof C40460s) || (message instanceof C40455n)) {
            return true;
        }
        return (!(message instanceof C40461t) || data == null || TextUtils.isEmpty(data.getMobileIframeUrl())) ? false : true;
    }

    /* renamed from: L */
    public final void m19992L(String answerId) {
        this.f17318c.remove(answerId);
    }

    /* renamed from: j */
    public final void m19994j(String answerId, C5929s param, String conversationId) {
        if (param.f17396b == null || TextUtils.isEmpty(conversationId)) {
            return;
        }
        c cVar = new c();
        cVar.f17325a = param.f17396b.getRobotAppId();
        cVar.f17326b = param.f17396b.getRobotAppKey();
        cVar.f17327c = conversationId;
        this.f17318c.put(answerId, cVar);
    }

    /* renamed from: m */
    public final AbstractC40454m m19995m(AbstractC40445d askMessage, String answerId, C5929s requestParam, AiData data) {
        return (!TextUtils.equals("TASK", data.getHitType()) || data.getTaskInfo() == null) ? m19984D(askMessage, answerId, requestParam, data) : m19983C(askMessage, answerId, requestParam, data);
    }

    /* renamed from: n */
    public final AbstractC40454m m19996n(AbstractC40445d askMessage, String answerId, C5929s requestParam, AiData data) {
        return (!TextUtils.equals("TASK", data.getHitType()) || data.getTaskInfo() == null) ? m19984D(askMessage, answerId, requestParam, data) : m19985E(askMessage, answerId, requestParam, data);
    }

    /* renamed from: y */
    public AbstractC40454m m20000y(AbstractC40445d askMessage, String answerId, C5929s requestParam, AiData data) {
        data.setAnswer("");
        C40451j c40451jM19513l = MessageCenter.m19312D().m19513l(answerId, data);
        c40451jM19513l.m164471f0(requestParam.f17396b.getRobotId());
        c40451jM19513l.m164456W(m19977s(data, askMessage.m164474h()));
        c40451jM19513l.m164465c0(requestParam.f17404j);
        return c40451jM19513l;
    }

    /* renamed from: N */
    public static void m19967N(AbstractC40445d askMessage, String robotId, String conversationId) {
        askMessage.m164471f0(robotId);
        askMessage.m164494r0(conversationId);
        MessageCenter.m19324q().m19329E(askMessage, new MessageSetting(false));
    }

    /* renamed from: s */
    public static String m19977s(AiData data, String askFromRobot) {
        if (C32966b.m134026l(data.getRobotId())) {
            if (TextUtils.isEmpty(data.getRobotNickname())) {
                return askFromRobot;
            }
            return data.getRobotNickname();
        }
        return "";
    }

    /* renamed from: v */
    public static void m19980v(String msgId, C5929s param, AiErrorMessage.ErrorType errorType) {
        if (!TextUtils.isEmpty(msgId)) {
            AiErrorMessage aiErrorMessageM19383c = C5807m.m19383c(errorType);
            aiErrorMessageM19383c.m164458Y(msgId);
            aiErrorMessageM19383c.m164471f0(param.f17396b.getRobotId());
            if (errorType != AiErrorMessage.ErrorType.force_stop) {
                aiErrorMessageM19383c.m19438z0(f17313e);
            }
            aiErrorMessageM19383c.m164448N(AiAgent.robot);
            aiErrorMessageM19383c.m164487n0(param.f17403i);
            aiErrorMessageM19383c.m164465c0(param.f17404j);
            MessageCenter.m19324q().m19338v(aiErrorMessageM19383c);
        }
    }

    /* renamed from: A */
    public AbstractC40454m m19981A(AbstractC40445d askMessage, String answerId, C5929s requestParam, AiData data) {
        AbstractC40454m abstractC40454mMo19380b = C5806l.m19378c().mo19380b(askMessage, answerId, data);
        abstractC40454mMo19380b.m164471f0(requestParam.f17396b.getRobotId());
        abstractC40454mMo19380b.m164465c0(requestParam.f17404j);
        if (abstractC40454mMo19380b instanceof C40461t) {
            ((C40461t) abstractC40454mMo19380b).m164531w0().setAnswer(f17313e);
        }
        return abstractC40454mMo19380b;
    }

    /* renamed from: B */
    public AbstractC40454m m19982B(AbstractC40445d askMessage, String answerId, C5929s requestParam, AiData data) {
        AbstractC40454m abstractC40454mMo19380b = C5806l.m19378c().mo19380b(askMessage, answerId, data);
        abstractC40454mMo19380b.m164471f0(requestParam.f17396b.getRobotId());
        abstractC40454mMo19380b.m164456W(m19977s(data, askMessage.m164474h()));
        abstractC40454mMo19380b.m164465c0(requestParam.f17404j);
        return abstractC40454mMo19380b;
    }

    /* renamed from: C */
    public AbstractC40454m m19983C(AbstractC40445d askMessage, String answerId, C5929s requestParam, AiData data) {
        TaskInfo taskInfo = data.getTaskInfo();
        String robotId = requestParam.f17396b.getRobotId();
        C40451j c40451jM19513l = MessageCenter.m19312D().m19513l(answerId, data);
        c40451jM19513l.m164471f0(robotId);
        c40451jM19513l.m164489o0(m19975p(robotId, taskInfo));
        c40451jM19513l.m164491p0(taskInfo.getTaskName());
        c40451jM19513l.m164456W(m19977s(data, askMessage.m164474h()));
        c40451jM19513l.m164465c0(requestParam.f17404j);
        return c40451jM19513l;
    }

    /* renamed from: D */
    public AbstractC40454m m19984D(AbstractC40445d askMessage, String answerId, C5929s requestParam, AiData data) {
        AbstractC40454m abstractC40454mMo19380b = C5806l.m19378c().mo19380b(askMessage, answerId, data);
        abstractC40454mMo19380b.m164471f0(requestParam.f17396b.getRobotId());
        abstractC40454mMo19380b.m164456W(m19977s(data, askMessage.m164474h()));
        abstractC40454mMo19380b.m164465c0(requestParam.f17404j);
        return abstractC40454mMo19380b;
    }

    /* renamed from: E */
    public AbstractC40454m m19985E(AbstractC40445d askMessage, String answerId, C5929s requestParam, AiData data) {
        TaskInfo taskInfo = data.getTaskInfo();
        String robotId = requestParam.f17396b.getRobotId();
        AbstractC40454m abstractC40454mMo19380b = C5806l.m19378c().mo19380b(askMessage, answerId, data);
        abstractC40454mMo19380b.m164458Y(answerId);
        abstractC40454mMo19380b.m164471f0(robotId);
        abstractC40454mMo19380b.m164489o0(m19975p(robotId, taskInfo));
        abstractC40454mMo19380b.m164491p0(taskInfo.getTaskName());
        abstractC40454mMo19380b.m164456W(m19977s(data, askMessage.m164474h()));
        abstractC40454mMo19380b.m164465c0(requestParam.f17404j);
        return abstractC40454mMo19380b;
    }

    /* renamed from: F */
    public final void m19986F(AbstractC40445d askMessage, String answerId, C5929s requestParam, String data) {
        C40451j c40451jM19506e = MessageCenter.m19312D().m19506e(answerId);
        if (c40451jM19506e != null && TextUtils.isEmpty(c40451jM19506e.m164500v())) {
            AiLLMData aiLLMDataM19613e = C5852a.m19613e(data);
            if (aiLLMDataM19613e.getRefSourceList() != null) {
                c40451jM19506e.m164531w0().setRefSources(aiLLMDataM19613e.getRefSourceList());
            }
            m19998w(askMessage, c40451jM19506e, aiLLMDataM19613e);
            return;
        }
        if (c40451jM19506e != null) {
            m19991K(askMessage, c40451jM19506e, requestParam, data);
            return;
        }
        AbstractC40454m abstractC40454m = this.f17317b.get(answerId);
        if (abstractC40454m != null) {
            m19990J(askMessage, abstractC40454m, data);
        }
    }

    /* renamed from: G */
    public final void m19987G(AbstractC40445d askMessage, String answerId, C5929s requestParam, AiDataModel dataModel) {
        AbstractC40454m abstractC40454mM19981A;
        if (dataModel.getStatusCode() != 0) {
            m19999x(answerId, requestParam, dataModel);
            return;
        }
        if (dataModel.getData() == null) {
            m19980v(answerId, requestParam, AiErrorMessage.ErrorType.request_error);
            return;
        }
        AiData data = dataModel.getData();
        m19993M(askMessage, data);
        String answerType = data.getAnswerType();
        if (TextUtils.equals("TEXT", answerType)) {
            abstractC40454mM19981A = m19996n(askMessage, answerId, requestParam, data);
        } else if (TextUtils.equals(C5807m.f17075d, answerType)) {
            abstractC40454mM19981A = m20000y(askMessage, answerId, requestParam, data);
        } else if (TextUtils.equals(C5807m.f17078g, answerType)) {
            abstractC40454mM19981A = m19982B(askMessage, answerId, requestParam, data);
        } else if (TextUtils.equals(C5807m.f17077f, answerType)) {
            abstractC40454mM19981A = m20001z(askMessage, answerId, requestParam, data);
        } else if (TextUtils.equals(C5807m.f17076e, answerType)) {
            abstractC40454mM19981A = m19995m(askMessage, answerId, requestParam, data);
        } else {
            abstractC40454mM19981A = m19981A(askMessage, answerId, requestParam, data);
        }
        abstractC40454mM19981A.m164496s0(data.getMessageId());
        abstractC40454mM19981A.m164494r0(data.getConversationId());
        abstractC40454mM19981A.m164448N(AiAgent.robot);
        abstractC40454mM19981A.m164449O((String) requestParam.f17402h.mo134987c(RequestExtra.f17162m));
        abstractC40454mM19981A.m164487n0(requestParam.f17403i);
        if (!MessageCenter.m19325s(abstractC40454mM19981A)) {
            m19967N(askMessage, requestParam.f17396b.getRobotId(), data.getConversationId());
        }
        if (requestParam.f17404j == AiPlatform.star) {
            if (abstractC40454mM19981A.m164476i() == null) {
                abstractC40454mM19981A.m164457X(new MessageExtra());
            }
            abstractC40454mM19981A.m164476i().setAgentTag(AiPlatform.robot.name());
            C5871c.m19679p(abstractC40454mM19981A, requestParam);
        }
        if (!(abstractC40454mM19981A instanceof C40451j)) {
            MessageCenter.m19324q().m19338v(abstractC40454mM19981A);
        }
        m19994j(answerId, requestParam, data.getConversationId());
    }

    /* renamed from: H */
    public void m19988H(String answerId) {
        m19992L(answerId);
        C40451j c40451jM19506e = MessageCenter.m19312D().m19506e(answerId);
        if (c40451jM19506e != null && c40451jM19506e.m164497t() != MessageStreamState.end) {
            MessageCenter.m19312D().m19507f(answerId);
        }
    }

    /* renamed from: I */
    public void m19989I(String answerId, C5929s requestParam, EventSource eventSource) {
        AiErrorMessage.ErrorType errorType;
        if (MessageCenter.m19312D().m19503b(answerId)) {
            MessageCenter.m19312D().m19507f(answerId);
            return;
        }
        if (m20158b(eventSource)) {
            errorType = AiErrorMessage.ErrorType.force_stop;
        } else {
            errorType = AiErrorMessage.ErrorType.request_error;
        }
        m19980v(answerId, requestParam, errorType);
    }

    /* renamed from: J */
    public void m19990J(AbstractC40445d askMessage, AbstractC40454m specialMessage, String data) {
        AiLLMData aiLLMDataM19613e = C5852a.m19613e(data);
        if (!aiLLMDataM19613e.isStop() && !aiLLMDataM19613e.isInterrupt()) {
            if (aiLLMDataM19613e.isTaskEnd()) {
                m19997q(specialMessage);
                MessageCenter.m19324q().m19329E(specialMessage, new MessageSetting(true));
                return;
            }
            return;
        }
        this.f17317b.remove(specialMessage.m164478j());
    }

    /* renamed from: K */
    public void m19991K(AbstractC40445d askMessage, C40451j answerMessage, C5929s requestParam, String content) {
        String answer;
        AiLLMData aiLLMDataM19613e = C5852a.m19613e(content);
        String str = "";
        if (!aiLLMDataM19613e.isStop() && !aiLLMDataM19613e.isInterrupt()) {
            AiData aiData = (AiData) C41869a.m169301a(content, AiData.class);
            AbstractC40454m abstractC40454mMo19380b = C5806l.m19378c().mo19380b(askMessage, answerMessage.m164478j(), aiData);
            if (m19979u(abstractC40454mMo19380b, aiData)) {
                abstractC40454mMo19380b.m164489o0(answerMessage.m164500v());
                abstractC40454mMo19380b.m164491p0(answerMessage.m164501w());
                abstractC40454mMo19380b.m164487n0(requestParam.f17403i);
                abstractC40454mMo19380b.m164465c0(requestParam.f17404j);
                MessageCenter.m19312D().m19512k(answerMessage.m164478j());
                MessageCenter.m19324q().m19338v(abstractC40454mMo19380b);
                this.f17317b.put(answerMessage.m164478j(), abstractC40454mMo19380b);
                return;
            }
            if (aiLLMDataM19613e.isTaskEnd()) {
                m19997q(answerMessage);
            }
            if (TextUtils.equals("TEXT", aiLLMDataM19613e.getAnswerType())) {
                if (aiLLMDataM19613e.getParticleText() != null) {
                    answer = aiLLMDataM19613e.getParticleText();
                } else {
                    answer = aiLLMDataM19613e.getAnswer();
                }
                if (answer != null) {
                    str = answer;
                }
                MessageCenter.m19312D().m19514m(answerMessage.m164478j(), str);
                return;
            }
            return;
        }
        MessageCenter.m19312D().m19505d(answerMessage.m164478j(), "");
    }

    /* renamed from: M */
    public final void m19993M(AbstractC40445d askMessage, AiData data) {
        if (C32966b.m134026l(data.getRobotId()) && TextUtils.isEmpty(askMessage.m164474h())) {
            askMessage.m164456W(data.getRobotNickname());
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: a */
    public void mo19779a(Object... data) {
        m19972k();
        this.f17317b.clear();
        MessageCenter.m19312D().m19508g();
        RealEventSource realEventSource = this.f17319d;
        if (realEventSource != null) {
            realEventSource.cancel();
            this.f17319d = null;
        }
    }

    /* renamed from: q */
    public final void m19997q(AbstractC40454m answerMessage) {
        MessageExtra messageExtraM164476i;
        if (answerMessage.m164476i() == null) {
            messageExtraM164476i = new MessageExtra();
        } else {
            messageExtraM164476i = answerMessage.m164476i();
        }
        messageExtraM164476i.setTaskFlowStatus(2);
        answerMessage.m164457X(messageExtraM164476i);
    }

    /* renamed from: w */
    public void m19998w(AbstractC40445d askMessage, C40451j answerMessage, AiLLMData data) {
        answerMessage.m164496s0(data.getMessageId());
        if (data.isStop()) {
            MessageCenter.m19312D().m19504c(answerMessage.m164478j());
            return;
        }
        String particleText = data.getParticleText();
        if (TextUtils.isEmpty(particleText) && !TextUtils.isEmpty(data.getAnswer()) && !m19978t(data.getAnswer())) {
            particleText = data.getAnswer();
        }
        boolean z11 = true;
        if (particleText.startsWith(f17314f)) {
            String strSubstring = particleText.substring(7);
            answerMessage.m164426B0(true);
            answerMessage.m164429E0(System.currentTimeMillis());
            MessageCenter.m19312D().m19515n(answerMessage.m164478j(), strSubstring, true);
            return;
        }
        int iIndexOf = particleText.indexOf(f17315g);
        if (iIndexOf >= 0) {
            String strSubstring2 = particleText.substring(0, iIndexOf);
            answerMessage.m164428D0(true);
            answerMessage.m164531w0().setThoughtChainTime(System.currentTimeMillis() - answerMessage.m164430x0());
            MessageCenter.m19312D().m19515n(answerMessage.m164478j(), strSubstring2, true);
            String strSubstring3 = particleText.substring(iIndexOf + 8);
            if (!strSubstring3.isEmpty()) {
                MessageCenter.m19312D().m19515n(answerMessage.m164478j(), strSubstring3, false);
                return;
            }
            return;
        }
        if (!answerMessage.m164431y0() || answerMessage.m164425A0()) {
            z11 = false;
        }
        MessageCenter.m19312D().m19515n(answerMessage.m164478j(), particleText, z11);
    }

    /* renamed from: x */
    public void m19999x(String answerId, C5929s requestParam, AiDataModel dataModel) {
        String msg;
        if (TextUtils.isEmpty(dataModel.getMsg())) {
            msg = f17313e;
        } else {
            msg = dataModel.getMsg();
        }
        AiData aiData = new AiData();
        aiData.setAnswerType("TEXT");
        aiData.setAnswer(msg);
        aiData.setServiceCode(dataModel.getStatusCode());
        C40461t c40461tM19393m = C5807m.m19393m(aiData);
        c40461tM19393m.m164458Y(answerId);
        c40461tM19393m.m164471f0(requestParam.f17396b.getRobotId());
        c40461tM19393m.m164448N(AiAgent.robot);
        c40461tM19393m.m164487n0(requestParam.f17403i);
        c40461tM19393m.m164465c0(requestParam.f17404j);
        MessageCenter.m19324q().m19338v(c40461tM19393m);
    }

    /* renamed from: z */
    public AbstractC40454m m20001z(AbstractC40445d askMessage, String answerId, C5929s requestParam, AiData data) {
        AbstractC40454m abstractC40454mMo19380b = C5806l.m19378c().mo19380b(askMessage, answerId, data);
        abstractC40454mMo19380b.m164471f0(requestParam.f17396b.getRobotId());
        abstractC40454mMo19380b.m164456W(m19977s(data, askMessage.m164474h()));
        abstractC40454mMo19380b.m164465c0(requestParam.f17404j);
        return abstractC40454mMo19380b;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.f$b */
    public class b implements InterfaceC39534f<RobotDataModel<String>> {
        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<RobotDataModel<String>> call, Throwable throwable) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<RobotDataModel<String>> call, C39533e0<RobotDataModel<String>> response) {
        }
    }
}
