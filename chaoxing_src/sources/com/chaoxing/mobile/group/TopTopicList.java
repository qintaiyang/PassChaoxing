package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopTopicList implements Parcelable {
    public static final Parcelable.Creator<TopTopicList> CREATOR = new C13616a();
    private List<Topic> list;
    private long update_time;
    private UserAuth userAuth;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopTopicList$a */
    public class C13616a implements Parcelable.Creator<TopTopicList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopTopicList createFromParcel(Parcel in2) {
            return new TopTopicList(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopTopicList[] newArray(int size) {
            return new TopTopicList[size];
        }
    }

    public TopTopicList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TopTopicList(Parcel in2) {
        this.list = in2.createTypedArrayList(Topic.CREATOR);
        this.userAuth = (UserAuth) in2.readParcelable(UserAuth.class.getClassLoader());
        this.update_time = in2.readLong();
    }

    public List<Topic> getList() {
        return this.list;
    }

    public long getUpdate_time() {
        return this.update_time;
    }

    public UserAuth getUserAuth() {
        return this.userAuth;
    }

    public void setList(List<Topic> list) {
        this.list = list;
    }

    public void setUpdate_time(long update_time) {
        this.update_time = update_time;
    }

    public void setUserAuth(UserAuth userAuth) {
        this.userAuth = userAuth;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.list);
        dest.writeParcelable(this.userAuth, flags);
        dest.writeLong(this.update_time);
    }
}
