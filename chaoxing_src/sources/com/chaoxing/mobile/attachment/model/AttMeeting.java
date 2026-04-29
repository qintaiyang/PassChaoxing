package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttMeeting implements Parcelable {
    public static final Parcelable.Creator<AttMeeting> CREATOR = new C8315a();
    private int attachmentType;
    private String meetingID;
    private String transmitUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttMeeting$a */
    public class C8315a implements Parcelable.Creator<AttMeeting> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttMeeting createFromParcel(Parcel parcel) {
            return new AttMeeting(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttMeeting[] newArray(int i11) {
            return new AttMeeting[i11];
        }
    }

    public AttMeeting() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttMeeting(String str, String str2) {
        this.meetingID = str;
        this.attachmentType = 36;
        this.transmitUrl = str2;
    }

    public int getAttachmentType() {
        return this.attachmentType;
    }

    public String getMeetingID() {
        return this.meetingID;
    }

    public String getTransmitUrl() {
        return this.transmitUrl;
    }

    public void setAttachmentType(int i11) {
        this.attachmentType = i11;
    }

    public void setMeetingID(String str) {
        this.meetingID = str;
    }

    public void setTransmitUrl(String str) {
        this.transmitUrl = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.attachmentType);
        parcel.writeString(this.meetingID);
        parcel.writeString(this.transmitUrl);
    }

    public AttMeeting(Parcel parcel) {
        this.attachmentType = parcel.readInt();
        this.meetingID = parcel.readString();
        this.transmitUrl = parcel.readString();
    }
}
