package com.chaoxing.libhtmleditor.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class OpenImage implements Parcelable {
    public static final Parcelable.Creator<OpenImage> CREATOR = new C7672a();

    /* renamed from: id */
    private String f24864id;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.bean.OpenImage$a */
    public class C7672a implements Parcelable.Creator<OpenImage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public OpenImage createFromParcel(Parcel parcel) {
            return new OpenImage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public OpenImage[] newArray(int i11) {
            return new OpenImage[i11];
        }
    }

    public OpenImage() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public OpenImage(Parcel parcel) {
        this.f24864id = parcel.readString();
        this.url = parcel.readString();
    }

    public String getId() {
        return this.f24864id;
    }

    public String getUrl() {
        return this.url;
    }

    public void setId(String str) {
        this.f24864id = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.f24864id);
        parcel.writeString(this.url);
    }
}
