package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class OtherConfig implements Parcelable {
    public static final Parcelable.Creator<OtherConfig> CREATOR = new C13588a();
    private String author;

    /* renamed from: id */
    private String f46677id;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.OtherConfig$a */
    public class C13588a implements Parcelable.Creator<OtherConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public OtherConfig createFromParcel(Parcel in2) {
            return new OtherConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public OtherConfig[] newArray(int size) {
            return new OtherConfig[size];
        }
    }

    public OtherConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public OtherConfig(Parcel in2) {
        this.author = in2.readString();
        this.f46677id = in2.readString();
    }

    public String getAuthor() {
        return this.author;
    }

    public String getId() {
        return this.f46677id;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setId(String id2) {
        this.f46677id = id2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.author);
        dest.writeString(this.f46677id);
    }
}
