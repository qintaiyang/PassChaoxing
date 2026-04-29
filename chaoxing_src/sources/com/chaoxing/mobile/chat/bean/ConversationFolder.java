package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationFolder implements Parcelable {
    public static final Parcelable.Creator<ConversationFolder> CREATOR = new C8574a();
    private long createTime;

    /* renamed from: id */
    private String f28152id;
    private int ignored;
    private int level;
    private ArrayList<String> listSubFolder;
    private ArrayList<ConversationItem> mlist;
    private String name;
    private String pid;
    private long updateTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.ConversationFolder$a */
    public class C8574a implements Parcelable.Creator<ConversationFolder> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConversationFolder createFromParcel(Parcel source) {
            return new ConversationFolder(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ConversationFolder[] newArray(int size) {
            return new ConversationFolder[size];
        }
    }

    public ConversationFolder() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ConversationFolder(Parcel in2) {
        this.f28152id = in2.readString();
        this.name = in2.readString();
        this.createTime = in2.readLong();
        this.updateTime = in2.readLong();
        this.level = in2.readInt();
        this.pid = in2.readString();
        this.ignored = in2.readInt();
        this.listSubFolder = in2.createStringArrayList();
        this.mlist = in2.createTypedArrayList(ConversationItem.CREATOR);
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getId() {
        return this.f28152id;
    }

    public int getIgnored() {
        return this.ignored;
    }

    public int getLevel() {
        return this.level;
    }

    public ArrayList<String> getListSubFolder() {
        return this.listSubFolder;
    }

    public ArrayList<ConversationItem> getMlist() {
        return this.mlist;
    }

    public String getName() {
        return this.name;
    }

    public String getPid() {
        return this.pid;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public boolean isLevel1() {
        return TextUtils.isEmpty(this.pid) || "0".equals(this.pid);
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setId(String id2) {
        this.f28152id = id2;
    }

    public void setIgnored(int ignored) {
        this.ignored = ignored;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setListSubFolder(ArrayList<String> listSubFolder) {
        this.listSubFolder = listSubFolder;
    }

    public void setMlist(ArrayList<ConversationItem> mlist) {
        this.mlist = mlist;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f28152id);
        dest.writeString(this.name);
        dest.writeLong(this.createTime);
        dest.writeLong(this.updateTime);
        dest.writeInt(this.level);
        dest.writeString(this.pid);
        dest.writeInt(this.ignored);
        dest.writeStringList(this.listSubFolder);
        dest.writeTypedList(this.mlist);
    }
}
