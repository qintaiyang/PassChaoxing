package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.TopicLabelArray;
import com.chaoxing.mobile.group.UserTitle;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.notify.bean.NoticePersonnelInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteHeadInfo implements Parcelable {
    public static final Parcelable.Creator<NoteHeadInfo> CREATOR = new C17312a();
    private int canClickReadCount;
    private int canSeeReadCount;
    private ArrayList<NoticePersonnelInfo> ccParams;
    private String cid;
    private String content;
    private String createName;
    private String createTime;
    private String folderName;
    private int hasDelete;
    private int hasEdit;
    private int hasReader;
    private int hasRecall;
    private int hasRelease;
    private int hasRestore;
    private int isSummary;
    private List<String> label;
    private String logo;
    private String manager;
    private int openedState;
    private NoteBook parent;
    private String puid;
    private String readCount;
    private String readStatisticUrl;
    private ArrayList<NoticePersonnelInfo> receiveParams;
    private int replyCount;
    private String s_readcount;
    private String s_replycount;
    private String title;
    private List<TopicLabelArray> topicTagArray;
    private String transInfo;
    private String unit;
    private String updateText;
    private String updateTime;
    private List<UserTitle> userTitle;
    private int webtype;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.NoteHeadInfo$a */
    public class C17312a implements Parcelable.Creator<NoteHeadInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoteHeadInfo createFromParcel(Parcel source) {
            return new NoteHeadInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoteHeadInfo[] newArray(int size) {
            return new NoteHeadInfo[size];
        }
    }

    public NoteHeadInfo() {
        this.canSeeReadCount = 1;
        this.canClickReadCount = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCanClickReadCount() {
        return this.canClickReadCount;
    }

    public int getCanSeeReadCount() {
        return this.canSeeReadCount;
    }

    public ArrayList<NoticePersonnelInfo> getCcParams() {
        return this.ccParams;
    }

    public String getCid() {
        return this.cid;
    }

    public String getContent() {
        return this.content;
    }

    public String getCreateName() {
        return this.createName;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public String getFolderName() {
        return this.folderName;
    }

    public int getHasDelete() {
        return this.hasDelete;
    }

    public int getHasEdit() {
        return this.hasEdit;
    }

    public int getHasReader() {
        return this.hasReader;
    }

    public int getHasRecall() {
        return this.hasRecall;
    }

    public int getHasRelease() {
        return this.hasRelease;
    }

    public int getHasRestore() {
        return this.hasRestore;
    }

    public int getIsSummary() {
        return this.isSummary;
    }

    public List<String> getLabel() {
        return this.label;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getManager() {
        return this.manager;
    }

    public int getOpenedState() {
        return this.openedState;
    }

    public NoteBook getParent() {
        return this.parent;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getReadCount() {
        return this.readCount;
    }

    public String getReadStatisticUrl() {
        return this.readStatisticUrl;
    }

    public ArrayList<NoticePersonnelInfo> getReceiveParams() {
        return this.receiveParams;
    }

    public int getReplyCount() {
        return this.replyCount;
    }

    public String getS_readcount() {
        return this.s_readcount;
    }

    public String getS_replycount() {
        return this.s_replycount;
    }

    public String getTitle() {
        return this.title;
    }

    public List<TopicLabelArray> getTopicTagArray() {
        return this.topicTagArray;
    }

    public String getTransInfo() {
        return this.transInfo;
    }

    public String getUnit() {
        return this.unit;
    }

    public String getUpdateText() {
        return this.updateText;
    }

    public String getUpdateTime() {
        return this.updateTime;
    }

    public List<UserTitle> getUserTitle() {
        return this.userTitle;
    }

    public int getWebtype() {
        return this.webtype;
    }

    public void setCanClickReadCount(int canClickReadCount) {
        this.canClickReadCount = canClickReadCount;
    }

    public void setCanSeeReadCount(int canSeeReadCount) {
        this.canSeeReadCount = canSeeReadCount;
    }

    public void setCcParams(ArrayList<NoticePersonnelInfo> ccParams) {
        this.ccParams = ccParams;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public void setContent(String pContent) {
        this.content = pContent;
    }

    public void setCreateName(String pCreateName) {
        this.createName = pCreateName;
    }

    public void setCreateTime(String pCreateTime) {
        this.createTime = pCreateTime;
    }

    public void setFolderName(String folderName) {
        this.folderName = folderName;
    }

    public void setHasDelete(int pHasDelete) {
        this.hasDelete = pHasDelete;
    }

    public void setHasEdit(int pHasEdit) {
        this.hasEdit = pHasEdit;
    }

    public void setHasReader(int hasReader) {
        this.hasReader = hasReader;
    }

    public void setHasRecall(int hasRecall) {
        this.hasRecall = hasRecall;
    }

    public void setHasRelease(int pHasRelease) {
        this.hasRelease = pHasRelease;
    }

    public void setHasRestore(int hasRestore) {
        this.hasRestore = hasRestore;
    }

    public void setIsSummary(int isSummary) {
        this.isSummary = isSummary;
    }

    public void setLabel(List<String> pLabel) {
        this.label = pLabel;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setManager(String manager) {
        this.manager = manager;
    }

    public void setOpenedState(int pOpenedState) {
        this.openedState = pOpenedState;
    }

    public void setParent(NoteBook parent) {
        this.parent = parent;
    }

    public void setPuid(String pPuid) {
        this.puid = pPuid;
    }

    public void setReadCount(String pReadCount) {
        this.readCount = pReadCount;
    }

    public void setReadStatisticUrl(String readStatisticUrl) {
        this.readStatisticUrl = readStatisticUrl;
    }

    public void setReceiveParams(ArrayList<NoticePersonnelInfo> receiveParams) {
        this.receiveParams = receiveParams;
    }

    public void setReplyCount(int replyCount) {
        this.replyCount = replyCount;
    }

    public void setS_readcount(String s_readcount) {
        this.s_readcount = s_readcount;
    }

    public void setS_replycount(String s_replycount) {
        this.s_replycount = s_replycount;
    }

    public void setTitle(String pTitle) {
        this.title = pTitle;
    }

    public void setTopicTagArray(List<TopicLabelArray> topicTagArray) {
        this.topicTagArray = topicTagArray;
    }

    public void setTransInfo(String transInfo) {
        this.transInfo = transInfo;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public void setUpdateText(String pUpdateText) {
        this.updateText = pUpdateText;
    }

    public void setUpdateTime(String pUpdateTime) {
        this.updateTime = pUpdateTime;
    }

    public void setUserTitle(List<UserTitle> userTitle) {
        this.userTitle = userTitle;
    }

    public void setWebtype(int webtype) {
        this.webtype = webtype;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.puid);
        dest.writeString(this.title);
        dest.writeString(this.content);
        dest.writeString(this.createName);
        dest.writeString(this.createTime);
        dest.writeString(this.readCount);
        dest.writeInt(this.hasDelete);
        dest.writeInt(this.hasEdit);
        dest.writeInt(this.openedState);
        dest.writeString(this.updateTime);
        dest.writeString(this.updateText);
        dest.writeInt(this.hasReader);
        dest.writeInt(this.hasRestore);
        dest.writeInt(this.hasRelease);
        dest.writeString(this.manager);
        dest.writeString(this.readStatisticUrl);
        dest.writeString(this.cid);
        dest.writeString(this.logo);
        dest.writeInt(this.replyCount);
        dest.writeString(this.unit);
        dest.writeString(this.folderName);
        dest.writeInt(this.hasRecall);
        dest.writeInt(this.isSummary);
        dest.writeInt(this.webtype);
        dest.writeTypedList(this.receiveParams);
        dest.writeTypedList(this.ccParams);
        dest.writeString(this.transInfo);
        dest.writeStringList(this.label);
        dest.writeParcelable(this.parent, flags);
        dest.writeTypedList(this.topicTagArray);
        dest.writeTypedList(this.userTitle);
        dest.writeString(this.s_readcount);
        dest.writeString(this.s_replycount);
        dest.writeInt(this.canSeeReadCount);
        dest.writeInt(this.canClickReadCount);
    }

    public void readFromParcel(Parcel source) {
        this.puid = source.readString();
        this.title = source.readString();
        this.content = source.readString();
        this.createName = source.readString();
        this.createTime = source.readString();
        this.readCount = source.readString();
        this.hasDelete = source.readInt();
        this.hasEdit = source.readInt();
        this.openedState = source.readInt();
        this.updateTime = source.readString();
        this.updateText = source.readString();
        this.hasReader = source.readInt();
        this.hasRestore = source.readInt();
        this.hasRelease = source.readInt();
        this.manager = source.readString();
        this.readStatisticUrl = source.readString();
        this.cid = source.readString();
        this.logo = source.readString();
        this.replyCount = source.readInt();
        this.unit = source.readString();
        this.folderName = source.readString();
        this.hasRecall = source.readInt();
        this.isSummary = source.readInt();
        this.webtype = source.readInt();
        Parcelable.Creator<NoticePersonnelInfo> creator = NoticePersonnelInfo.CREATOR;
        this.receiveParams = source.createTypedArrayList(creator);
        this.ccParams = source.createTypedArrayList(creator);
        this.transInfo = source.readString();
        this.label = source.createStringArrayList();
        this.parent = (NoteBook) source.readParcelable(NoteBook.class.getClassLoader());
        this.topicTagArray = source.createTypedArrayList(TopicLabelArray.CREATOR);
        this.userTitle = source.createTypedArrayList(UserTitle.CREATOR);
        this.s_readcount = source.readString();
        this.s_replycount = source.readString();
        this.canSeeReadCount = source.readInt();
        this.canClickReadCount = source.readInt();
    }

    public NoteHeadInfo(Parcel in2) {
        this.canSeeReadCount = 1;
        this.canClickReadCount = 1;
        this.puid = in2.readString();
        this.title = in2.readString();
        this.content = in2.readString();
        this.createName = in2.readString();
        this.createTime = in2.readString();
        this.readCount = in2.readString();
        this.hasDelete = in2.readInt();
        this.hasEdit = in2.readInt();
        this.openedState = in2.readInt();
        this.updateTime = in2.readString();
        this.updateText = in2.readString();
        this.hasReader = in2.readInt();
        this.hasRestore = in2.readInt();
        this.hasRelease = in2.readInt();
        this.manager = in2.readString();
        this.readStatisticUrl = in2.readString();
        this.cid = in2.readString();
        this.logo = in2.readString();
        this.replyCount = in2.readInt();
        this.unit = in2.readString();
        this.folderName = in2.readString();
        this.hasRecall = in2.readInt();
        this.isSummary = in2.readInt();
        this.webtype = in2.readInt();
        Parcelable.Creator<NoticePersonnelInfo> creator = NoticePersonnelInfo.CREATOR;
        this.receiveParams = in2.createTypedArrayList(creator);
        this.ccParams = in2.createTypedArrayList(creator);
        this.transInfo = in2.readString();
        this.label = in2.createStringArrayList();
        this.parent = (NoteBook) in2.readParcelable(NoteBook.class.getClassLoader());
        this.topicTagArray = in2.createTypedArrayList(TopicLabelArray.CREATOR);
        this.userTitle = in2.createTypedArrayList(UserTitle.CREATOR);
        this.s_readcount = in2.readString();
        this.s_replycount = in2.readString();
        this.canSeeReadCount = in2.readInt();
        this.canClickReadCount = in2.readInt();
    }
}
