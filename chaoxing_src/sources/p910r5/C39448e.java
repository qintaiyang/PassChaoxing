package p910r5;

import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.C5807m;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r5.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C39448e implements InterfaceC39451h {
    @Override // p910r5.InterfaceC39451h
    /* renamed from: a */
    public boolean mo19379a(AiData data) {
        return C5807m.f17078g.equals(data.getAnswerType());
    }

    @Override // p910r5.InterfaceC39451h
    /* renamed from: b */
    public AbstractC40454m mo19380b(AbstractC40445d askMessage, String msgId, AiData data) {
        return C5807m.m19392l(data);
    }
}
