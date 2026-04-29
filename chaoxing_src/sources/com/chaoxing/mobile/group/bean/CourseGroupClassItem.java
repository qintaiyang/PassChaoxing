package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseGroupClassItem extends BaseTopChooseClassItem implements Parcelable {
    public static final Parcelable.Creator<CourseGroupClassItem> CREATOR = new C13685a();
    public static final String TAG_ALL_CLASS_ID = "-1";
    private String chatId;
    private String classBbsid;
    private String classId;
    private String courseId;
    private String name;
    private int rule;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.CourseGroupClassItem$a */
    public class C13685a implements Parcelable.Creator<CourseGroupClassItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseGroupClassItem createFromParcel(Parcel in2) {
            return new CourseGroupClassItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseGroupClassItem[] newArray(int size) {
            return new CourseGroupClassItem[size];
        }
    }

    public CourseGroupClassItem() {
        this.rule = -1;
    }

    @Override // com.chaoxing.mobile.group.bean.BaseTopChooseClassItem, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getChatId() {
        return this.chatId;
    }

    public String getClassBbsid() {
        return this.classBbsid;
    }

    public String getClassId() {
        return this.classId;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getName() {
        return this.name;
    }

    public int getRule() {
        return this.rule;
    }

    public void setChatId(String chatId) {
        this.chatId = chatId;
    }

    public void setClassBbsid(String classBbsid) {
        this.classBbsid = classBbsid;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setName(String name) {
        this.name = name;
        setbName(name);
    }

    public void setRule(int rule) {
        this.rule = rule;
    }

    public CourseGroupClassItem(Parcel in2) {
        super(in2);
        this.rule = -1;
        this.name = in2.readString();
        this.classId = in2.readString();
        this.courseId = in2.readString();
        this.chatId = in2.readString();
        this.classBbsid = in2.readString();
        this.rule = in2.readInt();
    }

    @Override // com.chaoxing.mobile.group.bean.BaseTopChooseClassItem, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeString(this.name);
        dest.writeString(this.classId);
        dest.writeString(this.courseId);
        dest.writeString(this.chatId);
        dest.writeString(this.classBbsid);
        dest.writeInt(this.rule);
    }
}
