package kotlin.random;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nXorWowRandom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XorWowRandom.kt\nkotlin/random/XorWowRandom\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1#2:61\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class XorWowRandom extends Random implements Serializable {

    @NotNull
    private static final C35714a Companion = new C35714a(null);
    private static final long serialVersionUID = 0;
    private int addend;

    /* renamed from: v */
    private int f133770v;

    /* renamed from: w */
    private int f133771w;

    /* renamed from: x */
    private int f133772x;

    /* renamed from: y */
    private int f133773y;

    /* renamed from: z */
    private int f133774z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.random.XorWowRandom$a */
    public static final class C35714a {
        public /* synthetic */ C35714a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C35714a() {
        }
    }

    public XorWowRandom(int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f133772x = i11;
        this.f133773y = i12;
        this.f133774z = i13;
        this.f133771w = i14;
        this.f133770v = i15;
        this.addend = i16;
        if ((i11 | i12 | i13 | i14 | i15) == 0) {
            throw new IllegalArgumentException("Initial state must have at least one non-zero element.");
        }
        for (int i17 = 0; i17 < 64; i17++) {
            nextInt();
        }
    }

    @Override // kotlin.random.Random
    public int nextInt() {
        int i11 = this.f133772x;
        int i12 = i11 ^ (i11 >>> 2);
        this.f133772x = this.f133773y;
        this.f133773y = this.f133774z;
        this.f133774z = this.f133771w;
        int i13 = this.f133770v;
        this.f133771w = i13;
        int i14 = ((i12 ^ (i12 << 1)) ^ i13) ^ (i13 << 4);
        this.f133770v = i14;
        int i15 = this.addend + 362437;
        this.addend = i15;
        return i14 + i15;
    }

    @Override // kotlin.random.Random
    public int nextBits(int i11) {
        return C35718d.m144764j(nextInt(), i11);
    }

    public XorWowRandom(int i11, int i12) {
        this(i11, i12, 0, 0, ~i11, (i11 << 10) ^ (i12 >>> 4));
    }
}
