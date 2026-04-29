package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeSelectSenderInfo implements Parcelable {
    public static final Parcelable.Creator<NoticeSelectSenderInfo> CREATOR = new C19045a();
    private int checked;
    private int creatorId;
    private int fid;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.NoticeSelectSenderInfo$a */
    public class C19045a implements Parcelable.Creator<NoticeSelectSenderInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoticeSelectSenderInfo createFromParcel(Parcel source) {
            return new NoticeSelectSenderInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoticeSelectSenderInfo[] newArray(int size) {
            return new NoticeSelectSenderInfo[size];
        }
    }

    public NoticeSelectSenderInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoticeSelectSenderInfo(Parcel in2) {
        this.creatorId = in2.readInt();
        this.name = in2.readString();
        this.checked = in2.readInt();
        this.fid = in2.readInt();
    }

    public int getChecked() {
        return this.checked;
    }

    public int getCreatorId() {
        return this.creatorId;
    }

    public int getFid() {
        return this.fid;
    }

    public String getName() {
        return this.name;
    }

    public void setChecked(int checked) {
        this.checked = checked;
    }

    public void setCreatorId(int creatorId) {
        this.creatorId = creatorId;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.creatorId);
        dest.writeString(this.name);
        dest.writeInt(this.checked);
        dest.writeInt(this.fid);
    }

    public void readFromParcel(Parcel source) {
        this.creatorId = source.readInt();
        this.name = source.readString();
        this.checked = source.readInt();
        this.fid = source.readInt();
    }
}
