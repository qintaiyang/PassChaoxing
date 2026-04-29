package com.chaoxing.aicore.request;

import android.text.TextUtils;
import com.chaoxing.aicore.config.preset.AiCoze;
import com.chaoxing.aicore.coze.bean.CozeMessageData;
import com.chaoxing.aicore.coze.bean.CozeMessageError;
import com.chaoxing.aicore.data.AiRelationQuestion;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.request.CozeBaseRequester;
import java.util.ArrayList;
import java.util.List;
import okhttp3.sse.EventSource;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40462u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5924n extends AbstractC5910j {

    /* renamed from: v */
    public static final C5924n f17372v = new C5924n();

    public C5924n() {
        super(RequesterType.coze);
    }

    /* renamed from: Y */
    public static C5924n m20104Y() {
        return f17372v;
    }

    /* renamed from: Z */
    public static boolean m20105Z(C5929s param) {
        return param.f17404j == AiPlatform.star && TextUtils.equals(param.f17397c.getRobotId(), AiCoze.photo_qa.getRobotId());
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: J */
    public void mo20043J(AbstractC40445d askMessage, String answerId, C5929s param) {
        m20041H(AiErrorMessage.ErrorType.request_error, answerId, param);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: I */
    public void mo20042I(AbstractC40445d askMessage, AbstractC40462u message, C5929s param, CozeMessageData messageData) {
        if (TextUtils.equals(messageData.getType(), CozeBaseRequester.f17206q)) {
            m20106W(message, param, messageData);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: K */
    public void mo20044K(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageData messageData) {
        MessageCenter.m19323o().m19467c(answerId);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: L */
    public void mo20045L(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageData messageData, CozeBaseRequester.C5876b cozeState) {
        if (TextUtils.equals(messageData.getType(), CozeBaseRequester.f17207r)) {
            m20107X(answerId, param, messageData);
            return;
        }
        if (cozeState.m19741a() != CozeBaseRequester.Status.msg_delta || !TextUtils.equals(messageData.getType(), CozeBaseRequester.f17206q)) {
            return;
        }
        AbstractC40462u abstractC40462uM19469e = MessageCenter.m19323o().m19469e(answerId);
        if (m20105Z(param)) {
            abstractC40462uM19469e.m164534C0(true);
            MessageCenter.m19323o().m19468d(abstractC40462uM19469e);
        } else {
            MessageCenter.m19323o().m19474j(abstractC40462uM19469e);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: M */
    public void mo20046M(AbstractC40445d askMessage, AbstractC40462u message, C5929s param, CozeMessageData messageData) {
        if (TextUtils.equals(messageData.getType(), CozeBaseRequester.f17206q)) {
            m20106W(message, param, messageData);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: N */
    public void mo20047N(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageError messageError) {
        AbstractC40462u abstractC40462uM19469e = MessageCenter.m19323o().m19469e(answerId);
        if (abstractC40462uM19469e != null && !TextUtils.isEmpty(abstractC40462uM19469e.m164532A0().getContent())) {
            MessageCenter.m19323o().m19470f(abstractC40462uM19469e);
        } else {
            MessageCenter.m19323o().m19476l(answerId);
            m20041H(AiErrorMessage.ErrorType.request_error, answerId, param);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: O */
    public boolean mo20048O(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageData messageData) {
        MessageCenter.m19323o().m19466b();
        AbstractC40462u abstractC40462uM19477m = MessageCenter.m19323o().m19477m(answerId, param, messageData);
        abstractC40462uM19477m.m164494r0(param.f17400f);
        abstractC40462uM19477m.m164471f0(param.f17397c.getRobotId());
        abstractC40462uM19477m.m164456W(askMessage.m164474h());
        abstractC40462uM19477m.m164465c0(param.f17404j);
        if (param.f17404j == AiPlatform.star) {
            if (abstractC40462uM19477m.m164476i() == null) {
                abstractC40462uM19477m.m164457X(new MessageExtra());
            }
            abstractC40462uM19477m.m164476i().setAgentTag(AiPlatform.coze.name());
            return true;
        }
        return true;
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: P */
    public void mo20049P(AbstractC40445d askMessage, String answerId, C5929s param) {
        AbstractC40462u abstractC40462uM19469e = MessageCenter.m19323o().m19469e(answerId);
        if (abstractC40462uM19469e != null && abstractC40462uM19469e.m164497t() != MessageStreamState.end) {
            MessageCenter.m19323o().m19470f(abstractC40462uM19469e);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: Q */
    public void mo20050Q(AbstractC40445d askMessage, String answerId, C5929s param, EventSource eventSource) {
        AiErrorMessage.ErrorType errorType;
        AbstractC40462u abstractC40462uM19469e = MessageCenter.m19323o().m19469e(answerId);
        if (abstractC40462uM19469e != null) {
            MessageCenter.m19323o().m19470f(abstractC40462uM19469e);
            return;
        }
        if (m20158b(eventSource)) {
            errorType = AiErrorMessage.ErrorType.force_stop;
        } else {
            errorType = AiErrorMessage.ErrorType.request_error;
        }
        m20041H(errorType, answerId, param);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: R */
    public void mo20051R(AbstractC40445d askMessage, AbstractC40462u message, C5929s param, CozeMessageData messageData) {
        if (TextUtils.equals(messageData.getType(), CozeBaseRequester.f17206q) && TextUtils.equals(messageData.getContent_type(), "text")) {
            message.m164533B0(true);
            message.m164536E0(System.currentTimeMillis());
            MessageCenter.m19323o().m19478n(message, messageData, true);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: S */
    public void mo20052S(AbstractC40445d askMessage, AbstractC40462u message, C5929s param, CozeMessageData messageData) {
        if (TextUtils.equals(messageData.getType(), CozeBaseRequester.f17206q) && TextUtils.equals(messageData.getContent_type(), "text")) {
            if (message.m164537w0() > 0) {
                message.m164532A0().setThoughtTime(System.currentTimeMillis() - message.m164537w0());
            }
            MessageCenter.m19323o().m19478n(message, messageData, true);
        }
    }

    /* renamed from: W */
    public final void m20106W(AbstractC40462u message, C5929s param, CozeMessageData messageData) {
        if (TextUtils.equals(messageData.getContent_type(), "text")) {
            MessageCenter.m19323o().m19478n(message, messageData, false);
        }
    }

    /* renamed from: X */
    public final void m20107X(String answerId, C5929s param, CozeMessageData messageData) {
        AbstractC40462u abstractC40462uM19469e;
        if (m20105Z(param) || TextUtils.isEmpty(messageData.getContent()) || (abstractC40462uM19469e = MessageCenter.m19323o().m19469e(answerId)) == null) {
            return;
        }
        AiRelationQuestion aiRelationQuestion = new AiRelationQuestion();
        aiRelationQuestion.setTitle(messageData.getContent());
        aiRelationQuestion.setAppId(param.f17397c.getAppId());
        aiRelationQuestion.setRobotId(param.f17397c.getRobotId());
        aiRelationQuestion.setConversationId(param.f17400f);
        aiRelationQuestion.setPlatform(AiPlatform.coze);
        List<AiRelationQuestion> followupList = abstractC40462uM19469e.m164532A0().getFollowupList();
        if (followupList == null) {
            followupList = new ArrayList<>();
        }
        followupList.add(aiRelationQuestion);
        abstractC40462uM19469e.m164532A0().setFollowupList(followupList);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j, com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: a */
    public void mo19779a(Object... data) {
        MessageCenter.m19323o().m19472h();
        super.mo19779a(data);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: e */
    public void mo4551e(AbstractC40445d askMessage, String waitMsgId, C5929s requestParam) {
        m20054U(askMessage.mo164391w0(), askMessage, waitMsgId, requestParam);
    }
}
