package kotlinx.coroutines.channels;

import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlinx.coroutines.channels.C36816j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.channels.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36815i {
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Since 1.4.0, binary compatibility with earlier versions")
    /* renamed from: a */
    public static final /* synthetic */ InterfaceC36813g m151494a(int i11) {
        return m151497d(i11, null, null, 6, null);
    }

    @NotNull
    /* renamed from: b */
    public static final <E> InterfaceC36813g<E> m151495b(int i11, @NotNull BufferOverflow bufferOverflow, @Nullable InterfaceC39210l<? super E, C35487h2> interfaceC39210l) {
        if (i11 == -2) {
            return bufferOverflow == BufferOverflow.SUSPEND ? new BufferedChannel(InterfaceC36813g.f136788z0.m151491a(), interfaceC39210l) : new C36820n(1, bufferOverflow, interfaceC39210l);
        }
        if (i11 != -1) {
            return i11 != 0 ? i11 != Integer.MAX_VALUE ? bufferOverflow == BufferOverflow.SUSPEND ? new BufferedChannel(i11, interfaceC39210l) : new C36820n(i11, bufferOverflow, interfaceC39210l) : new BufferedChannel(Integer.MAX_VALUE, interfaceC39210l) : bufferOverflow == BufferOverflow.SUSPEND ? new BufferedChannel(0, interfaceC39210l) : new C36820n(1, bufferOverflow, interfaceC39210l);
        }
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            return new C36820n(1, BufferOverflow.DROP_OLDEST, interfaceC39210l);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC36813g m151496c(int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        return m151494a(i11);
    }

    /* renamed from: d */
    public static /* synthetic */ InterfaceC36813g m151497d(int i11, BufferOverflow bufferOverflow, InterfaceC39210l interfaceC39210l, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        if ((i12 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        if ((i12 & 4) != 0) {
            interfaceC39210l = null;
        }
        return m151495b(i11, bufferOverflow, interfaceC39210l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static final <T> T m151498e(@NotNull Object obj, @NotNull InterfaceC39210l<? super Throwable, ? extends T> interfaceC39210l) {
        return obj instanceof C36816j.c ? interfaceC39210l.invoke(C36816j.m151507f(obj)) : obj;
    }

    @NotNull
    /* renamed from: f */
    public static final <T> Object m151499f(@NotNull Object obj, @NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        if (obj instanceof C36816j.a) {
            interfaceC39210l.invoke(C36816j.m151507f(obj));
        }
        return obj;
    }

    @NotNull
    /* renamed from: g */
    public static final <T> Object m151500g(@NotNull Object obj, @NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        if (obj instanceof C36816j.c) {
            interfaceC39210l.invoke(C36816j.m151507f(obj));
        }
        return obj;
    }

    @NotNull
    /* renamed from: h */
    public static final <T> Object m151501h(@NotNull Object obj, @NotNull InterfaceC39210l<? super T, C35487h2> interfaceC39210l) {
        if (!(obj instanceof C36816j.c)) {
            interfaceC39210l.invoke(obj);
        }
        return obj;
    }
}
