package com.chaoxing.xingyun.apm.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NetData implements Parcelable {
    public static final Parcelable.Creator<NetData> CREATOR = new C25186a();
    private long client_time;
    private int code;
    private long dns_time;
    private long fp_time;
    private String head;

    /* renamed from: rb */
    private long f95639rb;
    private int request_method;
    private long response_time;
    private long ssl_time;
    private long tcp_time;
    private String url;
    private long visit_time;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.xingyun.apm.bean.NetData$a */
    public class C25186a implements Parcelable.Creator<NetData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NetData createFromParcel(Parcel in2) {
            return new NetData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NetData[] newArray(int size) {
            return new NetData[size];
        }
    }

    public NetData() {
        this.head = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getClient_time() {
        return this.client_time;
    }

    public int getCode() {
        return this.code;
    }

    public long getDns_time() {
        return this.dns_time;
    }

    public long getFp_time() {
        return this.fp_time;
    }

    public String getHead() {
        return this.head;
    }

    public long getRb() {
        return this.f95639rb;
    }

    public int getRequest_method() {
        return this.request_method;
    }

    public long getResponse_time() {
        return this.response_time;
    }

    public long getSsl_time() {
        return this.ssl_time;
    }

    public long getTcp_time() {
        return this.tcp_time;
    }

    public String getUrl() {
        return this.url;
    }

    public long getVisit_time() {
        return this.visit_time;
    }

    public void setClient_time(long client_time) {
        this.client_time = client_time;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setDns_time(long dns_time) {
        this.dns_time = dns_time;
    }

    public void setFp_time(long fp_time) {
        this.fp_time = fp_time;
    }

    public void setHead(String head) {
        this.head = head;
    }

    public void setRb(long rb2) {
        this.f95639rb = rb2;
    }

    public void setRequest_method(int request_method) {
        this.request_method = request_method;
    }

    public void setResponse_time(long response_time) {
        this.response_time = response_time;
    }

    public void setSsl_time(long ssl_time) {
        this.ssl_time = ssl_time;
    }

    public void setTcp_time(long tcp_time) {
        this.tcp_time = tcp_time;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setVisit_time(long visit_time) {
        this.visit_time = visit_time;
    }

    public String toString() {
        return "NetData{url='" + this.url + "', visit_time=" + this.visit_time + ", request_method=" + this.request_method + ", code=" + this.code + ", response_time=" + this.response_time + ", client_time=" + this.client_time + ", dns_time=" + this.dns_time + ", tcp_time=" + this.tcp_time + ", ssl_time=" + this.ssl_time + ", fp_time=" + this.fp_time + ", rb=" + this.f95639rb + ", head='" + this.head + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.url);
        dest.writeLong(this.visit_time);
        dest.writeInt(this.request_method);
        dest.writeInt(this.code);
        dest.writeLong(this.response_time);
        dest.writeLong(this.client_time);
        dest.writeLong(this.dns_time);
        dest.writeLong(this.tcp_time);
        dest.writeLong(this.ssl_time);
        dest.writeLong(this.fp_time);
        dest.writeLong(this.f95639rb);
        dest.writeString(this.head);
    }

    public NetData(Parcel in2) {
        this.head = "";
        this.url = in2.readString();
        this.visit_time = in2.readLong();
        this.request_method = in2.readInt();
        this.code = in2.readInt();
        this.response_time = in2.readLong();
        this.client_time = in2.readLong();
        this.dns_time = in2.readLong();
        this.tcp_time = in2.readLong();
        this.ssl_time = in2.readLong();
        this.fp_time = in2.readLong();
        this.f95639rb = in2.readLong();
        this.head = in2.readString();
    }
}
