package com.tencent.cloud.stream.tts.core.p444ws;

import android.util.Log;
import com.tencent.cloud.stream.tts.core.exception.SynthesizerException;
import com.tencent.cloud.stream.tts.core.exception.SynthesizerExceptionType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SpeechClient {
    public static final String TAG = "SpeechClient";
    public static int connectMaxTryTimes = 3;
    public static int maxFramePayloadLength = 3276800;
    WebSocketClient client;

    public SpeechClient() {
        this(5000);
    }

    public Connection connect(ConnectionProfile connectionProfile, ConnectionListener listener) throws Exception {
        for (int i11 = 0; i11 <= connectMaxTryTimes; i11++) {
            try {
                return this.client.connect(connectionProfile, listener);
            } catch (Exception e11) {
                if (i11 == 2) {
                    String str = String.format("failed to connect to server after %d tries,error msg is :%s", Integer.valueOf(i11), e11.getMessage());
                    Log.e(TAG, str);
                    throw new SynthesizerException(SynthesizerExceptionType.CONNECT_SERVER_FAIL, str);
                }
                Thread.sleep(100L);
                Log.w(TAG, String.format("failed to connect to server the %d time:%s ,try again ", Integer.valueOf(i11), e11.getMessage()));
            }
        }
        return null;
    }

    public SpeechClient(int connectTimeout) {
        WebsocketProfile websocketProfileDefaultWebsocketProfile = WebsocketProfile.defaultWebsocketProfile();
        websocketProfileDefaultWebsocketProfile.setConnectTimeout(connectTimeout);
        this.client = new WebSocketClient(websocketProfileDefaultWebsocketProfile);
    }

    public void cancel() {
        this.client.cancel();
    }

    public void disconnect() {
        this.client.disconnect();
    }
}
