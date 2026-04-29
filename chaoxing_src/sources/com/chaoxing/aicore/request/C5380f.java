package com.chaoxing.aicore.request;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicommon.utils.C5142m;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.data.AiDataModel;
import com.chaoxing.aicore.data.AiLLMData;
import com.chaoxing.aicore.data.TaskInfo;
import com.chaoxing.aicore.persistent.message.AiAgent;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5280l;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.platform.robot.C5326a;
import com.chaoxing.aicore.platform.robot.model.RobotDataModel;
import com.chaoxing.aicore.platform.robot.repository.C5335d;
import com.chaoxing.aicore.platform.star.session.C5345c;
import com.chaoxing.aicore.prop.RequestExtra;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal.sse.RealEventSource;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import org.json.JSONException;
import org.json.JSONObject;
import p206f5.C5844b;
import p278m6.C6238e;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7384m;
import p363u5.C7377f;
import p363u5.C7381j;
import p363u5.C7383l;
import p363u5.C7385n;
import p363u5.C7390s;
import p363u5.C7391t;
import p412z4.C7905a;
import retrofit2.C6807e0;
import retrofit2.InterfaceC6804d;
import retrofit2.InterfaceC6808f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5380f extends AbstractC5404t {

    /* renamed from: e */
    public static final String f15586e = "这个问题我还在学习中，换个问题试试吧~";

    /* renamed from: f */
    public static final String f15587f = "<think>";

    /* renamed from: g */
    public static final String f15588g = "</think>";

    /* renamed from: h */
    public static final C5380f f15589h = new C5380f();

    /* renamed from: b */
    public final Map<String, AbstractC7384m> f15590b;

    /* renamed from: c */
    public final Map<String, c> f15591c;

    /* renamed from: d */
    public RealEventSource f15592d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.f$a */
    public class a extends EventSourceListener {

        /* renamed from: a */
        public final /* synthetic */ AtomicBoolean f15593a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC7375d f15594b;

        /* renamed from: c */
        public final /* synthetic */ String f15595c;

        /* renamed from: d */
        public final /* synthetic */ C5403s f15596d;

        public a(final AtomicBoolean val$isMessageCreate, final AbstractC7375d val$askMessage, final String val$waitMsgId, final C5403s val$requestParam) {
            this.f15593a = val$isMessageCreate;
            this.f15594b = val$askMessage;
            this.f15595c = val$waitMsgId;
            this.f15596d = val$requestParam;
        }

        public void onClosed(@NonNull EventSource eventSource) {
            super.onClosed(eventSource);
            C5380f.this.m16733L(this.f15595c);
            C5380f.this.f15590b.remove(this.f15595c);
            C5380f.this.m16729H(this.f15595c);
        }

        public void onEvent(@NonNull EventSource eventSource, @Nullable String id, @Nullable String type, @NonNull String data) {
            super.onEvent(eventSource, id, type, data);
            if (this.f15593a.get()) {
                C5380f.this.m16727F(this.f15594b, this.f15595c, this.f15596d, data);
                return;
            }
            C5380f.this.m16728G(this.f15594b, this.f15595c, this.f15596d, (AiDataModel) C7905a.m26113a(data, AiDataModel.class));
            this.f15593a.set(true);
        }

        public void onFailure(@NonNull EventSource eventSource, @Nullable Throwable t9, @Nullable Response response) {
            super.onFailure(eventSource, t9, response);
            C5380f.this.m16733L(this.f15595c);
            C5380f.this.f15590b.remove(this.f15595c);
            C5380f.this.m16730I(this.f15595c, this.f15596d, eventSource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.f$c */
    public static class c {

        /* renamed from: a */
        public String f15598a;

        /* renamed from: b */
        public String f15599b;

        /* renamed from: c */
        public String f15600c;
    }

    @Override // com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: e */
    public void mo16520e(AbstractC7375d askMessage, String waitMsgId, C5403s requestParam) {
        mo16519a(Boolean.FALSE);
        String strMo24613w0 = askMessage.mo24613w0();
        AiRobotConfig aiRobotConfigM19698m = requestParam.f15669b;
        if (aiRobotConfigM19698m == null) {
            aiRobotConfigM19698m = a5.d.e().m19698m();
        }
        requestParam.f15669b = aiRobotConfigM19698m;
        askMessage.m24678W(aiRobotConfigM19698m.getRobotName());
        if (!MessageCenter.m16065s(askMessage)) {
            m16708N(askMessage, aiRobotConfigM19698m.getRobotId(), requestParam.f15673f);
        }
        RealEventSource realEventSource = new RealEventSource(m16715o(strMo24613w0, requestParam, askMessage.m24614x0()), new a(new AtomicBoolean(false), askMessage, waitMsgId, requestParam));
        this.f15592d = realEventSource;
        realEventSource.connect(C6238e.m20735c());
    }

    public C5380f() {
        super(RequesterType.robot);
        this.f15590b = new ConcurrentHashMap();
        this.f15591c = new ConcurrentHashMap();
    }

    /* renamed from: k */
    private void m16713k() {
        if (this.f15591c.isEmpty()) {
            return;
        }
        Iterator<String> it = this.f15591c.keySet().iterator();
        while (it.hasNext()) {
            c cVarRemove = this.f15591c.remove(it.next());
            if (cVarRemove != null) {
                m16714l(cVarRemove);
            }
        }
    }

    /* renamed from: l */
    public static void m16714l(c activeChat) {
        C5335d.m16379c(activeChat.f15598a, activeChat.f15599b, activeChat.f15600c).mo22261i(new b());
    }

    /* renamed from: o */
    public static Request m16715o(String question, C5403s requestParam, boolean isJson) throws JSONException, NoSuchAlgorithmException {
        String string;
        JSONObject jSONObject;
        AiRobotConfig aiRobotConfig = requestParam.f15669b;
        String robotAppId = aiRobotConfig.getRobotAppId();
        String robotId = aiRobotConfig.getRobotId();
        String robotAppKey = aiRobotConfig.getRobotAppKey();
        String str = System.currentTimeMillis() + "";
        String strM19915b = RequestExtra.f15434l.m19915b(requestParam.f15675h);
        CozeCourse cozeCourseM19915b = RequestExtra.f15426d.m19915b(requestParam.f15675h);
        String uid = AiAccountManager.m15657c().m15659d().getUid();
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
            jSONObject2.put("appId", robotAppId);
            jSONObject2.put("robotId", robotId);
            jSONObject2.put("timestamp", str);
            if (cozeCourseM19915b != null && !TextUtils.isEmpty(cozeCourseM19915b.getCourseId())) {
                uid = (cozeCourseM19915b.isTeacher() ? "lc_t_" : "lc_") + uid;
            }
            jSONObject2.put("uid", uid);
            if (!TextUtils.isEmpty(strM19915b)) {
                jSONObject2.put("extParams", strM19915b);
            }
            string = jSONObject2.toString();
        } catch (JSONException unused) {
            string = "";
        }
        String strM15644c = C5142m.m15644c(str + robotId + uid + robotAppKey);
        return new Request.Builder().url("https://robot.chaoxing.com/v1/api/sse/chat").addHeader("signature", TextUtils.isEmpty(strM15644c) ? "" : strM15644c).post(RequestBody.create(MediaType.parse("application/json; charset=utf-8"), string)).build();
    }

    /* renamed from: p */
    public static String m16716p(String robotId, TaskInfo taskInfo) {
        return robotId + "_" + taskInfo.getTaskId();
    }

    /* renamed from: r */
    public static C5380f m16717r() {
        return f15589h;
    }

    /* renamed from: t */
    public static boolean m16719t(String content) {
        try {
            new JSONObject(content);
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }

    /* renamed from: u */
    public static boolean m16720u(AbstractC7384m message, AiData data) {
        if ((message instanceof C7377f) || (message instanceof C7383l) || (message instanceof C7390s) || (message instanceof C7385n)) {
            return true;
        }
        return (!(message instanceof C7391t) || data == null || TextUtils.isEmpty(data.getMobileIframeUrl())) ? false : true;
    }

    /* renamed from: L */
    public final void m16733L(String answerId) {
        this.f15591c.remove(answerId);
    }

    /* renamed from: j */
    public final void m16735j(String answerId, C5403s param, String conversationId) {
        if (param.f15669b == null || TextUtils.isEmpty(conversationId)) {
            return;
        }
        c cVar = new c();
        cVar.f15598a = param.f15669b.getRobotAppId();
        cVar.f15599b = param.f15669b.getRobotAppKey();
        cVar.f15600c = conversationId;
        this.f15591c.put(answerId, cVar);
    }

    /* renamed from: m */
    public final AbstractC7384m m16736m(AbstractC7375d askMessage, String answerId, C5403s requestParam, AiData data) {
        return (!TextUtils.equals("TASK", data.getHitType()) || data.getTaskInfo() == null) ? m16725D(askMessage, answerId, requestParam, data) : m16724C(askMessage, answerId, requestParam, data);
    }

    /* renamed from: n */
    public final AbstractC7384m m16737n(AbstractC7375d askMessage, String answerId, C5403s requestParam, AiData data) {
        return (!TextUtils.equals("TASK", data.getHitType()) || data.getTaskInfo() == null) ? m16725D(askMessage, answerId, requestParam, data) : m16726E(askMessage, answerId, requestParam, data);
    }

    /* renamed from: y */
    public AbstractC7384m m16741y(AbstractC7375d askMessage, String answerId, C5403s requestParam, AiData data) {
        data.setAnswer("");
        C7381j c7381jM16253l = MessageCenter.m16052D().m16253l(answerId, data);
        c7381jM16253l.m24693f0(requestParam.f15669b.getRobotId());
        c7381jM16253l.m24678W(m16718s(data, askMessage.m24696h()));
        c7381jM16253l.m24687c0(requestParam.f15677j);
        return c7381jM16253l;
    }

    /* renamed from: N */
    public static void m16708N(AbstractC7375d askMessage, String robotId, String conversationId) {
        askMessage.m24693f0(robotId);
        askMessage.m24716r0(conversationId);
        MessageCenter.m16064q().m16069E(askMessage, new MessageSetting(false));
    }

    /* renamed from: s */
    public static String m16718s(AiData data, String askFromRobot) {
        if (C5844b.m19697l(data.getRobotId())) {
            if (TextUtils.isEmpty(data.getRobotNickname())) {
                return askFromRobot;
            }
            return data.getRobotNickname();
        }
        return "";
    }

    /* renamed from: v */
    public static void m16721v(String msgId, C5403s param, AiErrorMessage.ErrorType errorType) {
        if (!TextUtils.isEmpty(msgId)) {
            AiErrorMessage aiErrorMessageM16123c = C5281m.m16123c(errorType);
            aiErrorMessageM16123c.m24680Y(msgId);
            aiErrorMessageM16123c.m24693f0(param.f15669b.getRobotId());
            if (errorType != AiErrorMessage.ErrorType.force_stop) {
                aiErrorMessageM16123c.m16178z0(f15586e);
            }
            aiErrorMessageM16123c.m24670N(AiAgent.robot);
            aiErrorMessageM16123c.m24709n0(param.f15676i);
            aiErrorMessageM16123c.m24687c0(param.f15677j);
            MessageCenter.m16064q().m16078v(aiErrorMessageM16123c);
        }
    }

    /* renamed from: A */
    public AbstractC7384m m16722A(AbstractC7375d askMessage, String answerId, C5403s requestParam, AiData data) {
        AbstractC7384m abstractC7384mMo16120b = C5280l.m16118c().mo16120b(askMessage, answerId, data);
        abstractC7384mMo16120b.m24693f0(requestParam.f15669b.getRobotId());
        abstractC7384mMo16120b.m24687c0(requestParam.f15677j);
        if (abstractC7384mMo16120b instanceof C7391t) {
            ((C7391t) abstractC7384mMo16120b).m24753w0().setAnswer(f15586e);
        }
        return abstractC7384mMo16120b;
    }

    /* renamed from: B */
    public AbstractC7384m m16723B(AbstractC7375d askMessage, String answerId, C5403s requestParam, AiData data) {
        AbstractC7384m abstractC7384mMo16120b = C5280l.m16118c().mo16120b(askMessage, answerId, data);
        abstractC7384mMo16120b.m24693f0(requestParam.f15669b.getRobotId());
        abstractC7384mMo16120b.m24678W(m16718s(data, askMessage.m24696h()));
        abstractC7384mMo16120b.m24687c0(requestParam.f15677j);
        return abstractC7384mMo16120b;
    }

    /* renamed from: C */
    public AbstractC7384m m16724C(AbstractC7375d askMessage, String answerId, C5403s requestParam, AiData data) {
        TaskInfo taskInfo = data.getTaskInfo();
        String robotId = requestParam.f15669b.getRobotId();
        C7381j c7381jM16253l = MessageCenter.m16052D().m16253l(answerId, data);
        c7381jM16253l.m24693f0(robotId);
        c7381jM16253l.m24711o0(m16716p(robotId, taskInfo));
        c7381jM16253l.m24713p0(taskInfo.getTaskName());
        c7381jM16253l.m24678W(m16718s(data, askMessage.m24696h()));
        c7381jM16253l.m24687c0(requestParam.f15677j);
        return c7381jM16253l;
    }

    /* renamed from: D */
    public AbstractC7384m m16725D(AbstractC7375d askMessage, String answerId, C5403s requestParam, AiData data) {
        AbstractC7384m abstractC7384mMo16120b = C5280l.m16118c().mo16120b(askMessage, answerId, data);
        abstractC7384mMo16120b.m24693f0(requestParam.f15669b.getRobotId());
        abstractC7384mMo16120b.m24678W(m16718s(data, askMessage.m24696h()));
        abstractC7384mMo16120b.m24687c0(requestParam.f15677j);
        return abstractC7384mMo16120b;
    }

    /* renamed from: E */
    public AbstractC7384m m16726E(AbstractC7375d askMessage, String answerId, C5403s requestParam, AiData data) {
        TaskInfo taskInfo = data.getTaskInfo();
        String robotId = requestParam.f15669b.getRobotId();
        AbstractC7384m abstractC7384mMo16120b = C5280l.m16118c().mo16120b(askMessage, answerId, data);
        abstractC7384mMo16120b.m24680Y(answerId);
        abstractC7384mMo16120b.m24693f0(robotId);
        abstractC7384mMo16120b.m24711o0(m16716p(robotId, taskInfo));
        abstractC7384mMo16120b.m24713p0(taskInfo.getTaskName());
        abstractC7384mMo16120b.m24678W(m16718s(data, askMessage.m24696h()));
        abstractC7384mMo16120b.m24687c0(requestParam.f15677j);
        return abstractC7384mMo16120b;
    }

    /* renamed from: F */
    public final void m16727F(AbstractC7375d askMessage, String answerId, C5403s requestParam, String data) {
        C7381j c7381jM16246e = MessageCenter.m16052D().m16246e(answerId);
        if (c7381jM16246e != null && TextUtils.isEmpty(c7381jM16246e.m24722v())) {
            AiLLMData aiLLMDataM16353e = C5326a.m16353e(data);
            if (aiLLMDataM16353e.getRefSourceList() != null) {
                c7381jM16246e.m24753w0().setRefSources(aiLLMDataM16353e.getRefSourceList());
            }
            m16739w(askMessage, c7381jM16246e, aiLLMDataM16353e);
            return;
        }
        if (c7381jM16246e != null) {
            m16732K(askMessage, c7381jM16246e, requestParam, data);
            return;
        }
        AbstractC7384m abstractC7384m = this.f15590b.get(answerId);
        if (abstractC7384m != null) {
            m16731J(askMessage, abstractC7384m, data);
        }
    }

    /* renamed from: G */
    public final void m16728G(AbstractC7375d askMessage, String answerId, C5403s requestParam, AiDataModel dataModel) {
        AbstractC7384m abstractC7384mM16722A;
        if (dataModel.getStatusCode() != 0) {
            m16740x(answerId, requestParam, dataModel);
            return;
        }
        if (dataModel.getData() == null) {
            m16721v(answerId, requestParam, AiErrorMessage.ErrorType.request_error);
            return;
        }
        AiData data = dataModel.getData();
        m16734M(askMessage, data);
        String answerType = data.getAnswerType();
        if (TextUtils.equals(C5281m.f15347c, answerType)) {
            abstractC7384mM16722A = m16737n(askMessage, answerId, requestParam, data);
        } else if (TextUtils.equals(C5281m.f15348d, answerType)) {
            abstractC7384mM16722A = m16741y(askMessage, answerId, requestParam, data);
        } else if (TextUtils.equals(C5281m.f15351g, answerType)) {
            abstractC7384mM16722A = m16723B(askMessage, answerId, requestParam, data);
        } else if (TextUtils.equals(C5281m.f15350f, answerType)) {
            abstractC7384mM16722A = m16742z(askMessage, answerId, requestParam, data);
        } else if (TextUtils.equals(C5281m.f15349e, answerType)) {
            abstractC7384mM16722A = m16736m(askMessage, answerId, requestParam, data);
        } else {
            abstractC7384mM16722A = m16722A(askMessage, answerId, requestParam, data);
        }
        abstractC7384mM16722A.m24718s0(data.getMessageId());
        abstractC7384mM16722A.m24716r0(data.getConversationId());
        abstractC7384mM16722A.m24670N(AiAgent.robot);
        abstractC7384mM16722A.m24671O((String) requestParam.f15675h.mo19908c(RequestExtra.f15435m));
        abstractC7384mM16722A.m24709n0(requestParam.f15676i);
        if (!MessageCenter.m16065s(abstractC7384mM16722A)) {
            m16708N(askMessage, requestParam.f15669b.getRobotId(), data.getConversationId());
        }
        if (requestParam.f15677j == AiPlatform.star) {
            if (abstractC7384mM16722A.m24698i() == null) {
                abstractC7384mM16722A.m24679X(new MessageExtra());
            }
            abstractC7384mM16722A.m24698i().setAgentTag(AiPlatform.robot.name());
            C5345c.m16419p(abstractC7384mM16722A, requestParam);
        }
        if (!(abstractC7384mM16722A instanceof C7381j)) {
            MessageCenter.m16064q().m16078v(abstractC7384mM16722A);
        }
        m16735j(answerId, requestParam, data.getConversationId());
    }

    /* renamed from: H */
    public void m16729H(String answerId) {
        m16733L(answerId);
        C7381j c7381jM16246e = MessageCenter.m16052D().m16246e(answerId);
        if (c7381jM16246e != null && c7381jM16246e.m24719t() != MessageStreamState.end) {
            MessageCenter.m16052D().m16247f(answerId);
        }
    }

    /* renamed from: I */
    public void m16730I(String answerId, C5403s requestParam, EventSource eventSource) {
        AiErrorMessage.ErrorType errorType;
        if (MessageCenter.m16052D().m16243b(answerId)) {
            MessageCenter.m16052D().m16247f(answerId);
            return;
        }
        if (m16899b(eventSource)) {
            errorType = AiErrorMessage.ErrorType.force_stop;
        } else {
            errorType = AiErrorMessage.ErrorType.request_error;
        }
        m16721v(answerId, requestParam, errorType);
    }

    /* renamed from: J */
    public void m16731J(AbstractC7375d askMessage, AbstractC7384m specialMessage, String data) {
        AiLLMData aiLLMDataM16353e = C5326a.m16353e(data);
        if (!aiLLMDataM16353e.isStop() && !aiLLMDataM16353e.isInterrupt()) {
            if (aiLLMDataM16353e.isTaskEnd()) {
                m16738q(specialMessage);
                MessageCenter.m16064q().m16069E(specialMessage, new MessageSetting(true));
                return;
            }
            return;
        }
        this.f15590b.remove(specialMessage.m24700j());
    }

    /* renamed from: K */
    public void m16732K(AbstractC7375d askMessage, C7381j answerMessage, C5403s requestParam, String content) {
        String answer;
        AiLLMData aiLLMDataM16353e = C5326a.m16353e(content);
        String str = "";
        if (!aiLLMDataM16353e.isStop() && !aiLLMDataM16353e.isInterrupt()) {
            AiData aiData = (AiData) C7905a.m26113a(content, AiData.class);
            AbstractC7384m abstractC7384mMo16120b = C5280l.m16118c().mo16120b(askMessage, answerMessage.m24700j(), aiData);
            if (m16720u(abstractC7384mMo16120b, aiData)) {
                abstractC7384mMo16120b.m24711o0(answerMessage.m24722v());
                abstractC7384mMo16120b.m24713p0(answerMessage.m24723w());
                abstractC7384mMo16120b.m24709n0(requestParam.f15676i);
                abstractC7384mMo16120b.m24687c0(requestParam.f15677j);
                MessageCenter.m16052D().m16252k(answerMessage.m24700j());
                MessageCenter.m16064q().m16078v(abstractC7384mMo16120b);
                this.f15590b.put(answerMessage.m24700j(), abstractC7384mMo16120b);
                return;
            }
            if (aiLLMDataM16353e.isTaskEnd()) {
                m16738q(answerMessage);
            }
            if (TextUtils.equals(C5281m.f15347c, aiLLMDataM16353e.getAnswerType())) {
                if (aiLLMDataM16353e.getParticleText() != null) {
                    answer = aiLLMDataM16353e.getParticleText();
                } else {
                    answer = aiLLMDataM16353e.getAnswer();
                }
                if (answer != null) {
                    str = answer;
                }
                MessageCenter.m16052D().m16254m(answerMessage.m24700j(), str);
                return;
            }
            return;
        }
        MessageCenter.m16052D().m16245d(answerMessage.m24700j(), "");
    }

    /* renamed from: M */
    public final void m16734M(AbstractC7375d askMessage, AiData data) {
        if (C5844b.m19697l(data.getRobotId()) && TextUtils.isEmpty(askMessage.m24696h())) {
            askMessage.m24678W(data.getRobotNickname());
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: a */
    public void mo16519a(Object... data) {
        m16713k();
        this.f15590b.clear();
        MessageCenter.m16052D().m16248g();
        RealEventSource realEventSource = this.f15592d;
        if (realEventSource != null) {
            realEventSource.cancel();
            this.f15592d = null;
        }
    }

    /* renamed from: q */
    public final void m16738q(AbstractC7384m answerMessage) {
        MessageExtra messageExtraM24698i;
        if (answerMessage.m24698i() == null) {
            messageExtraM24698i = new MessageExtra();
        } else {
            messageExtraM24698i = answerMessage.m24698i();
        }
        messageExtraM24698i.setTaskFlowStatus(2);
        answerMessage.m24679X(messageExtraM24698i);
    }

    /* renamed from: w */
    public void m16739w(AbstractC7375d askMessage, C7381j answerMessage, AiLLMData data) {
        answerMessage.m24718s0(data.getMessageId());
        if (data.isStop()) {
            MessageCenter.m16052D().m16244c(answerMessage.m24700j());
            return;
        }
        String particleText = data.getParticleText();
        if (TextUtils.isEmpty(particleText) && !TextUtils.isEmpty(data.getAnswer()) && !m16719t(data.getAnswer())) {
            particleText = data.getAnswer();
        }
        boolean z9 = true;
        if (particleText.startsWith(f15587f)) {
            String strSubstring = particleText.substring(7);
            answerMessage.m24648B0(true);
            answerMessage.m24651E0(System.currentTimeMillis());
            MessageCenter.m16052D().m16255n(answerMessage.m24700j(), strSubstring, true);
            return;
        }
        int iIndexOf = particleText.indexOf(f15588g);
        if (iIndexOf >= 0) {
            String strSubstring2 = particleText.substring(0, iIndexOf);
            answerMessage.m24650D0(true);
            answerMessage.m24753w0().setThoughtChainTime(System.currentTimeMillis() - answerMessage.m24652x0());
            MessageCenter.m16052D().m16255n(answerMessage.m24700j(), strSubstring2, true);
            String strSubstring3 = particleText.substring(iIndexOf + 8);
            if (!strSubstring3.isEmpty()) {
                MessageCenter.m16052D().m16255n(answerMessage.m24700j(), strSubstring3, false);
                return;
            }
            return;
        }
        if (!answerMessage.m24653y0() || answerMessage.m24647A0()) {
            z9 = false;
        }
        MessageCenter.m16052D().m16255n(answerMessage.m24700j(), particleText, z9);
    }

    /* renamed from: x */
    public void m16740x(String answerId, C5403s requestParam, AiDataModel dataModel) {
        String msg;
        if (TextUtils.isEmpty(dataModel.getMsg())) {
            msg = f15586e;
        } else {
            msg = dataModel.getMsg();
        }
        AiData aiData = new AiData();
        aiData.setAnswerType(C5281m.f15347c);
        aiData.setAnswer(msg);
        aiData.setServiceCode(dataModel.getStatusCode());
        C7391t c7391tM16133m = C5281m.m16133m(aiData);
        c7391tM16133m.m24680Y(answerId);
        c7391tM16133m.m24693f0(requestParam.f15669b.getRobotId());
        c7391tM16133m.m24670N(AiAgent.robot);
        c7391tM16133m.m24709n0(requestParam.f15676i);
        c7391tM16133m.m24687c0(requestParam.f15677j);
        MessageCenter.m16064q().m16078v(c7391tM16133m);
    }

    /* renamed from: z */
    public AbstractC7384m m16742z(AbstractC7375d askMessage, String answerId, C5403s requestParam, AiData data) {
        AbstractC7384m abstractC7384mMo16120b = C5280l.m16118c().mo16120b(askMessage, answerId, data);
        abstractC7384mMo16120b.m24693f0(requestParam.f15669b.getRobotId());
        abstractC7384mMo16120b.m24678W(m16718s(data, askMessage.m24696h()));
        abstractC7384mMo16120b.m24687c0(requestParam.f15677j);
        return abstractC7384mMo16120b;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.f$b */
    public class b implements InterfaceC6808f<RobotDataModel<String>> {
        @Override // retrofit2.InterfaceC6808f
        /* renamed from: a */
        public void mo1968a(InterfaceC6804d<RobotDataModel<String>> call, Throwable throwable) {
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: b */
        public void mo1969b(InterfaceC6804d<RobotDataModel<String>> call, C6807e0<RobotDataModel<String>> response) {
        }
    }
}
