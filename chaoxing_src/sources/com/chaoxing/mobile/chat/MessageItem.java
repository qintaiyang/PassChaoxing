package com.chaoxing.mobile.chat;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MessageItem implements Parcelable {
    public static final Parcelable.Creator<MessageItem> CREATOR = new C8551a();
    private String deleteUrl;
    private int desType;
    private String desUrl;

    /* renamed from: id */
    private int f28054id;
    private int isRead;
    private String logo;
    private List<String> subtitle;
    private long time;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.MessageItem$a */
    public class C8551a implements Parcelable.Creator<MessageItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MessageItem createFromParcel(Parcel source) {
            return new MessageItem(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MessageItem[] newArray(int size) {
            return new MessageItem[size];
        }
    }

    public MessageItem() {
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
            MessageItem messageItem = (MessageItem) o11;
            int i11 = this.f28054id;
            if (i11 != 0 && i11 == messageItem.f28054id) {
                return true;
            }
        }
        return false;
    }

    public MessageItem(Parcel in2) {
        this.f28054id = in2.readInt();
        this.title = in2.readString();
        this.logo = in2.readString();
        this.time = in2.readLong();
        this.subtitle = in2.createStringArrayList();
        this.isRead = in2.readInt();
        this.desType = in2.readInt();
        this.desUrl = in2.readString();
        this.deleteUrl = in2.readString();
    }

    public String getDeleteUrl() {
        return this.deleteUrl;
    }

    public int getDesType() {
        return this.desType;
    }

    public String getDesUrl() {
        return this.desUrl;
    }

    public int getId() {
        return this.f28054id;
    }

    public int getIsRead() {
        return this.isRead;
    }

    public String getLogo() {
        return this.logo;
    }

    public List<String> getSubtitle() {
        return this.subtitle;
    }

    public String getSubtitleStr() {
        List<String> list = this.subtitle;
        if (list == null || list.isEmpty()) {
            return null;
        }
        String str = "";
        for (int i11 = 0; i11 < this.subtitle.size(); i11++) {
            String str2 = this.subtitle.get(i11);
            if (!TextUtils.isEmpty(str2)) {
                if (str.length() != 0) {
                    str = str + "    ";
                }
                str = str + str2;
            }
        }
        return str;
    }

    public long getTime() {
        return this.time;
    }

    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.f28054id;
    }

    public void setDeleteUrl(String deleteUrl) {
        this.deleteUrl = deleteUrl;
    }

    public void setDesType(int desType) {
        this.desType = desType;
    }

    public void setDesUrl(String desUrl) {
        this.desUrl = desUrl;
    }

    public void setId(int id2) {
        this.f28054id = id2;
    }

    public void setIsRead(int isRead) {
        this.isRead = isRead;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setSubtitle(List<String> subtitle) {
        this.subtitle = subtitle;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f28054id);
        dest.writeString(this.title);
        dest.writeString(this.logo);
        dest.writeLong(this.time);
        dest.writeStringList(this.subtitle);
        dest.writeInt(this.isRead);
        dest.writeInt(this.desType);
        dest.writeString(this.desUrl);
        dest.writeString(this.deleteUrl);
    }
}
