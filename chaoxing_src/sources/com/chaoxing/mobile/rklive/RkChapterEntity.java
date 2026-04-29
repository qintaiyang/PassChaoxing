package com.chaoxing.mobile.rklive;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RkChapterEntity implements Parcelable {
    public static final int CANCEL_DOWNLOAD = 0;
    public static final Parcelable.Creator<RkChapterEntity> CREATOR = new C21625a();
    public static final int DOWNLOAD_STATUS_NOT_SET = -1;
    public static final int START_DOWNLOAD = 1;
    public static final int UN_ZIP = 0;
    public static final int UN_ZIPPED = 1;
    private int chapterIndex;
    private String chapterName;
    private String classify;
    private int courseId;
    private String courseName;
    private long currentSize;
    private int downloadStatus;
    private String downloadUrl;
    private String expiryTime;
    private String filePath;

    /* renamed from: id */
    private int f79835id;
    private boolean isEnable;
    private boolean isSelected;
    private int isStartDownload;
    private String liveId;
    private String puid;
    private String recordId;
    private String roomId;
    private String share;
    private String subRoomId;
    private String teacher;
    private String timeStamp;
    private long totalSize;
    private int unzipStatus;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkChapterEntity$a */
    public class C21625a implements Parcelable.Creator<RkChapterEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RkChapterEntity createFromParcel(Parcel in2) {
            return new RkChapterEntity(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RkChapterEntity[] newArray(int size) {
            return new RkChapterEntity[size];
        }
    }

    public RkChapterEntity() {
        this.downloadStatus = -1;
        this.isStartDownload = 1;
        this.isEnable = true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 != null && getClass() == o11.getClass()) {
            RkChapterEntity rkChapterEntity = (RkChapterEntity) o11;
            if (this.f79835id == rkChapterEntity.f79835id && this.courseId == rkChapterEntity.courseId && this.puid.equals(rkChapterEntity.puid)) {
                return true;
            }
        }
        return false;
    }

    public int getChapterIndex() {
        return this.chapterIndex;
    }

    public String getChapterName() {
        return this.chapterName;
    }

    public String getClassify() {
        return this.classify;
    }

    public int getCourseId() {
        return this.courseId;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public long getCurrentSize() {
        return this.currentSize;
    }

    public int getDownloadStatus() {
        return this.downloadStatus;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public String getExpiryTime() {
        return this.expiryTime;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public int getId() {
        return this.f79835id;
    }

    public String getLiveId() {
        return this.liveId;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getRecordId() {
        return this.recordId;
    }

    public String getRoomId() {
        return this.roomId;
    }

    public String getShare() {
        return this.share;
    }

    public String getSubRoomId() {
        return this.subRoomId;
    }

    public String getTag() {
        return this.courseId + "_" + this.f79835id;
    }

    public String getTeacher() {
        return this.teacher;
    }

    public String getTimeStamp() {
        return this.timeStamp;
    }

    public long getTotalSize() {
        return this.totalSize;
    }

    public int getUnzipStatus() {
        return this.unzipStatus;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f79835id), Integer.valueOf(this.courseId), this.puid);
    }

    public boolean isEnable() {
        return this.isEnable;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public int isStartDownload() {
        return this.isStartDownload;
    }

    public void setChapterIndex(int chapterIndex) {
        this.chapterIndex = chapterIndex;
    }

    public void setChapterName(String chapterName) {
        this.chapterName = chapterName;
    }

    public void setClassify(String classify) {
        this.classify = classify;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCurrentSize(long currentSize) {
        this.currentSize = currentSize;
    }

    public void setDownloadStatus(int downloadStatus) {
        this.downloadStatus = downloadStatus;
    }

    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }

    public void setEnable(boolean enable) {
        this.isEnable = enable;
    }

    public void setExpiryTime(String expiryTime) {
        this.expiryTime = expiryTime;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public void setId(int id2) {
        this.f79835id = id2;
    }

    public void setLiveId(String liveId) {
        this.liveId = liveId;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public void setSelected(boolean selected) {
        this.isSelected = selected;
    }

    public void setShare(String share) {
        this.share = share;
    }

    public void setStartDownload(int isStartDownload) {
        this.isStartDownload = isStartDownload;
    }

    public void setSubRoomId(String subRoomId) {
        this.subRoomId = subRoomId;
    }

    public void setTeacher(String teacher) {
        this.teacher = teacher;
    }

    public void setTimeStamp(String timeStamp) {
        this.timeStamp = timeStamp;
    }

    public void setTotalSize(long totalSize) {
        this.totalSize = totalSize;
    }

    public void setUnzipStatus(int unzipStatus) {
        this.unzipStatus = unzipStatus;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f79835id);
        parcel.writeInt(this.chapterIndex);
        parcel.writeInt(this.courseId);
        parcel.writeString(this.liveId);
        parcel.writeString(this.recordId);
        parcel.writeString(this.roomId);
        parcel.writeString(this.chapterName);
        parcel.writeString(this.teacher);
        parcel.writeString(this.classify);
        parcel.writeString(this.timeStamp);
        parcel.writeByte(this.isSelected ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.downloadStatus);
        parcel.writeLong(this.currentSize);
        parcel.writeLong(this.totalSize);
        parcel.writeString(this.filePath);
        parcel.writeInt(this.isStartDownload);
        parcel.writeString(this.courseName);
        parcel.writeString(this.share);
        parcel.writeString(this.expiryTime);
        parcel.writeString(this.downloadUrl);
        parcel.writeString(this.puid);
        parcel.writeString(this.subRoomId);
        parcel.writeInt(this.unzipStatus);
        parcel.writeByte(this.isEnable ? (byte) 1 : (byte) 0);
    }

    public RkChapterEntity(Parcel in2) {
        this.downloadStatus = -1;
        this.isStartDownload = 1;
        this.isEnable = true;
        this.f79835id = in2.readInt();
        this.chapterIndex = in2.readInt();
        this.courseId = in2.readInt();
        this.liveId = in2.readString();
        this.recordId = in2.readString();
        this.roomId = in2.readString();
        this.chapterName = in2.readString();
        this.teacher = in2.readString();
        this.classify = in2.readString();
        this.timeStamp = in2.readString();
        this.isSelected = in2.readByte() != 0;
        this.downloadStatus = in2.readInt();
        this.currentSize = in2.readLong();
        this.totalSize = in2.readLong();
        this.filePath = in2.readString();
        this.isStartDownload = in2.readInt();
        this.courseName = in2.readString();
        this.share = in2.readString();
        this.expiryTime = in2.readString();
        this.downloadUrl = in2.readString();
        this.puid = in2.readString();
        this.subRoomId = in2.readString();
        this.unzipStatus = in2.readInt();
        this.isEnable = in2.readByte() != 0;
    }
}
