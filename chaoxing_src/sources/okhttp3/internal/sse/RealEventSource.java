package okhttp3.internal.sse;

import androidx.activity.C0264s;
import androidx.core.app.NotificationCompat;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import java.io.IOException;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.p721io.C35493b;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.EventListener;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.sse.ServerSentEventReader;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class RealEventSource implements EventSource, ServerSentEventReader.Callback, Callback {
    private RealCall call;

    @NotNull
    private final EventSourceListener listener;

    @NotNull
    private final Request request;

    public RealEventSource(@NotNull Request request, @NotNull EventSourceListener listener) {
        C35645f0.m144276p(request, "request");
        C35645f0.m144276p(listener, "listener");
        this.request = request;
        this.listener = listener;
    }

    @Override // okhttp3.sse.EventSource
    public void cancel() {
        RealCall realCall = this.call;
        if (realCall == null) {
            C35645f0.m144260S(NotificationCompat.CATEGORY_CALL);
            realCall = null;
        }
        realCall.cancel();
    }

    public final void connect(@NotNull OkHttpClient client) {
        C35645f0.m144276p(client, "client");
        OkHttpClient.Builder builderEventListener = client.newBuilder().eventListener(EventListener.NONE);
        RealCall realCall = (RealCall) (!C0264s.m968a(builderEventListener) ? builderEventListener.build() : NBSOkHttp3Instrumentation.builderInit(builderEventListener)).newCall(this.request);
        this.call = realCall;
        if (realCall == null) {
            C35645f0.m144260S(NotificationCompat.CATEGORY_CALL);
            realCall = null;
        }
        realCall.enqueue(this);
    }

    @Override // okhttp3.internal.sse.ServerSentEventReader.Callback
    public void onEvent(@Nullable String str, @Nullable String str2, @NotNull String data) {
        C35645f0.m144276p(data, "data");
        this.listener.onEvent(this, str, str2, data);
    }

    @Override // okhttp3.Callback
    public void onFailure(@NotNull Call call, @NotNull IOException e11) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(e11, "e");
        this.listener.onFailure(this, e11, null);
    }

    @Override // okhttp3.Callback
    public void onResponse(@NotNull Call call, @NotNull Response response) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(response, "response");
        processResponse(response);
    }

    public final void processResponse(@NotNull Response response) {
        C35645f0.m144276p(response, "response");
        try {
            if (!response.isSuccessful()) {
                this.listener.onFailure(this, null, response);
                C35493b.m143717a(response, null);
                return;
            }
            ResponseBody responseBodyBody = response.body();
            C35645f0.m144273m(responseBodyBody);
            if (!isEventStream(responseBodyBody)) {
                this.listener.onFailure(this, new IllegalStateException(C35645f0.m144244C("Invalid content-type: ", responseBodyBody.contentType())), response);
                C35493b.m143717a(response, null);
                return;
            }
            RealCall realCall = this.call;
            if (realCall == null) {
                C35645f0.m144260S(NotificationCompat.CATEGORY_CALL);
                realCall = null;
            }
            realCall.timeoutEarlyExit();
            Response responseBuild = response.newBuilder().body(Util.EMPTY_RESPONSE).build();
            ServerSentEventReader serverSentEventReader = new ServerSentEventReader(responseBodyBody.source(), this);
            try {
                this.listener.onOpen(this, responseBuild);
                do {
                } while (serverSentEventReader.processNextEvent());
                this.listener.onClosed(this);
                C35487h2 c35487h2 = C35487h2.f133515a;
                C35493b.m143717a(response, null);
            } catch (Exception e11) {
                this.listener.onFailure(this, e11, responseBuild);
                C35493b.m143717a(response, null);
            }
        } finally {
        }
    }

    @Override // okhttp3.sse.EventSource
    @NotNull
    public Request request() {
        return this.request;
    }

    private final boolean isEventStream(ResponseBody responseBody) {
        MediaType mediaTypeContentType = responseBody.contentType();
        if (mediaTypeContentType == null || !C35645f0.m144267g(mediaTypeContentType.type(), "text") || !C35645f0.m144267g(mediaTypeContentType.subtype(), "event-stream")) {
            return false;
        }
        return true;
    }

    @Override // okhttp3.internal.sse.ServerSentEventReader.Callback
    public void onRetryChange(long j11) {
    }
}
