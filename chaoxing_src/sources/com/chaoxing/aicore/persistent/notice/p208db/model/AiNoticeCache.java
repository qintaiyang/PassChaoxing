package com.chaoxing.aicore.persistent.notice.p208db.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.Entity;
import com.chaoxing.aicore.persistent.notice.p208db.AiNoticeCacheDatabase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(primaryKeys = {"puid", "key"}, tableName = AiNoticeCacheDatabase.f17117a)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiNoticeCache implements Parcelable {
    public static final Parcelable.Creator<AiNoticeCache> CREATOR = new C5836a();
    private String attachmentJson;
    private String courseId;
    private String courseName;
    private String courseType;
    private long endTime;

    @NonNull
    private String key;
    private long noticeId;

    @NonNull
    private String puid;
    private int pushMessage;
    private int readCount;
    private int readStatus;
    private int sourceType;
    private long startTime;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.notice.db.model.AiNoticeCache$a */
    public class C5836a implements Parcelable.Creator<AiNoticeCache> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiNoticeCache createFromParcel(Parcel in2) {
            return new AiNoticeCache(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiNoticeCache[] newArray(int size) {
            return new AiNoticeCache[size];
        }
    }

    public AiNoticeCache() {
        this.puid = "";
        this.noticeId = 0L;
        this.key = "";
        this.readCount = -1;
        this.pushMessage = 0;
        this.readStatus = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAttachmentJson() {
        return this.attachmentJson;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public String getCourseType() {
        return this.courseType;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public String getKey() {
        return this.key;
    }

    public long getNoticeId() {
        return this.noticeId;
    }

    public String getPuid() {
        return this.puid;
    }

    public int getPushMessage() {
        return this.pushMessage;
    }

    public int getReadCount() {
        return this.readCount;
    }

    public int getReadStatus() {
        return this.readStatus;
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAttachmentJson(String attachmentJson) {
        this.attachmentJson = attachmentJson;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCourseType(String courseType) {
        this.courseType = courseType;
    }

    public void setEndTime(long endTime) {
        this.endTime = endTime;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public void setNoticeId(long noticeId) {
        this.noticeId = noticeId;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setPushMessage(int pushMessage) {
        this.pushMessage = pushMessage;
    }

    public void setReadCount(int readCount) {
        this.readCount = readCount;
    }

    public void setReadStatus(int readStatus) {
        this.readStatus = readStatus;
    }

    public void setSourceType(int sourceType) {
        this.sourceType = sourceType;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.puid);
        dest.writeInt(this.sourceType);
        dest.writeLong(this.noticeId);
        dest.writeString(this.attachmentJson);
        dest.writeString(this.courseName);
        dest.writeString(this.courseType);
        dest.writeString(this.title);
        dest.writeLong(this.startTime);
        dest.writeLong(this.endTime);
        dest.writeString(this.courseId);
        dest.writeString(this.key);
        dest.writeInt(this.readCount);
        dest.writeInt(this.readStatus);
        dest.writeInt(this.pushMessage);
    }

    public AiNoticeCache(Parcel in2) {
        this.puid = "";
        this.noticeId = 0L;
        this.key = "";
        this.readCount = -1;
        this.pushMessage = 0;
        this.readStatus = 0;
        this.puid = in2.readString();
        this.sourceType = in2.readInt();
        this.noticeId = in2.readLong();
        this.attachmentJson = in2.readString();
        this.courseName = in2.readString();
        this.courseType = in2.readString();
        this.title = in2.readString();
        this.startTime = in2.readLong();
        this.endTime = in2.readLong();
        this.courseId = in2.readString();
        this.key = in2.readString();
        this.readCount = in2.readInt();
        this.readStatus = in2.readInt();
        this.pushMessage = in2.readInt();
    }
}
