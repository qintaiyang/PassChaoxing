package com.chaoxing.mobile.fanya;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class IClassLive implements Parcelable {
    public static final Parcelable.Creator<IClassLive> CREATOR = new C12243a();
    private ClassroomLive classroomLive;
    private int hasUnfinishedClassroomLive;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ClassroomLive implements Parcelable {
        public static final Parcelable.Creator<ClassroomLive> CREATOR = new C12242a();
        private String audioLiveId;
        private String courseId;

        /* renamed from: id */
        private String f42090id;
        private long startTime;
        private int status;
        private String streamName;
        private int taskCheckClassroomStatus;
        private long taskCheckClassroomTime;
        private int uid;
        private long updateTime;
        private String vdoid;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.IClassLive$ClassroomLive$a */
        public class C12242a implements Parcelable.Creator<ClassroomLive> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ClassroomLive createFromParcel(Parcel source) {
                return new ClassroomLive(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public ClassroomLive[] newArray(int size) {
                return new ClassroomLive[size];
            }
        }

        public ClassroomLive() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public ClassroomLive(Parcel in2) {
            this.audioLiveId = in2.readString();
            this.vdoid = in2.readString();
            this.courseId = in2.readString();
            this.f42090id = in2.readString();
            this.startTime = in2.readLong();
            this.status = in2.readInt();
            this.taskCheckClassroomStatus = in2.readInt();
            this.taskCheckClassroomTime = in2.readLong();
            this.uid = in2.readInt();
            this.updateTime = in2.readLong();
            this.streamName = in2.readString();
        }

        public String getAudioLiveId() {
            return this.audioLiveId;
        }

        public String getCourseId() {
            return this.courseId;
        }

        public String getId() {
            return this.f42090id;
        }

        public long getStartTime() {
            return this.startTime;
        }

        public int getStatus() {
            return this.status;
        }

        public String getStreamName() {
            return this.streamName;
        }

        public int getTaskCheckClassroomStatus() {
            return this.taskCheckClassroomStatus;
        }

        public long getTaskCheckClassroomTime() {
            return this.taskCheckClassroomTime;
        }

        public int getUid() {
            return this.uid;
        }

        public long getUpdateTime() {
            return this.updateTime;
        }

        public String getVdoid() {
            return this.vdoid;
        }

        public void setAudioLiveId(String audioLiveId) {
            this.audioLiveId = audioLiveId;
        }

        public void setCourseId(String courseId) {
            this.courseId = courseId;
        }

        public void setId(String id2) {
            this.f42090id = id2;
        }

        public void setStartTime(long startTime) {
            this.startTime = startTime;
        }

        public void setStatus(int status) {
            this.status = status;
        }

        public void setStreamName(String streamName) {
            this.streamName = streamName;
        }

        public void setTaskCheckClassroomStatus(int taskCheckClassroomStatus) {
            this.taskCheckClassroomStatus = taskCheckClassroomStatus;
        }

        public void setTaskCheckClassroomTime(long taskCheckClassroomTime) {
            this.taskCheckClassroomTime = taskCheckClassroomTime;
        }

        public void setUid(int uid) {
            this.uid = uid;
        }

        public void setUpdateTime(long updateTime) {
            this.updateTime = updateTime;
        }

        public void setVdoid(String vdoid) {
            this.vdoid = vdoid;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.audioLiveId);
            dest.writeString(this.vdoid);
            dest.writeString(this.courseId);
            dest.writeString(this.f42090id);
            dest.writeLong(this.startTime);
            dest.writeInt(this.status);
            dest.writeInt(this.taskCheckClassroomStatus);
            dest.writeLong(this.taskCheckClassroomTime);
            dest.writeInt(this.uid);
            dest.writeLong(this.updateTime);
            dest.writeString(this.streamName);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.IClassLive$a */
    public class C12243a implements Parcelable.Creator<IClassLive> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IClassLive createFromParcel(Parcel source) {
            return new IClassLive(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public IClassLive[] newArray(int size) {
            return new IClassLive[size];
        }
    }

    public IClassLive() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public IClassLive(Parcel in2) {
        this.classroomLive = (ClassroomLive) in2.readParcelable(ClassroomLive.class.getClassLoader());
        this.hasUnfinishedClassroomLive = in2.readInt();
    }

    public ClassroomLive getClassroomLive() {
        return this.classroomLive;
    }

    public int getHasUnfinishedClassroomLive() {
        return this.hasUnfinishedClassroomLive;
    }

    public void setClassroomLive(ClassroomLive classroomLive) {
        this.classroomLive = classroomLive;
    }

    public void setHasUnfinishedClassroomLive(int hasUnfinishedClassroomLive) {
        this.hasUnfinishedClassroomLive = hasUnfinishedClassroomLive;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.classroomLive, flags);
        dest.writeInt(this.hasUnfinishedClassroomLive);
    }
}
