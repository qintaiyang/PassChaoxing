package p958t6;

import com.chaoxing.aicommon.async.AiCallData;
import p776n4.C37868a;
import p776n4.InterfaceC37869b;
import p776n4.InterfaceC37870c;
import p776n4.InterfaceC37871d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t6.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC40203g<T> implements InterfaceC40207k, InterfaceC37871d<T> {

    /* renamed from: a */
    public final InterfaceC40209m f146470a;

    /* renamed from: b */
    public InterfaceC37869b<T> f146471b;

    /* renamed from: c */
    public T f146472c;

    /* renamed from: d */
    public a<T> f146473d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t6.g$a */
    public interface a<T> {
        /* renamed from: a */
        void mo4555a();

        /* renamed from: b */
        void mo4556b(T data);
    }

    /* renamed from: g */
    public abstract T mo131611g(Object params) throws Throwable;

    @Override // p958t6.InterfaceC40207k
    /* renamed from: c */
    public void mo163350c(final Object params) {
        if (this.f146471b != null) {
            return;
        }
        InterfaceC37869b<T> interfaceC37869bM155840a = C37868a.m155840a(new InterfaceC37870c() { // from class: t6.f
            @Override // p776n4.InterfaceC37870c
            public final Object doInBackground() {
                return this.f146468a.mo131611g(params);
            }
        });
        this.f146471b = interfaceC37869bM155840a;
        interfaceC37869bM155840a.mo155842a(this);
    }

    @Override // p958t6.InterfaceC40207k
    public void cancel() {
        InterfaceC37869b<T> interfaceC37869b = this.f146471b;
        if (interfaceC37869b != null) {
            interfaceC37869b.cancel();
        }
    }

    @Override // p958t6.InterfaceC40207k
    public InterfaceC40209m getParent() {
        return this.f146470a;
    }

    /* renamed from: h */
    public void m163356h(a<T> callback) {
        this.f146473d = callback;
    }

    public AbstractC40203g(InterfaceC40209m taskGroup) {
        this.f146470a = taskGroup;
    }

    @Override // p776n4.InterfaceC37871d
    /* renamed from: a */
    public void mo3996a(AiCallData<T> callData) {
        C40210n.m163365f().m163372h(hashCode() + "");
        T data = callData.getData();
        this.f146472c = data;
        InterfaceC40209m interfaceC40209m = this.f146470a;
        if (interfaceC40209m != null) {
            interfaceC40209m.mo163349b(this, data);
            return;
        }
        a<T> aVar = this.f146473d;
        if (aVar != null) {
            aVar.mo4556b(data);
        }
    }

    @Override // p776n4.InterfaceC37871d
    public void onCancel() {
        C40210n.m163365f().m163372h(hashCode() + "");
        InterfaceC40209m interfaceC40209m = this.f146470a;
        if (interfaceC40209m != null) {
            interfaceC40209m.mo163351d(this);
            return;
        }
        a<T> aVar = this.f146473d;
        if (aVar != null) {
            aVar.mo4555a();
        }
    }
}
