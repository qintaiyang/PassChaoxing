package com.chaoxing.aicore.coze.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CozeHistory implements Parcelable {
    public static final Parcelable.Creator<CozeHistory> CREATOR = new C5695a();
    private String content;
    private String conversationId;

    /* renamed from: id */
    private String f16952id;
    private int parise;
    private int recordType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.coze.bean.CozeHistory$a */
    public class C5695a implements Parcelable.Creator<CozeHistory> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CozeHistory createFromParcel(Parcel in2) {
            return new CozeHistory(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CozeHistory[] newArray(int size) {
            return new CozeHistory[size];
        }
    }

    public CozeHistory() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CozeHistory(Parcel in2) {
        this.f16952id = in2.readString();
        this.conversationId = in2.readString();
        this.recordType = in2.readInt();
        this.content = in2.readString();
        this.parise = in2.readInt();
    }

    public String getContent() {
        return this.content;
    }

    public String getConversationId() {
        return this.conversationId;
    }

    public String getId() {
        return this.f16952id;
    }

    public int getParise() {
        return this.parise;
    }

    public int getRecordType() {
        return this.recordType;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setConversationId(String conversationId) {
        this.conversationId = conversationId;
    }

    public void setId(String id2) {
        this.f16952id = id2;
    }

    public void setParise(int parise) {
        this.parise = parise;
    }

    public void setRecordType(int recordType) {
        this.recordType = recordType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.f16952id);
        dest.writeString(this.conversationId);
        dest.writeInt(this.recordType);
        dest.writeString(this.content);
        dest.writeInt(this.parise);
    }
}
