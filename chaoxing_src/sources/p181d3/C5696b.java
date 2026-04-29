package p181d3;

import zu.a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d3.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5696b implements a {

    /* renamed from: a */
    public int f17715a;

    /* renamed from: b */
    public int f17716b;

    /* renamed from: a */
    public int m19184a() {
        return (this.f17716b - this.f17715a) + 1;
    }

    public Object getItem(int i9) {
        if (i9 < 0 || i9 >= m19184a()) {
            return 0;
        }
        return Integer.valueOf(this.f17715a + i9);
    }

    public int indexOf(Object obj) {
        try {
            return ((Integer) obj).intValue() - this.f17715a;
        } catch (Exception unused) {
            return -1;
        }
    }

    public C5696b(int i9, int i10) {
        this.f17715a = i9;
        this.f17716b = i10;
    }
}
