package com.chaoxing.mobile.clouddisk;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudObject implements Parcelable {
    public static final Parcelable.Creator<CloudObject> CREATOR = new C10279a();
    private List<String> cdn;
    private String crc;
    private String download;
    private String filename;
    private String http;
    private String httphd;
    private String httpmd;
    private long length;
    private String objectid;
    private int pagenum;
    private String pdf;
    private String preview;
    private String screenshot;
    private String size;
    private String status;
    private String swf;
    private String thumb;
    private String thumbnails;
    private String type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.CloudObject$a */
    public class C10279a implements Parcelable.Creator<CloudObject> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudObject createFromParcel(Parcel source) {
            return new CloudObject(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudObject[] newArray(int size) {
            return new CloudObject[size];
        }
    }

    public CloudObject() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CloudObject(Parcel in2) {
        this.crc = in2.readString();
        this.download = in2.readString();
        this.filename = in2.readString();
        this.http = in2.readString();
        this.length = in2.readLong();
        this.objectid = in2.readString();
        this.pagenum = in2.readInt();
        this.pdf = in2.readString();
        this.status = in2.readString();
        this.swf = in2.readString();
        this.thumb = in2.readString();
        this.cdn = in2.createStringArrayList();
        this.httpmd = in2.readString();
        this.httphd = in2.readString();
        this.thumbnails = in2.readString();
        this.screenshot = in2.readString();
        this.size = in2.readString();
        this.type = in2.readString();
        this.preview = in2.readString();
    }

    public List<String> getCdn() {
        return this.cdn;
    }

    public String getCrc() {
        return this.crc;
    }

    public String getDownload() {
        return this.download;
    }

    public String getFilename() {
        return this.filename;
    }

    public String getHttp() {
        return this.http;
    }

    public String getHttphd() {
        return this.httphd;
    }

    public String getHttpmd() {
        return this.httpmd;
    }

    public long getLength() {
        return this.length;
    }

    public String getObjectid() {
        return this.objectid;
    }

    public int getPagenum() {
        return this.pagenum;
    }

    public String getPdf() {
        return this.pdf;
    }

    public String getPreview() {
        return this.preview;
    }

    public String getScreenshot() {
        return this.screenshot;
    }

    public String getSize() {
        return this.size;
    }

    public String getStatus() {
        return this.status;
    }

    public String getSwf() {
        return this.swf;
    }

    public String getThumb() {
        return this.thumb;
    }

    public String getThumbnails() {
        return this.thumbnails;
    }

    public String getType() {
        return this.type;
    }

    public void setCdn(List<String> cdn) {
        this.cdn = cdn;
    }

    public void setCrc(String crc) {
        this.crc = crc;
    }

    public void setDownload(String download) {
        this.download = download;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public void setHttp(String http) {
        this.http = http;
    }

    public void setHttphd(String httphd) {
        this.httphd = httphd;
    }

    public void setHttpmd(String httpmd) {
        this.httpmd = httpmd;
    }

    public void setLength(long length) {
        this.length = length;
    }

    public void setObjectid(String objectid) {
        this.objectid = objectid;
    }

    public void setPagenum(int pagenum) {
        this.pagenum = pagenum;
    }

    public void setPdf(String pdf) {
        this.pdf = pdf;
    }

    public void setPreview(String preview) {
        this.preview = preview;
    }

    public void setScreenshot(String screenshot) {
        this.screenshot = screenshot;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setSwf(String swf) {
        this.swf = swf;
    }

    public void setThumb(String thumb) {
        this.thumb = thumb;
    }

    public void setThumbnails(String thumbnails) {
        this.thumbnails = thumbnails;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.crc);
        dest.writeString(this.download);
        dest.writeString(this.filename);
        dest.writeString(this.http);
        dest.writeLong(this.length);
        dest.writeString(this.objectid);
        dest.writeInt(this.pagenum);
        dest.writeString(this.pdf);
        dest.writeString(this.status);
        dest.writeString(this.swf);
        dest.writeString(this.thumb);
        dest.writeStringList(this.cdn);
        dest.writeString(this.httpmd);
        dest.writeString(this.httphd);
        dest.writeString(this.thumbnails);
        dest.writeString(this.screenshot);
        dest.writeString(this.size);
        dest.writeString(this.type);
        dest.writeString(this.preview);
    }
}
