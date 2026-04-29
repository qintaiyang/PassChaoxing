package com.tencent.cloud.stream.tts.core.p444ws;

import android.util.Log;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener;
import com.tencent.cloud.stream.tts.BuildConfig;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class WebSocketClient {
    public static final String TAG = "WebSocketClient";
    private CountDownLatch connectLatch;
    private WebsocketConnection connection;
    private ConnectionListener listener;
    private OkHttpClient okHttpClient;
    private WebsocketProfile websocketProfile;

    public void cancel() {
        if (this.connection != null) {
            Log.d(TAG, "close the websocket connection from cancel.");
            this.connection.close(1000, "close the websocket connection.");
            this.connection = null;
        }
        ConnectionListener connectionListener = this.listener;
        if (connectionListener != null) {
            connectionListener.onCancel();
        }
    }

    public Connection connect(ConnectionProfile connectionProfile, final ConnectionListener listener) throws Exception {
        this.listener = listener;
        this.connectLatch = new CountDownLatch(1);
        Request.Builder builder = new Request.Builder();
        builder.url(connectionProfile.getUrl());
        if (connectionProfile.getToken() != null) {
            builder.header(Constant.HEADER_TOKEN, connectionProfile.getToken());
        }
        builder.removeHeader("User-Agent").addHeader("User-Agent", String.format("Android-sdk-%s", BuildConfig.SDK_VERSION));
        Request requestBuild = builder.build();
        OkHttpClient okHttpClient = this.okHttpClient;
        NBSWebSocketListener nBSWebSocketListener = new NBSWebSocketListener() { // from class: com.tencent.cloud.stream.tts.core.ws.WebSocketClient.1
            @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
            public void onMessage(@NotNull WebSocket webSocket, @NotNull String text) {
                super.onMessage(webSocket, text);
                ConnectionListener connectionListener = listener;
                if (connectionListener != null) {
                    connectionListener.onMessage(text);
                }
                Log.i(WebSocketClient.TAG, "websocket onMessage text: " + text);
            }

            @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
            public void onClosed(@NotNull WebSocket webSocket, int code, @NotNull String reason) {
                super.onClosed(webSocket, code, reason);
                ConnectionListener connectionListener = listener;
                if (connectionListener != null) {
                    connectionListener.onClose(code, reason);
                }
                Log.d(WebSocketClient.TAG, "websocket onClosed: " + reason);
            }

            @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
            public void onClosing(@NotNull WebSocket webSocket, int code, @NotNull String reason) {
                super.onClosing(webSocket, code, reason);
                ConnectionListener connectionListener = listener;
                if (connectionListener != null) {
                    connectionListener.onClose(code, reason);
                }
                Log.d(WebSocketClient.TAG, "websocket onClosing: " + reason);
            }

            @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
            public void onFailure(@NotNull WebSocket webSocket, @NotNull Throwable t11, @Nullable Response response) throws IOException {
                super.onFailure(webSocket, t11, response);
                if (response != null) {
                    response.close();
                }
                if (WebSocketClient.this.connectLatch != null) {
                    WebSocketClient.this.connectLatch.countDown();
                }
            }

            @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
            public void onOpen(@NotNull WebSocket webSocket, @NotNull Response response) {
                super.onOpen(webSocket, response);
                WebSocketClient.this.connection = new WebsocketConnection(webSocket);
                if (WebSocketClient.this.connectLatch != null) {
                    WebSocketClient.this.connectLatch.countDown();
                }
                Log.d(WebSocketClient.TAG, "websocket onOpen: " + response.message());
            }

            @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
            public void onMessage(@NotNull WebSocket webSocket, @NotNull ByteString bytes) {
                super.onMessage(webSocket, bytes);
                if (listener != null) {
                    listener.onMessage(ByteBuffer.wrap(bytes.toByteArray()));
                }
                Log.d(WebSocketClient.TAG, "websocket onMessage bytes: " + bytes.size());
            }
        };
        if (C0264s.m968a(okHttpClient)) {
            NBSOkHttp3Instrumentation.newWebSocket(okHttpClient, requestBuild, nBSWebSocketListener);
        } else {
            okHttpClient.newWebSocket(requestBuild, nBSWebSocketListener);
        }
        this.connectLatch.await(this.websocketProfile.getConnectTimeout(), TimeUnit.MILLISECONDS);
        return this.connection;
    }

    public void disconnect() {
        if (this.connection != null) {
            Log.d(TAG, "close the websocket connection from disconnect.");
            this.connection.close(1000, "close the websocket connection.");
            this.connection = null;
        }
        ConnectionListener connectionListener = this.listener;
        if (connectionListener != null) {
            connectionListener.onClose(1000, "close the websocket connection.");
        }
    }

    public WebSocketClient(WebsocketProfile profile) {
        OkHttpClient okHttpClientBuilderInit;
        this.websocketProfile = profile;
        OkHttpClient.Builder builderConnectTimeout = new OkHttpClient.Builder().connectTimeout(profile.getConnectTimeout(), TimeUnit.MILLISECONDS);
        if (!C0264s.m968a(builderConnectTimeout)) {
            okHttpClientBuilderInit = builderConnectTimeout.build();
        } else {
            okHttpClientBuilderInit = NBSOkHttp3Instrumentation.builderInit(builderConnectTimeout);
        }
        this.okHttpClient = okHttpClientBuilderInit;
    }
}
