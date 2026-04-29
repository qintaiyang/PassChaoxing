package com.chaoxing.mobile.attention.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Topic implements Parcelable {
    public static final Parcelable.Creator<Topic> CREATOR = new C8480a();
    private Creater creater;

    /* renamed from: id */
    private long f27649id;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.model.Topic$a */
    public class C8480a implements Parcelable.Creator<Topic> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Topic createFromParcel(Parcel parcel) {
            return new Topic(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Topic[] newArray(int i11) {
            return new Topic[i11];
        }
    }

    public Topic() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Topic(Parcel source) {
        this.creater = (Creater) source.readParcelable(Creater.class.getClassLoader());
        this.f27649id = source.readLong();
        this.title = source.readString();
    }

    public Creater getCreater() {
        return this.creater;
    }

    public long getId() {
        return this.f27649id;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCreater(Creater creater) {
        this.creater = creater;
    }

    public void setId(long cId) {
        this.f27649id = cId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flag) {
        dest.writeParcelable(this.creater, flag);
        dest.writeLong(this.f27649id);
        dest.writeString(this.title);
    }
}
