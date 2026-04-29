package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttStudyRoom implements Parcelable {
    public static final Parcelable.Creator<AttStudyRoom> CREATOR = new C8327a();
    private String pUid;
    private String uid;
    private String userName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttStudyRoom$a */
    public class C8327a implements Parcelable.Creator<AttStudyRoom> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttStudyRoom createFromParcel(Parcel parcel) {
            return new AttStudyRoom(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttStudyRoom[] newArray(int i11) {
            return new AttStudyRoom[i11];
        }
    }

    public AttStudyRoom() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttStudyRoom(Parcel parcel) {
        this.uid = parcel.readString();
        this.pUid = parcel.readString();
        this.userName = parcel.readString();
    }

    public String getUid() {
        return this.uid;
    }

    public String getUserName() {
        return this.userName;
    }

    public String getpUid() {
        return this.pUid;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public void setpUid(String str) {
        this.pUid = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.uid);
        parcel.writeString(this.pUid);
        parcel.writeString(this.userName);
    }
}
