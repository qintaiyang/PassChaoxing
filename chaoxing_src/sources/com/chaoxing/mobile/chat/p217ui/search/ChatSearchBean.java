package com.chaoxing.mobile.chat.p217ui.search;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatSearchBean implements Parcelable {
    public static final Parcelable.Creator<ChatSearchBean> CREATOR = new C9963a();
    public static final String SOURCE_NAME_CONTACT = "联系人";
    public static final String SOURCE_NAME_MESSAGE = "消息";

    /* renamed from: ID */
    private String f33323ID;
    private int actionType;
    private String content;
    private int headerType;
    private String headerUrl;
    private boolean isTop;
    private String sourceId;
    private String sourceName;
    private long timestamp;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.search.ChatSearchBean$a */
    public class C9963a implements Parcelable.Creator<ChatSearchBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChatSearchBean createFromParcel(Parcel in2) {
            return new ChatSearchBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChatSearchBean[] newArray(int size) {
            return new ChatSearchBean[size];
        }
    }

    public ChatSearchBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ChatSearchBean(Parcel in2) {
        this.actionType = in2.readInt();
        this.headerType = in2.readInt();
        this.f33323ID = in2.readString();
        this.title = in2.readString();
        this.content = in2.readString();
        this.headerUrl = in2.readString();
        this.sourceName = in2.readString();
        this.sourceId = in2.readString();
        this.timestamp = in2.readLong();
        this.isTop = in2.readByte() != 0;
    }

    public String getContent() {
        return this.content;
    }

    public String getHeaderUrl() {
        return this.headerUrl;
    }

    public String getId() {
        return this.f33323ID;
    }

    public String getSourceId() {
        return this.sourceId;
    }

    public String getSourceName() {
        return this.sourceName;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isTop() {
        return this.isTop;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setHeaderUrl(String headerUrl) {
        this.headerUrl = headerUrl;
    }

    public void setId(String id2) {
        this.f33323ID = id2;
    }

    public void setSourceId(String sourceId) {
        this.sourceId = sourceId;
    }

    public void setSourceName(String sourceName) {
        this.sourceName = sourceName;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTop(boolean top2) {
        this.isTop = top2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeInt(this.actionType);
        parcel.writeInt(this.headerType);
        parcel.writeString(this.f33323ID);
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        parcel.writeString(this.headerUrl);
        parcel.writeString(this.sourceName);
        parcel.writeString(this.sourceId);
        parcel.writeLong(this.timestamp);
        parcel.writeByte(this.isTop ? (byte) 1 : (byte) 0);
    }

    public void setActionType(ChatSearchModelActionType actionType) {
        this.actionType = actionType.getType();
    }

    public void setHeaderType(ChatSearchModelHeaderType headerType) {
        this.headerType = headerType.getType();
    }
}
