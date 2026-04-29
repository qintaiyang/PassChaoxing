package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.attachment.Attachment;
import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MessageForwardItem implements Parcelable, Comparable<MessageForwardItem> {
    public static final Parcelable.Creator<MessageForwardItem> CREATOR = new C8593a();
    private List<Attachment> attachment;
    private String content;
    private transient File file;
    private transient String imageUrl;
    private String msgId;
    private long send_time;
    private transient String text;
    private String textMixings;
    private int type;
    private String uid;
    private transient long voiceLength;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.MessageForwardItem$a */
    public class C8593a implements Parcelable.Creator<MessageForwardItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MessageForwardItem createFromParcel(Parcel source) {
            return new MessageForwardItem(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MessageForwardItem[] newArray(int size) {
            return new MessageForwardItem[size];
        }
    }

    public MessageForwardItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MessageForwardItem(Parcel in2) {
        this.msgId = in2.readString();
        this.uid = in2.readString();
        this.type = in2.readInt();
        this.content = in2.readString();
        this.textMixings = in2.readString();
        this.send_time = in2.readLong();
        this.attachment = in2.createTypedArrayList(Attachment.CREATOR);
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull MessageForwardItem messageForwardItem) {
        long j11 = this.send_time;
        long j12 = messageForwardItem.send_time;
        if (j11 == j12) {
            return 0;
        }
        return j11 < j12 ? -1 : 1;
    }

    public List<Attachment> getAttachment() {
        return this.attachment;
    }

    public String getContent() {
        return this.content;
    }

    public File getFile() {
        return this.file;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getMsgId() {
        return this.msgId;
    }

    public long getSend_time() {
        return this.send_time;
    }

    public String getText() {
        return this.text;
    }

    public String getTextMixings() {
        return this.textMixings;
    }

    public int getType() {
        return this.type;
    }

    public String getUid() {
        return this.uid;
    }

    public long getVoiceLength() {
        return this.voiceLength;
    }

    public void setAttachment(List<Attachment> attachment) {
        this.attachment = attachment;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setFile(File file) {
        this.file = file;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setMsgId(String msgId) {
        this.msgId = msgId;
    }

    public void setSend_time(long send_time) {
        this.send_time = send_time;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setTextMixings(String textMixings) {
        this.textMixings = textMixings;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setVoiceLength(long voiceLength) {
        this.voiceLength = voiceLength;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.msgId);
        dest.writeString(this.uid);
        dest.writeInt(this.type);
        dest.writeString(this.content);
        dest.writeString(this.textMixings);
        dest.writeLong(this.send_time);
        dest.writeTypedList(this.attachment);
    }
}
