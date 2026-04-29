package kotlinx.coroutines.internal;

import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.AbstractC37102m2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.InterfaceC37014g1;
import kotlinx.coroutines.InterfaceC37109o;
import kotlinx.coroutines.InterfaceC37230w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nMainDispatchers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainDispatchers.kt\nkotlinx/coroutines/internal/MissingMainCoroutineDispatcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"})
/* renamed from: kotlinx.coroutines.internal.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37039d0 extends AbstractC37102m2 implements InterfaceC37230w0 {

    /* renamed from: a */
    @Nullable
    public final Throwable f137192a;

    /* renamed from: b */
    @Nullable
    public final String f137193b;

    public /* synthetic */ C37039d0(Throwable th2, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(th2, (i11 & 2) != 0 ? null : str);
    }

    public C37039d0(@Nullable Throwable th2, @Nullable String str) {
        this.f137192a = th2;
        this.f137193b = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* renamed from: o0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Void m152451o0() {
        String str;
        if (this.f137192a == null) {
            C37037c0.m152447e();
            throw new KotlinNothingValueException();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Module with the Main dispatcher had failed to initialize");
        String str2 = this.f137193b;
        if (str2 != null) {
            str = ". " + str2;
            if (str == null) {
                str = "";
            }
        }
        sb2.append(str);
        throw new IllegalStateException(sb2.toString(), this.f137192a);
    }

    @Override // kotlinx.coroutines.AbstractC37102m2, kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Dispatchers.Main[missing");
        if (this.f137192a != null) {
            str = ", cause=" + this.f137192a;
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(']');
        return sb2.toString();
    }

    @Override // kotlinx.coroutines.InterfaceC37230w0
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    @Nullable
    public Object delay(long j11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return InterfaceC37230w0.a.m153174a(this, j11, interfaceC35446e);
    }

    @Override // kotlinx.coroutines.InterfaceC37230w0
    @NotNull
    public InterfaceC37014g1 invokeOnTimeout(long j11, @NotNull Runnable runnable, @NotNull InterfaceC35450i interfaceC35450i) {
        m152451o0();
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public boolean isDispatchNeeded(@NotNull InterfaceC35450i interfaceC35450i) {
        m152451o0();
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.AbstractC37102m2, kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public CoroutineDispatcher limitedParallelism(int i11) {
        m152451o0();
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    /* renamed from: n0, reason: merged with bridge method [inline-methods] */
    public Void dispatch(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Runnable runnable) {
        m152451o0();
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.InterfaceC37230w0
    @NotNull
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public Void scheduleResumeAfterDelay(long j11, @NotNull InterfaceC37109o<? super C35487h2> interfaceC37109o) {
        m152451o0();
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.AbstractC37102m2
    @NotNull
    /* renamed from: l0 */
    public AbstractC37102m2 mo151094l0() {
        return this;
    }
}
