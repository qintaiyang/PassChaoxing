package com.chaoxing.aicore.persistent.message.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PPTData implements Parcelable {
    public static final Parcelable.Creator<PPTData> CREATOR = new C5787a();
    private String coverUrl;
    private int createState;
    private String downloadUrl;
    private String exportTaskKey;

    /* renamed from: id */
    private String f17040id;
    private String name;
    private String pptId;
    private String sceneId;
    private String simpleName;
    private long size;
    private int structState;
    private String structure;
    private long taskKeyTime;
    private String templateId;
    private String templateImg;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.message.bean.PPTData$a */
    public class C5787a implements Parcelable.Creator<PPTData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PPTData createFromParcel(Parcel in2) {
            return new PPTData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PPTData[] newArray(int size) {
            return new PPTData[size];
        }
    }

    public PPTData() {
        this.structure = "";
        this.createState = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public int getCreateState() {
        return this.createState;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public String getExportTaskKey() {
        return this.exportTaskKey;
    }

    public String getId() {
        return this.f17040id;
    }

    public String getName() {
        return this.name;
    }

    public String getPptId() {
        return this.pptId;
    }

    public String getSceneId() {
        return this.sceneId;
    }

    public String getSimpleName() {
        return this.simpleName;
    }

    public long getSize() {
        return this.size;
    }

    public int getStructState() {
        return this.structState;
    }

    public String getStructure() {
        return this.structure;
    }

    public long getTaskKeyTime() {
        return this.taskKeyTime;
    }

    public String getTemplateId() {
        return this.templateId;
    }

    public String getTemplateImg() {
        return this.templateImg;
    }

    public void setCoverUrl(String coverUrl) {
        this.coverUrl = coverUrl;
    }

    public void setCreateState(int createState) {
        this.createState = createState;
    }

    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }

    public void setExportTaskKey(String exportTaskKey) {
        this.exportTaskKey = exportTaskKey;
    }

    public void setId(String id2) {
        this.f17040id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPptId(String pptId) {
        this.pptId = pptId;
    }

    public void setSceneId(String sceneId) {
        this.sceneId = sceneId;
    }

    public void setSimpleName(String simpleName) {
        this.simpleName = simpleName;
    }

    public void setSize(long size) {
        this.size = size;
    }

    public void setStructState(int structState) {
        this.structState = structState;
    }

    public void setStructure(String structure) {
        this.structure = structure;
    }

    public void setTaskKeyTime(long taskKeyTime) {
        this.taskKeyTime = taskKeyTime;
    }

    public void setTemplateId(String templateId) {
        this.templateId = templateId;
    }

    public void setTemplateImg(String templateImg) {
        this.templateImg = templateImg;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.f17040id);
        dest.writeString(this.sceneId);
        dest.writeString(this.templateId);
        dest.writeString(this.templateImg);
        dest.writeString(this.pptId);
        dest.writeString(this.exportTaskKey);
        dest.writeLong(this.taskKeyTime);
        dest.writeString(this.name);
        dest.writeString(this.simpleName);
        dest.writeString(this.coverUrl);
        dest.writeString(this.structure);
        dest.writeString(this.downloadUrl);
        dest.writeLong(this.size);
        dest.writeInt(this.structState);
        dest.writeInt(this.createState);
    }

    public PPTData(Parcel in2) {
        this.structure = "";
        this.createState = -1;
        this.f17040id = in2.readString();
        this.sceneId = in2.readString();
        this.templateId = in2.readString();
        this.templateImg = in2.readString();
        this.pptId = in2.readString();
        this.exportTaskKey = in2.readString();
        this.taskKeyTime = in2.readLong();
        this.name = in2.readString();
        this.simpleName = in2.readString();
        this.coverUrl = in2.readString();
        this.structure = in2.readString();
        this.downloadUrl = in2.readString();
        this.size = in2.readLong();
        this.structState = in2.readInt();
        this.createState = in2.readInt();
    }
}
