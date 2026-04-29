package androidx.activity.result.contract;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class ActivityResultContract<I, O> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SynchronousResult<T> {
        private final T value;

        public final T getValue() {
            return this.value;
        }

        public SynchronousResult(T t11) {
            this.value = t11;
        }
    }

    @NotNull
    public abstract Intent createIntent(@NotNull Context context, I i11);

    public abstract O parseResult(int i11, @Nullable Intent intent);

    @Nullable
    public SynchronousResult<O> getSynchronousResult(@NotNull Context context, I i11) {
        C35645f0.m144276p(context, "context");
        return null;
    }
}
