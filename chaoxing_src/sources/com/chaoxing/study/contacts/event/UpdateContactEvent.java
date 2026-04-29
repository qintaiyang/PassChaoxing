package com.chaoxing.study.contacts.event;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UpdateContactEvent implements Parcelable {
    public static final Parcelable.Creator<UpdateContactEvent> CREATOR = new C24172a();
    private String fid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.event.UpdateContactEvent$a */
    public class C24172a implements Parcelable.Creator<UpdateContactEvent> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UpdateContactEvent createFromParcel(Parcel source) {
            return new UpdateContactEvent(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UpdateContactEvent[] newArray(int size) {
            return new UpdateContactEvent[size];
        }
    }

    public UpdateContactEvent(String fid) {
        this.fid = fid;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getFid() {
        return this.fid;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.fid);
    }

    public UpdateContactEvent(Parcel in2) {
        this.fid = in2.readString();
    }
}
