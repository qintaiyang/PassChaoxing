package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.mobile.attachment.Attachment;
import java.util.Objects;
import ne.C37914j;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MessageFileInfo implements Parcelable {
    public static final Parcelable.Creator<MessageFileInfo> CREATOR = new C8591a();
    private String attachStr;
    private Attachment attachment;
    private int attachmentType;
    private String conversationId;

    /* renamed from: id */
    private int f28161id;
    private String msgId;
    private String name;
    private long send_time;
    private int status;
    private int sync;
    private String title;
    private long topTime;
    private String tuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.MessageFileInfo$a */
    public class C8591a implements Parcelable.Creator<MessageFileInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MessageFileInfo createFromParcel(Parcel source) {
            return new MessageFileInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MessageFileInfo[] newArray(int size) {
            return new MessageFileInfo[size];
        }
    }

    public MessageFileInfo() {
    }

    public void clearAttachStr() {
        this.attachStr = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MessageFileInfo(Parcel in2) {
        this.f28161id = in2.readInt();
        this.conversationId = in2.readString();
        this.msgId = in2.readString();
        this.attachment = (Attachment) in2.readParcelable(Attachment.class.getClassLoader());
        this.attachStr = in2.readString();
        this.send_time = in2.readLong();
        this.title = in2.readString();
        this.tuid = in2.readString();
        this.name = in2.readString();
        this.status = in2.readInt();
        this.sync = in2.readInt();
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || getClass() != o11.getClass()) {
            return false;
        }
        return Objects.equals(this.msgId, ((MessageFileInfo) o11).msgId);
    }

    public String getAttachStr() {
        if (TextUtils.isEmpty(this.attachStr) && this.attachment != null) {
            this.attachStr = C41243d.m166798a().m107913D(this.attachment);
        }
        return this.attachStr;
    }

    public Attachment getAttachment() {
        if (this.attachment == null && !TextUtils.isEmpty(this.attachStr)) {
            Attachment attachmentM156009a = C37914j.m156009a(this.attachStr);
            this.attachment = attachmentM156009a;
            if (attachmentM156009a != null) {
                setAttachmentType(attachmentM156009a.getAttachmentType());
            }
        }
        return this.attachment;
    }

    public int getAttachmentType() {
        return this.attachmentType;
    }

    public String getConversationId() {
        return this.conversationId;
    }

    public int getId() {
        return this.f28161id;
    }

    public String getMsgId() {
        return this.msgId;
    }

    public String getName() {
        return this.name;
    }

    public long getSend_time() {
        return this.send_time;
    }

    public int getStatus() {
        return this.status;
    }

    public int getSync() {
        return this.sync;
    }

    public String getTitle() {
        return this.title;
    }

    public long getTopTime() {
        return this.topTime;
    }

    public String getTuid() {
        return this.tuid;
    }

    public int hashCode() {
        return Objects.hash(this.msgId);
    }

    public void setAttachStr(String attachStr) {
        this.attachStr = attachStr;
        this.attachment = null;
    }

    public void setAttachment(Attachment attach) {
        this.attachment = attach;
        this.attachStr = null;
    }

    public void setAttachmentType(int attachmentType) {
        this.attachmentType = attachmentType;
    }

    public void setConversationId(String conversationId) {
        this.conversationId = conversationId;
    }

    public void setId(int id2) {
        this.f28161id = id2;
    }

    public void setMsgId(String msgId) {
        this.msgId = msgId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSend_time(long send_time) {
        this.send_time = send_time;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setSync(int sync) {
        this.sync = sync;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTopTime(long topTime) {
        this.topTime = topTime;
    }

    public void setTuid(String tuid) {
        this.tuid = tuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f28161id);
        dest.writeString(this.conversationId);
        dest.writeString(this.msgId);
        dest.writeParcelable(this.attachment, flags);
        dest.writeString(this.attachStr);
        dest.writeLong(this.send_time);
        dest.writeString(this.title);
        dest.writeString(this.tuid);
        dest.writeString(this.name);
        dest.writeInt(this.status);
        dest.writeInt(this.sync);
    }
}
