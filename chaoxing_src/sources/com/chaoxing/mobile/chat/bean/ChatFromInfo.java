package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatFromInfo implements Parcelable {
    public static final Parcelable.Creator<ChatFromInfo> CREATOR = new C8566a();
    private String dataInfo;
    private String puid;
    private int type;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.ChatFromInfo$a */
    public class C8566a implements Parcelable.Creator<ChatFromInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChatFromInfo createFromParcel(Parcel source) {
            return new ChatFromInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChatFromInfo[] newArray(int size) {
            return new ChatFromInfo[size];
        }
    }

    public ChatFromInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ChatFromInfo(Parcel in2) {
        this.uid = in2.readString();
        this.puid = in2.readString();
        this.type = in2.readInt();
        this.dataInfo = in2.readString();
    }

    public String getDataInfo() {
        return this.dataInfo;
    }

    public String getPuid() {
        return this.puid;
    }

    public int getType() {
        return this.type;
    }

    public String getUid() {
        return this.uid;
    }

    public void setDataInfo(String dataInfo) {
        this.dataInfo = dataInfo;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uid);
        dest.writeString(this.puid);
        dest.writeInt(this.type);
        dest.writeString(this.dataInfo);
    }
}
