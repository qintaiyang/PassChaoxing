package io.agora.rtc2;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RtcConnection {
    public String channelId;
    public int localUid;

    public enum CONNECTION_STATE_TYPE {
        CONNECTION_STATE_NOT_INITIALIZED(0),
        CONNECTION_STATE_DISCONNECTED(1),
        CONNECTION_STATE_CONNECTING(2),
        CONNECTION_STATE_CONNECTED(3),
        CONNECTION_STATE_RECONNECTING(4),
        CONNECTION_STATE_FAILED(5);

        private int value;

        public static int getValue(CONNECTION_STATE_TYPE type) {
            return type.value;
        }

        CONNECTION_STATE_TYPE(int v11) {
            this.value = v11;
        }
    }

    public RtcConnection() {
        this.channelId = null;
        this.localUid = 0;
    }

    public RtcConnection(String channelId, int uid) {
        this.channelId = channelId;
        this.localUid = uid;
    }

    public String toString() {
        return "channelId=" + this.channelId + "localUid=" + this.localUid;
    }
}
