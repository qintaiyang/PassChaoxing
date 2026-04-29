package com.chaoxing.study.contacts;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FriendId implements Parcelable {
    public static final Parcelable.Creator<FriendId> CREATOR = new C24125a();
    private String puid;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.FriendId$a */
    public class C24125a implements Parcelable.Creator<FriendId> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FriendId createFromParcel(Parcel source) {
            return new FriendId(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FriendId[] newArray(int size) {
            return new FriendId[size];
        }
    }

    public FriendId() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FriendId(Parcel in2) {
        this.uid = in2.readString();
        this.puid = in2.readString();
    }

    public String getPuid() {
        return this.puid;
    }

    public String getUid() {
        return this.uid;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uid);
        dest.writeString(this.puid);
    }
}
