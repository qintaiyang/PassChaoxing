package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttVoice implements Parcelable {
    public static final Parcelable.Creator<AttVoice> CREATOR = new C8332a();
    private long createTime;
    private String fid;
    private long fileLength;
    private String fileTitle;
    private int forbidDownload;
    private String infoJsonStr;
    private int isMirror;
    private String local_path;
    private String mirrorConfig;
    private String objectId;
    private String objectId2;
    private transient String sourceId;
    private int status;
    private int titleEdited;
    private String type;
    private String url;
    private long voiceLength;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttVoice$a */
    public class C8332a implements Parcelable.Creator<AttVoice> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttVoice createFromParcel(Parcel parcel) {
            return new AttVoice(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttVoice[] newArray(int i11) {
            return new AttVoice[i11];
        }
    }

    public AttVoice() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttVoice(Parcel parcel) {
        this.fileTitle = parcel.readString();
        this.url = parcel.readString();
        this.voiceLength = parcel.readLong();
        this.fileLength = parcel.readLong();
        this.createTime = parcel.readLong();
        this.objectId = parcel.readString();
        this.objectId2 = parcel.readString();
        this.infoJsonStr = parcel.readString();
        this.type = parcel.readString();
        this.local_path = parcel.readString();
        this.titleEdited = parcel.readInt();
        this.status = parcel.readInt();
        this.fid = parcel.readString();
        this.isMirror = parcel.readInt();
        this.mirrorConfig = parcel.readString();
        this.forbidDownload = parcel.readInt();
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getFid() {
        return this.fid;
    }

    public long getFileLength() {
        return this.fileLength;
    }

    public String getFileTitle() {
        return this.fileTitle;
    }

    public int getForbidDownload() {
        return this.forbidDownload;
    }

    public String getInfoJsonStr() {
        return this.infoJsonStr;
    }

    public int getIsMirror() {
        return this.isMirror;
    }

    public String getLocal_Path() {
        return this.local_path;
    }

    public String getMirrorConfig() {
        return this.mirrorConfig;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public String getObjectId2() {
        return this.objectId2;
    }

    public String getSourceId() {
        return this.sourceId;
    }

    public int getStatus() {
        return this.status;
    }

    public int getTitleEdited() {
        return this.titleEdited;
    }

    public String getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public long getVoiceLength() {
        return this.voiceLength;
    }

    public void setCreateTime(long j11) {
        this.createTime = j11;
    }

    public void setFid(String str) {
        this.fid = str;
    }

    public void setFileLength(long j11) {
        this.fileLength = j11;
    }

    public void setFileTitle(String str) {
        this.fileTitle = str;
    }

    public void setForbidDownload(int i11) {
        this.forbidDownload = i11;
    }

    public void setInfoJsonStr(String str) {
        this.infoJsonStr = str;
    }

    public void setIsMirror(int i11) {
        this.isMirror = i11;
    }

    public void setLocal_Path(String str) {
        if (Objects.equals(str, "")) {
            this.local_path = null;
        } else {
            this.local_path = str;
        }
    }

    public void setMirrorConfig(String str) {
        this.mirrorConfig = str;
    }

    public void setObjectId(String str) {
        this.objectId = str;
    }

    public void setObjectId2(String str) {
        this.objectId2 = str;
    }

    public void setSourceId(String str) {
        this.sourceId = str;
    }

    public void setStatus(int i11) {
        this.status = i11;
    }

    public void setTitleEdited(int i11) {
        this.titleEdited = i11;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setVoiceLength(long j11) {
        this.voiceLength = j11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.fileTitle);
        parcel.writeString(this.url);
        parcel.writeLong(this.voiceLength);
        parcel.writeLong(this.fileLength);
        parcel.writeLong(this.createTime);
        parcel.writeString(this.objectId);
        parcel.writeString(this.objectId2);
        parcel.writeString(this.infoJsonStr);
        parcel.writeString(this.type);
        parcel.writeString(this.local_path);
        parcel.writeInt(this.titleEdited);
        parcel.writeInt(this.status);
        parcel.writeString(this.fid);
        parcel.writeInt(this.isMirror);
        parcel.writeString(this.mirrorConfig);
        parcel.writeInt(this.forbidDownload);
    }

    public String getLocal_path() {
        return getLocal_Path();
    }

    public void setLocal_path(String str) {
        setLocal_Path(str);
    }
}
