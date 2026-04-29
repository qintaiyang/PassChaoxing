package com.chaoxing.mobile.attachment.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GroupDiscussParm implements Parcelable {
    public static final Parcelable.Creator<GroupDiscussParm> CREATOR = new C8293a();
    private String groupId;
    private String groupbbsid;
    private boolean needRecord;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.bean.GroupDiscussParm$a */
    public class C8293a implements Parcelable.Creator<GroupDiscussParm> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupDiscussParm createFromParcel(Parcel parcel) {
            return new GroupDiscussParm(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupDiscussParm[] newArray(int i11) {
            return new GroupDiscussParm[i11];
        }
    }

    public GroupDiscussParm() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GroupDiscussParm(Parcel parcel) {
        this.groupId = parcel.readString();
        this.groupbbsid = parcel.readString();
        this.needRecord = parcel.readByte() != 0;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public String getGroupbbsid() {
        return this.groupbbsid;
    }

    public boolean isNeedRecord() {
        return this.needRecord;
    }

    public void setGroupId(String str) {
        this.groupId = str;
    }

    public void setGroupbbsid(String str) {
        this.groupbbsid = str;
    }

    public void setNeedRecord(boolean z11) {
        this.needRecord = z11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.groupId);
        parcel.writeString(this.groupbbsid);
        parcel.writeByte(this.needRecord ? (byte) 1 : (byte) 0);
    }
}
