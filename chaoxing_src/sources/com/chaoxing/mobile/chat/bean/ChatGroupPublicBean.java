package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatGroupPublicBean implements Parcelable {
    public static final Parcelable.Creator<ChatGroupPublicBean> CREATOR = new C8568a();
    private String content;
    private String createName;
    private String createPuid;
    private long insertTime;
    private String title;
    private long updateTime;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.ChatGroupPublicBean$a */
    public class C8568a implements Parcelable.Creator<ChatGroupPublicBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChatGroupPublicBean createFromParcel(Parcel in2) {
            return new ChatGroupPublicBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChatGroupPublicBean[] newArray(int size) {
            return new ChatGroupPublicBean[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getContent() {
        return this.content;
    }

    public String getCreateName() {
        return this.createName;
    }

    public String getCreatePuid() {
        return this.createPuid;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public String getTitle() {
        return this.title;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUrl() {
        return this.url;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCreateName(String createName) {
        this.createName = createName;
    }

    public void setCreatePuid(String createPuid) {
        this.createPuid = createPuid;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.insertTime);
        dest.writeString(this.createPuid);
        dest.writeLong(this.updateTime);
        dest.writeString(this.content);
        dest.writeString(this.title);
        dest.writeString(this.createName);
        dest.writeString(this.url);
    }

    public ChatGroupPublicBean(Parcel in2) {
        this.insertTime = in2.readLong();
        this.createPuid = in2.readString();
        this.updateTime = in2.readLong();
        this.content = in2.readString();
        this.title = in2.readString();
        this.createName = in2.readString();
        this.url = in2.readString();
    }
}
