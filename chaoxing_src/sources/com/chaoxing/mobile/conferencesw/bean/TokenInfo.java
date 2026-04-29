package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TokenInfo implements Parcelable {
    public static final Parcelable.Creator<TokenInfo> CREATOR = new C11271a();
    private String channelId;
    private String chatId;
    private long groupid;
    private LessonGroupToken grouptokens;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.TokenInfo$a */
    public class C11271a implements Parcelable.Creator<TokenInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TokenInfo createFromParcel(Parcel in2) {
            return new TokenInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TokenInfo[] newArray(int size) {
            return new TokenInfo[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 != null && getClass() == o11.getClass()) {
            TokenInfo tokenInfo = (TokenInfo) o11;
            if (this.groupid == tokenInfo.groupid && Objects.equals(this.grouptokens, tokenInfo.grouptokens) && Objects.equals(this.chatId, tokenInfo.chatId) && Objects.equals(this.channelId, tokenInfo.channelId)) {
                return true;
            }
        }
        return false;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public String getChatId() {
        return this.chatId;
    }

    public long getGroupid() {
        return this.groupid;
    }

    public LessonGroupToken getGrouptokens() {
        return this.grouptokens;
    }

    public int hashCode() {
        return Objects.hash(this.grouptokens, this.chatId, Long.valueOf(this.groupid), this.channelId);
    }

    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    public void setChatId(String chatId) {
        this.chatId = chatId;
    }

    public void setGroupid(long groupid) {
        this.groupid = groupid;
    }

    public void setGrouptokens(LessonGroupToken grouptokens) {
        this.grouptokens = grouptokens;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.grouptokens, flags);
        dest.writeString(this.chatId);
        dest.writeLong(this.groupid);
        dest.writeString(this.channelId);
    }

    public TokenInfo(Parcel in2) {
        this.grouptokens = (LessonGroupToken) in2.readParcelable(LessonGroupToken.class.getClassLoader());
        this.chatId = in2.readString();
        this.groupid = in2.readLong();
        this.channelId = in2.readString();
    }
}
