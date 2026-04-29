package com.chaoxing.aicore.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAgentFile implements Parcelable {
    public static final Parcelable.Creator<AiAgentFile> CREATOR = new C5712a();
    private transient Object extra;
    private String extraJson;
    private String fileId;
    private long length;
    private String length_str;
    private String localUri;
    private String mimeType;
    private String name;
    private String picUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.data.AiAgentFile$a */
    public class C5712a implements Parcelable.Creator<AiAgentFile> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiAgentFile createFromParcel(Parcel in2) {
            return new AiAgentFile(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiAgentFile[] newArray(int size) {
            return new AiAgentFile[size];
        }
    }

    public AiAgentFile() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiAgentFile(Parcel in2) {
        this.name = in2.readString();
        this.mimeType = in2.readString();
        this.length = in2.readLong();
        this.length_str = in2.readString();
        this.localUri = in2.readString();
        this.fileId = in2.readString();
        this.picUrl = in2.readString();
        this.extraJson = in2.readString();
    }

    public Object getExtra() {
        return this.extra;
    }

    public String getExtraJson() {
        return this.extraJson;
    }

    public String getFileId() {
        return this.fileId;
    }

    public long getLength() {
        return this.length;
    }

    public String getLength_str() {
        return this.length_str;
    }

    public String getLocalUri() {
        return this.localUri;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public String getName() {
        return this.name;
    }

    public String getPicUrl() {
        return this.picUrl;
    }

    public void setExtra(Object extra) {
        this.extra = extra;
    }

    public void setExtraJson(String extraJson) {
        this.extraJson = extraJson;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public void setLength(long length) {
        this.length = length;
    }

    public void setLength_str(String length_str) {
        this.length_str = length_str;
    }

    public void setLocalUri(String localUri) {
        this.localUri = localUri;
    }

    public void setMimeType(String mimeType) {
        this.mimeType = mimeType;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPicUrl(String picUrl) {
        this.picUrl = picUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.name);
        dest.writeString(this.mimeType);
        dest.writeLong(this.length);
        dest.writeString(this.length_str);
        dest.writeString(this.localUri);
        dest.writeString(this.fileId);
        dest.writeString(this.picUrl);
        dest.writeString(this.extraJson);
    }
}
