package com.chaoxing.videoplayer.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VideoAddress implements Parcelable {
    public static final Parcelable.Creator<VideoAddress> CREATOR = new C24986a();
    private List<ClarityItem> carityList;
    private String downloadUrl;
    private String m3u8Url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.model.VideoAddress$a */
    public class C24986a implements Parcelable.Creator<VideoAddress> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VideoAddress createFromParcel(Parcel in2) {
            return new VideoAddress(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VideoAddress[] newArray(int size) {
            return new VideoAddress[size];
        }
    }

    public VideoAddress() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VideoAddress(Parcel in2) {
        this.carityList = in2.createTypedArrayList(ClarityItem.CREATOR);
        this.m3u8Url = in2.readString();
        this.downloadUrl = in2.readString();
    }

    public List<ClarityItem> getCarityList() {
        return this.carityList;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public String getM3u8Url() {
        return this.m3u8Url;
    }

    public void setCarityList(List<ClarityItem> carityList) {
        this.carityList = carityList;
    }

    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }

    public void setM3u8Url(String m3u8Url) {
        this.m3u8Url = m3u8Url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.carityList);
        dest.writeString(this.m3u8Url);
        dest.writeString(this.downloadUrl);
    }
}
