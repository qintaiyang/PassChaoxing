package com.chaoxing.webkit.layer.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.Attachment;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AttDom implements Parcelable {
    public static final Parcelable.Creator<AttDom> CREATOR = new C25058a();
    private String attId;
    private String attStr;
    private int attType;
    private Attachment attachment;
    private String cid;
    private AttDOMRect domBounds;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.bean.AttDom$a */
    public class C25058a implements Parcelable.Creator<AttDom> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttDom createFromParcel(Parcel in2) {
            return new AttDom(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttDom[] newArray(int size) {
            return new AttDom[size];
        }
    }

    public AttDom() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttDom(Parcel in2) {
        this.cid = in2.readString();
        this.attType = in2.readInt();
        this.attId = in2.readString();
        this.attStr = in2.readString();
        this.domBounds = (AttDOMRect) in2.readParcelable(AttDOMRect.class.getClassLoader());
    }

    public String getAttId() {
        return this.attId;
    }

    public String getAttStr() {
        return this.attStr;
    }

    public int getAttType() {
        return this.attType;
    }

    public Attachment getAttachment() {
        return this.attachment;
    }

    public String getCId() {
        return this.cid;
    }

    public AttDOMRect getDomBounds() {
        return this.domBounds;
    }

    public void setAttId(String attId) {
        this.attId = attId;
    }

    public void setAttStr(String attStr) {
        this.attStr = attStr;
    }

    public void setAttType(int attType) {
        this.attType = attType;
    }

    public void setAttachment(Attachment attachment) {
        this.attachment = attachment;
    }

    public void setCId(String cid) {
        this.cid = cid;
    }

    public void setDomBounds(AttDOMRect domBounds) {
        this.domBounds = domBounds;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.cid);
        dest.writeInt(this.attType);
        dest.writeString(this.attId);
        dest.writeString(this.attStr);
        dest.writeParcelable(this.domBounds, flags);
    }
}
