package com.chaoxing.aicore.platform.learning.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningClazz implements Parcelable, Comparable<LearningClazz> {
    public static final Parcelable.Creator<LearningClazz> CREATOR = new C5838a();
    private String clazzId;
    private String clazzName;
    private int index;
    private int studentCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.learning.model.LearningClazz$a */
    public class C5838a implements Parcelable.Creator<LearningClazz> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LearningClazz createFromParcel(Parcel in2) {
            return new LearningClazz(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LearningClazz[] newArray(int size) {
            return new LearningClazz[size];
        }
    }

    public LearningClazz() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LearningClazz(Parcel in2) {
        this.index = in2.readInt();
        this.clazzId = in2.readString();
        this.clazzName = in2.readString();
        this.studentCount = in2.readInt();
    }

    @Override // java.lang.Comparable
    public int compareTo(LearningClazz o11) {
        return Integer.compare(this.index, o11.index);
    }

    public String getClazzId() {
        return this.clazzId;
    }

    public String getClazzName() {
        return this.clazzName;
    }

    public int getIndex() {
        return this.index;
    }

    public int getStudentCount() {
        return this.studentCount;
    }

    public void setClazzId(String clazzId) {
        this.clazzId = clazzId;
    }

    public void setClazzName(String clazzName) {
        this.clazzName = clazzName;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public void setStudentCount(int studentCount) {
        this.studentCount = studentCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.index);
        dest.writeString(this.clazzId);
        dest.writeString(this.clazzName);
        dest.writeInt(this.studentCount);
    }
}
