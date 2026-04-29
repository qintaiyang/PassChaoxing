package com.chaoxing.aicore.coze.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.aicore.data.AiRelationQuestion;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CozeMessageData implements Parcelable {
    public static final Parcelable.Creator<CozeMessageData> CREATOR = new C5697a();
    private String bot_id;
    private String bot_name;
    private String chat_id;
    private long completed_at;
    private String content;
    private String content_type;
    private String conversation_id;
    private long created_at;
    private List<AiRelationQuestion> followupList;

    /* renamed from: id */
    private String f16953id;
    private boolean isThoughtExpand;
    private CozeMessageError last_error;
    private String reasoning_content;
    private String role;
    private String section_id;
    private String status;
    private long thoughtTime;
    private String type;
    private CozeMessageUsage usage;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.coze.bean.CozeMessageData$a */
    public class C5697a implements Parcelable.Creator<CozeMessageData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CozeMessageData createFromParcel(Parcel in2) {
            return new CozeMessageData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CozeMessageData[] newArray(int size) {
            return new CozeMessageData[size];
        }
    }

    public CozeMessageData() {
        this.isThoughtExpand = true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBot_id() {
        return this.bot_id;
    }

    public String getBot_name() {
        return this.bot_name;
    }

    public String getChat_id() {
        return this.chat_id;
    }

    public long getCompleted_at() {
        return this.completed_at;
    }

    public String getContent() {
        String str = this.content;
        return str == null ? "" : str;
    }

    public String getContent_type() {
        return this.content_type;
    }

    public String getConversation_id() {
        return this.conversation_id;
    }

    public long getCreated_at() {
        return this.created_at;
    }

    public List<AiRelationQuestion> getFollowupList() {
        return this.followupList;
    }

    public String getId() {
        return this.f16953id;
    }

    public CozeMessageError getLast_error() {
        return this.last_error;
    }

    public String getReasoning_content() {
        String str = this.reasoning_content;
        return str == null ? "" : str;
    }

    public String getRole() {
        return this.role;
    }

    public String getSection_id() {
        return this.section_id;
    }

    public String getStatus() {
        return this.status;
    }

    public long getThoughtTime() {
        return this.thoughtTime;
    }

    public String getType() {
        return this.type;
    }

    public CozeMessageUsage getUsage() {
        return this.usage;
    }

    public boolean isThoughtExpand() {
        return this.isThoughtExpand;
    }

    public void setBot_id(String bot_id) {
        this.bot_id = bot_id;
    }

    public void setBot_name(String bot_name) {
        this.bot_name = bot_name;
    }

    public void setChat_id(String chat_id) {
        this.chat_id = chat_id;
    }

    public void setCompleted_at(long completed_at) {
        this.completed_at = completed_at;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setContent_type(String content_type) {
        this.content_type = content_type;
    }

    public void setConversation_id(String conversation_id) {
        this.conversation_id = conversation_id;
    }

    public void setCreated_at(long created_at) {
        this.created_at = created_at;
    }

    public void setFollowupList(List<AiRelationQuestion> followupList) {
        this.followupList = followupList;
    }

    public void setId(String id2) {
        this.f16953id = id2;
    }

    public void setLast_error(CozeMessageError last_error) {
        this.last_error = last_error;
    }

    public void setReasoning_content(String reasoning_content) {
        this.reasoning_content = reasoning_content;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setSection_id(String section_id) {
        this.section_id = section_id;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setThoughtExpand(boolean thoughtExpand) {
        this.isThoughtExpand = thoughtExpand;
    }

    public void setThoughtTime(long thoughtTime) {
        this.thoughtTime = thoughtTime;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setUsage(CozeMessageUsage usage) {
        this.usage = usage;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f16953id);
        parcel.writeString(this.chat_id);
        parcel.writeString(this.conversation_id);
        parcel.writeString(this.section_id);
        parcel.writeString(this.bot_id);
        parcel.writeString(this.bot_name);
        parcel.writeString(this.role);
        parcel.writeString(this.type);
        parcel.writeString(this.content);
        parcel.writeString(this.reasoning_content);
        parcel.writeString(this.content_type);
        parcel.writeString(this.status);
        parcel.writeParcelable(this.last_error, i11);
        parcel.writeParcelable(this.usage, i11);
        parcel.writeByte(this.isThoughtExpand ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.thoughtTime);
        parcel.writeLong(this.created_at);
        parcel.writeLong(this.completed_at);
    }

    public CozeMessageData(Parcel in2) {
        this.isThoughtExpand = true;
        this.f16953id = in2.readString();
        this.chat_id = in2.readString();
        this.conversation_id = in2.readString();
        this.section_id = in2.readString();
        this.bot_id = in2.readString();
        this.bot_name = in2.readString();
        this.role = in2.readString();
        this.type = in2.readString();
        this.content = in2.readString();
        this.reasoning_content = in2.readString();
        this.content_type = in2.readString();
        this.status = in2.readString();
        this.last_error = (CozeMessageError) in2.readParcelable(CozeMessageError.class.getClassLoader());
        this.usage = (CozeMessageUsage) in2.readParcelable(CozeMessageUsage.class.getClassLoader());
        this.isThoughtExpand = in2.readByte() != 0;
        this.thoughtTime = in2.readLong();
        this.created_at = in2.readLong();
        this.completed_at = in2.readLong();
    }
}
