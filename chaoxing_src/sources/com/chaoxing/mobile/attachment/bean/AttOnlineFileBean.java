package com.chaoxing.mobile.attachment.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttOnlineFileBean implements Parcelable {
    public static final Parcelable.Creator<AttOnlineFileBean> CREATOR = new C8286a();
    private String conversationId;
    private int icon;

    /* renamed from: id */
    private String f27083id;
    private boolean isFolder;
    private String messageId;
    private String name;
    private long size;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.bean.AttOnlineFileBean$a */
    public class C8286a implements Parcelable.Creator<AttOnlineFileBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttOnlineFileBean createFromParcel(Parcel parcel) {
            return new AttOnlineFileBean(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttOnlineFileBean[] newArray(int i11) {
            return new AttOnlineFileBean[i11];
        }
    }

    public AttOnlineFileBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttOnlineFileBean(Parcel parcel) {
        this.f27083id = parcel.readString();
        this.name = parcel.readString();
        this.conversationId = parcel.readString();
        this.messageId = parcel.readString();
        this.icon = parcel.readInt();
        this.size = parcel.readLong();
        this.isFolder = parcel.readByte() != 0;
    }

    public String getConversationId() {
        return this.conversationId;
    }

    public int getIcon() {
        return this.icon;
    }

    public String getId() {
        return this.f27083id;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public String getName() {
        return this.name;
    }

    public long getSize() {
        return this.size;
    }

    public boolean isFolder() {
        return this.isFolder;
    }

    public void setConversationId(String str) {
        this.conversationId = str;
    }

    public void setFolder(boolean z11) {
        this.isFolder = z11;
    }

    public void setIcon(int i11) {
        this.icon = i11;
    }

    public void setId(String str) {
        this.f27083id = str;
    }

    public void setMessageId(String str) {
        this.messageId = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSize(long j11) {
        this.size = j11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f27083id);
        parcel.writeString(this.name);
        parcel.writeString(this.conversationId);
        parcel.writeString(this.messageId);
        parcel.writeInt(this.icon);
        parcel.writeLong(this.size);
        parcel.writeByte(this.isFolder ? (byte) 1 : (byte) 0);
    }
}
