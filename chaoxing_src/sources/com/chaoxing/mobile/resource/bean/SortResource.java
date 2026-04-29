package com.chaoxing.mobile.resource.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SortResource implements Parcelable {
    public static final Parcelable.Creator<SortResource> CREATOR = new C21087a();
    private String cataid;
    private String key;
    private int norder;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.bean.SortResource$a */
    public class C21087a implements Parcelable.Creator<SortResource> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SortResource createFromParcel(Parcel in2) {
            return new SortResource(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SortResource[] newArray(int size) {
            return new SortResource[size];
        }
    }

    public SortResource() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SortResource(Parcel in2) {
        this.norder = in2.readInt();
        this.cataid = in2.readString();
        this.key = in2.readString();
    }

    public String getCataid() {
        return this.cataid;
    }

    public String getKey() {
        return this.key;
    }

    public int getNorder() {
        return this.norder;
    }

    public void setCataid(String cataid) {
        this.cataid = cataid;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public void setNorder(int norder) {
        this.norder = norder;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.norder);
        dest.writeString(this.cataid);
        dest.writeString(this.key);
    }
}
