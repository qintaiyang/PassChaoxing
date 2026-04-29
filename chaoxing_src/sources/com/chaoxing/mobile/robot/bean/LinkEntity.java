package com.chaoxing.mobile.robot.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LinkEntity implements Parcelable {
    public static final Parcelable.Creator<LinkEntity> CREATOR = new C21793a();
    private int linkIndex;
    private int linkLength;
    private String linkUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.bean.LinkEntity$a */
    public class C21793a implements Parcelable.Creator<LinkEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LinkEntity createFromParcel(Parcel source) {
            return new LinkEntity(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LinkEntity[] newArray(int size) {
            return new LinkEntity[size];
        }
    }

    public LinkEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LinkEntity(Parcel in2) {
        this.linkIndex = in2.readInt();
        this.linkLength = in2.readInt();
        this.linkUrl = in2.readString();
    }

    public int getLinkIndex() {
        return this.linkIndex;
    }

    public int getLinkLength() {
        return this.linkLength;
    }

    public String getLinkUrl() {
        return this.linkUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.linkIndex);
        dest.writeInt(this.linkLength);
        dest.writeString(this.linkUrl);
    }
}
