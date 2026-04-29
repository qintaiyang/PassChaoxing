package com.chaoxing.mobile.group.participate.ireply;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.participate.User;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Circle implements Parcelable {
    public static final Parcelable.Creator<Circle> CREATOR = new C14218a();
    private String bbsId;
    private int circleId;
    private String name;
    private User user;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ireply.Circle$a */
    public class C14218a implements Parcelable.Creator<Circle> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Circle createFromParcel(Parcel in2) {
            return new Circle(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Circle[] newArray(int size) {
            return new Circle[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBbsId() {
        return this.bbsId;
    }

    public int getCircleId() {
        return this.circleId;
    }

    public String getName() {
        return this.name;
    }

    public User getUser() {
        return this.user;
    }

    public void setBbsId(String bbsId) {
        this.bbsId = bbsId;
    }

    public void setCircleId(int circleId) {
        this.circleId = circleId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.bbsId);
        dest.writeLong(this.circleId);
        dest.writeString(this.name);
    }

    public Circle(Parcel in2) {
        this.bbsId = in2.readString();
        this.circleId = in2.readInt();
        this.name = in2.readString();
    }
}
