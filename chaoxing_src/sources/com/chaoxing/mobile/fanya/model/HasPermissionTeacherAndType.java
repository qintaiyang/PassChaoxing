package com.chaoxing.mobile.fanya.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class HasPermissionTeacherAndType implements Parcelable {
    public static final Parcelable.Creator<HasPermissionTeacherAndType> CREATOR = new C12291a();
    private List<ActiveType> activeType;
    private List<Teacher> teacherList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ActiveType implements Parcelable {
        public static final Parcelable.Creator<ActiveType> CREATOR = new C12289a();
        private String activeType;
        private String texts;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.model.HasPermissionTeacherAndType$ActiveType$a */
        public class C12289a implements Parcelable.Creator<ActiveType> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ActiveType createFromParcel(Parcel in2) {
                return new ActiveType(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public ActiveType[] newArray(int size) {
                return new ActiveType[size];
            }
        }

        public ActiveType() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public ActiveType(Parcel in2) {
            this.activeType = in2.readString();
            this.texts = in2.readString();
        }

        public String getActiveType() {
            return this.activeType;
        }

        public String getTexts() {
            return this.texts;
        }

        public void setActiveType(String activeType) {
            this.activeType = activeType;
        }

        public void setTexts(String texts) {
            this.texts = texts;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel dest, int flags) {
            dest.writeString(this.activeType);
            dest.writeString(this.texts);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Teacher implements Parcelable {
        public static final Parcelable.Creator<Teacher> CREATOR = new C12290a();

        /* renamed from: id */
        private String f42244id;
        private String userid;
        private String username;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.model.HasPermissionTeacherAndType$Teacher$a */
        public class C12290a implements Parcelable.Creator<Teacher> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Teacher createFromParcel(Parcel in2) {
                return new Teacher(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Teacher[] newArray(int size) {
                return new Teacher[size];
            }
        }

        public Teacher() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Teacher(Parcel in2) {
            this.f42244id = in2.readString();
            this.userid = in2.readString();
            this.username = in2.readString();
        }

        public String getId() {
            return this.f42244id;
        }

        public String getUserid() {
            return this.userid;
        }

        public String getUsername() {
            return this.username;
        }

        public void setId(String id2) {
            this.f42244id = id2;
        }

        public void setUserid(String userid) {
            this.userid = userid;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.f42244id);
            dest.writeString(this.userid);
            dest.writeString(this.username);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.model.HasPermissionTeacherAndType$a */
    public class C12291a implements Parcelable.Creator<HasPermissionTeacherAndType> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public HasPermissionTeacherAndType createFromParcel(Parcel in2) {
            return new HasPermissionTeacherAndType(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public HasPermissionTeacherAndType[] newArray(int size) {
            return new HasPermissionTeacherAndType[size];
        }
    }

    public HasPermissionTeacherAndType() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public HasPermissionTeacherAndType(Parcel in2) {
        this.activeType = in2.createTypedArrayList(ActiveType.CREATOR);
        this.teacherList = in2.createTypedArrayList(Teacher.CREATOR);
    }

    public List<ActiveType> getActiveType() {
        return this.activeType;
    }

    public List<Teacher> getTeacherList() {
        return this.teacherList;
    }

    public void setActiveType(List<ActiveType> activeType) {
        this.activeType = activeType;
    }

    public void setTeacherList(List<Teacher> teacherList) {
        this.teacherList = teacherList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.activeType);
        dest.writeTypedList(this.teacherList);
    }
}
