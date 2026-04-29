package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class WebComment implements Parcelable {
    public static final Parcelable.Creator<WebComment> CREATOR = new C13669a();
    private String content;
    private String logo;
    private String replyType;
    private String reply_content;
    private Long reply_time;
    private String title;
    private String toolbarType;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.WebComment$a */
    public class C13669a implements Parcelable.Creator<WebComment> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WebComment createFromParcel(Parcel source) {
            return new WebComment(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WebComment[] newArray(int size) {
            return new WebComment[size];
        }
    }

    public WebComment() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WebComment(Parcel in2) {
        this.content = in2.readString();
        this.logo = in2.readString();
        this.replyType = in2.readString();
        this.reply_content = in2.readString();
        this.reply_time = (Long) in2.readValue(Long.class.getClassLoader());
        this.title = in2.readString();
        this.toolbarType = in2.readString();
        this.url = in2.readString();
    }

    public String getContent() {
        return this.content;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getReplyType() {
        return this.replyType;
    }

    public String getReply_content() {
        return this.reply_content;
    }

    public Long getReply_time() {
        return this.reply_time;
    }

    public String getTitle() {
        return this.title;
    }

    public String getToolbarType() {
        return this.toolbarType;
    }

    public String getUrl() {
        return this.url;
    }

    public void setContent(String pContent) {
        this.content = pContent;
    }

    public void setLogo(String pLogo) {
        this.logo = pLogo;
    }

    public void setReplyType(String pReplyType) {
        this.replyType = pReplyType;
    }

    public void setReply_content(String pReply_content) {
        this.reply_content = pReply_content;
    }

    public void setReply_time(Long pReply_time) {
        this.reply_time = pReply_time;
    }

    public void setTitle(String pTitle) {
        this.title = pTitle;
    }

    public void setToolbarType(String pToolbarType) {
        this.toolbarType = pToolbarType;
    }

    public void setUrl(String pUrl) {
        this.url = pUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.content);
        dest.writeString(this.logo);
        dest.writeString(this.replyType);
        dest.writeString(this.reply_content);
        dest.writeValue(this.reply_time);
        dest.writeString(this.title);
        dest.writeString(this.toolbarType);
        dest.writeString(this.url);
    }
}
