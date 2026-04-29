package com.chaoxing.imageeditlibrary.watermark.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class WatermarkData implements Parcelable {
    public static final Parcelable.Creator<WatermarkData> CREATOR = new C7580a();
    private String content;
    private int fileType;
    private String fontColor;
    private String fontfamily;
    private int fontsize;
    private boolean isImageMark;
    private String markObjectId;
    private String objectId;
    private float opacity;
    private String pos;
    private String resId;
    private int rotation;
    private float scale;
    private int tiled;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.bean.WatermarkData$a */
    public class C7580a implements Parcelable.Creator<WatermarkData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WatermarkData createFromParcel(Parcel parcel) {
            return new WatermarkData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WatermarkData[] newArray(int i11) {
            return new WatermarkData[i11];
        }
    }

    public WatermarkData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WatermarkData(Parcel parcel) {
        this.resId = parcel.readString();
        this.objectId = parcel.readString();
        this.fileType = parcel.readInt();
        this.markObjectId = parcel.readString();
        this.isImageMark = parcel.readByte() != 0;
        this.opacity = parcel.readFloat();
        this.tiled = parcel.readInt();
        this.content = parcel.readString();
        this.fontsize = parcel.readInt();
        this.fontfamily = parcel.readString();
        this.fontColor = parcel.readString();
        this.scale = parcel.readFloat();
        this.rotation = parcel.readInt();
        this.pos = parcel.readString();
    }

    public String getContent() {
        return this.content;
    }

    public int getFileType() {
        return this.fileType;
    }

    public String getFontColor() {
        return this.fontColor;
    }

    public String getFontfamily() {
        return this.fontfamily;
    }

    public int getFontsize() {
        return this.fontsize;
    }

    public String getMarkObjectId() {
        return this.markObjectId;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public float getOpacity() {
        return this.opacity;
    }

    public String getPos() {
        return this.pos;
    }

    public String getResId() {
        return this.resId;
    }

    public int getRotation() {
        return this.rotation;
    }

    public float getScale() {
        return this.scale;
    }

    public int getTiled() {
        return this.tiled;
    }

    public boolean isImageMark() {
        return this.isImageMark;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setFileType(int i11) {
        this.fileType = i11;
    }

    public void setFontColor(String str) {
        this.fontColor = str;
    }

    public void setFontfamily(String str) {
        this.fontfamily = str;
    }

    public void setFontsize(int i11) {
        this.fontsize = i11;
    }

    public void setImageMark(boolean z11) {
        this.isImageMark = z11;
    }

    public void setMarkObjectId(String str) {
        this.markObjectId = str;
    }

    public void setObjectId(String str) {
        this.objectId = str;
    }

    public void setOpacity(float f11) {
        this.opacity = f11;
    }

    public void setPos(String str) {
        this.pos = str;
    }

    public void setResId(String str) {
        this.resId = str;
    }

    public void setRotation(int i11) {
        this.rotation = i11;
    }

    public void setScale(float f11) {
        this.scale = f11;
    }

    public void setTiled(int i11) {
        this.tiled = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.resId);
        parcel.writeString(this.objectId);
        parcel.writeInt(this.fileType);
        parcel.writeString(this.markObjectId);
        parcel.writeByte(this.isImageMark ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.opacity);
        parcel.writeInt(this.tiled);
        parcel.writeString(this.content);
        parcel.writeInt(this.fontsize);
        parcel.writeString(this.fontfamily);
        parcel.writeString(this.fontColor);
        parcel.writeFloat(this.scale);
        parcel.writeInt(this.rotation);
        parcel.writeString(this.pos);
    }
}
