package kotlinx.coroutines.channels;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36762y0;
import kotlin.Pair;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.InterfaceC37127r2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* renamed from: kotlinx.coroutines.channels.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36818l {

    /* renamed from: a */
    @NotNull
    public static final String f136804a = "Channel was closed";

    @InterfaceC36762y0
    @NotNull
    /* renamed from: J */
    public static final <E, R> ReceiveChannel<R> m151542J(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC39214p<? super E, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p) {
        return ChannelsKt__DeprecatedKt.m151389E(receiveChannel, interfaceC35450i, interfaceC39214p);
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: L */
    public static final <E, R> ReceiveChannel<R> m151544L(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC39215q<? super Integer, ? super E, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39215q) {
        return ChannelsKt__DeprecatedKt.m151391G(receiveChannel, interfaceC35450i, interfaceC39215q);
    }

    @InterfaceC36762y0
    /* renamed from: b */
    public static final void m151561b(@NotNull ReceiveChannel<?> receiveChannel, @Nullable Throwable th2) {
        ChannelsKt__Channels_commonKt.m151375a(receiveChannel, th2);
    }

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
    @InterfaceC37127r2
    /* renamed from: c */
    public static final <E, R> R m151563c(@NotNull InterfaceC36810d<E> interfaceC36810d, @NotNull InterfaceC39210l<? super ReceiveChannel<? extends E>, ? extends R> interfaceC39210l) {
        return (R) ChannelsKt__Channels_commonKt.m151376b(interfaceC36810d, interfaceC39210l);
    }

    /* renamed from: d */
    public static final <E, R> R m151565d(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull InterfaceC39210l<? super ReceiveChannel<? extends E>, ? extends R> interfaceC39210l) {
        return (R) ChannelsKt__Channels_commonKt.m151377c(receiveChannel, interfaceC39210l);
    }

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
    @Nullable
    /* renamed from: e */
    public static final <E> Object m151567e(@NotNull InterfaceC36810d<E> interfaceC36810d, @NotNull InterfaceC39210l<? super E, C35487h2> interfaceC39210l, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ChannelsKt__Channels_commonKt.m151378d(interfaceC36810d, interfaceC39210l, interfaceC35446e);
    }

    @InterfaceC36762y0
    @Nullable
    /* renamed from: e0 */
    public static final <E, C extends InterfaceC36825s<? super E>> Object m151568e0(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c11, @NotNull InterfaceC35446e<? super C> interfaceC35446e) {
        return ChannelsKt__DeprecatedKt.m151407W(receiveChannel, c11, interfaceC35446e);
    }

    @Nullable
    /* renamed from: f */
    public static final <E> Object m151569f(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull InterfaceC39210l<? super E, C35487h2> interfaceC39210l, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ChannelsKt__Channels_commonKt.m151379e(receiveChannel, interfaceC39210l, interfaceC35446e);
    }

    @InterfaceC36762y0
    @Nullable
    /* renamed from: f0 */
    public static final <E, C extends Collection<? super E>> Object m151570f0(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c11, @NotNull InterfaceC35446e<? super C> interfaceC35446e) {
        return ChannelsKt__DeprecatedKt.m151408X(receiveChannel, c11, interfaceC35446e);
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: g */
    public static final InterfaceC39210l<Throwable, C35487h2> m151571g(@NotNull ReceiveChannel<?> receiveChannel) {
        return ChannelsKt__DeprecatedKt.m151413b(receiveChannel);
    }

    @Nullable
    /* renamed from: g0 */
    public static final <E> Object m151572g0(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull InterfaceC35446e<? super List<? extends E>> interfaceC35446e) {
        return ChannelsKt__Channels_commonKt.m151384j(receiveChannel, interfaceC35446e);
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: h */
    public static final InterfaceC39210l<Throwable, C35487h2> m151573h(@NotNull ReceiveChannel<?>... receiveChannelArr) {
        return ChannelsKt__DeprecatedKt.m151415c(receiveChannelArr);
    }

    @InterfaceC36762y0
    @Nullable
    /* renamed from: h0 */
    public static final <K, V, M extends Map<? super K, ? super V>> Object m151574h0(@NotNull ReceiveChannel<? extends Pair<? extends K, ? extends V>> receiveChannel, @NotNull M m11, @NotNull InterfaceC35446e<? super M> interfaceC35446e) {
        return ChannelsKt__DeprecatedKt.m151409Y(receiveChannel, m11, interfaceC35446e);
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: k */
    public static final <E, K> ReceiveChannel<E> m151579k(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC39214p<? super E, ? super InterfaceC35446e<? super K>, ? extends Object> interfaceC39214p) {
        return ChannelsKt__DeprecatedKt.m151421f(receiveChannel, interfaceC35450i, interfaceC39214p);
    }

    @InterfaceC36762y0
    @Nullable
    /* renamed from: k0 */
    public static final <E> Object m151580k0(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull InterfaceC35446e<? super Set<E>> interfaceC35446e) {
        return ChannelsKt__DeprecatedKt.m151414b0(receiveChannel, interfaceC35446e);
    }

    @NotNull
    /* renamed from: m0 */
    public static final <E> Object m151584m0(@NotNull InterfaceC36825s<? super E> interfaceC36825s, E e11) {
        return ChannelsKt__ChannelsKt.m151374b(interfaceC36825s, e11);
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: q0 */
    public static final <E, R, V> ReceiveChannel<V> m151592q0(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull ReceiveChannel<? extends R> receiveChannel2, @NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC39214p<? super E, ? super R, ? extends V> interfaceC39214p) {
        return ChannelsKt__DeprecatedKt.m151424g0(receiveChannel, receiveChannel2, interfaceC35450i, interfaceC39214p);
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: s */
    public static final <E> ReceiveChannel<E> m151595s(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC39214p<? super E, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39214p) {
        return ChannelsKt__DeprecatedKt.m151432n(receiveChannel, interfaceC35450i, interfaceC39214p);
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: y */
    public static final <E> ReceiveChannel<E> m151601y(@NotNull ReceiveChannel<? extends E> receiveChannel) {
        return ChannelsKt__DeprecatedKt.m151438t(receiveChannel);
    }
}
