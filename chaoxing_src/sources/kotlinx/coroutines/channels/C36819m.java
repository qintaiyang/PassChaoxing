package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.coroutines.InterfaceC35446e;
import kotlinx.coroutines.InterfaceC37127r2;
import kotlinx.coroutines.selects.InterfaceC37201g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35700o(level = DeprecationLevel.WARNING, message = "ConflatedBroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
@InterfaceC37127r2
/* renamed from: kotlinx.coroutines.channels.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36819m<E> implements InterfaceC36810d<E> {

    /* renamed from: a */
    @NotNull
    public final BroadcastChannelImpl<E> f136805a;

    public C36819m(BroadcastChannelImpl<E> broadcastChannelImpl) {
        this.f136805a = broadcastChannelImpl;
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36810d
    public void cancel(@Nullable CancellationException cancellationException) {
        this.f136805a.cancel(cancellationException);
    }

    /* renamed from: a */
    public final E m151603a() {
        return this.f136805a.m151183K1();
    }

    @Nullable
    /* renamed from: b */
    public final E m151604b() {
        return this.f136805a.m151184M1();
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    @NotNull
    /* renamed from: c */
    public InterfaceC37201g<E, InterfaceC36825s<E>> mo151282c() {
        return this.f136805a.mo151282c();
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36810d
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility only")
    public /* synthetic */ boolean cancel(Throwable th2) {
        return this.f136805a.cancel(th2);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36810d
    @NotNull
    /* renamed from: d */
    public ReceiveChannel<E> mo151187d() {
        return this.f136805a.mo151187d();
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    @NotNull
    /* renamed from: e */
    public Object mo151188e(E e11) {
        return this.f136805a.mo151188e(e11);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    /* renamed from: m */
    public void mo151299m(@NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        this.f136805a.mo151299m(interfaceC39210l);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @InterfaceC36765z0(expression = "trySend(element).isSuccess", imports = {}))
    public boolean offer(E e11) {
        return this.f136805a.offer(e11);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    /* renamed from: r */
    public boolean mo151190r() {
        return this.f136805a.mo151190r();
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    /* renamed from: w */
    public boolean mo151191w(@Nullable Throwable th2) {
        return this.f136805a.mo151191w(th2);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    @Nullable
    /* renamed from: x */
    public Object mo151192x(E e11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return this.f136805a.mo151192x(e11, interfaceC35446e);
    }

    public C36819m() {
        this(new BroadcastChannelImpl(-1));
    }

    public C36819m(E e11) {
        this();
        mo151188e(e11);
    }
}
