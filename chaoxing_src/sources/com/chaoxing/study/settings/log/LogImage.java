package com.chaoxing.study.settings.log;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LogImage implements Parcelable {
    public static final Parcelable.Creator<LogImage> CREATOR = new C24862a();
    private int imageType;
    private Uri imageUri;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum IMAGE_TYPE {
        TYPE_IMAGE,
        TYPE_VIDEO,
        TYPE_ADD
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.log.LogImage$a */
    public class C24862a implements Parcelable.Creator<LogImage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LogImage createFromParcel(Parcel in2) {
            return new LogImage(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LogImage[] newArray(int size) {
            return new LogImage[size];
        }
    }

    public LogImage() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LogImage(Parcel in2) {
        this.imageUri = (Uri) in2.readParcelable(Uri.class.getClassLoader());
        this.imageType = in2.readInt();
    }

    public int getImageType() {
        return this.imageType;
    }

    public Uri getImageUri() {
        return this.imageUri;
    }

    public void setImageType(int imageType) {
        this.imageType = imageType;
    }

    public void setImageUri(Uri imageUri) {
        this.imageUri = imageUri;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.imageUri, flags);
        dest.writeInt(this.imageType);
    }
}
