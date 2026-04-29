package retrofit2.adapter.rxjava;

import java.lang.reflect.Type;
import javax.annotation.Nullable;
import p933rx.AbstractC39672h;
import p933rx.C39625e;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39532e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.adapter.rxjava.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39523f<R> implements InterfaceC39532e<R, Object> {

    /* renamed from: a */
    public final Type f143360a;

    /* renamed from: b */
    @Nullable
    public final AbstractC39672h f143361b;

    /* renamed from: c */
    public final boolean f143362c;

    /* renamed from: d */
    public final boolean f143363d;

    /* renamed from: e */
    public final boolean f143364e;

    /* renamed from: f */
    public final boolean f143365f;

    /* renamed from: g */
    public final boolean f143366g;

    @Override // retrofit2.InterfaceC39532e
    /* renamed from: a */
    public Type mo135157a() {
        return this.f143360a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    @Override // retrofit2.InterfaceC39532e
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo135158b(InterfaceC39530d<R> interfaceC39530d) {
        C39625e.a c39518a;
        AbstractC39672h abstractC39672h;
        C39625e.a c39519b = this.f143362c ? new C39519b(interfaceC39530d) : new C39520c(interfaceC39530d);
        if (!this.f143363d) {
            if (this.f143364e) {
                c39518a = new C39518a(c39519b);
            }
            C39625e c39625eM161052h1 = C39625e.m161052h1(c39519b);
            abstractC39672h = this.f143361b;
            if (abstractC39672h != null) {
                c39625eM161052h1 = c39625eM161052h1.m161372u5(abstractC39672h);
            }
            return !this.f143365f ? c39625eM161052h1.m161126B6() : this.f143366g ? c39625eM161052h1.m161363s6() : c39625eM161052h1;
        }
        c39518a = new C39522e(c39519b);
        c39519b = c39518a;
        C39625e c39625eM161052h12 = C39625e.m161052h1(c39519b);
        abstractC39672h = this.f143361b;
        if (abstractC39672h != null) {
        }
        if (!this.f143365f) {
        }
    }

    public C39523f(Type type, @Nullable AbstractC39672h abstractC39672h, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.f143360a = type;
        this.f143361b = abstractC39672h;
        this.f143362c = z11;
        this.f143363d = z12;
        this.f143364e = z13;
        this.f143365f = z14;
        this.f143366g = z15;
    }
}
