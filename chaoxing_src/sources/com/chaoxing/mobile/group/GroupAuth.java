package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupAuth implements Parcelable {
    public static final Parcelable.Creator<GroupAuth> CREATOR = new C13518a();
    private int addData;
    private int addDataFolder;
    private int addLebel;
    private int addManager;
    private int addMem;
    private int addTopicFolder;
    private int anonymousAddReply;
    private int anonymousAddTopic;
    private int batchOperation;
    private int delData;
    private int delDataFolder;
    private int delMem;
    private int delTopicFolder;
    private int dismiss;
    private String examEnc;
    private int groupChat;
    private int isShowCircleChatButton;
    private int isShowCircleCloudButton;
    private int isShowCompanyButton;
    private int isShowPriceButton;
    private int join;
    private int memberShowRank;
    private int memberShowRankSet;
    private int modifyDataFolder;
    private int modifyExpose;
    private int modifyName;
    private int modifyShowPic;
    private int modifyTopicFolder;
    private int modifyVisibleState;
    private int onlyMgrScoreSet;
    private int quit;
    private int sendNotice;
    private int showActivityManage;
    private int showActivitySet;
    private int showAnnouncement;
    private int showAttentionSet;
    private int showAutoClearStatus;
    private int showBarcode;
    private int showChatRoomSet;
    private int showCircleSet;
    private int showCmem;
    private int showDataFolder;
    private int showDelReason;
    private int showForward;
    private int showGroupChat;
    private int showGroupChatSet;
    private int showGroupSquareSet;
    private int showLockAddSet;
    private int showManager;
    private int showManagerIdentitySet;
    private int showNeedDelReasonSet;
    private int showNotice;
    private int showOnlyManagerReplySet;
    private int showOnlyMgrDeleteTopicSet;
    private int showOnlyMgrShareTopicSet;
    private int showRank;
    private int showRank2;
    private int showRecycleBin;
    private int showReplyByClass;
    private int showReplyListOrderType;
    private int showReplyNeedCheck;
    private int showSignbanSet;
    private int showSpeechSet;
    private int showTopicCheck;
    private int showTopicNeedCheck;
    private int showTransferSet;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.GroupAuth$a */
    public class C13518a implements Parcelable.Creator<GroupAuth> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupAuth createFromParcel(Parcel source) {
            return new GroupAuth(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupAuth[] newArray(int size) {
            return new GroupAuth[size];
        }
    }

    public GroupAuth() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GroupAuth(Parcel in2) {
        this.join = in2.readInt();
        this.quit = in2.readInt();
        this.addMem = in2.readInt();
        this.delMem = in2.readInt();
        this.modifyExpose = in2.readInt();
        this.modifyName = in2.readInt();
        this.showBarcode = in2.readInt();
        this.dismiss = in2.readInt();
        this.addManager = in2.readInt();
        this.modifyVisibleState = in2.readInt();
        this.groupChat = in2.readInt();
        this.sendNotice = in2.readInt();
        this.addTopicFolder = in2.readInt();
        this.delTopicFolder = in2.readInt();
        this.showActivitySet = in2.readInt();
        this.modifyTopicFolder = in2.readInt();
        this.showLockAddSet = in2.readInt();
        this.showOnlyMgrDeleteTopicSet = in2.readInt();
        this.addDataFolder = in2.readInt();
        this.delDataFolder = in2.readInt();
        this.modifyDataFolder = in2.readInt();
        this.addData = in2.readInt();
        this.delData = in2.readInt();
        this.showAnnouncement = in2.readInt();
        this.showDataFolder = in2.readInt();
        this.showCmem = in2.readInt();
        this.showGroupChat = in2.readInt();
        this.showNotice = in2.readInt();
        this.showAttentionSet = in2.readInt();
        this.showGroupChatSet = in2.readInt();
        this.modifyShowPic = in2.readInt();
        this.showActivityManage = in2.readInt();
        this.showRank = in2.readInt();
        this.showRank2 = in2.readInt();
        this.showForward = in2.readInt();
        this.showChatRoomSet = in2.readInt();
        this.showAutoClearStatus = in2.readInt();
        this.examEnc = in2.readString();
        this.showTopicNeedCheck = in2.readInt();
        this.memberShowRankSet = in2.readInt();
        this.memberShowRank = in2.readInt();
        this.showTopicCheck = in2.readInt();
        this.batchOperation = in2.readInt();
        this.onlyMgrScoreSet = in2.readInt();
        this.showReplyListOrderType = in2.readInt();
        this.showSignbanSet = in2.readInt();
        this.showRecycleBin = in2.readInt();
        this.isShowCompanyButton = in2.readInt();
        this.addLebel = in2.readInt();
        this.isShowCircleCloudButton = in2.readInt();
        this.isShowCircleChatButton = in2.readInt();
        this.anonymousAddTopic = in2.readInt();
        this.anonymousAddReply = in2.readInt();
        this.showReplyByClass = in2.readInt();
        this.showDelReason = in2.readInt();
        this.showManager = in2.readInt();
        this.showManagerIdentitySet = in2.readInt();
        this.showCircleSet = in2.readInt();
        this.showOnlyManagerReplySet = in2.readInt();
        this.showNeedDelReasonSet = in2.readInt();
        this.showSpeechSet = in2.readInt();
        this.showTransferSet = in2.readInt();
        this.showGroupSquareSet = in2.readInt();
        this.showReplyNeedCheck = in2.readInt();
        this.showOnlyMgrShareTopicSet = in2.readInt();
        this.isShowPriceButton = in2.readInt();
    }

    public int getAddData() {
        return this.addData;
    }

    public int getAddDataFolder() {
        return this.addDataFolder;
    }

    public int getAddLebel() {
        return this.addLebel;
    }

    public int getAddManager() {
        return this.addManager;
    }

    public int getAddMem() {
        return this.addMem;
    }

    public int getAddTopicFolder() {
        return this.addTopicFolder;
    }

    public int getAnonymousAddReply() {
        return this.anonymousAddReply;
    }

    public int getAnonymousAddTopic() {
        return this.anonymousAddTopic;
    }

    public int getBatchOperation() {
        return this.batchOperation;
    }

    public int getDelData() {
        return this.delData;
    }

    public int getDelDataFolder() {
        return this.delDataFolder;
    }

    public int getDelMem() {
        return this.delMem;
    }

    public int getDelTopicFolder() {
        return this.delTopicFolder;
    }

    public int getDismiss() {
        return this.dismiss;
    }

    public String getExamEnc() {
        return this.examEnc;
    }

    public int getGroupChat() {
        return this.groupChat;
    }

    public int getIsShowCircleChatButton() {
        return this.isShowCircleChatButton;
    }

    public int getIsShowCircleCloudButton() {
        return this.isShowCircleCloudButton;
    }

    public int getIsShowCompanyButton() {
        return this.isShowCompanyButton;
    }

    public int getIsShowPriceButton() {
        return this.isShowPriceButton;
    }

    public int getJoin() {
        return this.join;
    }

    public int getMemberShowRank() {
        return this.memberShowRank;
    }

    public int getMemberShowRankSet() {
        return this.memberShowRankSet;
    }

    public int getModifyDataFolder() {
        return this.modifyDataFolder;
    }

    public int getModifyExpose() {
        return this.modifyExpose;
    }

    public int getModifyName() {
        return this.modifyName;
    }

    public int getModifyShowPic() {
        return this.modifyShowPic;
    }

    public int getModifyTopicFolder() {
        return this.modifyTopicFolder;
    }

    public int getModifyVisibleState() {
        return this.modifyVisibleState;
    }

    public int getOnlyMgrScoreSet() {
        return this.onlyMgrScoreSet;
    }

    public int getQuit() {
        return this.quit;
    }

    public int getSendNotice() {
        return this.sendNotice;
    }

    public int getShowActivityManage() {
        return this.showActivityManage;
    }

    public int getShowActivitySet() {
        return this.showActivitySet;
    }

    public int getShowAnnouncement() {
        return this.showAnnouncement;
    }

    public int getShowAttentionSet() {
        return this.showAttentionSet;
    }

    public int getShowAutoClearStatus() {
        return this.showAutoClearStatus;
    }

    public int getShowBarcode() {
        return this.showBarcode;
    }

    public int getShowChatRoomSet() {
        return this.showChatRoomSet;
    }

    public int getShowCircleSet() {
        return this.showCircleSet;
    }

    public int getShowCmem() {
        return this.showCmem;
    }

    public int getShowDataFolder() {
        return this.showDataFolder;
    }

    public int getShowDelReason() {
        return this.showDelReason;
    }

    public int getShowForward() {
        return this.showForward;
    }

    public int getShowGroupChat() {
        return this.showGroupChat;
    }

    public int getShowGroupChatSet() {
        return this.showGroupChatSet;
    }

    public int getShowGroupSquareSet() {
        return this.showGroupSquareSet;
    }

    public int getShowLockAddSet() {
        return this.showLockAddSet;
    }

    public int getShowManager() {
        return this.showManager;
    }

    public int getShowManagerIdentitySet() {
        return this.showManagerIdentitySet;
    }

    public int getShowNeedDelReasonSet() {
        return this.showNeedDelReasonSet;
    }

    public int getShowNotice() {
        return this.showNotice;
    }

    public int getShowOnlyManagerReplySet() {
        return this.showOnlyManagerReplySet;
    }

    public int getShowOnlyMgrDeleteTopicSet() {
        return this.showOnlyMgrDeleteTopicSet;
    }

    public int getShowOnlyMgrShareTopicSet() {
        return this.showOnlyMgrShareTopicSet;
    }

    public int getShowRank() {
        return this.showRank;
    }

    public int getShowRank2() {
        return this.showRank2;
    }

    public int getShowRecycleBin() {
        return this.showRecycleBin;
    }

    public int getShowReplyByClass() {
        return this.showReplyByClass;
    }

    public int getShowReplyListOrderType() {
        return this.showReplyListOrderType;
    }

    public int getShowReplyNeedCheck() {
        return this.showReplyNeedCheck;
    }

    public int getShowSignbanSet() {
        return this.showSignbanSet;
    }

    public int getShowSpeechSet() {
        return this.showSpeechSet;
    }

    public int getShowTopicCheck() {
        return this.showTopicCheck;
    }

    public int getShowTopicNeedCheck() {
        return this.showTopicNeedCheck;
    }

    public int getShowTransferSet() {
        return this.showTransferSet;
    }

    public void setAddData(int addData) {
        this.addData = addData;
    }

    public void setAddDataFolder(int addDataFolder) {
        this.addDataFolder = addDataFolder;
    }

    public void setAddLebel(int pAddLebel) {
        this.addLebel = pAddLebel;
    }

    public void setAddManager(int addManager) {
        this.addManager = addManager;
    }

    public void setAddMem(int addMem) {
        this.addMem = addMem;
    }

    public void setAddTopicFolder(int addTopicFolder) {
        this.addTopicFolder = addTopicFolder;
    }

    public void setAnonymousAddReply(int anonymousAddReply) {
        this.anonymousAddReply = anonymousAddReply;
    }

    public void setAnonymousAddTopic(int anonymousAddTopic) {
        this.anonymousAddTopic = anonymousAddTopic;
    }

    public void setBatchOperation(int batchOperation) {
        this.batchOperation = batchOperation;
    }

    public void setDelData(int delData) {
        this.delData = delData;
    }

    public void setDelDataFolder(int delDataFolder) {
        this.delDataFolder = delDataFolder;
    }

    public void setDelMem(int delMem) {
        this.delMem = delMem;
    }

    public void setDelTopicFolder(int delTopicFolder) {
        this.delTopicFolder = delTopicFolder;
    }

    public void setDismiss(int dismiss) {
        this.dismiss = dismiss;
    }

    public void setExamEnc(String examEnc) {
        this.examEnc = examEnc;
    }

    public void setGroupChat(int groupChat) {
        this.groupChat = groupChat;
    }

    public void setIsShowCircleChatButton(int isShowCircleChatButton) {
        this.isShowCircleChatButton = isShowCircleChatButton;
    }

    public void setIsShowCircleCloudButton(int isShowCircleCloudButton) {
        this.isShowCircleCloudButton = isShowCircleCloudButton;
    }

    public void setIsShowCompanyButton(int pIsShowCompanyButton) {
        this.isShowCompanyButton = pIsShowCompanyButton;
    }

    public void setIsShowPriceButton(int isShowPriceButton) {
        this.isShowPriceButton = isShowPriceButton;
    }

    public void setJoin(int join) {
        this.join = join;
    }

    public void setMemberShowRank(int pMemberShowRank) {
        this.memberShowRank = pMemberShowRank;
    }

    public void setMemberShowRankSet(int pMemberShowRankSet) {
        this.memberShowRankSet = pMemberShowRankSet;
    }

    public void setModifyDataFolder(int modifyDataFolder) {
        this.modifyDataFolder = modifyDataFolder;
    }

    public void setModifyExpose(int modifyExpose) {
        this.modifyExpose = modifyExpose;
    }

    public void setModifyName(int modifyName) {
        this.modifyName = modifyName;
    }

    public void setModifyShowPic(int modifyShowPic) {
        this.modifyShowPic = modifyShowPic;
    }

    public void setModifyTopicFolder(int modifyTopicFolder) {
        this.modifyTopicFolder = modifyTopicFolder;
    }

    public void setModifyVisibleState(int modifyVisibleState) {
        this.modifyVisibleState = modifyVisibleState;
    }

    public void setOnlyMgrScoreSet(int pOnlyMgrScoreSet) {
        this.onlyMgrScoreSet = pOnlyMgrScoreSet;
    }

    public void setQuit(int quit) {
        this.quit = quit;
    }

    public void setSendNotice(int sendNotice) {
        this.sendNotice = sendNotice;
    }

    public void setShowActivityManage(int showActivityManage) {
        this.showActivityManage = showActivityManage;
    }

    public void setShowActivitySet(int showActivitySet) {
        this.showActivitySet = showActivitySet;
    }

    public void setShowAnnouncement(int showAnnouncement) {
        this.showAnnouncement = showAnnouncement;
    }

    public void setShowAttentionSet(int showAttentionSet) {
        this.showAttentionSet = showAttentionSet;
    }

    public void setShowAutoClearStatus(int showAutoClearStatus) {
        this.showAutoClearStatus = showAutoClearStatus;
    }

    public void setShowBarcode(int showBarcode) {
        this.showBarcode = showBarcode;
    }

    public void setShowChatRoomSet(int showChatRoomSet) {
        this.showChatRoomSet = showChatRoomSet;
    }

    public void setShowCircleSet(int showCircleSet) {
        this.showCircleSet = showCircleSet;
    }

    public void setShowCmem(int showCmem) {
        this.showCmem = showCmem;
    }

    public void setShowDataFolder(int showDataFolder) {
        this.showDataFolder = showDataFolder;
    }

    public void setShowDelReason(int showDelReason) {
        this.showDelReason = showDelReason;
    }

    public void setShowForward(int showForward) {
        this.showForward = showForward;
    }

    public void setShowGroupChat(int showGroupChat) {
        this.showGroupChat = showGroupChat;
    }

    public void setShowGroupChatSet(int showGroupChatSet) {
        this.showGroupChatSet = showGroupChatSet;
    }

    public void setShowGroupSquareSet(int showGroupSquareSet) {
        this.showGroupSquareSet = showGroupSquareSet;
    }

    public void setShowLockAddSet(int showLockAddSet) {
        this.showLockAddSet = showLockAddSet;
    }

    public void setShowManager(int showManager) {
        this.showManager = showManager;
    }

    public void setShowManagerIdentitySet(int showManagerIdentitySet) {
        this.showManagerIdentitySet = showManagerIdentitySet;
    }

    public void setShowNeedDelReasonSet(int showNeedDelReasonSet) {
        this.showNeedDelReasonSet = showNeedDelReasonSet;
    }

    public void setShowNotice(int showNotice) {
        this.showNotice = showNotice;
    }

    public void setShowOnlyManagerReplySet(int showOnlyManagerReplySet) {
        this.showOnlyManagerReplySet = showOnlyManagerReplySet;
    }

    public void setShowOnlyMgrDeleteTopicSet(int showOnlyMgrDeleteTopicSet) {
        this.showOnlyMgrDeleteTopicSet = showOnlyMgrDeleteTopicSet;
    }

    public void setShowOnlyMgrShareTopicSet(int showOnlyMgrShareTopicSet) {
        this.showOnlyMgrShareTopicSet = showOnlyMgrShareTopicSet;
    }

    public void setShowRank(int showRank) {
        this.showRank = showRank;
    }

    public void setShowRank2(int showRank2) {
        this.showRank2 = showRank2;
    }

    public void setShowRecycleBin(int showRecycleBin) {
        this.showRecycleBin = showRecycleBin;
    }

    public void setShowReplyByClass(int showReplyByClass) {
        this.showReplyByClass = showReplyByClass;
    }

    public void setShowReplyNeedCheck(int showReplyNeedCheck) {
        this.showReplyNeedCheck = showReplyNeedCheck;
    }

    public void setShowSignbanSet(int pShowSignbanSet) {
        this.showSignbanSet = pShowSignbanSet;
    }

    public void setShowSpeechSet(int showSpeechSet) {
        this.showSpeechSet = showSpeechSet;
    }

    public void setShowTopicCheck(int showTopicCheck) {
        this.showTopicCheck = showTopicCheck;
    }

    public void setShowTopicNeedCheck(int showTopicNeedCheck) {
        this.showTopicNeedCheck = showTopicNeedCheck;
    }

    public void setShowTransferSet(int showTransferSet) {
        this.showTransferSet = showTransferSet;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.join);
        dest.writeInt(this.quit);
        dest.writeInt(this.addMem);
        dest.writeInt(this.delMem);
        dest.writeInt(this.modifyExpose);
        dest.writeInt(this.modifyName);
        dest.writeInt(this.showBarcode);
        dest.writeInt(this.dismiss);
        dest.writeInt(this.addManager);
        dest.writeInt(this.modifyVisibleState);
        dest.writeInt(this.groupChat);
        dest.writeInt(this.sendNotice);
        dest.writeInt(this.addTopicFolder);
        dest.writeInt(this.delTopicFolder);
        dest.writeInt(this.showActivitySet);
        dest.writeInt(this.modifyTopicFolder);
        dest.writeInt(this.showLockAddSet);
        dest.writeInt(this.showOnlyMgrDeleteTopicSet);
        dest.writeInt(this.addDataFolder);
        dest.writeInt(this.delDataFolder);
        dest.writeInt(this.modifyDataFolder);
        dest.writeInt(this.addData);
        dest.writeInt(this.delData);
        dest.writeInt(this.showAnnouncement);
        dest.writeInt(this.showDataFolder);
        dest.writeInt(this.showCmem);
        dest.writeInt(this.showGroupChat);
        dest.writeInt(this.showNotice);
        dest.writeInt(this.showAttentionSet);
        dest.writeInt(this.showGroupChatSet);
        dest.writeInt(this.modifyShowPic);
        dest.writeInt(this.showActivityManage);
        dest.writeInt(this.showRank);
        dest.writeInt(this.showRank2);
        dest.writeInt(this.showForward);
        dest.writeInt(this.showChatRoomSet);
        dest.writeInt(this.showAutoClearStatus);
        dest.writeString(this.examEnc);
        dest.writeInt(this.showTopicNeedCheck);
        dest.writeInt(this.memberShowRankSet);
        dest.writeInt(this.memberShowRank);
        dest.writeInt(this.showTopicCheck);
        dest.writeInt(this.batchOperation);
        dest.writeInt(this.onlyMgrScoreSet);
        dest.writeInt(this.showReplyListOrderType);
        dest.writeInt(this.showSignbanSet);
        dest.writeInt(this.showRecycleBin);
        dest.writeInt(this.isShowCompanyButton);
        dest.writeInt(this.addLebel);
        dest.writeInt(this.isShowCircleCloudButton);
        dest.writeInt(this.isShowCircleChatButton);
        dest.writeInt(this.anonymousAddTopic);
        dest.writeInt(this.anonymousAddReply);
        dest.writeInt(this.showReplyByClass);
        dest.writeInt(this.showDelReason);
        dest.writeInt(this.showManager);
        dest.writeInt(this.showManagerIdentitySet);
        dest.writeInt(this.showCircleSet);
        dest.writeInt(this.showOnlyManagerReplySet);
        dest.writeInt(this.showNeedDelReasonSet);
        dest.writeInt(this.showSpeechSet);
        dest.writeInt(this.showTransferSet);
        dest.writeInt(this.showGroupSquareSet);
        dest.writeInt(this.showReplyNeedCheck);
        dest.writeInt(this.showOnlyMgrShareTopicSet);
        dest.writeInt(this.isShowPriceButton);
    }

    public void readFromParcel(Parcel source) {
        this.join = source.readInt();
        this.quit = source.readInt();
        this.addMem = source.readInt();
        this.delMem = source.readInt();
        this.modifyExpose = source.readInt();
        this.modifyName = source.readInt();
        this.showBarcode = source.readInt();
        this.dismiss = source.readInt();
        this.addManager = source.readInt();
        this.modifyVisibleState = source.readInt();
        this.groupChat = source.readInt();
        this.sendNotice = source.readInt();
        this.addTopicFolder = source.readInt();
        this.delTopicFolder = source.readInt();
        this.showActivitySet = source.readInt();
        this.modifyTopicFolder = source.readInt();
        this.showLockAddSet = source.readInt();
        this.showOnlyMgrDeleteTopicSet = source.readInt();
        this.addDataFolder = source.readInt();
        this.delDataFolder = source.readInt();
        this.modifyDataFolder = source.readInt();
        this.addData = source.readInt();
        this.delData = source.readInt();
        this.showAnnouncement = source.readInt();
        this.showDataFolder = source.readInt();
        this.showCmem = source.readInt();
        this.showGroupChat = source.readInt();
        this.showNotice = source.readInt();
        this.showAttentionSet = source.readInt();
        this.showGroupChatSet = source.readInt();
        this.modifyShowPic = source.readInt();
        this.showActivityManage = source.readInt();
        this.showRank = source.readInt();
        this.showRank2 = source.readInt();
        this.showForward = source.readInt();
        this.showChatRoomSet = source.readInt();
        this.showAutoClearStatus = source.readInt();
        this.examEnc = source.readString();
        this.showTopicNeedCheck = source.readInt();
        this.memberShowRankSet = source.readInt();
        this.memberShowRank = source.readInt();
        this.showTopicCheck = source.readInt();
        this.batchOperation = source.readInt();
        this.onlyMgrScoreSet = source.readInt();
        this.showReplyListOrderType = source.readInt();
        this.showSignbanSet = source.readInt();
        this.showRecycleBin = source.readInt();
        this.isShowCompanyButton = source.readInt();
        this.addLebel = source.readInt();
        this.isShowCircleCloudButton = source.readInt();
        this.isShowCircleChatButton = source.readInt();
        this.anonymousAddTopic = source.readInt();
        this.anonymousAddReply = source.readInt();
        this.showReplyByClass = source.readInt();
        this.showDelReason = source.readInt();
        this.showManager = source.readInt();
        this.showManagerIdentitySet = source.readInt();
        this.showCircleSet = source.readInt();
        this.showOnlyManagerReplySet = source.readInt();
        this.showNeedDelReasonSet = source.readInt();
        this.showSpeechSet = source.readInt();
        this.showTransferSet = source.readInt();
        this.showGroupSquareSet = source.readInt();
        this.showReplyNeedCheck = source.readInt();
        this.showOnlyMgrShareTopicSet = source.readInt();
        this.isShowPriceButton = source.readInt();
    }

    public void setShowReplyListOrderType(int showReplyListOrderType) {
    }
}
