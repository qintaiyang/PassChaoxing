package kotlinx.coroutines.channels;

import h50.C33543a;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.C36585s;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36762y0;
import kotlin.Pair;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.C36829d1;
import kotlinx.coroutines.C37223u1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDeprecated.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,479:1\n82#2,11:480\n82#2,11:491\n82#2,11:502\n82#2,11:513\n105#2:524\n82#2,6:525\n106#2:531\n92#2:532\n107#2:533\n88#2,3:534\n82#2,11:537\n105#2:548\n82#2,6:549\n106#2,2:555\n92#2:557\n88#2,3:558\n82#2,11:561\n82#2,11:572\n82#2,11:583\n105#2:594\n82#2,6:595\n106#2,2:601\n92#2:603\n88#2,3:604\n105#2:607\n82#2,6:608\n106#2,2:614\n92#2:616\n88#2,3:617\n105#2:620\n82#2,6:621\n106#2,2:627\n92#2:629\n88#2,3:630\n105#2:633\n82#2,6:634\n106#2,2:640\n92#2:642\n88#2,3:643\n105#2:646\n82#2,6:647\n106#2,2:653\n92#2:655\n88#2,3:656\n82#2,11:659\n105#2:670\n82#2,6:671\n106#2,2:677\n92#2:679\n88#2,3:680\n82#2,11:683\n82#2,11:694\n82#2,11:705\n*S KotlinDebug\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt\n*L\n34#1:480,11\n49#1:491,11\n63#1:502,11\n73#1:513,11\n84#1:524\n84#1:525,6\n84#1:531\n84#1:532\n84#1:533\n84#1:534,3\n95#1:537,11\n110#1:548\n110#1:549,6\n110#1:555,2\n110#1:557\n110#1:558,3\n121#1:561,11\n134#1:572,11\n147#1:583,11\n232#1:594\n232#1:595,6\n232#1:601,2\n232#1:603\n232#1:604,3\n241#1:607\n241#1:608,6\n241#1:614,2\n241#1:616\n241#1:617,3\n277#1:620\n277#1:621,6\n277#1:627,2\n277#1:629\n277#1:630,3\n285#1:633\n285#1:634,6\n285#1:640,2\n285#1:642\n285#1:643,3\n298#1:646\n298#1:647,6\n298#1:653,2\n298#1:655\n298#1:656,3\n403#1:659,11\n411#1:670\n411#1:671,6\n411#1:677,2\n411#1:679\n411#1:680,3\n418#1:683,11\n432#1:694,11\n446#1:705,11\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class ChannelsKt__DeprecatedKt {
    /* JADX WARN: Removed duplicated region for block: B:23:0x0064 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0071 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:12:0x0033, B:25:0x0068, B:27:0x0071, B:29:0x007b, B:32:0x0085, B:21:0x0054, B:33:0x008c), top: B:44:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #1 {all -> 0x0037, blocks: (B:12:0x0033, B:25:0x0068, B:27:0x0071, B:29:0x007b, B:32:0x0085, B:21:0x0054, B:33:0x008c), top: B:44:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0065 -> B:25:0x0068). Please report as a decompilation issue!!! */
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object m151385A(ReceiveChannel receiveChannel, Object obj, InterfaceC35446e interfaceC35446e) throws Throwable {
        ChannelsKt__DeprecatedKt$indexOf$1 channelsKt__DeprecatedKt$indexOf$1;
        ReceiveChannel receiveChannel2;
        Throwable th2;
        ChannelIterator it;
        Ref.IntRef intRef;
        Object obj2;
        Object objMo151332b;
        if (interfaceC35446e instanceof ChannelsKt__DeprecatedKt$indexOf$1) {
            channelsKt__DeprecatedKt$indexOf$1 = (ChannelsKt__DeprecatedKt$indexOf$1) interfaceC35446e;
            int i11 = channelsKt__DeprecatedKt$indexOf$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$indexOf$1.label = i11 - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$indexOf$1 = new ChannelsKt__DeprecatedKt$indexOf$1(interfaceC35446e);
            }
        }
        Object obj3 = channelsKt__DeprecatedKt$indexOf$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelsKt__DeprecatedKt$indexOf$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj3);
            Ref.IntRef intRef2 = new Ref.IntRef();
            try {
                receiveChannel2 = receiveChannel;
                it = receiveChannel.iterator();
                intRef = intRef2;
                obj2 = obj;
                channelsKt__DeprecatedKt$indexOf$1.L$0 = obj2;
                channelsKt__DeprecatedKt$indexOf$1.L$1 = intRef;
                channelsKt__DeprecatedKt$indexOf$1.L$2 = receiveChannel2;
                channelsKt__DeprecatedKt$indexOf$1.L$3 = it;
                channelsKt__DeprecatedKt$indexOf$1.label = 1;
                objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$indexOf$1);
                if (objMo151332b != objM143544l) {
                }
            } catch (Throwable th3) {
                receiveChannel2 = receiveChannel;
                th2 = th3;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) channelsKt__DeprecatedKt$indexOf$1.L$3;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$indexOf$1.L$2;
            intRef = (Ref.IntRef) channelsKt__DeprecatedKt$indexOf$1.L$1;
            Object obj4 = channelsKt__DeprecatedKt$indexOf$1.L$0;
            try {
                C35328a1.m140697n(obj3);
                if (!((Boolean) obj3).booleanValue()) {
                    C35487h2 c35487h2 = C35487h2.f133515a;
                    C36818l.m151561b(receiveChannel2, null);
                    return C33543a.m135782f(-1);
                }
                if (C35645f0.m144267g(obj4, it.next())) {
                    Integer numM135782f = C33543a.m135782f(intRef.element);
                    C36818l.m151561b(receiveChannel2, null);
                    return numM135782f;
                }
                intRef.element++;
                obj2 = obj4;
                channelsKt__DeprecatedKt$indexOf$1.L$0 = obj2;
                channelsKt__DeprecatedKt$indexOf$1.L$1 = intRef;
                channelsKt__DeprecatedKt$indexOf$1.L$2 = receiveChannel2;
                channelsKt__DeprecatedKt$indexOf$1.L$3 = it;
                channelsKt__DeprecatedKt$indexOf$1.label = 1;
                objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$indexOf$1);
                if (objMo151332b != objM143544l) {
                    return objM143544l;
                }
                obj4 = obj2;
                obj3 = objMo151332b;
                if (!((Boolean) obj3).booleanValue()) {
                }
            } catch (Throwable th4) {
                th2 = th4;
            }
        }
        try {
            throw th2;
        } catch (Throwable th5) {
            C36818l.m151561b(receiveChannel2, th2);
            throw th5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0094 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0032, B:37:0x008c, B:39:0x0094), top: B:51:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0088 -> B:37:0x008c). Please report as a decompilation issue!!! */
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object m151386B(ReceiveChannel receiveChannel, InterfaceC35446e interfaceC35446e) throws Throwable {
        ChannelsKt__DeprecatedKt$last$1 channelsKt__DeprecatedKt$last$1;
        ReceiveChannel receiveChannel2;
        ChannelIterator channelIterator;
        Object next;
        ChannelIterator channelIterator2;
        Object objMo151332b;
        if (interfaceC35446e instanceof ChannelsKt__DeprecatedKt$last$1) {
            channelsKt__DeprecatedKt$last$1 = (ChannelsKt__DeprecatedKt$last$1) interfaceC35446e;
            int i11 = channelsKt__DeprecatedKt$last$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$last$1.label = i11 - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$last$1 = new ChannelsKt__DeprecatedKt$last$1(interfaceC35446e);
            }
        }
        Object obj = channelsKt__DeprecatedKt$last$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelsKt__DeprecatedKt$last$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            try {
                ChannelIterator it = receiveChannel.iterator();
                channelsKt__DeprecatedKt$last$1.L$0 = receiveChannel;
                channelsKt__DeprecatedKt$last$1.L$1 = it;
                channelsKt__DeprecatedKt$last$1.label = 1;
                Object objMo151332b2 = it.mo151332b(channelsKt__DeprecatedKt$last$1);
                if (objMo151332b2 != objM143544l) {
                    receiveChannel2 = receiveChannel;
                    channelIterator = it;
                    obj = objMo151332b2;
                }
                return objM143544l;
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
                throw th;
            }
        }
        if (i12 == 1) {
            channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$last$1.L$1;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$last$1.L$0;
            try {
                C35328a1.m140697n(obj);
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = channelsKt__DeprecatedKt$last$1.L$2;
            channelIterator2 = (ChannelIterator) channelsKt__DeprecatedKt$last$1.L$1;
            ReceiveChannel receiveChannel3 = (ReceiveChannel) channelsKt__DeprecatedKt$last$1.L$0;
            try {
                C35328a1.m140697n(obj);
                if (!((Boolean) obj).booleanValue()) {
                    next = channelIterator2.next();
                    receiveChannel = receiveChannel3;
                    channelsKt__DeprecatedKt$last$1.L$0 = receiveChannel;
                    channelsKt__DeprecatedKt$last$1.L$1 = channelIterator2;
                    channelsKt__DeprecatedKt$last$1.L$2 = next;
                    channelsKt__DeprecatedKt$last$1.label = 2;
                    objMo151332b = channelIterator2.mo151332b(channelsKt__DeprecatedKt$last$1);
                    if (objMo151332b != objM143544l) {
                        receiveChannel3 = receiveChannel;
                        obj2 = next;
                        obj = objMo151332b;
                        if (!((Boolean) obj).booleanValue()) {
                            C36818l.m151561b(receiveChannel3, null);
                            return obj2;
                        }
                    }
                    return objM143544l;
                }
            } catch (Throwable th4) {
                th = th4;
                receiveChannel2 = receiveChannel3;
                try {
                    throw th;
                } catch (Throwable th5) {
                    C36818l.m151561b(receiveChannel2, th);
                    throw th5;
                }
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            throw new NoSuchElementException("ReceiveChannel is empty.");
        }
        next = channelIterator.next();
        ReceiveChannel receiveChannel4 = receiveChannel2;
        channelIterator2 = channelIterator;
        receiveChannel = receiveChannel4;
        channelsKt__DeprecatedKt$last$1.L$0 = receiveChannel;
        channelsKt__DeprecatedKt$last$1.L$1 = channelIterator2;
        channelsKt__DeprecatedKt$last$1.L$2 = next;
        channelsKt__DeprecatedKt$last$1.label = 2;
        objMo151332b = channelIterator2.mo151332b(channelsKt__DeprecatedKt$last$1);
        if (objMo151332b != objM143544l) {
        }
        return objM143544l;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0072 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007e A[Catch: all -> 0x003b, TryCatch #2 {all -> 0x003b, blocks: (B:12:0x0037, B:25:0x0076, B:27:0x007e, B:29:0x0088, B:30:0x008c, B:21:0x0060, B:31:0x0093), top: B:44:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0093 A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #2 {all -> 0x003b, blocks: (B:12:0x0037, B:25:0x0076, B:27:0x007e, B:29:0x0088, B:30:0x008c, B:21:0x0060, B:31:0x0093), top: B:44:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0073 -> B:25:0x0076). Please report as a decompilation issue!!! */
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object m151387C(ReceiveChannel receiveChannel, Object obj, InterfaceC35446e interfaceC35446e) throws Throwable {
        ChannelsKt__DeprecatedKt$lastIndexOf$1 channelsKt__DeprecatedKt$lastIndexOf$1;
        Ref.IntRef intRef;
        ReceiveChannel receiveChannel2;
        Throwable th2;
        ChannelIterator it;
        Ref.IntRef intRef2;
        Object obj2;
        Object objMo151332b;
        if (interfaceC35446e instanceof ChannelsKt__DeprecatedKt$lastIndexOf$1) {
            channelsKt__DeprecatedKt$lastIndexOf$1 = (ChannelsKt__DeprecatedKt$lastIndexOf$1) interfaceC35446e;
            int i11 = channelsKt__DeprecatedKt$lastIndexOf$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$lastIndexOf$1.label = i11 - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$lastIndexOf$1 = new ChannelsKt__DeprecatedKt$lastIndexOf$1(interfaceC35446e);
            }
        }
        Object obj3 = channelsKt__DeprecatedKt$lastIndexOf$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelsKt__DeprecatedKt$lastIndexOf$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj3);
            Ref.IntRef intRef3 = new Ref.IntRef();
            intRef3.element = -1;
            intRef = new Ref.IntRef();
            try {
                receiveChannel2 = receiveChannel;
                it = receiveChannel.iterator();
                intRef2 = intRef3;
                obj2 = obj;
                channelsKt__DeprecatedKt$lastIndexOf$1.L$0 = obj2;
                channelsKt__DeprecatedKt$lastIndexOf$1.L$1 = intRef2;
                channelsKt__DeprecatedKt$lastIndexOf$1.L$2 = intRef;
                channelsKt__DeprecatedKt$lastIndexOf$1.L$3 = receiveChannel2;
                channelsKt__DeprecatedKt$lastIndexOf$1.L$4 = it;
                channelsKt__DeprecatedKt$lastIndexOf$1.label = 1;
                objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$lastIndexOf$1);
                if (objMo151332b != objM143544l) {
                }
            } catch (Throwable th3) {
                receiveChannel2 = receiveChannel;
                th2 = th3;
                throw th2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) channelsKt__DeprecatedKt$lastIndexOf$1.L$4;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$lastIndexOf$1.L$3;
            intRef = (Ref.IntRef) channelsKt__DeprecatedKt$lastIndexOf$1.L$2;
            intRef2 = (Ref.IntRef) channelsKt__DeprecatedKt$lastIndexOf$1.L$1;
            Object obj4 = channelsKt__DeprecatedKt$lastIndexOf$1.L$0;
            try {
                C35328a1.m140697n(obj3);
                if (!((Boolean) obj3).booleanValue()) {
                    C35487h2 c35487h2 = C35487h2.f133515a;
                    C36818l.m151561b(receiveChannel2, null);
                    return C33543a.m135782f(intRef2.element);
                }
                if (C35645f0.m144267g(obj4, it.next())) {
                    intRef2.element = intRef.element;
                }
                intRef.element++;
                obj2 = obj4;
                channelsKt__DeprecatedKt$lastIndexOf$1.L$0 = obj2;
                channelsKt__DeprecatedKt$lastIndexOf$1.L$1 = intRef2;
                channelsKt__DeprecatedKt$lastIndexOf$1.L$2 = intRef;
                channelsKt__DeprecatedKt$lastIndexOf$1.L$3 = receiveChannel2;
                channelsKt__DeprecatedKt$lastIndexOf$1.L$4 = it;
                channelsKt__DeprecatedKt$lastIndexOf$1.label = 1;
                objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$lastIndexOf$1);
                if (objMo151332b != objM143544l) {
                    return objM143544l;
                }
                obj4 = obj2;
                obj3 = objMo151332b;
                if (!((Boolean) obj3).booleanValue()) {
                }
            } catch (Throwable th4) {
                th2 = th4;
                try {
                    throw th2;
                } catch (Throwable th5) {
                    C36818l.m151561b(receiveChannel2, th2);
                    throw th5;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0098 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #3 {all -> 0x0037, blocks: (B:13:0x0033, B:39:0x0090, B:41:0x0098), top: B:57:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x008c -> B:39:0x0090). Please report as a decompilation issue!!! */
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object m151388D(ReceiveChannel receiveChannel, InterfaceC35446e interfaceC35446e) throws Throwable {
        ChannelsKt__DeprecatedKt$lastOrNull$1 channelsKt__DeprecatedKt$lastOrNull$1;
        ReceiveChannel receiveChannel2;
        ChannelIterator channelIterator;
        Object next;
        ChannelIterator channelIterator2;
        Object objMo151332b;
        if (interfaceC35446e instanceof ChannelsKt__DeprecatedKt$lastOrNull$1) {
            channelsKt__DeprecatedKt$lastOrNull$1 = (ChannelsKt__DeprecatedKt$lastOrNull$1) interfaceC35446e;
            int i11 = channelsKt__DeprecatedKt$lastOrNull$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$lastOrNull$1.label = i11 - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$lastOrNull$1 = new ChannelsKt__DeprecatedKt$lastOrNull$1(interfaceC35446e);
            }
        }
        Object obj = channelsKt__DeprecatedKt$lastOrNull$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelsKt__DeprecatedKt$lastOrNull$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            try {
                ChannelIterator it = receiveChannel.iterator();
                channelsKt__DeprecatedKt$lastOrNull$1.L$0 = receiveChannel;
                channelsKt__DeprecatedKt$lastOrNull$1.L$1 = it;
                channelsKt__DeprecatedKt$lastOrNull$1.label = 1;
                Object objMo151332b2 = it.mo151332b(channelsKt__DeprecatedKt$lastOrNull$1);
                if (objMo151332b2 != objM143544l) {
                    receiveChannel2 = receiveChannel;
                    channelIterator = it;
                    obj = objMo151332b2;
                }
                return objM143544l;
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
                throw th;
            }
        }
        if (i12 == 1) {
            channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$lastOrNull$1.L$1;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$lastOrNull$1.L$0;
            try {
                C35328a1.m140697n(obj);
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = channelsKt__DeprecatedKt$lastOrNull$1.L$2;
            channelIterator2 = (ChannelIterator) channelsKt__DeprecatedKt$lastOrNull$1.L$1;
            ReceiveChannel receiveChannel3 = (ReceiveChannel) channelsKt__DeprecatedKt$lastOrNull$1.L$0;
            try {
                C35328a1.m140697n(obj);
                if (!((Boolean) obj).booleanValue()) {
                    next = channelIterator2.next();
                    receiveChannel = receiveChannel3;
                    channelsKt__DeprecatedKt$lastOrNull$1.L$0 = receiveChannel;
                    channelsKt__DeprecatedKt$lastOrNull$1.L$1 = channelIterator2;
                    channelsKt__DeprecatedKt$lastOrNull$1.L$2 = next;
                    channelsKt__DeprecatedKt$lastOrNull$1.label = 2;
                    objMo151332b = channelIterator2.mo151332b(channelsKt__DeprecatedKt$lastOrNull$1);
                    if (objMo151332b != objM143544l) {
                        receiveChannel3 = receiveChannel;
                        obj2 = next;
                        obj = objMo151332b;
                        if (!((Boolean) obj).booleanValue()) {
                            C36818l.m151561b(receiveChannel3, null);
                            return obj2;
                        }
                    }
                    return objM143544l;
                }
            } catch (Throwable th4) {
                th = th4;
                receiveChannel2 = receiveChannel3;
                try {
                    throw th;
                } catch (Throwable th5) {
                    C36818l.m151561b(receiveChannel2, th);
                    throw th5;
                }
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            C36818l.m151561b(receiveChannel2, null);
            return null;
        }
        next = channelIterator.next();
        ReceiveChannel receiveChannel4 = receiveChannel2;
        channelIterator2 = channelIterator;
        receiveChannel = receiveChannel4;
        channelsKt__DeprecatedKt$lastOrNull$1.L$0 = receiveChannel;
        channelsKt__DeprecatedKt$lastOrNull$1.L$1 = channelIterator2;
        channelsKt__DeprecatedKt$lastOrNull$1.L$2 = next;
        channelsKt__DeprecatedKt$lastOrNull$1.label = 2;
        objMo151332b = channelIterator2.mo151332b(channelsKt__DeprecatedKt$lastOrNull$1);
        if (objMo151332b != objM143544l) {
        }
        return objM143544l;
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: E */
    public static final <E, R> ReceiveChannel<R> m151389E(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC39214p<? super E, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p) {
        return ProduceKt.m151453f(C37223u1.f137569a, interfaceC35450i, 0, null, C36818l.m151571g(receiveChannel), new ChannelsKt__DeprecatedKt$map$1(receiveChannel, interfaceC39214p, null), 6, null);
    }

    /* renamed from: F */
    public static /* synthetic */ ReceiveChannel m151390F(ReceiveChannel receiveChannel, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = C36829d1.m151625g();
        }
        return C36818l.m151542J(receiveChannel, interfaceC35450i, interfaceC39214p);
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: G */
    public static final <E, R> ReceiveChannel<R> m151391G(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC39215q<? super Integer, ? super E, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39215q) {
        return ProduceKt.m151453f(C37223u1.f137569a, interfaceC35450i, 0, null, C36818l.m151571g(receiveChannel), new ChannelsKt__DeprecatedKt$mapIndexed$1(receiveChannel, interfaceC39215q, null), 6, null);
    }

    /* renamed from: H */
    public static /* synthetic */ ReceiveChannel m151392H(ReceiveChannel receiveChannel, InterfaceC35450i interfaceC35450i, InterfaceC39215q interfaceC39215q, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = C36829d1.m151625g();
        }
        return C36818l.m151544L(receiveChannel, interfaceC35450i, interfaceC39215q);
    }

    /* renamed from: J */
    public static /* synthetic */ ReceiveChannel m151394J(ReceiveChannel receiveChannel, InterfaceC35450i interfaceC35450i, InterfaceC39215q interfaceC39215q, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = C36829d1.m151625g();
        }
        return m151393I(receiveChannel, interfaceC35450i, interfaceC39215q);
    }

    /* renamed from: L */
    public static /* synthetic */ ReceiveChannel m151396L(ReceiveChannel receiveChannel, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = C36829d1.m151625g();
        }
        return m151395K(receiveChannel, interfaceC35450i, interfaceC39214p);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ac A[Catch: all -> 0x00ba, TRY_LEAVE, TryCatch #2 {all -> 0x00ba, blocks: (B:40:0x00a4, B:42:0x00ac, B:36:0x008f, B:26:0x0063), top: B:58:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00a0 -> B:15:0x003d). Please report as a decompilation issue!!! */
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object m151397M(ReceiveChannel receiveChannel, Comparator comparator, InterfaceC35446e interfaceC35446e) throws Throwable {
        ChannelsKt__DeprecatedKt$maxWith$1 channelsKt__DeprecatedKt$maxWith$1;
        ReceiveChannel receiveChannel2;
        ChannelIterator channelIterator;
        Comparator comparator2;
        Object next;
        ChannelIterator channelIterator2;
        Comparator comparator3;
        Object objMo151332b;
        if (interfaceC35446e instanceof ChannelsKt__DeprecatedKt$maxWith$1) {
            channelsKt__DeprecatedKt$maxWith$1 = (ChannelsKt__DeprecatedKt$maxWith$1) interfaceC35446e;
            int i11 = channelsKt__DeprecatedKt$maxWith$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$maxWith$1.label = i11 - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$maxWith$1 = new ChannelsKt__DeprecatedKt$maxWith$1(interfaceC35446e);
            }
        }
        Object obj = channelsKt__DeprecatedKt$maxWith$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelsKt__DeprecatedKt$maxWith$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            try {
                ChannelIterator it = receiveChannel.iterator();
                channelsKt__DeprecatedKt$maxWith$1.L$0 = comparator;
                channelsKt__DeprecatedKt$maxWith$1.L$1 = receiveChannel;
                channelsKt__DeprecatedKt$maxWith$1.L$2 = it;
                channelsKt__DeprecatedKt$maxWith$1.label = 1;
                Object objMo151332b2 = it.mo151332b(channelsKt__DeprecatedKt$maxWith$1);
                if (objMo151332b2 != objM143544l) {
                    receiveChannel2 = receiveChannel;
                    channelIterator = it;
                    obj = objMo151332b2;
                    comparator2 = comparator;
                }
                return objM143544l;
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
                throw th;
            }
        }
        if (i12 == 1) {
            channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$maxWith$1.L$2;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$maxWith$1.L$1;
            comparator2 = (Comparator) channelsKt__DeprecatedKt$maxWith$1.L$0;
            try {
                C35328a1.m140697n(obj);
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = channelsKt__DeprecatedKt$maxWith$1.L$3;
            channelIterator2 = (ChannelIterator) channelsKt__DeprecatedKt$maxWith$1.L$2;
            ReceiveChannel receiveChannel3 = (ReceiveChannel) channelsKt__DeprecatedKt$maxWith$1.L$1;
            comparator3 = (Comparator) channelsKt__DeprecatedKt$maxWith$1.L$0;
            try {
                C35328a1.m140697n(obj);
                ChannelsKt__DeprecatedKt$maxWith$1 channelsKt__DeprecatedKt$maxWith$12 = channelsKt__DeprecatedKt$maxWith$1;
                Object obj3 = obj2;
                receiveChannel = receiveChannel3;
                ChannelsKt__DeprecatedKt$maxWith$1 channelsKt__DeprecatedKt$maxWith$13 = channelsKt__DeprecatedKt$maxWith$12;
                if (!((Boolean) obj).booleanValue()) {
                    next = channelIterator2.next();
                    if (comparator3.compare(obj3, next) >= 0) {
                        next = obj3;
                    }
                    channelsKt__DeprecatedKt$maxWith$1 = channelsKt__DeprecatedKt$maxWith$13;
                    channelsKt__DeprecatedKt$maxWith$1.L$0 = comparator3;
                    channelsKt__DeprecatedKt$maxWith$1.L$1 = receiveChannel;
                    channelsKt__DeprecatedKt$maxWith$1.L$2 = channelIterator2;
                    channelsKt__DeprecatedKt$maxWith$1.L$3 = next;
                    channelsKt__DeprecatedKt$maxWith$1.label = 2;
                    objMo151332b = channelIterator2.mo151332b(channelsKt__DeprecatedKt$maxWith$1);
                    if (objMo151332b != objM143544l) {
                        channelsKt__DeprecatedKt$maxWith$12 = channelsKt__DeprecatedKt$maxWith$1;
                        obj3 = next;
                        obj = objMo151332b;
                        ChannelsKt__DeprecatedKt$maxWith$1 channelsKt__DeprecatedKt$maxWith$132 = channelsKt__DeprecatedKt$maxWith$12;
                        if (!((Boolean) obj).booleanValue()) {
                            C36818l.m151561b(receiveChannel, null);
                            return obj3;
                        }
                    }
                    return objM143544l;
                }
            } catch (Throwable th4) {
                th = th4;
                receiveChannel2 = receiveChannel3;
                try {
                    throw th;
                } catch (Throwable th5) {
                    C36818l.m151561b(receiveChannel2, th);
                    throw th5;
                }
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            C36818l.m151561b(receiveChannel2, null);
            return null;
        }
        next = channelIterator.next();
        ReceiveChannel receiveChannel4 = receiveChannel2;
        channelIterator2 = channelIterator;
        receiveChannel = receiveChannel4;
        comparator3 = comparator2;
        channelsKt__DeprecatedKt$maxWith$1.L$0 = comparator3;
        channelsKt__DeprecatedKt$maxWith$1.L$1 = receiveChannel;
        channelsKt__DeprecatedKt$maxWith$1.L$2 = channelIterator2;
        channelsKt__DeprecatedKt$maxWith$1.L$3 = next;
        channelsKt__DeprecatedKt$maxWith$1.label = 2;
        objMo151332b = channelIterator2.mo151332b(channelsKt__DeprecatedKt$maxWith$1);
        if (objMo151332b != objM143544l) {
        }
        return objM143544l;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ac A[Catch: all -> 0x00ba, TRY_LEAVE, TryCatch #2 {all -> 0x00ba, blocks: (B:40:0x00a4, B:42:0x00ac, B:36:0x008f, B:26:0x0063), top: B:58:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00a0 -> B:15:0x003d). Please report as a decompilation issue!!! */
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object m151398N(ReceiveChannel receiveChannel, Comparator comparator, InterfaceC35446e interfaceC35446e) throws Throwable {
        ChannelsKt__DeprecatedKt$minWith$1 channelsKt__DeprecatedKt$minWith$1;
        ReceiveChannel receiveChannel2;
        ChannelIterator channelIterator;
        Comparator comparator2;
        Object next;
        ChannelIterator channelIterator2;
        Comparator comparator3;
        Object objMo151332b;
        if (interfaceC35446e instanceof ChannelsKt__DeprecatedKt$minWith$1) {
            channelsKt__DeprecatedKt$minWith$1 = (ChannelsKt__DeprecatedKt$minWith$1) interfaceC35446e;
            int i11 = channelsKt__DeprecatedKt$minWith$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$minWith$1.label = i11 - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$minWith$1 = new ChannelsKt__DeprecatedKt$minWith$1(interfaceC35446e);
            }
        }
        Object obj = channelsKt__DeprecatedKt$minWith$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelsKt__DeprecatedKt$minWith$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            try {
                ChannelIterator it = receiveChannel.iterator();
                channelsKt__DeprecatedKt$minWith$1.L$0 = comparator;
                channelsKt__DeprecatedKt$minWith$1.L$1 = receiveChannel;
                channelsKt__DeprecatedKt$minWith$1.L$2 = it;
                channelsKt__DeprecatedKt$minWith$1.label = 1;
                Object objMo151332b2 = it.mo151332b(channelsKt__DeprecatedKt$minWith$1);
                if (objMo151332b2 != objM143544l) {
                    receiveChannel2 = receiveChannel;
                    channelIterator = it;
                    obj = objMo151332b2;
                    comparator2 = comparator;
                }
                return objM143544l;
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
                throw th;
            }
        }
        if (i12 == 1) {
            channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$minWith$1.L$2;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$minWith$1.L$1;
            comparator2 = (Comparator) channelsKt__DeprecatedKt$minWith$1.L$0;
            try {
                C35328a1.m140697n(obj);
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = channelsKt__DeprecatedKt$minWith$1.L$3;
            channelIterator2 = (ChannelIterator) channelsKt__DeprecatedKt$minWith$1.L$2;
            ReceiveChannel receiveChannel3 = (ReceiveChannel) channelsKt__DeprecatedKt$minWith$1.L$1;
            comparator3 = (Comparator) channelsKt__DeprecatedKt$minWith$1.L$0;
            try {
                C35328a1.m140697n(obj);
                ChannelsKt__DeprecatedKt$minWith$1 channelsKt__DeprecatedKt$minWith$12 = channelsKt__DeprecatedKt$minWith$1;
                Object obj3 = obj2;
                receiveChannel = receiveChannel3;
                ChannelsKt__DeprecatedKt$minWith$1 channelsKt__DeprecatedKt$minWith$13 = channelsKt__DeprecatedKt$minWith$12;
                if (!((Boolean) obj).booleanValue()) {
                    next = channelIterator2.next();
                    if (comparator3.compare(obj3, next) <= 0) {
                        next = obj3;
                    }
                    channelsKt__DeprecatedKt$minWith$1 = channelsKt__DeprecatedKt$minWith$13;
                    channelsKt__DeprecatedKt$minWith$1.L$0 = comparator3;
                    channelsKt__DeprecatedKt$minWith$1.L$1 = receiveChannel;
                    channelsKt__DeprecatedKt$minWith$1.L$2 = channelIterator2;
                    channelsKt__DeprecatedKt$minWith$1.L$3 = next;
                    channelsKt__DeprecatedKt$minWith$1.label = 2;
                    objMo151332b = channelIterator2.mo151332b(channelsKt__DeprecatedKt$minWith$1);
                    if (objMo151332b != objM143544l) {
                        channelsKt__DeprecatedKt$minWith$12 = channelsKt__DeprecatedKt$minWith$1;
                        obj3 = next;
                        obj = objMo151332b;
                        ChannelsKt__DeprecatedKt$minWith$1 channelsKt__DeprecatedKt$minWith$132 = channelsKt__DeprecatedKt$minWith$12;
                        if (!((Boolean) obj).booleanValue()) {
                            C36818l.m151561b(receiveChannel, null);
                            return obj3;
                        }
                    }
                    return objM143544l;
                }
            } catch (Throwable th4) {
                th = th4;
                receiveChannel2 = receiveChannel3;
                try {
                    throw th;
                } catch (Throwable th5) {
                    C36818l.m151561b(receiveChannel2, th);
                    throw th5;
                }
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            C36818l.m151561b(receiveChannel2, null);
            return null;
        }
        next = channelIterator.next();
        ReceiveChannel receiveChannel4 = receiveChannel2;
        channelIterator2 = channelIterator;
        receiveChannel = receiveChannel4;
        comparator3 = comparator2;
        channelsKt__DeprecatedKt$minWith$1.L$0 = comparator3;
        channelsKt__DeprecatedKt$minWith$1.L$1 = receiveChannel;
        channelsKt__DeprecatedKt$minWith$1.L$2 = channelIterator2;
        channelsKt__DeprecatedKt$minWith$1.L$3 = next;
        channelsKt__DeprecatedKt$minWith$1.label = 2;
        objMo151332b = channelIterator2.mo151332b(channelsKt__DeprecatedKt$minWith$1);
        if (objMo151332b != objM143544l) {
        }
        return objM143544l;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object m151399O(ReceiveChannel receiveChannel, InterfaceC35446e interfaceC35446e) throws Throwable {
        ChannelsKt__DeprecatedKt$none$1 channelsKt__DeprecatedKt$none$1;
        if (interfaceC35446e instanceof ChannelsKt__DeprecatedKt$none$1) {
            channelsKt__DeprecatedKt$none$1 = (ChannelsKt__DeprecatedKt$none$1) interfaceC35446e;
            int i11 = channelsKt__DeprecatedKt$none$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$none$1.label = i11 - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$none$1 = new ChannelsKt__DeprecatedKt$none$1(interfaceC35446e);
            }
        }
        Object objMo151332b = channelsKt__DeprecatedKt$none$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelsKt__DeprecatedKt$none$1.label;
        try {
            if (i12 == 0) {
                C35328a1.m140697n(objMo151332b);
                ChannelIterator it = receiveChannel.iterator();
                channelsKt__DeprecatedKt$none$1.L$0 = receiveChannel;
                channelsKt__DeprecatedKt$none$1.label = 1;
                objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$none$1);
                if (objMo151332b == objM143544l) {
                    return objM143544l;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                receiveChannel = (ReceiveChannel) channelsKt__DeprecatedKt$none$1.L$0;
                C35328a1.m140697n(objMo151332b);
            }
            Boolean boolM135777a = C33543a.m135777a(!((Boolean) objMo151332b).booleanValue());
            C36818l.m151561b(receiveChannel, null);
            return boolM135777a;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006d A[Catch: all -> 0x004b, TRY_LEAVE, TryCatch #3 {all -> 0x004b, blocks: (B:20:0x0047, B:29:0x0065, B:31:0x006d, B:41:0x0098, B:42:0x00a0), top: B:55:0x0047 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008f A[Catch: all -> 0x0032, TRY_ENTER, TryCatch #1 {all -> 0x0032, blocks: (B:13:0x002e, B:35:0x0082, B:39:0x008f, B:40:0x0097), top: B:51:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0098 A[Catch: all -> 0x004b, TRY_ENTER, TryCatch #3 {all -> 0x004b, blocks: (B:20:0x0047, B:29:0x0065, B:31:0x006d, B:41:0x0098, B:42:0x00a0), top: B:55:0x0047 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object m151401Q(ReceiveChannel receiveChannel, InterfaceC35446e interfaceC35446e) throws Throwable {
        ChannelsKt__DeprecatedKt$single$1 channelsKt__DeprecatedKt$single$1;
        ReceiveChannel receiveChannel2;
        Throwable th2;
        ChannelIterator channelIterator;
        Object obj;
        ReceiveChannel receiveChannel3;
        if (interfaceC35446e instanceof ChannelsKt__DeprecatedKt$single$1) {
            channelsKt__DeprecatedKt$single$1 = (ChannelsKt__DeprecatedKt$single$1) interfaceC35446e;
            int i11 = channelsKt__DeprecatedKt$single$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$single$1.label = i11 - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$single$1 = new ChannelsKt__DeprecatedKt$single$1(interfaceC35446e);
            }
        }
        Object obj2 = channelsKt__DeprecatedKt$single$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelsKt__DeprecatedKt$single$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj2);
            try {
                ChannelIterator it = receiveChannel.iterator();
                channelsKt__DeprecatedKt$single$1.L$0 = receiveChannel;
                channelsKt__DeprecatedKt$single$1.L$1 = it;
                channelsKt__DeprecatedKt$single$1.label = 1;
                Object objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$single$1);
                if (objMo151332b != objM143544l) {
                    receiveChannel2 = receiveChannel;
                    channelIterator = it;
                    obj2 = objMo151332b;
                    if (((Boolean) obj2).booleanValue()) {
                    }
                }
                return objM143544l;
            } catch (Throwable th3) {
                receiveChannel2 = receiveChannel;
                th2 = th3;
                throw th2;
            }
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = channelsKt__DeprecatedKt$single$1.L$1;
            receiveChannel3 = (ReceiveChannel) channelsKt__DeprecatedKt$single$1.L$0;
            try {
                C35328a1.m140697n(obj2);
                if (!((Boolean) obj2).booleanValue()) {
                    throw new IllegalArgumentException("ReceiveChannel has more than one element.");
                }
                C36818l.m151561b(receiveChannel3, null);
                return obj;
            } catch (Throwable th4) {
                th2 = th4;
                receiveChannel2 = receiveChannel3;
                try {
                    throw th2;
                } catch (Throwable th5) {
                    C36818l.m151561b(receiveChannel2, th2);
                    throw th5;
                }
            }
        }
        channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$single$1.L$1;
        receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$single$1.L$0;
        try {
            C35328a1.m140697n(obj2);
            if (((Boolean) obj2).booleanValue()) {
                throw new NoSuchElementException("ReceiveChannel is empty.");
            }
            Object next = channelIterator.next();
            channelsKt__DeprecatedKt$single$1.L$0 = receiveChannel2;
            channelsKt__DeprecatedKt$single$1.L$1 = next;
            channelsKt__DeprecatedKt$single$1.label = 2;
            Object objMo151332b2 = channelIterator.mo151332b(channelsKt__DeprecatedKt$single$1);
            if (objMo151332b2 != objM143544l) {
                obj2 = objMo151332b2;
                obj = next;
                receiveChannel3 = receiveChannel2;
                if (!((Boolean) obj2).booleanValue()) {
                }
            }
            return objM143544l;
        } catch (Throwable th6) {
            th2 = th6;
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object m151402R(ReceiveChannel receiveChannel, InterfaceC35446e interfaceC35446e) throws Throwable {
        ChannelsKt__DeprecatedKt$singleOrNull$1 channelsKt__DeprecatedKt$singleOrNull$1;
        ReceiveChannel receiveChannel2;
        Throwable th2;
        ChannelIterator channelIterator;
        Object obj;
        ReceiveChannel receiveChannel3;
        if (interfaceC35446e instanceof ChannelsKt__DeprecatedKt$singleOrNull$1) {
            channelsKt__DeprecatedKt$singleOrNull$1 = (ChannelsKt__DeprecatedKt$singleOrNull$1) interfaceC35446e;
            int i11 = channelsKt__DeprecatedKt$singleOrNull$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$singleOrNull$1.label = i11 - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$singleOrNull$1 = new ChannelsKt__DeprecatedKt$singleOrNull$1(interfaceC35446e);
            }
        }
        Object obj2 = channelsKt__DeprecatedKt$singleOrNull$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelsKt__DeprecatedKt$singleOrNull$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj2);
            try {
                ChannelIterator it = receiveChannel.iterator();
                channelsKt__DeprecatedKt$singleOrNull$1.L$0 = receiveChannel;
                channelsKt__DeprecatedKt$singleOrNull$1.L$1 = it;
                channelsKt__DeprecatedKt$singleOrNull$1.label = 1;
                Object objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$singleOrNull$1);
                if (objMo151332b != objM143544l) {
                    receiveChannel2 = receiveChannel;
                    channelIterator = it;
                    obj2 = objMo151332b;
                }
                return objM143544l;
            } catch (Throwable th3) {
                receiveChannel2 = receiveChannel;
                th2 = th3;
                throw th2;
            }
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = channelsKt__DeprecatedKt$singleOrNull$1.L$1;
            receiveChannel3 = (ReceiveChannel) channelsKt__DeprecatedKt$singleOrNull$1.L$0;
            try {
                C35328a1.m140697n(obj2);
                if (((Boolean) obj2).booleanValue()) {
                    C36818l.m151561b(receiveChannel3, null);
                    return obj;
                }
                C36818l.m151561b(receiveChannel3, null);
                return null;
            } catch (Throwable th4) {
                th2 = th4;
                receiveChannel2 = receiveChannel3;
                try {
                    throw th2;
                } catch (Throwable th5) {
                    C36818l.m151561b(receiveChannel2, th2);
                    throw th5;
                }
            }
        }
        channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$singleOrNull$1.L$1;
        receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$singleOrNull$1.L$0;
        try {
            C35328a1.m140697n(obj2);
        } catch (Throwable th6) {
            th2 = th6;
            throw th2;
        }
        if (!((Boolean) obj2).booleanValue()) {
            C36818l.m151561b(receiveChannel2, null);
            return null;
        }
        Object next = channelIterator.next();
        channelsKt__DeprecatedKt$singleOrNull$1.L$0 = receiveChannel2;
        channelsKt__DeprecatedKt$singleOrNull$1.L$1 = next;
        channelsKt__DeprecatedKt$singleOrNull$1.label = 2;
        Object objMo151332b2 = channelIterator.mo151332b(channelsKt__DeprecatedKt$singleOrNull$1);
        if (objMo151332b2 != objM143544l) {
            obj2 = objMo151332b2;
            obj = next;
            receiveChannel3 = receiveChannel2;
            if (((Boolean) obj2).booleanValue()) {
            }
        }
        return objM143544l;
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: S */
    public static final /* synthetic */ ReceiveChannel m151403S(ReceiveChannel receiveChannel, int i11, InterfaceC35450i interfaceC35450i) {
        return ProduceKt.m151453f(C37223u1.f137569a, interfaceC35450i, 0, null, C36818l.m151571g(receiveChannel), new ChannelsKt__DeprecatedKt$take$1(i11, receiveChannel, null), 6, null);
    }

    /* renamed from: T */
    public static /* synthetic */ ReceiveChannel m151404T(ReceiveChannel receiveChannel, int i11, InterfaceC35450i interfaceC35450i, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            interfaceC35450i = C36829d1.m151625g();
        }
        return m151403S(receiveChannel, i11, interfaceC35450i);
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: U */
    public static final /* synthetic */ ReceiveChannel m151405U(ReceiveChannel receiveChannel, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p) {
        return ProduceKt.m151453f(C37223u1.f137569a, interfaceC35450i, 0, null, C36818l.m151571g(receiveChannel), new ChannelsKt__DeprecatedKt$takeWhile$1(receiveChannel, interfaceC39214p, null), 6, null);
    }

    /* renamed from: V */
    public static /* synthetic */ ReceiveChannel m151406V(ReceiveChannel receiveChannel, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = C36829d1.m151625g();
        }
        return m151405U(receiveChannel, interfaceC35450i, interfaceC39214p);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0089, code lost:
    
        if (r2.mo151192x(r8, r0) == r1) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0079 A[Catch: all -> 0x003b, TryCatch #2 {all -> 0x003b, blocks: (B:13:0x0034, B:28:0x0071, B:30:0x0079, B:33:0x008c, B:20:0x0052), top: B:46:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #2 {all -> 0x003b, blocks: (B:13:0x0034, B:28:0x0071, B:30:0x0079, B:33:0x008c, B:20:0x0052), top: B:46:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v0, types: [C extends kotlinx.coroutines.channels.s<? super E>] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0089 -> B:14:0x0037). Please report as a decompilation issue!!! */
    @InterfaceC36762y0
    @Nullable
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, C extends InterfaceC36825s<? super E>> Object m151407W(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c11, @NotNull InterfaceC35446e<? super C> interfaceC35446e) throws Throwable {
        ChannelsKt__DeprecatedKt$toChannel$1 channelsKt__DeprecatedKt$toChannel$1;
        ChannelIterator<? extends E> it;
        ChannelIterator<? extends E> channelIterator;
        InterfaceC36825s interfaceC36825s;
        InterfaceC36825s interfaceC36825s2;
        Object objMo151332b;
        if (interfaceC35446e instanceof ChannelsKt__DeprecatedKt$toChannel$1) {
            channelsKt__DeprecatedKt$toChannel$1 = (ChannelsKt__DeprecatedKt$toChannel$1) interfaceC35446e;
            int i11 = channelsKt__DeprecatedKt$toChannel$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$toChannel$1.label = i11 - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$toChannel$1 = new ChannelsKt__DeprecatedKt$toChannel$1(interfaceC35446e);
            }
        }
        Object obj = channelsKt__DeprecatedKt$toChannel$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelsKt__DeprecatedKt$toChannel$1.label;
        try {
            if (i12 == 0) {
                C35328a1.m140697n(obj);
                try {
                    it = receiveChannel.iterator();
                    interfaceC36825s2 = c11;
                    channelsKt__DeprecatedKt$toChannel$1.L$0 = interfaceC36825s2;
                    channelsKt__DeprecatedKt$toChannel$1.L$1 = receiveChannel;
                    channelsKt__DeprecatedKt$toChannel$1.L$2 = it;
                    channelsKt__DeprecatedKt$toChannel$1.label = 1;
                    objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$toChannel$1);
                    if (objMo151332b != objM143544l) {
                    }
                    return objM143544l;
                } catch (Throwable th2) {
                    c11 = receiveChannel;
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        C36818l.m151561b(c11, th);
                        throw th3;
                    }
                }
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$toChannel$1.L$2;
                ReceiveChannel<? extends E> receiveChannel2 = (C) ((ReceiveChannel) channelsKt__DeprecatedKt$toChannel$1.L$1);
                interfaceC36825s = (InterfaceC36825s) channelsKt__DeprecatedKt$toChannel$1.L$0;
                C35328a1.m140697n(obj);
                ReceiveChannel<? extends E> receiveChannel3 = receiveChannel2;
                it = channelIterator;
                receiveChannel = receiveChannel3;
                interfaceC36825s2 = (C) interfaceC36825s;
                channelsKt__DeprecatedKt$toChannel$1.L$0 = interfaceC36825s2;
                channelsKt__DeprecatedKt$toChannel$1.L$1 = receiveChannel;
                channelsKt__DeprecatedKt$toChannel$1.L$2 = it;
                channelsKt__DeprecatedKt$toChannel$1.label = 1;
                objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$toChannel$1);
                if (objMo151332b != objM143544l) {
                    InterfaceC36825s interfaceC36825s3 = interfaceC36825s2;
                    boolean z11 = (C) receiveChannel;
                    channelIterator = it;
                    obj = objMo151332b;
                    interfaceC36825s = interfaceC36825s3;
                    c11 = z11;
                    if (((Boolean) obj).booleanValue()) {
                        C35487h2 c35487h2 = C35487h2.f133515a;
                        C36818l.m151561b((ReceiveChannel) c11, null);
                        return interfaceC36825s;
                    }
                    E next = channelIterator.next();
                    channelsKt__DeprecatedKt$toChannel$1.L$0 = interfaceC36825s;
                    channelsKt__DeprecatedKt$toChannel$1.L$1 = (Object) c11;
                    channelsKt__DeprecatedKt$toChannel$1.L$2 = channelIterator;
                    channelsKt__DeprecatedKt$toChannel$1.label = 2;
                    receiveChannel3 = c11;
                }
                return objM143544l;
            }
            channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$toChannel$1.L$2;
            boolean z12 = (C) ((ReceiveChannel) channelsKt__DeprecatedKt$toChannel$1.L$1);
            interfaceC36825s = (InterfaceC36825s) channelsKt__DeprecatedKt$toChannel$1.L$0;
            C35328a1.m140697n(obj);
            c11 = z12;
            if (((Boolean) obj).booleanValue()) {
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0065 A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005d, B:27:0x0065, B:21:0x004b, B:28:0x006e), top: B:39:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006e A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005d, B:27:0x0065, B:21:0x004b, B:28:0x006e), top: B:39:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005a -> B:25:0x005d). Please report as a decompilation issue!!! */
    @InterfaceC36762y0
    @Nullable
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, C extends Collection<? super E>> Object m151408X(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c11, @NotNull InterfaceC35446e<? super C> interfaceC35446e) throws Throwable {
        ChannelsKt__DeprecatedKt$toCollection$1 channelsKt__DeprecatedKt$toCollection$1;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th2;
        ChannelIterator it;
        C c12;
        Object objMo151332b;
        if (interfaceC35446e instanceof ChannelsKt__DeprecatedKt$toCollection$1) {
            channelsKt__DeprecatedKt$toCollection$1 = (ChannelsKt__DeprecatedKt$toCollection$1) interfaceC35446e;
            int i11 = channelsKt__DeprecatedKt$toCollection$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$toCollection$1.label = i11 - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$toCollection$1 = new ChannelsKt__DeprecatedKt$toCollection$1(interfaceC35446e);
            }
        }
        Object obj = channelsKt__DeprecatedKt$toCollection$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelsKt__DeprecatedKt$toCollection$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            try {
                receiveChannel2 = receiveChannel;
                it = receiveChannel.iterator();
                c12 = c11;
                channelsKt__DeprecatedKt$toCollection$1.L$0 = c12;
                channelsKt__DeprecatedKt$toCollection$1.L$1 = receiveChannel2;
                channelsKt__DeprecatedKt$toCollection$1.L$2 = it;
                channelsKt__DeprecatedKt$toCollection$1.label = 1;
                objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$toCollection$1);
                if (objMo151332b != objM143544l) {
                }
            } catch (Throwable th3) {
                receiveChannel2 = receiveChannel;
                th2 = th3;
                throw th2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) channelsKt__DeprecatedKt$toCollection$1.L$2;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$toCollection$1.L$1;
            Collection collection = (Collection) channelsKt__DeprecatedKt$toCollection$1.L$0;
            try {
                C35328a1.m140697n(obj);
                ?? r22 = collection;
                if (!((Boolean) obj).booleanValue()) {
                    r22.add(it.next());
                    c12 = r22;
                    channelsKt__DeprecatedKt$toCollection$1.L$0 = c12;
                    channelsKt__DeprecatedKt$toCollection$1.L$1 = receiveChannel2;
                    channelsKt__DeprecatedKt$toCollection$1.L$2 = it;
                    channelsKt__DeprecatedKt$toCollection$1.label = 1;
                    objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$toCollection$1);
                    if (objMo151332b != objM143544l) {
                        return objM143544l;
                    }
                    r22 = c12;
                    obj = objMo151332b;
                    if (!((Boolean) obj).booleanValue()) {
                        C35487h2 c35487h2 = C35487h2.f133515a;
                        C36818l.m151561b(receiveChannel2, null);
                        return r22;
                    }
                }
            } catch (Throwable th4) {
                th2 = th4;
                try {
                    throw th2;
                } catch (Throwable th5) {
                    C36818l.m151561b(receiveChannel2, th2);
                    throw th5;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0065 A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005d, B:27:0x0065, B:21:0x004b, B:28:0x0078), top: B:39:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0078 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005d, B:27:0x0065, B:21:0x004b, B:28:0x0078), top: B:39:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005a -> B:25:0x005d). Please report as a decompilation issue!!! */
    @InterfaceC36762y0
    @Nullable
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <K, V, M extends Map<? super K, ? super V>> Object m151409Y(@NotNull ReceiveChannel<? extends Pair<? extends K, ? extends V>> receiveChannel, @NotNull M m11, @NotNull InterfaceC35446e<? super M> interfaceC35446e) throws Throwable {
        ChannelsKt__DeprecatedKt$toMap$2 channelsKt__DeprecatedKt$toMap$2;
        ReceiveChannel<? extends Pair<? extends K, ? extends V>> receiveChannel2;
        Throwable th2;
        ChannelIterator it;
        M m12;
        Object objMo151332b;
        if (interfaceC35446e instanceof ChannelsKt__DeprecatedKt$toMap$2) {
            channelsKt__DeprecatedKt$toMap$2 = (ChannelsKt__DeprecatedKt$toMap$2) interfaceC35446e;
            int i11 = channelsKt__DeprecatedKt$toMap$2.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$toMap$2.label = i11 - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$toMap$2 = new ChannelsKt__DeprecatedKt$toMap$2(interfaceC35446e);
            }
        }
        Object obj = channelsKt__DeprecatedKt$toMap$2.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelsKt__DeprecatedKt$toMap$2.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            try {
                receiveChannel2 = receiveChannel;
                it = receiveChannel.iterator();
                m12 = m11;
                channelsKt__DeprecatedKt$toMap$2.L$0 = m12;
                channelsKt__DeprecatedKt$toMap$2.L$1 = receiveChannel2;
                channelsKt__DeprecatedKt$toMap$2.L$2 = it;
                channelsKt__DeprecatedKt$toMap$2.label = 1;
                objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$toMap$2);
                if (objMo151332b != objM143544l) {
                }
            } catch (Throwable th3) {
                receiveChannel2 = receiveChannel;
                th2 = th3;
                throw th2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) channelsKt__DeprecatedKt$toMap$2.L$2;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$toMap$2.L$1;
            Map map = (Map) channelsKt__DeprecatedKt$toMap$2.L$0;
            try {
                C35328a1.m140697n(obj);
                ?? r22 = map;
                if (!((Boolean) obj).booleanValue()) {
                    Pair pair = (Pair) it.next();
                    r22.put(pair.getFirst(), pair.getSecond());
                    m12 = r22;
                    channelsKt__DeprecatedKt$toMap$2.L$0 = m12;
                    channelsKt__DeprecatedKt$toMap$2.L$1 = receiveChannel2;
                    channelsKt__DeprecatedKt$toMap$2.L$2 = it;
                    channelsKt__DeprecatedKt$toMap$2.label = 1;
                    objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$toMap$2);
                    if (objMo151332b != objM143544l) {
                        return objM143544l;
                    }
                    r22 = m12;
                    obj = objMo151332b;
                    if (!((Boolean) obj).booleanValue()) {
                        C35487h2 c35487h2 = C35487h2.f133515a;
                        C36818l.m151561b(receiveChannel2, null);
                        return r22;
                    }
                }
            } catch (Throwable th4) {
                th2 = th4;
                try {
                    throw th2;
                } catch (Throwable th5) {
                    C36818l.m151561b(receiveChannel2, th2);
                    throw th5;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object m151411a(ReceiveChannel receiveChannel, InterfaceC35446e interfaceC35446e) throws Throwable {
        ChannelsKt__DeprecatedKt$any$1 channelsKt__DeprecatedKt$any$1;
        if (interfaceC35446e instanceof ChannelsKt__DeprecatedKt$any$1) {
            channelsKt__DeprecatedKt$any$1 = (ChannelsKt__DeprecatedKt$any$1) interfaceC35446e;
            int i11 = channelsKt__DeprecatedKt$any$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$any$1.label = i11 - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$any$1 = new ChannelsKt__DeprecatedKt$any$1(interfaceC35446e);
            }
        }
        Object objMo151332b = channelsKt__DeprecatedKt$any$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelsKt__DeprecatedKt$any$1.label;
        try {
            if (i12 == 0) {
                C35328a1.m140697n(objMo151332b);
                ChannelIterator it = receiveChannel.iterator();
                channelsKt__DeprecatedKt$any$1.L$0 = receiveChannel;
                channelsKt__DeprecatedKt$any$1.label = 1;
                objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$any$1);
                if (objMo151332b == objM143544l) {
                    return objM143544l;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                receiveChannel = (ReceiveChannel) channelsKt__DeprecatedKt$any$1.L$0;
                C35328a1.m140697n(objMo151332b);
            }
            C36818l.m151561b(receiveChannel, null);
            return objMo151332b;
        } finally {
        }
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: b */
    public static final InterfaceC39210l<Throwable, C35487h2> m151413b(@NotNull final ReceiveChannel<?> receiveChannel) {
        return new InterfaceC39210l<Throwable, C35487h2>() { // from class: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$consumes$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
                invoke2(th2);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Throwable th2) {
                C36818l.m151561b(receiveChannel, th2);
            }
        };
    }

    @InterfaceC36762y0
    @Nullable
    /* renamed from: b0 */
    public static final <E> Object m151414b0(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull InterfaceC35446e<? super Set<E>> interfaceC35446e) {
        return C36818l.m151570f0(receiveChannel, new LinkedHashSet(), interfaceC35446e);
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: c */
    public static final InterfaceC39210l<Throwable, C35487h2> m151415c(@NotNull final ReceiveChannel<?>... receiveChannelArr) {
        return new InterfaceC39210l<Throwable, C35487h2>() { // from class: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$consumesAll$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) throws Throwable {
                invoke2(th2);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Throwable th2) throws Throwable {
                Throwable th3 = null;
                for (ReceiveChannel<?> receiveChannel : receiveChannelArr) {
                    try {
                        C36818l.m151561b(receiveChannel, th2);
                    } catch (Throwable th4) {
                        if (th3 == null) {
                            th3 = th4;
                        } else {
                            C36585s.m149258a(th3, th4);
                        }
                    }
                }
                if (th3 != null) {
                    throw th3;
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069 A[Catch: all -> 0x0035, TryCatch #2 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x0061, B:27:0x0069, B:28:0x0073), top: B:43:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0073 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #2 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x0061, B:27:0x0069, B:28:0x0073), top: B:43:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005e -> B:25:0x0061). Please report as a decompilation issue!!! */
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object m151417d(ReceiveChannel receiveChannel, InterfaceC35446e interfaceC35446e) throws Throwable {
        ChannelsKt__DeprecatedKt$count$1 channelsKt__DeprecatedKt$count$1;
        ReceiveChannel receiveChannel2;
        Throwable th2;
        Ref.IntRef intRef;
        ReceiveChannel receiveChannel3;
        ChannelIterator it;
        Object objMo151332b;
        if (interfaceC35446e instanceof ChannelsKt__DeprecatedKt$count$1) {
            channelsKt__DeprecatedKt$count$1 = (ChannelsKt__DeprecatedKt$count$1) interfaceC35446e;
            int i11 = channelsKt__DeprecatedKt$count$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$count$1.label = i11 - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$count$1 = new ChannelsKt__DeprecatedKt$count$1(interfaceC35446e);
            }
        }
        Object obj = channelsKt__DeprecatedKt$count$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelsKt__DeprecatedKt$count$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            try {
                intRef = new Ref.IntRef();
                receiveChannel3 = receiveChannel;
                it = receiveChannel.iterator();
                channelsKt__DeprecatedKt$count$1.L$0 = intRef;
                channelsKt__DeprecatedKt$count$1.L$1 = receiveChannel3;
                channelsKt__DeprecatedKt$count$1.L$2 = it;
                channelsKt__DeprecatedKt$count$1.label = 1;
                objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$count$1);
                if (objMo151332b != objM143544l) {
                }
            } catch (Throwable th3) {
                receiveChannel2 = receiveChannel;
                th2 = th3;
                throw th2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) channelsKt__DeprecatedKt$count$1.L$2;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$count$1.L$1;
            intRef = (Ref.IntRef) channelsKt__DeprecatedKt$count$1.L$0;
            try {
                C35328a1.m140697n(obj);
                if (!((Boolean) obj).booleanValue()) {
                    it.next();
                    intRef.element++;
                    receiveChannel3 = receiveChannel2;
                    try {
                        channelsKt__DeprecatedKt$count$1.L$0 = intRef;
                        channelsKt__DeprecatedKt$count$1.L$1 = receiveChannel3;
                        channelsKt__DeprecatedKt$count$1.L$2 = it;
                        channelsKt__DeprecatedKt$count$1.label = 1;
                        objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$count$1);
                        if (objMo151332b != objM143544l) {
                            return objM143544l;
                        }
                        receiveChannel2 = receiveChannel3;
                        obj = objMo151332b;
                        if (!((Boolean) obj).booleanValue()) {
                            C35487h2 c35487h2 = C35487h2.f133515a;
                            C36818l.m151561b(receiveChannel2, null);
                            return C33543a.m135782f(intRef.element);
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                        receiveChannel2 = receiveChannel3;
                        try {
                            throw th2;
                        } catch (Throwable th5) {
                            C36818l.m151561b(receiveChannel2, th2);
                            throw th5;
                        }
                    }
                }
            } catch (Throwable th6) {
                th2 = th6;
                throw th2;
            }
        }
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: d0 */
    public static final /* synthetic */ ReceiveChannel m151418d0(ReceiveChannel receiveChannel, InterfaceC35450i interfaceC35450i) {
        return ProduceKt.m151453f(C37223u1.f137569a, interfaceC35450i, 0, null, C36818l.m151571g(receiveChannel), new ChannelsKt__DeprecatedKt$withIndex$1(receiveChannel, null), 6, null);
    }

    /* renamed from: e0 */
    public static /* synthetic */ ReceiveChannel m151420e0(ReceiveChannel receiveChannel, InterfaceC35450i interfaceC35450i, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = C36829d1.m151625g();
        }
        return m151418d0(receiveChannel, interfaceC35450i);
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: f */
    public static final <E, K> ReceiveChannel<E> m151421f(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC39214p<? super E, ? super InterfaceC35446e<? super K>, ? extends Object> interfaceC39214p) {
        return ProduceKt.m151453f(C37223u1.f137569a, interfaceC35450i, 0, null, C36818l.m151571g(receiveChannel), new ChannelsKt__DeprecatedKt$distinctBy$1(receiveChannel, interfaceC39214p, null), 6, null);
    }

    /* renamed from: g */
    public static /* synthetic */ ReceiveChannel m151423g(ReceiveChannel receiveChannel, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = C36829d1.m151625g();
        }
        return C36818l.m151579k(receiveChannel, interfaceC35450i, interfaceC39214p);
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: g0 */
    public static final <E, R, V> ReceiveChannel<V> m151424g0(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull ReceiveChannel<? extends R> receiveChannel2, @NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC39214p<? super E, ? super R, ? extends V> interfaceC39214p) {
        return ProduceKt.m151453f(C37223u1.f137569a, interfaceC35450i, 0, null, C36818l.m151573h(receiveChannel, receiveChannel2), new ChannelsKt__DeprecatedKt$zip$2(receiveChannel2, receiveChannel, interfaceC39214p, null), 6, null);
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: h */
    public static final /* synthetic */ ReceiveChannel m151425h(ReceiveChannel receiveChannel, int i11, InterfaceC35450i interfaceC35450i) {
        return ProduceKt.m151453f(C37223u1.f137569a, interfaceC35450i, 0, null, C36818l.m151571g(receiveChannel), new ChannelsKt__DeprecatedKt$drop$1(i11, receiveChannel, null), 6, null);
    }

    /* renamed from: h0 */
    public static /* synthetic */ ReceiveChannel m151426h0(ReceiveChannel receiveChannel, ReceiveChannel receiveChannel2, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            interfaceC35450i = C36829d1.m151625g();
        }
        return C36818l.m151592q0(receiveChannel, receiveChannel2, interfaceC35450i, interfaceC39214p);
    }

    /* renamed from: i */
    public static /* synthetic */ ReceiveChannel m151427i(ReceiveChannel receiveChannel, int i11, InterfaceC35450i interfaceC35450i, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            interfaceC35450i = C36829d1.m151625g();
        }
        return m151425h(receiveChannel, i11, interfaceC35450i);
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: j */
    public static final /* synthetic */ ReceiveChannel m151428j(ReceiveChannel receiveChannel, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p) {
        return ProduceKt.m151453f(C37223u1.f137569a, interfaceC35450i, 0, null, C36818l.m151571g(receiveChannel), new ChannelsKt__DeprecatedKt$dropWhile$1(receiveChannel, interfaceC39214p, null), 6, null);
    }

    /* renamed from: k */
    public static /* synthetic */ ReceiveChannel m151429k(ReceiveChannel receiveChannel, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = C36829d1.m151625g();
        }
        return m151428j(receiveChannel, interfaceC35450i, interfaceC39214p);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0060 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #2 {all -> 0x003a, blocks: (B:12:0x0036, B:25:0x0066, B:27:0x006e, B:33:0x007f, B:34:0x0096), top: B:46:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007f A[Catch: all -> 0x003a, TRY_ENTER, TryCatch #2 {all -> 0x003a, blocks: (B:12:0x0036, B:25:0x0066, B:27:0x006e, B:33:0x007f, B:34:0x0096), top: B:46:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0061 -> B:25:0x0066). Please report as a decompilation issue!!! */
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object m151430l(ReceiveChannel receiveChannel, int i11, InterfaceC35446e interfaceC35446e) throws Throwable {
        ChannelsKt__DeprecatedKt$elementAt$1 channelsKt__DeprecatedKt$elementAt$1;
        ReceiveChannel receiveChannel2;
        Throwable th2;
        ChannelIterator it;
        int i12;
        Object objMo151332b;
        if (interfaceC35446e instanceof ChannelsKt__DeprecatedKt$elementAt$1) {
            channelsKt__DeprecatedKt$elementAt$1 = (ChannelsKt__DeprecatedKt$elementAt$1) interfaceC35446e;
            int i13 = channelsKt__DeprecatedKt$elementAt$1.label;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$elementAt$1.label = i13 - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$elementAt$1 = new ChannelsKt__DeprecatedKt$elementAt$1(interfaceC35446e);
            }
        }
        Object obj = channelsKt__DeprecatedKt$elementAt$1.result;
        Object objM143544l = C35460b.m143544l();
        int i14 = channelsKt__DeprecatedKt$elementAt$1.label;
        try {
            if (i14 == 0) {
                C35328a1.m140697n(obj);
                if (i11 < 0) {
                    throw new IndexOutOfBoundsException("ReceiveChannel doesn't contain element at index " + i11 + '.');
                }
                it = receiveChannel.iterator();
                i12 = 0;
                channelsKt__DeprecatedKt$elementAt$1.L$0 = receiveChannel;
                channelsKt__DeprecatedKt$elementAt$1.L$1 = it;
                channelsKt__DeprecatedKt$elementAt$1.I$0 = i11;
                channelsKt__DeprecatedKt$elementAt$1.I$1 = i12;
                channelsKt__DeprecatedKt$elementAt$1.label = 1;
                objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$elementAt$1);
                if (objMo151332b != objM143544l) {
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i15 = channelsKt__DeprecatedKt$elementAt$1.I$1;
                i11 = channelsKt__DeprecatedKt$elementAt$1.I$0;
                ChannelIterator channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$elementAt$1.L$1;
                receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$elementAt$1.L$0;
                try {
                    C35328a1.m140697n(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        Object next = channelIterator.next();
                        int i16 = i15 + 1;
                        if (i11 == i15) {
                            C36818l.m151561b(receiveChannel2, null);
                            return next;
                        }
                        it = channelIterator;
                        receiveChannel = receiveChannel2;
                        i12 = i16;
                        channelsKt__DeprecatedKt$elementAt$1.L$0 = receiveChannel;
                        channelsKt__DeprecatedKt$elementAt$1.L$1 = it;
                        channelsKt__DeprecatedKt$elementAt$1.I$0 = i11;
                        channelsKt__DeprecatedKt$elementAt$1.I$1 = i12;
                        channelsKt__DeprecatedKt$elementAt$1.label = 1;
                        objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$elementAt$1);
                        if (objMo151332b != objM143544l) {
                            return objM143544l;
                        }
                        receiveChannel2 = receiveChannel;
                        i15 = i12;
                        channelIterator = it;
                        obj = objMo151332b;
                        if (!((Boolean) obj).booleanValue()) {
                            throw new IndexOutOfBoundsException("ReceiveChannel doesn't contain element at index " + i11 + '.');
                        }
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    try {
                        throw th2;
                    } catch (Throwable th4) {
                        C36818l.m151561b(receiveChannel2, th2);
                        throw th4;
                    }
                }
            }
        } catch (Throwable th5) {
            receiveChannel2 = receiveChannel;
            th2 = th5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0064 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071 A[Catch: all -> 0x0081, TRY_LEAVE, TryCatch #0 {all -> 0x0081, blocks: (B:27:0x0069, B:29:0x0071, B:23:0x0054, B:22:0x004f), top: B:43:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0065 -> B:27:0x0069). Please report as a decompilation issue!!! */
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object m151431m(ReceiveChannel receiveChannel, int i11, InterfaceC35446e interfaceC35446e) throws Throwable {
        ChannelsKt__DeprecatedKt$elementAtOrNull$1 channelsKt__DeprecatedKt$elementAtOrNull$1;
        ChannelIterator it;
        int i12;
        Throwable th2;
        ReceiveChannel receiveChannel2;
        Object objMo151332b;
        if (interfaceC35446e instanceof ChannelsKt__DeprecatedKt$elementAtOrNull$1) {
            channelsKt__DeprecatedKt$elementAtOrNull$1 = (ChannelsKt__DeprecatedKt$elementAtOrNull$1) interfaceC35446e;
            int i13 = channelsKt__DeprecatedKt$elementAtOrNull$1.label;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$elementAtOrNull$1.label = i13 - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$elementAtOrNull$1 = new ChannelsKt__DeprecatedKt$elementAtOrNull$1(interfaceC35446e);
            }
        }
        Object obj = channelsKt__DeprecatedKt$elementAtOrNull$1.result;
        Object objM143544l = C35460b.m143544l();
        int i14 = channelsKt__DeprecatedKt$elementAtOrNull$1.label;
        if (i14 == 0) {
            C35328a1.m140697n(obj);
            if (i11 < 0) {
                C36818l.m151561b(receiveChannel, null);
                return null;
            }
            try {
                it = receiveChannel.iterator();
                i12 = 0;
                channelsKt__DeprecatedKt$elementAtOrNull$1.L$0 = receiveChannel;
                channelsKt__DeprecatedKt$elementAtOrNull$1.L$1 = it;
                channelsKt__DeprecatedKt$elementAtOrNull$1.I$0 = i11;
                channelsKt__DeprecatedKt$elementAtOrNull$1.I$1 = i12;
                channelsKt__DeprecatedKt$elementAtOrNull$1.label = 1;
                objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$elementAtOrNull$1);
                if (objMo151332b != objM143544l) {
                }
            } catch (Throwable th3) {
                receiveChannel2 = receiveChannel;
                th2 = th3;
                throw th2;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i15 = channelsKt__DeprecatedKt$elementAtOrNull$1.I$1;
            i11 = channelsKt__DeprecatedKt$elementAtOrNull$1.I$0;
            ChannelIterator channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$elementAtOrNull$1.L$1;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$elementAtOrNull$1.L$0;
            try {
                C35328a1.m140697n(obj);
                i12 = i15;
                receiveChannel = receiveChannel2;
                ChannelsKt__DeprecatedKt$elementAtOrNull$1 channelsKt__DeprecatedKt$elementAtOrNull$12 = channelsKt__DeprecatedKt$elementAtOrNull$1;
                ChannelIterator channelIterator2 = channelIterator;
                if (!((Boolean) obj).booleanValue()) {
                    Object next = channelIterator2.next();
                    int i16 = i12 + 1;
                    if (i11 == i12) {
                        C36818l.m151561b(receiveChannel, null);
                        return next;
                    }
                    it = channelIterator2;
                    channelsKt__DeprecatedKt$elementAtOrNull$1 = channelsKt__DeprecatedKt$elementAtOrNull$12;
                    i12 = i16;
                    channelsKt__DeprecatedKt$elementAtOrNull$1.L$0 = receiveChannel;
                    channelsKt__DeprecatedKt$elementAtOrNull$1.L$1 = it;
                    channelsKt__DeprecatedKt$elementAtOrNull$1.I$0 = i11;
                    channelsKt__DeprecatedKt$elementAtOrNull$1.I$1 = i12;
                    channelsKt__DeprecatedKt$elementAtOrNull$1.label = 1;
                    objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$elementAtOrNull$1);
                    if (objMo151332b != objM143544l) {
                        return objM143544l;
                    }
                    ChannelsKt__DeprecatedKt$elementAtOrNull$1 channelsKt__DeprecatedKt$elementAtOrNull$13 = channelsKt__DeprecatedKt$elementAtOrNull$1;
                    channelIterator2 = it;
                    obj = objMo151332b;
                    channelsKt__DeprecatedKt$elementAtOrNull$12 = channelsKt__DeprecatedKt$elementAtOrNull$13;
                    if (!((Boolean) obj).booleanValue()) {
                        C36818l.m151561b(receiveChannel, null);
                        return null;
                    }
                }
            } catch (Throwable th4) {
                th2 = th4;
                try {
                    throw th2;
                } catch (Throwable th5) {
                    C36818l.m151561b(receiveChannel2, th2);
                    throw th5;
                }
            }
        }
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: n */
    public static final <E> ReceiveChannel<E> m151432n(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC39214p<? super E, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39214p) {
        return ProduceKt.m151453f(C37223u1.f137569a, interfaceC35450i, 0, null, C36818l.m151571g(receiveChannel), new ChannelsKt__DeprecatedKt$filter$1(receiveChannel, interfaceC39214p, null), 6, null);
    }

    /* renamed from: o */
    public static /* synthetic */ ReceiveChannel m151433o(ReceiveChannel receiveChannel, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = C36829d1.m151625g();
        }
        return C36818l.m151595s(receiveChannel, interfaceC35450i, interfaceC39214p);
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: p */
    public static final /* synthetic */ ReceiveChannel m151434p(ReceiveChannel receiveChannel, InterfaceC35450i interfaceC35450i, InterfaceC39215q interfaceC39215q) {
        return ProduceKt.m151453f(C37223u1.f137569a, interfaceC35450i, 0, null, C36818l.m151571g(receiveChannel), new ChannelsKt__DeprecatedKt$filterIndexed$1(receiveChannel, interfaceC39215q, null), 6, null);
    }

    /* renamed from: q */
    public static /* synthetic */ ReceiveChannel m151435q(ReceiveChannel receiveChannel, InterfaceC35450i interfaceC35450i, InterfaceC39215q interfaceC39215q, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = C36829d1.m151625g();
        }
        return m151434p(receiveChannel, interfaceC35450i, interfaceC39215q);
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: r */
    public static final /* synthetic */ ReceiveChannel m151436r(ReceiveChannel receiveChannel, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p) {
        return C36818l.m151595s(receiveChannel, interfaceC35450i, new ChannelsKt__DeprecatedKt$filterNot$1(interfaceC39214p, null));
    }

    /* renamed from: s */
    public static /* synthetic */ ReceiveChannel m151437s(ReceiveChannel receiveChannel, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = C36829d1.m151625g();
        }
        return m151436r(receiveChannel, interfaceC35450i, interfaceC39214p);
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: t */
    public static final <E> ReceiveChannel<E> m151438t(@NotNull ReceiveChannel<? extends E> receiveChannel) {
        ReceiveChannel<E> receiveChannelM151433o = m151433o(receiveChannel, null, new ChannelsKt__DeprecatedKt$filterNotNull$1(null), 1, null);
        C35645f0.m144274n(receiveChannelM151433o, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveChannel<E of kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.filterNotNull>");
        return receiveChannelM151433o;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0065 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005d, B:27:0x0065, B:29:0x006b, B:21:0x004b, B:31:0x0070), top: B:40:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0070 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005d, B:27:0x0065, B:29:0x006b, B:21:0x004b, B:31:0x0070), top: B:40:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005a -> B:25:0x005d). Please report as a decompilation issue!!! */
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object m151439u(ReceiveChannel receiveChannel, Collection collection, InterfaceC35446e interfaceC35446e) throws Throwable {
        ChannelsKt__DeprecatedKt$filterNotNullTo$1 channelsKt__DeprecatedKt$filterNotNullTo$1;
        ReceiveChannel receiveChannel2;
        Throwable th2;
        ChannelIterator it;
        Collection collection2;
        Object objMo151332b;
        if (interfaceC35446e instanceof ChannelsKt__DeprecatedKt$filterNotNullTo$1) {
            channelsKt__DeprecatedKt$filterNotNullTo$1 = (ChannelsKt__DeprecatedKt$filterNotNullTo$1) interfaceC35446e;
            int i11 = channelsKt__DeprecatedKt$filterNotNullTo$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$filterNotNullTo$1.label = i11 - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$filterNotNullTo$1 = new ChannelsKt__DeprecatedKt$filterNotNullTo$1(interfaceC35446e);
            }
        }
        Object obj = channelsKt__DeprecatedKt$filterNotNullTo$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelsKt__DeprecatedKt$filterNotNullTo$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            try {
                receiveChannel2 = receiveChannel;
                it = receiveChannel.iterator();
                collection2 = collection;
                channelsKt__DeprecatedKt$filterNotNullTo$1.L$0 = collection2;
                channelsKt__DeprecatedKt$filterNotNullTo$1.L$1 = receiveChannel2;
                channelsKt__DeprecatedKt$filterNotNullTo$1.L$2 = it;
                channelsKt__DeprecatedKt$filterNotNullTo$1.label = 1;
                objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$filterNotNullTo$1);
                if (objMo151332b != objM143544l) {
                }
            } catch (Throwable th3) {
                receiveChannel2 = receiveChannel;
                th2 = th3;
                throw th2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) channelsKt__DeprecatedKt$filterNotNullTo$1.L$2;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$filterNotNullTo$1.L$1;
            Collection collection3 = (Collection) channelsKt__DeprecatedKt$filterNotNullTo$1.L$0;
            try {
                C35328a1.m140697n(obj);
                if (!((Boolean) obj).booleanValue()) {
                    C35487h2 c35487h2 = C35487h2.f133515a;
                    C36818l.m151561b(receiveChannel2, null);
                    return collection3;
                }
                Object next = it.next();
                if (next != null) {
                    collection3.add(next);
                }
                collection2 = collection3;
                channelsKt__DeprecatedKt$filterNotNullTo$1.L$0 = collection2;
                channelsKt__DeprecatedKt$filterNotNullTo$1.L$1 = receiveChannel2;
                channelsKt__DeprecatedKt$filterNotNullTo$1.L$2 = it;
                channelsKt__DeprecatedKt$filterNotNullTo$1.label = 1;
                objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$filterNotNullTo$1);
                if (objMo151332b != objM143544l) {
                    return objM143544l;
                }
                collection3 = collection2;
                obj = objMo151332b;
                if (!((Boolean) obj).booleanValue()) {
                }
            } catch (Throwable th4) {
                th2 = th4;
                try {
                    throw th2;
                } catch (Throwable th5) {
                    C36818l.m151561b(receiveChannel2, th2);
                    throw th5;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0089, code lost:
    
        if (r2.mo151192x(r8, r0) == r1) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0077 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:13:0x0034, B:28:0x006f, B:30:0x0077, B:32:0x007d, B:36:0x0090, B:20:0x0050), top: B:47:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0090 A[Catch: all -> 0x0038, TRY_LEAVE, TryCatch #1 {all -> 0x0038, blocks: (B:13:0x0034, B:28:0x006f, B:30:0x0077, B:32:0x007d, B:36:0x0090, B:20:0x0050), top: B:47:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v0, types: [kotlinx.coroutines.channels.s] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x007b -> B:35:0x008c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0089 -> B:35:0x008c). Please report as a decompilation issue!!! */
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object m151440v(ReceiveChannel receiveChannel, InterfaceC36825s interfaceC36825s, InterfaceC35446e interfaceC35446e) throws Throwable {
        ChannelsKt__DeprecatedKt$filterNotNullTo$3 channelsKt__DeprecatedKt$filterNotNullTo$3;
        ChannelIterator it;
        ChannelIterator channelIterator;
        InterfaceC36825s interfaceC36825s2;
        InterfaceC36825s interfaceC36825s3;
        Object objMo151332b;
        if (interfaceC35446e instanceof ChannelsKt__DeprecatedKt$filterNotNullTo$3) {
            channelsKt__DeprecatedKt$filterNotNullTo$3 = (ChannelsKt__DeprecatedKt$filterNotNullTo$3) interfaceC35446e;
            int i11 = channelsKt__DeprecatedKt$filterNotNullTo$3.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$filterNotNullTo$3.label = i11 - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$filterNotNullTo$3 = new ChannelsKt__DeprecatedKt$filterNotNullTo$3(interfaceC35446e);
            }
        }
        Object obj = channelsKt__DeprecatedKt$filterNotNullTo$3.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelsKt__DeprecatedKt$filterNotNullTo$3.label;
        try {
            if (i12 == 0) {
                C35328a1.m140697n(obj);
                try {
                    it = receiveChannel.iterator();
                    interfaceC36825s3 = interfaceC36825s;
                    channelsKt__DeprecatedKt$filterNotNullTo$3.L$0 = interfaceC36825s3;
                    channelsKt__DeprecatedKt$filterNotNullTo$3.L$1 = receiveChannel;
                    channelsKt__DeprecatedKt$filterNotNullTo$3.L$2 = it;
                    channelsKt__DeprecatedKt$filterNotNullTo$3.label = 1;
                    objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$filterNotNullTo$3);
                    if (objMo151332b != objM143544l) {
                    }
                    return objM143544l;
                } catch (Throwable th2) {
                    interfaceC36825s = receiveChannel;
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        C36818l.m151561b(interfaceC36825s, th);
                        throw th3;
                    }
                }
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$filterNotNullTo$3.L$2;
                ReceiveChannel receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$filterNotNullTo$3.L$1;
                interfaceC36825s2 = (InterfaceC36825s) channelsKt__DeprecatedKt$filterNotNullTo$3.L$0;
                C35328a1.m140697n(obj);
                ReceiveChannel receiveChannel3 = receiveChannel2;
                it = channelIterator;
                receiveChannel = receiveChannel3;
                interfaceC36825s3 = interfaceC36825s2;
                channelsKt__DeprecatedKt$filterNotNullTo$3.L$0 = interfaceC36825s3;
                channelsKt__DeprecatedKt$filterNotNullTo$3.L$1 = receiveChannel;
                channelsKt__DeprecatedKt$filterNotNullTo$3.L$2 = it;
                channelsKt__DeprecatedKt$filterNotNullTo$3.label = 1;
                objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$filterNotNullTo$3);
                if (objMo151332b != objM143544l) {
                    InterfaceC36825s interfaceC36825s4 = interfaceC36825s3;
                    interfaceC36825s = receiveChannel;
                    channelIterator = it;
                    obj = objMo151332b;
                    interfaceC36825s2 = interfaceC36825s4;
                    if (((Boolean) obj).booleanValue()) {
                        C35487h2 c35487h2 = C35487h2.f133515a;
                        C36818l.m151561b(interfaceC36825s, null);
                        return interfaceC36825s2;
                    }
                    Object next = channelIterator.next();
                    receiveChannel3 = interfaceC36825s;
                    if (next != null) {
                        channelsKt__DeprecatedKt$filterNotNullTo$3.L$0 = interfaceC36825s2;
                        channelsKt__DeprecatedKt$filterNotNullTo$3.L$1 = interfaceC36825s;
                        channelsKt__DeprecatedKt$filterNotNullTo$3.L$2 = channelIterator;
                        channelsKt__DeprecatedKt$filterNotNullTo$3.label = 2;
                        receiveChannel3 = interfaceC36825s;
                    }
                    it = channelIterator;
                    receiveChannel = receiveChannel3;
                    interfaceC36825s3 = interfaceC36825s2;
                    channelsKt__DeprecatedKt$filterNotNullTo$3.L$0 = interfaceC36825s3;
                    channelsKt__DeprecatedKt$filterNotNullTo$3.L$1 = receiveChannel;
                    channelsKt__DeprecatedKt$filterNotNullTo$3.L$2 = it;
                    channelsKt__DeprecatedKt$filterNotNullTo$3.label = 1;
                    objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$filterNotNullTo$3);
                    if (objMo151332b != objM143544l) {
                    }
                }
                return objM143544l;
            }
            channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$filterNotNullTo$3.L$2;
            ReceiveChannel receiveChannel4 = (ReceiveChannel) channelsKt__DeprecatedKt$filterNotNullTo$3.L$1;
            interfaceC36825s2 = (InterfaceC36825s) channelsKt__DeprecatedKt$filterNotNullTo$3.L$0;
            C35328a1.m140697n(obj);
            interfaceC36825s = receiveChannel4;
            if (((Boolean) obj).booleanValue()) {
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:12:0x002d, B:23:0x0054, B:25:0x005c, B:28:0x0065, B:29:0x006d), top: B:36:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065 A[Catch: all -> 0x0031, TRY_ENTER, TryCatch #0 {all -> 0x0031, blocks: (B:12:0x002d, B:23:0x0054, B:25:0x005c, B:28:0x0065, B:29:0x006d), top: B:36:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object m151441w(ReceiveChannel receiveChannel, InterfaceC35446e interfaceC35446e) throws Throwable {
        ChannelsKt__DeprecatedKt$first$1 channelsKt__DeprecatedKt$first$1;
        ReceiveChannel receiveChannel2;
        Throwable th2;
        ChannelIterator channelIterator;
        if (interfaceC35446e instanceof ChannelsKt__DeprecatedKt$first$1) {
            channelsKt__DeprecatedKt$first$1 = (ChannelsKt__DeprecatedKt$first$1) interfaceC35446e;
            int i11 = channelsKt__DeprecatedKt$first$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$first$1.label = i11 - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$first$1 = new ChannelsKt__DeprecatedKt$first$1(interfaceC35446e);
            }
        }
        Object obj = channelsKt__DeprecatedKt$first$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelsKt__DeprecatedKt$first$1.label;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$first$1.L$1;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$first$1.L$0;
            try {
                C35328a1.m140697n(obj);
                if (((Boolean) obj).booleanValue()) {
                    throw new NoSuchElementException("ReceiveChannel is empty.");
                }
                Object next = channelIterator.next();
                C36818l.m151561b(receiveChannel2, null);
                return next;
            } catch (Throwable th3) {
                th2 = th3;
                try {
                    throw th2;
                } catch (Throwable th4) {
                    C36818l.m151561b(receiveChannel2, th2);
                    throw th4;
                }
            }
        }
        C35328a1.m140697n(obj);
        try {
            ChannelIterator it = receiveChannel.iterator();
            channelsKt__DeprecatedKt$first$1.L$0 = receiveChannel;
            channelsKt__DeprecatedKt$first$1.L$1 = it;
            channelsKt__DeprecatedKt$first$1.label = 1;
            Object objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$first$1);
            if (objMo151332b == objM143544l) {
                return objM143544l;
            }
            receiveChannel2 = receiveChannel;
            channelIterator = it;
            obj = objMo151332b;
            if (((Boolean) obj).booleanValue()) {
            }
        } catch (Throwable th5) {
            receiveChannel2 = receiveChannel;
            th2 = th5;
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object m151442x(ReceiveChannel receiveChannel, InterfaceC35446e interfaceC35446e) throws Throwable {
        ChannelsKt__DeprecatedKt$firstOrNull$1 channelsKt__DeprecatedKt$firstOrNull$1;
        ReceiveChannel receiveChannel2;
        Throwable th2;
        ChannelIterator channelIterator;
        if (interfaceC35446e instanceof ChannelsKt__DeprecatedKt$firstOrNull$1) {
            channelsKt__DeprecatedKt$firstOrNull$1 = (ChannelsKt__DeprecatedKt$firstOrNull$1) interfaceC35446e;
            int i11 = channelsKt__DeprecatedKt$firstOrNull$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$firstOrNull$1.label = i11 - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$firstOrNull$1 = new ChannelsKt__DeprecatedKt$firstOrNull$1(interfaceC35446e);
            }
        }
        Object obj = channelsKt__DeprecatedKt$firstOrNull$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelsKt__DeprecatedKt$firstOrNull$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            try {
                ChannelIterator it = receiveChannel.iterator();
                channelsKt__DeprecatedKt$firstOrNull$1.L$0 = receiveChannel;
                channelsKt__DeprecatedKt$firstOrNull$1.L$1 = it;
                channelsKt__DeprecatedKt$firstOrNull$1.label = 1;
                Object objMo151332b = it.mo151332b(channelsKt__DeprecatedKt$firstOrNull$1);
                if (objMo151332b == objM143544l) {
                    return objM143544l;
                }
                receiveChannel2 = receiveChannel;
                channelIterator = it;
                obj = objMo151332b;
            } catch (Throwable th3) {
                receiveChannel2 = receiveChannel;
                th2 = th3;
                throw th2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$firstOrNull$1.L$1;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$firstOrNull$1.L$0;
            try {
                C35328a1.m140697n(obj);
            } catch (Throwable th4) {
                th2 = th4;
                try {
                    throw th2;
                } catch (Throwable th5) {
                    C36818l.m151561b(receiveChannel2, th2);
                    throw th5;
                }
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            C36818l.m151561b(receiveChannel2, null);
            return null;
        }
        Object next = channelIterator.next();
        C36818l.m151561b(receiveChannel2, null);
        return next;
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: y */
    public static final /* synthetic */ ReceiveChannel m151443y(ReceiveChannel receiveChannel, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p) {
        return ProduceKt.m151453f(C37223u1.f137569a, interfaceC35450i, 0, null, C36818l.m151571g(receiveChannel), new ChannelsKt__DeprecatedKt$flatMap$1(receiveChannel, interfaceC39214p, null), 6, null);
    }

    /* renamed from: z */
    public static /* synthetic */ ReceiveChannel m151444z(ReceiveChannel receiveChannel, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = C36829d1.m151625g();
        }
        return m151443y(receiveChannel, interfaceC35450i, interfaceC39214p);
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: I */
    public static final /* synthetic */ ReceiveChannel m151393I(ReceiveChannel receiveChannel, InterfaceC35450i interfaceC35450i, InterfaceC39215q interfaceC39215q) {
        return C36818l.m151601y(C36818l.m151544L(receiveChannel, interfaceC35450i, interfaceC39215q));
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /* renamed from: K */
    public static final /* synthetic */ ReceiveChannel m151395K(ReceiveChannel receiveChannel, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p) {
        return C36818l.m151601y(C36818l.m151542J(receiveChannel, interfaceC35450i, interfaceC39214p));
    }
}
