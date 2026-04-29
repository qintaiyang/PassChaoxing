package kotlinx.coroutines.channels;

import j50.InterfaceC35066i;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.coroutines.InterfaceC35446e;
import kotlinx.coroutines.channels.InterfaceC36825s;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.internal.C37069s0;
import kotlinx.coroutines.selects.InterfaceC37199e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.channels.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36813g<E> extends InterfaceC36825s<E>, ReceiveChannel<E> {

    /* renamed from: A0 */
    public static final int f136782A0 = Integer.MAX_VALUE;

    /* renamed from: B0 */
    public static final int f136783B0 = 0;

    /* renamed from: D0 */
    public static final int f136784D0 = -1;

    /* renamed from: E0 */
    public static final int f136785E0 = -2;

    /* renamed from: F0 */
    public static final int f136786F0 = -3;

    /* renamed from: G0 */
    @NotNull
    public static final String f136787G0 = "kotlinx.coroutines.channels.defaultBuffer";

    /* renamed from: z0 */
    @NotNull
    public static final b f136788z0 = b.f136789a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.channels.g$b */
    public static final class b {

        /* renamed from: b */
        public static final int f136790b = Integer.MAX_VALUE;

        /* renamed from: c */
        public static final int f136791c = 0;

        /* renamed from: d */
        public static final int f136792d = -1;

        /* renamed from: e */
        public static final int f136793e = -2;

        /* renamed from: f */
        public static final int f136794f = -3;

        /* renamed from: g */
        @NotNull
        public static final String f136795g = "kotlinx.coroutines.channels.defaultBuffer";

        /* renamed from: a */
        public static final /* synthetic */ b f136789a = new b();

        /* renamed from: h */
        public static final int f136796h = C37069s0.m152566b("kotlinx.coroutines.channels.defaultBuffer", 64, 1, 2147483646);

        /* renamed from: a */
        public final int m151491a() {
            return f136796h;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.channels.g$a */
    public static final class a {
        @NotNull
        /* renamed from: b */
        public static <E> InterfaceC37199e<E> m151487b(@NotNull InterfaceC36813g<E> interfaceC36813g) {
            return ReceiveChannel.DefaultImpls.m151459d(interfaceC36813g);
        }

        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @InterfaceC36765z0(expression = "trySend(element).isSuccess", imports = {}))
        /* renamed from: c */
        public static <E> boolean m151488c(@NotNull InterfaceC36813g<E> interfaceC36813g, E e11) {
            return InterfaceC36825s.a.m151614c(interfaceC36813g, e11);
        }

        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @InterfaceC36765z0(expression = "tryReceive().getOrNull()", imports = {}))
        @Nullable
        /* renamed from: d */
        public static <E> E m151489d(@NotNull InterfaceC36813g<E> interfaceC36813g) {
            return (E) ReceiveChannel.DefaultImpls.m151463h(interfaceC36813g);
        }

        @InterfaceC35066i
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @InterfaceC36765z0(expression = "receiveCatching().getOrNull()", imports = {}))
        @Nullable
        /* renamed from: e */
        public static <E> Object m151490e(@NotNull InterfaceC36813g<E> interfaceC36813g, @NotNull InterfaceC35446e<? super E> interfaceC35446e) {
            return ReceiveChannel.DefaultImpls.m151464i(interfaceC36813g, interfaceC35446e);
        }
    }
}
