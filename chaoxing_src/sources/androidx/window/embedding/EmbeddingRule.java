package androidx.window.embedding;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class EmbeddingRule {

    @Nullable
    private final String tag;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EmbeddingRule) {
            return C35645f0.m144267g(this.tag, ((EmbeddingRule) obj).tag);
        }
        return false;
    }

    @Nullable
    public final String getTag() {
        return this.tag;
    }

    public int hashCode() {
        String str = this.tag;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public EmbeddingRule(@Nullable String str) {
        this.tag = str;
    }
}
