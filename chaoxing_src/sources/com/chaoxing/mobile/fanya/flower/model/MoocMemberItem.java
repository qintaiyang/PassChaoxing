package com.chaoxing.mobile.fanya.flower.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MoocMemberItem implements Parcelable {
    public static final Parcelable.Creator<MoocMemberItem> CREATOR = new C12269a();
    private String classId;
    private String courseId;
    private String fid;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.flower.model.MoocMemberItem$a */
    public class C12269a implements Parcelable.Creator<MoocMemberItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MoocMemberItem createFromParcel(Parcel in2) {
            return new MoocMemberItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MoocMemberItem[] newArray(int size) {
            return new MoocMemberItem[size];
        }
    }

    public MoocMemberItem(String fid, String uid, String classId, String courseId) {
        this.fid = fid;
        this.uid = uid;
        this.classId = classId;
        this.courseId = courseId;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getClassId() {
        return this.classId;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getFid() {
        return this.fid;
    }

    public String getUid() {
        return this.uid;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.fid);
        dest.writeString(this.uid);
        dest.writeString(this.classId);
        dest.writeString(this.courseId);
    }

    public MoocMemberItem(Parcel in2) {
        this.fid = in2.readString();
        this.uid = in2.readString();
        this.classId = in2.readString();
        this.courseId = in2.readString();
    }
}
