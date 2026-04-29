package p344s6;

import com.chaoxing.aicore.request.AbstractC5404t;
import com.chaoxing.aicore.request.RequesterType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s6.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7213b<T> extends AbstractC5404t {

    /* renamed from: b */
    public InterfaceC7212a<T> f22638b;

    /* renamed from: f */
    public void m24168f(String question, String msgId) {
        InterfaceC7212a<T> interfaceC7212a = this.f22638b;
        if (interfaceC7212a != null) {
            interfaceC7212a.m24167a(question, msgId);
        }
    }

    /* renamed from: g */
    public void m24169g(InterfaceC7212a<T> callback) {
        this.f22638b = callback;
    }

    public AbstractC7213b(RequesterType requestType) {
        super(requestType);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: a */
    public void mo16519a(Object... data) {
    }
}
