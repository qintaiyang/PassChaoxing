package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PreviewResult implements Parcelable, Serializable {
    public static final Parcelable.Creator<PreviewResult> CREATOR = new C10337a();
    public static final int MODE_DELTE = 1;
    public static final int MODE_REPLACE = 2;
    private String imagePath;
    private boolean isFromService;
    private int opt;
    private int position;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.PreviewResult$a */
    public class C10337a implements Parcelable.Creator<PreviewResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PreviewResult createFromParcel(Parcel in2) {
            return new PreviewResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PreviewResult[] newArray(int size) {
            return new PreviewResult[size];
        }
    }

    public PreviewResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PreviewResult(Parcel in2) {
        this.opt = in2.readInt();
        this.isFromService = in2.readByte() != 0;
        this.imagePath = in2.readString();
        this.url = in2.readString();
        this.position = in2.readInt();
    }

    public String getImagePath() {
        return this.imagePath;
    }

    public int getOpt() {
        return this.opt;
    }

    public int getPosition() {
        return this.position;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isFromService() {
        return this.isFromService;
    }

    public void setFromService(boolean fromService) {
        this.isFromService = fromService;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public void setOpt(int opt) {
        this.opt = opt;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String toString() {
        return "PreviewResult{opt=" + this.opt + ", isFromService=" + this.isFromService + ", position=" + this.position + ", imagePath='" + this.imagePath + "', url='" + this.url + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.opt);
        parcel.writeByte(this.isFromService ? (byte) 1 : (byte) 0);
        parcel.writeString(this.imagePath);
        parcel.writeString(this.url);
        parcel.writeInt(this.position);
    }
}
