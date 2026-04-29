package com.chaoxing.mobile.rss;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class NPAreaInfo implements Parcelable {
    public static final Parcelable.Creator<NPAreaInfo> CREATOR = new C21825a();
    private int areaId;
    private String areaName;
    private int paperSize;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.NPAreaInfo$a */
    public class C21825a implements Parcelable.Creator<NPAreaInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NPAreaInfo createFromParcel(Parcel source) {
            return new NPAreaInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NPAreaInfo[] newArray(int size) {
            return new NPAreaInfo[size];
        }
    }

    public NPAreaInfo(Parcel source) {
        this.areaId = source.readInt();
        this.areaName = source.readString();
        this.paperSize = source.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAreaId() {
        return this.areaId;
    }

    public String getAreaName() {
        return this.areaName;
    }

    public int getPaperSize() {
        return this.paperSize;
    }

    public void setAreaId(int areaId) {
        this.areaId = areaId;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public void setPaperSize(int paperSize) {
        this.paperSize = paperSize;
    }

    public String toString() {
        return "[NPAreaInfo: areaId=" + this.areaId + ", areaName=" + this.areaName + " paperSize=" + this.paperSize + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.areaId);
        dest.writeString(this.areaName);
        dest.writeInt(this.paperSize);
    }

    public NPAreaInfo() {
    }
}
