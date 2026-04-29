package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LessonActive implements Parcelable {
    public static final Parcelable.Creator<LessonActive> CREATOR = new C7411a();
    private int active_sort;
    private String active_type;
    private String chartid;
    private String createUid;
    private String createxxuid;
    private int currentstatus;

    /* renamed from: id */
    private int f23566id;
    private boolean isbegins;
    private String jurl;
    private String name;
    private String other_id;
    private ActiveTopic otherinfo;
    private int ppt_plan_id;
    private int pptnum;
    private String viewPicPath;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.LessonActive$a */
    public class C7411a implements Parcelable.Creator<LessonActive> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LessonActive createFromParcel(Parcel in2) {
            return new LessonActive(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LessonActive[] newArray(int size) {
            return new LessonActive[size];
        }
    }

    public LessonActive() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LessonActive(Parcel in2) {
        this.f23566id = in2.readInt();
        this.active_type = in2.readString();
        this.other_id = in2.readString();
        this.viewPicPath = in2.readString();
        this.ppt_plan_id = in2.readInt();
        this.name = in2.readString();
        this.chartid = in2.readString();
        this.active_sort = in2.readInt();
        this.jurl = in2.readString();
        this.createUid = in2.readString();
        this.createxxuid = in2.readString();
        this.currentstatus = in2.readInt();
        this.isbegins = in2.readByte() != 0;
        this.pptnum = in2.readInt();
        this.otherinfo = (ActiveTopic) in2.readParcelable(ActiveTopic.class.getClassLoader());
    }

    public int getActive_sort() {
        return this.active_sort;
    }

    public String getActive_type() {
        return this.active_type;
    }

    public String getChartid() {
        return this.chartid;
    }

    public String getCreateUid() {
        return this.createUid;
    }

    public String getCreatexxuid() {
        return this.createxxuid;
    }

    public int getCurrentstatus() {
        return this.currentstatus;
    }

    public int getId() {
        return this.f23566id;
    }

    public String getJurl() {
        return this.jurl;
    }

    public String getName() {
        return this.name;
    }

    public String getOther_id() {
        return this.other_id;
    }

    public ActiveTopic getOtherinfo() {
        return this.otherinfo;
    }

    public int getPpt_plan_id() {
        return this.ppt_plan_id;
    }

    public int getPptnum() {
        return this.pptnum;
    }

    public String getViewPicPath() {
        return this.viewPicPath;
    }

    public boolean isbegins() {
        return this.isbegins;
    }

    public void setActive_sort(int active_sort) {
        this.active_sort = active_sort;
    }

    public void setActive_type(String active_type) {
        this.active_type = active_type;
    }

    public void setChartid(String chartid) {
        this.chartid = chartid;
    }

    public void setCreateUid(String createUid) {
        this.createUid = createUid;
    }

    public void setCreatexxuid(String createxxuid) {
        this.createxxuid = createxxuid;
    }

    public void setCurrentstatus(int currentstatus) {
        this.currentstatus = currentstatus;
    }

    public void setId(int id2) {
        this.f23566id = id2;
    }

    public void setIsbegins(boolean isbegins) {
        this.isbegins = isbegins;
    }

    public void setJurl(String jurl) {
        this.jurl = jurl;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOther_id(String other_id) {
        this.other_id = other_id;
    }

    public void setOtherinfo(ActiveTopic otherinfo) {
        this.otherinfo = otherinfo;
    }

    public void setPpt_plan_id(int ppt_plan_id) {
        this.ppt_plan_id = ppt_plan_id;
    }

    public void setPptnum(int pptnum) {
        this.pptnum = pptnum;
    }

    public void setViewPicPath(String viewPicPath) {
        this.viewPicPath = viewPicPath;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f23566id);
        parcel.writeString(this.active_type);
        parcel.writeString(this.other_id);
        parcel.writeString(this.viewPicPath);
        parcel.writeInt(this.ppt_plan_id);
        parcel.writeString(this.name);
        parcel.writeString(this.chartid);
        parcel.writeInt(this.active_sort);
        parcel.writeString(this.jurl);
        parcel.writeString(this.createUid);
        parcel.writeString(this.createxxuid);
        parcel.writeInt(this.currentstatus);
        parcel.writeByte(this.isbegins ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.pptnum);
        parcel.writeParcelable(this.otherinfo, i11);
    }
}
