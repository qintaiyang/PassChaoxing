package com.chaoxing.mobile.study.home.mainpage.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ChannelItem implements Parcelable {
    public static final Parcelable.Creator<ChannelItem> CREATOR = new C22234a();
    private boolean canEdit;
    private String channel;
    private List<ChannelItem> children;
    private int enable;

    /* renamed from: id */
    private int f81993id;
    private int level;
    private int parentId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.bean.ChannelItem$a */
    public class C22234a implements Parcelable.Creator<ChannelItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChannelItem createFromParcel(Parcel in2) {
            return new ChannelItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChannelItem[] newArray(int size) {
            return new ChannelItem[size];
        }
    }

    public ChannelItem(int id2, String channel) {
        this.f81993id = id2;
        this.channel = channel;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getChannel() {
        return this.channel;
    }

    public List<ChannelItem> getChildren() {
        return this.children;
    }

    public int getEnable() {
        return this.enable;
    }

    public int getId() {
        return this.f81993id;
    }

    public int getLevel() {
        return this.level;
    }

    public int getParentId() {
        return this.parentId;
    }

    public boolean isCanEdit() {
        return this.canEdit;
    }

    public void setCanEdit(boolean canEdit) {
        this.canEdit = canEdit;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public void setChildren(List<ChannelItem> children) {
        this.children = children;
    }

    public void setEnable(int enable) {
        this.enable = enable;
    }

    public void setId(int id2) {
        this.f81993id = id2;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setParentId(int parentId) {
        this.parentId = parentId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f81993id);
        parcel.writeString(this.channel);
        parcel.writeInt(this.enable);
        parcel.writeByte(this.canEdit ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.parentId);
        parcel.writeInt(this.level);
        parcel.writeTypedList(this.children);
    }

    public ChannelItem(Parcel in2) {
        this.f81993id = in2.readInt();
        this.channel = in2.readString();
        this.enable = in2.readInt();
        this.canEdit = in2.readByte() != 0;
        this.parentId = in2.readInt();
        this.level = in2.readInt();
        this.children = in2.createTypedArrayList(CREATOR);
    }
}
