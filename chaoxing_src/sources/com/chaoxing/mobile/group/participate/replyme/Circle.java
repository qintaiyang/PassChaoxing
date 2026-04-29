package com.chaoxing.mobile.group.participate.replyme;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Circle implements Parcelable {
    public static final Parcelable.Creator<Circle> CREATOR = new C14231a();
    private String cBbsid;
    private int cId;
    private String cName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.replyme.Circle$a */
    public class C14231a implements Parcelable.Creator<Circle> {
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

    public String getcBbsid() {
        return this.cBbsid;
    }

    public int getcId() {
        return this.cId;
    }

    public String getcName() {
        return this.cName;
    }

    public void setcBbsid(String cBbsid) {
        this.cBbsid = cBbsid;
    }

    public void setcId(int cId) {
        this.cId = cId;
    }

    public void setcName(String cName) {
        this.cName = cName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.cName);
        dest.writeLong(this.cId);
        dest.writeString(this.cBbsid);
    }

    public Circle(Parcel in2) {
        this.cName = in2.readString();
        this.cId = in2.readInt();
        this.cBbsid = in2.readString();
    }
}
