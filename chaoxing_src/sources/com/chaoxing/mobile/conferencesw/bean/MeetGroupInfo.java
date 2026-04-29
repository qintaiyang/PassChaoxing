package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MeetGroupInfo implements Parcelable {
    public static final Parcelable.Creator<MeetGroupInfo> CREATOR = new C11259a();
    public int activityGroupType;
    public long activityId;
    public String activityTitle;
    public long meet_activityId;
    public String settings;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.MeetGroupInfo$a */
    public class C11259a implements Parcelable.Creator<MeetGroupInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MeetGroupInfo createFromParcel(Parcel in2) {
            return new MeetGroupInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MeetGroupInfo[] newArray(int size) {
            return new MeetGroupInfo[size];
        }
    }

    public MeetGroupInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MeetGroupInfo(long activityId, String activityTitle, long meet_activityId, int activityGroupType) {
        this.activityId = activityId;
        this.activityTitle = activityTitle;
        this.meet_activityId = meet_activityId;
        this.activityGroupType = activityGroupType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.activityId);
        dest.writeString(this.activityTitle);
        dest.writeLong(this.meet_activityId);
        dest.writeInt(this.activityGroupType);
        dest.writeString(this.settings);
    }

    public MeetGroupInfo(Parcel in2) {
        this.activityId = in2.readLong();
        this.activityTitle = in2.readString();
        this.meet_activityId = in2.readLong();
        this.activityGroupType = in2.readInt();
        this.settings = in2.readString();
    }
}
