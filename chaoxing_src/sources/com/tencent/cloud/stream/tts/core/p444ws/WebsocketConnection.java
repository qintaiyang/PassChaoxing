package com.tencent.cloud.stream.tts.core.p444ws;

import okhttp3.WebSocket;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class WebsocketConnection implements Connection {
    WebSocket socket;

    @Override // com.tencent.cloud.stream.tts.core.p444ws.Connection
    public void close(int code, String msg) {
        WebSocket webSocket = this.socket;
        if (webSocket != null) {
            webSocket.close(code, msg);
            this.socket.cancel();
            this.socket = null;
        }
    }

    @Override // com.tencent.cloud.stream.tts.core.p444ws.Connection
    public boolean isActive() {
        return this.socket != null;
    }

    @Override // com.tencent.cloud.stream.tts.core.p444ws.Connection
    public void sendText(final String text) {
        WebSocket webSocket = this.socket;
        if (webSocket != null) {
            webSocket.send(text);
        }
    }

    public WebsocketConnection(WebSocket socket) {
        this.socket = socket;
    }

    @Override // com.tencent.cloud.stream.tts.core.p444ws.Connection
    public void sendPing() {
    }

    @Override // com.tencent.cloud.stream.tts.core.p444ws.Connection
    public void sendBinary(byte[] data) {
    }
}
