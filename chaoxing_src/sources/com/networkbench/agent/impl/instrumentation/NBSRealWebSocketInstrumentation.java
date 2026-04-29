package com.networkbench.agent.impl.instrumentation;

import com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29715z;
import com.networkbench.agent.impl.util.Logger;
import okhttp3.WebSocketListener;
import okhttp3.internal.p819ws.RealWebSocket;
import okio.ByteString;
import p064cb.C3171b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSRealWebSocketInstrumentation {
    private static final String TAG = "NBSAgent.NBSRealWebSocketInstrumentation";

    private static boolean isCollection() {
        return C29705p.m119822v().m119846X();
    }

    public static void onReadPong(Object obj, ByteString byteString) {
        try {
            if (isCollection() && obj != null && (obj instanceof RealWebSocket)) {
                WebSocketListener webSocketListener = (WebSocketListener) C29715z.m120090a(obj, C3171b.f3830i);
                if (webSocketListener instanceof NBSWebSocketListener) {
                    ((NBSWebSocketListener) webSocketListener).onReadPong(byteString);
                }
            }
        } catch (Throwable th2) {
            Logger.error(TAG, "websocket onReadPong", th2);
        }
    }

    public static void send(Object obj, ByteString byteString, int i11) {
        try {
            if (isCollection() && obj != null && (obj instanceof RealWebSocket)) {
                WebSocketListener webSocketListener = (WebSocketListener) C29715z.m120090a(obj, C3171b.f3830i);
                if (webSocketListener instanceof NBSWebSocketListener) {
                    ((NBSWebSocketListener) webSocketListener).send(byteString, i11);
                }
            }
        } catch (Throwable th2) {
            Logger.error(TAG, "websocket send", th2);
        }
    }

    public static void writePingFrame(Object obj) {
        try {
            if (isCollection() && obj != null && (obj instanceof RealWebSocket)) {
                WebSocketListener webSocketListener = (WebSocketListener) C29715z.m120090a(obj, C3171b.f3830i);
                if (webSocketListener instanceof NBSWebSocketListener) {
                    ((NBSWebSocketListener) webSocketListener).writePingFrame();
                }
            }
        } catch (Throwable th2) {
            Logger.error(TAG, "websocket send", th2);
        }
    }
}
