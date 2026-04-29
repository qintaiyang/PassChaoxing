package com.chaoxing.webkit.layer.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AttVideoUploadInfo implements Parcelable {
    public static final Parcelable.Creator<AttVideoUploadInfo> CREATOR = new C25060a();
    public long curProgress;

    /* renamed from: id */
    public String f95534id;
    public int status;
    public long totalProgress;
    public long totalSize;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.bean.AttVideoUploadInfo$a */
    public class C25060a implements Parcelable.Creator<AttVideoUploadInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttVideoUploadInfo createFromParcel(Parcel in2) {
            return new AttVideoUploadInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttVideoUploadInfo[] newArray(int size) {
            return new AttVideoUploadInfo[size];
        }
    }

    public AttVideoUploadInfo(String id2, long curProgress, long totalProgress, int status, long totalSize) {
        this.f95534id = id2;
        this.curProgress = curProgress;
        this.totalProgress = totalProgress;
        this.status = status;
        this.totalSize = totalSize;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f95534id);
        dest.writeLong(this.curProgress);
        dest.writeLong(this.totalProgress);
        dest.writeInt(this.status);
        dest.writeLong(this.totalSize);
    }

    public AttVideoUploadInfo(Parcel in2) {
        this.f95534id = in2.readString();
        this.curProgress = in2.readInt();
        this.totalProgress = in2.readInt();
        this.status = in2.readInt();
        this.totalSize = in2.readLong();
    }
}
