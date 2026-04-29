package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AuthorityKeyBean implements Parcelable {
    public static final Parcelable.Creator<AuthorityKeyBean> CREATOR = new C13679a();
    private int isShowCircleChat;
    private int isShowCircleChatButton;
    private int isShowCircleCloudButton;
    private int isShowCompanyButton;
    private int memberShowRankSet;
    private int modifyExpose;
    private int modifyShowPic;
    private int onlyMgrScoreSet;
    private int showBarcode;
    private int showDelReason;
    private int showGroupSquareSet;
    private int showLockAddSet;
    private int showNeedDelReasonSet;
    private int showOnlyManagerReplySet;
    private int showOnlyMgrDeleteTopicSet;
    private int showOnlyMgrShareTopicSet;
    private int showReplyListOrderType;
    private int showReplyNeedCheck;
    private int showSignbanSet;
    private int showSpeechSet;
    private int showTopicNeedCheck;
    private int sign_ban;
    private int topicNeedCheck;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.AuthorityKeyBean$a */
    public class C13679a implements Parcelable.Creator<AuthorityKeyBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AuthorityKeyBean createFromParcel(Parcel source) {
            return new AuthorityKeyBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AuthorityKeyBean[] newArray(int size) {
            return new AuthorityKeyBean[size];
        }
    }

    public AuthorityKeyBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AuthorityKeyBean(Parcel in2) {
        this.showBarcode = in2.readInt();
        this.showLockAddSet = in2.readInt();
        this.showOnlyMgrDeleteTopicSet = in2.readInt();
        this.showOnlyManagerReplySet = in2.readInt();
        this.onlyMgrScoreSet = in2.readInt();
        this.memberShowRankSet = in2.readInt();
        this.modifyExpose = in2.readInt();
        this.showTopicNeedCheck = in2.readInt();
        this.showReplyNeedCheck = in2.readInt();
        this.showNeedDelReasonSet = in2.readInt();
        this.showDelReason = in2.readInt();
        this.showSpeechSet = in2.readInt();
        this.showSignbanSet = in2.readInt();
        this.isShowCircleCloudButton = in2.readInt();
        this.isShowCircleChatButton = in2.readInt();
        this.showGroupSquareSet = in2.readInt();
        this.modifyShowPic = in2.readInt();
        this.isShowCompanyButton = in2.readInt();
        this.topicNeedCheck = in2.readInt();
        this.sign_ban = in2.readInt();
        this.isShowCircleChat = in2.readInt();
        this.showOnlyMgrShareTopicSet = in2.readInt();
        this.showReplyListOrderType = in2.readInt();
    }

    public int getIsShowCircleChat() {
        return this.isShowCircleChat;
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

    public int getMemberShowRankSet() {
        return this.memberShowRankSet;
    }

    public int getModifyExpose() {
        return this.modifyExpose;
    }

    public int getModifyShowPic() {
        return this.modifyShowPic;
    }

    public int getOnlyMgrScoreSet() {
        return this.onlyMgrScoreSet;
    }

    public int getShowBarcode() {
        return this.showBarcode;
    }

    public int getShowDelReason() {
        return this.showDelReason;
    }

    public int getShowGroupSquareSet() {
        return this.showGroupSquareSet;
    }

    public int getShowLockAddSet() {
        return this.showLockAddSet;
    }

    public int getShowNeedDelReasonSet() {
        return this.showNeedDelReasonSet;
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

    public int getShowTopicNeedCheck() {
        return this.showTopicNeedCheck;
    }

    public int getSign_ban() {
        return this.sign_ban;
    }

    public int getTopicNeedCheck() {
        return this.topicNeedCheck;
    }

    public void setIsShowCircleChat(int isShowCircleChat) {
        this.isShowCircleChat = isShowCircleChat;
    }

    public void setIsShowCircleChatButton(int isShowCircleChatButton) {
        this.isShowCircleChatButton = isShowCircleChatButton;
    }

    public void setIsShowCircleCloudButton(int isShowCircleCloudButton) {
        this.isShowCircleCloudButton = isShowCircleCloudButton;
    }

    public void setIsShowCompanyButton(int isShowCompanyButton) {
        this.isShowCompanyButton = isShowCompanyButton;
    }

    public void setMemberShowRankSet(int memberShowRankSet) {
        this.memberShowRankSet = memberShowRankSet;
    }

    public void setModifyExpose(int modifyExpose) {
        this.modifyExpose = modifyExpose;
    }

    public void setModifyShowPic(int modifyShowPic) {
        this.modifyShowPic = modifyShowPic;
    }

    public void setOnlyMgrScoreSet(int onlyMgrScoreSet) {
        this.onlyMgrScoreSet = onlyMgrScoreSet;
    }

    public void setShowBarcode(int showBarcode) {
        this.showBarcode = showBarcode;
    }

    public void setShowDelReason(int showDelReason) {
        this.showDelReason = showDelReason;
    }

    public void setShowGroupSquareSet(int showGroupSquareSet) {
        this.showGroupSquareSet = showGroupSquareSet;
    }

    public void setShowLockAddSet(int showLockAddSet) {
        this.showLockAddSet = showLockAddSet;
    }

    public void setShowNeedDelReasonSet(int showNeedDelReasonSet) {
        this.showNeedDelReasonSet = showNeedDelReasonSet;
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

    public void setShowReplyListOrderType(int showReplyListOrderType) {
        this.showReplyListOrderType = showReplyListOrderType;
    }

    public void setShowReplyNeedCheck(int showReplyNeedCheck) {
        this.showReplyNeedCheck = showReplyNeedCheck;
    }

    public void setShowSignbanSet(int showSignbanSet) {
        this.showSignbanSet = showSignbanSet;
    }

    public void setShowSpeechSet(int showSpeechSet) {
        this.showSpeechSet = showSpeechSet;
    }

    public void setShowTopicNeedCheck(int showTopicNeedCheck) {
        this.showTopicNeedCheck = showTopicNeedCheck;
    }

    public void setSign_ban(int sign_ban) {
        this.sign_ban = sign_ban;
    }

    public void setTopicNeedCheck(int topicNeedCheck) {
        this.topicNeedCheck = topicNeedCheck;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.showBarcode);
        dest.writeInt(this.showLockAddSet);
        dest.writeInt(this.showOnlyMgrDeleteTopicSet);
        dest.writeInt(this.showOnlyManagerReplySet);
        dest.writeInt(this.onlyMgrScoreSet);
        dest.writeInt(this.memberShowRankSet);
        dest.writeInt(this.modifyExpose);
        dest.writeInt(this.showTopicNeedCheck);
        dest.writeInt(this.showReplyNeedCheck);
        dest.writeInt(this.showNeedDelReasonSet);
        dest.writeInt(this.showDelReason);
        dest.writeInt(this.showSpeechSet);
        dest.writeInt(this.showSignbanSet);
        dest.writeInt(this.isShowCircleCloudButton);
        dest.writeInt(this.isShowCircleChatButton);
        dest.writeInt(this.showGroupSquareSet);
        dest.writeInt(this.modifyShowPic);
        dest.writeInt(this.isShowCompanyButton);
        dest.writeInt(this.topicNeedCheck);
        dest.writeInt(this.sign_ban);
        dest.writeInt(this.isShowCircleChat);
        dest.writeInt(this.showOnlyMgrShareTopicSet);
        dest.writeInt(this.showReplyListOrderType);
    }

    public void readFromParcel(Parcel source) {
        this.showBarcode = source.readInt();
        this.showLockAddSet = source.readInt();
        this.showOnlyMgrDeleteTopicSet = source.readInt();
        this.showOnlyManagerReplySet = source.readInt();
        this.onlyMgrScoreSet = source.readInt();
        this.memberShowRankSet = source.readInt();
        this.modifyExpose = source.readInt();
        this.showTopicNeedCheck = source.readInt();
        this.showReplyNeedCheck = source.readInt();
        this.showNeedDelReasonSet = source.readInt();
        this.showDelReason = source.readInt();
        this.showSpeechSet = source.readInt();
        this.showSignbanSet = source.readInt();
        this.isShowCircleCloudButton = source.readInt();
        this.isShowCircleChatButton = source.readInt();
        this.showGroupSquareSet = source.readInt();
        this.modifyShowPic = source.readInt();
        this.isShowCompanyButton = source.readInt();
        this.topicNeedCheck = source.readInt();
        this.sign_ban = source.readInt();
        this.isShowCircleChat = source.readInt();
        this.showOnlyMgrShareTopicSet = source.readInt();
        this.showReplyListOrderType = source.readInt();
    }
}
