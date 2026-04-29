package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MeetRoomBg implements Parcelable {
    public static final Parcelable.Creator<MeetRoomBg> CREATOR = new C11262a();

    /* renamed from: id */
    public String f38092id;
    public int option;
    public String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.MeetRoomBg$a */
    public class C11262a implements Parcelable.Creator<MeetRoomBg> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MeetRoomBg createFromParcel(Parcel in2) {
            return new MeetRoomBg(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MeetRoomBg[] newArray(int size) {
            return new MeetRoomBg[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f38092id);
        dest.writeInt(this.option);
        dest.writeString(this.url);
    }

    public MeetRoomBg(Parcel in2) {
        this.f38092id = in2.readString();
        this.option = in2.readInt();
        this.url = in2.readString();
    }
}
