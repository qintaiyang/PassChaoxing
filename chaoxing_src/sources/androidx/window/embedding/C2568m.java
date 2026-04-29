package androidx.window.embedding;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.window.embedding.EmbeddingBackend;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: androidx.window.embedding.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C2568m {
    static {
        EmbeddingBackend.Companion companion = EmbeddingBackend.Companion;
    }

    @InterfaceC38930o
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @NotNull
    /* renamed from: a */
    public static EmbeddingBackend m2317a(@NotNull Context context) {
        return EmbeddingBackend.Companion.getInstance(context);
    }

    @InterfaceC38930o
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public static void m2318b(@NotNull EmbeddingBackendDecorator embeddingBackendDecorator) {
        EmbeddingBackend.Companion.overrideDecorator(embeddingBackendDecorator);
    }

    @InterfaceC38930o
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: c */
    public static void m2319c() {
        EmbeddingBackend.Companion.reset();
    }
}
