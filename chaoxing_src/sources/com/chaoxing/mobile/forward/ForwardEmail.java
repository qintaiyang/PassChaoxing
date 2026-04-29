package com.chaoxing.mobile.forward;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ForwardEmail implements Parcelable {
    public static final Parcelable.Creator<ForwardEmail> CREATOR = new C13381a();
    String[] addressCopyTos;
    String[] addressRecievers;
    String[] addressSecretTo;
    String content;
    String subject;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardEmail$a */
    public class C13381a implements Parcelable.Creator<ForwardEmail> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ForwardEmail createFromParcel(Parcel source) {
            return new ForwardEmail(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ForwardEmail[] newArray(int size) {
            return new ForwardEmail[size];
        }
    }

    public ForwardEmail() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ForwardEmail(Parcel in2) {
        this.subject = in2.readString();
        this.content = in2.readString();
        this.addressRecievers = in2.createStringArray();
        this.addressCopyTos = in2.createStringArray();
        this.addressSecretTo = in2.createStringArray();
    }

    public String[] getAddressCopyTos() {
        return this.addressCopyTos;
    }

    public String[] getAddressRecievers() {
        return this.addressRecievers;
    }

    public String[] getAddressSecretTo() {
        return this.addressSecretTo;
    }

    public String getContent() {
        return this.content;
    }

    public String getSubject() {
        return this.subject;
    }

    public void setAddressCopyTos(String[] addressCopyTos) {
        this.addressCopyTos = addressCopyTos;
    }

    public void setAddressRecievers(String[] addressRecievers) {
        this.addressRecievers = addressRecievers;
    }

    public void setAddressSecretTo(String[] addressSecretTo) {
        this.addressSecretTo = addressSecretTo;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.subject);
        dest.writeString(this.content);
        dest.writeStringArray(this.addressRecievers);
        dest.writeStringArray(this.addressCopyTos);
        dest.writeStringArray(this.addressSecretTo);
    }
}
