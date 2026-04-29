package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.ConversationInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MessageSearchResult implements Parcelable, Comparable<MessageSearchResult> {
    public static final Parcelable.Creator<MessageSearchResult> CREATOR = new C8595a();
    private ChatCourseInfo chatCourseInfo;
    private transient ConversationInfo conversationInfo;
    private int conversationType;
    private int iconType;

    /* renamed from: id */
    private String f28163id;
    private int imageResource;
    private long lastMsgTime;
    private List<EmMessage> listMsg;
    private List<String> listPic;
    private String pic;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.MessageSearchResult$a */
    public class C8595a implements Parcelable.Creator<MessageSearchResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MessageSearchResult createFromParcel(Parcel in2) {
            return new MessageSearchResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MessageSearchResult[] newArray(int size) {
            return new MessageSearchResult[size];
        }
    }

    public MessageSearchResult() {
        this.listMsg = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull MessageSearchResult result) {
        long j11 = this.lastMsgTime;
        long j12 = result.lastMsgTime;
        if (j11 == j12) {
            return 0;
        }
        return j11 < j12 ? 1 : -1;
    }

    public ChatCourseInfo getChatCourseInfo() {
        return this.chatCourseInfo;
    }

    public ConversationInfo getConversationInfo() {
        return this.conversationInfo;
    }

    public int getConversationType() {
        return this.conversationType;
    }

    public int getIconType() {
        return this.iconType;
    }

    public String getId() {
        return this.f28163id;
    }

    public int getImageResource() {
        return this.imageResource;
    }

    public long getLastMsgTime() {
        return this.lastMsgTime;
    }

    public List<EmMessage> getListMsg() {
        return this.listMsg;
    }

    public List<String> getListPic() {
        return this.listPic;
    }

    public String getPic() {
        return this.pic;
    }

    public String getTitle() {
        return this.title;
    }

    public void setChatCourseInfo(ChatCourseInfo chatCourseInfo) {
        this.chatCourseInfo = chatCourseInfo;
    }

    public void setConversationInfo(ConversationInfo conversationInfo) {
        this.conversationInfo = conversationInfo;
    }

    public void setConversationType(int conversationType) {
        this.conversationType = conversationType;
    }

    public void setIconType(int iconType) {
        this.iconType = iconType;
    }

    public void setId(String id2) {
        this.f28163id = id2;
    }

    public void setImageResource(int imageResource) {
        this.imageResource = imageResource;
    }

    public void setLastMsgTime(long lastMsgTime) {
        this.lastMsgTime = lastMsgTime;
    }

    public void setListMsg(List<EmMessage> listMsg) {
        this.listMsg = listMsg;
    }

    public void setListPic(List<String> listPic) {
        this.listPic = listPic;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f28163id);
        dest.writeString(this.title);
        dest.writeString(this.pic);
        dest.writeStringList(this.listPic);
        dest.writeInt(this.imageResource);
        dest.writeInt(this.iconType);
        dest.writeTypedList(this.listMsg);
        dest.writeInt(this.conversationType);
        dest.writeParcelable(this.chatCourseInfo, flags);
        dest.writeLong(this.lastMsgTime);
    }

    public MessageSearchResult(Parcel in2) {
        this.listMsg = new ArrayList();
        this.f28163id = in2.readString();
        this.title = in2.readString();
        this.pic = in2.readString();
        this.listPic = in2.createStringArrayList();
        this.imageResource = in2.readInt();
        this.iconType = in2.readInt();
        this.listMsg = in2.createTypedArrayList(EmMessage.CREATOR);
        this.conversationType = in2.readInt();
        this.chatCourseInfo = (ChatCourseInfo) in2.readParcelable(ChatCourseInfo.class.getClassLoader());
        this.lastMsgTime = in2.readLong();
    }
}
