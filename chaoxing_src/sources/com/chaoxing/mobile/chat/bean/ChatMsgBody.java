package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatMsgBody implements Parcelable {
    public static final Parcelable.Creator<ChatMsgBody> CREATOR = new C8570a();
    private String content;
    private boolean isText;
    private String remotePath;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.ChatMsgBody$a */
    public class C8570a implements Parcelable.Creator<ChatMsgBody> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChatMsgBody createFromParcel(Parcel source) {
            return new ChatMsgBody(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChatMsgBody[] newArray(int size) {
            return new ChatMsgBody[size];
        }
    }

    public ChatMsgBody() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ChatMsgBody(Parcel in2) {
        this.remotePath = in2.readString();
        this.content = in2.readString();
        this.isText = in2.readByte() != 0;
    }

    public String getContent() {
        return this.content;
    }

    public String getRemotePath() {
        return this.remotePath;
    }

    public boolean isText() {
        return this.isText;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setRemotePath(String remotePath) {
        this.remotePath = remotePath;
    }

    public void setText(boolean text) {
        this.isText = text;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.remotePath);
        parcel.writeString(this.content);
        parcel.writeByte(this.isText ? (byte) 1 : (byte) 0);
    }

    public void readFromParcel(Parcel source) {
        boolean z11;
        this.remotePath = source.readString();
        this.content = source.readString();
        if (source.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.isText = z11;
    }
}
