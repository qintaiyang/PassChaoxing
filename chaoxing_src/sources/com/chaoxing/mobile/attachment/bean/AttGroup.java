package com.chaoxing.mobile.attachment.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttGroup implements Parcelable {
    public static final Parcelable.Creator<AttGroup> CREATOR = new C8284a();
    private List<String> avatars;
    private String bbsId;
    private long createTime;
    private String creatorId;
    private String creatorName;
    private int deptId;

    /* renamed from: id */
    private String f27082id;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.bean.AttGroup$a */
    public class C8284a implements Parcelable.Creator<AttGroup> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttGroup createFromParcel(Parcel parcel) {
            return new AttGroup(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttGroup[] newArray(int i11) {
            return new AttGroup[i11];
        }
    }

    public AttGroup() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttGroup(Parcel parcel) {
        this.f27082id = parcel.readString();
        this.bbsId = parcel.readString();
        this.name = parcel.readString();
        this.avatars = parcel.createStringArrayList();
        this.creatorId = parcel.readString();
        this.creatorName = parcel.readString();
        this.createTime = parcel.readLong();
        this.deptId = parcel.readInt();
    }

    public List<String> getAvatars() {
        return this.avatars;
    }

    public String getBbsId() {
        return this.bbsId;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getCreatorId() {
        return this.creatorId;
    }

    public String getCreatorName() {
        return this.creatorName;
    }

    public int getDeptId() {
        return this.deptId;
    }

    public String getId() {
        return this.f27082id;
    }

    public String getName() {
        return this.name;
    }

    public void setAvatars(List<String> list) {
        this.avatars = list;
    }

    public void setBbsId(String str) {
        this.bbsId = str;
    }

    public void setCreateTime(long j11) {
        this.createTime = j11;
    }

    public void setCreatorId(String str) {
        this.creatorId = str;
    }

    public void setCreatorName(String str) {
        this.creatorName = str;
    }

    public void setDeptId(int i11) {
        this.deptId = i11;
    }

    public void setId(String str) {
        this.f27082id = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f27082id);
        parcel.writeString(this.bbsId);
        parcel.writeString(this.name);
        parcel.writeStringList(this.avatars);
        parcel.writeString(this.creatorId);
        parcel.writeString(this.creatorName);
        parcel.writeLong(this.createTime);
        parcel.writeInt(this.deptId);
    }
}
