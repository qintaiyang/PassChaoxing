package com.chaoxing.aicore.request;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicommon.async.AiCallData;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.coze.bean.CozeMessageData;
import com.chaoxing.aicore.coze.bean.CozeMessageError;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.platform.learning.model.LearningClazz;
import com.chaoxing.aicore.platform.learning.model.LearningDataModel;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aicore.platform.learning.model.LearningSource;
import com.chaoxing.aicore.platform.learning.repository.C5324e;
import com.chaoxing.aicore.request.CozeBaseRequester;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.sse.RealEventSource;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import org.json.JSONException;
import org.json.JSONObject;
import p019b6.C2607d;
import p278m6.C6240g;
import p286n4.C6284a;
import p286n4.InterfaceC6285b;
import p286n4.InterfaceC6286c;
import p286n4.InterfaceC6287d;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7384m;
import p363u5.C7381j;
import p363u5.C7391t;
import p412z4.C7905a;
import retrofit2.C6807e0;
import retrofit2.InterfaceC6804d;
import retrofit2.InterfaceC6808f;
import xcrash.TombstoneParser;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5401q extends CozeBaseRequester {

    /* renamed from: w */
    public static final C5401q f15650w = new C5401q();

    /* renamed from: t */
    public InterfaceC6285b<LearningDataModel<String>> f15651t;

    /* renamed from: u */
    public RealEventSource f15652u;

    /* renamed from: v */
    public final ConcurrentHashMap<String, CozeBaseRequester.C5349a> f15653v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.q$a */
    public class a implements InterfaceC6287d<LearningDataModel<String>> {

        /* renamed from: a */
        public final /* synthetic */ C5403s f15654a;

        /* renamed from: b */
        public final /* synthetic */ String f15655b;

        /* renamed from: c */
        public final /* synthetic */ AbstractC7375d f15656c;

        public a(final C5403s val$requestParam, final String val$waitMsgId, final AbstractC7375d val$askMessage) {
            this.f15654a = val$requestParam;
            this.f15655b = val$waitMsgId;
            this.f15656c = val$askMessage;
        }

        @Override // p286n4.InterfaceC6287d
        public void onCancel() {
            C5401q.m16860N(this.f15654a.f15672e);
            C5401q.m16865V(AiErrorMessage.ErrorType.force_stop, this.f15655b, this.f15654a);
        }

        @Override // p286n4.InterfaceC6287d
        /* renamed from: a */
        public void mo1967a(AiCallData<LearningDataModel<String>> callData) throws JSONException {
            LearningDataModel<String> data = callData.getData();
            if (data.getResult() != 1) {
                C5401q.m16860N(this.f15654a.f15672e);
                C5401q.m16866W(AiErrorMessage.ErrorType.request_error, this.f15655b, data.getErrorMsg(), this.f15654a);
                return;
            }
            String robotId = this.f15654a.f15672e.getRobotId();
            String strM1961i = C2607d.m1954g().m1961i(robotId);
            if (!TextUtils.isEmpty(data.getData())) {
                C2607d.m1952d(robotId, this.f15656c.m24692f(), strM1961i);
                strM1961i = data.getData();
                C2607d.m1954g().m1965q(robotId, strM1961i);
            }
            C5403s c5403s = this.f15654a;
            c5403s.f15673f = strM1961i;
            C5401q.this.m16886P(this.f15656c, this.f15655b, c5403s);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.q$b */
    public class b extends EventSourceListener {

        /* renamed from: a */
        public final /* synthetic */ AtomicReference f15658a;

        /* renamed from: b */
        public final /* synthetic */ AtomicReference f15659b;

        /* renamed from: c */
        public final /* synthetic */ C5403s f15660c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC7375d f15661d;

        public b(final AtomicReference val$stateRef, final AtomicReference val$answerIdRef, final C5403s val$param, final AbstractC7375d val$askMessage) {
            this.f15658a = val$stateRef;
            this.f15659b = val$answerIdRef;
            this.f15660c = val$param;
            this.f15661d = val$askMessage;
        }

        public void onClosed(@NonNull EventSource eventSource) {
            super.onClosed(eventSource);
            C5401q.this.m16871c0((String) this.f15659b.get());
        }

        public void onEvent(@NonNull EventSource eventSource, @Nullable String id, @Nullable String type, @NonNull String data) {
            super.onEvent(eventSource, id, type, data);
            CozeBaseRequester.C5350b c5350b = (CozeBaseRequester.C5350b) this.f15658a.get();
            CozeBaseRequester.Status statusM16465f = CozeBaseRequester.m16465f(data);
            if (statusM16465f != null) {
                c5350b.m16483c(statusM16465f);
                return;
            }
            String str = (String) this.f15659b.get();
            if (c5350b.m16482b() != CozeBaseRequester.Status.chat_error || !C5401q.m16864U(data)) {
                CozeMessageData cozeMessageDataM16861O = C5401q.m16861O(data);
                if (cozeMessageDataM16861O != null) {
                    if (cozeMessageDataM16861O.getLast_error() != null && cozeMessageDataM16861O.getLast_error().getCode() > 0) {
                        C5401q.this.m16869a0(this.f15661d, str, this.f15660c, cozeMessageDataM16861O.getLast_error());
                        return;
                    }
                    if (c5350b.m16482b() == CozeBaseRequester.Status.msg_delta) {
                        C5401q.this.m16888T(this.f15661d, this.f15659b, this.f15660c, cozeMessageDataM16861O);
                        return;
                    } else {
                        if (c5350b.m16482b() == CozeBaseRequester.Status.chat_finish || CozeBaseRequester.m16469j(cozeMessageDataM16861O.getStatus())) {
                            C5401q.this.m16875g0(this.f15660c);
                            C5401q.this.m16868Y(this.f15661d, str, this.f15660c, cozeMessageDataM16861O);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            C5401q.this.m16875g0(this.f15660c);
            C5401q.this.m16867X(this.f15661d, str, this.f15660c);
        }

        public void onFailure(@NonNull EventSource eventSource, @Nullable Throwable t9, @Nullable Response response) {
            super.onFailure(eventSource, t9, response);
            if (!C5401q.this.m16899b(eventSource)) {
                C5401q.this.m16875g0(this.f15660c);
            }
            C5401q.this.m16872d0((String) this.f15659b.get(), this.f15660c, eventSource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.q$c */
    public class c implements InterfaceC6808f<LearningDataModel<String>> {
        public c() {
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: a */
        public void mo1968a(InterfaceC6804d<LearningDataModel<String>> call, Throwable throwable) {
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: b */
        public void mo1969b(InterfaceC6804d<LearningDataModel<String>> call, C6807e0<LearningDataModel<String>> response) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.q$d */
    public class d implements InterfaceC6808f<LearningDataModel<String>> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC7384m f15664a;

        public d(final AbstractC7384m val$message) {
            this.f15664a = val$message;
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: b */
        public void mo1969b(InterfaceC6804d<LearningDataModel<String>> call, C6807e0<LearningDataModel<String>> response) {
            LearningDataModel<String> learningDataModelM22282a;
            if (response.m22286g() && (learningDataModelM22282a = response.m22282a()) != null && learningDataModelM22282a.getResult() == 1) {
                C5401q.m16877i0(this.f15664a, learningDataModelM22282a.getData());
            }
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: a */
        public void mo1968a(InterfaceC6804d<LearningDataModel<String>> call, Throwable throwable) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public static boolean m16864U(String data) {
        return new JSONObject(data).optInt(TombstoneParser.f24050v, 0) > 0;
    }

    public C5401q() {
        super(RequesterType.learning);
        this.f15653v = new ConcurrentHashMap<>();
    }

    /* renamed from: L */
    private void m16859L() {
        if (this.f15653v.isEmpty()) {
            return;
        }
        Iterator<String> it = this.f15653v.keySet().iterator();
        while (it.hasNext()) {
            CozeBaseRequester.C5349a c5349aRemove = this.f15653v.remove(it.next());
            if (c5349aRemove != null) {
                m16885M(c5349aRemove.f15484c, c5349aRemove.f15483b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public static CozeMessageData m16861O(String data) {
        try {
            return (CozeMessageData) C7905a.m26113a(data, CozeMessageData.class);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: Q */
    public static C5401q m16862Q() {
        return f15650w;
    }

    /* renamed from: V */
    public static void m16865V(AiErrorMessage.ErrorType errorType, String waitMsgId, C5403s param) {
        m16866W(errorType, waitMsgId, "", param);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public void m16867X(AbstractC7375d askMessage, String answerId, C5403s param) {
        m16865V(AiErrorMessage.ErrorType.request_error, answerId, param);
    }

    /* renamed from: b0 */
    private boolean m16870b0(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageData messageData) {
        AiData aiData = new AiData();
        aiData.setAnswerType(C5281m.f15348d);
        C7381j c7381jM16253l = MessageCenter.m16052D().m16253l(answerId, aiData);
        c7381jM16253l.m24716r0(param.f15673f);
        c7381jM16253l.m24693f0(param.f15672e.getRobotId());
        c7381jM16253l.m24678W(askMessage.m24696h());
        c7381jM16253l.m24687c0(param.f15677j);
        return true;
    }

    /* renamed from: e0 */
    public static InterfaceC6285b<LearningDataModel<String>> m16873e0(final LearningRobot robot, final AbstractC7375d askMessage) {
        return C6284a.m20988a(new InterfaceC6286c() { // from class: com.chaoxing.aicore.request.p
            @Override // p286n4.InterfaceC6286c
            public final Object doInBackground() {
                return C5401q.m16879v(robot, askMessage);
            }
        });
    }

    /* renamed from: f0 */
    public static void m16874f0(String content, String waitMsgId, C5403s param) {
        AiData aiData = new AiData();
        aiData.setAnswerType(C5281m.f15347c);
        aiData.setAnswer(content);
        C7391t c7391tM16133m = C5281m.m16133m(aiData);
        c7391tM16133m.m24680Y(waitMsgId);
        c7391tM16133m.m24716r0(param.f15673f);
        c7391tM16133m.m24693f0(param.f15672e.getRobotId());
        c7391tM16133m.m24687c0(param.f15677j);
        MessageCenter.m16064q().m16078v(c7391tM16133m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g0 */
    public void m16875g0(C5403s param) {
        if (param == null || param.f15672e == null) {
            return;
        }
        this.f15653v.remove(param.f15673f);
    }

    /* renamed from: i0 */
    public static void m16877i0(AbstractC7384m message, String recordId) {
        if (message == null || TextUtils.isEmpty(recordId)) {
            return;
        }
        message.m24718s0(recordId);
        MessageExtra messageExtra = message.m24698i() == null ? new MessageExtra() : message.m24698i();
        messageExtra.setPraiseCount(0);
        messageExtra.setDislikeCount(0);
        message.m24679X(messageExtra);
        if (message.m24719t() != MessageStreamState.end) {
            MessageCenter.m16064q().m16069E(message, new MessageSetting());
        }
    }

    /* renamed from: j0 */
    public static void m16878j0(AbstractC7375d askMessage, C5403s param) {
        askMessage.m24693f0(param.f15672e.getRobotId());
        askMessage.m24716r0(param.f15673f);
        MessageCenter.m16064q().m16069E(askMessage, new MessageSetting(false));
    }

    /* renamed from: v */
    public static /* synthetic */ LearningDataModel m16879v(LearningRobot learningRobot, AbstractC7375d abstractC7375d) {
        LearningDataModel learningDataModel = new LearningDataModel();
        String strM1961i = C2607d.m1954g().m1961i(learningRobot.getRobotId());
        int iM16863R = m16863R(learningRobot, strM1961i);
        if (iM16863R == 0) {
            learningDataModel.setResult(1);
            return learningDataModel;
        }
        boolean z9 = iM16863R == 1;
        if (z9) {
            strM1961i = C2607d.m1953f(learningRobot);
            if (TextUtils.isEmpty(strM1961i)) {
                learningDataModel.setResult(-1);
                learningDataModel.setErrorMsg("创建会话失败~");
                return learningDataModel;
            }
        }
        LearningSource learningSourceM16287b = learningRobot.getCurAnaData().m16287b();
        if (learningSourceM16287b != null && !TextUtils.isEmpty(learningSourceM16287b.getAnswer())) {
            learningDataModel.setResult(1);
            if (!z9) {
                strM1961i = null;
            }
            learningDataModel.setData(strM1961i);
            return learningDataModel;
        }
        if (!C2607d.m1957o(learningRobot, abstractC7375d.mo24613w0(), strM1961i)) {
            learningDataModel.setResult(-2);
            learningDataModel.setErrorMsg("设置数据源失败~");
            return learningDataModel;
        }
        learningDataModel.setResult(1);
        if (!z9) {
            strM1961i = null;
        }
        learningDataModel.setData(strM1961i);
        return learningDataModel;
    }

    /* renamed from: K */
    public final void m16884K(C5403s param) {
        if (param == null || param.f15672e == null || TextUtils.isEmpty(param.f15673f)) {
            return;
        }
        CozeBaseRequester.C5349a c5349a = new CozeBaseRequester.C5349a();
        c5349a.f15484c = param.f15672e.getCozeCourse().getCourseId();
        String str = param.f15673f;
        c5349a.f15483b = str;
        this.f15653v.put(str, c5349a);
    }

    /* renamed from: P */
    public final void m16886P(AbstractC7375d askMessage, String waitMsgId, C5403s param) throws JSONException {
        LearningSource learningSourceM16287b = param.f15672e.getCurAnaData().m16287b();
        m16878j0(askMessage, param);
        if (learningSourceM16287b != null && !TextUtils.isEmpty(learningSourceM16287b.getAnswer())) {
            m16876h0(param.f15672e);
            m16874f0(learningSourceM16287b.getAnswer(), waitMsgId, param);
            return;
        }
        AtomicReference atomicReference = new AtomicReference(new CozeBaseRequester.C5350b());
        AtomicReference atomicReference2 = new AtomicReference(waitMsgId);
        Request requestM16329g = C5324e.m16329g(askMessage, param);
        m16876h0(param.f15672e);
        RealEventSource realEventSource = new RealEventSource(requestM16329g, new b(atomicReference, atomicReference2, param, askMessage));
        this.f15652u = realEventSource;
        realEventSource.connect(C6240g.m20739c());
    }

    /* renamed from: S */
    public final void m16887S(LearningRobot robot, AbstractC7384m message) {
        if (robot == null || robot.getCozeCourse() == null) {
            return;
        }
        C5324e.m16334l(robot.getCozeCourse().getCourseId()).mo22261i(new d(message));
    }

    @Override // com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: a */
    public void mo16519a(Object... data) {
        InterfaceC6285b<LearningDataModel<String>> interfaceC6285b = this.f15651t;
        if (interfaceC6285b != null) {
            interfaceC6285b.cancel();
            this.f15651t = null;
        }
        MessageCenter.m16052D().m16248g();
        m16859L();
        RealEventSource realEventSource = this.f15652u;
        if (realEventSource != null) {
            realEventSource.cancel();
            this.f15652u = null;
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: e */
    public void mo16520e(AbstractC7375d askMessage, String waitMsgId, C5403s requestParam) {
        InterfaceC6285b<LearningDataModel<String>> interfaceC6285bM16873e0 = m16873e0(requestParam.f15672e, askMessage);
        this.f15651t = interfaceC6285bM16873e0;
        interfaceC6285bM16873e0.mo20990a(new a(requestParam, waitMsgId, askMessage));
    }

    /* renamed from: N */
    public static void m16860N(LearningRobot robot) {
        robot.getCurAnaData().m16293h(null);
    }

    /* renamed from: R */
    public static int m16863R(LearningRobot robot, String conversationId) {
        if (TextUtils.isEmpty(conversationId) || robot.getCurAnaData().m16287b() != null || !Objects.equals(robot.getLastAnaData().m16289d(), robot.getCurAnaData().m16289d()) || !Objects.equals(robot.getLastAnaData().m16290e(), robot.getCurAnaData().m16290e())) {
            return 1;
        }
        List<LearningClazz> listM16286a = robot.getLastAnaData().m16286a();
        List<LearningClazz> listM1960h = C2607d.m1954g().m1960h(robot);
        if (listM16286a == null || listM16286a.size() != listM1960h.size()) {
            return 1;
        }
        for (int i9 = 0; i9 < listM16286a.size(); i9++) {
            if (!TextUtils.equals(listM16286a.get(i9).getClazzId(), listM1960h.get(i9).getClazzId())) {
                return 1;
            }
        }
        if (robot.getLastAnaData().m16287b() == null) {
            return 0;
        }
        return 2;
    }

    /* renamed from: W */
    public static void m16866W(AiErrorMessage.ErrorType errorType, String waitMsgId, String content, C5403s param) {
        if (!TextUtils.isEmpty(waitMsgId)) {
            AiErrorMessage aiErrorMessageM16123c = C5281m.m16123c(errorType);
            aiErrorMessageM16123c.m24680Y(waitMsgId);
            aiErrorMessageM16123c.m16178z0(content);
            aiErrorMessageM16123c.m24716r0(param.f15673f);
            aiErrorMessageM16123c.m24693f0(param.f15672e.getRobotId());
            aiErrorMessageM16123c.m24687c0(param.f15677j);
            MessageCenter.m16064q().m16078v(aiErrorMessageM16123c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public void m16868Y(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageData messageData) {
        C7381j c7381jM16244c = MessageCenter.m16052D().m16244c(answerId);
        if (CozeBaseRequester.m16474o(messageData.getStatus())) {
            m16887S(param.f15672e, c7381jM16244c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a0 */
    public void m16869a0(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageError messageError) {
        C7381j c7381jM16246e = MessageCenter.m16052D().m16246e(answerId);
        if (c7381jM16246e != null && !TextUtils.isEmpty(c7381jM16246e.m24753w0().getAnswer())) {
            MessageCenter.m16052D().m16247f(answerId);
        } else {
            MessageCenter.m16052D().m16252k(answerId);
            m16865V(AiErrorMessage.ErrorType.request_error, answerId, param);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c0 */
    public void m16871c0(String answerId) {
        C7381j c7381jM16246e = MessageCenter.m16052D().m16246e(answerId);
        if (c7381jM16246e != null && c7381jM16246e.m24719t() != MessageStreamState.end) {
            MessageCenter.m16052D().m16247f(answerId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d0 */
    public void m16872d0(String answerId, C5403s requestParam, EventSource eventSource) {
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
        m16865V(errorType, answerId, requestParam);
    }

    /* renamed from: h0 */
    public static void m16876h0(LearningRobot robot) {
        robot.getLastAnaData().m16291f(robot.getCurAnaData());
        m16860N(robot);
    }

    /* renamed from: M */
    public final void m16885M(String courseId, String conversationId) {
        if (!TextUtils.isEmpty(courseId) && !TextUtils.isEmpty(conversationId)) {
            C5324e.m16326d(courseId, AiAccountManager.m15657c().m15659d().getUid(), conversationId).mo22261i(new c());
        }
    }

    /* renamed from: T */
    public final void m16888T(AbstractC7375d askMessage, AtomicReference<String> answerIdRef, C5403s param, CozeMessageData messageData) {
        String str = answerIdRef.get();
        if (MessageCenter.m16052D().m16246e(str) == null && m16870b0(askMessage, str, param, messageData)) {
            m16884K(param);
        }
        m16889Z(askMessage, str, param, messageData);
    }

    /* renamed from: Z */
    public final void m16889Z(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageData messageData) {
        if (TextUtils.equals(messageData.getContent_type(), CozeBaseRequester.f15481s)) {
            MessageCenter.m16052D().m16254m(answerId, messageData.getContent());
        }
    }
}
