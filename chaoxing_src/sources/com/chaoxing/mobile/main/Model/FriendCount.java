package com.chaoxing.mobile.main.Model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FriendCount implements Parcelable {
    public static final Parcelable.Creator<FriendCount> CREATOR = new C16882a();
    private int friends;
    private int friendsOf;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.Model.FriendCount$a */
    public class C16882a implements Parcelable.Creator<FriendCount> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FriendCount createFromParcel(Parcel source) {
            return new FriendCount(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FriendCount[] newArray(int size) {
            return new FriendCount[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getFriends() {
        return this.friends;
    }

    public int getFriendsOf() {
        return this.friendsOf;
    }

    public void setFriends(int friends) {
        this.friends = friends;
    }

    public void setFriendsOf(int friendsOf) {
        this.friendsOf = friendsOf;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.friends);
        dest.writeInt(this.friendsOf);
    }

    public FriendCount(Parcel source) {
        this.friends = source.readInt();
        this.friendsOf = source.readInt();
    }
}
