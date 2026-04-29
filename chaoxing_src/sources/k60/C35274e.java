package k60;

import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k60.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35274e {
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    /* renamed from: a */
    public static final <M extends GeneratedMessageLite.ExtendableMessage<M>, T> T m140397a(@NotNull GeneratedMessageLite.ExtendableMessage<M> extendableMessage, @NotNull GeneratedMessageLite.C36217f<M, T> extension) {
        C35645f0.m144276p(extendableMessage, "<this>");
        C35645f0.m144276p(extension, "extension");
        if (extendableMessage.hasExtension(extension)) {
            return (T) extendableMessage.getExtension(extension);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    /* renamed from: b */
    public static final <M extends GeneratedMessageLite.ExtendableMessage<M>, T> T m140398b(@NotNull GeneratedMessageLite.ExtendableMessage<M> extendableMessage, @NotNull GeneratedMessageLite.C36217f<M, List<T>> extension, int i11) {
        C35645f0.m144276p(extendableMessage, "<this>");
        C35645f0.m144276p(extension, "extension");
        if (i11 < extendableMessage.getExtensionCount(extension)) {
            return (T) extendableMessage.getExtension(extension, i11);
        }
        return null;
    }
}
