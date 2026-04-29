package p332r5;

import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.C5281m;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7384m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r5.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6764g implements InterfaceC6765h {
    @Override // p332r5.InterfaceC6765h
    /* renamed from: a */
    public boolean mo16119a(AiData data) {
        return C5281m.f15347c.equals(data.getAnswerType());
    }

    @Override // p332r5.InterfaceC6765h
    /* renamed from: b */
    public AbstractC7384m mo16120b(AbstractC7375d askMessage, String msgId, AiData data) {
        return C5281m.m16133m(data);
    }
}
