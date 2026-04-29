package com.chaoxing.mobile.clouddisk.upload;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudUploadConfig implements Parcelable {
    public static final Parcelable.Creator<CloudUploadConfig> CREATOR = new C10805a();
    private long connectTimeOut;
    private Map<String, String> params;
    private long readTimeOut;
    private Map<String, String> uploadConfigs;
    private long writeTimeOut;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.CloudUploadConfig$a */
    public class C10805a implements Parcelable.Creator<CloudUploadConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudUploadConfig createFromParcel(Parcel source) {
            return new CloudUploadConfig(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudUploadConfig[] newArray(int size) {
            return new CloudUploadConfig[size];
        }
    }

    public CloudUploadConfig() {
        this.params = new HashMap();
        this.uploadConfigs = new HashMap();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getConnectTimeOut() {
        return this.connectTimeOut;
    }

    public Map<String, String> getParams() {
        return this.params;
    }

    public long getReadTimeOut() {
        return this.readTimeOut;
    }

    public Map<String, String> getUploadConfigs() {
        return this.uploadConfigs;
    }

    public long getWriteTimeOut() {
        return this.writeTimeOut;
    }

    public void putRequestParams(String key, String value) {
        this.params.put(key, value);
    }

    public void setConnectTimeOut(long connectTimeOut) {
        this.connectTimeOut = connectTimeOut;
    }

    public void setReadTimeOut(long readTimeOut) {
        this.readTimeOut = readTimeOut;
    }

    public void setUploadConfigs(Map<String, String> uploadConfigs) {
        this.uploadConfigs = uploadConfigs;
    }

    public void setWriteTimeOut(long writeTimeOut) {
        this.writeTimeOut = writeTimeOut;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.params.size());
        for (Map.Entry<String, String> entry : this.params.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        for (Map.Entry<String, String> entry2 : this.uploadConfigs.entrySet()) {
            dest.writeString(entry2.getKey());
            dest.writeString(entry2.getValue());
        }
        dest.writeLong(this.connectTimeOut);
        dest.writeLong(this.readTimeOut);
        dest.writeLong(this.writeTimeOut);
    }

    public CloudUploadConfig(Parcel in2) {
        this.params = new HashMap();
        this.uploadConfigs = new HashMap();
        int i11 = in2.readInt();
        this.params = new HashMap(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            this.params.put(in2.readString(), in2.readString());
        }
        this.uploadConfigs = new HashMap(i11);
        for (int i13 = 0; i13 < i11; i13++) {
            this.uploadConfigs.put(in2.readString(), in2.readString());
        }
        this.connectTimeOut = in2.readLong();
        this.readTimeOut = in2.readLong();
        this.writeTimeOut = in2.readLong();
    }
}
