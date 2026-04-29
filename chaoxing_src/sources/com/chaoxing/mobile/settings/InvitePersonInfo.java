package com.chaoxing.mobile.settings;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.study.contacts.ContactPersonInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class InvitePersonInfo extends ContactPersonInfo {
    public static final Parcelable.Creator<InvitePersonInfo> CREATOR = new C21926a();
    private long verifytime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.InvitePersonInfo$a */
    public class C21926a implements Parcelable.Creator<InvitePersonInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InvitePersonInfo createFromParcel(Parcel source) {
            return new InvitePersonInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InvitePersonInfo[] newArray(int size) {
            return new InvitePersonInfo[size];
        }
    }

    @Override // com.chaoxing.study.contacts.ContactPersonInfo, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getVerifytime() {
        return this.verifytime;
    }

    public void setVerifytime(long verifytime) {
        this.verifytime = verifytime;
    }

    public InvitePersonInfo(Parcel in2) {
        super(in2);
        this.verifytime = in2.readLong();
    }

    @Override // com.chaoxing.study.contacts.ContactPersonInfo, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeLong(this.verifytime);
    }
}
