package com.chaoxing.webkit.layer.data;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VideoData implements Parcelable {
    public static final Parcelable.Creator<VideoData> CREATOR = new C25063a();

    /* renamed from: hd */
    private String f95536hd;

    /* renamed from: md */
    private String f95537md;
    private String msg;
    private String objectid;
    private String resId;
    private int result;

    /* renamed from: sd */
    private String f95538sd;
    private Long timeTag;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.data.VideoData$a */
    public class C25063a implements Parcelable.Creator<VideoData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VideoData createFromParcel(Parcel in2) {
            return new VideoData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VideoData[] newArray(int size) {
            return new VideoData[size];
        }
    }

    public VideoData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VideoData(Parcel in2) {
        this.result = in2.readInt();
        this.msg = in2.readString();
        this.objectid = in2.readString();
        this.resId = in2.readString();
        this.f95537md = in2.readString();
        this.f95536hd = in2.readString();
        this.f95538sd = in2.readString();
        if (in2.readByte() == 0) {
            this.timeTag = null;
        } else {
            this.timeTag = Long.valueOf(in2.readLong());
        }
    }

    public String getHd() {
        return this.f95536hd;
    }

    public String getMd() {
        return this.f95537md;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getObjectid() {
        return this.objectid;
    }

    public String getResId() {
        return this.resId;
    }

    public int getResult() {
        return this.result;
    }

    public String getSd() {
        return this.f95538sd;
    }

    public Long getTimeTag() {
        return this.timeTag;
    }

    public void setHd(String hd2) {
        this.f95536hd = hd2;
    }

    public void setMd(String md2) {
        this.f95537md = md2;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setObjectid(String objectid) {
        this.objectid = objectid;
    }

    public void setResId(String resId) {
        this.resId = resId;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public void setSd(String sd2) {
        this.f95538sd = sd2;
    }

    public void setTimeTag(Long timeTag) {
        this.timeTag = timeTag;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.result);
        dest.writeString(this.msg);
        dest.writeString(this.objectid);
        dest.writeString(this.resId);
        dest.writeString(this.f95537md);
        dest.writeString(this.f95536hd);
        dest.writeString(this.f95538sd);
        if (this.timeTag == null) {
            dest.writeByte((byte) 0);
        } else {
            dest.writeByte((byte) 1);
            dest.writeLong(this.timeTag.longValue());
        }
    }
}
