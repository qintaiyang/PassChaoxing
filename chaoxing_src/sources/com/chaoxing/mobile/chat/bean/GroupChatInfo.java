package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GroupChatInfo implements Parcelable {
    public static final Parcelable.Creator<GroupChatInfo> CREATOR = new C8582a();
    private int circleId;
    private String circleName;
    private String groupChatId;
    private String lcGroupChatType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.GroupChatInfo$a */
    public class C8582a implements Parcelable.Creator<GroupChatInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupChatInfo createFromParcel(Parcel source) {
            return new GroupChatInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupChatInfo[] newArray(int size) {
            return new GroupChatInfo[size];
        }
    }

    public GroupChatInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GroupChatInfo(Parcel in2) {
        this.circleId = in2.readInt();
        this.circleName = in2.readString();
        this.groupChatId = in2.readString();
        this.lcGroupChatType = in2.readString();
    }

    public int getCircleId() {
        return this.circleId;
    }

    public String getCircleName() {
        return this.circleName;
    }

    public String getGroupChatId() {
        return this.groupChatId;
    }

    public String getLcGroupChatType() {
        return this.lcGroupChatType;
    }

    public void setCircleId(int circleId) {
        this.circleId = circleId;
    }

    public void setCircleName(String circleName) {
        this.circleName = circleName;
    }

    public void setGroupChatId(String groupChatId) {
        this.groupChatId = groupChatId;
    }

    public void setLcGroupChatType(String lcGroupChatType) {
        this.lcGroupChatType = lcGroupChatType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.circleId);
        dest.writeString(this.circleName);
        dest.writeString(this.groupChatId);
        dest.writeString(this.lcGroupChatType);
    }
}
