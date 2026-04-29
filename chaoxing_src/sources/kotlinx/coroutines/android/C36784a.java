package kotlinx.coroutines.android;

import android.os.Looper;
import java.util.List;
import kotlinx.coroutines.AbstractC37102m2;
import kotlinx.coroutines.internal.InterfaceC37031a0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.android.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36784a implements InterfaceC37031a0 {
    @Override // kotlinx.coroutines.internal.InterfaceC37031a0
    @NotNull
    /* renamed from: b */
    public String mo151099b() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // kotlinx.coroutines.internal.InterfaceC37031a0
    /* renamed from: a */
    public int mo151098a() {
        return 1073741823;
    }

    @Override // kotlinx.coroutines.internal.InterfaceC37031a0
    @NotNull
    /* renamed from: c */
    public AbstractC37102m2 mo151100c(@NotNull List<? extends InterfaceC37031a0> list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new HandlerContext(C36789f.m151107e(mainLooper, true), null, 2, null);
        }
        throw new IllegalStateException("The main looper is not available");
    }
}
