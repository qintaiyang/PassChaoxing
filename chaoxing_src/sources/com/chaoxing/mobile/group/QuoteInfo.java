package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class QuoteInfo implements Parcelable {
    public static final Parcelable.Creator<QuoteInfo> CREATOR = new C13591a();
    private String transferContent;
    private String transferDescription;
    private String transferDescriptionLink;
    private String transferLink;
    private String transferLogo;
    private String transferTitle;
    private int transferType;
    private String transferTypeTitle;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.QuoteInfo$a */
    public class C13591a implements Parcelable.Creator<QuoteInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public QuoteInfo createFromParcel(Parcel in2) {
            return new QuoteInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public QuoteInfo[] newArray(int size) {
            return new QuoteInfo[size];
        }
    }

    public QuoteInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public QuoteInfo(Parcel in2) {
        this.transferLink = in2.readString();
        this.transferLogo = in2.readString();
        this.transferTitle = in2.readString();
        this.transferDescriptionLink = in2.readString();
        this.transferDescription = in2.readString();
        this.transferContent = in2.readString();
        this.transferType = in2.readInt();
        this.transferTypeTitle = in2.readString();
    }

    public String getTransferContent() {
        return this.transferContent;
    }

    public String getTransferDescription() {
        return this.transferDescription;
    }

    public String getTransferDescriptionLink() {
        return this.transferDescriptionLink;
    }

    public String getTransferLink() {
        return this.transferLink;
    }

    public String getTransferLogo() {
        return this.transferLogo;
    }

    public String getTransferTitle() {
        return this.transferTitle;
    }

    public int getTransferType() {
        return this.transferType;
    }

    public String getTransferTypeTitle() {
        return this.transferTypeTitle;
    }

    public void setTransferContent(String transferContent) {
        this.transferContent = transferContent;
    }

    public void setTransferDescription(String transferDescription) {
        this.transferDescription = transferDescription;
    }

    public void setTransferDescriptionLink(String transferDescriptionLink) {
        this.transferDescriptionLink = transferDescriptionLink;
    }

    public void setTransferLink(String transferLink) {
        this.transferLink = transferLink;
    }

    public void setTransferLogo(String transferLogo) {
        this.transferLogo = transferLogo;
    }

    public void setTransferTitle(String transferTitle) {
        this.transferTitle = transferTitle;
    }

    public void setTransferType(int transferType) {
        this.transferType = transferType;
    }

    public void setTransferTypeTitle(String transferTypeTitle) {
        this.transferTypeTitle = transferTypeTitle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.transferLink);
        dest.writeString(this.transferLogo);
        dest.writeString(this.transferTitle);
        dest.writeString(this.transferDescriptionLink);
        dest.writeString(this.transferDescription);
        dest.writeString(this.transferContent);
        dest.writeInt(this.transferType);
        dest.writeString(this.transferTypeTitle);
    }
}
