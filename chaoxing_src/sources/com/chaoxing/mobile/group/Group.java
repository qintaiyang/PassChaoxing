package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.mobile.group.bean.AdMapBanner;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import java.util.ArrayList;
import java.util.List;
import p1101xw.InterfaceC41489a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Group implements Comparable<Group>, Parcelable {
    public static final Parcelable.Creator<Group> CREATOR = new C13512a();
    private int addTopicNumber;
    private int addTopicNumberOfDay;
    private GroupAnnouncement announcement;
    private int anonymousAddReply;
    private int anonymousAddTopic;
    private int approvalAllowedPersonLimit;
    private int attention;
    private int autoClearStatus;
    private List<AdMapBanner> bannerList;
    private String bbsid;
    private int chatRoomId;
    private int check;
    private List<TopicTagsInfo> circleLabel;
    private int clickMemberCount;
    private CourseGroupClassItem courseTag;
    private String createRealName;
    private long createTime;
    private String createrId;
    private String createrPuid;
    private int ctype;
    private int deptId;
    private long expireTime;
    private List<LearningCommunity> extendItem;
    private int extendType;
    private String extendTypeName;
    private int fid;
    private long folderId;
    private GroupAuth groupAuth;
    private String groupChatId;
    private int groupUnReadMsgCount;
    private int hasRecs;

    /* renamed from: id */
    private String f46445id;
    private String introduce;
    private List<String> introduceImgList;
    private String inviteCode;
    private int isCheck;
    private int isCreater;
    private int isDataTrack;
    private int isFolder;
    private int isShow;
    private int isShowCircleChat;
    private int isShowCircleCloud;
    private int isShowCompanyValue;
    private int isShowPrice;
    private String ispublicName;
    private int joinState;
    private LastTopic lastTopic;
    private long lastUpdateTime;
    private int leastTopicWord;
    private int limitAddMember;
    private int limitQuiteCircle;
    private int limitSetUpCircleManager;
    private int limitTransferCircle;
    private int limitUpdateCircleName;

    @InterfaceC41489a(serialize = false)
    private List<Group> list;
    private int lock_add;
    private String logo;
    private GroupImage logo_img;
    private List<ManagersBean> managers;
    private int maxPersonLimit;
    private int mem_count;
    private int memberShowRank;
    private int memberVisible;
    private String name;
    private long nowTime;
    private int ntopic_Count;
    private int onlyManagerReply;
    private int onlyMgrDeleteTopic;
    private int onlyMgrScore;
    private int onlyMgrShareTopic;
    private int onlyStudentsCourseReply;
    private int order;
    private transient Group parent;
    private String personLimitApplicationUrl;
    private List<String> photoList;
    private int prohibitReplyPasting;
    private int prohibitTopicPasting;
    private String qrcode_img;
    private String rankUrl;
    private int recycleCount;
    private int replyInvitationWord;
    private int replyListOrderType;
    private int replyNeedCheck;
    private int replyNeedCheckCount;
    private ReplySetting replySetting;
    private int replyTopicNumber;
    private String s_memcount;
    private String s_topiccount;
    private String shareUrl;
    private int showActivity;
    private int showChapterDiscussion;
    private int showChatRoom;
    private int showChoiceButton;
    private int showGroupChat;
    private int showManager;
    private int showMemberCount;
    private boolean showPersonLimitTips;
    private int showPic;
    private int showQrcode;
    private int showQrcode_img;
    private int showReplyByClass;
    private int showTopicCount;
    private int showTopicList;
    private int showWordCloud;
    private int sign_ban;
    private long sign_ban_startTime;
    private String sinfo;
    private int sort;
    private int source;
    private int status_join;
    private int stype;

    /* renamed from: top, reason: collision with root package name */
    private int f152671top;
    private int topicIndex;
    private TopicNeedAttachment topicNeedAttachment;
    private int topicNeedCheck;
    private int topicNeedCheckCount;
    private int topic_Count;
    private int updateFlag;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.Group$a */
    public class C13512a implements Parcelable.Creator<Group> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Group createFromParcel(Parcel source) {
            return new Group(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Group[] newArray(int size) {
            return new Group[size];
        }
    }

    public Group() {
        this.f46445id = "";
        this.bbsid = "";
        this.ctype = 1;
        this.chatRoomId = Integer.MIN_VALUE;
        this.isShowPrice = 1;
        this.limitAddMember = 0;
        this.limitQuiteCircle = 0;
        this.limitTransferCircle = 0;
        this.limitUpdateCircleName = 0;
        this.limitSetUpCircleManager = 0;
        this.onlyMgrDeleteTopic = 0;
        this.onlyMgrShareTopic = 0;
        this.showTopicCount = 1;
        this.showMemberCount = 1;
        this.clickMemberCount = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void addS_memcount(int count) {
        if (TextUtils.isEmpty(this.s_memcount)) {
            return;
        }
        try {
            int i11 = (TextUtils.isEmpty(this.s_memcount) ? 0 : Integer.parseInt(this.s_memcount)) + count;
            if (i11 <= 0) {
                this.s_memcount = "";
                return;
            }
            this.s_memcount = i11 + "";
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(Group another) {
        return getSort().compareTo(another.getSort());
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || getClass() != o11.getClass()) {
            return false;
        }
        return TextUtils.equals(this.f46445id, ((Group) o11).f46445id);
    }

    public int getAddTopicNumber() {
        return this.addTopicNumber;
    }

    public int getAddTopicNumberOfDay() {
        return this.addTopicNumberOfDay;
    }

    public GroupAnnouncement getAnnouncement() {
        return this.announcement;
    }

    public int getAnonymousAddReply() {
        return this.anonymousAddReply;
    }

    public int getAnonymousAddTopic() {
        return this.anonymousAddTopic;
    }

    public int getApprovalAllowedPersonLimit() {
        return this.approvalAllowedPersonLimit;
    }

    public int getAttention() {
        return this.attention;
    }

    public int getAutoClearStatus() {
        return this.autoClearStatus;
    }

    public List<AdMapBanner> getBannerList() {
        return this.bannerList;
    }

    public String getBbsid() {
        return this.bbsid;
    }

    public int getChatRoomId() {
        return this.chatRoomId;
    }

    public int getCheck() {
        return this.check;
    }

    public List<TopicTagsInfo> getCircleLabel() {
        return this.circleLabel;
    }

    public int getClickMemberCount() {
        return this.clickMemberCount;
    }

    public CourseGroupClassItem getCourseTag() {
        return this.courseTag;
    }

    public String getCreateRealName() {
        return this.createRealName;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getCreaterId() {
        return this.createrId;
    }

    public String getCreaterPuid() {
        return this.createrPuid;
    }

    public int getCtype() {
        return this.ctype;
    }

    public int getDeptId() {
        return this.deptId;
    }

    public long getExpireTime() {
        return this.expireTime;
    }

    public List<LearningCommunity> getExtendItem() {
        return this.extendItem;
    }

    public int getExtendType() {
        return this.extendType;
    }

    public String getExtendTypeName() {
        return this.extendTypeName;
    }

    public int getFid() {
        return this.fid;
    }

    public long getFolderId() {
        return this.folderId;
    }

    public GroupAuth getGroupAuth() {
        return this.groupAuth;
    }

    public String getGroupChatId() {
        return this.groupChatId;
    }

    public int getGroupUnReadMsgCount() {
        return this.groupUnReadMsgCount;
    }

    public int getHasRecs() {
        return this.hasRecs;
    }

    public String getId() {
        return this.f46445id;
    }

    public String getIntroduce() {
        return this.introduce;
    }

    public List<String> getIntroduceImgList() {
        return this.introduceImgList;
    }

    public String getInviteCode() {
        return this.inviteCode;
    }

    public int getIsCheck() {
        return this.isCheck;
    }

    public int getIsCreater() {
        return this.isCreater;
    }

    public int getIsDataTrack() {
        return this.isDataTrack;
    }

    public int getIsFolder() {
        return this.isFolder;
    }

    public int getIsShow() {
        return this.isShow;
    }

    public int getIsShowCircleChat() {
        return this.isShowCircleChat;
    }

    public int getIsShowCircleCloud() {
        return this.isShowCircleCloud;
    }

    public int getIsShowCompanyValue() {
        return this.isShowCompanyValue;
    }

    public int getIsShowPrice() {
        return this.isShowPrice;
    }

    public String getIspublicName() {
        return this.ispublicName;
    }

    public int getJoinState() {
        return this.joinState;
    }

    public LastTopic getLastTopic() {
        return this.lastTopic;
    }

    public long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public int getLeastTopicWord() {
        return this.leastTopicWord;
    }

    public int getLimitAddMember() {
        return this.limitAddMember;
    }

    public int getLimitQuiteCircle() {
        return this.limitQuiteCircle;
    }

    public int getLimitSetUpCircleManager() {
        return this.limitSetUpCircleManager;
    }

    public int getLimitTransferCircle() {
        return this.limitTransferCircle;
    }

    public int getLimitUpdateCircleName() {
        return this.limitUpdateCircleName;
    }

    public List<Group> getList() {
        if (this.list == null) {
            this.list = new ArrayList();
        }
        return this.list;
    }

    public int getLockAdd() {
        return this.lock_add;
    }

    public String getLogo() {
        return this.logo;
    }

    public GroupImage getLogo_img() {
        return this.logo_img;
    }

    public List<ManagersBean> getManagers() {
        return this.managers;
    }

    public int getMaxPersonLimit() {
        return this.maxPersonLimit;
    }

    public int getMem_count() {
        return this.mem_count;
    }

    public int getMemberShowRank() {
        return this.memberShowRank;
    }

    public int getMemberVisible() {
        return this.memberVisible;
    }

    public String getName() {
        return this.name;
    }

    public long getNowTime() {
        return this.nowTime;
    }

    public int getNtopic_Count() {
        return this.ntopic_Count;
    }

    public int getOnlyManagerReply() {
        return this.onlyManagerReply;
    }

    public int getOnlyMgrDeleteTopic() {
        return this.onlyMgrDeleteTopic;
    }

    public int getOnlyMgrScore() {
        return this.onlyMgrScore;
    }

    public int getOnlyMgrShareTopic() {
        return this.onlyMgrShareTopic;
    }

    public int getOnlyStudentsCourseReply() {
        return this.onlyStudentsCourseReply;
    }

    public int getOrder() {
        return this.order;
    }

    public Group getParent() {
        return this.parent;
    }

    public String getPersonLimitApplicationUrl() {
        return this.personLimitApplicationUrl;
    }

    public List<String> getPhotoList() {
        return this.photoList;
    }

    public int getProhibitReplyPasting() {
        return this.prohibitReplyPasting;
    }

    public int getProhibitTopicPasting() {
        return this.prohibitTopicPasting;
    }

    public String getQrcode_img() {
        return this.qrcode_img;
    }

    public String getRankUrl() {
        return this.rankUrl;
    }

    public int getRecycleCount() {
        return this.recycleCount;
    }

    public int getReplyInvitationWord() {
        return this.replyInvitationWord;
    }

    public int getReplyListOrderType() {
        return this.replyListOrderType;
    }

    public int getReplyNeedCheck() {
        return this.replyNeedCheck;
    }

    public int getReplyNeedCheckCount() {
        return this.replyNeedCheckCount;
    }

    public ReplySetting getReplySetting() {
        return this.replySetting;
    }

    public int getReplyTopicNumber() {
        return this.replyTopicNumber;
    }

    public String getS_memCount() {
        return this.s_memcount;
    }

    public String getS_memCount2() {
        return !TextUtils.isEmpty(this.s_memcount) ? this.s_memcount : "0";
    }

    public String getS_topicCount() {
        return this.s_topiccount;
    }

    public String getS_topicCount2() {
        return !TextUtils.isEmpty(this.s_topiccount) ? this.s_topiccount : "0";
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public int getShowActivity() {
        return this.showActivity;
    }

    public int getShowChapterDiscussion() {
        return this.showChapterDiscussion;
    }

    public int getShowChatRoom() {
        return this.showChatRoom;
    }

    public int getShowChoiceButton() {
        return this.showChoiceButton;
    }

    public int getShowGroupChat() {
        return this.showGroupChat;
    }

    public int getShowManager() {
        return this.showManager;
    }

    public int getShowMemberCount() {
        return this.showMemberCount;
    }

    public int getShowPic() {
        return this.showPic;
    }

    public int getShowQrcode() {
        return this.showQrcode;
    }

    public int getShowQrcode_img() {
        return this.showQrcode_img;
    }

    public int getShowReplyByClass() {
        return this.showReplyByClass;
    }

    public int getShowTopicCount() {
        return this.showTopicCount;
    }

    public int getShowTopicList() {
        return this.showTopicList;
    }

    public int getShowWordCloud() {
        return this.showWordCloud;
    }

    public int getSign_ban() {
        return this.sign_ban;
    }

    public long getSign_ban_startTime() {
        return this.sign_ban_startTime;
    }

    public String getSinfo() {
        return this.sinfo;
    }

    public Integer getSort() {
        return Integer.valueOf(this.sort);
    }

    public int getSource() {
        return this.source;
    }

    public int getStatus_join() {
        return this.status_join;
    }

    public int getStype() {
        return this.stype;
    }

    public int getTop() {
        return this.f152671top;
    }

    public int getTopicIndex() {
        return this.topicIndex;
    }

    public TopicNeedAttachment getTopicNeedAttachment() {
        return this.topicNeedAttachment;
    }

    public int getTopicNeedCheck() {
        return this.topicNeedCheck;
    }

    public int getTopicNeedCheckCount() {
        return this.topicNeedCheckCount;
    }

    public int getTopic_Count() {
        return this.topic_Count;
    }

    public int getUpdateFlag() {
        return this.updateFlag;
    }

    public boolean isShowPersonLimitTips() {
        return this.showPersonLimitTips;
    }

    public void setAddTopicNumber(int addTopicNumber) {
        this.addTopicNumber = addTopicNumber;
    }

    public void setAddTopicNumberOfDay(int addTopicNumberOfDay) {
        this.addTopicNumberOfDay = addTopicNumberOfDay;
    }

    public void setAnnouncement(GroupAnnouncement announcement) {
        this.announcement = announcement;
    }

    public void setAnonymousAddReply(int anonymousAddReply) {
        this.anonymousAddReply = anonymousAddReply;
    }

    public void setAnonymousAddTopic(int anonymousAddTopic) {
        this.anonymousAddTopic = anonymousAddTopic;
    }

    public void setApprovalAllowedPersonLimit(int approvalAllowedPersonLimit) {
        this.approvalAllowedPersonLimit = approvalAllowedPersonLimit;
    }

    public void setAttention(int attention) {
        this.attention = attention;
    }

    public void setAutoClearStatus(int autoClearStatus) {
        this.autoClearStatus = autoClearStatus;
    }

    public void setBannerList(List<AdMapBanner> bannerList) {
        this.bannerList = bannerList;
    }

    public void setBbsid(String bbsid) {
        this.bbsid = bbsid;
    }

    public void setChatRoomId(int chatRoomId) {
        this.chatRoomId = chatRoomId;
    }

    public void setCheck(int check) {
        this.check = check;
    }

    public void setCircleLabel(List<TopicTagsInfo> pCircleLabel) {
        this.circleLabel = pCircleLabel;
    }

    public void setClickMemberCount(int clickMemberCount) {
        this.clickMemberCount = clickMemberCount;
    }

    public void setCourseTag(CourseGroupClassItem courseTag) {
        this.courseTag = courseTag;
    }

    public void setCreateRealName(String createRealName) {
        this.createRealName = createRealName;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setCreaterId(String createrId) {
        this.createrId = createrId;
    }

    public void setCreaterPuid(String createrPuid) {
        this.createrPuid = createrPuid;
    }

    public void setCtype(int ctype) {
        this.ctype = ctype;
    }

    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }

    public void setExpireTime(long expireTime) {
        this.expireTime = expireTime;
    }

    public void setExtendItem(List<LearningCommunity> pExtendItem) {
        this.extendItem = pExtendItem;
    }

    public void setExtendType(int pExtendType) {
        this.extendType = pExtendType;
    }

    public void setExtendTypeName(String pExtendTypeName) {
        this.extendTypeName = pExtendTypeName;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setFolderId(long folderId) {
        this.folderId = folderId;
    }

    public void setGroupAuth(GroupAuth groupAuth) {
        this.groupAuth = groupAuth;
    }

    public void setGroupChatId(String groupChatId) {
        this.groupChatId = groupChatId;
    }

    public void setGroupUnReadMsgCount(int groupUnReadMsgCount) {
        this.groupUnReadMsgCount = groupUnReadMsgCount;
    }

    public void setHasRecs(int hasRecs) {
        this.hasRecs = hasRecs;
    }

    public void setId(String id2) {
        this.f46445id = id2;
    }

    public void setIntroduce(String introduce) {
        this.introduce = introduce;
    }

    public void setIntroduceImgList(List<String> introduceImgList) {
        this.introduceImgList = introduceImgList;
    }

    public void setInviteCode(String inviteCode) {
        this.inviteCode = inviteCode;
    }

    public void setIsCheck(int isCheck) {
        this.isCheck = isCheck;
    }

    public void setIsCreater(int isCreater) {
        this.isCreater = isCreater;
    }

    public void setIsDataTrack(int isDataTrack) {
        this.isDataTrack = isDataTrack;
    }

    public void setIsFolder(int isFolder) {
        this.isFolder = isFolder;
    }

    public void setIsShow(int isShow) {
        this.isShow = isShow;
    }

    public void setIsShowCircleChat(int isShowCircleChat) {
        this.isShowCircleChat = isShowCircleChat;
    }

    public void setIsShowCircleCloud(int isShowCircleCloud) {
        this.isShowCircleCloud = isShowCircleCloud;
    }

    public void setIsShowCompanyValue(int pIsShowCompanyValue) {
        this.isShowCompanyValue = pIsShowCompanyValue;
    }

    public void setIsShowPrice(int isShowPrice) {
        this.isShowPrice = isShowPrice;
    }

    public void setIspublicName(String ispublicName) {
        this.ispublicName = ispublicName;
    }

    public void setJoinState(int joinState) {
        this.joinState = joinState;
    }

    public void setLastTopic(LastTopic lastTopic) {
        this.lastTopic = lastTopic;
    }

    public void setLastUpdateTime(long lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }

    public void setLeastTopicWord(int leastTopicWord) {
        this.leastTopicWord = leastTopicWord;
    }

    public void setLimitAddMember(int limitAddMember) {
        this.limitAddMember = limitAddMember;
    }

    public void setLimitQuiteCircle(int limitQuiteCircle) {
        this.limitQuiteCircle = limitQuiteCircle;
    }

    public void setLimitSetUpCircleManager(int limitSetUpCircleManager) {
        this.limitSetUpCircleManager = limitSetUpCircleManager;
    }

    public void setLimitTransferCircle(int limitTransferCircle) {
        this.limitTransferCircle = limitTransferCircle;
    }

    public void setLimitUpdateCircleName(int limitUpdateCircleName) {
        this.limitUpdateCircleName = limitUpdateCircleName;
    }

    public void setList(List<Group> list) {
        this.list = list;
    }

    public void setLockAdd(int lock_add) {
        this.lock_add = lock_add;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setLogo_img(GroupImage logo_img) {
        this.logo_img = logo_img;
    }

    public void setManagers(List<ManagersBean> managers) {
        this.managers = managers;
    }

    public void setMaxPersonLimit(int maxPersonLimit) {
        this.maxPersonLimit = maxPersonLimit;
    }

    public void setMem_count(int mem_count) {
        this.mem_count = mem_count;
    }

    public void setMemberShowRank(int pMemberShowRank) {
        this.memberShowRank = pMemberShowRank;
    }

    public void setMemberVisible(int memberVisible) {
        this.memberVisible = memberVisible;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNowTime(long nowTime) {
        this.nowTime = nowTime;
    }

    public void setNtopic_Count(int ntopic_Count) {
        this.ntopic_Count = ntopic_Count;
    }

    public void setOnlyManagerReply(int onlyManagerReply) {
        this.onlyManagerReply = onlyManagerReply;
    }

    public void setOnlyMgrDeleteTopic(int onlyMgrDeleteTopic) {
        this.onlyMgrDeleteTopic = onlyMgrDeleteTopic;
    }

    public void setOnlyMgrScore(int pOnlyMgrScore) {
        this.onlyMgrScore = pOnlyMgrScore;
    }

    public void setOnlyMgrShareTopic(int onlyMgrShareTopic) {
        this.onlyMgrShareTopic = onlyMgrShareTopic;
    }

    public void setOnlyStudentsCourseReply(int onlyStudentsCourseReply) {
        this.onlyStudentsCourseReply = onlyStudentsCourseReply;
    }

    public void setOrder(int order) {
        this.order = order;
    }

    public void setParent(Group parent) {
        this.parent = parent;
    }

    public void setPersonLimitApplicationUrl(String personLimitApplicationUrl) {
        this.personLimitApplicationUrl = personLimitApplicationUrl;
    }

    public void setPhotoList(List<String> photoList) {
        this.photoList = photoList;
    }

    public void setProhibitReplyPasting(int prohibitReplyPasting) {
        this.prohibitReplyPasting = prohibitReplyPasting;
    }

    public void setProhibitTopicPasting(int prohibitTopicPasting) {
        this.prohibitTopicPasting = prohibitTopicPasting;
    }

    public void setQrcode_img(String qrcode_img) {
        this.qrcode_img = qrcode_img;
    }

    public void setRankUrl(String rankUrl) {
        this.rankUrl = rankUrl;
    }

    public void setRecycleCount(int recycleCount) {
        this.recycleCount = recycleCount;
    }

    public void setReplyInvitationWord(int replyInvitationWord) {
        this.replyInvitationWord = replyInvitationWord;
    }

    public void setReplyListOrderType(int replyListOrderType) {
        this.replyListOrderType = replyListOrderType;
    }

    public void setReplyNeedCheck(int replyNeedCheck) {
        this.replyNeedCheck = replyNeedCheck;
    }

    public void setReplyNeedCheckCount(int replyNeedCheckCount) {
        this.replyNeedCheckCount = replyNeedCheckCount;
    }

    public void setReplySetting(ReplySetting replySetting) {
        this.replySetting = replySetting;
    }

    public void setReplyTopicNumber(int replyTopicNumber) {
        this.replyTopicNumber = replyTopicNumber;
    }

    public void setS_memCount(String s_memcount) {
        this.s_memcount = s_memcount;
    }

    public void setS_topicCount(String s_topiccount) {
        this.s_topiccount = s_topiccount;
    }

    public void setShareUrl(String shareUrl) {
        this.shareUrl = shareUrl;
    }

    public void setShowActivity(int showActivity) {
        this.showActivity = showActivity;
    }

    public void setShowChapterDiscussion(int showChapterDiscussion) {
        this.showChapterDiscussion = showChapterDiscussion;
    }

    public void setShowChatRoom(int showChatRoom) {
        this.showChatRoom = showChatRoom;
    }

    public void setShowChoiceButton(int showChoiceButton) {
        this.showChoiceButton = showChoiceButton;
    }

    public void setShowGroupChat(int showGroupChat) {
        this.showGroupChat = showGroupChat;
    }

    public void setShowManager(int showManager) {
        this.showManager = showManager;
    }

    public void setShowMemberCount(int showMemberCount) {
        this.showMemberCount = showMemberCount;
    }

    public void setShowPersonLimitTips(boolean showPersonLimitTips) {
        this.showPersonLimitTips = showPersonLimitTips;
    }

    public void setShowPic(int showPic) {
        this.showPic = showPic;
    }

    public void setShowQrcode(int showQrcode) {
        this.showQrcode = showQrcode;
    }

    public void setShowQrcode_img(int showQrcode_img) {
        this.showQrcode_img = showQrcode_img;
    }

    public void setShowReplyByClass(int showReplyByClass) {
        this.showReplyByClass = showReplyByClass;
    }

    public void setShowTopicCount(int showTopicCount) {
        this.showTopicCount = showTopicCount;
    }

    public void setShowTopicList(int pShowTopicList) {
        this.showTopicList = pShowTopicList;
    }

    public void setShowWordCloud(int showWordCloud) {
        this.showWordCloud = showWordCloud;
    }

    public void setSign_ban(int pSign_ban) {
        this.sign_ban = pSign_ban;
    }

    public void setSign_ban_startTime(long pSign_ban_startTime) {
        this.sign_ban_startTime = pSign_ban_startTime;
    }

    public void setSinfo(String sinfo) {
        this.sinfo = sinfo;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public void setSource(int source) {
        this.source = source;
    }

    public void setStatus_join(int status_join) {
        this.status_join = status_join;
    }

    public void setStype(int stype) {
        this.stype = stype;
    }

    public void setTop(int top2) {
        this.f152671top = top2;
    }

    public void setTopicIndex(int topicIndex) {
        this.topicIndex = topicIndex;
    }

    public void setTopicNeedAttachment(TopicNeedAttachment topicNeedAttachment) {
        this.topicNeedAttachment = topicNeedAttachment;
    }

    public void setTopicNeedCheck(int topicNeedCheck) {
        this.topicNeedCheck = topicNeedCheck;
    }

    public void setTopicNeedCheckCount(int topicNeedCheckCount) {
        this.topicNeedCheckCount = topicNeedCheckCount;
    }

    public void setTopic_Count(int topic_Count) {
        this.topic_Count = topic_Count;
    }

    public void setUpdateFlag(int updateFlag) {
        this.updateFlag = updateFlag;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.fid);
        parcel.writeLong(this.createTime);
        parcel.writeString(this.logo);
        parcel.writeParcelable(this.logo_img, i11);
        parcel.writeInt(this.isShow);
        parcel.writeString(this.ispublicName);
        parcel.writeString(this.createRealName);
        parcel.writeLong(this.lastUpdateTime);
        parcel.writeInt(this.topic_Count);
        parcel.writeParcelable(this.groupAuth, i11);
        parcel.writeString(this.f46445id);
        parcel.writeInt(this.mem_count);
        parcel.writeString(this.name);
        parcel.writeString(this.createrId);
        parcel.writeString(this.createrPuid);
        parcel.writeParcelable(this.lastTopic, i11);
        parcel.writeString(this.bbsid);
        parcel.writeList(this.list);
        parcel.writeInt(this.recycleCount);
        parcel.writeInt(this.showTopicList);
        parcel.writeInt(this.extendType);
        parcel.writeString(this.extendTypeName);
        parcel.writeTypedList(this.extendItem);
        parcel.writeInt(this.isShowCompanyValue);
        parcel.writeTypedList(this.circleLabel);
        parcel.writeTypedList(this.bannerList);
        parcel.writeInt(this.sign_ban);
        parcel.writeLong(this.sign_ban_startTime);
        parcel.writeInt(this.status_join);
        parcel.writeInt(this.groupUnReadMsgCount);
        parcel.writeLong(this.nowTime);
        parcel.writeStringList(this.photoList);
        parcel.writeInt(this.f152671top);
        parcel.writeInt(this.source);
        parcel.writeInt(this.joinState);
        parcel.writeInt(this.stype);
        parcel.writeString(this.sinfo);
        parcel.writeInt(this.check);
        parcel.writeLong(this.folderId);
        parcel.writeInt(this.sort);
        parcel.writeInt(this.isFolder);
        parcel.writeInt(this.showQrcode);
        parcel.writeInt(this.memberVisible);
        parcel.writeInt(this.isCheck);
        parcel.writeInt(this.showQrcode_img);
        parcel.writeString(this.qrcode_img);
        parcel.writeString(this.inviteCode);
        parcel.writeLong(this.expireTime);
        parcel.writeString(this.groupChatId);
        parcel.writeInt(this.showActivity);
        parcel.writeInt(this.lock_add);
        parcel.writeInt(this.onlyMgrDeleteTopic);
        parcel.writeInt(this.onlyMgrShareTopic);
        parcel.writeInt(this.replyListOrderType);
        parcel.writeInt(this.attention);
        parcel.writeString(this.shareUrl);
        parcel.writeInt(this.showPic);
        parcel.writeParcelable(this.announcement, i11);
        parcel.writeInt(this.showGroupChat);
        parcel.writeInt(this.ctype);
        parcel.writeInt(this.hasRecs);
        parcel.writeInt(this.deptId);
        parcel.writeInt(this.updateFlag);
        parcel.writeInt(this.topicIndex);
        parcel.writeString(this.introduce);
        parcel.writeInt(this.isCreater);
        parcel.writeInt(this.order);
        parcel.writeString(this.rankUrl);
        parcel.writeStringList(this.introduceImgList);
        parcel.writeInt(this.chatRoomId);
        parcel.writeInt(this.showChatRoom);
        parcel.writeInt(this.autoClearStatus);
        parcel.writeInt(this.topicNeedCheck);
        parcel.writeInt(this.replyNeedCheck);
        parcel.writeInt(this.topicNeedCheckCount);
        parcel.writeInt(this.replyNeedCheckCount);
        parcel.writeInt(this.ntopic_Count);
        parcel.writeInt(this.onlyMgrScore);
        parcel.writeInt(this.isShowCircleChat);
        parcel.writeInt(this.isShowCircleCloud);
        parcel.writeInt(this.isShowPrice);
        parcel.writeTypedList(this.managers);
        parcel.writeInt(this.showManager);
        parcel.writeInt(this.onlyManagerReply);
        parcel.writeInt(this.onlyStudentsCourseReply);
        parcel.writeInt(this.anonymousAddTopic);
        parcel.writeInt(this.anonymousAddReply);
        parcel.writeInt(this.showChapterDiscussion);
        parcel.writeInt(this.showReplyByClass);
        parcel.writeInt(this.prohibitTopicPasting);
        parcel.writeInt(this.prohibitReplyPasting);
        parcel.writeInt(this.leastTopicWord);
        parcel.writeInt(this.addTopicNumber);
        parcel.writeInt(this.addTopicNumberOfDay);
        parcel.writeInt(this.replyInvitationWord);
        parcel.writeInt(this.replyTopicNumber);
        parcel.writeInt(this.showChoiceButton);
        parcel.writeInt(this.memberShowRank);
        parcel.writeInt(this.limitAddMember);
        parcel.writeInt(this.limitQuiteCircle);
        parcel.writeInt(this.limitTransferCircle);
        parcel.writeInt(this.limitUpdateCircleName);
        parcel.writeInt(this.limitSetUpCircleManager);
        parcel.writeParcelable(this.courseTag, i11);
        parcel.writeParcelable(this.replySetting, i11);
        parcel.writeParcelable(this.topicNeedAttachment, i11);
        parcel.writeInt(this.showWordCloud);
        parcel.writeString(this.s_memcount);
        parcel.writeString(this.s_topiccount);
        parcel.writeInt(this.isDataTrack);
        parcel.writeInt(this.showTopicCount);
        parcel.writeInt(this.showMemberCount);
        parcel.writeInt(this.clickMemberCount);
        parcel.writeInt(this.showPersonLimitTips ? 1 : 0);
        parcel.writeString(this.personLimitApplicationUrl);
        parcel.writeInt(this.maxPersonLimit);
        parcel.writeInt(this.approvalAllowedPersonLimit);
    }

    public boolean isShowMemberCount() {
        if (!TextUtils.equals(getS_memCount2(), "0") && this.showMemberCount != 0) {
            return true;
        }
        return false;
    }

    public boolean isShowTopicCount() {
        if (!TextUtils.equals(getS_topicCount2(), "0") && this.showTopicCount != 0) {
            return true;
        }
        return false;
    }

    public void readFromParcel(Parcel source) {
        this.fid = source.readInt();
        this.createTime = source.readLong();
        this.logo = source.readString();
        this.logo_img = (GroupImage) source.readParcelable(GroupImage.class.getClassLoader());
        this.isShow = source.readInt();
        this.ispublicName = source.readString();
        this.createRealName = source.readString();
        this.lastUpdateTime = source.readLong();
        this.topic_Count = source.readInt();
        this.groupAuth = (GroupAuth) source.readParcelable(GroupAuth.class.getClassLoader());
        this.f46445id = source.readString();
        this.mem_count = source.readInt();
        this.name = source.readString();
        this.createrId = source.readString();
        this.createrPuid = source.readString();
        this.lastTopic = (LastTopic) source.readParcelable(LastTopic.class.getClassLoader());
        this.bbsid = source.readString();
        ArrayList arrayList = new ArrayList();
        this.list = arrayList;
        source.readList(arrayList, Group.class.getClassLoader());
        this.recycleCount = source.readInt();
        this.showTopicList = source.readInt();
        this.extendType = source.readInt();
        this.extendTypeName = source.readString();
        this.extendItem = source.createTypedArrayList(LearningCommunity.CREATOR);
        this.isShowCompanyValue = source.readInt();
        this.circleLabel = source.createTypedArrayList(TopicTagsInfo.CREATOR);
        this.bannerList = source.createTypedArrayList(AdMapBanner.CREATOR);
        this.sign_ban = source.readInt();
        this.sign_ban_startTime = source.readLong();
        this.status_join = source.readInt();
        this.groupUnReadMsgCount = source.readInt();
        this.nowTime = source.readLong();
        this.photoList = source.createStringArrayList();
        this.f152671top = source.readInt();
        this.source = source.readInt();
        this.joinState = source.readInt();
        this.stype = source.readInt();
        this.sinfo = source.readString();
        this.check = source.readInt();
        this.folderId = source.readLong();
        this.sort = source.readInt();
        this.isFolder = source.readInt();
        this.showQrcode = source.readInt();
        this.memberVisible = source.readInt();
        this.isCheck = source.readInt();
        this.showQrcode_img = source.readInt();
        this.qrcode_img = source.readString();
        this.inviteCode = source.readString();
        this.expireTime = source.readLong();
        this.groupChatId = source.readString();
        this.showActivity = source.readInt();
        this.lock_add = source.readInt();
        this.onlyMgrDeleteTopic = source.readInt();
        this.onlyMgrShareTopic = source.readInt();
        this.replyListOrderType = source.readInt();
        this.attention = source.readInt();
        this.shareUrl = source.readString();
        this.showPic = source.readInt();
        this.announcement = (GroupAnnouncement) source.readParcelable(GroupAnnouncement.class.getClassLoader());
        this.showGroupChat = source.readInt();
        this.ctype = source.readInt();
        this.hasRecs = source.readInt();
        this.deptId = source.readInt();
        this.updateFlag = source.readInt();
        this.topicIndex = source.readInt();
        this.introduce = source.readString();
        this.isCreater = source.readInt();
        this.order = source.readInt();
        this.rankUrl = source.readString();
        this.introduceImgList = source.createStringArrayList();
        this.chatRoomId = source.readInt();
        this.showChatRoom = source.readInt();
        this.autoClearStatus = source.readInt();
        this.topicNeedCheck = source.readInt();
        this.replyNeedCheck = source.readInt();
        this.topicNeedCheckCount = source.readInt();
        this.replyNeedCheckCount = source.readInt();
        this.ntopic_Count = source.readInt();
        this.onlyMgrScore = source.readInt();
        this.isShowCircleChat = source.readInt();
        this.isShowCircleCloud = source.readInt();
        this.isShowPrice = source.readInt();
        this.managers = source.createTypedArrayList(ManagersBean.CREATOR);
        this.showManager = source.readInt();
        this.onlyManagerReply = source.readInt();
        this.onlyStudentsCourseReply = source.readInt();
        this.anonymousAddTopic = source.readInt();
        this.anonymousAddReply = source.readInt();
        this.showChapterDiscussion = source.readInt();
        this.showReplyByClass = source.readInt();
        this.prohibitTopicPasting = source.readInt();
        this.prohibitReplyPasting = source.readInt();
        this.leastTopicWord = source.readInt();
        this.addTopicNumber = source.readInt();
        this.addTopicNumberOfDay = source.readInt();
        this.replyInvitationWord = source.readInt();
        this.replyTopicNumber = source.readInt();
        this.showChoiceButton = source.readInt();
        this.memberShowRank = source.readInt();
        this.limitAddMember = source.readInt();
        this.limitQuiteCircle = source.readInt();
        this.limitTransferCircle = source.readInt();
        this.limitUpdateCircleName = source.readInt();
        this.limitSetUpCircleManager = source.readInt();
        this.courseTag = (CourseGroupClassItem) source.readParcelable(CourseGroupClassItem.class.getClassLoader());
        this.replySetting = (ReplySetting) source.readParcelable(ReplySetting.class.getClassLoader());
        this.topicNeedAttachment = (TopicNeedAttachment) source.readParcelable(TopicNeedAttachment.class.getClassLoader());
        this.showWordCloud = source.readInt();
        this.s_memcount = source.readString();
        this.s_topiccount = source.readString();
        this.isDataTrack = source.readInt();
        this.showTopicCount = source.readInt();
        this.showMemberCount = source.readInt();
        this.clickMemberCount = source.readInt();
        boolean z11 = true;
        if (source.readInt() != 1) {
            z11 = false;
        }
        this.showPersonLimitTips = z11;
        this.personLimitApplicationUrl = source.readString();
        this.maxPersonLimit = source.readInt();
        this.approvalAllowedPersonLimit = source.readInt();
    }

    public Group(Parcel in2) {
        this.f46445id = "";
        this.bbsid = "";
        this.ctype = 1;
        this.chatRoomId = Integer.MIN_VALUE;
        this.isShowPrice = 1;
        this.limitAddMember = 0;
        this.limitQuiteCircle = 0;
        this.limitTransferCircle = 0;
        this.limitUpdateCircleName = 0;
        this.limitSetUpCircleManager = 0;
        this.onlyMgrDeleteTopic = 0;
        this.onlyMgrShareTopic = 0;
        this.showTopicCount = 1;
        this.showMemberCount = 1;
        this.clickMemberCount = 1;
        this.fid = in2.readInt();
        this.createTime = in2.readLong();
        this.logo = in2.readString();
        this.logo_img = (GroupImage) in2.readParcelable(GroupImage.class.getClassLoader());
        this.isShow = in2.readInt();
        this.ispublicName = in2.readString();
        this.createRealName = in2.readString();
        this.lastUpdateTime = in2.readLong();
        this.topic_Count = in2.readInt();
        this.groupAuth = (GroupAuth) in2.readParcelable(GroupAuth.class.getClassLoader());
        this.f46445id = in2.readString();
        this.mem_count = in2.readInt();
        this.name = in2.readString();
        this.createrId = in2.readString();
        this.createrPuid = in2.readString();
        this.lastTopic = (LastTopic) in2.readParcelable(LastTopic.class.getClassLoader());
        this.bbsid = in2.readString();
        ArrayList arrayList = new ArrayList();
        this.list = arrayList;
        in2.readList(arrayList, Group.class.getClassLoader());
        this.recycleCount = in2.readInt();
        this.showTopicList = in2.readInt();
        this.extendType = in2.readInt();
        this.extendTypeName = in2.readString();
        this.extendItem = in2.createTypedArrayList(LearningCommunity.CREATOR);
        this.isShowCompanyValue = in2.readInt();
        this.circleLabel = in2.createTypedArrayList(TopicTagsInfo.CREATOR);
        this.bannerList = in2.createTypedArrayList(AdMapBanner.CREATOR);
        this.sign_ban = in2.readInt();
        this.sign_ban_startTime = in2.readLong();
        this.status_join = in2.readInt();
        this.groupUnReadMsgCount = in2.readInt();
        this.nowTime = in2.readLong();
        this.photoList = in2.createStringArrayList();
        this.f152671top = in2.readInt();
        this.source = in2.readInt();
        this.joinState = in2.readInt();
        this.stype = in2.readInt();
        this.sinfo = in2.readString();
        this.check = in2.readInt();
        this.folderId = in2.readLong();
        this.sort = in2.readInt();
        this.isFolder = in2.readInt();
        this.showQrcode = in2.readInt();
        this.memberVisible = in2.readInt();
        this.isCheck = in2.readInt();
        this.showQrcode_img = in2.readInt();
        this.qrcode_img = in2.readString();
        this.inviteCode = in2.readString();
        this.expireTime = in2.readLong();
        this.groupChatId = in2.readString();
        this.showActivity = in2.readInt();
        this.lock_add = in2.readInt();
        this.onlyMgrDeleteTopic = in2.readInt();
        this.onlyMgrShareTopic = in2.readInt();
        this.replyListOrderType = in2.readInt();
        this.attention = in2.readInt();
        this.shareUrl = in2.readString();
        this.showPic = in2.readInt();
        this.announcement = (GroupAnnouncement) in2.readParcelable(GroupAnnouncement.class.getClassLoader());
        this.showGroupChat = in2.readInt();
        this.ctype = in2.readInt();
        this.hasRecs = in2.readInt();
        this.deptId = in2.readInt();
        this.updateFlag = in2.readInt();
        this.topicIndex = in2.readInt();
        this.introduce = in2.readString();
        this.isCreater = in2.readInt();
        this.order = in2.readInt();
        this.rankUrl = in2.readString();
        this.introduceImgList = in2.createStringArrayList();
        this.chatRoomId = in2.readInt();
        this.showChatRoom = in2.readInt();
        this.autoClearStatus = in2.readInt();
        this.topicNeedCheck = in2.readInt();
        this.replyNeedCheck = in2.readInt();
        this.topicNeedCheckCount = in2.readInt();
        this.replyNeedCheckCount = in2.readInt();
        this.ntopic_Count = in2.readInt();
        this.onlyMgrScore = in2.readInt();
        this.isShowCircleChat = in2.readInt();
        this.isShowCircleCloud = in2.readInt();
        this.isShowPrice = in2.readInt();
        this.managers = in2.createTypedArrayList(ManagersBean.CREATOR);
        this.showManager = in2.readInt();
        this.onlyManagerReply = in2.readInt();
        this.onlyStudentsCourseReply = in2.readInt();
        this.anonymousAddTopic = in2.readInt();
        this.anonymousAddReply = in2.readInt();
        this.showChapterDiscussion = in2.readInt();
        this.showReplyByClass = in2.readInt();
        this.prohibitTopicPasting = in2.readInt();
        this.prohibitReplyPasting = in2.readInt();
        this.leastTopicWord = in2.readInt();
        this.addTopicNumber = in2.readInt();
        this.addTopicNumberOfDay = in2.readInt();
        this.replyInvitationWord = in2.readInt();
        this.replyTopicNumber = in2.readInt();
        this.showChoiceButton = in2.readInt();
        this.memberShowRank = in2.readInt();
        this.limitAddMember = in2.readInt();
        this.limitQuiteCircle = in2.readInt();
        this.limitTransferCircle = in2.readInt();
        this.limitUpdateCircleName = in2.readInt();
        this.limitSetUpCircleManager = in2.readInt();
        this.courseTag = (CourseGroupClassItem) in2.readParcelable(CourseGroupClassItem.class.getClassLoader());
        this.replySetting = (ReplySetting) in2.readParcelable(ReplySetting.class.getClassLoader());
        this.topicNeedAttachment = (TopicNeedAttachment) in2.readParcelable(TopicNeedAttachment.class.getClassLoader());
        this.showWordCloud = in2.readInt();
        this.s_memcount = in2.readString();
        this.s_topiccount = in2.readString();
        this.isDataTrack = in2.readInt();
        this.showTopicCount = in2.readInt();
        this.showMemberCount = in2.readInt();
        this.clickMemberCount = in2.readInt();
        this.showPersonLimitTips = in2.readInt() == 1;
        this.personLimitApplicationUrl = in2.readString();
        this.maxPersonLimit = in2.readInt();
        this.approvalAllowedPersonLimit = in2.readInt();
    }
}
