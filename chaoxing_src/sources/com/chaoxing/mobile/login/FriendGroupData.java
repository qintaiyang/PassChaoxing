package com.chaoxing.mobile.login;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.study.contacts.FriendGroup;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FriendGroupData implements Parcelable {
    public static final Parcelable.Creator<FriendGroupData> CREATOR = new C16750a();
    private boolean checked;
    private FriendGroup friendGroup;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.FriendGroupData$a */
    public class C16750a implements Parcelable.Creator<FriendGroupData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FriendGroupData createFromParcel(Parcel in2) {
            return new FriendGroupData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FriendGroupData[] newArray(int size) {
            return new FriendGroupData[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FriendGroup getFriendGroup() {
        return this.friendGroup;
    }

    public boolean isChecked() {
        return this.checked;
    }

    public void setChecked(boolean checked) {
        this.checked = checked;
    }

    public void setFriendGroup(FriendGroup friendGroup) {
        this.friendGroup = friendGroup;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.friendGroup, i11);
        parcel.writeByte(this.checked ? (byte) 1 : (byte) 0);
    }

    public FriendGroupData(Parcel in2) {
        boolean z11;
        this.friendGroup = (FriendGroup) in2.readParcelable(FriendGroup.class.getClassLoader());
        if (in2.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.checked = z11;
    }
}
