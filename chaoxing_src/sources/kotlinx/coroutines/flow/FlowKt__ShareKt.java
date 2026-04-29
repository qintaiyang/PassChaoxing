package kotlinx.coroutines.flow;

import kotlin.C35487h2;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37017h;
import kotlinx.coroutines.C37084j;
import kotlinx.coroutines.C37241z;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.InterfaceC37233x;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.InterfaceC36813g;
import kotlinx.coroutines.flow.internal.ChannelFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nShare.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Share.kt\nkotlinx/coroutines/flow/FlowKt__ShareKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,426:1\n1#2:427\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class FlowKt__ShareKt {
    @Nullable
    /* renamed from: i */
    public static final <T> Object m151946i(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC37110o0 interfaceC37110o0, @NotNull InterfaceC35446e<? super InterfaceC36991u<? extends T>> interfaceC35446e) {
        C36987q c36987qM151940c = m151940c(interfaceC36951e, 1);
        InterfaceC37233x interfaceC37233xM153193c = C37241z.m153193c(null, 1, null);
        m151942e(interfaceC37110o0, c36987qM151940c.f137145d, c36987qM151940c.f137142a, interfaceC37233xM153193c);
        return interfaceC37233xM153193c.mo153160i(interfaceC35446e);
    }

    @NotNull
    /* renamed from: j */
    public static final <T> InterfaceC36991u<T> m151947j(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC37110o0 interfaceC37110o0, @NotNull InterfaceC36988r interfaceC36988r, T t11) {
        C36987q c36987qM151940c = m151940c(interfaceC36951e, 1);
        InterfaceC36980j interfaceC36980jM152299a = C36992v.m152299a(t11);
        return new C36982l(interfaceC36980jM152299a, m151941d(interfaceC37110o0, c36987qM151940c.f137145d, c36987qM151940c.f137142a, interfaceC36980jM152299a, interfaceC36988r, t11));
    }

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC36984n<T> m151938a(@NotNull InterfaceC36955i<T> interfaceC36955i) {
        return new C36981k(interfaceC36955i, null);
    }

    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC36991u<T> m151939b(@NotNull InterfaceC36980j<T> interfaceC36980j) {
        return new C36982l(interfaceC36980j, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> C36987q<T> m151940c(InterfaceC36951e<? extends T> interfaceC36951e, int i11) {
        ChannelFlow channelFlow;
        InterfaceC36951e<T> interfaceC36951eMo152067j;
        int iM168385u = C41577u.m168385u(i11, InterfaceC36813g.f136788z0.m151491a()) - i11;
        if (!(interfaceC36951e instanceof ChannelFlow) || (interfaceC36951eMo152067j = (channelFlow = (ChannelFlow) interfaceC36951e).mo152067j()) == null) {
            return new C36987q<>(interfaceC36951e, iM168385u, BufferOverflow.SUSPEND, EmptyCoroutineContext.INSTANCE);
        }
        int i12 = channelFlow.f137085b;
        if (i12 != -3 && i12 != -2 && i12 != 0) {
            iM168385u = i12;
        } else if (channelFlow.f137086c == BufferOverflow.SUSPEND) {
            if (i12 == 0) {
                iM168385u = 0;
            }
        } else if (i11 == 0) {
            iM168385u = 1;
        }
        return new C36987q<>(interfaceC36951eMo152067j, iM168385u, channelFlow.f137086c, channelFlow.f137084a);
    }

    /* renamed from: d */
    public static final <T> InterfaceC36798c2 m151941d(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, InterfaceC36951e<? extends T> interfaceC36951e, InterfaceC36955i<T> interfaceC36955i, InterfaceC36988r interfaceC36988r, T t11) {
        return C37017h.m152346d(interfaceC37110o0, interfaceC35450i, C35645f0.m144267g(interfaceC36988r, InterfaceC36988r.f137146a.m152295c()) ? CoroutineStart.DEFAULT : CoroutineStart.UNDISPATCHED, new FlowKt__ShareKt$launchSharing$1(interfaceC36988r, interfaceC36951e, interfaceC36955i, t11, null));
    }

    /* renamed from: e */
    public static final <T> void m151942e(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, InterfaceC36951e<? extends T> interfaceC36951e, InterfaceC37233x<InterfaceC36991u<T>> interfaceC37233x) {
        C37084j.m152652f(interfaceC37110o0, interfaceC35450i, null, new FlowKt__ShareKt$launchSharingDeferred$1(interfaceC36951e, interfaceC37233x, null), 2, null);
    }

    @NotNull
    /* renamed from: f */
    public static final <T> InterfaceC36984n<T> m151943f(@NotNull InterfaceC36984n<? extends T> interfaceC36984n, @NotNull InterfaceC39214p<? super InterfaceC36952f<? super T>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        return new SubscribedSharedFlow(interfaceC36984n, interfaceC39214p);
    }

    /* renamed from: h */
    public static /* synthetic */ InterfaceC36984n m151945h(InterfaceC36951e interfaceC36951e, InterfaceC37110o0 interfaceC37110o0, InterfaceC36988r interfaceC36988r, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return C36953g.m152091G1(interfaceC36951e, interfaceC37110o0, interfaceC36988r, i11);
    }

    @NotNull
    /* renamed from: g */
    public static final <T> InterfaceC36984n<T> m151944g(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC37110o0 interfaceC37110o0, @NotNull InterfaceC36988r interfaceC36988r, int i11) {
        C36987q c36987qM151940c = m151940c(interfaceC36951e, i11);
        InterfaceC36955i interfaceC36955iM152284a = C36985o.m152284a(i11, c36987qM151940c.f137143b, c36987qM151940c.f137144c);
        return new C36981k(interfaceC36955iM152284a, m151941d(interfaceC37110o0, c36987qM151940c.f137145d, c36987qM151940c.f137142a, interfaceC36955iM152284a, interfaceC36988r, C36985o.f137139a));
    }
}
