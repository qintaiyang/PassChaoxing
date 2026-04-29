package com.networkbench.agent.impl.instrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSCustomNetworkData {
    private long bytesReceived;
    private long bytesSent;
    private int totalTime;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {
        private long bytesReceived;
        private long bytesSent;
        private int totalTime;
        private String url;

        public NBSCustomNetworkData build() {
            return new NBSCustomNetworkData(this);
        }

        public Builder bytesReceived(long j11) {
            this.bytesReceived = j11;
            return this;
        }

        public Builder bytesSent(long j11) {
            this.bytesSent = j11;
            return this;
        }

        public Builder totalTime(int i11) {
            this.totalTime = i11;
            return this;
        }

        public Builder(String str) {
            this.url = str;
        }
    }

    private NBSCustomNetworkData(Builder builder) {
        this.url = builder.url;
        this.totalTime = builder.totalTime;
        this.bytesSent = builder.bytesSent;
        this.bytesReceived = builder.bytesReceived;
    }
}
