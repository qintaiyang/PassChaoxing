package com.chaoxing.libhtmleditor.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PastedImage implements Parcelable {
    public static final Parcelable.Creator<PastedImage> CREATOR = new C7673a();

    /* renamed from: id */
    private String f24865id;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.bean.PastedImage$a */
    public class C7673a implements Parcelable.Creator<PastedImage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PastedImage createFromParcel(Parcel parcel) {
            return new PastedImage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PastedImage[] newArray(int i11) {
            return new PastedImage[i11];
        }
    }

    public PastedImage() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PastedImage(Parcel parcel) {
        this.f24865id = parcel.readString();
        this.url = parcel.readString();
    }

    public String getId() {
        return this.f24865id;
    }

    public String getUrl() {
        return this.url;
    }

    public void setId(String str) {
        this.f24865id = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.f24865id);
        parcel.writeString(this.url);
    }
}
