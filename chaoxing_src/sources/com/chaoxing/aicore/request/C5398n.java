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
import p363u5.AbstractC7375d;
import p363u5.AbstractC7392u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5398n extends AbstractC5384j {

    /* renamed from: v */
    public static final C5398n f15645v = new C5398n();

    public C5398n() {
        super(RequesterType.coze);
    }

    /* renamed from: Y */
    public static C5398n m16845Y() {
        return f15645v;
    }

    /* renamed from: Z */
    public static boolean m16846Z(C5403s param) {
        return param.f15677j == AiPlatform.star && TextUtils.equals(param.f15670c.getRobotId(), AiCoze.photo_qa.getRobotId());
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: J */
    public void mo16784J(AbstractC7375d askMessage, String answerId, C5403s param) {
        m16782H(AiErrorMessage.ErrorType.request_error, answerId, param);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: I */
    public void mo16783I(AbstractC7375d askMessage, AbstractC7392u message, C5403s param, CozeMessageData messageData) {
        if (TextUtils.equals(messageData.getType(), CozeBaseRequester.f15479q)) {
            m16847W(message, param, messageData);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: K */
    public void mo16785K(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageData messageData) {
        MessageCenter.m16063o().m16207c(answerId);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: L */
    public void mo16786L(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageData messageData, CozeBaseRequester.C5350b cozeState) {
        if (TextUtils.equals(messageData.getType(), CozeBaseRequester.f15480r)) {
            m16848X(answerId, param, messageData);
            return;
        }
        if (cozeState.m16481a() != CozeBaseRequester.Status.msg_delta || !TextUtils.equals(messageData.getType(), CozeBaseRequester.f15479q)) {
            return;
        }
        AbstractC7392u abstractC7392uM16209e = MessageCenter.m16063o().m16209e(answerId);
        if (m16846Z(param)) {
            abstractC7392uM16209e.m24756C0(true);
            MessageCenter.m16063o().m16208d(abstractC7392uM16209e);
        } else {
            MessageCenter.m16063o().m16214j(abstractC7392uM16209e);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: M */
    public void mo16787M(AbstractC7375d askMessage, AbstractC7392u message, C5403s param, CozeMessageData messageData) {
        if (TextUtils.equals(messageData.getType(), CozeBaseRequester.f15479q)) {
            m16847W(message, param, messageData);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: N */
    public void mo16788N(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageError messageError) {
        AbstractC7392u abstractC7392uM16209e = MessageCenter.m16063o().m16209e(answerId);
        if (abstractC7392uM16209e != null && !TextUtils.isEmpty(abstractC7392uM16209e.m24754A0().getContent())) {
            MessageCenter.m16063o().m16210f(abstractC7392uM16209e);
        } else {
            MessageCenter.m16063o().m16216l(answerId);
            m16782H(AiErrorMessage.ErrorType.request_error, answerId, param);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: O */
    public boolean mo16789O(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageData messageData) {
        MessageCenter.m16063o().m16206b();
        AbstractC7392u abstractC7392uM16217m = MessageCenter.m16063o().m16217m(answerId, param, messageData);
        abstractC7392uM16217m.m24716r0(param.f15673f);
        abstractC7392uM16217m.m24693f0(param.f15670c.getRobotId());
        abstractC7392uM16217m.m24678W(askMessage.m24696h());
        abstractC7392uM16217m.m24687c0(param.f15677j);
        if (param.f15677j == AiPlatform.star) {
            if (abstractC7392uM16217m.m24698i() == null) {
                abstractC7392uM16217m.m24679X(new MessageExtra());
            }
            abstractC7392uM16217m.m24698i().setAgentTag(AiPlatform.coze.name());
            return true;
        }
        return true;
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: P */
    public void mo16790P(AbstractC7375d askMessage, String answerId, C5403s param) {
        AbstractC7392u abstractC7392uM16209e = MessageCenter.m16063o().m16209e(answerId);
        if (abstractC7392uM16209e != null && abstractC7392uM16209e.m24719t() != MessageStreamState.end) {
            MessageCenter.m16063o().m16210f(abstractC7392uM16209e);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: Q */
    public void mo16791Q(AbstractC7375d askMessage, String answerId, C5403s param, EventSource eventSource) {
        AiErrorMessage.ErrorType errorType;
        AbstractC7392u abstractC7392uM16209e = MessageCenter.m16063o().m16209e(answerId);
        if (abstractC7392uM16209e != null) {
            MessageCenter.m16063o().m16210f(abstractC7392uM16209e);
            return;
        }
        if (m16899b(eventSource)) {
            errorType = AiErrorMessage.ErrorType.force_stop;
        } else {
            errorType = AiErrorMessage.ErrorType.request_error;
        }
        m16782H(errorType, answerId, param);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: R */
    public void mo16792R(AbstractC7375d askMessage, AbstractC7392u message, C5403s param, CozeMessageData messageData) {
        if (TextUtils.equals(messageData.getType(), CozeBaseRequester.f15479q) && TextUtils.equals(messageData.getContent_type(), CozeBaseRequester.f15481s)) {
            message.m24755B0(true);
            message.m24758E0(System.currentTimeMillis());
            MessageCenter.m16063o().m16218n(message, messageData, true);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: S */
    public void mo16793S(AbstractC7375d askMessage, AbstractC7392u message, C5403s param, CozeMessageData messageData) {
        if (TextUtils.equals(messageData.getType(), CozeBaseRequester.f15479q) && TextUtils.equals(messageData.getContent_type(), CozeBaseRequester.f15481s)) {
            if (message.m24759w0() > 0) {
                message.m24754A0().setThoughtTime(System.currentTimeMillis() - message.m24759w0());
            }
            MessageCenter.m16063o().m16218n(message, messageData, true);
        }
    }

    /* renamed from: W */
    public final void m16847W(AbstractC7392u message, C5403s param, CozeMessageData messageData) {
        if (TextUtils.equals(messageData.getContent_type(), CozeBaseRequester.f15481s)) {
            MessageCenter.m16063o().m16218n(message, messageData, false);
        }
    }

    /* renamed from: X */
    public final void m16848X(String answerId, C5403s param, CozeMessageData messageData) {
        AbstractC7392u abstractC7392uM16209e;
        if (m16846Z(param) || TextUtils.isEmpty(messageData.getContent()) || (abstractC7392uM16209e = MessageCenter.m16063o().m16209e(answerId)) == null) {
            return;
        }
        AiRelationQuestion aiRelationQuestion = new AiRelationQuestion();
        aiRelationQuestion.setTitle(messageData.getContent());
        aiRelationQuestion.setAppId(param.f15670c.getAppId());
        aiRelationQuestion.setRobotId(param.f15670c.getRobotId());
        aiRelationQuestion.setConversationId(param.f15673f);
        aiRelationQuestion.setPlatform(AiPlatform.coze);
        List<AiRelationQuestion> followupList = abstractC7392uM16209e.m24754A0().getFollowupList();
        if (followupList == null) {
            followupList = new ArrayList<>();
        }
        followupList.add(aiRelationQuestion);
        abstractC7392uM16209e.m24754A0().setFollowupList(followupList);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j, com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: a */
    public void mo16519a(Object... data) {
        MessageCenter.m16063o().m16212h();
        super.mo16519a(data);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: e */
    public void mo16520e(AbstractC7375d askMessage, String waitMsgId, C5403s requestParam) {
        m16795U(askMessage.mo24613w0(), askMessage, waitMsgId, requestParam);
    }
}
