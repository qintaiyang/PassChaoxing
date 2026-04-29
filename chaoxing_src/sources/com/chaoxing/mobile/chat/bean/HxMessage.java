package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class HxMessage implements Parcelable {
    public static final Parcelable.Creator<HxMessage> CREATOR = new C8583a();
    private int chat_man_id;
    private String chat_man_name;
    private String content;
    private String ext;
    private String hx_msg_id;
    private String icon;

    /* renamed from: id */
    private int f28159id;
    private String img_url;
    private String msg_id;
    private int msg_status;
    private long msg_time;
    private int msg_type;
    private String name;
    private int tuid;
    private String voice_url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.HxMessage$a */
    public class C8583a implements Parcelable.Creator<HxMessage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public HxMessage createFromParcel(Parcel source) {
            return new HxMessage(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public HxMessage[] newArray(int size) {
            return new HxMessage[size];
        }
    }

    public HxMessage() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public HxMessage(Parcel in2) {
        this.f28159id = in2.readInt();
        this.chat_man_id = in2.readInt();
        this.chat_man_name = in2.readString();
        this.content = in2.readString();
        this.hx_msg_id = in2.readString();
        this.msg_id = in2.readString();
        this.icon = in2.readString();
        this.ext = in2.readString();
        this.msg_status = in2.readInt();
        this.msg_time = in2.readLong();
        this.msg_type = in2.readInt();
        this.name = in2.readString();
        this.tuid = in2.readInt();
        this.voice_url = in2.readString();
        this.img_url = in2.readString();
    }

    public int getChat_man_id() {
        return this.chat_man_id;
    }

    public String getChat_man_name() {
        return this.chat_man_name;
    }

    public String getContent() {
        return this.content;
    }

    public String getExt() {
        return this.ext;
    }

    public String getHx_msg_id() {
        return this.hx_msg_id;
    }

    public String getIcon() {
        return this.icon;
    }

    public int getId() {
        return this.f28159id;
    }

    public String getImg_url() {
        return this.img_url;
    }

    public String getMsg_id() {
        return this.msg_id;
    }

    public int getMsg_status() {
        return this.msg_status;
    }

    public long getMsg_time() {
        return this.msg_time;
    }

    public int getMsg_type() {
        return this.msg_type;
    }

    public String getName() {
        return this.name;
    }

    public int getTuid() {
        return this.tuid;
    }

    public String getVoice_url() {
        return this.voice_url;
    }

    public void setChat_man_id(int chat_man_id) {
        this.chat_man_id = chat_man_id;
    }

    public void setChat_man_name(String chat_man_name) {
        this.chat_man_name = chat_man_name;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setExt(String ext) {
        this.ext = ext;
    }

    public void setHx_msg_id(String hx_msg_id) {
        this.hx_msg_id = hx_msg_id;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public void setId(int id2) {
        this.f28159id = id2;
    }

    public void setImg_url(String img_url) {
        this.img_url = img_url;
    }

    public void setMsg_id(String msg_id) {
        this.msg_id = msg_id;
    }

    public void setMsg_status(int msg_status) {
        this.msg_status = msg_status;
    }

    public void setMsg_time(long msg_time) {
        this.msg_time = msg_time;
    }

    public void setMsg_type(int msg_type) {
        this.msg_type = msg_type;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTuid(int tuid) {
        this.tuid = tuid;
    }

    public void setVoice_url(String voice_url) {
        this.voice_url = voice_url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f28159id);
        dest.writeInt(this.chat_man_id);
        dest.writeString(this.chat_man_name);
        dest.writeString(this.content);
        dest.writeString(this.hx_msg_id);
        dest.writeString(this.msg_id);
        dest.writeString(this.icon);
        dest.writeString(this.ext);
        dest.writeInt(this.msg_status);
        dest.writeLong(this.msg_time);
        dest.writeInt(this.msg_type);
        dest.writeString(this.name);
        dest.writeInt(this.tuid);
        dest.writeString(this.voice_url);
        dest.writeString(this.img_url);
    }
}
