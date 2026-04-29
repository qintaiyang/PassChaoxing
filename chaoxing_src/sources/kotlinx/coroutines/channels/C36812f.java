package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.AbstractC36777a;
import kotlinx.coroutines.C37095l0;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.channels.InterfaceC36825s;
import kotlinx.coroutines.selects.InterfaceC37201g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nBroadcast.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Broadcast.kt\nkotlinx/coroutines/channels/BroadcastCoroutine\n+ 2 JobSupport.kt\nkotlinx/coroutines/JobSupport\n*L\n1#1,202:1\n706#2,2:203\n706#2,2:205\n*S KotlinDebug\n*F\n+ 1 Broadcast.kt\nkotlinx/coroutines/channels/BroadcastCoroutine\n*L\n152#1:203,2\n157#1:205,2\n*E\n"})
/* renamed from: kotlinx.coroutines.channels.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36812f<E> extends AbstractC36777a<C35487h2> implements InterfaceC36823q<E>, InterfaceC36810d<E> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36810d<E> f136781a;

    public C36812f(@NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC36810d<E> interfaceC36810d, boolean z11) {
        super(interfaceC35450i, false, z11);
        this.f136781a = interfaceC36810d;
        initParentJob((InterfaceC36798c2) interfaceC35450i.get(InterfaceC36798c2.f136715y0));
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.InterfaceC36798c2
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public final /* synthetic */ boolean cancel(Throwable th2) {
        if (th2 == null) {
            th2 = new JobCancellationException(cancellationExceptionMessage(), null, this);
        }
        cancelInternal(th2);
        return true;
    }

    @Override // kotlinx.coroutines.JobSupport
    public void cancelInternal(@NotNull Throwable th2) {
        CancellationException cancellationException$default = JobSupport.toCancellationException$default(this, th2, null, 1, null);
        this.f136781a.cancel(cancellationException$default);
        cancelCoroutine(cancellationException$default);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    @NotNull
    /* renamed from: c */
    public InterfaceC37201g<E, InterfaceC36825s<E>> mo151282c() {
        return this.f136781a.mo151282c();
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36810d
    @NotNull
    /* renamed from: d */
    public ReceiveChannel<E> mo151187d() {
        return this.f136781a.mo151187d();
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    @NotNull
    /* renamed from: e */
    public Object mo151188e(E e11) {
        return this.f136781a.mo151188e(e11);
    }

    @NotNull
    /* renamed from: k0 */
    public final InterfaceC36810d<E> m151484k0() {
        return this.f136781a;
    }

    @Override // kotlinx.coroutines.AbstractC36777a
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public void onCompleted(@NotNull C35487h2 c35487h2) {
        InterfaceC36825s.a.m151612a(this.f136781a, null, 1, null);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    /* renamed from: m */
    public void mo151299m(@NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        this.f136781a.mo151299m(interfaceC39210l);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @InterfaceC36765z0(expression = "trySend(element).isSuccess", imports = {}))
    public boolean offer(E e11) {
        return this.f136781a.offer(e11);
    }

    @Override // kotlinx.coroutines.AbstractC36777a
    public void onCancelled(@NotNull Throwable th2, boolean z11) {
        if (this.f136781a.mo151191w(th2) || z11) {
            return;
        }
        C37095l0.m152673b(getContext(), th2);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    /* renamed from: r */
    public boolean mo151190r() {
        return this.f136781a.mo151190r();
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    /* renamed from: w */
    public boolean mo151191w(@Nullable Throwable th2) {
        boolean zMo151191w = this.f136781a.mo151191w(th2);
        start();
        return zMo151191w;
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    @Nullable
    /* renamed from: x */
    public Object mo151192x(E e11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return this.f136781a.mo151192x(e11, interfaceC35446e);
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.InterfaceC36798c2
    public final void cancel(@Nullable CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(cancellationExceptionMessage(), null, this);
        }
        cancelInternal(cancellationException);
    }

    @Override // kotlinx.coroutines.AbstractC36777a, kotlinx.coroutines.JobSupport, kotlinx.coroutines.InterfaceC36798c2
    public boolean isActive() {
        return super.isActive();
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36823q
    @NotNull
    /* renamed from: g */
    public InterfaceC36825s<E> mo151483g() {
        return this;
    }
}
