package com.chaoxing.mobile.bookmark;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Bookmark implements Parcelable, Comparable<Bookmark> {
    public static final Parcelable.Creator<Bookmark> CREATOR = new C8511a();
    private String attach;
    private String author;
    private String chapterId;
    private String chapterName;
    private String chapterUrl;
    private String content;
    private String courseId;
    private String courseName;
    private String cover;

    /* renamed from: id */
    private String f27961id;
    private long insertTime;
    private String jsonInfo;
    private String puid;
    private String specialUrl;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.bookmark.Bookmark$a */
    public class C8511a implements Parcelable.Creator<Bookmark> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bookmark createFromParcel(Parcel in2) {
            return new Bookmark(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Bookmark[] newArray(int size) {
            return new Bookmark[size];
        }
    }

    public Bookmark() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Bookmark(Parcel in2) {
        this.chapterId = in2.readString();
        this.chapterName = in2.readString();
        this.chapterUrl = in2.readString();
        this.content = in2.readString();
        this.courseId = in2.readString();
        this.courseName = in2.readString();
        this.f27961id = in2.readString();
        this.insertTime = in2.readLong();
        this.puid = in2.readString();
        this.specialUrl = in2.readString();
        this.jsonInfo = in2.readString();
        this.attach = in2.readString();
        this.type = in2.readInt();
        this.cover = in2.readString();
        this.author = in2.readString();
    }

    @Override // java.lang.Comparable
    public int compareTo(Bookmark o11) {
        long j11 = this.insertTime;
        long j12 = o11.insertTime;
        if (j11 == j12) {
            return 0;
        }
        return j11 > j12 ? 1 : -1;
    }

    public String getAttach() {
        return this.attach;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getChapterId() {
        return this.chapterId;
    }

    public String getChapterName() {
        return this.chapterName;
    }

    public String getChapterUrl() {
        return this.chapterUrl;
    }

    public String getContent() {
        return this.content;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public String getCover() {
        return this.cover;
    }

    public String getId() {
        return this.f27961id;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public String getJsonInfo() {
        return this.jsonInfo;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getSpecialUrl() {
        return this.specialUrl;
    }

    public int getType() {
        return this.type;
    }

    public void setAttach(String attach) {
        this.attach = attach;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setChapterId(String chapterId) {
        this.chapterId = chapterId;
    }

    public void setChapterName(String chapterName) {
        this.chapterName = chapterName;
    }

    public void setChapterUrl(String chapterUrl) {
        this.chapterUrl = chapterUrl;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public void setId(String id2) {
        this.f27961id = id2;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setJsonInfo(String jsonInfo) {
        this.jsonInfo = jsonInfo;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setSpecialUrl(String specialUrl) {
        this.specialUrl = specialUrl;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.chapterId);
        dest.writeString(this.chapterName);
        dest.writeString(this.chapterUrl);
        dest.writeString(this.content);
        dest.writeString(this.courseId);
        dest.writeString(this.courseName);
        dest.writeString(this.f27961id);
        dest.writeLong(this.insertTime);
        dest.writeString(this.puid);
        dest.writeString(this.specialUrl);
        dest.writeString(this.jsonInfo);
        dest.writeString(this.attach);
        dest.writeInt(this.type);
        dest.writeString(this.cover);
        dest.writeString(this.author);
    }
}
