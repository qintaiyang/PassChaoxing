package com.chaoxing.gallery.data;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MediaMineType implements Parcelable {
    public static final Parcelable.Creator<MediaMineType> CREATOR = new C7479a();
    private String mineType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.data.MediaMineType$a */
    public class C7479a implements Parcelable.Creator<MediaMineType> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaMineType createFromParcel(Parcel parcel) {
            return new MediaMineType(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaMineType[] newArray(int i11) {
            return new MediaMineType[i11];
        }
    }

    public MediaMineType(String str) {
        this.mineType = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getMineType() {
        return this.mineType;
    }

    public boolean isImage() {
        return !TextUtils.isEmpty(this.mineType) && this.mineType.startsWith("image");
    }

    public boolean isVideo() {
        return !TextUtils.isEmpty(this.mineType) && this.mineType.startsWith("video");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.mineType);
    }

    public MediaMineType(Parcel parcel) {
        this.mineType = parcel.readString();
    }
}
