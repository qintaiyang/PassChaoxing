package com.chaoxing.fanya.aphone.p212ui.course;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.fanya.CourseAuthority;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseArgs implements Parcelable {
    public static final Parcelable.Creator<CourseArgs> CREATOR = new C7015a();
    public String belongschoolid;
    private boolean business;
    private String clazzId;
    private int clazzState;
    private CourseAuthority courseAuthority;
    private String courseId;
    private String courseName;
    private String fid;
    private boolean isMicroCourse;
    private int isMirror;
    private boolean isSearch;
    private int justShow;
    private int mNextPage;
    private int mappingCourse;
    private String microTopicId;
    private String personId;
    private String rootId;
    private String searchKey;
    private int selectMode;
    private boolean showQuoteButton;
    private boolean showSearchBar;
    private boolean showToolBar;
    private boolean teacher;
    private String title;
    private String unitId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseArgs$a */
    public class C7015a implements Parcelable.Creator<CourseArgs> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseArgs createFromParcel(Parcel in2) {
            return new CourseArgs(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseArgs[] newArray(int size) {
            return new CourseArgs[size];
        }
    }

    public CourseArgs() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CourseArgs(Parcel in2) {
        this.title = in2.readString();
        this.mNextPage = in2.readInt();
        this.courseId = in2.readString();
        this.clazzId = in2.readString();
        this.personId = in2.readString();
        this.courseName = in2.readString();
        this.searchKey = in2.readString();
        this.isSearch = in2.readByte() != 0;
        this.rootId = in2.readString();
        this.showToolBar = in2.readByte() != 0;
        this.showSearchBar = in2.readByte() != 0;
        this.showQuoteButton = in2.readByte() != 0;
        this.mappingCourse = in2.readInt();
        this.unitId = in2.readString();
        this.isMirror = in2.readInt();
        this.business = in2.readByte() != 0;
        this.justShow = in2.readInt();
        this.selectMode = in2.readInt();
        this.teacher = in2.readByte() != 0;
        this.courseAuthority = (CourseAuthority) in2.readParcelable(CourseAuthority.class.getClassLoader());
        this.fid = in2.readString();
        this.belongschoolid = in2.readString();
        this.clazzState = in2.readInt();
        this.isMicroCourse = in2.readByte() != 0;
        this.microTopicId = in2.readString();
    }

    public String getBelongschoolid() {
        return this.belongschoolid;
    }

    public String getClazzId() {
        return this.clazzId;
    }

    public int getClazzState() {
        return this.clazzState;
    }

    public CourseAuthority getCourseAuthority() {
        return this.courseAuthority;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public String getFid() {
        return this.fid;
    }

    public int getIsMirror() {
        return this.isMirror;
    }

    public int getJustShow() {
        return this.justShow;
    }

    public int getMappingCourse() {
        return this.mappingCourse;
    }

    public String getMicroTopicId() {
        return this.microTopicId;
    }

    public String getPersonId() {
        return this.personId;
    }

    public String getRootId() {
        return this.rootId;
    }

    public String getSearchKey() {
        return this.searchKey;
    }

    public int getSelectMode() {
        return this.selectMode;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUnitId() {
        return this.unitId;
    }

    public int getmNextPage() {
        return this.mNextPage;
    }

    public boolean isBusiness() {
        return this.business;
    }

    public boolean isMicroCourse() {
        return this.isMicroCourse;
    }

    public boolean isSearch() {
        return this.isSearch;
    }

    public boolean isShowQuoteButton() {
        return this.showQuoteButton;
    }

    public boolean isShowSearchBar() {
        return this.showSearchBar;
    }

    public boolean isShowToolBar() {
        return this.showToolBar;
    }

    public boolean isTeacher() {
        return this.teacher;
    }

    public void setBelongschoolid(String belongschoolid) {
        this.belongschoolid = belongschoolid;
    }

    public void setBusiness(boolean business) {
        this.business = business;
    }

    public void setClazzId(String clazzId) {
        this.clazzId = clazzId;
    }

    public void setClazzState(int clazzState) {
        this.clazzState = clazzState;
    }

    public void setCourseAuthority(CourseAuthority courseAuthority) {
        this.courseAuthority = courseAuthority;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setIsMirror(int isMirror) {
        this.isMirror = isMirror;
    }

    public void setJustShow(int justShow) {
        this.justShow = justShow;
    }

    public void setMappingCourse(int mappingCourse) {
        this.mappingCourse = mappingCourse;
    }

    public void setMicroCourse(boolean microCourse) {
        this.isMicroCourse = microCourse;
    }

    public void setMicroTopicId(String microTopicId) {
        this.microTopicId = microTopicId;
    }

    public void setPersonId(String personId) {
        this.personId = personId;
    }

    public void setRootId(String rootId) {
        this.rootId = rootId;
    }

    public void setSearch(boolean search) {
        this.isSearch = search;
    }

    public void setSearchKey(String searchKey) {
        this.searchKey = searchKey;
    }

    public void setSelectMode(int selectMode) {
        this.selectMode = selectMode;
    }

    public void setShowQuoteButton(boolean showQuoteButton) {
        this.showQuoteButton = showQuoteButton;
    }

    public void setShowSearchBar(boolean showSearchBar) {
        this.showSearchBar = showSearchBar;
    }

    public void setShowToolBar(boolean showToolBar) {
        this.showToolBar = showToolBar;
    }

    public void setTeacher(boolean teacher) {
        this.teacher = teacher;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public void setmNextPage(int mNextPage) {
        this.mNextPage = mNextPage;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.title);
        parcel.writeInt(this.mNextPage);
        parcel.writeString(this.courseId);
        parcel.writeString(this.clazzId);
        parcel.writeString(this.personId);
        parcel.writeString(this.courseName);
        parcel.writeString(this.searchKey);
        parcel.writeByte(this.isSearch ? (byte) 1 : (byte) 0);
        parcel.writeString(this.rootId);
        parcel.writeByte(this.showToolBar ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showSearchBar ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showQuoteButton ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mappingCourse);
        parcel.writeString(this.unitId);
        parcel.writeInt(this.isMirror);
        parcel.writeByte(this.business ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.justShow);
        parcel.writeInt(this.selectMode);
        parcel.writeByte(this.teacher ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.courseAuthority, i11);
        parcel.writeString(this.fid);
        parcel.writeString(this.belongschoolid);
        parcel.writeInt(this.clazzState);
        parcel.writeByte(this.isMicroCourse ? (byte) 1 : (byte) 0);
        parcel.writeString(this.microTopicId);
    }
}
