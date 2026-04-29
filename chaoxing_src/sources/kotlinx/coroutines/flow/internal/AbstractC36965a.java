package kotlinx.coroutines.flow.internal;

import java.util.Arrays;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.flow.InterfaceC36991u;
import kotlinx.coroutines.flow.internal.AbstractC36967c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAbstractSharedFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractSharedFlow.kt\nkotlinx/coroutines/flow/internal/AbstractSharedFlow\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,132:1\n28#2,4:133\n28#2,4:138\n28#2,4:144\n20#3:137\n20#3:142\n20#3:148\n1#4:143\n13579#5,2:149\n*S KotlinDebug\n*F\n+ 1 AbstractSharedFlow.kt\nkotlinx/coroutines/flow/internal/AbstractSharedFlow\n*L\n30#1:133,4\n45#1:138,4\n76#1:144,4\n30#1:137\n45#1:142\n76#1:148\n95#1:149,2\n*E\n"})
/* renamed from: kotlinx.coroutines.flow.internal.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36965a<S extends AbstractC36967c<?>> {

    /* renamed from: a */
    @Nullable
    public S[] f137118a;

    /* renamed from: b */
    public int f137119b;

    /* renamed from: c */
    public int f137120c;

    /* renamed from: d */
    @Nullable
    public C36979o f137121d;

    @NotNull
    /* renamed from: f */
    public final InterfaceC36991u<Integer> m152266f() {
        C36979o c36979o;
        synchronized (this) {
            c36979o = this.f137121d;
            if (c36979o == null) {
                c36979o = new C36979o(this.f137119b);
                this.f137121d = c36979o;
            }
        }
        return c36979o;
    }

    @NotNull
    /* renamed from: h */
    public final S m152267h() {
        S s11;
        C36979o c36979o;
        synchronized (this) {
            try {
                S[] sArr = this.f137118a;
                if (sArr == null) {
                    sArr = (S[]) mo152056j(2);
                    this.f137118a = sArr;
                } else if (this.f137119b >= sArr.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(sArr, sArr.length * 2);
                    C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
                    this.f137118a = (S[]) ((AbstractC36967c[]) objArrCopyOf);
                    sArr = (S[]) ((AbstractC36967c[]) objArrCopyOf);
                }
                int i11 = this.f137120c;
                do {
                    s11 = sArr[i11];
                    if (s11 == null) {
                        s11 = (S) mo152055i();
                        sArr[i11] = s11;
                    }
                    i11++;
                    if (i11 >= sArr.length) {
                        i11 = 0;
                    }
                    C35645f0.m144274n(s11, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!s11.mo152272a(this));
                this.f137120c = i11;
                this.f137119b++;
                c36979o = this.f137121d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c36979o != null) {
            c36979o.m152283d0(1);
        }
        return s11;
    }

    @NotNull
    /* renamed from: i */
    public abstract S mo152055i();

    @NotNull
    /* renamed from: j */
    public abstract S[] mo152056j(int i11);

    /* renamed from: l */
    public final void m152269l(@NotNull S s11) {
        C36979o c36979o;
        int i11;
        InterfaceC35446e<C35487h2>[] interfaceC35446eArrMo152273b;
        synchronized (this) {
            try {
                int i12 = this.f137119b - 1;
                this.f137119b = i12;
                c36979o = this.f137121d;
                if (i12 == 0) {
                    this.f137120c = 0;
                }
                C35645f0.m144274n(s11, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                interfaceC35446eArrMo152273b = s11.mo152273b(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (InterfaceC35446e<C35487h2> interfaceC35446e : interfaceC35446eArrMo152273b) {
            if (interfaceC35446e != null) {
                Result.C35324a c35324a = Result.Companion;
                interfaceC35446e.resumeWith(Result.m170506constructorimpl(C35487h2.f133515a));
            }
        }
        if (c36979o != null) {
            c36979o.m152283d0(-1);
        }
    }

    /* renamed from: m */
    public final int m152270m() {
        return this.f137119b;
    }

    @Nullable
    /* renamed from: n */
    public final S[] m152271n() {
        return this.f137118a;
    }

    /* renamed from: k */
    public final void m152268k(@NotNull InterfaceC39210l<? super S, C35487h2> interfaceC39210l) {
        AbstractC36967c[] abstractC36967cArr;
        if (this.f137119b != 0 && (abstractC36967cArr = this.f137118a) != null) {
            for (AbstractC36967c abstractC36967c : abstractC36967cArr) {
                if (abstractC36967c != null) {
                    interfaceC39210l.invoke(abstractC36967c);
                }
            }
        }
    }
}
