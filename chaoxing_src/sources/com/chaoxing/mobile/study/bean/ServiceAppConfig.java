package com.chaoxing.mobile.study.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.study.home.mainpage2.bean.MainPageConfig;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ServiceAppConfig implements Parcelable {
    public static final Parcelable.Creator<ServiceAppConfig> CREATOR = new C22112a();
    private static ServiceAppConfig curConfig;
    private int forbidContactOthers;
    private int forbidOpenThirdUrl;
    private int hiddenNote;
    private int hiddenYunpan;
    private MainPageConfig hpConfig;
    private int noAboutOthers;
    private int noAiStar;
    private int noCircle;
    private int noCircleOptions;
    private int noCommonHomePage;
    private int noGroupRecommendList;
    private int noHouse;
    private int noHpXsqy;
    private int noInsertRecs;
    private int noMessageOptions;
    private int noMoney;
    private int noNewChatGroup;
    private int noNewCircle;
    private int noNewTeam;
    private int noNoteAttention;
    private int noNoteComment;
    private int noNoteOptions;
    private int noNoteRecommend;
    private int noNoteUnit;
    private int noNotes;
    private int noNotice;
    private int noPersonalInviteCode;
    private int noPhone;
    private int noSendXxtMail;
    private int noSpecialMarket;
    private int noStudyArchives;
    private int noSubs;
    private int notefolderIsPrivate;
    private int userType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.bean.ServiceAppConfig$a */
    public class C22112a implements Parcelable.Creator<ServiceAppConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ServiceAppConfig createFromParcel(Parcel in2) {
            return new ServiceAppConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ServiceAppConfig[] newArray(int size) {
            return new ServiceAppConfig[size];
        }
    }

    public ServiceAppConfig(Parcel in2) {
        this.noNewChatGroup = 0;
        this.noNewTeam = 0;
        this.noNewCircle = 0;
        this.noCircle = 0;
        this.noNotes = 0;
        this.noNoteRecommend = 0;
        this.noNotice = 0;
        this.noSubs = 0;
        this.noMoney = 0;
        this.noPhone = 0;
        this.noHouse = 0;
        this.noNoteAttention = 0;
        this.noNoteUnit = 0;
        this.noPersonalInviteCode = 0;
        this.notefolderIsPrivate = 0;
        this.noNoteOptions = 0;
        this.noGroupRecommendList = 0;
        this.noCircleOptions = 0;
        this.noMessageOptions = 0;
        this.noSpecialMarket = 0;
        this.noStudyArchives = 0;
        this.hiddenNote = 0;
        this.hiddenYunpan = 0;
        this.forbidOpenThirdUrl = 0;
        this.noAboutOthers = 0;
        this.noNoteComment = 0;
        this.userType = 1;
        this.forbidContactOthers = 1;
        this.noCommonHomePage = 0;
        this.noSendXxtMail = 0;
        this.noAiStar = -1;
        this.noInsertRecs = 0;
        this.noNewChatGroup = in2.readInt();
        this.noNewTeam = in2.readInt();
        this.noNewCircle = in2.readInt();
        this.noCircle = in2.readInt();
        this.noNotes = in2.readInt();
        this.noNoteRecommend = in2.readInt();
        this.noNotice = in2.readInt();
        this.noSubs = in2.readInt();
        this.noMoney = in2.readInt();
        this.noPhone = in2.readInt();
        this.noHouse = in2.readInt();
        this.noNoteAttention = in2.readInt();
        this.noNoteUnit = in2.readInt();
        this.noPersonalInviteCode = in2.readInt();
        this.notefolderIsPrivate = in2.readInt();
        this.noNoteOptions = in2.readInt();
        this.noGroupRecommendList = in2.readInt();
        this.noCircleOptions = in2.readInt();
        this.noMessageOptions = in2.readInt();
        this.noSpecialMarket = in2.readInt();
        this.noStudyArchives = in2.readInt();
        this.hiddenNote = in2.readInt();
        this.hiddenYunpan = in2.readInt();
        this.forbidOpenThirdUrl = in2.readInt();
        this.noAboutOthers = in2.readInt();
        this.userType = in2.readInt();
        this.noNoteComment = in2.readInt();
        this.forbidContactOthers = in2.readInt();
        this.noCommonHomePage = in2.readInt();
        this.noSendXxtMail = in2.readInt();
        this.hpConfig = (MainPageConfig) in2.readParcelable(MainPageConfig.class.getClassLoader());
        this.noAiStar = in2.readInt();
        this.noInsertRecs = in2.readInt();
        this.noHpXsqy = in2.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static ServiceAppConfig getCurConfig() {
        if (curConfig == null) {
            curConfig = new ServiceAppConfig();
        }
        return curConfig;
    }

    public static void setCurConfig(ServiceAppConfig curConfig2) {
        curConfig = curConfig2;
    }

    public int getForbidContactOthers() {
        return this.forbidContactOthers;
    }

    public int getForbidOpenThirdUrl() {
        return this.forbidOpenThirdUrl;
    }

    public int getHiddenNote() {
        return this.hiddenNote;
    }

    public int getHiddenYunpan() {
        return this.hiddenYunpan;
    }

    public MainPageConfig getHpConfig() {
        return this.hpConfig;
    }

    public int getNoAboutOthers() {
        return this.noAboutOthers;
    }

    public int getNoAiStar() {
        return this.noAiStar;
    }

    public int getNoCircle() {
        return this.noCircle;
    }

    public int getNoCircleOptions() {
        return this.noCircleOptions;
    }

    public int getNoCommonHomePage() {
        return this.noCommonHomePage;
    }

    public int getNoGroupRecommendList() {
        return this.noGroupRecommendList;
    }

    public int getNoHouse() {
        return this.noHouse;
    }

    public int getNoHpXsqy() {
        return this.noHpXsqy;
    }

    public int getNoInsertRecs() {
        return this.noInsertRecs;
    }

    public int getNoMessageOptions() {
        return this.noMessageOptions;
    }

    public int getNoMoney() {
        return this.noMoney;
    }

    public int getNoNewChatGroup() {
        return this.noNewChatGroup;
    }

    public int getNoNewCircle() {
        return this.noNewCircle;
    }

    public int getNoNewTeam() {
        return this.noNewTeam;
    }

    public int getNoNoteAttention() {
        return this.noNoteAttention;
    }

    public int getNoNoteComment() {
        return this.noNoteComment;
    }

    public int getNoNoteOptions() {
        return this.noNoteOptions;
    }

    public int getNoNoteRecommend() {
        return this.noNoteRecommend;
    }

    public int getNoNoteUnit() {
        return this.noNoteUnit;
    }

    public int getNoNotes() {
        return this.noNotes;
    }

    public int getNoNotice() {
        return this.noNotice;
    }

    public int getNoPersonalInviteCode() {
        return this.noPersonalInviteCode;
    }

    public int getNoPhone() {
        return this.noPhone;
    }

    public int getNoSendXxtMail() {
        return this.noSendXxtMail;
    }

    public int getNoSpecialMarket() {
        return this.noSpecialMarket;
    }

    public int getNoStudyArchives() {
        return this.noStudyArchives;
    }

    public int getNoSubs() {
        return this.noSubs;
    }

    public int getNotefolderIsPrivate() {
        return this.notefolderIsPrivate;
    }

    public int getUserType() {
        return this.userType;
    }

    public void setForbidContactOthers(int forbidContactOthers) {
        this.forbidContactOthers = forbidContactOthers;
    }

    public void setForbidOpenThirdUrl(int forbidOpenThirdUrl) {
        this.forbidOpenThirdUrl = forbidOpenThirdUrl;
    }

    public void setHiddenNote(int hiddenNote) {
        this.hiddenNote = hiddenNote;
    }

    public void setHiddenYunpan(int hiddenYunpan) {
        this.hiddenYunpan = hiddenYunpan;
    }

    public void setHpConfig(MainPageConfig hpConfig) {
        this.hpConfig = hpConfig;
    }

    public void setNoAboutOthers(int noAboutOthers) {
        this.noAboutOthers = noAboutOthers;
    }

    public void setNoAiStar(int noAiStar) {
        this.noAiStar = noAiStar;
    }

    public void setNoCircle(int noCircle) {
        this.noCircle = noCircle;
    }

    public void setNoCircleOptions(int noCircleOptions) {
        this.noCircleOptions = noCircleOptions;
    }

    public void setNoCommonHomePage(int noCommonHomePage) {
        this.noCommonHomePage = noCommonHomePage;
    }

    public void setNoGroupRecommendList(int noGroupRecommendList) {
        this.noGroupRecommendList = noGroupRecommendList;
    }

    public void setNoHouse(int noHouse) {
        this.noHouse = noHouse;
    }

    public void setNoHpXsqy(int noHpXsqy) {
        this.noHpXsqy = noHpXsqy;
    }

    public void setNoInsertRecs(int noInsertRecs) {
        this.noInsertRecs = noInsertRecs;
    }

    public void setNoMessageOptions(int noMessageOptions) {
        this.noMessageOptions = noMessageOptions;
    }

    public void setNoMoney(int noMoney) {
        this.noMoney = noMoney;
    }

    public void setNoNewChatGroup(int noNewChatGroup) {
        this.noNewChatGroup = noNewChatGroup;
    }

    public void setNoNewCircle(int noNewCircle) {
        this.noNewCircle = noNewCircle;
    }

    public void setNoNewTeam(int noNewTeam) {
        this.noNewTeam = noNewTeam;
    }

    public void setNoNoteAttention(int noNoteAttention) {
        this.noNoteAttention = noNoteAttention;
    }

    public void setNoNoteComment(int noNoteComment) {
        this.noNoteComment = noNoteComment;
    }

    public void setNoNoteOptions(int noNoteOptions) {
        this.noNoteOptions = noNoteOptions;
    }

    public void setNoNoteRecommend(int noNoteRecommend) {
        this.noNoteRecommend = noNoteRecommend;
    }

    public void setNoNoteUnit(int noNoteUnit) {
        this.noNoteUnit = noNoteUnit;
    }

    public void setNoNotes(int noNotes) {
        this.noNotes = noNotes;
    }

    public void setNoNotice(int noNotice) {
        this.noNotice = noNotice;
    }

    public void setNoPersonalInviteCode(int noPersonalInviteCode) {
        this.noPersonalInviteCode = noPersonalInviteCode;
    }

    public void setNoPhone(int noPhone) {
        this.noPhone = noPhone;
    }

    public void setNoSendXxtMail(int noSendXxtMail) {
        this.noSendXxtMail = noSendXxtMail;
    }

    public void setNoSpecialMarket(int noSpecialMarket) {
        this.noSpecialMarket = noSpecialMarket;
    }

    public void setNoStudyArchives(int noStudyArchives) {
        this.noStudyArchives = noStudyArchives;
    }

    public void setNoSubs(int noSubs) {
        this.noSubs = noSubs;
    }

    public void setNotefolderIsPrivate(int notefolderIsPrivate) {
        this.notefolderIsPrivate = notefolderIsPrivate;
    }

    public void setUserType(int userType) {
        this.userType = userType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.noNewChatGroup);
        dest.writeInt(this.noNewTeam);
        dest.writeInt(this.noNewCircle);
        dest.writeInt(this.noCircle);
        dest.writeInt(this.noNotes);
        dest.writeInt(this.noNoteRecommend);
        dest.writeInt(this.noNotice);
        dest.writeInt(this.noSubs);
        dest.writeInt(this.noMoney);
        dest.writeInt(this.noPhone);
        dest.writeInt(this.noHouse);
        dest.writeInt(this.noNoteAttention);
        dest.writeInt(this.noNoteUnit);
        dest.writeInt(this.noPersonalInviteCode);
        dest.writeInt(this.notefolderIsPrivate);
        dest.writeInt(this.noNoteOptions);
        dest.writeInt(this.noGroupRecommendList);
        dest.writeInt(this.noCircleOptions);
        dest.writeInt(this.noMessageOptions);
        dest.writeInt(this.noSpecialMarket);
        dest.writeInt(this.noStudyArchives);
        dest.writeInt(this.hiddenNote);
        dest.writeInt(this.hiddenYunpan);
        dest.writeInt(this.forbidOpenThirdUrl);
        dest.writeInt(this.noAboutOthers);
        dest.writeInt(this.userType);
        dest.writeInt(this.noNoteComment);
        dest.writeInt(this.forbidContactOthers);
        dest.writeInt(this.noCommonHomePage);
        dest.writeInt(this.noSendXxtMail);
        dest.writeParcelable(this.hpConfig, flags);
        dest.writeInt(this.noAiStar);
        dest.writeInt(this.noInsertRecs);
        dest.writeInt(this.noHpXsqy);
    }

    public ServiceAppConfig() {
        this.noNewChatGroup = 0;
        this.noNewTeam = 0;
        this.noNewCircle = 0;
        this.noCircle = 0;
        this.noNotes = 0;
        this.noNoteRecommend = 0;
        this.noNotice = 0;
        this.noSubs = 0;
        this.noMoney = 0;
        this.noPhone = 0;
        this.noHouse = 0;
        this.noNoteAttention = 0;
        this.noNoteUnit = 0;
        this.noPersonalInviteCode = 0;
        this.notefolderIsPrivate = 0;
        this.noNoteOptions = 0;
        this.noGroupRecommendList = 0;
        this.noCircleOptions = 0;
        this.noMessageOptions = 0;
        this.noSpecialMarket = 0;
        this.noStudyArchives = 0;
        this.hiddenNote = 0;
        this.hiddenYunpan = 0;
        this.forbidOpenThirdUrl = 0;
        this.noAboutOthers = 0;
        this.noNoteComment = 0;
        this.userType = 1;
        this.forbidContactOthers = 1;
        this.noCommonHomePage = 0;
        this.noSendXxtMail = 0;
        this.noAiStar = -1;
        this.noInsertRecs = 0;
    }
}
