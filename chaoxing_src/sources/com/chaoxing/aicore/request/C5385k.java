package com.chaoxing.aicore.request;

import android.text.TextUtils;
import com.chaoxing.aicore.coze.bean.CozeMessageData;
import com.chaoxing.aicore.coze.bean.CozeMessageError;
import com.chaoxing.aicore.data.AiRelationQuestion;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.AiAssistMessage;
import com.chaoxing.aicore.request.CozeBaseRequester;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.sse.EventSource;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7392u;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5385k extends AbstractC5384j {

    /* renamed from: w */
    public static final C5385k f15626w = new C5385k();

    /* renamed from: v */
    public final List<String> f15627v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.k$a */
    public class a extends ax.a<List<AiRelationQuestion>> {
        public a() {
        }
    }

    /* renamed from: Z */
    public static void m16801Z(AbstractC7375d askMessage, String waitMsgId, C5403s param) {
        MessageCenter.m16064q().m16078v(AiAssistMessage.m16155y0(waitMsgId, true));
        f15626w.mo16520e(askMessage, waitMsgId, param);
    }

    public C5385k() {
        super(RequesterType.coze_rel_question);
        this.f15627v = new CopyOnWriteArrayList();
    }

    /* renamed from: X */
    public static C5385k m16800X() {
        return f15626w;
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: J */
    public void mo16784J(AbstractC7375d askMessage, String answerId, C5403s param) {
        if (this.f15627v.remove(answerId)) {
            m16799W(answerId);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: K */
    public void mo16785K(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageData messageData) {
        if (this.f15627v.remove(answerId)) {
            m16799W(answerId);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: N */
    public void mo16788N(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageError messageError) {
        if (this.f15627v.remove(answerId)) {
            m16799W(answerId);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: O */
    public boolean mo16789O(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageData messageData) {
        if (this.f15627v.contains(answerId)) {
            return false;
        }
        this.f15627v.add(answerId);
        return true;
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: P */
    public void mo16790P(AbstractC7375d askMessage, String answerId, C5403s param) {
        if (this.f15627v.remove(answerId)) {
            m16799W(answerId);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: Q */
    public void mo16791Q(AbstractC7375d askMessage, String answerId, C5403s param, EventSource eventSource) {
        if (this.f15627v.remove(answerId)) {
            m16799W(answerId);
        }
    }

    /* renamed from: W */
    public static void m16799W(String waitMsgId) {
        if (!TextUtils.isEmpty(waitMsgId)) {
            MessageCenter.m16064q().m16078v(AiAssistMessage.m16155y0(waitMsgId, false));
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: L */
    public void mo16786L(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageData messageData, CozeBaseRequester.C5350b cozeState) {
        List<AiRelationQuestion> listM16802Y;
        if (cozeState.m16481a() == CozeBaseRequester.Status.msg_delta && TextUtils.equals(messageData.getType(), CozeBaseRequester.f15479q) && TextUtils.equals(messageData.getContent_type(), CozeBaseRequester.f15481s) && (listM16802Y = m16802Y(messageData.getContent())) != null && this.f15627v.remove(answerId)) {
            MessageCenter.m16064q().m16078v(AiAssistMessage.m16154x0(answerId, listM16802Y));
        }
    }

    /* renamed from: Y */
    public final List<AiRelationQuestion> m16802Y(String content) {
        if (!TextUtils.isEmpty(content)) {
            try {
                return (List) C7905a.m26114b(content, new a().g());
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    @Override // com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: e */
    public void mo16520e(AbstractC7375d askMessage, String waitMsgId, C5403s requestParam) {
        m16795U(askMessage.mo24613w0(), askMessage, waitMsgId, requestParam);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: I */
    public void mo16783I(AbstractC7375d askMessage, AbstractC7392u message, C5403s param, CozeMessageData messageData) {
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: M */
    public void mo16787M(AbstractC7375d askMessage, AbstractC7392u message, C5403s param, CozeMessageData messageData) {
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: R */
    public void mo16792R(AbstractC7375d askMessage, AbstractC7392u message, C5403s param, CozeMessageData messageData) {
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: S */
    public void mo16793S(AbstractC7375d askMessage, AbstractC7392u message, C5403s param, CozeMessageData messageData) {
    }
}
