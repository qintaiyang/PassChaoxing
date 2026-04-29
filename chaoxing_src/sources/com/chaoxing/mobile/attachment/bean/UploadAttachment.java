package com.chaoxing.mobile.attachment.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.Attachment;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class UploadAttachment implements Parcelable {
    public static final Parcelable.Creator<UploadAttachment> CREATOR = new C8297a();
    private Attachment attachment;
    private int attachmentType;
    private int from;

    /* renamed from: id */
    private String f27088id;
    private int isUploaded;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.bean.UploadAttachment$a */
    public class C8297a implements Parcelable.Creator<UploadAttachment> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UploadAttachment createFromParcel(Parcel parcel) {
            return new UploadAttachment(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UploadAttachment[] newArray(int i11) {
            return new UploadAttachment[i11];
        }
    }

    public UploadAttachment() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UploadAttachment(Parcel parcel) {
        this.attachmentType = parcel.readInt();
        this.attachment = (Attachment) parcel.readParcelable(Attachment.class.getClassLoader());
        this.f27088id = parcel.readString();
        this.isUploaded = parcel.readInt();
        this.from = parcel.readInt();
    }

    public Attachment getAttachment() {
        return this.attachment;
    }

    public int getAttachmentType() {
        return this.attachmentType;
    }

    public int getFrom() {
        return this.from;
    }

    public String getId() {
        return this.f27088id;
    }

    public int getIsUploaded() {
        return this.isUploaded;
    }

    public void setAttachment(Attachment attachment) {
        this.attachment = attachment;
    }

    public void setAttachmentType(int i11) {
        this.attachmentType = i11;
    }

    public void setFrom(int i11) {
        this.from = i11;
    }

    public void setId(String str) {
        this.f27088id = str;
    }

    public void setIsUploaded(int i11) {
        this.isUploaded = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.attachmentType);
        parcel.writeParcelable(this.attachment, i11);
        parcel.writeString(this.f27088id);
        parcel.writeInt(this.isUploaded);
        parcel.writeInt(this.from);
    }
}
