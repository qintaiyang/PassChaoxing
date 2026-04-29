package com.chaoxing.aicore.request;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicommon.async.AiCallData;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.coze.bean.CozeMessageData;
import com.chaoxing.aicore.coze.bean.CozeMessageError;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.platform.learning.model.LearningClazz;
import com.chaoxing.aicore.platform.learning.model.LearningDataModel;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aicore.platform.learning.model.LearningSource;
import com.chaoxing.aicore.platform.learning.repository.C5850e;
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
import org.json.JSONObject;
import p042b6.C2884d;
import p1145z4.C41869a;
import p761m6.C37669g;
import p776n4.C37868a;
import p776n4.InterfaceC37869b;
import p776n4.InterfaceC37870c;
import p776n4.InterfaceC37871d;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;
import p978u5.C40451j;
import p978u5.C40461t;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5927q extends CozeBaseRequester {

    /* renamed from: w */
    public static final C5927q f17377w = new C5927q();

    /* renamed from: t */
    public InterfaceC37869b<LearningDataModel<String>> f17378t;

    /* renamed from: u */
    public RealEventSource f17379u;

    /* renamed from: v */
    public final ConcurrentHashMap<String, CozeBaseRequester.C5875a> f17380v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.q$a */
    public class a implements InterfaceC37871d<LearningDataModel<String>> {

        /* renamed from: a */
        public final /* synthetic */ C5929s f17381a;

        /* renamed from: b */
        public final /* synthetic */ String f17382b;

        /* renamed from: c */
        public final /* synthetic */ AbstractC40445d f17383c;

        public a(final C5929s val$requestParam, final String val$waitMsgId, final AbstractC40445d val$askMessage) {
            this.f17381a = val$requestParam;
            this.f17382b = val$waitMsgId;
            this.f17383c = val$askMessage;
        }

        @Override // p776n4.InterfaceC37871d
        public void onCancel() {
            C5927q.m20119N(this.f17381a.f17399e);
            C5927q.m20124V(AiErrorMessage.ErrorType.force_stop, this.f17382b, this.f17381a);
        }

        @Override // p776n4.InterfaceC37871d
        /* renamed from: a */
        public void mo3996a(AiCallData<LearningDataModel<String>> callData) {
            LearningDataModel<String> data = callData.getData();
            if (data.getResult() != 1) {
                C5927q.m20119N(this.f17381a.f17399e);
                C5927q.m20125W(AiErrorMessage.ErrorType.request_error, this.f17382b, data.getErrorMsg(), this.f17381a);
                return;
            }
            String robotId = this.f17381a.f17399e.getRobotId();
            String strM3990i = C2884d.m3983g().m3990i(robotId);
            if (!TextUtils.isEmpty(data.getData())) {
                C2884d.m3981d(robotId, this.f17383c.m164470f(), strM3990i);
                strM3990i = data.getData();
                C2884d.m3983g().m3994q(robotId, strM3990i);
            }
            C5929s c5929s = this.f17381a;
            c5929s.f17400f = strM3990i;
            C5927q.this.m20145P(this.f17383c, this.f17382b, c5929s);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.q$b */
    public class b extends EventSourceListener {

        /* renamed from: a */
        public final /* synthetic */ AtomicReference f17385a;

        /* renamed from: b */
        public final /* synthetic */ AtomicReference f17386b;

        /* renamed from: c */
        public final /* synthetic */ C5929s f17387c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC40445d f17388d;

        public b(final AtomicReference val$stateRef, final AtomicReference val$answerIdRef, final C5929s val$param, final AbstractC40445d val$askMessage) {
            this.f17385a = val$stateRef;
            this.f17386b = val$answerIdRef;
            this.f17387c = val$param;
            this.f17388d = val$askMessage;
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onClosed(@NonNull EventSource eventSource) {
            super.onClosed(eventSource);
            C5927q.this.m20130c0((String) this.f17386b.get());
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onEvent(@NonNull EventSource eventSource, @Nullable String id2, @Nullable String type, @NonNull String data) {
            super.onEvent(eventSource, id2, type, data);
            CozeBaseRequester.C5876b c5876b = (CozeBaseRequester.C5876b) this.f17385a.get();
            CozeBaseRequester.Status statusM19725f = CozeBaseRequester.m19725f(data);
            if (statusM19725f != null) {
                c5876b.m19743c(statusM19725f);
                return;
            }
            String str = (String) this.f17386b.get();
            if (c5876b.m19742b() != CozeBaseRequester.Status.chat_error || !C5927q.m20123U(data)) {
                CozeMessageData cozeMessageDataM20120O = C5927q.m20120O(data);
                if (cozeMessageDataM20120O != null) {
                    if (cozeMessageDataM20120O.getLast_error() != null && cozeMessageDataM20120O.getLast_error().getCode() > 0) {
                        C5927q.this.m20128a0(this.f17388d, str, this.f17387c, cozeMessageDataM20120O.getLast_error());
                        return;
                    }
                    if (c5876b.m19742b() == CozeBaseRequester.Status.msg_delta) {
                        C5927q.this.m20147T(this.f17388d, this.f17386b, this.f17387c, cozeMessageDataM20120O);
                        return;
                    } else {
                        if (c5876b.m19742b() == CozeBaseRequester.Status.chat_finish || CozeBaseRequester.m19729j(cozeMessageDataM20120O.getStatus())) {
                            C5927q.this.m20134g0(this.f17387c);
                            C5927q.this.m20127Y(this.f17388d, str, this.f17387c, cozeMessageDataM20120O);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            C5927q.this.m20134g0(this.f17387c);
            C5927q.this.m20126X(this.f17388d, str, this.f17387c);
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onFailure(@NonNull EventSource eventSource, @Nullable Throwable t11, @Nullable Response response) {
            super.onFailure(eventSource, t11, response);
            if (!C5927q.this.m20158b(eventSource)) {
                C5927q.this.m20134g0(this.f17387c);
            }
            C5927q.this.m20131d0((String) this.f17386b.get(), this.f17387c, eventSource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.q$c */
    public class c implements InterfaceC39534f<LearningDataModel<String>> {
        public c() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<LearningDataModel<String>> call, Throwable throwable) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<LearningDataModel<String>> call, C39533e0<LearningDataModel<String>> response) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.q$d */
    public class d implements InterfaceC39534f<LearningDataModel<String>> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC40454m f17391a;

        public d(final AbstractC40454m val$message) {
            this.f17391a = val$message;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<LearningDataModel<String>> call, C39533e0<LearningDataModel<String>> response) {
            LearningDataModel<String> learningDataModelM160413a;
            if (response.m160417g() && (learningDataModelM160413a = response.m160413a()) != null && learningDataModelM160413a.getResult() == 1) {
                C5927q.m20136i0(this.f17391a, learningDataModelM160413a.getData());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<LearningDataModel<String>> call, Throwable throwable) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public static boolean m20123U(String data) {
        return new JSONObject(data).optInt("code", 0) > 0;
    }

    public C5927q() {
        super(RequesterType.learning);
        this.f17380v = new ConcurrentHashMap<>();
    }

    /* renamed from: L */
    private void m20118L() {
        if (this.f17380v.isEmpty()) {
            return;
        }
        Iterator<String> it = this.f17380v.keySet().iterator();
        while (it.hasNext()) {
            CozeBaseRequester.C5875a c5875aRemove = this.f17380v.remove(it.next());
            if (c5875aRemove != null) {
                m20144M(c5875aRemove.f17211c, c5875aRemove.f17210b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public static CozeMessageData m20120O(String data) {
        try {
            return (CozeMessageData) C41869a.m169301a(data, CozeMessageData.class);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: Q */
    public static C5927q m20121Q() {
        return f17377w;
    }

    /* renamed from: V */
    public static void m20124V(AiErrorMessage.ErrorType errorType, String waitMsgId, C5929s param) {
        m20125W(errorType, waitMsgId, "", param);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public void m20126X(AbstractC40445d askMessage, String answerId, C5929s param) {
        m20124V(AiErrorMessage.ErrorType.request_error, answerId, param);
    }

    /* renamed from: b0 */
    private boolean m20129b0(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageData messageData) {
        AiData aiData = new AiData();
        aiData.setAnswerType(C5807m.f17075d);
        C40451j c40451jM19513l = MessageCenter.m19312D().m19513l(answerId, aiData);
        c40451jM19513l.m164494r0(param.f17400f);
        c40451jM19513l.m164471f0(param.f17399e.getRobotId());
        c40451jM19513l.m164456W(askMessage.m164474h());
        c40451jM19513l.m164465c0(param.f17404j);
        return true;
    }

    /* renamed from: e0 */
    public static InterfaceC37869b<LearningDataModel<String>> m20132e0(final LearningRobot robot, final AbstractC40445d askMessage) {
        return C37868a.m155840a(new InterfaceC37870c() { // from class: com.chaoxing.aicore.request.p
            @Override // p776n4.InterfaceC37870c
            public final Object doInBackground() {
                return C5927q.m20138v(robot, askMessage);
            }
        });
    }

    /* renamed from: f0 */
    public static void m20133f0(String content, String waitMsgId, C5929s param) {
        AiData aiData = new AiData();
        aiData.setAnswerType("TEXT");
        aiData.setAnswer(content);
        C40461t c40461tM19393m = C5807m.m19393m(aiData);
        c40461tM19393m.m164458Y(waitMsgId);
        c40461tM19393m.m164494r0(param.f17400f);
        c40461tM19393m.m164471f0(param.f17399e.getRobotId());
        c40461tM19393m.m164465c0(param.f17404j);
        MessageCenter.m19324q().m19338v(c40461tM19393m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g0 */
    public void m20134g0(C5929s param) {
        if (param == null || param.f17399e == null) {
            return;
        }
        this.f17380v.remove(param.f17400f);
    }

    /* renamed from: i0 */
    public static void m20136i0(AbstractC40454m message, String recordId) {
        if (message == null || TextUtils.isEmpty(recordId)) {
            return;
        }
        message.m164496s0(recordId);
        MessageExtra messageExtra = message.m164476i() == null ? new MessageExtra() : message.m164476i();
        messageExtra.setPraiseCount(0);
        messageExtra.setDislikeCount(0);
        message.m164457X(messageExtra);
        if (message.m164497t() != MessageStreamState.end) {
            MessageCenter.m19324q().m19329E(message, new MessageSetting());
        }
    }

    /* renamed from: j0 */
    public static void m20137j0(AbstractC40445d askMessage, C5929s param) {
        askMessage.m164471f0(param.f17399e.getRobotId());
        askMessage.m164494r0(param.f17400f);
        MessageCenter.m19324q().m19329E(askMessage, new MessageSetting(false));
    }

    /* renamed from: v */
    public static /* synthetic */ LearningDataModel m20138v(LearningRobot learningRobot, AbstractC40445d abstractC40445d) {
        LearningDataModel learningDataModel = new LearningDataModel();
        String strM3990i = C2884d.m3983g().m3990i(learningRobot.getRobotId());
        int iM20122R = m20122R(learningRobot, strM3990i);
        if (iM20122R == 0) {
            learningDataModel.setResult(1);
            return learningDataModel;
        }
        boolean z11 = iM20122R == 1;
        if (z11) {
            strM3990i = C2884d.m3982f(learningRobot);
            if (TextUtils.isEmpty(strM3990i)) {
                learningDataModel.setResult(-1);
                learningDataModel.setErrorMsg("创建会话失败~");
                return learningDataModel;
            }
        }
        LearningSource learningSourceM19547b = learningRobot.getCurAnaData().m19547b();
        if (learningSourceM19547b != null && !TextUtils.isEmpty(learningSourceM19547b.getAnswer())) {
            learningDataModel.setResult(1);
            if (!z11) {
                strM3990i = null;
            }
            learningDataModel.setData(strM3990i);
            return learningDataModel;
        }
        if (!C2884d.m3986o(learningRobot, abstractC40445d.mo164391w0(), strM3990i)) {
            learningDataModel.setResult(-2);
            learningDataModel.setErrorMsg("设置数据源失败~");
            return learningDataModel;
        }
        learningDataModel.setResult(1);
        if (!z11) {
            strM3990i = null;
        }
        learningDataModel.setData(strM3990i);
        return learningDataModel;
    }

    /* renamed from: K */
    public final void m20143K(C5929s param) {
        if (param == null || param.f17399e == null || TextUtils.isEmpty(param.f17400f)) {
            return;
        }
        CozeBaseRequester.C5875a c5875a = new CozeBaseRequester.C5875a();
        c5875a.f17211c = param.f17399e.getCozeCourse().getCourseId();
        String str = param.f17400f;
        c5875a.f17210b = str;
        this.f17380v.put(str, c5875a);
    }

    /* renamed from: P */
    public final void m20145P(AbstractC40445d askMessage, String waitMsgId, C5929s param) {
        LearningSource learningSourceM19547b = param.f17399e.getCurAnaData().m19547b();
        m20137j0(askMessage, param);
        if (learningSourceM19547b != null && !TextUtils.isEmpty(learningSourceM19547b.getAnswer())) {
            m20135h0(param.f17399e);
            m20133f0(learningSourceM19547b.getAnswer(), waitMsgId, param);
            return;
        }
        AtomicReference atomicReference = new AtomicReference(new CozeBaseRequester.C5876b());
        AtomicReference atomicReference2 = new AtomicReference(waitMsgId);
        Request requestM19589g = C5850e.m19589g(askMessage, param);
        m20135h0(param.f17399e);
        RealEventSource realEventSource = new RealEventSource(requestM19589g, new b(atomicReference, atomicReference2, param, askMessage));
        this.f17379u = realEventSource;
        realEventSource.connect(C37669g.m154750c());
    }

    /* renamed from: S */
    public final void m20146S(LearningRobot robot, AbstractC40454m message) {
        if (robot == null || robot.getCozeCourse() == null) {
            return;
        }
        C5850e.m19594l(robot.getCozeCourse().getCourseId()).mo160392i(new d(message));
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: a */
    public void mo19779a(Object... data) {
        InterfaceC37869b<LearningDataModel<String>> interfaceC37869b = this.f17378t;
        if (interfaceC37869b != null) {
            interfaceC37869b.cancel();
            this.f17378t = null;
        }
        MessageCenter.m19312D().m19508g();
        m20118L();
        RealEventSource realEventSource = this.f17379u;
        if (realEventSource != null) {
            realEventSource.cancel();
            this.f17379u = null;
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: e */
    public void mo4551e(AbstractC40445d askMessage, String waitMsgId, C5929s requestParam) {
        InterfaceC37869b<LearningDataModel<String>> interfaceC37869bM20132e0 = m20132e0(requestParam.f17399e, askMessage);
        this.f17378t = interfaceC37869bM20132e0;
        interfaceC37869bM20132e0.mo155842a(new a(requestParam, waitMsgId, askMessage));
    }

    /* renamed from: N */
    public static void m20119N(LearningRobot robot) {
        robot.getCurAnaData().m19553h(null);
    }

    /* renamed from: R */
    public static int m20122R(LearningRobot robot, String conversationId) {
        if (TextUtils.isEmpty(conversationId) || robot.getCurAnaData().m19547b() != null || !Objects.equals(robot.getLastAnaData().m19549d(), robot.getCurAnaData().m19549d()) || !Objects.equals(robot.getLastAnaData().m19550e(), robot.getCurAnaData().m19550e())) {
            return 1;
        }
        List<LearningClazz> listM19546a = robot.getLastAnaData().m19546a();
        List<LearningClazz> listM3989h = C2884d.m3983g().m3989h(robot);
        if (listM19546a == null || listM19546a.size() != listM3989h.size()) {
            return 1;
        }
        for (int i11 = 0; i11 < listM19546a.size(); i11++) {
            if (!TextUtils.equals(listM19546a.get(i11).getClazzId(), listM3989h.get(i11).getClazzId())) {
                return 1;
            }
        }
        if (robot.getLastAnaData().m19547b() == null) {
            return 0;
        }
        return 2;
    }

    /* renamed from: W */
    public static void m20125W(AiErrorMessage.ErrorType errorType, String waitMsgId, String content, C5929s param) {
        if (!TextUtils.isEmpty(waitMsgId)) {
            AiErrorMessage aiErrorMessageM19383c = C5807m.m19383c(errorType);
            aiErrorMessageM19383c.m164458Y(waitMsgId);
            aiErrorMessageM19383c.m19438z0(content);
            aiErrorMessageM19383c.m164494r0(param.f17400f);
            aiErrorMessageM19383c.m164471f0(param.f17399e.getRobotId());
            aiErrorMessageM19383c.m164465c0(param.f17404j);
            MessageCenter.m19324q().m19338v(aiErrorMessageM19383c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public void m20127Y(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageData messageData) {
        C40451j c40451jM19504c = MessageCenter.m19312D().m19504c(answerId);
        if (CozeBaseRequester.m19734o(messageData.getStatus())) {
            m20146S(param.f17399e, c40451jM19504c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a0 */
    public void m20128a0(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageError messageError) {
        C40451j c40451jM19506e = MessageCenter.m19312D().m19506e(answerId);
        if (c40451jM19506e != null && !TextUtils.isEmpty(c40451jM19506e.m164531w0().getAnswer())) {
            MessageCenter.m19312D().m19507f(answerId);
        } else {
            MessageCenter.m19312D().m19512k(answerId);
            m20124V(AiErrorMessage.ErrorType.request_error, answerId, param);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c0 */
    public void m20130c0(String answerId) {
        C40451j c40451jM19506e = MessageCenter.m19312D().m19506e(answerId);
        if (c40451jM19506e != null && c40451jM19506e.m164497t() != MessageStreamState.end) {
            MessageCenter.m19312D().m19507f(answerId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d0 */
    public void m20131d0(String answerId, C5929s requestParam, EventSource eventSource) {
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
        m20124V(errorType, answerId, requestParam);
    }

    /* renamed from: h0 */
    public static void m20135h0(LearningRobot robot) {
        robot.getLastAnaData().m19551f(robot.getCurAnaData());
        m20119N(robot);
    }

    /* renamed from: M */
    public final void m20144M(String courseId, String conversationId) {
        if (!TextUtils.isEmpty(courseId) && !TextUtils.isEmpty(conversationId)) {
            C5850e.m19586d(courseId, AiAccountManager.m18917c().m18919d().getUid(), conversationId).mo160392i(new c());
        }
    }

    /* renamed from: T */
    public final void m20147T(AbstractC40445d askMessage, AtomicReference<String> answerIdRef, C5929s param, CozeMessageData messageData) {
        String str = answerIdRef.get();
        if (MessageCenter.m19312D().m19506e(str) == null && m20129b0(askMessage, str, param, messageData)) {
            m20143K(param);
        }
        m20148Z(askMessage, str, param, messageData);
    }

    /* renamed from: Z */
    public final void m20148Z(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageData messageData) {
        if (TextUtils.equals(messageData.getContent_type(), "text")) {
            MessageCenter.m19312D().m19514m(answerId, messageData.getContent());
        }
    }
}
