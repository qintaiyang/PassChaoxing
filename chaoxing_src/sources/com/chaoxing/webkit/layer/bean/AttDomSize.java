package com.chaoxing.webkit.layer.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AttDomSize implements Parcelable {
    public static final Parcelable.Creator<AttDomSize> CREATOR = new C25059a();
    private String attId;
    private int height;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.bean.AttDomSize$a */
    public class C25059a implements Parcelable.Creator<AttDomSize> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttDomSize createFromParcel(Parcel in2) {
            return new AttDomSize(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttDomSize[] newArray(int size) {
            return new AttDomSize[size];
        }
    }

    private AttDomSize(String attId, int height) {
        this.attId = attId;
        this.height = height;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static AttDomSize create(String attId, int height) {
        return new AttDomSize(attId, height);
    }

    public String getAttId() {
        return this.attId;
    }

    public int getHeight() {
        return this.height;
    }

    public void setAttId(String attId) {
        this.attId = attId;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.attId);
        dest.writeInt(this.height);
    }

    public AttDomSize(Parcel in2) {
        this.attId = in2.readString();
        this.height = in2.readInt();
    }
}
