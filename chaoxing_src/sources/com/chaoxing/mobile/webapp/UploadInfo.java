package com.chaoxing.mobile.webapp;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UploadInfo implements Parcelable {
    public static final Parcelable.Creator<UploadInfo> CREATOR = new C22873a();
    private String acceptType;
    private String fileName;
    private String headJson;
    private String textJsonFiled;
    private String url;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.UploadInfo$a */
    public class C22873a implements Parcelable.Creator<UploadInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UploadInfo createFromParcel(Parcel source) {
            return new UploadInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UploadInfo[] newArray(int size) {
            return new UploadInfo[size];
        }
    }

    public UploadInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UploadInfo(Parcel in2) {
        this.url = in2.readString();
        this.acceptType = in2.readString();
        this.textJsonFiled = in2.readString();
        this.fileName = in2.readString();
        this.headJson = in2.readString();
        this.uuid = in2.readString();
    }

    public String getAcceptType() {
        return this.acceptType;
    }

    public String getFileName() {
        return this.fileName;
    }

    public String getHeadJson() {
        return this.headJson;
    }

    public String getTextJsonFiled() {
        return this.textJsonFiled;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setAcceptType(String acceptType) {
        this.acceptType = acceptType;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public void setHeadJson(String headJson) {
        this.headJson = headJson;
    }

    public void setTextJsonFiled(String textJsonFiled) {
        this.textJsonFiled = textJsonFiled;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.url);
        dest.writeString(this.acceptType);
        dest.writeString(this.textJsonFiled);
        dest.writeString(this.fileName);
        dest.writeString(this.headJson);
        dest.writeString(this.uuid);
    }
}
