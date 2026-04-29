package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudParams implements Parcelable {
    public static final Parcelable.Creator<CloudParams> CREATOR = new C10317a();
    private Object analysisObject;
    private int canStartClass;
    private CloudDiskFile1 cloudDiskFile;
    private int cloudType;
    private String fid;
    private CloudDiskFile1 folder;
    private int folderEnable;
    private int forbidDownload;
    private int from;
    private int isMirror;
    private String mirrorConfig;
    private Map<String, String> requestParams;
    private String title;
    private int titleClickAble;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.CloudParams$a */
    public class C10317a implements Parcelable.Creator<CloudParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudParams createFromParcel(Parcel source) {
            return new CloudParams(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudParams[] newArray(int size) {
            return new CloudParams[size];
        }
    }

    public CloudParams() {
        this.requestParams = new HashMap();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Object getAnalysisObject() {
        return this.analysisObject;
    }

    public int getCanStartClass() {
        return this.canStartClass;
    }

    public CloudDiskFile1 getCloudDiskFile() {
        return this.cloudDiskFile;
    }

    public int getCloudType() {
        return this.cloudType;
    }

    public String getFid() {
        return this.fid;
    }

    public CloudDiskFile1 getFolder() {
        return this.folder;
    }

    public int getFolderEnable() {
        return this.folderEnable;
    }

    public int getForbidDownload() {
        return this.forbidDownload;
    }

    public int getFrom() {
        return this.from;
    }

    public int getIsMirror() {
        return this.isMirror;
    }

    public String getMirrorConfig() {
        return this.mirrorConfig;
    }

    public Map<String, String> getRequestParams() {
        return this.requestParams;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTitleClickAble() {
        return this.titleClickAble;
    }

    public void setAnalysisObject(Object analysisObject) {
        this.analysisObject = analysisObject;
    }

    public void setCanStartClass(int canStartClass) {
        this.canStartClass = canStartClass;
    }

    public void setCloudDiskFile(CloudDiskFile1 cloudDiskFile) {
        this.cloudDiskFile = cloudDiskFile;
    }

    public void setCloudType(int cloudType) {
        this.cloudType = cloudType;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setFolder(CloudDiskFile1 folder) {
        this.folder = folder;
    }

    public void setFolderEnable(int folderEnable) {
        this.folderEnable = folderEnable;
    }

    public void setForbidDownload(int forbidDownload) {
        this.forbidDownload = forbidDownload;
    }

    public void setFrom(int from) {
        this.from = from;
    }

    public void setIsMirror(int isMirror) {
        this.isMirror = isMirror;
    }

    public void setMirrorConfig(String mirrorConfig) {
        this.mirrorConfig = mirrorConfig;
    }

    public void setRequestParams(Map<String, String> requestParams) {
        this.requestParams = requestParams;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTitleClickAble(int titleClickAble) {
        this.titleClickAble = titleClickAble;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.folderEnable);
        dest.writeInt(this.titleClickAble);
        dest.writeInt(this.cloudType);
        dest.writeParcelable(this.folder, flags);
        dest.writeParcelable(this.cloudDiskFile, flags);
        dest.writeInt(this.forbidDownload);
        dest.writeInt(this.canStartClass);
        dest.writeInt(this.from);
        dest.writeString(this.fid);
        dest.writeInt(this.requestParams.size());
        for (Map.Entry<String, String> entry : this.requestParams.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        Object obj = this.analysisObject;
        Parcelable parcelable = null;
        if (obj != null) {
            try {
                parcelable = (Parcelable) obj;
            } catch (ClassCastException unused) {
            }
        }
        if (parcelable != null) {
            dest.writeByte((byte) 1);
            dest.writeParcelable(parcelable, flags);
        } else {
            dest.writeByte((byte) 0);
        }
        dest.writeInt(this.isMirror);
        dest.writeString(this.mirrorConfig);
    }

    public CloudParams(Parcel in2) {
        this.requestParams = new HashMap();
        this.folderEnable = in2.readInt();
        this.titleClickAble = in2.readInt();
        this.cloudType = in2.readInt();
        this.folder = (CloudDiskFile1) in2.readParcelable(CloudDiskFile1.class.getClassLoader());
        this.cloudDiskFile = (CloudDiskFile1) in2.readParcelable(CloudDiskFile1.class.getClassLoader());
        this.forbidDownload = in2.readInt();
        this.canStartClass = in2.readInt();
        this.from = in2.readInt();
        this.fid = in2.readString();
        int i11 = in2.readInt();
        this.requestParams = new HashMap(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            this.requestParams.put(in2.readString(), in2.readString());
        }
        if (in2.readByte() == 1) {
            this.analysisObject = in2.readParcelable(getClass().getClassLoader());
        }
        this.title = in2.readString();
        this.isMirror = in2.readInt();
        this.mirrorConfig = in2.readString();
    }
}
