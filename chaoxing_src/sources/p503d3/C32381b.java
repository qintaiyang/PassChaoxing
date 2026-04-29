package p503d3;

import p1169zu.InterfaceC41991a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d3.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32381b implements InterfaceC41991a {

    /* renamed from: a */
    public int f125373a;

    /* renamed from: b */
    public int f125374b;

    @Override // p1169zu.InterfaceC41991a
    /* renamed from: a */
    public int mo131939a() {
        return (this.f125374b - this.f125373a) + 1;
    }

    @Override // p1169zu.InterfaceC41991a
    public Object getItem(int i11) {
        if (i11 < 0 || i11 >= mo131939a()) {
            return 0;
        }
        return Integer.valueOf(this.f125373a + i11);
    }

    @Override // p1169zu.InterfaceC41991a
    public int indexOf(Object obj) {
        try {
            return ((Integer) obj).intValue() - this.f125373a;
        } catch (Exception unused) {
            return -1;
        }
    }

    public C32381b(int i11, int i12) {
        this.f125373a = i11;
        this.f125374b = i12;
    }
}
