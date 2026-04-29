package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CommentValudateBean implements Parcelable {
    public static final Parcelable.Creator<CommentValudateBean> CREATOR = new C13683a();
    private int cataid;
    private String cataname;
    private long disposetime;
    private String fname;
    private String gid;
    private String gname;

    /* renamed from: id */
    private int f46913id;
    private int isCheck;
    private int isread;
    private List<String> logos;
    private String msg;
    private int msgtype;
    private String name;
    private int receive;
    private String receivename;
    private int sender;
    private String senderlogo;
    private String sendername;
    private long sendtime;
    private int status;
    private String tid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.CommentValudateBean$a */
    public class C13683a implements Parcelable.Creator<CommentValudateBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CommentValudateBean createFromParcel(Parcel source) {
            return new CommentValudateBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CommentValudateBean[] newArray(int size) {
            return new CommentValudateBean[size];
        }
    }

    public CommentValudateBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CommentValudateBean(Parcel in2) {
        this.cataid = in2.readInt();
        this.cataname = in2.readString();
        this.disposetime = in2.readLong();
        this.gid = in2.readString();
        this.gname = in2.readString();
        this.f46913id = in2.readInt();
        this.isread = in2.readInt();
        this.msg = in2.readString();
        this.msgtype = in2.readInt();
        this.name = in2.readString();
        this.receive = in2.readInt();
        this.receivename = in2.readString();
        this.sender = in2.readInt();
        this.sendername = in2.readString();
        this.sendtime = in2.readLong();
        this.status = in2.readInt();
        this.logos = in2.createStringArrayList();
        this.fname = in2.readString();
        this.isCheck = in2.readInt();
        this.tid = in2.readString();
        this.senderlogo = in2.readString();
    }

    public int getCataid() {
        return this.cataid;
    }

    public String getCataname() {
        return this.cataname;
    }

    public long getDisposetime() {
        return this.disposetime;
    }

    public String getFname() {
        return this.fname;
    }

    public String getGid() {
        return this.gid;
    }

    public String getGname() {
        return this.gname;
    }

    public int getId() {
        return this.f46913id;
    }

    public int getIscheck() {
        return this.isCheck;
    }

    public int getIsread() {
        return this.isread;
    }

    public List<String> getLogos() {
        return this.logos;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getMsgtype() {
        return this.msgtype;
    }

    public String getName() {
        return this.name;
    }

    public int getReceive() {
        return this.receive;
    }

    public String getReceivename() {
        return this.receivename;
    }

    public int getSender() {
        return this.sender;
    }

    public String getSenderlogo() {
        return this.senderlogo;
    }

    public String getSendername() {
        return this.sendername;
    }

    public long getSendtime() {
        return this.sendtime;
    }

    public int getStatus() {
        return this.status;
    }

    public String getTid() {
        return this.tid;
    }

    public void setCataid(int cataid) {
        this.cataid = cataid;
    }

    public void setCataname(String cataname) {
        this.cataname = cataname;
    }

    public void setDisposetime(long disposetime) {
        this.disposetime = disposetime;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public void setGid(String gid) {
        this.gid = gid;
    }

    public void setGname(String gname) {
        this.gname = gname;
    }

    public void setId(int id2) {
        this.f46913id = id2;
    }

    public void setIscheck(int ischeck) {
        this.isCheck = ischeck;
    }

    public void setIsread(int isread) {
        this.isread = isread;
    }

    public void setLogos(List<String> logos) {
        this.logos = logos;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setMsgtype(int msgtype) {
        this.msgtype = msgtype;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setReceive(int receive) {
        this.receive = receive;
    }

    public void setReceivename(String receivename) {
        this.receivename = receivename;
    }

    public void setSender(int sender) {
        this.sender = sender;
    }

    public void setSenderlogo(String pSenderlogo) {
        this.senderlogo = pSenderlogo;
    }

    public void setSendername(String sendername) {
        this.sendername = sendername;
    }

    public void setSendtime(long sendtime) {
        this.sendtime = sendtime;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setTid(String tid) {
        this.tid = tid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.cataid);
        dest.writeString(this.cataname);
        dest.writeLong(this.disposetime);
        dest.writeString(this.gid);
        dest.writeString(this.gname);
        dest.writeInt(this.f46913id);
        dest.writeInt(this.isread);
        dest.writeString(this.msg);
        dest.writeInt(this.msgtype);
        dest.writeString(this.name);
        dest.writeInt(this.receive);
        dest.writeString(this.receivename);
        dest.writeInt(this.sender);
        dest.writeString(this.sendername);
        dest.writeLong(this.sendtime);
        dest.writeInt(this.status);
        dest.writeStringList(this.logos);
        dest.writeString(this.fname);
        dest.writeInt(this.isCheck);
        dest.writeString(this.tid);
        dest.writeString(this.senderlogo);
    }
}
