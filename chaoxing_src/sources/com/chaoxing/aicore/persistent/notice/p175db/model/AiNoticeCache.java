package com.chaoxing.aicore.persistent.notice.p175db.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.Entity;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.chaoxing.aicore.persistent.notice.p175db.AiNoticeCacheDatabase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(primaryKeys = {MapBundleKey.MapObjKey.OBJ_PUID, "key"}, tableName = AiNoticeCacheDatabase.f15390a)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiNoticeCache implements Parcelable {
    public static final Parcelable.Creator<AiNoticeCache> CREATOR = new C5310a();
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
    public class C5310a implements Parcelable.Creator<AiNoticeCache> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiNoticeCache createFromParcel(Parcel in) {
            return new AiNoticeCache(in);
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

    public AiNoticeCache(Parcel in) {
        this.puid = "";
        this.noticeId = 0L;
        this.key = "";
        this.readCount = -1;
        this.pushMessage = 0;
        this.readStatus = 0;
        this.puid = in.readString();
        this.sourceType = in.readInt();
        this.noticeId = in.readLong();
        this.attachmentJson = in.readString();
        this.courseName = in.readString();
        this.courseType = in.readString();
        this.title = in.readString();
        this.startTime = in.readLong();
        this.endTime = in.readLong();
        this.courseId = in.readString();
        this.key = in.readString();
        this.readCount = in.readInt();
        this.readStatus = in.readInt();
        this.pushMessage = in.readInt();
    }
}
