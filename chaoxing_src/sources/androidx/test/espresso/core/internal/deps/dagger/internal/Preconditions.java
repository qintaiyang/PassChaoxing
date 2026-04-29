package androidx.test.espresso.core.internal.deps.dagger.internal;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class Preconditions {
    public static Object checkNotNullFromProvides(Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    public static Object checkNotNull(Object obj) {
        obj.getClass();
        return obj;
    }
}
