package p354t6;

import com.chaoxing.aicommon.async.AiCallData;
import p286n4.C6284a;
import p286n4.InterfaceC6285b;
import p286n4.InterfaceC6286c;
import p286n4.InterfaceC6287d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t6.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7283g<T> implements InterfaceC7287k, InterfaceC6287d<T> {

    /* renamed from: a */
    public final InterfaceC7289m f22806a;

    /* renamed from: b */
    public InterfaceC6285b<T> f22807b;

    /* renamed from: c */
    public T f22808c;

    /* renamed from: d */
    public a<T> f22809d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t6.g$a */
    public interface a<T> {
        /* renamed from: a */
        void m24459a();

        /* renamed from: b */
        void m24460b(T data);
    }

    /* renamed from: g */
    public abstract T m24457g(Object params) throws Throwable;

    @Override // p354t6.InterfaceC7287k
    /* renamed from: c */
    public void mo24449c(final Object params) {
        if (this.f22807b != null) {
            return;
        }
        InterfaceC6285b<T> interfaceC6285bM20988a = C6284a.m20988a(new InterfaceC6286c() { // from class: t6.f
            @Override // p286n4.InterfaceC6286c
            public final Object doInBackground() {
                return this.f22804a.m24457g(params);
            }
        });
        this.f22807b = interfaceC6285bM20988a;
        interfaceC6285bM20988a.mo20990a(this);
    }

    @Override // p354t6.InterfaceC7287k
    public void cancel() {
        InterfaceC6285b<T> interfaceC6285b = this.f22807b;
        if (interfaceC6285b != null) {
            interfaceC6285b.cancel();
        }
    }

    @Override // p354t6.InterfaceC7287k
    public InterfaceC7289m getParent() {
        return this.f22806a;
    }

    /* renamed from: h */
    public void m24458h(a<T> callback) {
        this.f22809d = callback;
    }

    public AbstractC7283g(InterfaceC7289m taskGroup) {
        this.f22806a = taskGroup;
    }

    @Override // p286n4.InterfaceC6287d
    /* renamed from: a */
    public void mo1967a(AiCallData<T> callData) {
        C7290n.m24471f().m24478h(hashCode() + "");
        T data = callData.getData();
        this.f22808c = data;
        InterfaceC7289m interfaceC7289m = this.f22806a;
        if (interfaceC7289m != null) {
            interfaceC7289m.mo24448b(this, data);
            return;
        }
        a<T> aVar = this.f22809d;
        if (aVar != null) {
            aVar.m24460b(data);
        }
    }

    @Override // p286n4.InterfaceC6287d
    public void onCancel() {
        C7290n.m24471f().m24478h(hashCode() + "");
        InterfaceC7289m interfaceC7289m = this.f22806a;
        if (interfaceC7289m != null) {
            interfaceC7289m.mo24450d(this);
            return;
        }
        a<T> aVar = this.f22809d;
        if (aVar != null) {
            aVar.m24459a();
        }
    }
}
