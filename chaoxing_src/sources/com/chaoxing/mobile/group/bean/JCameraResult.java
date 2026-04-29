package com.chaoxing.mobile.group.bean;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class JCameraResult implements Parcelable {
    public static final Parcelable.Creator<JCameraResult> CREATOR = new C13702a();
    private Uri imageUri;
    private List<Uri> imageUris;
    private List<Uri> mediaUris;
    private String ocrResult;
    private int optMode;
    private Uri videoUri;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.JCameraResult$a */
    public class C13702a implements Parcelable.Creator<JCameraResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public JCameraResult createFromParcel(Parcel in2) {
            return new JCameraResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public JCameraResult[] newArray(int size) {
            return new JCameraResult[size];
        }
    }

    public JCameraResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public JCameraResult(Parcel in2) {
        this.optMode = in2.readInt();
        this.imageUri = (Uri) in2.readParcelable(Uri.class.getClassLoader());
        this.videoUri = (Uri) in2.readParcelable(Uri.class.getClassLoader());
        Parcelable.Creator creator = Uri.CREATOR;
        this.imageUris = in2.createTypedArrayList(creator);
        this.mediaUris = in2.createTypedArrayList(creator);
        this.ocrResult = in2.readString();
    }

    public Uri getImageUri() {
        return this.imageUri;
    }

    public List<Uri> getImageUris() {
        return this.imageUris;
    }

    public List<Uri> getMediaUris() {
        return this.mediaUris;
    }

    public String getOcrResult() {
        return this.ocrResult;
    }

    public int getOptMode() {
        return this.optMode;
    }

    public Uri getVideoUri() {
        return this.videoUri;
    }

    public void setImageUri(Uri imageUri) {
        this.imageUri = imageUri;
    }

    public void setImageUris(List<Uri> imageUris) {
        this.imageUris = imageUris;
    }

    public void setMediaUris(List<Uri> mediaUris) {
        this.mediaUris = mediaUris;
    }

    public void setOcrResult(String ocrResult) {
        this.ocrResult = ocrResult;
    }

    public void setOptMode(int optMode) {
        this.optMode = optMode;
    }

    public void setVideoUri(Uri videoUri) {
        this.videoUri = videoUri;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.optMode);
        dest.writeParcelable(this.imageUri, flags);
        dest.writeParcelable(this.videoUri, flags);
        dest.writeTypedList(this.imageUris);
        dest.writeTypedList(this.mediaUris);
        dest.writeString(this.ocrResult);
    }
}
