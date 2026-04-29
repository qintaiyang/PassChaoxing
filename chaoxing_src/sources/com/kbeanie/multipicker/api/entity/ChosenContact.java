package com.kbeanie.multipicker.api.entity;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ChosenContact implements Parcelable {
    public static final Parcelable.Creator<ChosenContact> CREATOR = new C28192a();
    private static final String FORMAT_CONTACT = "Name: %s, Photo: %s, Phones: %s, Emails: %s";
    private String displayName;
    private final List<String> emails;
    private final List<String> phones;
    private String photoUri;
    private int requestId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.kbeanie.multipicker.api.entity.ChosenContact$a */
    public static class C28192a implements Parcelable.Creator<ChosenContact> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChosenContact createFromParcel(Parcel parcel) {
            return new ChosenContact(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChosenContact[] newArray(int i11) {
            return new ChosenContact[i11];
        }
    }

    public ChosenContact(Parcel parcel) {
        this.displayName = parcel.readString();
        this.photoUri = parcel.readString();
        this.phones = parcel.createStringArrayList();
        this.emails = parcel.createStringArrayList();
        this.requestId = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private String getEmailsString() {
        Iterator<String> it = this.emails.iterator();
        String str = "";
        while (it.hasNext()) {
            str = str + "[" + it.next() + "]";
        }
        return str;
    }

    private String getPhonesString() {
        Iterator<String> it = this.phones.iterator();
        String str = "";
        while (it.hasNext()) {
            str = str + "[" + it.next() + "]";
        }
        return str;
    }

    public void addEmail(String str) {
        this.emails.add(str);
    }

    public void addPhone(String str) {
        this.phones.add(str);
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public List<String> getEmails() {
        return this.emails;
    }

    public List<String> getPhones() {
        return this.phones;
    }

    public String getPhotoUri() {
        return this.photoUri;
    }

    public int getRequestId() {
        return this.requestId;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setPhotoUri(String str) {
        this.photoUri = str;
    }

    public void setRequestId(int i11) {
        this.requestId = i11;
    }

    public String toString() {
        return String.format(FORMAT_CONTACT, this.displayName, this.photoUri, getPhonesString(), getEmailsString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.displayName);
        parcel.writeString(this.photoUri);
        parcel.writeStringList(this.phones);
        parcel.writeStringList(this.emails);
        parcel.writeInt(this.requestId);
    }

    public ChosenContact() {
        this.phones = new ArrayList();
        this.emails = new ArrayList();
    }
}
