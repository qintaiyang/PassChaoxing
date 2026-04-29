package com.chaoxing.mobile.clouddisk;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ThirdCloudData implements Parcelable {
    public static final Parcelable.Creator<ThirdCloudData> CREATOR = new C10289a();
    private long duration;
    private int height;
    private String html;
    private long size;
    private int width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ThirdCloudData$a */
    public class C10289a implements Parcelable.Creator<ThirdCloudData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ThirdCloudData createFromParcel(Parcel in2) {
            return new ThirdCloudData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ThirdCloudData[] newArray(int size) {
            return new ThirdCloudData[size];
        }
    }

    public ThirdCloudData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ThirdCloudData(Parcel in2) {
        this.html = in2.readString();
        this.width = in2.readInt();
        this.height = in2.readInt();
        this.duration = in2.readLong();
        this.size = in2.readInt();
    }

    public long getDuration() {
        return this.duration;
    }

    public int getHeight() {
        return this.height;
    }

    public String getHtml() {
        return this.html;
    }

    public long getSize() {
        return this.size;
    }

    public int getWidth() {
        return this.width;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setHtml(String html) {
        this.html = html;
    }

    public void setSize(long size) {
        this.size = size;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.html);
        dest.writeInt(this.width);
        dest.writeInt(this.height);
        dest.writeLong(this.duration);
        dest.writeLong(this.size);
    }
}
