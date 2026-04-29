package p288n6;

import android.text.TextUtils;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.coze.bean.CozeMessageData;
import com.chaoxing.aicore.coze.bean.CozeMessageError;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.AiAssistMessage;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.AbstractC5384j;
import com.chaoxing.aicore.request.C5403s;
import com.chaoxing.aicore.request.CozeBaseRequester;
import com.chaoxing.aicore.request.RequesterType;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.internal.sse.RealEventSource;
import okhttp3.sse.EventSource;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7392u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6292a extends AbstractC5384j {

    /* renamed from: w */
    public static final C6292a f19418w = new C6292a();

    /* renamed from: v */
    public final List<String> f19419v;

    public C6292a() {
        super(RequesterType.coze_summery);
        this.f19419v = new CopyOnWriteArrayList();
    }

    /* renamed from: X */
    public static C6292a m20998X() {
        return f19418w;
    }

    /* renamed from: Y */
    private boolean m20999Y(String answerId) {
        return answerId != null && this.f19419v.remove(answerId);
    }

    /* renamed from: Z */
    public static void m21000Z(String answerId, C5403s param, String summery) {
        String strM19915b = RequestExtra.f15436n.m19915b(param.f15675h);
        List<AiAnalysisFile> listM19915b = RequestExtra.f15430h.m19915b(param.f15675h);
        m21001a0(answerId, (listM19915b == null || listM19915b.isEmpty()) ? null : listM19915b.get(0).m15670d().getLocalUri(), strM19915b, summery, param.f15677j);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: O */
    public boolean mo16789O(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageData messageData) {
        if (this.f19419v.contains(answerId)) {
            return false;
        }
        this.f19419v.add(answerId);
        return true;
    }

    /* renamed from: a0 */
    public static void m21001a0(String answerId, String uri, String from, String summery, AiPlatform platform) {
        AiAssistMessage aiAssistMessageM16156z0 = AiAssistMessage.m16156z0(answerId, uri, summery, from);
        aiAssistMessageM16156z0.m24687c0(platform);
        MessageCenter.m16064q().m16078v(aiAssistMessageM16156z0);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: J */
    public void mo16784J(AbstractC7375d askMessage, String answerId, C5403s param) {
        if (m20999Y(answerId)) {
            m21000Z(answerId, param, "");
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: K */
    public void mo16785K(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageData messageData) {
        if (m20999Y(answerId)) {
            m21000Z(answerId, param, "");
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: L */
    public void mo16786L(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageData messageData, CozeBaseRequester.C5350b cozeState) {
        if (cozeState.m16481a() == CozeBaseRequester.Status.msg_delta && TextUtils.equals(messageData.getType(), CozeBaseRequester.f15479q) && TextUtils.equals(messageData.getContent_type(), CozeBaseRequester.f15481s) && m20999Y(answerId)) {
            m21000Z(answerId, param, messageData.getContent());
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: N */
    public void mo16788N(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageError messageError) {
        if (m20999Y(answerId)) {
            m21000Z(answerId, param, "");
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: P */
    public void mo16790P(AbstractC7375d askMessage, String answerId, C5403s param) {
        if (m20999Y(answerId)) {
            m21000Z(answerId, param, "");
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: Q */
    public void mo16791Q(AbstractC7375d askMessage, String answerId, C5403s param, EventSource eventSource) {
        if (m20999Y(answerId)) {
            m21000Z(answerId, param, "");
        }
    }

    /* renamed from: W */
    public void m21002W() {
        m16797y();
        RealEventSource realEventSource = this.f15616t;
        if (realEventSource != null) {
            realEventSource.cancel();
        }
        this.f15616t = null;
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j, com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: a */
    public void mo16519a(Object... data) {
        super.mo16519a(data);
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
