package l70;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l70.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37397g implements Cloneable {

    /* renamed from: a */
    public long f138024a;

    /* renamed from: b */
    public float f138025b = 1.0f;

    /* renamed from: c */
    public long f138026c;

    /* renamed from: a */
    public void m153658a(float f11) {
        if (this.f138025b != f11) {
            this.f138025b = f11;
            this.f138026c = (long) (this.f138024a * f11);
        }
    }

    /* renamed from: b */
    public void m153659b(long j11) {
        this.f138024a = j11;
        this.f138026c = (long) (j11 * this.f138025b);
    }

    public C37397g(long j11) {
        this.f138024a = j11;
        this.f138026c = j11;
    }
}
