package kotlinx.coroutines.rx2;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34879w;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36762y0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.channels.C36818l;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ReceiveChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nRxChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RxChannel.kt\nkotlinx/coroutines/rx2/RxChannelKt\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,95:1\n105#2:96\n82#2,6:97\n106#2,2:103\n92#2:105\n88#2,3:106\n82#2,6:109\n106#2,2:115\n92#2:117\n88#2,3:118\n105#2:121\n82#2,6:122\n106#2,2:128\n92#2:130\n88#2,3:131\n105#2:134\n82#2,6:135\n106#2,2:141\n92#2:143\n88#2,3:144\n*S KotlinDebug\n*F\n+ 1 RxChannel.kt\nkotlinx/coroutines/rx2/RxChannelKt\n*L\n21#1:96\n21#1:97,6\n21#1:103,2\n21#1:105\n21#1:106,3\n21#1:109,6\n21#1:115,2\n21#1:117\n21#1:118,3\n30#1:121\n30#1:122,6\n30#1:128,2\n30#1:130\n30#1:131,3\n30#1:134\n30#1:135,6\n30#1:141,2\n30#1:143\n30#1:144,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class RxChannelKt {
    /* JADX WARN: Removed duplicated region for block: B:24:0x0060 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006d A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:26:0x0065, B:28:0x006d, B:31:0x007a), top: B:44:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007a A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #1 {all -> 0x0077, blocks: (B:26:0x0065, B:28:0x006d, B:31:0x007a), top: B:44:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0061 -> B:14:0x0037). Please report as a decompilation issue!!! */
    @Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m152849a(@NotNull InterfaceC34879w<T> interfaceC34879w, @NotNull InterfaceC39210l<? super T, C35487h2> interfaceC39210l, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        RxChannelKt$collect$1 rxChannelKt$collect$1;
        ReceiveChannel receiveChannel;
        Throwable th2;
        ReceiveChannel receiveChannel2;
        ChannelIterator it;
        Object objMo151332b;
        if (interfaceC35446e instanceof RxChannelKt$collect$1) {
            rxChannelKt$collect$1 = (RxChannelKt$collect$1) interfaceC35446e;
            int i11 = rxChannelKt$collect$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                rxChannelKt$collect$1.label = i11 - Integer.MIN_VALUE;
            } else {
                rxChannelKt$collect$1 = new RxChannelKt$collect$1(interfaceC35446e);
            }
        }
        Object obj = rxChannelKt$collect$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = rxChannelKt$collect$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            ReceiveChannel receiveChannelM152855g = m152855g(interfaceC34879w);
            try {
                receiveChannel2 = receiveChannelM152855g;
                it = receiveChannelM152855g.iterator();
                rxChannelKt$collect$1.L$0 = interfaceC39210l;
                rxChannelKt$collect$1.L$1 = receiveChannel2;
                rxChannelKt$collect$1.L$2 = it;
                rxChannelKt$collect$1.label = 1;
                objMo151332b = it.mo151332b(rxChannelKt$collect$1);
                if (objMo151332b != objM143544l) {
                }
            } catch (Throwable th3) {
                receiveChannel = receiveChannelM152855g;
                th2 = th3;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) rxChannelKt$collect$1.L$2;
            receiveChannel = (ReceiveChannel) rxChannelKt$collect$1.L$1;
            InterfaceC39210l<? super T, C35487h2> interfaceC39210l2 = (InterfaceC39210l) rxChannelKt$collect$1.L$0;
            try {
                C35328a1.m140697n(obj);
                RxChannelKt$collect$1 rxChannelKt$collect$12 = rxChannelKt$collect$1;
                ReceiveChannel receiveChannel3 = receiveChannel;
                interfaceC39210l = interfaceC39210l2;
                RxChannelKt$collect$1 rxChannelKt$collect$13 = rxChannelKt$collect$12;
                try {
                    if (!((Boolean) obj).booleanValue()) {
                        interfaceC39210l.invoke((Object) it.next());
                        receiveChannel2 = receiveChannel3;
                        rxChannelKt$collect$1 = rxChannelKt$collect$13;
                        try {
                            rxChannelKt$collect$1.L$0 = interfaceC39210l;
                            rxChannelKt$collect$1.L$1 = receiveChannel2;
                            rxChannelKt$collect$1.L$2 = it;
                            rxChannelKt$collect$1.label = 1;
                            objMo151332b = it.mo151332b(rxChannelKt$collect$1);
                            if (objMo151332b != objM143544l) {
                                return objM143544l;
                            }
                            rxChannelKt$collect$12 = rxChannelKt$collect$1;
                            receiveChannel3 = receiveChannel2;
                            obj = objMo151332b;
                            RxChannelKt$collect$1 rxChannelKt$collect$132 = rxChannelKt$collect$12;
                            if (!((Boolean) obj).booleanValue()) {
                                C35487h2 c35487h2 = C35487h2.f133515a;
                                C35639c0.m144233d(1);
                                C36818l.m151561b(receiveChannel3, null);
                                C35639c0.m144232c(1);
                                return c35487h2;
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                            receiveChannel = receiveChannel2;
                        }
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    receiveChannel = receiveChannel3;
                }
            } catch (Throwable th6) {
                th2 = th6;
            }
        }
        try {
            throw th2;
        } catch (Throwable th7) {
            C35639c0.m144233d(1);
            C36818l.m151561b(receiveChannel, th2);
            C35639c0.m144232c(1);
            throw th7;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0060 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006d A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:26:0x0065, B:28:0x006d, B:31:0x007a), top: B:44:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007a A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #1 {all -> 0x0077, blocks: (B:26:0x0065, B:28:0x006d, B:31:0x007a), top: B:44:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0061 -> B:14:0x0037). Please report as a decompilation issue!!! */
    @Nullable
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m152850b(@NotNull InterfaceC34344e0<T> interfaceC34344e0, @NotNull InterfaceC39210l<? super T, C35487h2> interfaceC39210l, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        RxChannelKt$collect$2 rxChannelKt$collect$2;
        ReceiveChannel receiveChannel;
        Throwable th2;
        ReceiveChannel receiveChannel2;
        ChannelIterator it;
        Object objMo151332b;
        if (interfaceC35446e instanceof RxChannelKt$collect$2) {
            rxChannelKt$collect$2 = (RxChannelKt$collect$2) interfaceC35446e;
            int i11 = rxChannelKt$collect$2.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                rxChannelKt$collect$2.label = i11 - Integer.MIN_VALUE;
            } else {
                rxChannelKt$collect$2 = new RxChannelKt$collect$2(interfaceC35446e);
            }
        }
        Object obj = rxChannelKt$collect$2.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = rxChannelKt$collect$2.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            ReceiveChannel receiveChannelM152856h = m152856h(interfaceC34344e0);
            try {
                receiveChannel2 = receiveChannelM152856h;
                it = receiveChannelM152856h.iterator();
                rxChannelKt$collect$2.L$0 = interfaceC39210l;
                rxChannelKt$collect$2.L$1 = receiveChannel2;
                rxChannelKt$collect$2.L$2 = it;
                rxChannelKt$collect$2.label = 1;
                objMo151332b = it.mo151332b(rxChannelKt$collect$2);
                if (objMo151332b != objM143544l) {
                }
            } catch (Throwable th3) {
                receiveChannel = receiveChannelM152856h;
                th2 = th3;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) rxChannelKt$collect$2.L$2;
            receiveChannel = (ReceiveChannel) rxChannelKt$collect$2.L$1;
            InterfaceC39210l<? super T, C35487h2> interfaceC39210l2 = (InterfaceC39210l) rxChannelKt$collect$2.L$0;
            try {
                C35328a1.m140697n(obj);
                RxChannelKt$collect$2 rxChannelKt$collect$22 = rxChannelKt$collect$2;
                ReceiveChannel receiveChannel3 = receiveChannel;
                interfaceC39210l = interfaceC39210l2;
                RxChannelKt$collect$2 rxChannelKt$collect$23 = rxChannelKt$collect$22;
                try {
                    if (!((Boolean) obj).booleanValue()) {
                        interfaceC39210l.invoke((Object) it.next());
                        receiveChannel2 = receiveChannel3;
                        rxChannelKt$collect$2 = rxChannelKt$collect$23;
                        try {
                            rxChannelKt$collect$2.L$0 = interfaceC39210l;
                            rxChannelKt$collect$2.L$1 = receiveChannel2;
                            rxChannelKt$collect$2.L$2 = it;
                            rxChannelKt$collect$2.label = 1;
                            objMo151332b = it.mo151332b(rxChannelKt$collect$2);
                            if (objMo151332b != objM143544l) {
                                return objM143544l;
                            }
                            rxChannelKt$collect$22 = rxChannelKt$collect$2;
                            receiveChannel3 = receiveChannel2;
                            obj = objMo151332b;
                            RxChannelKt$collect$2 rxChannelKt$collect$232 = rxChannelKt$collect$22;
                            if (!((Boolean) obj).booleanValue()) {
                                C35487h2 c35487h2 = C35487h2.f133515a;
                                C35639c0.m144233d(1);
                                C36818l.m151561b(receiveChannel3, null);
                                C35639c0.m144232c(1);
                                return c35487h2;
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                            receiveChannel = receiveChannel2;
                        }
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    receiveChannel = receiveChannel3;
                }
            } catch (Throwable th6) {
                th2 = th6;
            }
        }
        try {
            throw th2;
        } catch (Throwable th7) {
            C35639c0.m144233d(1);
            C36818l.m151561b(receiveChannel, th2);
            C35639c0.m144232c(1);
            throw th7;
        }
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Deprecated in the favour of Flow")
    /* renamed from: e */
    public static final /* synthetic */ ReceiveChannel m152853e(InterfaceC34879w interfaceC34879w) {
        C37167s c37167s = new C37167s();
        interfaceC34879w.subscribe(c37167s);
        return c37167s;
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Deprecated in the favour of Flow")
    /* renamed from: f */
    public static final /* synthetic */ ReceiveChannel m152854f(InterfaceC34344e0 interfaceC34344e0) {
        C37167s c37167s = new C37167s();
        interfaceC34344e0.subscribe(c37167s);
        return c37167s;
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: g */
    public static final <T> ReceiveChannel<T> m152855g(@NotNull InterfaceC34879w<T> interfaceC34879w) {
        C37167s c37167s = new C37167s();
        interfaceC34879w.subscribe(c37167s);
        return c37167s;
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: h */
    public static final <T> ReceiveChannel<T> m152856h(@NotNull InterfaceC34344e0<T> interfaceC34344e0) {
        C37167s c37167s = new C37167s();
        interfaceC34344e0.subscribe(c37167s);
        return c37167s;
    }

    /* renamed from: c */
    public static final <T> Object m152851c(InterfaceC34879w<T> interfaceC34879w, InterfaceC39210l<? super T, C35487h2> interfaceC39210l, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        ReceiveChannel receiveChannelM152855g = m152855g(interfaceC34879w);
        try {
            ChannelIterator it = receiveChannelM152855g.iterator();
            while (true) {
                C35639c0.m144234e(3);
                C35639c0.m144234e(0);
                Object objMo151332b = it.mo151332b(null);
                C35639c0.m144234e(1);
                if (((Boolean) objMo151332b).booleanValue()) {
                    interfaceC39210l.invoke((Object) it.next());
                } else {
                    C35487h2 c35487h2 = C35487h2.f133515a;
                    C35639c0.m144233d(1);
                    C36818l.m151561b(receiveChannelM152855g, null);
                    C35639c0.m144232c(1);
                    return c35487h2;
                }
            }
        } finally {
        }
    }

    /* renamed from: d */
    public static final <T> Object m152852d(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39210l<? super T, C35487h2> interfaceC39210l, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        ReceiveChannel receiveChannelM152856h = m152856h(interfaceC34344e0);
        try {
            ChannelIterator it = receiveChannelM152856h.iterator();
            while (true) {
                C35639c0.m144234e(3);
                C35639c0.m144234e(0);
                Object objMo151332b = it.mo151332b(null);
                C35639c0.m144234e(1);
                if (((Boolean) objMo151332b).booleanValue()) {
                    interfaceC39210l.invoke((Object) it.next());
                } else {
                    C35487h2 c35487h2 = C35487h2.f133515a;
                    C35639c0.m144233d(1);
                    C36818l.m151561b(receiveChannelM152856h, null);
                    C35639c0.m144232c(1);
                    return c35487h2;
                }
            }
        } finally {
        }
    }
}
