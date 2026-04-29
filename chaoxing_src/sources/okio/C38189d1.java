package okio;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: okio.d1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38189d1 {

    /* renamed from: a */
    @NotNull
    public static final C38189d1 f140987a = new C38189d1();

    /* renamed from: b */
    public static final int f140988b = 65536;

    /* renamed from: c */
    @NotNull
    public static final C38186c1 f140989c = new C38186c1(new byte[0], 0, 0, false, false);

    /* renamed from: d */
    public static final int f140990d;

    /* renamed from: e */
    @NotNull
    public static final AtomicReference<C38186c1>[] f140991e;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f140990d = iHighestOneBit;
        AtomicReference<C38186c1>[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i11 = 0; i11 < iHighestOneBit; i11++) {
            atomicReferenceArr[i11] = new AtomicReference<>();
        }
        f140991e = atomicReferenceArr;
    }

    @InterfaceC38930o
    /* renamed from: d */
    public static final void m157280d(@NotNull C38186c1 segment) {
        AtomicReference<C38186c1> atomicReferenceM157282a;
        C38186c1 c38186c1;
        C38186c1 andSet;
        C35645f0.m144276p(segment, "segment");
        if (segment.f140982f != null || segment.f140983g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.f140980d || (andSet = (atomicReferenceM157282a = f140987a.m157282a()).getAndSet((c38186c1 = f140989c))) == c38186c1) {
            return;
        }
        int i11 = andSet != null ? andSet.f140979c : 0;
        if (i11 >= f140988b) {
            atomicReferenceM157282a.set(andSet);
            return;
        }
        segment.f140982f = andSet;
        segment.f140978b = 0;
        segment.f140979c = i11 + 8192;
        atomicReferenceM157282a.set(segment);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: e */
    public static final C38186c1 m157281e() {
        AtomicReference<C38186c1> atomicReferenceM157282a = f140987a.m157282a();
        C38186c1 c38186c1 = f140989c;
        C38186c1 andSet = atomicReferenceM157282a.getAndSet(c38186c1);
        if (andSet == c38186c1) {
            return new C38186c1();
        }
        if (andSet == null) {
            atomicReferenceM157282a.set(null);
            return new C38186c1();
        }
        atomicReferenceM157282a.set(andSet.f140982f);
        andSet.f140982f = null;
        andSet.f140979c = 0;
        return andSet;
    }

    /* renamed from: c */
    public final int m157284c() {
        return f140988b;
    }

    /* renamed from: a */
    public final AtomicReference<C38186c1> m157282a() {
        return f140991e[(int) (Thread.currentThread().getId() & (f140990d - 1))];
    }

    /* renamed from: b */
    public final int m157283b() {
        C38186c1 c38186c1 = m157282a().get();
        if (c38186c1 == null) {
            return 0;
        }
        return c38186c1.f140979c;
    }
}
