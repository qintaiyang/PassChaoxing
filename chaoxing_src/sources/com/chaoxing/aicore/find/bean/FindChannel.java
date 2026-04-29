package com.chaoxing.aicore.find.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FindChannel implements Parcelable, Comparable<FindChannel> {
    public static final Parcelable.Creator<FindChannel> CREATOR = new C5756a();
    private String channelId;
    private int from;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.find.bean.FindChannel$a */
    public class C5756a implements Parcelable.Creator<FindChannel> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FindChannel createFromParcel(Parcel in2) {
            return new FindChannel(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FindChannel[] newArray(int size) {
            return new FindChannel[size];
        }
    }

    public FindChannel() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FindChannel(int from) {
        this.from = from;
    }

    @Override // java.lang.Comparable
    public int compareTo(FindChannel o11) {
        if (TextUtils.isEmpty(this.channelId) || TextUtils.isEmpty(o11.channelId)) {
            return -1;
        }
        return this.channelId.compareTo(o11.channelId);
    }

    public boolean equals(Object o11) {
        if (o11 == null || getClass() != o11.getClass()) {
            return false;
        }
        return Objects.equals(this.channelId, ((FindChannel) o11).channelId);
    }

    public String getChannelId() {
        return this.channelId;
    }

    public int getFrom() {
        return this.from;
    }

    public String getTitle() {
        return this.title;
    }

    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    public void setFrom(int from) {
        this.from = from;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.title);
        dest.writeString(this.channelId);
        dest.writeInt(this.from);
    }

    public FindChannel(Parcel in2) {
        this.title = in2.readString();
        this.channelId = in2.readString();
        this.from = in2.readInt();
    }
}
