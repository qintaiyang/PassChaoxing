package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MeetForward implements Parcelable {
    public static final Parcelable.Creator<MeetForward> CREATOR = new C11258a();
    public String cataid;
    public String resContent;
    public String resLogo;
    public String resTitle;
    public String resUrl;
    public int showContent;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.MeetForward$a */
    public class C11258a implements Parcelable.Creator<MeetForward> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MeetForward createFromParcel(Parcel in2) {
            return new MeetForward(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MeetForward[] newArray(int size) {
            return new MeetForward[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.resTitle);
        dest.writeString(this.resContent);
        dest.writeString(this.resUrl);
        dest.writeString(this.resLogo);
        dest.writeInt(this.showContent);
        dest.writeString(this.cataid);
    }

    public MeetForward(Parcel in2) {
        this.resTitle = in2.readString();
        this.resContent = in2.readString();
        this.resUrl = in2.readString();
        this.resLogo = in2.readString();
        this.showContent = in2.readInt();
        this.cataid = in2.readString();
    }
}
