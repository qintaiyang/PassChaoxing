package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Circle4ReplyMe implements Parcelable {
    public static final Parcelable.Creator<Circle4ReplyMe> CREATOR = new C13495a();
    private String bbsid;
    private int cId;
    private String cName;
    private int showCircleLink;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.Circle4ReplyMe$a */
    public class C13495a implements Parcelable.Creator<Circle4ReplyMe> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Circle4ReplyMe createFromParcel(Parcel source) {
            return new Circle4ReplyMe(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Circle4ReplyMe[] newArray(int size) {
            return new Circle4ReplyMe[size];
        }
    }

    public Circle4ReplyMe() {
        this.showCircleLink = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBbsid() {
        return this.bbsid;
    }

    public int getShowCircleLink() {
        return this.showCircleLink;
    }

    public int getcId() {
        return this.cId;
    }

    public String getcName() {
        return this.cName;
    }

    public void setBbsid(String pBbsid) {
        this.bbsid = pBbsid;
    }

    public void setShowCircleLink(int showCircleLink) {
        this.showCircleLink = showCircleLink;
    }

    public void setcId(int cId) {
        this.cId = cId;
    }

    public void setcName(String cName) {
        this.cName = cName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.cId);
        dest.writeString(this.cName);
        dest.writeString(this.bbsid);
        dest.writeInt(this.showCircleLink);
    }

    public Circle4ReplyMe(Parcel in2) {
        this.showCircleLink = -1;
        this.cId = in2.readInt();
        this.cName = in2.readString();
        this.bbsid = in2.readString();
        this.showCircleLink = in2.readInt();
    }
}
