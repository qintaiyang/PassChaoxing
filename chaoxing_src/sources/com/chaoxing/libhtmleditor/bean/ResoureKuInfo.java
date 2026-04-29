package com.chaoxing.libhtmleditor.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ResoureKuInfo implements Parcelable {
    public static final Parcelable.Creator<ResoureKuInfo> CREATOR = new C7674a();
    private AttDababase att_dababase;
    private int attachmentType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.bean.ResoureKuInfo$a */
    public class C7674a implements Parcelable.Creator<ResoureKuInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResoureKuInfo createFromParcel(Parcel parcel) {
            return new ResoureKuInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResoureKuInfo[] newArray(int i11) {
            return new ResoureKuInfo[i11];
        }
    }

    public ResoureKuInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ResoureKuInfo(Parcel parcel) {
        this.attachmentType = parcel.readInt();
        this.att_dababase = (AttDababase) parcel.readParcelable(AttDababase.class.getClassLoader());
    }

    public AttDababase getAtt_dababase() {
        return this.att_dababase;
    }

    public int getAttachmentType() {
        return this.attachmentType;
    }

    public void setAtt_dababase(AttDababase attDababase) {
        this.att_dababase = attDababase;
    }

    public void setAttachmentType(int i11) {
        this.attachmentType = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.attachmentType);
        parcel.writeParcelable(this.att_dababase, i11);
    }
}
