package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttLinker implements Parcelable {
    public static final Parcelable.Creator<AttLinker> CREATOR = new C8312a();
    private String imgUrl;
    private String textContent;
    private String title;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttLinker$a */
    public class C8312a implements Parcelable.Creator<AttLinker> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttLinker createFromParcel(Parcel parcel) {
            return new AttLinker(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttLinker[] newArray(int i11) {
            return new AttLinker[i11];
        }
    }

    public AttLinker() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttLinker(Parcel parcel) {
        this.title = parcel.readString();
        this.textContent = parcel.readString();
        this.imgUrl = parcel.readString();
        this.url = parcel.readString();
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public String getTextContent() {
        return this.textContent;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public void setImgUrl(String str) {
        this.imgUrl = str;
    }

    public void setTextContent(String str) {
        this.textContent = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "AttLinker{title='" + this.title + "', textContent='" + this.textContent + "', imgUrl='" + this.imgUrl + "', url='" + this.url + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.title);
        parcel.writeString(this.textContent);
        parcel.writeString(this.imgUrl);
        parcel.writeString(this.url);
    }
}
