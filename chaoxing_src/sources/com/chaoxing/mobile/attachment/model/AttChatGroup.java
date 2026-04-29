package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttChatGroup implements Parcelable {
    public static final Parcelable.Creator<AttChatGroup> CREATOR = new C8302a();
    private String groupId;
    private String groupName;
    private String inviteCode;
    private ArrayList<String> listPic;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttChatGroup$a */
    public class C8302a implements Parcelable.Creator<AttChatGroup> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttChatGroup createFromParcel(Parcel parcel) {
            return new AttChatGroup(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttChatGroup[] newArray(int i11) {
            return new AttChatGroup[i11];
        }
    }

    public AttChatGroup() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttChatGroup(Parcel parcel) {
        this.groupId = parcel.readString();
        this.listPic = parcel.createStringArrayList();
        this.groupName = parcel.readString();
        this.inviteCode = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.groupId.equals(((AttChatGroup) obj).groupId);
    }

    public String getGroupId() {
        return this.groupId;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public String getInviteCode() {
        return this.inviteCode;
    }

    public ArrayList<String> getListPic() {
        return this.listPic;
    }

    public int hashCode() {
        return this.groupId.hashCode();
    }

    public void setGroupId(String str) {
        this.groupId = str;
    }

    public void setGroupName(String str) {
        this.groupName = str;
    }

    public void setInviteCode(String str) {
        this.inviteCode = str;
    }

    public void setListPic(ArrayList<String> arrayList) {
        this.listPic = arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.groupId);
        parcel.writeStringList(this.listPic);
        parcel.writeString(this.groupName);
        parcel.writeString(this.inviteCode);
    }
}
