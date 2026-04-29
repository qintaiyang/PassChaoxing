package com.hyphenate.chat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class EMTimeTag {
    private long oldTime = 0;
    private long timeSpent = 0;

    public long timeSpent() {
        return this.timeSpent;
    }

    public String timeStr() {
        return EMCollector.timeToString(this.timeSpent);
    }

    public void start() {
        this.oldTime = System.currentTimeMillis();
    }

    public long stop() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.oldTime;
        this.timeSpent = jCurrentTimeMillis;
        return jCurrentTimeMillis;
    }
}
