package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MeetRoomBgData implements Parcelable {
    public static final Parcelable.Creator<MeetRoomBgData> CREATOR = new C11263a();
    public List<MeetRoomBg> RoomBgList;
    public MeetRoomBg RoomBgNow;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.MeetRoomBgData$a */
    public class C11263a implements Parcelable.Creator<MeetRoomBgData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MeetRoomBgData createFromParcel(Parcel in2) {
            return new MeetRoomBgData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MeetRoomBgData[] newArray(int size) {
            return new MeetRoomBgData[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.RoomBgNow, flags);
        dest.writeTypedList(this.RoomBgList);
    }

    public MeetRoomBgData(Parcel in2) {
        this.RoomBgNow = (MeetRoomBg) in2.readParcelable(MeetRoomBg.class.getClassLoader());
        this.RoomBgList = in2.createTypedArrayList(MeetRoomBg.CREATOR);
    }
}
