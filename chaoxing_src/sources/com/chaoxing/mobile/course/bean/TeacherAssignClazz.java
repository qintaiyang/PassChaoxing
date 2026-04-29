package com.chaoxing.mobile.course.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeacherAssignClazz implements Parcelable {
    public static final Parcelable.Creator<TeacherAssignClazz> CREATOR = new C11550a();
    private List<TeacherDetail> clazzAssign;

    /* renamed from: id */
    private String f39530id;
    private int isFiled;
    private String name;
    private int studentCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TeacherDetail implements Parcelable {
        public static final Parcelable.Creator<TeacherDetail> CREATOR = new C11549a();
        private String userId;
        private String userName;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.course.bean.TeacherAssignClazz$TeacherDetail$a */
        public class C11549a implements Parcelable.Creator<TeacherDetail> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public TeacherDetail createFromParcel(Parcel in2) {
                return new TeacherDetail(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public TeacherDetail[] newArray(int size) {
                return new TeacherDetail[size];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getUserId() {
            return this.userId;
        }

        public String getUserName() {
            return this.userName;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.userId);
            dest.writeString(this.userName);
        }

        public TeacherDetail(Parcel in2) {
            this.userId = in2.readString();
            this.userName = in2.readString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.bean.TeacherAssignClazz$a */
    public class C11550a implements Parcelable.Creator<TeacherAssignClazz> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TeacherAssignClazz createFromParcel(Parcel in2) {
            return new TeacherAssignClazz(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TeacherAssignClazz[] newArray(int size) {
            return new TeacherAssignClazz[size];
        }
    }

    public TeacherAssignClazz() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TeacherAssignClazz(Parcel in2) {
        this.f39530id = in2.readString();
        this.name = in2.readString();
        this.studentCount = in2.readInt();
        this.isFiled = in2.readInt();
        this.clazzAssign = in2.createTypedArrayList(TeacherDetail.CREATOR);
    }

    public ArrayList<String> getAssignIds() {
        ArrayList<String> arrayList = new ArrayList<>();
        List<TeacherDetail> list = this.clazzAssign;
        if (list != null && !list.isEmpty()) {
            Iterator<TeacherDetail> it = this.clazzAssign.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().userId);
            }
        }
        return arrayList;
    }

    public List<TeacherDetail> getClazzAssign() {
        return this.clazzAssign;
    }

    public String getId() {
        return this.f39530id;
    }

    public int getIsFiled() {
        return this.isFiled;
    }

    public String getName() {
        return this.name;
    }

    public int getStudentCount() {
        return this.studentCount;
    }

    public void setClazzAssign(List<TeacherDetail> clazzAssign) {
        this.clazzAssign = clazzAssign;
    }

    public void setId(String id2) {
        this.f39530id = id2;
    }

    public void setIsFiled(int isFiled) {
        this.isFiled = isFiled;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStudentCount(int studentCount) {
        this.studentCount = studentCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f39530id);
        dest.writeString(this.name);
        dest.writeInt(this.studentCount);
        dest.writeInt(this.isFiled);
        dest.writeTypedList(this.clazzAssign);
    }
}
