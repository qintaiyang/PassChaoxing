package com.chaoxing.reminder.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import junit.framework.C35212b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NoticeInfo implements Parcelable {
    public static final Parcelable.Creator<NoticeInfo> CREATOR = new C23969a();
    private String attachment;
    private String content;
    private int count_all;
    private int count_read;
    private int createrId;
    private String createrName;

    /* renamed from: id */
    private int f90291id;
    private List<TopicImage> imgs;
    private long insertTime;
    private int isPraise;
    private int isread;
    private ArrayList<Attachment> list_attachment;
    private String logo;
    private int praise_count;
    private boolean praiseing;
    private int reply_count;
    private int send_sign;
    private String shareUrl;
    private int sourceType;
    private int status;
    private String tag;
    private String title;
    private List<String> toNames;
    private String toclazzs;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.bean.NoticeInfo$a */
    public class C23969a implements Parcelable.Creator<NoticeInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoticeInfo createFromParcel(Parcel parcel) {
            return new NoticeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoticeInfo[] newArray(int i11) {
            return new NoticeInfo[i11];
        }
    }

    public NoticeInfo() {
        this.praiseing = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f90291id == ((NoticeInfo) obj).f90291id;
    }

    public String createTitle() {
        if (!TextUtils.isEmpty(this.title)) {
            return this.title;
        }
        if (TextUtils.isEmpty(this.content)) {
            List<TopicImage> list = this.imgs;
            return (list == null || list.isEmpty()) ? "通知" : "【图】";
        }
        if (this.content.length() <= 50) {
            return this.content;
        }
        return this.content.substring(0, 45) + C35212b.f133044f;
    }

    public String getAttachment() {
        return this.attachment;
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

    public int getId() {
        return this.f90291id;
    }

    public List<TopicImage> getImgs() {
        return this.imgs;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public int getIsPraise() {
        return this.isPraise;
    }

    public int getIsread() {
        return this.isread;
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

    public int getSend_sign() {
        return this.send_sign;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public int getSourceType() {
        return this.sourceType;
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

    public List<String> getToNames() {
        return this.toNames;
    }

    public int hashCode() {
        return this.f90291id;
    }

    public boolean isPraiseing() {
        return this.praiseing;
    }

    public void setAttachment(String str) {
        this.attachment = str;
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

    public void setId(int i11) {
        this.f90291id = i11;
    }

    public void setImgs(List<TopicImage> list) {
        this.imgs = list;
    }

    public void setInsertTime(long j11) {
        this.insertTime = j11;
    }

    public void setIsPraise(int i11) {
        this.isPraise = i11;
    }

    public void setIsread(int i11) {
        this.isread = i11;
    }

    public void setList_attachment(ArrayList<Attachment> arrayList) {
        this.list_attachment = arrayList;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public void setPraise_count(int i11) {
        this.praise_count = i11;
    }

    public void setPraiseing(boolean z11) {
        this.praiseing = z11;
    }

    public void setReply_count(int i11) {
        this.reply_count = i11;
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

    public void setStatus(int i11) {
        this.status = i11;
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
        parcel.writeInt(this.f90291id);
        parcel.writeString(this.logo);
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        parcel.writeTypedList(this.imgs);
        parcel.writeInt(this.send_sign);
        parcel.writeInt(this.createrId);
        parcel.writeInt(this.count_all);
        parcel.writeInt(this.count_read);
        parcel.writeLong(this.insertTime);
        parcel.writeString(this.createrName);
        parcel.writeStringList(this.toNames);
        parcel.writeInt(this.isread);
        parcel.writeInt(this.isPraise);
        parcel.writeInt(this.praise_count);
        parcel.writeInt(this.reply_count);
        parcel.writeByte(this.praiseing ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.list_attachment);
        parcel.writeString(this.attachment);
        parcel.writeString(this.tag);
        parcel.writeInt(this.sourceType);
        parcel.writeString(this.shareUrl);
        parcel.writeInt(this.status);
    }

    public NoticeInfo(Parcel parcel) {
        this.praiseing = false;
        this.f90291id = parcel.readInt();
        this.logo = parcel.readString();
        this.title = parcel.readString();
        this.content = parcel.readString();
        this.imgs = parcel.createTypedArrayList(TopicImage.CREATOR);
        this.send_sign = parcel.readInt();
        this.createrId = parcel.readInt();
        this.count_all = parcel.readInt();
        this.count_read = parcel.readInt();
        this.insertTime = parcel.readLong();
        this.createrName = parcel.readString();
        this.toNames = parcel.createStringArrayList();
        this.isread = parcel.readInt();
        this.isPraise = parcel.readInt();
        this.praise_count = parcel.readInt();
        this.reply_count = parcel.readInt();
        this.praiseing = parcel.readByte() != 0;
        this.list_attachment = parcel.createTypedArrayList(Attachment.CREATOR);
        this.attachment = parcel.readString();
        this.tag = parcel.readString();
        this.sourceType = parcel.readInt();
        this.shareUrl = parcel.readString();
        this.status = parcel.readInt();
    }
}
