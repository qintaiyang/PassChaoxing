package com.chaoxing.monitor.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UserEventExt implements Parcelable {
    public static final Parcelable.Creator<UserEventExt> CREATOR = new C23429a();
    public String cataid;
    public String key;
    public String rid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.monitor.bean.UserEventExt$a */
    public class C23429a implements Parcelable.Creator<UserEventExt> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserEventExt createFromParcel(Parcel source) {
            return new UserEventExt(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserEventExt[] newArray(int size) {
            return new UserEventExt[size];
        }
    }

    public UserEventExt() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserEventExt(Parcel in2) {
        this.cataid = in2.readString();
        this.key = in2.readString();
        this.rid = in2.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.cataid);
        dest.writeString(this.key);
        dest.writeString(this.rid);
    }

    public void readFromParcel(Parcel source) {
        this.cataid = source.readString();
        this.key = source.readString();
        this.rid = source.readString();
    }
}
