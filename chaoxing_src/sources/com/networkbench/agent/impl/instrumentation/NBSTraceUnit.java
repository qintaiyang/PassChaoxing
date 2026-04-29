package com.networkbench.agent.impl.instrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSTraceUnit extends NBSUnit {
    public int callType;
    public int nodeType;
    public int segmentType;

    public NBSTraceUnit() {
        this(System.currentTimeMillis());
    }

    public NBSTraceUnit(String str, int i11, int i12, long j11) {
        this.callType = i12;
        this.metricName = str;
        this.segmentType = i11;
        this.entryTimestamp = j11;
    }

    @Override // com.networkbench.agent.impl.instrumentation.NBSUnit
    public String toString() {
        return "NBSTraceUnit{intervalTime : " + (this.exitTimestamp - this.entryTimestamp) + ",entryTimestamp " + this.entryTimestamp + ",exitTimestamp " + this.exitTimestamp + ", segmentType=" + this.segmentType + ", callType=" + this.callType + ", nodeType=" + this.nodeType + "} " + super.toString();
    }

    public NBSTraceUnit(long j11) {
        this.nodeType = 0;
        this.callType = 1;
        this.segmentType = 0;
        this.entryTimestamp = j11;
    }
}
