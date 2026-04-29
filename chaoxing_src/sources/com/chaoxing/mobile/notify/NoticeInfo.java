package com.chaoxing.mobile.notify;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import ax.C2815a;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.notify.bean.ApproveFlow;
import com.chaoxing.mobile.notify.bean.ApproveNotice;
import com.chaoxing.mobile.notify.bean.ExtendParam;
import com.chaoxing.mobile.notify.bean.NoticePersonnelInfo;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1063wv.C41243d;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeInfo implements Parcelable {
    public static final String COLLECTION_FAVORITE = "1";
    public static final String COLLECTION_NOT = "0";
    public static final Parcelable.Creator<NoticeInfo> CREATOR = new C19011b();
    private int allCount;
    private int allowComments;
    private List<ApproveFlow> approveFlow;
    private ApproveNotice approveNotice;
    private int approveStatus;
    private String attachment;
    private boolean clickPraise;
    private String collect;
    private long collectTime;
    private String content;
    private int count_all;
    private int count_read;
    private String course_name;
    private int createrId;
    private String createrName;
    private int createrPuid;
    private int delete;
    private int draft_type;
    private EditorData editorData;
    private String editorId;
    private ExtendParam extendParam;
    private String extendParamStr;
    private long foldId;
    private int foldTag;
    private int folderId;
    private boolean grayReadTag;

    /* renamed from: id */
    private int f69618id;
    private String idCode;
    private String imgStr;
    private List<TopicImage> imgs;
    private long insertTime;
    private int isNormalSave;
    private int isPraise;
    private int isProcess;
    private int isRtf;
    private int isSync;
    private int isread;
    private List<IssuingArray> issuingArray;
    private String issuingArrayStr;
    private String issuingDeptId;
    private String issuingId;
    private String issuingPuid;
    private String letterMode;
    private ArrayList<Attachment> list_attachment;
    private String logo;
    private int personStatus;
    private int praise_count;
    private String praise_userStr;
    private List<PraiseUser> praise_users;
    private boolean praiseing;
    private int proposer;
    private int readStatus;
    private ArrayList<NoticePersonnelInfo> receiverArray;
    private String receiverArrayStr;
    private int recycle;
    private long recycleTime;
    private int redDot;
    private String remindInfo;
    private ArrayList<NoticeInfo> reply;
    private String replyStr;
    private int reply_count;
    private int reqSendParams;
    private String rtf_content;
    private String s_praisecount;
    private String selPersonInfo;
    private String selPersonInfoCs;
    private int sendTag;
    private long sendTime;
    private int sendType;
    private int send_sign;
    private int send_status;
    private String shareUrl;
    private boolean showPraise;
    private int sourceType;
    private String sourceUrl;
    private int status;
    private String tag;
    private String title;
    private String toNameStr;
    private List<String> toNames;
    private ArrayList<NoticePersonnelInfo> tocc;
    private String toccStr;
    private String toclazzs;

    /* renamed from: top, reason: collision with root package name */
    private int f152686top;
    private long topTime;
    private String type_notice;
    private int unReadCount;
    private String updateText;
    private long updateTime;
    private String uu_id;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.NoticeInfo$a */
    public class C19010a extends C2815a<ArrayList<Attachment>> {
        public C19010a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.NoticeInfo$b */
    public class C19011b implements Parcelable.Creator<NoticeInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoticeInfo createFromParcel(Parcel source) {
            return new NoticeInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoticeInfo[] newArray(int size) {
            return new NoticeInfo[size];
        }
    }

    public NoticeInfo() {
        this.grayReadTag = false;
        this.showPraise = true;
        this.clickPraise = true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 != null && getClass() == o11.getClass()) {
            NoticeInfo noticeInfo = (NoticeInfo) o11;
            if (this.f69618id == noticeInfo.f69618id && this.sendTag == noticeInfo.getSendTag()) {
                return true;
            }
        }
        return false;
    }

    public int getAllCount() {
        return this.allCount;
    }

    public int getAllowComments() {
        return this.allowComments;
    }

    public List<ApproveFlow> getApproveFlow() {
        return this.approveFlow;
    }

    public ApproveNotice getApproveNotice() {
        return this.approveNotice;
    }

    public int getApproveStatus() {
        return this.approveStatus;
    }

    public String getAttachment() {
        return this.attachment;
    }

    public String getCollect() {
        return this.collect;
    }

    public long getCollectTime() {
        return this.collectTime;
    }

    public String getContent() {
        return this.content;
    }

    public int getCount_all() {
        return this.count_all;
    }

    public int getCount_read() {
        return this.count_read;
    }

    public String getCourse_name() {
        return this.course_name;
    }

    public int getCreaterId() {
        return this.createrId;
    }

    public String getCreaterName() {
        return this.createrName;
    }

    public int getCreaterPuid() {
        return this.createrPuid;
    }

    public int getDelete() {
        return this.delete;
    }

    public int getDraft_type() {
        return this.draft_type;
    }

    public EditorData getEditorData() {
        if (this.editorData == null && !TextUtils.isEmpty(this.editorId)) {
            this.editorData = C40307a.m163722p().mo63335d(this.editorId, false);
        }
        return this.editorData;
    }

    public String getEditorId() {
        return this.editorId;
    }

    public ExtendParam getExtendParam() {
        return this.extendParam;
    }

    public String getExtendParamStr() {
        String str = this.extendParamStr;
        return (str != null || this.extendParam == null) ? str : C41243d.m166798a().m107913D(this.extendParam);
    }

    public long getFoldId() {
        return this.foldId;
    }

    public int getFoldTag() {
        return this.foldTag;
    }

    public int getFolderId() {
        return this.folderId;
    }

    public int getId() {
        return this.f69618id;
    }

    public String getIdCode() {
        return this.idCode;
    }

    public String getImgStr() {
        return this.imgStr;
    }

    public List<TopicImage> getImgs() {
        return this.imgs;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public int getIsNormalSave() {
        return this.isNormalSave;
    }

    public int getIsPraise() {
        return this.isPraise;
    }

    public int getIsProcess() {
        return this.isProcess;
    }

    public int getIsRtf() {
        return this.isRtf;
    }

    public int getIsSync() {
        return this.isSync;
    }

    public int getIsread() {
        return this.isread;
    }

    public List<IssuingArray> getIssuingArray() {
        return this.issuingArray;
    }

    public String getIssuingArrayStr() {
        if (this.issuingArray != null) {
            this.issuingArrayStr = C41243d.m166798a().m107913D(this.issuingArray);
        }
        return this.issuingArrayStr;
    }

    public String getIssuingDeptId() {
        return this.issuingDeptId;
    }

    public String getIssuingId() {
        return this.issuingId;
    }

    public String getIssuingPuid() {
        return this.issuingPuid;
    }

    public String getLetterMode() {
        return this.letterMode;
    }

    public ArrayList<Attachment> getList_attachment() {
        if (this.list_attachment == null && !TextUtils.isEmpty(this.attachment)) {
            try {
                this.list_attachment = (ArrayList) C41243d.m166798a().m107936s(this.attachment, new C19010a().m2969g());
            } catch (JsonSyntaxException e11) {
                e11.printStackTrace();
            }
            if (this.list_attachment == null) {
                this.list_attachment = new ArrayList<>();
                try {
                    this.list_attachment.add((Attachment) C41243d.m166798a().m107935r(this.attachment, Attachment.class));
                } catch (JsonSyntaxException e12) {
                    e12.printStackTrace();
                }
            }
        }
        return this.list_attachment;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getNames() {
        StringBuilder sb2 = new StringBuilder();
        List<String> list = this.toNames;
        if (list != null && !list.isEmpty()) {
            Iterator<String> it = this.toNames.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append("、");
            }
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return sb2.toString();
    }

    public int getPersonStatus() {
        return this.personStatus;
    }

    public int getPraise_count() {
        return this.praise_count;
    }

    public String getPraise_userStr() {
        if (this.praise_users != null) {
            this.praise_userStr = C41243d.m166798a().m107913D(this.praise_users);
        }
        return this.praise_userStr;
    }

    public List<PraiseUser> getPraise_users() {
        return this.praise_users;
    }

    public int getProposer() {
        return this.proposer;
    }

    public int getReadStatus() {
        return this.readStatus;
    }

    public ArrayList<NoticePersonnelInfo> getReceiverArray() {
        return this.receiverArray;
    }

    public String getReceiverArrayStr() {
        if (this.receiverArray != null) {
            this.receiverArrayStr = C41243d.m166798a().m107913D(this.receiverArray);
        }
        return this.receiverArrayStr;
    }

    public String getReceiverStr() {
        String name;
        StringBuilder sb2 = new StringBuilder();
        ArrayList<NoticePersonnelInfo> arrayList = this.receiverArray;
        if (arrayList != null && arrayList.size() > 0) {
            for (int i11 = 0; i11 < this.receiverArray.size(); i11++) {
                NoticePersonnelInfo noticePersonnelInfo = this.receiverArray.get(i11);
                if (noticePersonnelInfo != null && (name = noticePersonnelInfo.getName()) != null) {
                    sb2.append(name);
                    sb2.append("、");
                }
            }
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return sb2.toString();
    }

    public int getRecycle() {
        return this.recycle;
    }

    public long getRecycleTime() {
        return this.recycleTime;
    }

    public int getRedDot() {
        return this.redDot;
    }

    public String getRemindInfo() {
        return this.remindInfo;
    }

    public ArrayList<NoticeInfo> getReply() {
        return this.reply;
    }

    public String getReplyStr() {
        return this.replyStr;
    }

    public int getReply_count() {
        return this.reply_count;
    }

    public int getReqSendParams() {
        return this.reqSendParams;
    }

    public String getRtf_content() {
        return this.rtf_content;
    }

    public String getS_praisecount() {
        return this.s_praisecount;
    }

    public String getSelPersonInfo() {
        return this.selPersonInfo;
    }

    public String getSelPersonInfoCs() {
        return this.selPersonInfoCs;
    }

    public int getSendTag() {
        return this.sendTag;
    }

    public long getSendTime() {
        return this.sendTime;
    }

    public int getSendType() {
        return this.sendType;
    }

    public int getSend_sign() {
        return this.send_sign;
    }

    public int getSend_status() {
        return this.send_status;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public String getSourceUrl() {
        return this.sourceUrl;
    }

    public int getStatus() {
        return this.status;
    }

    public String getTag() {
        return this.tag;
    }

    public String getTitle() {
        return this.title;
    }

    public String getToNameStr() {
        return this.toNameStr;
    }

    public List<String> getToNames() {
        return this.toNames;
    }

    public ArrayList<NoticePersonnelInfo> getTocc() {
        return this.tocc;
    }

    public String getToccName() {
        String name;
        StringBuilder sb2 = new StringBuilder();
        ArrayList<NoticePersonnelInfo> arrayList = this.tocc;
        if (arrayList != null && arrayList.size() > 0) {
            for (int i11 = 0; i11 < this.tocc.size(); i11++) {
                NoticePersonnelInfo noticePersonnelInfo = this.tocc.get(i11);
                if (noticePersonnelInfo != null && (name = noticePersonnelInfo.getName()) != null) {
                    sb2.append(name);
                    sb2.append("、");
                }
            }
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return sb2.toString();
    }

    public String getToccStr() {
        if (this.tocc != null) {
            this.toccStr = C41243d.m166798a().m107913D(this.tocc);
        }
        return this.toccStr;
    }

    public String getToclazzs() {
        return this.toclazzs;
    }

    public int getTop() {
        return this.f152686top;
    }

    public long getTopTime() {
        return this.topTime;
    }

    public String getType_notice() {
        return this.type_notice;
    }

    public int getUnReadCount() {
        return this.unReadCount;
    }

    public String getUpdateText() {
        return this.updateText;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUu_id() {
        return this.uu_id;
    }

    public String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        return this.f69618id;
    }

    public boolean isClickPraise() {
        return this.clickPraise;
    }

    public boolean isGrayReadTag() {
        return this.grayReadTag;
    }

    public boolean isPraiseing() {
        return this.praiseing;
    }

    public boolean isShowPraise() {
        return this.showPraise;
    }

    public void setAllCount(int allCount) {
        this.allCount = allCount;
    }

    public void setAllowComments(int allowComments) {
        this.allowComments = allowComments;
    }

    public void setApproveFlow(List<ApproveFlow> approveFlow) {
        this.approveFlow = approveFlow;
    }

    public void setApproveNotice(ApproveNotice approveNotice) {
        this.approveNotice = approveNotice;
    }

    public void setApproveStatus(int approveStatus) {
        this.approveStatus = approveStatus;
    }

    public void setAttachment(String attachment) {
        this.attachment = attachment;
    }

    public void setClickPraise(boolean clickPraise) {
        this.clickPraise = clickPraise;
    }

    public void setCollect(String collect) {
        this.collect = collect;
    }

    public void setCollectTime(long collectTime) {
        this.collectTime = collectTime;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCount_all(int count_all) {
        this.count_all = count_all;
    }

    public void setCount_read(int count_read) {
        this.count_read = count_read;
    }

    public void setCourse_name(String course_name) {
        this.course_name = course_name;
    }

    public void setCreaterId(int createrId) {
        this.createrId = createrId;
    }

    public void setCreaterName(String createrName) {
        this.createrName = createrName;
    }

    public void setCreaterPuid(int createrPuid) {
        this.createrPuid = createrPuid;
    }

    public void setDelete(int delete) {
        this.delete = delete;
    }

    public void setDraft_type(int draft_type) {
        this.draft_type = draft_type;
    }

    public void setEditorData(EditorData editorData) {
        this.editorData = editorData;
        if (editorData != null) {
            this.editorId = editorData.getId();
        }
    }

    public void setEditorId(String editorId) {
        this.editorId = editorId;
    }

    public void setExtendParam(ExtendParam extendParam) {
        this.extendParam = extendParam;
    }

    public void setExtendParamStr(String extendParamStr) {
        this.extendParamStr = extendParamStr;
    }

    public void setFoldId(long foldId) {
        this.foldId = foldId;
    }

    public void setFoldTag(int foldTag) {
        this.foldTag = foldTag;
    }

    public void setFolderId(int folderId) {
        this.folderId = folderId;
    }

    public void setGrayReadTag(boolean grayReadTag) {
        this.grayReadTag = grayReadTag;
    }

    public void setId(int id2) {
        this.f69618id = id2;
    }

    public void setIdCode(String idCode) {
        this.idCode = idCode;
    }

    public void setImgStr(String imgStr) {
        this.imgStr = imgStr;
    }

    public void setImgs(List<TopicImage> imgs) {
        this.imgs = imgs;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setIsNormalSave(int isNormalSave) {
        this.isNormalSave = isNormalSave;
    }

    public void setIsPraise(int isPraise) {
        this.isPraise = isPraise;
    }

    public void setIsProcess(int isProcess) {
        this.isProcess = isProcess;
    }

    public void setIsRtf(int isRtf) {
        this.isRtf = isRtf;
    }

    public void setIsSync(int isSync) {
        this.isSync = isSync;
    }

    public void setIsread(int isread) {
        this.isread = isread;
    }

    public void setIssuingArray(List<IssuingArray> issuingArray) {
        this.issuingArray = issuingArray;
    }

    public void setIssuingArrayStr(String issuingArrayStr) {
        this.issuingArrayStr = issuingArrayStr;
    }

    public void setIssuingDeptId(String issuingDeptId) {
        this.issuingDeptId = issuingDeptId;
    }

    public void setIssuingId(String issuingId) {
        this.issuingId = issuingId;
    }

    public void setIssuingPuid(String issuingPuid) {
        this.issuingPuid = issuingPuid;
    }

    public void setLetterMode(String letterMode) {
        this.letterMode = letterMode;
    }

    public void setList_attachment(ArrayList<Attachment> list_attachment) {
        this.list_attachment = list_attachment;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setPersonStatus(int personStatus) {
        this.personStatus = personStatus;
    }

    public void setPraise_count(int praise_count) {
        this.praise_count = praise_count;
    }

    public void setPraise_userStr(String praise_userStr) {
        this.praise_userStr = praise_userStr;
    }

    public void setPraise_users(List<PraiseUser> praise_users) {
        this.praise_users = praise_users;
    }

    public void setPraiseing(boolean praiseing) {
        this.praiseing = praiseing;
    }

    public void setProposer(int proposer) {
        this.proposer = proposer;
    }

    public void setReadStatus(int readStatus) {
        this.readStatus = readStatus;
    }

    public void setReceiverArray(ArrayList<NoticePersonnelInfo> receiverArray) {
        this.receiverArray = receiverArray;
    }

    public void setReceiverArrayStr(String receiverArrayStr) {
        this.receiverArrayStr = receiverArrayStr;
    }

    public void setRecycle(int recycle) {
        this.recycle = recycle;
    }

    public void setRecycleTime(long recycleTime) {
        this.recycleTime = recycleTime;
    }

    public void setRedDot(int redDot) {
        this.redDot = redDot;
    }

    public void setRemindInfo(String remindInfo) {
        this.remindInfo = remindInfo;
    }

    public void setReply(ArrayList<NoticeInfo> reply) {
        this.reply = reply;
    }

    public void setReplyStr(String replyStr) {
        this.replyStr = replyStr;
    }

    public void setReply_count(int reply_count) {
        this.reply_count = reply_count;
    }

    public void setReqSendParams(int reqSendParams) {
        this.reqSendParams = reqSendParams;
    }

    public void setRtf_content(String rtf_content) {
        this.rtf_content = rtf_content;
    }

    public void setS_praisecount(String s_praisecount) {
        this.s_praisecount = s_praisecount;
    }

    public void setSelPersonInfo(String selPersonInfo) {
        this.selPersonInfo = selPersonInfo;
    }

    public void setSelPersonInfoCs(String selPersonInfoCs) {
        this.selPersonInfoCs = selPersonInfoCs;
    }

    public void setSendTag(int sendTag) {
        this.sendTag = sendTag;
    }

    public void setSendTime(long sendTime) {
        this.sendTime = sendTime;
    }

    public void setSendType(int sendType) {
        this.sendType = sendType;
    }

    public void setSend_sign(int send_sign) {
        this.send_sign = send_sign;
    }

    public void setSend_status(int send_status) {
        this.send_status = send_status;
    }

    public void setShareUrl(String shareUrl) {
        this.shareUrl = shareUrl;
    }

    public void setShowPraise(boolean showPraise) {
        this.showPraise = showPraise;
    }

    public void setSourceType(int sourceType) {
        this.sourceType = sourceType;
    }

    public void setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setToNameStr(String toNameStr) {
        this.toNameStr = toNameStr;
    }

    public void setToNames(List<String> toNames) {
        this.toNames = toNames;
    }

    public void setTocc(ArrayList<NoticePersonnelInfo> tocc) {
        this.tocc = tocc;
    }

    public void setToccStr(String toccStr) {
        this.toccStr = toccStr;
    }

    public void setToclazzs(String toclazzs) {
        this.toclazzs = toclazzs;
    }

    public void setTop(int top2) {
        this.f152686top = top2;
    }

    public void setTopTime(long topTime) {
        this.topTime = topTime;
    }

    public void setType_notice(String type_notice) {
        this.type_notice = type_notice;
    }

    public void setUnReadCount(int unReadCount) {
        this.unReadCount = unReadCount;
    }

    public void setUpdateText(String updateText) {
        this.updateText = updateText;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setUu_id(String uu_id) {
        this.uu_id = uu_id;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f69618id);
        parcel.writeString(this.logo);
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        parcel.writeTypedList(this.imgs);
        parcel.writeInt(this.send_sign);
        parcel.writeInt(this.sendTag);
        parcel.writeInt(this.createrId);
        parcel.writeInt(this.createrPuid);
        parcel.writeInt(this.proposer);
        parcel.writeInt(this.count_all);
        parcel.writeInt(this.count_read);
        parcel.writeLong(this.insertTime);
        parcel.writeString(this.createrName);
        parcel.writeStringList(this.toNames);
        parcel.writeInt(this.isread);
        parcel.writeInt(this.readStatus);
        parcel.writeInt(this.isPraise);
        parcel.writeInt(this.praise_count);
        parcel.writeInt(this.reply_count);
        parcel.writeTypedList(this.praise_users);
        parcel.writeByte(this.praiseing ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.list_attachment);
        parcel.writeString(this.attachment);
        parcel.writeString(this.tag);
        parcel.writeInt(this.sourceType);
        parcel.writeString(this.shareUrl);
        parcel.writeInt(this.status);
        parcel.writeInt(this.f152686top);
        parcel.writeTypedList(this.reply);
        parcel.writeTypedList(this.receiverArray);
        parcel.writeTypedList(this.tocc);
        parcel.writeTypedList(this.approveFlow);
        parcel.writeInt(this.approveStatus);
        parcel.writeParcelable(this.approveNotice, i11);
        parcel.writeString(this.sourceUrl);
        parcel.writeInt(this.isProcess);
        parcel.writeInt(this.folderId);
        parcel.writeString(this.idCode);
        parcel.writeString(this.praise_userStr);
        parcel.writeString(this.imgStr);
        parcel.writeString(this.receiverArrayStr);
        parcel.writeString(this.toccStr);
        parcel.writeString(this.toNameStr);
        parcel.writeString(this.replyStr);
        parcel.writeString(this.uu_id);
        parcel.writeString(this.selPersonInfo);
        parcel.writeString(this.selPersonInfoCs);
        parcel.writeString(this.type_notice);
        parcel.writeString(this.letterMode);
        parcel.writeInt(this.allowComments);
        parcel.writeInt(this.draft_type);
        parcel.writeInt(this.send_status);
        parcel.writeInt(this.isNormalSave);
        parcel.writeString(this.editorId);
        parcel.writeParcelable(this.editorData, i11);
        parcel.writeInt(this.isRtf);
        parcel.writeString(this.rtf_content);
        parcel.writeParcelable(this.extendParam, i11);
        parcel.writeString(this.extendParamStr);
        parcel.writeString(this.issuingDeptId);
        parcel.writeInt(this.personStatus);
        parcel.writeTypedList(this.issuingArray);
        parcel.writeString(this.issuingArrayStr);
        parcel.writeString(this.issuingId);
        parcel.writeInt(this.delete);
        parcel.writeInt(this.isSync);
        parcel.writeString(this.remindInfo);
        parcel.writeString(this.course_name);
        parcel.writeLong(this.topTime);
        parcel.writeString(this.updateText);
        parcel.writeLong(this.updateTime);
        parcel.writeInt(this.reqSendParams);
        parcel.writeInt(this.redDot);
        parcel.writeLong(this.foldId);
        parcel.writeInt(this.foldTag);
        parcel.writeInt(this.unReadCount);
        parcel.writeInt(this.allCount);
        parcel.writeLong(this.sendTime);
        parcel.writeInt(this.recycle);
        parcel.writeLong(this.recycleTime);
        parcel.writeInt(this.sendType);
        parcel.writeString(this.issuingPuid);
        parcel.writeString(this.uuid);
        parcel.writeString(this.s_praisecount);
        parcel.writeByte(this.grayReadTag ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showPraise ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.clickPraise ? (byte) 1 : (byte) 0);
    }

    public NoticeInfo(Parcel in2) {
        this.grayReadTag = false;
        this.showPraise = true;
        this.clickPraise = true;
        this.f69618id = in2.readInt();
        this.logo = in2.readString();
        this.title = in2.readString();
        this.content = in2.readString();
        this.imgs = in2.createTypedArrayList(TopicImage.CREATOR);
        this.send_sign = in2.readInt();
        this.sendTag = in2.readInt();
        this.createrId = in2.readInt();
        this.createrPuid = in2.readInt();
        this.proposer = in2.readInt();
        this.count_all = in2.readInt();
        this.count_read = in2.readInt();
        this.insertTime = in2.readLong();
        this.createrName = in2.readString();
        this.toNames = in2.createStringArrayList();
        this.isread = in2.readInt();
        this.readStatus = in2.readInt();
        this.isPraise = in2.readInt();
        this.praise_count = in2.readInt();
        this.reply_count = in2.readInt();
        this.praise_users = in2.createTypedArrayList(PraiseUser.CREATOR);
        this.praiseing = in2.readByte() != 0;
        this.list_attachment = in2.createTypedArrayList(Attachment.CREATOR);
        this.attachment = in2.readString();
        this.tag = in2.readString();
        this.sourceType = in2.readInt();
        this.shareUrl = in2.readString();
        this.status = in2.readInt();
        this.f152686top = in2.readInt();
        this.reply = in2.createTypedArrayList(CREATOR);
        Parcelable.Creator<NoticePersonnelInfo> creator = NoticePersonnelInfo.CREATOR;
        this.receiverArray = in2.createTypedArrayList(creator);
        this.tocc = in2.createTypedArrayList(creator);
        this.approveFlow = in2.createTypedArrayList(ApproveFlow.CREATOR);
        this.approveStatus = in2.readInt();
        this.approveNotice = (ApproveNotice) in2.readParcelable(ApproveNotice.class.getClassLoader());
        this.sourceUrl = in2.readString();
        this.isProcess = in2.readInt();
        this.folderId = in2.readInt();
        this.idCode = in2.readString();
        this.praise_userStr = in2.readString();
        this.imgStr = in2.readString();
        this.receiverArrayStr = in2.readString();
        this.toccStr = in2.readString();
        this.toNameStr = in2.readString();
        this.replyStr = in2.readString();
        this.uu_id = in2.readString();
        this.selPersonInfo = in2.readString();
        this.selPersonInfoCs = in2.readString();
        this.type_notice = in2.readString();
        this.letterMode = in2.readString();
        this.allowComments = in2.readInt();
        this.draft_type = in2.readInt();
        this.send_status = in2.readInt();
        this.isNormalSave = in2.readInt();
        this.editorId = in2.readString();
        this.editorData = (EditorData) in2.readParcelable(EditorData.class.getClassLoader());
        this.isRtf = in2.readInt();
        this.rtf_content = in2.readString();
        this.extendParam = (ExtendParam) in2.readParcelable(ExtendParam.class.getClassLoader());
        this.extendParamStr = in2.readString();
        this.issuingDeptId = in2.readString();
        this.personStatus = in2.readInt();
        this.issuingArray = in2.createTypedArrayList(IssuingArray.CREATOR);
        this.issuingArrayStr = in2.readString();
        this.issuingId = in2.readString();
        this.delete = in2.readInt();
        this.isSync = in2.readInt();
        this.remindInfo = in2.readString();
        this.course_name = in2.readString();
        this.topTime = in2.readLong();
        this.updateText = in2.readString();
        this.updateTime = in2.readLong();
        this.reqSendParams = in2.readInt();
        this.redDot = in2.readInt();
        this.foldId = in2.readLong();
        this.foldTag = in2.readInt();
        this.unReadCount = in2.readInt();
        this.allCount = in2.readInt();
        this.sendTime = in2.readLong();
        this.recycle = in2.readInt();
        this.recycleTime = in2.readLong();
        this.sendType = in2.readInt();
        this.issuingPuid = in2.readString();
        this.uuid = in2.readString();
        this.s_praisecount = in2.readString();
        this.grayReadTag = in2.readByte() != 0;
        this.showPraise = in2.readByte() != 0;
        this.clickPraise = in2.readByte() != 0;
    }
}
