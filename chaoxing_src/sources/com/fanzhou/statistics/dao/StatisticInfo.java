package com.fanzhou.statistics.dao;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class StatisticInfo implements Parcelable {
    public static final Parcelable.Creator<StatisticInfo> CREATOR = new C26052a();

    /* renamed from: id */
    private int f100066id;
    private String method;
    private String params;
    private String schoolId;
    private String url;
    private String username;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.statistics.dao.StatisticInfo$a */
    public class C26052a implements Parcelable.Creator<StatisticInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StatisticInfo createFromParcel(Parcel source) {
            return new StatisticInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public StatisticInfo[] newArray(int size) {
            return new StatisticInfo[size];
        }
    }

    public StatisticInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public StatisticInfo(Parcel source) {
        this.f100066id = source.readInt();
        this.url = source.readString();
        this.method = source.readString();
        this.params = source.readString();
        this.username = source.readString();
        this.schoolId = source.readString();
    }

    public int getId() {
        return this.f100066id;
    }

    public String getMethod() {
        return this.method;
    }

    public String getParams() {
        return this.params;
    }

    public String getSchoolId() {
        return this.schoolId;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUsername() {
        return this.username;
    }

    public void setId(int id2) {
        this.f100066id = id2;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public void setParams(String params) {
        this.params = params;
    }

    public void setSchoolId(String schoolId) {
        this.schoolId = schoolId;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f100066id);
        dest.writeString(this.url);
        dest.writeString(this.method);
        dest.writeString(this.params);
        dest.writeString(this.username);
        dest.writeString(this.schoolId);
    }
}
