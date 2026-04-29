package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class IllegalParams implements Parcelable {
    public static final Parcelable.Creator<IllegalParams> CREATOR = new C10332a();
    private String fileName;
    private String objectId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.IllegalParams$a */
    public class C10332a implements Parcelable.Creator<IllegalParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IllegalParams createFromParcel(Parcel in2) {
            return new IllegalParams(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public IllegalParams[] newArray(int size) {
            return new IllegalParams[size];
        }
    }

    public IllegalParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public IllegalParams(Parcel in2) {
        this.fileName = in2.readString();
        this.objectId = in2.readString();
    }

    public String getFileName() {
        return this.fileName;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.fileName);
        dest.writeString(this.objectId);
    }
}
