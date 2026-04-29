package com.chaoxing.mobile.course.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DiscussionDetail implements Parcelable {
    public static final Parcelable.Creator<DiscussionDetail> CREATOR = new C11544a();
    private int allowViewReply;
    private DiscussDetail detail;
    private int enableReplyTimes;
    private int enableReplyWords;
    private List<DiscussImage> imagesInfos;
    private int isPrompt;
    private String name;
    private int noAllowReply;
    private long promptBeforeTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.bean.DiscussionDetail$a */
    public class C11544a implements Parcelable.Creator<DiscussionDetail> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DiscussionDetail createFromParcel(Parcel in2) {
            return new DiscussionDetail(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DiscussionDetail[] newArray(int size) {
            return new DiscussionDetail[size];
        }
    }

    public DiscussionDetail() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DiscussionDetail(Parcel in2) {
        this.imagesInfos = in2.createTypedArrayList(DiscussImage.CREATOR);
        this.name = in2.readString();
        this.noAllowReply = in2.readInt();
        this.enableReplyWords = in2.readInt();
        this.allowViewReply = in2.readInt();
        this.enableReplyTimes = in2.readInt();
        this.isPrompt = in2.readInt();
        this.promptBeforeTime = in2.readLong();
        this.detail = (DiscussDetail) in2.readParcelable(DiscussDetail.class.getClassLoader());
    }

    public int getAllowViewReply() {
        return this.allowViewReply;
    }

    public DiscussDetail getDetail() {
        return this.detail;
    }

    public int getEnableReplyTimes() {
        return this.enableReplyTimes;
    }

    public int getEnableReplyWords() {
        return this.enableReplyWords;
    }

    public List<DiscussImage> getImagesInfos() {
        return this.imagesInfos;
    }

    public int getIsPrompt() {
        return this.isPrompt;
    }

    public String getName() {
        return this.name;
    }

    public int getNoAllowReply() {
        return this.noAllowReply;
    }

    public long getPromptBeforeTime() {
        return this.promptBeforeTime;
    }

    public void setAllowViewReply(int allowViewReply) {
        this.allowViewReply = allowViewReply;
    }

    public void setDetail(DiscussDetail detail) {
        this.detail = detail;
    }

    public void setEnableReplyTimes(int enableReplyTimes) {
        this.enableReplyTimes = enableReplyTimes;
    }

    public void setEnableReplyWords(int enableReplyWords) {
        this.enableReplyWords = enableReplyWords;
    }

    public void setImagesInfos(List<DiscussImage> imagesInfos) {
        this.imagesInfos = imagesInfos;
    }

    public void setIsPrompt(int isPrompt) {
        this.isPrompt = isPrompt;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNoAllowReply(int noAllowReply) {
        this.noAllowReply = noAllowReply;
    }

    public void setPromptBeforeTime(long promptBeforeTime) {
        this.promptBeforeTime = promptBeforeTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.imagesInfos);
        dest.writeString(this.name);
        dest.writeInt(this.noAllowReply);
        dest.writeInt(this.enableReplyWords);
        dest.writeInt(this.allowViewReply);
        dest.writeInt(this.enableReplyTimes);
        dest.writeInt(this.isPrompt);
        dest.writeLong(this.promptBeforeTime);
        dest.writeParcelable(this.detail, flags);
    }
}
