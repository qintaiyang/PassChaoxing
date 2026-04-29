package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UserCountBean implements Parcelable {
    public static final Parcelable.Creator<UserCountBean> CREATOR = new C19976a();
    private float duration;
    private int number;
    private String uid;
    private String uname;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.UserCountBean$a */
    public class C19976a implements Parcelable.Creator<UserCountBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserCountBean createFromParcel(Parcel source) {
            return new UserCountBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserCountBean[] newArray(int size) {
            return new UserCountBean[size];
        }
    }

    public UserCountBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserCountBean(Parcel in2) {
        this.duration = in2.readFloat();
        this.number = in2.readInt();
        this.uid = in2.readString();
        this.uname = in2.readString();
    }

    public float getDuration() {
        return this.duration;
    }

    public int getNumber() {
        return this.number;
    }

    public String getUid() {
        return this.uid;
    }

    public String getUname() {
        return this.uname;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeFloat(this.duration);
        dest.writeInt(this.number);
        dest.writeString(this.uid);
        dest.writeString(this.uname);
    }
}
