package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SyncDataInfo implements Parcelable {
    public static final Parcelable.Creator<SyncDataInfo> CREATOR = new C19057a();
    private int folderStatus;
    private int noticeStatus;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.SyncDataInfo$a */
    public class C19057a implements Parcelable.Creator<SyncDataInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SyncDataInfo createFromParcel(Parcel in2) {
            return new SyncDataInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SyncDataInfo[] newArray(int size) {
            return new SyncDataInfo[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getFolderStatus() {
        return this.folderStatus;
    }

    public int getNoticeStatus() {
        return this.noticeStatus;
    }

    public void setFolderStatus(int folderStatus) {
        this.folderStatus = folderStatus;
    }

    public void setNoticeStatus(int noticeStatus) {
        this.noticeStatus = noticeStatus;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.noticeStatus);
        dest.writeInt(this.folderStatus);
    }

    public SyncDataInfo(Parcel in2) {
        this.noticeStatus = in2.readInt();
        this.folderStatus = in2.readInt();
    }
}
