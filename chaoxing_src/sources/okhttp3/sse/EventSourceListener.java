package okhttp3.sse;

import kotlin.jvm.internal.C35645f0;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class EventSourceListener {
    public void onClosed(@NotNull EventSource eventSource) {
        C35645f0.m144276p(eventSource, "eventSource");
    }

    public void onEvent(@NotNull EventSource eventSource, @Nullable String str, @Nullable String str2, @NotNull String data) {
        C35645f0.m144276p(eventSource, "eventSource");
        C35645f0.m144276p(data, "data");
    }

    public void onFailure(@NotNull EventSource eventSource, @Nullable Throwable th2, @Nullable Response response) {
        C35645f0.m144276p(eventSource, "eventSource");
    }

    public void onOpen(@NotNull EventSource eventSource, @NotNull Response response) {
        C35645f0.m144276p(eventSource, "eventSource");
        C35645f0.m144276p(response, "response");
    }
}
