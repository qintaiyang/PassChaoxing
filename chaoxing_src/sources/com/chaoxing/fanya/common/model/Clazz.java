package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Clazz extends BaseGearBean implements Parcelable, Cloneable {
    public static final Parcelable.Creator<Clazz> CREATOR = new C7402a();
    private static final long serialVersionUID = -4848907305129775300L;
    public int allowdownload;
    public String bbsid;
    public String beginDate;
    public long begindate;
    public String chatid;
    public int classscore;
    public String cls2DbCUrl;
    public int comeFrom;
    public Course course;
    public String courseid;
    public String cpi;
    public String creatorname;
    public String endDate;
    public int forbidintoclazz;
    public boolean hasSign;
    public int hideclazz;
    public int indexorder;
    public String invitecode;
    public int isfiled;
    public int isretire;
    public boolean isstart;
    public int jobfinishcount;
    public String knowledgeId;
    public long lastUnreadTime;
    public String name;
    public int roletype;
    public boolean showThesis;
    public String speakerid;
    public String speakername;
    public int state;
    public int studentcount;
    public int unReadNum;
    public int visiblescore;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.Clazz$a */
    public class C7402a implements Parcelable.Creator<Clazz> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Clazz createFromParcel(Parcel source) {
            return new Clazz(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Clazz[] newArray(int size) {
            return new Clazz[size];
        }
    }

    public Clazz() {
        this.course = new Course();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ClazzStatus {
        ClazzStatusOver("已结束");

        private String _value;

        ClazzStatus(String value) {
            this._value = value;
        }

        public static ClazzStatus newInstance(String value) {
            for (ClazzStatus clazzStatus : values()) {
                if (clazzStatus._value.equals(value)) {
                    return clazzStatus;
                }
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ClazzType {
        ClazzTypeFree("FREE"),
        ClazzTypeApply("APPLY"),
        ClazzTypeInviation("INVIATION"),
        ClazzTypeImport("IMPORT"),
        ClazzTypeGlobal("GLOBAL"),
        ClazzTypeDefault("DEFAULT");

        private String _value;

        ClazzType(String value) {
            this._value = value;
        }

        public static ClazzType newInstance(String value) {
            for (ClazzType clazzType : values()) {
                if (clazzType._value.equals(value)) {
                    return clazzType;
                }
            }
            return null;
        }
    }

    @Override // com.chaoxing.fanya.common.model.BaseGearBean
    public String appendUrlParms() {
        return ",course.fields(" + new C7428a(Course.class).m27552a() + ")";
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || getClass() != o11.getClass()) {
            return false;
        }
        return TextUtils.equals(this.f23564id, ((Clazz) o11).f23564id);
    }

    @Override // com.chaoxing.fanya.common.model.BaseGearBean
    public void parseJsonData() {
        C7428a c7428a = new C7428a(Course.class);
        JSONObject jsonData = getJsonData();
        this.course = (Course) c7428a.m27555d(jsonData, "course");
        if (jsonData == null || !jsonData.has("coursesetting")) {
            return;
        }
        CourseSetting courseSetting = (CourseSetting) C41243d.m166798a().m107935r(jsonData.optString("coursesetting").toString(), CourseSetting.class);
        Course course = this.course;
        if (course != null) {
            course.coursesetting = courseSetting;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f23564id);
        parcel.writeString(this.name);
        parcel.writeString(this.courseid);
        parcel.writeString(this.creatorname);
        parcel.writeString(this.speakerid);
        parcel.writeString(this.speakername);
        parcel.writeString(this.bbsid);
        parcel.writeString(this.chatid);
        parcel.writeInt(this.studentcount);
        parcel.writeInt(this.isretire);
        parcel.writeByte(this.isstart ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.begindate);
        parcel.writeInt(this.state);
        parcel.writeLong(this.lastUnreadTime);
        parcel.writeInt(this.unReadNum);
        parcel.writeByte(this.hasSign ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.visiblescore);
        parcel.writeByte(this.showThesis ? (byte) 1 : (byte) 0);
        parcel.writeString(this.knowledgeId);
        parcel.writeInt(this.comeFrom);
        parcel.writeInt(this.classscore);
        parcel.writeInt(this.jobfinishcount);
        parcel.writeInt(this.roletype);
        Course course = this.course;
        if (course != null) {
            course.clazzList = null;
        }
        parcel.writeParcelable(course, i11);
        parcel.writeString(this.invitecode);
        parcel.writeString(this.cls2DbCUrl);
        parcel.writeInt(this.indexorder);
        parcel.writeInt(this.hideclazz);
        parcel.writeInt(this.forbidintoclazz);
        parcel.writeString(this.beginDate);
        parcel.writeString(this.endDate);
    }

    public Clazz(Parcel in2) {
        this.course = new Course();
        this.f23564id = in2.readString();
        this.name = in2.readString();
        this.courseid = in2.readString();
        this.creatorname = in2.readString();
        this.speakerid = in2.readString();
        this.speakername = in2.readString();
        this.bbsid = in2.readString();
        this.chatid = in2.readString();
        this.studentcount = in2.readInt();
        this.isretire = in2.readInt();
        this.isstart = in2.readByte() != 0;
        this.begindate = in2.readLong();
        this.state = in2.readInt();
        this.lastUnreadTime = in2.readLong();
        this.unReadNum = in2.readInt();
        this.hasSign = in2.readByte() != 0;
        this.visiblescore = in2.readInt();
        this.showThesis = in2.readByte() != 0;
        this.knowledgeId = in2.readString();
        this.comeFrom = in2.readInt();
        this.classscore = in2.readInt();
        this.jobfinishcount = in2.readInt();
        this.roletype = in2.readInt();
        this.course = (Course) in2.readParcelable(Course.class.getClassLoader());
        this.invitecode = in2.readString();
        this.cls2DbCUrl = in2.readString();
        this.indexorder = in2.readInt();
        this.hideclazz = in2.readInt();
        this.forbidintoclazz = in2.readInt();
        this.beginDate = in2.readString();
        this.endDate = in2.readString();
    }

    public Clazz copy() {
        try {
            return (Clazz) clone();
        } catch (CloneNotSupportedException e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
