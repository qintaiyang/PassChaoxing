package com.chaoxing.mobile.fanya;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class HomeworkInfo implements Parcelable {
    public static final Parcelable.Creator<HomeworkInfo> CREATOR = new C12241a();
    private int classid;
    private int clientexam;
    private String coursecover;
    private int courseid;
    private String coursename;
    private String description;
    private String dotaskurl;
    private String finishstandard;

    /* renamed from: id */
    private int f42089id;
    private int status;
    private long taskcreatetime;
    private long taskendtime;
    private long taskopentime;
    private String taskrefid;
    private String title;
    private String type;
    private int userid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.HomeworkInfo$a */
    public class C12241a implements Parcelable.Creator<HomeworkInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public HomeworkInfo createFromParcel(Parcel in2) {
            return new HomeworkInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public HomeworkInfo[] newArray(int size) {
            return new HomeworkInfo[size];
        }
    }

    public HomeworkInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public HomeworkInfo(Parcel in2) {
        this.f42089id = in2.readInt();
        this.userid = in2.readInt();
        this.taskrefid = in2.readString();
        this.title = in2.readString();
        this.classid = in2.readInt();
        this.courseid = in2.readInt();
        this.coursename = in2.readString();
        this.coursecover = in2.readString();
        this.status = in2.readInt();
        this.type = in2.readString();
        this.description = in2.readString();
        this.taskcreatetime = in2.readLong();
        this.taskopentime = in2.readLong();
        this.taskendtime = in2.readLong();
        this.dotaskurl = in2.readString();
        this.clientexam = in2.readInt();
        this.finishstandard = in2.readString();
    }

    public int getClassid() {
        return this.classid;
    }

    public int getClientExam() {
        return this.clientexam;
    }

    public int getCourseId() {
        return this.courseid;
    }

    public String getCoursecover() {
        return this.coursecover;
    }

    public String getCoursename() {
        return this.coursename;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDotaskurl() {
        return this.dotaskurl;
    }

    public String getFinishstandard() {
        return this.finishstandard;
    }

    public int getId() {
        return this.f42089id;
    }

    public int getStatus() {
        return this.status;
    }

    public long getTaskcreatetime() {
        return this.taskcreatetime;
    }

    public long getTaskendtime() {
        return this.taskendtime;
    }

    public long getTaskopentime() {
        return this.taskopentime;
    }

    public String getTaskrefid() {
        return this.taskrefid;
    }

    public String getTitle() {
        return this.title;
    }

    public String getType() {
        return this.type;
    }

    public int getUserId() {
        return this.userid;
    }

    public void setClassid(int classid) {
        this.classid = classid;
    }

    public void setClientExam(int clientExam) {
        this.clientexam = clientExam;
    }

    public void setCourseId(int courseId) {
        this.courseid = courseId;
    }

    public void setCoursecover(String coursecover) {
        this.coursecover = coursecover;
    }

    public void setCoursename(String coursename) {
        this.coursename = coursename;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDotaskurl(String dotaskurl) {
        this.dotaskurl = dotaskurl;
    }

    public void setFinishstandard(String finishstandard) {
        this.finishstandard = finishstandard;
    }

    public void setId(int id2) {
        this.f42089id = id2;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setTaskcreatetime(long taskcreatetime) {
        this.taskcreatetime = taskcreatetime;
    }

    public void setTaskendtime(long taskendtime) {
        this.taskendtime = taskendtime;
    }

    public void setTaskopentime(long taskopentime) {
        this.taskopentime = taskopentime;
    }

    public void setTaskrefid(String taskrefid) {
        this.taskrefid = taskrefid;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setUserId(int userId) {
        this.userid = userId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f42089id);
        dest.writeInt(this.userid);
        dest.writeString(this.taskrefid);
        dest.writeString(this.title);
        dest.writeInt(this.classid);
        dest.writeInt(this.courseid);
        dest.writeString(this.coursename);
        dest.writeString(this.coursecover);
        dest.writeInt(this.status);
        dest.writeString(this.type);
        dest.writeString(this.description);
        dest.writeLong(this.taskcreatetime);
        dest.writeLong(this.taskopentime);
        dest.writeLong(this.taskendtime);
        dest.writeString(this.dotaskurl);
        dest.writeInt(this.clientexam);
        dest.writeString(this.finishstandard);
    }
}
