package iq;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: iq.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C34950b implements InterfaceC34951c {

    /* renamed from: c */
    public static final int f132279c = 9;

    /* renamed from: d */
    public static final int f132280d = 0;

    /* renamed from: a */
    public int f132281a;

    /* renamed from: b */
    public int f132282b;

    public C34950b() {
        this(0, 9);
    }

    public C34950b(int minValue, int maxValue) {
        this.f132281a = minValue;
        this.f132282b = maxValue;
    }

    @Override // iq.InterfaceC34951c
    /* renamed from: a */
    public int mo138817a() {
        return (this.f132282b - this.f132281a) + 1;
    }

    @Override // iq.InterfaceC34951c
    public Object getItem(int index) {
        if (index < 0 || index >= mo138817a()) {
            return 0;
        }
        return Integer.valueOf(this.f132281a + index);
    }

    @Override // iq.InterfaceC34951c
    public int indexOf(Object o11) {
        try {
            return ((Integer) o11).intValue() - this.f132281a;
        } catch (Exception unused) {
            return -1;
        }
    }
}
