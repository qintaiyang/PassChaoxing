package androidx.test.espresso.core.internal.deps.guava.collect;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class Collections2 {
    public static StringBuilder newStringBuilderForCollection(int i11) {
        CollectPreconditions.checkNonnegative(i11, "size");
        return new StringBuilder((int) Math.min(i11 * 8, 1073741824L));
    }
}
