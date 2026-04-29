package retrofit2.adapter.rxjava;

import java.lang.reflect.Type;
import javax.annotation.Nullable;
import p336rx.AbstractC6889h;
import p336rx.C6842e;
import retrofit2.InterfaceC6804d;
import retrofit2.InterfaceC6806e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.adapter.rxjava.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6797f<R> implements InterfaceC6806e<R, Object> {

    /* renamed from: a */
    public final Type f20374a;

    /* renamed from: b */
    @Nullable
    public final AbstractC6889h f20375b;

    /* renamed from: c */
    public final boolean f20376c;

    /* renamed from: d */
    public final boolean f20377d;

    /* renamed from: e */
    public final boolean f20378e;

    /* renamed from: f */
    public final boolean f20379f;

    /* renamed from: g */
    public final boolean f20380g;

    @Override // retrofit2.InterfaceC6806e
    /* renamed from: a */
    public Type mo22233a() {
        return this.f20374a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    @Override // retrofit2.InterfaceC6806e
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo22234b(InterfaceC6804d<R> interfaceC6804d) {
        C6842e.a c6792a;
        AbstractC6889h abstractC6889h;
        C6842e.a c6793b = this.f20376c ? new C6793b(interfaceC6804d) : new C6794c(interfaceC6804d);
        if (!this.f20377d) {
            if (this.f20378e) {
                c6792a = new C6792a(c6793b);
            }
            C6842e c6842eM22606h1 = C6842e.m22606h1(c6793b);
            abstractC6889h = this.f20375b;
            if (abstractC6889h != null) {
                c6842eM22606h1 = c6842eM22606h1.m22926u5(abstractC6889h);
            }
            return !this.f20379f ? c6842eM22606h1.m22680B6() : this.f20380g ? c6842eM22606h1.m22917s6() : c6842eM22606h1;
        }
        c6792a = new C6796e(c6793b);
        c6793b = c6792a;
        C6842e c6842eM22606h12 = C6842e.m22606h1(c6793b);
        abstractC6889h = this.f20375b;
        if (abstractC6889h != null) {
        }
        if (!this.f20379f) {
        }
    }

    public C6797f(Type type, @Nullable AbstractC6889h abstractC6889h, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f20374a = type;
        this.f20375b = abstractC6889h;
        this.f20376c = z9;
        this.f20377d = z10;
        this.f20378e = z11;
        this.f20379f = z12;
        this.f20380g = z13;
    }
}
