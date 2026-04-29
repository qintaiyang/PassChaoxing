package okhttp3.sse;

import kotlin.jvm.internal.C35645f0;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.sse.RealEventSource;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import okhttp3.sse.EventSources;
import org.apache.http.HttpHeaders;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class EventSources {

    @NotNull
    public static final EventSources INSTANCE = new EventSources();

    @InterfaceC38930o
    @NotNull
    public static final EventSource.Factory createFactory(@NotNull final OkHttpClient client) {
        C35645f0.m144276p(client, "client");
        return new EventSource.Factory() { // from class: m80.a
            @Override // okhttp3.sse.EventSource.Factory
            public final EventSource newEventSource(Request request, EventSourceListener eventSourceListener) {
                return EventSources.m170659createFactory$lambda1(client, request, eventSourceListener);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: createFactory$lambda-1, reason: not valid java name */
    public static final EventSource m170659createFactory$lambda1(OkHttpClient client, Request request, EventSourceListener listener) {
        C35645f0.m144276p(client, "$client");
        C35645f0.m144276p(request, "request");
        C35645f0.m144276p(listener, "listener");
        if (request.header(HttpHeaders.ACCEPT) == null) {
            request = request.newBuilder().addHeader(HttpHeaders.ACCEPT, "text/event-stream").build();
        }
        RealEventSource realEventSource = new RealEventSource(request, listener);
        realEventSource.connect(client);
        return realEventSource;
    }

    @InterfaceC38930o
    public static final void processResponse(@NotNull Response response, @NotNull EventSourceListener listener) {
        C35645f0.m144276p(response, "response");
        C35645f0.m144276p(listener, "listener");
        new RealEventSource(response.request(), listener).processResponse(response);
    }

    private EventSources() {
    }
}
