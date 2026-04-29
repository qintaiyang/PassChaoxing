package com.chaoxing.mobile.ocrnew.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CloudInfoResult implements Parcelable {
    public static final Parcelable.Creator<CloudInfoResult> CREATOR = new C19759a();
    private String name;
    private String objectId;
    private String size;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocrnew.bean.CloudInfoResult$a */
    public class C19759a implements Parcelable.Creator<CloudInfoResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudInfoResult createFromParcel(Parcel source) {
            return new CloudInfoResult(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudInfoResult[] newArray(int size) {
            return new CloudInfoResult[size];
        }
    }

    public CloudInfoResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CloudInfoResult(Parcel in2) {
        this.objectId = in2.readString();
        this.name = in2.readString();
        this.size = in2.readString();
    }

    public String getName() {
        return this.name;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public String getSize() {
        return this.size;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
    }

    public void setSize(String size) {
        this.size = size;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.objectId);
        dest.writeString(this.name);
        dest.writeString(this.size);
    }

    public void readFromParcel(Parcel source) {
        this.objectId = source.readString();
        this.name = source.readString();
        this.size = source.readString();
    }
}
