package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36232j {

    /* renamed from: a */
    public AbstractC36226d f135480a;

    /* renamed from: b */
    public C36228f f135481b;

    /* renamed from: c */
    public volatile boolean f135482c;

    /* renamed from: d */
    public volatile InterfaceC36236n f135483d;

    /* renamed from: a */
    public void m147606a(InterfaceC36236n interfaceC36236n) {
        if (this.f135483d != null) {
            return;
        }
        synchronized (this) {
            if (this.f135483d != null) {
                return;
            }
            try {
                if (this.f135480a != null) {
                    this.f135483d = interfaceC36236n.getParserForType().mo147485c(this.f135480a, this.f135481b);
                } else {
                    this.f135483d = interfaceC36236n;
                }
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: b */
    public int m147607b() {
        return this.f135482c ? this.f135483d.getSerializedSize() : this.f135480a.size();
    }

    /* renamed from: d */
    public InterfaceC36236n m147609d(InterfaceC36236n interfaceC36236n) {
        InterfaceC36236n interfaceC36236n2 = this.f135483d;
        this.f135483d = interfaceC36236n;
        this.f135480a = null;
        this.f135482c = true;
        return interfaceC36236n2;
    }

    /* renamed from: c */
    public InterfaceC36236n m147608c(InterfaceC36236n interfaceC36236n) {
        m147606a(interfaceC36236n);
        return this.f135483d;
    }
}
