package androidx.window.embedding;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public /* synthetic */ class EmbeddingBackend$Companion$overrideDecorator$1 extends FunctionReferenceImpl implements InterfaceC39210l<EmbeddingBackend, EmbeddingBackend> {
    @Override // q50.InterfaceC39210l
    @NotNull
    public final EmbeddingBackend invoke(@NotNull EmbeddingBackend p02) {
        C35645f0.m144276p(p02, "p0");
        return ((EmbeddingBackendDecorator) this.receiver).decorate(p02);
    }

    public EmbeddingBackend$Companion$overrideDecorator$1(Object obj) {
        super(1, obj, EmbeddingBackendDecorator.class, "decorate", "decorate(Landroidx/window/embedding/EmbeddingBackend;)Landroidx/window/embedding/EmbeddingBackend;", 0);
    }
}
