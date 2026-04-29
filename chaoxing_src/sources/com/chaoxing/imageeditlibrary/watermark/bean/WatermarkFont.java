package com.chaoxing.imageeditlibrary.watermark.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class WatermarkFont implements Parcelable {
    public static final Parcelable.Creator<WatermarkFont> CREATOR = new C7581a();
    private transient String fontPath;
    private int imgHeight;
    private String imgUrl;
    private int imgWidth;
    private transient boolean isSelected;
    private String name;
    private transient int progress = -1;
    private String showName;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.bean.WatermarkFont$a */
    public class C7581a implements Parcelable.Creator<WatermarkFont> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WatermarkFont createFromParcel(Parcel parcel) {
            return new WatermarkFont(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WatermarkFont[] newArray(int i11) {
            return new WatermarkFont[i11];
        }
    }

    public WatermarkFont() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getFontPath() {
        return this.fontPath;
    }

    public int getImgHeight() {
        return this.imgHeight;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public int getImgWidth() {
        return this.imgWidth;
    }

    public String getName() {
        return this.name;
    }

    public int getProgress() {
        return this.progress;
    }

    public String getShowName() {
        return this.showName;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setFontPath(String str) {
        this.fontPath = str;
    }

    public void setImgHeight(int i11) {
        this.imgHeight = i11;
    }

    public void setImgUrl(String str) {
        this.imgUrl = str;
    }

    public void setImgWidth(int i11) {
        this.imgWidth = i11;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setProgress(int i11) {
        this.progress = i11;
    }

    public void setSelected(boolean z11) {
        this.isSelected = z11;
    }

    public void setShowName(String str) {
        this.showName = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.name);
        parcel.writeString(this.imgUrl);
        parcel.writeInt(this.imgWidth);
        parcel.writeInt(this.imgHeight);
        parcel.writeString(this.showName);
        parcel.writeString(this.url);
    }

    public WatermarkFont(Parcel parcel) {
        this.name = parcel.readString();
        this.imgUrl = parcel.readString();
        this.imgWidth = parcel.readInt();
        this.imgHeight = parcel.readInt();
        this.showName = parcel.readString();
        this.url = parcel.readString();
    }
}
