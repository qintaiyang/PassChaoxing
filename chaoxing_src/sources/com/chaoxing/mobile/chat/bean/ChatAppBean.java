package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatAppBean implements Parcelable {
    public static final Parcelable.Creator<ChatAppBean> CREATOR = new C8565a();
    private String appIcon;
    private String appId;
    private String appName;
    private String attachment;
    private String chatId;

    /* renamed from: id */
    private String f28135id;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.ChatAppBean$a */
    public class C8565a implements Parcelable.Creator<ChatAppBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChatAppBean createFromParcel(Parcel in2) {
            return new ChatAppBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChatAppBean[] newArray(int size) {
            return new ChatAppBean[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAppIcon() {
        return this.appIcon;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getAppName() {
        return this.appName;
    }

    public String getAttachment() {
        return this.attachment;
    }

    public String getChatId() {
        return this.chatId;
    }

    public String getId() {
        return this.f28135id;
    }

    public void setAppIcon(String appIcon) {
        this.appIcon = appIcon;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    public void setAttachment(String attachment) {
        this.attachment = attachment;
    }

    public void setChatId(String chatId) {
        this.chatId = chatId;
    }

    public void setId(String id2) {
        this.f28135id = id2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.appIcon);
        dest.writeString(this.appId);
        dest.writeString(this.appName);
        dest.writeString(this.attachment);
        dest.writeString(this.chatId);
        dest.writeString(this.f28135id);
    }

    public ChatAppBean(Parcel in2) {
        this.appIcon = in2.readString();
        this.appId = in2.readString();
        this.appName = in2.readString();
        this.attachment = in2.readString();
        this.chatId = in2.readString();
        this.f28135id = in2.readString();
    }
}
