package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.AbstractC35442a;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.selects.InterfaceC37197c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.o2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37112o2 extends AbstractC35442a implements InterfaceC36798c2 {

    /* renamed from: a */
    @NotNull
    public static final C37112o2 f137306a = new C37112o2();

    /* renamed from: b */
    @NotNull
    public static final String f137307b = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited";

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = f137307b)
    public void cancel(@Nullable CancellationException cancellationException) {
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @Nullable
    public InterfaceC36798c2 getParent() {
        return null;
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = f137307b)
    @NotNull
    public InterfaceC37014g1 invokeOnCompletion(@NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        return C37117p2.f137308a;
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    public boolean isActive() {
        return true;
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    public boolean isCancelled() {
        return false;
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    public boolean isCompleted() {
        return false;
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = f137307b)
    public boolean start() {
        return false;
    }

    public C37112o2() {
        super(InterfaceC36798c2.f136715y0);
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = f137307b)
    @NotNull
    public InterfaceC37221u attachChild(@NotNull InterfaceC37229w interfaceC37229w) {
        return C37117p2.f137308a;
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ boolean cancel(Throwable th2) {
        return false;
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = f137307b)
    @NotNull
    public CancellationException getCancellationException() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @NotNull
    public InterfaceC37197c getOnJoin() {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = f137307b)
    @NotNull
    public InterfaceC37014g1 invokeOnCompletion(boolean z11, boolean z12, @NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        return C37117p2.f137308a;
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = f137307b)
    @Nullable
    public Object join(@NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @NotNull
    public String toString() {
        return "NonCancellable";
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ void cancel() {
        cancel((CancellationException) null);
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @NotNull
    public InterfaceC36625m<InterfaceC36798c2> getChildren() {
        return SequencesKt__SequencesKt.m149285l();
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    @NotNull
    public InterfaceC36798c2 plus(@NotNull InterfaceC36798c2 interfaceC36798c2) {
        return InterfaceC36798c2.a.m151170j(this, interfaceC36798c2);
    }

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = f137307b)
    /* renamed from: l0 */
    public static /* synthetic */ void m152707l0() {
    }

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = f137307b)
    /* renamed from: m0 */
    public static /* synthetic */ void m152708m0() {
    }

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = f137307b)
    /* renamed from: n0 */
    public static /* synthetic */ void m152709n0() {
    }

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = f137307b)
    /* renamed from: o0 */
    public static /* synthetic */ void m152710o0() {
    }

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = f137307b)
    /* renamed from: p0 */
    public static /* synthetic */ void m152711p0() {
    }

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = f137307b)
    /* renamed from: q0 */
    public static /* synthetic */ void m152712q0() {
    }
}
