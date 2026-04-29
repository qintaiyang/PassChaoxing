package com.chaoxing.mobile.fanya;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseAuthority implements Parcelable {
    public static final Parcelable.Creator<CourseAuthority> CREATOR = new C12234a();
    private int activity;
    private int aiAssistant;
    private int allowedExportQuestion;
    private int allowedUsePpt;
    private int clazzManage;
    private int clazzMember;
    private int clazzNote;
    private int courseData;
    private int courseManage;
    private int coursereuse;
    private int courseset;
    private int courseware;
    private int discuss;
    private int downloadCoursedata;
    private int editCoursedata;
    private int editExamRelation;
    private int editQbankQuestion;
    private int editWorkRelation;
    private int editchapter;
    private int editexam;
    private int editwork;
    private int examine;
    private int expandreadstate;
    private int fetchQbankQuestion;
    private int homework;
    private int information;
    private int isthirdaq;
    private int knowledgeMap;
    private int microCourse;
    private int notice;
    private int paperlibrary;
    private int phoneChapter;
    private int phoneCourseData;
    private int phoneDefaultNavigationMode;
    private int phoneDiscuss;
    private int phoneExam;
    private int phoneLearningRecord;
    private int phoneMore;
    private int phoneTask;
    private int phoneWork;
    private int phoneWrongQuestion;
    private int piyueexam;
    private int piyuework;
    private int qbank;
    private int scoreWeightManage;
    private int showSelfTest;
    private int showTaskEngine;
    private int statistics;
    private int teamteacherManage;
    private int worklibrary;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.CourseAuthority$a */
    public class C12234a implements Parcelable.Creator<CourseAuthority> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseAuthority createFromParcel(Parcel in2) {
            return new CourseAuthority(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseAuthority[] newArray(int size) {
            return new CourseAuthority[size];
        }
    }

    public CourseAuthority(Parcel in2) {
        this.phoneWork = 1;
        this.phoneChapter = 1;
        this.knowledgeMap = 0;
        this.phoneMore = 1;
        this.phoneTask = 1;
        this.phoneExam = 1;
        this.phoneWrongQuestion = 1;
        this.phoneCourseData = 1;
        this.phoneDiscuss = 1;
        this.phoneLearningRecord = 1;
        this.clazzMember = 1;
        this.clazzNote = 1;
        this.aiAssistant = 0;
        this.showSelfTest = 1;
        this.phoneDefaultNavigationMode = 1;
        this.expandreadstate = 0;
        this.isthirdaq = 0;
        this.paperlibrary = in2.readInt();
        this.activity = in2.readInt();
        this.examine = in2.readInt();
        this.courseData = in2.readInt();
        this.qbank = in2.readInt();
        this.piyueexam = in2.readInt();
        this.fetchQbankQuestion = in2.readInt();
        this.piyuework = in2.readInt();
        this.clazzManage = in2.readInt();
        this.editchapter = in2.readInt();
        this.editCoursedata = in2.readInt();
        this.editwork = in2.readInt();
        this.editExamRelation = in2.readInt();
        this.teamteacherManage = in2.readInt();
        this.notice = in2.readInt();
        this.scoreWeightManage = in2.readInt();
        this.downloadCoursedata = in2.readInt();
        this.homework = in2.readInt();
        this.editQbankQuestion = in2.readInt();
        this.editWorkRelation = in2.readInt();
        this.coursereuse = in2.readInt();
        this.worklibrary = in2.readInt();
        this.editexam = in2.readInt();
        this.courseManage = in2.readInt();
        this.courseset = in2.readInt();
        this.information = in2.readInt();
        this.allowedUsePpt = in2.readInt();
        this.statistics = in2.readInt();
        this.discuss = in2.readInt();
        this.allowedExportQuestion = in2.readInt();
        this.courseware = in2.readInt();
        this.showTaskEngine = in2.readInt();
        this.phoneWork = in2.readInt();
        this.phoneChapter = in2.readInt();
        this.knowledgeMap = in2.readInt();
        this.phoneMore = in2.readInt();
        this.phoneTask = in2.readInt();
        this.phoneExam = in2.readInt();
        this.phoneWrongQuestion = in2.readInt();
        this.phoneCourseData = in2.readInt();
        this.phoneDiscuss = in2.readInt();
        this.phoneLearningRecord = in2.readInt();
        this.clazzMember = in2.readInt();
        this.clazzNote = in2.readInt();
        this.phoneDefaultNavigationMode = in2.readInt();
        this.expandreadstate = in2.readInt();
        this.isthirdaq = in2.readInt();
        this.aiAssistant = in2.readInt();
        this.showSelfTest = in2.readInt();
        this.microCourse = in2.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getActivity() {
        return this.activity;
    }

    public int getAiAssistant() {
        return this.aiAssistant;
    }

    public int getAllowedExportQuestion() {
        return this.allowedExportQuestion;
    }

    public int getAllowedUsePpt() {
        return this.allowedUsePpt;
    }

    public int getClazzManage() {
        return this.clazzManage;
    }

    public int getClazzMember() {
        return this.clazzMember;
    }

    public int getClazzNote() {
        return this.clazzNote;
    }

    public int getCourseData() {
        return this.courseData;
    }

    public int getCourseManage() {
        return this.courseManage;
    }

    public int getCoursereuse() {
        return this.coursereuse;
    }

    public int getCourseset() {
        return this.courseset;
    }

    public int getCourseware() {
        return this.courseware;
    }

    public int getDiscuss() {
        return this.discuss;
    }

    public int getDownloadCoursedata() {
        return this.downloadCoursedata;
    }

    public int getEditCoursedata() {
        return this.editCoursedata;
    }

    public int getEditExamRelation() {
        return this.editExamRelation;
    }

    public int getEditQbankQuestion() {
        return this.editQbankQuestion;
    }

    public int getEditWorkRelation() {
        return this.editWorkRelation;
    }

    public int getEditchapter() {
        return this.editchapter;
    }

    public int getEditexam() {
        return this.editexam;
    }

    public int getEditwork() {
        return this.editwork;
    }

    public int getExamine() {
        return this.examine;
    }

    public int getExpandreadstate() {
        return this.expandreadstate;
    }

    public int getFetchQbankQuestion() {
        return this.fetchQbankQuestion;
    }

    public int getHomework() {
        return this.homework;
    }

    public int getInformation() {
        return this.information;
    }

    public int getIsthirdaq() {
        return this.isthirdaq;
    }

    public int getKnowledgeMap() {
        return this.knowledgeMap;
    }

    public int getMicroCourse() {
        return this.microCourse;
    }

    public int getNotice() {
        return this.notice;
    }

    public int getPaperlibrary() {
        return this.paperlibrary;
    }

    public int getPhoneChapter() {
        return this.phoneChapter;
    }

    public int getPhoneCourseData() {
        return this.phoneCourseData;
    }

    public int getPhoneDefaultNavigationMode() {
        return this.phoneDefaultNavigationMode;
    }

    public int getPhoneDiscuss() {
        return this.phoneDiscuss;
    }

    public int getPhoneExam() {
        return this.phoneExam;
    }

    public int getPhoneLearningRecord() {
        return this.phoneLearningRecord;
    }

    public int getPhoneMore() {
        return this.phoneMore;
    }

    public int getPhoneTask() {
        return this.phoneTask;
    }

    public int getPhoneWork() {
        return this.phoneWork;
    }

    public int getPhoneWrongQuestion() {
        return this.phoneWrongQuestion;
    }

    public int getPiyueexam() {
        return this.piyueexam;
    }

    public int getPiyuework() {
        return this.piyuework;
    }

    public int getQbank() {
        return this.qbank;
    }

    public int getScoreWeightManage() {
        return this.scoreWeightManage;
    }

    public int getShowSelfTest() {
        return this.showSelfTest;
    }

    public int getShowTaskEngine() {
        return this.showTaskEngine;
    }

    public int getStatistics() {
        return this.statistics;
    }

    public int getTeamteacherManage() {
        return this.teamteacherManage;
    }

    public int getWorklibrary() {
        return this.worklibrary;
    }

    public void setActivity(int activity) {
        this.activity = activity;
    }

    public void setAiAssistant(int aiAssistant) {
        this.aiAssistant = aiAssistant;
    }

    public void setAllowedExportQuestion(int allowedExportQuestion) {
        this.allowedExportQuestion = allowedExportQuestion;
    }

    public void setAllowedUsePpt(int allowedUsePpt) {
        this.allowedUsePpt = allowedUsePpt;
    }

    public void setClazzManage(int clazzManage) {
        this.clazzManage = clazzManage;
    }

    public void setClazzMember(int clazzMember) {
        this.clazzMember = clazzMember;
    }

    public void setClazzNote(int clazzNote) {
        this.clazzNote = clazzNote;
    }

    public void setCourseData(int courseData) {
        this.courseData = courseData;
    }

    public void setCourseManage(int courseManage) {
        this.courseManage = courseManage;
    }

    public void setCoursereuse(int coursereuse) {
        this.coursereuse = coursereuse;
    }

    public void setCourseset(int courseset) {
        this.courseset = courseset;
    }

    public void setCourseware(int courseware) {
        this.courseware = courseware;
    }

    public void setDiscuss(int discuss) {
        this.discuss = discuss;
    }

    public void setDownloadCoursedata(int downloadCoursedata) {
        this.downloadCoursedata = downloadCoursedata;
    }

    public void setEditCoursedata(int editCoursedata) {
        this.editCoursedata = editCoursedata;
    }

    public void setEditExamRelation(int editExamRelation) {
        this.editExamRelation = editExamRelation;
    }

    public void setEditQbankQuestion(int editQbankQuestion) {
        this.editQbankQuestion = editQbankQuestion;
    }

    public void setEditWorkRelation(int editWorkRelation) {
        this.editWorkRelation = editWorkRelation;
    }

    public void setEditchapter(int editchapter) {
        this.editchapter = editchapter;
    }

    public void setEditexam(int editexam) {
        this.editexam = editexam;
    }

    public void setEditwork(int editwork) {
        this.editwork = editwork;
    }

    public void setExamine(int examine) {
        this.examine = examine;
    }

    public void setExpandreadstate(int expandreadstate) {
        this.expandreadstate = expandreadstate;
    }

    public void setFetchQbankQuestion(int fetchQbankQuestion) {
        this.fetchQbankQuestion = fetchQbankQuestion;
    }

    public void setHomework(int homework) {
        this.homework = homework;
    }

    public void setInformation(int information) {
        this.information = information;
    }

    public void setIsthirdaq(int isthirdaq) {
        this.isthirdaq = isthirdaq;
    }

    public void setKnowledgeMap(int knowledgeMap) {
        this.knowledgeMap = knowledgeMap;
    }

    public void setMicroCourse(int microCourse) {
        this.microCourse = microCourse;
    }

    public void setNotice(int notice) {
        this.notice = notice;
    }

    public void setPaperlibrary(int paperlibrary) {
        this.paperlibrary = paperlibrary;
    }

    public void setPhoneChapter(int phoneChapter) {
        this.phoneChapter = phoneChapter;
    }

    public void setPhoneCourseData(int phoneCourseData) {
        this.phoneCourseData = phoneCourseData;
    }

    public void setPhoneDefaultNavigationMode(int phoneDefaultNavigationMode) {
        this.phoneDefaultNavigationMode = phoneDefaultNavigationMode;
    }

    public void setPhoneDiscuss(int phoneDiscuss) {
        this.phoneDiscuss = phoneDiscuss;
    }

    public void setPhoneExam(int phoneExam) {
        this.phoneExam = phoneExam;
    }

    public void setPhoneLearningRecord(int phoneLearningRecord) {
        this.phoneLearningRecord = phoneLearningRecord;
    }

    public void setPhoneMore(int phoneMore) {
        this.phoneMore = phoneMore;
    }

    public void setPhoneTask(int phoneTask) {
        this.phoneTask = phoneTask;
    }

    public void setPhoneWork(int phoneWork) {
        this.phoneWork = phoneWork;
    }

    public void setPhoneWrongQuestion(int phoneWrongQuestion) {
        this.phoneWrongQuestion = phoneWrongQuestion;
    }

    public void setPiyueexam(int piyueexam) {
        this.piyueexam = piyueexam;
    }

    public void setPiyuework(int piyuework) {
        this.piyuework = piyuework;
    }

    public void setQbank(int qbank) {
        this.qbank = qbank;
    }

    public void setScoreWeightManage(int scoreWeightManage) {
        this.scoreWeightManage = scoreWeightManage;
    }

    public void setShowSelfTest(int showSelfTest) {
        this.showSelfTest = showSelfTest;
    }

    public void setShowTaskEngine(int showTaskEngine) {
        this.showTaskEngine = showTaskEngine;
    }

    public void setStatistics(int statistics) {
        this.statistics = statistics;
    }

    public void setTeamteacherManage(int teamteacherManage) {
        this.teamteacherManage = teamteacherManage;
    }

    public void setWorklibrary(int worklibrary) {
        this.worklibrary = worklibrary;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.paperlibrary);
        dest.writeInt(this.activity);
        dest.writeInt(this.examine);
        dest.writeInt(this.courseData);
        dest.writeInt(this.qbank);
        dest.writeInt(this.piyueexam);
        dest.writeInt(this.fetchQbankQuestion);
        dest.writeInt(this.piyuework);
        dest.writeInt(this.clazzManage);
        dest.writeInt(this.editchapter);
        dest.writeInt(this.editCoursedata);
        dest.writeInt(this.editwork);
        dest.writeInt(this.editExamRelation);
        dest.writeInt(this.teamteacherManage);
        dest.writeInt(this.notice);
        dest.writeInt(this.scoreWeightManage);
        dest.writeInt(this.downloadCoursedata);
        dest.writeInt(this.homework);
        dest.writeInt(this.editQbankQuestion);
        dest.writeInt(this.editWorkRelation);
        dest.writeInt(this.coursereuse);
        dest.writeInt(this.worklibrary);
        dest.writeInt(this.editexam);
        dest.writeInt(this.courseManage);
        dest.writeInt(this.courseset);
        dest.writeInt(this.information);
        dest.writeInt(this.allowedUsePpt);
        dest.writeInt(this.statistics);
        dest.writeInt(this.discuss);
        dest.writeInt(this.allowedExportQuestion);
        dest.writeInt(this.courseware);
        dest.writeInt(this.showTaskEngine);
        dest.writeInt(this.phoneWork);
        dest.writeInt(this.phoneChapter);
        dest.writeInt(this.knowledgeMap);
        dest.writeInt(this.phoneMore);
        dest.writeInt(this.phoneTask);
        dest.writeInt(this.phoneExam);
        dest.writeInt(this.phoneWrongQuestion);
        dest.writeInt(this.phoneCourseData);
        dest.writeInt(this.phoneDiscuss);
        dest.writeInt(this.phoneLearningRecord);
        dest.writeInt(this.clazzMember);
        dest.writeInt(this.clazzNote);
        dest.writeInt(this.phoneDefaultNavigationMode);
        dest.writeInt(this.expandreadstate);
        dest.writeInt(this.isthirdaq);
        dest.writeInt(this.aiAssistant);
        dest.writeInt(this.showSelfTest);
        dest.writeInt(this.microCourse);
    }

    public CourseAuthority() {
        this.phoneWork = 1;
        this.phoneChapter = 1;
        this.knowledgeMap = 0;
        this.phoneMore = 1;
        this.phoneTask = 1;
        this.phoneExam = 1;
        this.phoneWrongQuestion = 1;
        this.phoneCourseData = 1;
        this.phoneDiscuss = 1;
        this.phoneLearningRecord = 1;
        this.clazzMember = 1;
        this.clazzNote = 1;
        this.aiAssistant = 0;
        this.showSelfTest = 1;
        this.phoneDefaultNavigationMode = 1;
        this.expandreadstate = 0;
        this.isthirdaq = 0;
    }
}
