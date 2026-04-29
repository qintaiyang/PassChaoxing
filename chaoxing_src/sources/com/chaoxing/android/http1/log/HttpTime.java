package com.chaoxing.android.http1.log;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class HttpTime implements Serializable {
    public static final String DATE_FORMAT_PATTERN = "yyyy-MM-dd HH:mm:ss.sss";
    private long callTime;
    private long connectTime;
    private long dnsTime;
    private long requestBodyTime;
    private long requestHeadersTime;
    private long responseBodyTime;
    private long responseHeadersTime;
    private long secureConnectTime;
    private String startTime;
    private long startTimeL;

    public long getCallTime() {
        return this.callTime;
    }

    public long getConnectTime() {
        return this.connectTime;
    }

    public long getDnsTime() {
        return this.dnsTime;
    }

    public long getRequestBodyTime() {
        return this.requestBodyTime;
    }

    public long getRequestHeadersTime() {
        return this.requestHeadersTime;
    }

    public long getResponseBodyTime() {
        return this.responseBodyTime;
    }

    public long getResponseHeadersTime() {
        return this.responseHeadersTime;
    }

    public long getSecureConnectTime() {
        return this.secureConnectTime;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public long getStartTimeL() {
        return this.startTimeL;
    }

    public void setCallTime(long callTime) {
        this.callTime = callTime;
    }

    public void setConnectTime(long connectTime) {
        this.connectTime = connectTime;
    }

    public void setDnsTime(long dnsTime) {
        this.dnsTime = dnsTime;
    }

    public void setRequestBodyTime(long requestBodyTime) {
        this.requestBodyTime = requestBodyTime;
    }

    public void setRequestHeadersTime(long requestHeadersTime) {
        this.requestHeadersTime = requestHeadersTime;
    }

    public void setResponseBodyTime(long responseBodyTime) {
        this.responseBodyTime = responseBodyTime;
    }

    public void setResponseHeadersTime(long responseHeadersTime) {
        this.responseHeadersTime = responseHeadersTime;
    }

    public void setSecureConnectTime(long secureConnectTime) {
        this.secureConnectTime = secureConnectTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public void setStartTimeL(long startTimeL) {
        this.startTimeL = startTimeL;
    }

    public String toString() {
        return "[startTime='" + this.startTime + "', callTime=" + this.callTime + ", dnsTime=" + this.dnsTime + ", connectTime=" + this.connectTime + ", secureConnectTime=" + this.secureConnectTime + ", requestHeadersTime=" + this.requestHeadersTime + ", requestBodyTime=" + this.requestBodyTime + ", responseHeadersTime=" + this.responseHeadersTime + ", responseBodyTime=" + this.responseBodyTime + ']';
    }
}
