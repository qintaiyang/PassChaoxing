package p943s6;

import com.chaoxing.aicore.request.AbstractC5930t;
import com.chaoxing.aicore.request.RequesterType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s6.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC40017b<T> extends AbstractC5930t {

    /* renamed from: b */
    public InterfaceC40016a<T> f145912b;

    /* renamed from: f */
    public void m162685f(String question, String msgId) {
        InterfaceC40016a<T> interfaceC40016a = this.f145912b;
        if (interfaceC40016a != null) {
            interfaceC40016a.m162684a(question, msgId);
        }
    }

    /* renamed from: g */
    public void m162686g(InterfaceC40016a<T> callback) {
        this.f145912b = callback;
    }

    public AbstractC40017b(RequesterType requestType) {
        super(requestType);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: a */
    public void mo19779a(Object... data) {
    }
}
