package kotlinx.coroutines.channels;

import j50.InterfaceC35066i;
import java.util.concurrent.CancellationException;
import kotlin.C35328a1;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.InterfaceC37170s1;
import kotlinx.coroutines.InterfaceC37238y0;
import kotlinx.coroutines.internal.C37061o0;
import kotlinx.coroutines.selects.InterfaceC37199e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface ReceiveChannel<E> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class DefaultImpls {
        /* renamed from: b */
        public static /* synthetic */ void m151457b(ReceiveChannel receiveChannel, CancellationException cancellationException, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i11 & 1) != 0) {
                cancellationException = null;
            }
            receiveChannel.cancel(cancellationException);
        }

        /* renamed from: c */
        public static /* synthetic */ boolean m151458c(ReceiveChannel receiveChannel, Throwable th2, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i11 & 1) != 0) {
                th2 = null;
            }
            return receiveChannel.cancel(th2);
        }

        @NotNull
        /* renamed from: d */
        public static <E> InterfaceC37199e<E> m151459d(@NotNull ReceiveChannel<? extends E> receiveChannel) {
            C35645f0.m144274n(receiveChannel, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel<E of kotlinx.coroutines.channels.ReceiveChannel>");
            return ((BufferedChannel) receiveChannel).mo151294k();
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @InterfaceC35066i
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @InterfaceC36765z0(expression = "receiveCatching().getOrNull()", imports = {}))
        @Nullable
        /* renamed from: i */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static <E> Object m151464i(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull InterfaceC35446e<? super E> interfaceC35446e) throws Throwable {
            ReceiveChannel$receiveOrNull$1 receiveChannel$receiveOrNull$1;
            Object objMo151304o;
            if (interfaceC35446e instanceof ReceiveChannel$receiveOrNull$1) {
                receiveChannel$receiveOrNull$1 = (ReceiveChannel$receiveOrNull$1) interfaceC35446e;
                int i11 = receiveChannel$receiveOrNull$1.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    receiveChannel$receiveOrNull$1.label = i11 - Integer.MIN_VALUE;
                } else {
                    receiveChannel$receiveOrNull$1 = new ReceiveChannel$receiveOrNull$1(interfaceC35446e);
                }
            }
            Object obj = receiveChannel$receiveOrNull$1.result;
            Object objM143544l = C35460b.m143544l();
            int i12 = receiveChannel$receiveOrNull$1.label;
            if (i12 == 0) {
                C35328a1.m140697n(obj);
                receiveChannel$receiveOrNull$1.label = 1;
                objMo151304o = receiveChannel.mo151304o(receiveChannel$receiveOrNull$1);
                if (objMo151304o == objM143544l) {
                    return objM143544l;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C35328a1.m140697n(obj);
                objMo151304o = ((C36816j) obj).m151516o();
            }
            return C36816j.m151509h(objMo151304o);
        }

        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @InterfaceC36765z0(expression = "tryReceive().getOrNull()", imports = {}))
        @Nullable
        /* renamed from: h */
        public static <E> E m151463h(@NotNull ReceiveChannel<? extends E> receiveChannel) throws Throwable {
            Object objMo151296l = receiveChannel.mo151296l();
            if (C36816j.m151514m(objMo151296l)) {
                return (E) C36816j.m151510i(objMo151296l);
            }
            Throwable thM151507f = C36816j.m151507f(objMo151296l);
            if (thM151507f == null) {
                return null;
            }
            throw C37061o0.m152539o(thM151507f);
        }

        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in favor of onReceiveCatching extension", replaceWith = @InterfaceC36765z0(expression = "onReceiveCatching", imports = {}))
        /* renamed from: e */
        public static /* synthetic */ void m151460e() {
        }

        @InterfaceC37238y0
        /* renamed from: f */
        public static /* synthetic */ void m151461f() {
        }

        @InterfaceC37170s1
        /* renamed from: g */
        public static /* synthetic */ void m151462g() {
        }
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* synthetic */ void cancel();

    void cancel(@Nullable CancellationException cancellationException);

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* synthetic */ boolean cancel(Throwable th2);

    @NotNull
    /* renamed from: f */
    InterfaceC37199e<C36816j<E>> mo151289f();

    boolean isEmpty();

    @NotNull
    ChannelIterator<E> iterator();

    @NotNull
    /* renamed from: k */
    InterfaceC37199e<E> mo151294k();

    @NotNull
    /* renamed from: l */
    Object mo151296l();

    @InterfaceC35066i
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @InterfaceC36765z0(expression = "receiveCatching().getOrNull()", imports = {}))
    @Nullable
    /* renamed from: n */
    Object mo151301n(@NotNull InterfaceC35446e<? super E> interfaceC35446e);

    @Nullable
    /* renamed from: o */
    Object mo151304o(@NotNull InterfaceC35446e<? super C36816j<? extends E>> interfaceC35446e);

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @InterfaceC36765z0(expression = "tryReceive().getOrNull()", imports = {}))
    @Nullable
    E poll();

    /* renamed from: s */
    boolean mo151311s();

    @NotNull
    /* renamed from: t */
    InterfaceC37199e<E> mo151314t();

    @Nullable
    /* renamed from: u */
    Object mo151317u(@NotNull InterfaceC35446e<? super E> interfaceC35446e);
}
