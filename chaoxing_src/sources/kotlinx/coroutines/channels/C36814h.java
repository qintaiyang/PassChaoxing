package kotlinx.coroutines.channels;

import j50.InterfaceC35066i;
import java.util.concurrent.CancellationException;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.AbstractC36777a;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.selects.InterfaceC37199e;
import kotlinx.coroutines.selects.InterfaceC37201g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nChannelCoroutine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChannelCoroutine.kt\nkotlinx/coroutines/channels/ChannelCoroutine\n+ 2 JobSupport.kt\nkotlinx/coroutines/JobSupport\n*L\n1#1,41:1\n706#2,2:42\n706#2,2:44\n706#2,2:46\n*S KotlinDebug\n*F\n+ 1 ChannelCoroutine.kt\nkotlinx/coroutines/channels/ChannelCoroutine\n*L\n21#1:42,2\n26#1:44,2\n32#1:46,2\n*E\n"})
/* renamed from: kotlinx.coroutines.channels.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36814h<E> extends AbstractC36777a<C35487h2> implements InterfaceC36813g<E> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36813g<E> f136797a;

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.InterfaceC36798c2
    public final void cancel(@Nullable CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(cancellationExceptionMessage(), null, this);
        }
        cancelInternal(cancellationException);
    }

    @Override // kotlinx.coroutines.JobSupport
    public void cancelInternal(@NotNull Throwable th2) {
        CancellationException cancellationException$default = JobSupport.toCancellationException$default(this, th2, null, 1, null);
        this.f136797a.cancel(cancellationException$default);
        cancelCoroutine(cancellationException$default);
    }

    @NotNull
    /* renamed from: c */
    public InterfaceC37201g<E, InterfaceC36825s<E>> mo151282c() {
        return this.f136797a.mo151282c();
    }

    @NotNull
    /* renamed from: e */
    public Object mo151188e(E e11) {
        return this.f136797a.mo151188e(e11);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    /* renamed from: f */
    public InterfaceC37199e<C36816j<E>> mo151289f() {
        return this.f136797a.mo151289f();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public boolean isEmpty() {
        return this.f136797a.isEmpty();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public ChannelIterator<E> iterator() {
        return this.f136797a.iterator();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    /* renamed from: k */
    public InterfaceC37199e<E> mo151294k() {
        return this.f136797a.mo151294k();
    }

    @NotNull
    /* renamed from: k0 */
    public final InterfaceC36813g<E> m151493k0() {
        return this.f136797a;
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    /* renamed from: l */
    public Object mo151296l() {
        return this.f136797a.mo151296l();
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    /* renamed from: m */
    public void mo151299m(@NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        this.f136797a.mo151299m(interfaceC39210l);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @InterfaceC35066i
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @InterfaceC36765z0(expression = "receiveCatching().getOrNull()", imports = {}))
    @Nullable
    /* renamed from: n */
    public Object mo151301n(@NotNull InterfaceC35446e<? super E> interfaceC35446e) {
        return this.f136797a.mo151301n(interfaceC35446e);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @Nullable
    /* renamed from: o */
    public Object mo151304o(@NotNull InterfaceC35446e<? super C36816j<? extends E>> interfaceC35446e) {
        Object objMo151304o = this.f136797a.mo151304o(interfaceC35446e);
        C35460b.m143544l();
        return objMo151304o;
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @InterfaceC36765z0(expression = "trySend(element).isSuccess", imports = {}))
    public boolean offer(E e11) {
        return this.f136797a.offer(e11);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @InterfaceC36765z0(expression = "tryReceive().getOrNull()", imports = {}))
    @Nullable
    public E poll() {
        return this.f136797a.poll();
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    /* renamed from: r */
    public boolean mo151190r() {
        return this.f136797a.mo151190r();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* renamed from: s */
    public boolean mo151311s() {
        return this.f136797a.mo151311s();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    /* renamed from: t */
    public InterfaceC37199e<E> mo151314t() {
        return this.f136797a.mo151314t();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @Nullable
    /* renamed from: u */
    public Object mo151317u(@NotNull InterfaceC35446e<? super E> interfaceC35446e) {
        return this.f136797a.mo151317u(interfaceC35446e);
    }

    /* renamed from: w */
    public boolean mo151191w(@Nullable Throwable th2) {
        return this.f136797a.mo151191w(th2);
    }

    @Nullable
    /* renamed from: x */
    public Object mo151192x(E e11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return this.f136797a.mo151192x(e11, interfaceC35446e);
    }

    public C36814h(@NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC36813g<E> interfaceC36813g, boolean z11, boolean z12) {
        super(interfaceC35450i, z11, z12);
        this.f136797a = interfaceC36813g;
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.InterfaceC36798c2
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ void cancel() {
        cancelInternal(new JobCancellationException(cancellationExceptionMessage(), null, this));
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.InterfaceC36798c2
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public final /* synthetic */ boolean cancel(Throwable th2) {
        cancelInternal(new JobCancellationException(cancellationExceptionMessage(), null, this));
        return true;
    }

    @NotNull
    /* renamed from: g */
    public final InterfaceC36813g<E> m151492g() {
        return this;
    }
}
