package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttResource implements Parcelable {
    public static final Parcelable.Creator<AttResource> CREATOR = new C8324a();
    private String content;
    private String creatorId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttResource$a */
    public class C8324a implements Parcelable.Creator<AttResource> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttResource createFromParcel(Parcel parcel) {
            return new AttResource(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttResource[] newArray(int i11) {
            return new AttResource[i11];
        }
    }

    public AttResource() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttResource(Parcel parcel) {
        this.content = parcel.readString();
        this.creatorId = parcel.readString();
    }

    public String getContent() {
        return this.content;
    }

    public String getCreatorId() {
        return this.creatorId;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setCreatorId(String str) {
        this.creatorId = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.content);
        parcel.writeString(this.creatorId);
    }
}
