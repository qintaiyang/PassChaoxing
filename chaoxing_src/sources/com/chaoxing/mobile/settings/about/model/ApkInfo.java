package com.chaoxing.mobile.settings.about.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ApkInfo implements Parcelable {
    public static final Parcelable.Creator<ApkInfo> CREATOR = new C21972a();
    private String apkId;
    private String certificate;
    private String certificateExpireTime;
    private String certificateMd5;
    private String certificateUrl;
    private String certificateVersion;
    private long downNum;
    private String downloadurl;
    private int isForcedTooltip;
    private int isForcedUpdate;
    private String message;
    private String name;
    private int needTooltip;
    private String showedversion;
    private String tooltipUrl;
    private String type;
    private String version;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.about.model.ApkInfo$a */
    public class C21972a implements Parcelable.Creator<ApkInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ApkInfo createFromParcel(Parcel in2) {
            return new ApkInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ApkInfo[] newArray(int size) {
            return new ApkInfo[size];
        }
    }

    public ApkInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ApkInfo(Parcel in2) {
        this.showedversion = in2.readString();
        this.certificateVersion = in2.readString();
        this.certificate = in2.readString();
        this.downloadurl = in2.readString();
        this.tooltipUrl = in2.readString();
        this.isForcedUpdate = in2.readInt();
        this.certificateUrl = in2.readString();
        this.message = in2.readString();
        this.type = in2.readString();
        this.version = in2.readString();
        this.isForcedTooltip = in2.readInt();
        this.certificateMd5 = in2.readString();
        this.needTooltip = in2.readInt();
        this.name = in2.readString();
        this.certificateExpireTime = in2.readString();
        this.apkId = in2.readString();
        this.downNum = in2.readLong();
    }

    public String getApkId() {
        return this.apkId;
    }

    public String getCertificate() {
        return this.certificate;
    }

    public String getCertificateExpireTime() {
        return this.certificateExpireTime;
    }

    public String getCertificateMd5() {
        return this.certificateMd5;
    }

    public String getCertificateUrl() {
        return this.certificateUrl;
    }

    public String getCertificateVersion() {
        return this.certificateVersion;
    }

    public long getDownNum() {
        return this.downNum;
    }

    public String getDownloadurl() {
        return this.downloadurl;
    }

    public int getIsForcedTooltip() {
        return this.isForcedTooltip;
    }

    public int getIsForcedUpdate() {
        return this.isForcedUpdate;
    }

    public String getMessage() {
        return this.message;
    }

    public String getName() {
        return this.name;
    }

    public int getNeedTooltip() {
        return this.needTooltip;
    }

    public String getShowedversion() {
        return this.showedversion;
    }

    public String getTooltipUrl() {
        return this.tooltipUrl;
    }

    public String getType() {
        return this.type;
    }

    public String getVersion() {
        return this.version;
    }

    public void setApkId(String apkId) {
        this.apkId = apkId;
    }

    public void setCertificate(String certificate) {
        this.certificate = certificate;
    }

    public void setCertificateExpireTime(String certificateExpireTime) {
        this.certificateExpireTime = certificateExpireTime;
    }

    public void setCertificateMd5(String certificateMd5) {
        this.certificateMd5 = certificateMd5;
    }

    public void setCertificateUrl(String certificateUrl) {
        this.certificateUrl = certificateUrl;
    }

    public void setCertificateVersion(String certificateVersion) {
        this.certificateVersion = certificateVersion;
    }

    public void setDownNum(long downNum) {
        this.downNum = downNum;
    }

    public void setDownloadurl(String downloadurl) {
        this.downloadurl = downloadurl;
    }

    public void setIsForcedTooltip(int isForcedTooltip) {
        this.isForcedTooltip = isForcedTooltip;
    }

    public void setIsForcedUpdate(int isForcedUpdate) {
        this.isForcedUpdate = isForcedUpdate;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNeedTooltip(int needTooltip) {
        this.needTooltip = needTooltip;
    }

    public void setShowedversion(String showedversion) {
        this.showedversion = showedversion;
    }

    public void setTooltipUrl(String tooltipUrl) {
        this.tooltipUrl = tooltipUrl;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.showedversion);
        dest.writeString(this.certificateVersion);
        dest.writeString(this.certificate);
        dest.writeString(this.downloadurl);
        dest.writeString(this.tooltipUrl);
        dest.writeInt(this.isForcedUpdate);
        dest.writeString(this.certificateUrl);
        dest.writeString(this.message);
        dest.writeString(this.type);
        dest.writeString(this.version);
        dest.writeInt(this.isForcedTooltip);
        dest.writeString(this.certificateMd5);
        dest.writeInt(this.needTooltip);
        dest.writeString(this.name);
        dest.writeString(this.certificateExpireTime);
        dest.writeString(this.apkId);
        dest.writeLong(this.downNum);
    }
}
