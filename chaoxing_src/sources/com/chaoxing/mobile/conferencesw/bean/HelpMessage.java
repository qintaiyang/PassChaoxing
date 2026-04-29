package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class HelpMessage implements Parcelable {
    public static final Parcelable.Creator<HelpMessage> CREATOR = new C11250a();
    private String activityId;
    private String groupId;
    private String puid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.HelpMessage$a */
    public class C11250a implements Parcelable.Creator<HelpMessage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public HelpMessage createFromParcel(Parcel in2) {
            return new HelpMessage(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public HelpMessage[] newArray(int size) {
            return new HelpMessage[size];
        }
    }

    public HelpMessage() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public HelpMessage(String activityId, String groupId, String puid) {
        this.activityId = activityId;
        this.groupId = groupId;
        this.puid = puid;
    }

    public String getActivityId() {
        return this.activityId;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public String getPuid() {
        return this.puid;
    }

    public void setActivityId(String activityId) {
        this.activityId = activityId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.activityId);
        parcel.writeString(this.groupId);
        parcel.writeString(this.puid);
    }

    public HelpMessage(Parcel in2) {
        this.activityId = in2.readString();
        this.groupId = in2.readString();
        this.puid = in2.readString();
    }
}
