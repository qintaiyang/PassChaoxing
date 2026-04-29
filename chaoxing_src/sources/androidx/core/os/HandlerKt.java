package androidx.core.os;

import android.os.Handler;
import kotlin.C35487h2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class HandlerKt {
    @NotNull
    public static final Runnable postAtTime(@NotNull Handler handler, long j11, @Nullable Object obj, @NotNull InterfaceC39199a<C35487h2> interfaceC39199a) {
        HandlerKt$postAtTime$runnable$1 handlerKt$postAtTime$runnable$1 = new HandlerKt$postAtTime$runnable$1(interfaceC39199a);
        handler.postAtTime(handlerKt$postAtTime$runnable$1, obj, j11);
        return handlerKt$postAtTime$runnable$1;
    }

    public static /* synthetic */ Runnable postAtTime$default(Handler handler, long j11, Object obj, InterfaceC39199a interfaceC39199a, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            obj = null;
        }
        HandlerKt$postAtTime$runnable$1 handlerKt$postAtTime$runnable$1 = new HandlerKt$postAtTime$runnable$1(interfaceC39199a);
        handler.postAtTime(handlerKt$postAtTime$runnable$1, obj, j11);
        return handlerKt$postAtTime$runnable$1;
    }

    @NotNull
    public static final Runnable postDelayed(@NotNull Handler handler, long j11, @Nullable Object obj, @NotNull InterfaceC39199a<C35487h2> interfaceC39199a) {
        HandlerKt$postDelayed$runnable$1 handlerKt$postDelayed$runnable$1 = new HandlerKt$postDelayed$runnable$1(interfaceC39199a);
        if (obj == null) {
            handler.postDelayed(handlerKt$postDelayed$runnable$1, j11);
            return handlerKt$postDelayed$runnable$1;
        }
        HandlerCompat.postDelayed(handler, handlerKt$postDelayed$runnable$1, obj, j11);
        return handlerKt$postDelayed$runnable$1;
    }

    public static /* synthetic */ Runnable postDelayed$default(Handler handler, long j11, Object obj, InterfaceC39199a interfaceC39199a, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            obj = null;
        }
        HandlerKt$postDelayed$runnable$1 handlerKt$postDelayed$runnable$1 = new HandlerKt$postDelayed$runnable$1(interfaceC39199a);
        if (obj == null) {
            handler.postDelayed(handlerKt$postDelayed$runnable$1, j11);
            return handlerKt$postDelayed$runnable$1;
        }
        HandlerCompat.postDelayed(handler, handlerKt$postDelayed$runnable$1, obj, j11);
        return handlerKt$postDelayed$runnable$1;
    }
}
