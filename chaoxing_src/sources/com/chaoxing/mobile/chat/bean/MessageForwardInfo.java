package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.Attachment;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MessageForwardInfo implements Parcelable {
    public static final Parcelable.Creator<MessageForwardInfo> CREATOR = new C8592a();
    private Attachment attach;
    private MessageForwardItem messageForwardItem;
    private String msgId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.MessageForwardInfo$a */
    public class C8592a implements Parcelable.Creator<MessageForwardInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MessageForwardInfo createFromParcel(Parcel source) {
            return new MessageForwardInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MessageForwardInfo[] newArray(int size) {
            return new MessageForwardInfo[size];
        }
    }

    public MessageForwardInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MessageForwardInfo(Parcel in2) {
        this.msgId = in2.readString();
        this.attach = (Attachment) in2.readParcelable(Attachment.class.getClassLoader());
        this.messageForwardItem = (MessageForwardItem) in2.readParcelable(MessageForwardItem.class.getClassLoader());
    }

    public Attachment getAttach() {
        return this.attach;
    }

    public MessageForwardItem getMessageForwardItem() {
        return this.messageForwardItem;
    }

    public String getMsgId() {
        return this.msgId;
    }

    public void setAttach(Attachment attach) {
        this.attach = attach;
    }

    public void setMessageForwardItem(MessageForwardItem messageForwardItem) {
        this.messageForwardItem = messageForwardItem;
    }

    public void setMsgId(String msgId) {
        this.msgId = msgId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.msgId);
        dest.writeParcelable(this.attach, flags);
        dest.writeParcelable(this.messageForwardItem, flags);
    }
}
