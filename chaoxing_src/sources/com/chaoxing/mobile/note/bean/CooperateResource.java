package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CooperateResource implements Parcelable {
    public static final Parcelable.Creator<CooperateResource> CREATOR = new C17306a();
    private String creatorPuid;
    private String inviteSign;
    private boolean openInviteSign;
    private String resourceCid;
    private int resourceType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.CooperateResource$a */
    public class C17306a implements Parcelable.Creator<CooperateResource> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CooperateResource createFromParcel(Parcel in2) {
            return new CooperateResource(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CooperateResource[] newArray(int size) {
            return new CooperateResource[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCreatorPuid() {
        return this.creatorPuid;
    }

    public String getInviteSign() {
        return this.inviteSign;
    }

    public String getResourceCid() {
        return this.resourceCid;
    }

    public int getResourceType() {
        return this.resourceType;
    }

    public boolean isOpenInviteSign() {
        return this.openInviteSign;
    }

    public void setCreatorPuid(String creatorPuid) {
        this.creatorPuid = creatorPuid;
    }

    public void setInviteSign(String inviteSign) {
        this.inviteSign = inviteSign;
    }

    public void setOpenInviteSign(boolean openInviteSign) {
        this.openInviteSign = openInviteSign;
    }

    public void setResourceCid(String resourceCid) {
        this.resourceCid = resourceCid;
    }

    public void setResourceType(int resourceType) {
        this.resourceType = resourceType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.openInviteSign ? (byte) 1 : (byte) 0);
        parcel.writeString(this.resourceCid);
        parcel.writeString(this.creatorPuid);
        parcel.writeInt(this.resourceType);
        parcel.writeString(this.inviteSign);
    }

    public CooperateResource(Parcel in2) {
        boolean z11;
        if (in2.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.openInviteSign = z11;
        this.resourceCid = in2.readString();
        this.creatorPuid = in2.readString();
        this.resourceType = in2.readInt();
        this.inviteSign = in2.readString();
    }
}
