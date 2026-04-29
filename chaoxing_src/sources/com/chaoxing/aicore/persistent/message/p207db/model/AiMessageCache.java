package com.chaoxing.aicore.persistent.message.p207db.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(indices = {@Index({"uid", "to_uid"}), @Index(unique = true, value = {"msg_id"})}, tableName = "ai_message_cache")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiMessageCache implements Parcelable {
    public static final Parcelable.Creator<AiMessageCache> CREATOR = new C5797a();
    private long create_time;
    private String cx_agent_session_id;
    private int delete_state;
    private String extra;

    /* renamed from: id */
    @PrimaryKey(autoGenerate = true)
    private long f17056id;
    private String msg;
    private String msg_id;

    @ColumnInfo(defaultValue = "1", name = "msg_state")
    private int msg_state;
    private String msg_type;
    private String platform;
    private int play_state;
    private int read_state;
    private String robot_id;
    private String s_conversation_id;
    private String s_message_id;
    private String taskId;
    private String taskName;
    private String to_uid;
    private String uid;
    private long update_time;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.message.db.model.AiMessageCache$a */
    public class C5797a implements Parcelable.Creator<AiMessageCache> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiMessageCache createFromParcel(Parcel in2) {
            return new AiMessageCache(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiMessageCache[] newArray(int size) {
            return new AiMessageCache[size];
        }
    }

    public AiMessageCache() {
        this.msg_state = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getCreate_time() {
        return this.create_time;
    }

    public String getCx_agent_session_id() {
        return this.cx_agent_session_id;
    }

    public int getDelete_state() {
        return this.delete_state;
    }

    public String getExtra() {
        return this.extra;
    }

    public long getId() {
        return this.f17056id;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getMsg_id() {
        return this.msg_id;
    }

    public int getMsg_state() {
        return this.msg_state;
    }

    public String getMsg_type() {
        return this.msg_type;
    }

    public String getPlatform() {
        return this.platform;
    }

    public int getPlay_state() {
        return this.play_state;
    }

    public int getRead_state() {
        return this.read_state;
    }

    public String getRobot_id() {
        return this.robot_id;
    }

    public String getS_conversation_id() {
        return this.s_conversation_id;
    }

    public String getS_message_id() {
        return this.s_message_id;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public String getTaskName() {
        return this.taskName;
    }

    public String getTo_uid() {
        return this.to_uid;
    }

    public String getUid() {
        return this.uid;
    }

    public long getUpdate_time() {
        return this.update_time;
    }

    public void setCreate_time(long create_time) {
        this.create_time = create_time;
    }

    public void setCx_agent_session_id(String cx_agent_session_id) {
        this.cx_agent_session_id = cx_agent_session_id;
    }

    public void setDelete_state(int delete_state) {
        this.delete_state = delete_state;
    }

    public void setExtra(String extra) {
        this.extra = extra;
    }

    public void setId(long id2) {
        this.f17056id = id2;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setMsg_id(String msg_id) {
        this.msg_id = msg_id;
    }

    public void setMsg_state(int msg_state) {
        this.msg_state = msg_state;
    }

    public void setMsg_type(String msg_type) {
        this.msg_type = msg_type;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public void setPlay_state(int play_state) {
        this.play_state = play_state;
    }

    public void setRead_state(int read_state) {
        this.read_state = read_state;
    }

    public void setRobot_id(String robot_id) {
        this.robot_id = robot_id;
    }

    public void setS_conversation_id(String s_conversation_id) {
        this.s_conversation_id = s_conversation_id;
    }

    public void setS_message_id(String s_message_id) {
        this.s_message_id = s_message_id;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public void setTo_uid(String to_uid) {
        this.to_uid = to_uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUpdate_time(long update_time) {
        this.update_time = update_time;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.f17056id);
        dest.writeString(this.msg_id);
        dest.writeString(this.uid);
        dest.writeString(this.to_uid);
        dest.writeString(this.msg_type);
        dest.writeString(this.msg);
        dest.writeInt(this.msg_state);
        dest.writeInt(this.read_state);
        dest.writeInt(this.play_state);
        dest.writeInt(this.delete_state);
        dest.writeString(this.extra);
        dest.writeLong(this.create_time);
        dest.writeLong(this.update_time);
        dest.writeString(this.s_message_id);
        dest.writeString(this.s_conversation_id);
        dest.writeString(this.cx_agent_session_id);
        dest.writeString(this.robot_id);
        dest.writeString(this.platform);
        dest.writeString(this.taskName);
        dest.writeString(this.taskId);
    }

    public AiMessageCache(Parcel in2) {
        this.msg_state = 1;
        this.f17056id = in2.readLong();
        this.msg_id = in2.readString();
        this.uid = in2.readString();
        this.to_uid = in2.readString();
        this.msg_type = in2.readString();
        this.msg = in2.readString();
        this.msg_state = in2.readInt();
        this.read_state = in2.readInt();
        this.play_state = in2.readInt();
        this.delete_state = in2.readInt();
        this.extra = in2.readString();
        this.create_time = in2.readLong();
        this.update_time = in2.readLong();
        this.s_message_id = in2.readString();
        this.s_conversation_id = in2.readString();
        this.cx_agent_session_id = in2.readString();
        this.robot_id = in2.readString();
        this.platform = in2.readString();
        this.taskName = in2.readString();
        this.taskId = in2.readString();
    }
}
