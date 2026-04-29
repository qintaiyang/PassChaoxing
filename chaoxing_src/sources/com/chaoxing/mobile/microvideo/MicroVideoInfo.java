package com.chaoxing.mobile.microvideo;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MicroVideoInfo implements Parcelable {
    public static final Parcelable.Creator<MicroVideoInfo> CREATOR = new C17176a();
    private String author;
    private String authorIntroductor;
    private String cover;
    private int downloadTimes;
    private long inserttime;
    private String iphoneAddr;
    private String keyword;
    private String longer;
    private String path;
    private int playtimes;
    private String source;
    private String summary;
    private String unit;
    private String videoName;
    private String videodxid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.microvideo.MicroVideoInfo$a */
    public class C17176a implements Parcelable.Creator<MicroVideoInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MicroVideoInfo createFromParcel(Parcel source) {
            return new MicroVideoInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MicroVideoInfo[] newArray(int size) {
            return new MicroVideoInfo[size];
        }
    }

    public MicroVideoInfo(Parcel source) {
        this.author = source.readString();
        this.authorIntroductor = source.readString();
        this.iphoneAddr = source.readString();
        this.keyword = source.readString();
        this.cover = source.readString();
        this.downloadTimes = source.readInt();
        this.inserttime = source.readLong();
        this.longer = source.readString();
        this.path = source.readString();
        this.source = source.readString();
        this.summary = source.readString();
        this.playtimes = source.readInt();
        this.videoName = source.readString();
        this.unit = source.readString();
        this.videodxid = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getAuthorIntroductor() {
        return this.authorIntroductor;
    }

    public String getCover() {
        return this.cover;
    }

    public int getDownloadTimes() {
        return this.downloadTimes;
    }

    public long getInserttime() {
        return this.inserttime;
    }

    public String getIphoneAddr() {
        return this.iphoneAddr;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public String getLonger() {
        return this.longer;
    }

    public String getPath() {
        return this.path;
    }

    public int getPlaytimes() {
        return this.playtimes;
    }

    public String getSource() {
        return this.source;
    }

    public String getSummary() {
        return this.summary;
    }

    public String getUnit() {
        return this.unit;
    }

    public String getVideoName() {
        return this.videoName;
    }

    public String getVideodxid() {
        return this.videodxid;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setAuthorIntroductor(String authorIntroductor) {
        this.authorIntroductor = authorIntroductor;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public void setDownloadTimes(int downloadTimes) {
        this.downloadTimes = downloadTimes;
    }

    public void setInserttime(long inserttime) {
        this.inserttime = inserttime;
    }

    public void setIphoneAddr(String iphoneAddr) {
        this.iphoneAddr = iphoneAddr;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public void setLonger(String longer) {
        this.longer = longer;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public void setPlaytimes(int playtimes) {
        this.playtimes = playtimes;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public void setVideoName(String videoName) {
        this.videoName = videoName;
    }

    public void setVideodxid(String videodxid) {
        this.videodxid = videodxid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.author);
        dest.writeString(this.authorIntroductor);
        dest.writeString(this.iphoneAddr);
        dest.writeString(this.keyword);
        dest.writeString(this.cover);
        dest.writeInt(this.downloadTimes);
        dest.writeLong(this.inserttime);
        dest.writeString(this.longer);
        dest.writeString(this.path);
        dest.writeString(this.source);
        dest.writeString(this.summary);
        dest.writeInt(this.playtimes);
        dest.writeString(this.videoName);
        dest.writeString(this.unit);
        dest.writeString(this.videodxid);
    }

    public MicroVideoInfo() {
    }
}
