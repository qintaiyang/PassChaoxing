package androidx.recyclerview.selection;

import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Preconditions;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class ToolHandlerRegistry<T> {
    private final T mDefault;
    private final List<T> mHandlers = Arrays.asList(null, null, null, null, null);

    public void set(int i11, @Nullable T t11) {
        Preconditions.checkArgument(i11 >= 0 && i11 <= 4);
        Preconditions.checkState(this.mHandlers.get(i11) == null);
        this.mHandlers.set(i11, t11);
    }

    public T get(@NonNull MotionEvent motionEvent) {
        T t11 = this.mHandlers.get(motionEvent.getToolType(0));
        return t11 != null ? t11 : this.mDefault;
    }

    public ToolHandlerRegistry(@NonNull T t11) {
        Preconditions.checkArgument(t11 != null);
        this.mDefault = t11;
    }
}
