package com.hyphenate.chat;

import android.os.Parcel;
import android.os.Parcelable;
import com.hyphenate.chat.adapter.EMAContact;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMContact implements Parcelable {
    public static final Parcelable.Creator<EMContact> CREATOR = new Parcelable.Creator<EMContact>() { // from class: com.hyphenate.chat.EMContact.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EMContact createFromParcel(Parcel parcel) {
            return new EMContact(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EMContact[] newArray(int i11) {
            return new EMContact[i11];
        }
    };
    private EMAContact emaContact;
    protected String remark;
    protected String username;

    public EMContact() {
        this.emaContact = new EMAContact();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getRemark() {
        EMAContact eMAContact = this.emaContact;
        return eMAContact == null ? this.remark : eMAContact.getRemark();
    }

    public String getUsername() {
        EMAContact eMAContact = this.emaContact;
        return eMAContact == null ? this.username : eMAContact.getUsername();
    }

    public void setRemark(String str) {
        this.remark = str;
        EMAContact eMAContact = this.emaContact;
        if (eMAContact != null) {
            eMAContact.setRemark(str);
        }
    }

    public void setUsername(String str) {
        this.username = str;
        EMAContact eMAContact = this.emaContact;
        if (eMAContact != null) {
            eMAContact.setUsername(str);
        }
    }

    public String toString() {
        return "EMContact{username='" + getUsername() + "', remark='" + getRemark() + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.username);
        parcel.writeString(this.remark);
    }

    public EMContact(EMAContact eMAContact) {
        this.emaContact = eMAContact;
    }

    public EMContact(String str) {
        this.username = str;
        EMAContact eMAContact = new EMAContact();
        this.emaContact = eMAContact;
        eMAContact.setUsername(str);
    }

    public EMContact(Parcel parcel) {
        this.username = parcel.readString();
        this.remark = parcel.readString();
    }
}
