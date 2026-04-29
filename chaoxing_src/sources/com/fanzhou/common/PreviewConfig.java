package com.fanzhou.common;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PreviewConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<PreviewConfig> CREATOR = new C25809a();
    private int delete;
    private int download;
    private int edit;
    private int getOriginSize;
    private int immediatelyEdit;
    private int justShowOriginImg;
    private int replace;
    private int share;
    private int showOpt;
    private int showReview;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.common.PreviewConfig$a */
    public class C25809a implements Parcelable.Creator<PreviewConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PreviewConfig createFromParcel(Parcel source) {
            return new PreviewConfig(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PreviewConfig[] newArray(int size) {
            return new PreviewConfig[size];
        }
    }

    public PreviewConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PreviewConfig(Parcel in2) {
        this.edit = in2.readInt();
        this.showReview = in2.readInt();
        this.showOpt = in2.readInt();
        this.justShowOriginImg = in2.readInt();
        this.replace = in2.readInt();
        this.getOriginSize = in2.readInt();
        this.immediatelyEdit = in2.readInt();
        this.download = in2.readInt();
        this.delete = in2.readInt();
        this.share = in2.readInt();
    }

    public int getDelete() {
        return this.delete;
    }

    public int getDownload() {
        return this.download;
    }

    public int getEdit() {
        return this.edit;
    }

    public int getGetOriginSize() {
        return this.getOriginSize;
    }

    public int getImmediatelyEdit() {
        return this.immediatelyEdit;
    }

    public int getJustShowOriginImg() {
        return this.justShowOriginImg;
    }

    public int getReplace() {
        return this.replace;
    }

    public int getShare() {
        return this.share;
    }

    public int getShowOpt() {
        return this.showOpt;
    }

    public int getShowReview() {
        return this.showReview;
    }

    public void setDelete(int delete) {
        this.delete = delete;
    }

    public void setDownload(int download) {
        this.download = download;
    }

    public void setEdit(int edit) {
        this.edit = edit;
    }

    public void setGetOriginSize(int getOriginSize) {
        this.getOriginSize = getOriginSize;
    }

    public void setImmediatelyEdit(int immediatelyEdit) {
        this.immediatelyEdit = immediatelyEdit;
    }

    public void setJustShowOriginImg(int justShowOriginImg) {
        this.justShowOriginImg = justShowOriginImg;
    }

    public void setReplace(int replace) {
        this.replace = replace;
    }

    public void setShare(int share) {
        this.share = share;
    }

    public void setShowOpt(int showOpt) {
        this.showOpt = showOpt;
    }

    public void setShowReview(int showReview) {
        this.showReview = showReview;
    }

    public String toString() {
        return "PreviewConfig{edit=" + this.edit + ", showReview=" + this.showReview + ", showOpt=" + this.showOpt + ", justShowOriginImg=" + this.justShowOriginImg + ", replace=" + this.replace + ", getOriginSize=" + this.getOriginSize + ", immediatelyEdit=" + this.immediatelyEdit + ", download=" + this.download + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.edit);
        dest.writeInt(this.showReview);
        dest.writeInt(this.showOpt);
        dest.writeInt(this.justShowOriginImg);
        dest.writeInt(this.replace);
        dest.writeInt(this.getOriginSize);
        dest.writeInt(this.immediatelyEdit);
        dest.writeInt(this.download);
        dest.writeInt(this.delete);
        dest.writeInt(this.share);
    }
}
