package okhttp3;

import kotlin.jvm.internal.C35645f0;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class WebSocketListener {
    public void onMessage(@NotNull WebSocket webSocket, @NotNull String text) {
        C35645f0.m144276p(webSocket, "webSocket");
        C35645f0.m144276p(text, "text");
    }

    public void onClosed(@NotNull WebSocket webSocket, int i11, @NotNull String reason) {
        C35645f0.m144276p(webSocket, "webSocket");
        C35645f0.m144276p(reason, "reason");
    }

    public void onClosing(@NotNull WebSocket webSocket, int i11, @NotNull String reason) {
        C35645f0.m144276p(webSocket, "webSocket");
        C35645f0.m144276p(reason, "reason");
    }

    public void onFailure(@NotNull WebSocket webSocket, @NotNull Throwable t11, @Nullable Response response) {
        C35645f0.m144276p(webSocket, "webSocket");
        C35645f0.m144276p(t11, "t");
    }

    public void onMessage(@NotNull WebSocket webSocket, @NotNull ByteString bytes) {
        C35645f0.m144276p(webSocket, "webSocket");
        C35645f0.m144276p(bytes, "bytes");
    }

    public void onOpen(@NotNull WebSocket webSocket, @NotNull Response response) {
        C35645f0.m144276p(webSocket, "webSocket");
        C35645f0.m144276p(response, "response");
    }
}
