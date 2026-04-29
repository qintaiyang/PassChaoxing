package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.utils.JsonStringListTypeAdapter;
import com.chaoxing.mobile.attachment.utils.JsonStringTypeAdapter;
import java.util.List;
import p1101xw.InterfaceC41490b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttNotice implements Parcelable {
    public static final Parcelable.Creator<AttNotice> CREATOR = new C8320a();
    private int allowComments;
    private String content;
    private int count_all;
    private int count_read;
    private int createrId;
    private String createrName;
    private int createrPuid;

    @InterfaceC41490b(JsonStringTypeAdapter.class)
    private String extendParam;
    private int folderId;

    /* renamed from: id */
    private int f27091id;
    private String idCode;

    @InterfaceC41490b(JsonStringListTypeAdapter.class)
    private List<String> imgs;
    private long insertTime;
    private int isPraise;
    private int isProcess;
    private int isRtf;
    private int isread;
    private String letterMode;
    private String logo;
    private int praise_count;
    private int reply_count;
    private int sendTag;
    private int send_sign;
    private String shareUrl;
    private int sourceType;
    private String sourceUrl;
    private String tag;
    private String title;
    private List<String> toNames;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttNotice$a */
    public class C8320a implements Parcelable.Creator<AttNotice> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttNotice createFromParcel(Parcel parcel) {
            return new AttNotice(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttNotice[] newArray(int i11) {
            return new AttNotice[i11];
        }
    }

    public AttNotice() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f27091id == ((AttNotice) obj).f27091id;
    }

    public AttNotice(Parcel parcel) {
        this.f27091id = parcel.readInt();
        this.logo = parcel.readString();
        this.title = parcel.readString();
        this.content = parcel.readString();
        this.imgs = parcel.createStringArrayList();
        this.send_sign = parcel.readInt();
        this.sendTag = parcel.readInt();
        this.createrId = parcel.readInt();
        this.createrPuid = parcel.readInt();
        this.count_all = parcel.readInt();
        this.count_read = parcel.readInt();
        this.insertTime = parcel.readLong();
        this.createrName = parcel.readString();
        this.toNames = parcel.createStringArrayList();
        this.isread = parcel.readInt();
        this.isPraise = parcel.readInt();
        this.praise_count = parcel.readInt();
        this.reply_count = parcel.readInt();
        this.sourceType = parcel.readInt();
        this.tag = parcel.readString();
        this.shareUrl = parcel.readString();
        this.sourceUrl = parcel.readString();
        this.isProcess = parcel.readInt();
        this.folderId = parcel.readInt();
        this.idCode = parcel.readString();
        this.letterMode = parcel.readString();
        this.allowComments = parcel.readInt();
        this.isRtf = parcel.readInt();
        this.extendParam = parcel.readString();
    }

    public int getAllowComments() {
        return this.allowComments;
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

    public int getCreaterId() {
        return this.createrId;
    }

    public String getCreaterName() {
        return this.createrName;
    }

    public int getCreaterPuid() {
        return this.createrPuid;
    }

    public String getExtendParam() {
        return this.extendParam;
    }

    public int getFolderId() {
        return this.folderId;
    }

    public int getId() {
        return this.f27091id;
    }

    public String getIdCode() {
        return this.idCode;
    }

    public List<String> getImgs() {
        return this.imgs;
    }

    public long getInsertTime() {
        return this.insertTime;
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

    public int getIsread() {
        return this.isread;
    }

    public String getLetterMode() {
        return this.letterMode;
    }

    public String getLogo() {
        return this.logo;
    }

    public int getPraise_count() {
        return this.praise_count;
    }

    public int getReply_count() {
        return this.reply_count;
    }

    public int getSendTag() {
        return this.sendTag;
    }

    public int getSend_sign() {
        return this.send_sign;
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

    public String getTag() {
        return this.tag;
    }

    public String getTitle() {
        return this.title;
    }

    public List<String> getToNames() {
        return this.toNames;
    }

    public int hashCode() {
        return this.f27091id;
    }

    public void setAllowComments(int i11) {
        this.allowComments = i11;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setCount_all(int i11) {
        this.count_all = i11;
    }

    public void setCount_read(int i11) {
        this.count_read = i11;
    }

    public void setCreaterId(int i11) {
        this.createrId = i11;
    }

    public void setCreaterName(String str) {
        this.createrName = str;
    }

    public void setCreaterPuid(int i11) {
        this.createrPuid = i11;
    }

    public void setExtendParam(String str) {
        this.extendParam = str;
    }

    public void setFolderId(int i11) {
        this.folderId = i11;
    }

    public void setId(int i11) {
        this.f27091id = i11;
    }

    public void setIdCode(String str) {
        this.idCode = str;
    }

    public void setImgs(List<String> list) {
        this.imgs = list;
    }

    public void setInsertTime(long j11) {
        this.insertTime = j11;
    }

    public void setIsPraise(int i11) {
        this.isPraise = i11;
    }

    public void setIsProcess(int i11) {
        this.isProcess = i11;
    }

    public void setIsRtf(int i11) {
        this.isRtf = i11;
    }

    public void setIsread(int i11) {
        this.isread = i11;
    }

    public void setLetterMode(String str) {
        this.letterMode = str;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public void setPraise_count(int i11) {
        this.praise_count = i11;
    }

    public void setReply_count(int i11) {
        this.reply_count = i11;
    }

    public void setSendTag(int i11) {
        this.sendTag = i11;
    }

    public void setSend_sign(int i11) {
        this.send_sign = i11;
    }

    public void setShareUrl(String str) {
        this.shareUrl = str;
    }

    public void setSourceType(int i11) {
        this.sourceType = i11;
    }

    public void setSourceUrl(String str) {
        this.sourceUrl = str;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setToNames(List<String> list) {
        this.toNames = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f27091id);
        parcel.writeString(this.logo);
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        parcel.writeStringList(this.imgs);
        parcel.writeInt(this.send_sign);
        parcel.writeInt(this.sendTag);
        parcel.writeInt(this.createrId);
        parcel.writeInt(this.createrPuid);
        parcel.writeInt(this.count_all);
        parcel.writeInt(this.count_read);
        parcel.writeLong(this.insertTime);
        parcel.writeString(this.createrName);
        parcel.writeStringList(this.toNames);
        parcel.writeInt(this.isread);
        parcel.writeInt(this.isPraise);
        parcel.writeInt(this.praise_count);
        parcel.writeInt(this.reply_count);
        parcel.writeInt(this.sourceType);
        parcel.writeString(this.tag);
        parcel.writeString(this.shareUrl);
        parcel.writeString(this.sourceUrl);
        parcel.writeInt(this.isProcess);
        parcel.writeInt(this.folderId);
        parcel.writeString(this.idCode);
        parcel.writeString(this.letterMode);
        parcel.writeInt(this.allowComments);
        parcel.writeInt(this.isRtf);
        parcel.writeString(this.extendParam);
    }
}
