package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SubjectReplyMe implements Parcelable {
    public static final Parcelable.Creator<SubjectReplyMe> CREATOR = new C13615a();
    private String author;
    private int circleId;
    private int courseId;
    private String courseName;
    private String cover;
    private long create_time;
    private int creatorPuid;
    private String openUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.SubjectReplyMe$a */
    public class C13615a implements Parcelable.Creator<SubjectReplyMe> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SubjectReplyMe createFromParcel(Parcel in2) {
            return new SubjectReplyMe(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SubjectReplyMe[] newArray(int size) {
            return new SubjectReplyMe[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAuthor() {
        return this.author;
    }

    public int getCircleId() {
        return this.circleId;
    }

    public int getCourseId() {
        return this.courseId;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public String getCover() {
        return this.cover;
    }

    public long getCreate_time() {
        return this.create_time;
    }

    public int getCreatorPuid() {
        return this.creatorPuid;
    }

    public String getOpenUrl() {
        return this.openUrl;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCircleId(int circleId) {
        this.circleId = circleId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public void setCreate_time(long create_time) {
        this.create_time = create_time;
    }

    public void setCreatorPuid(int creatorPuid) {
        this.creatorPuid = creatorPuid;
    }

    public void setOpenUrl(String openUrl) {
        this.openUrl = openUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.author);
        dest.writeInt(this.circleId);
        dest.writeInt(this.courseId);
        dest.writeString(this.courseName);
        dest.writeString(this.cover);
        dest.writeLong(this.create_time);
        dest.writeInt(this.creatorPuid);
        dest.writeString(this.openUrl);
    }

    public SubjectReplyMe(Parcel in2) {
        this.author = in2.readString();
        this.courseId = in2.readInt();
        this.circleId = in2.readInt();
        this.courseName = in2.readString();
        this.cover = in2.readString();
        this.create_time = in2.readLong();
        this.creatorPuid = in2.readInt();
        this.openUrl = in2.readString();
    }
}
