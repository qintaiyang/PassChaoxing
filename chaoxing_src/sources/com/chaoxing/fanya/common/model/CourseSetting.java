package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseSetting implements Parcelable {
    public static final Parcelable.Creator<CourseSetting> CREATOR = new C7409a();
    private List<Setting> data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Setting implements Parcelable {
        public static final Parcelable.Creator<Setting> CREATOR = new C7408a();
        private int chaptercapture;
        private int coursefacecheck;
        private int courseid;
        private int hiddencoursecover;

        /* renamed from: id */
        private int f23565id;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.fanya.common.model.CourseSetting$Setting$a */
        public class C7408a implements Parcelable.Creator<Setting> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Setting createFromParcel(Parcel source) {
                return new Setting(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Setting[] newArray(int size) {
                return new Setting[size];
            }
        }

        public Setting() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Setting(Parcel in2) {
            this.hiddencoursecover = in2.readInt();
            this.f23565id = in2.readInt();
            this.courseid = in2.readInt();
            this.coursefacecheck = in2.readInt();
            this.chaptercapture = in2.readInt();
        }

        public int getChaptercapture() {
            return this.chaptercapture;
        }

        public int getCoursefacecheck() {
            return this.coursefacecheck;
        }

        public int getCourseid() {
            return this.courseid;
        }

        public int getHiddencoursecover() {
            return this.hiddencoursecover;
        }

        public int getId() {
            return this.f23565id;
        }

        public void setChaptercapture(int chaptercapture) {
            this.chaptercapture = chaptercapture;
        }

        public void setCoursefacecheck(int coursefacecheck) {
            this.coursefacecheck = coursefacecheck;
        }

        public void setCourseid(int courseid) {
            this.courseid = courseid;
        }

        public void setHiddencoursecover(int hiddencoursecover) {
            this.hiddencoursecover = hiddencoursecover;
        }

        public void setId(int id2) {
            this.f23565id = id2;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.hiddencoursecover);
            dest.writeInt(this.f23565id);
            dest.writeInt(this.courseid);
            dest.writeInt(this.coursefacecheck);
            dest.writeInt(this.chaptercapture);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.CourseSetting$a */
    public class C7409a implements Parcelable.Creator<CourseSetting> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseSetting createFromParcel(Parcel source) {
            return new CourseSetting(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseSetting[] newArray(int size) {
            return new CourseSetting[size];
        }
    }

    public CourseSetting() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CourseSetting(Parcel in2) {
        ArrayList arrayList = new ArrayList();
        this.data = arrayList;
        in2.readList(arrayList, Setting.class.getClassLoader());
    }

    public List<Setting> getData() {
        return this.data;
    }

    public void setData(List<Setting> data) {
        this.data = data;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeList(this.data);
    }
}
