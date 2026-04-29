package com.chaoxing.aicore.platform.learning.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningConversation implements Parcelable {
    public static final Parcelable.Creator<LearningConversation> CREATOR = new C5839a();
    private String conversationid;
    private int mode;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.learning.model.LearningConversation$a */
    public class C5839a implements Parcelable.Creator<LearningConversation> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LearningConversation createFromParcel(Parcel in2) {
            return new LearningConversation(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LearningConversation[] newArray(int size) {
            return new LearningConversation[size];
        }
    }

    public LearningConversation() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LearningConversation(Parcel in2) {
        this.conversationid = in2.readString();
        this.mode = in2.readInt();
    }

    public String getConversationid() {
        return this.conversationid;
    }

    public int getMode() {
        return this.mode;
    }

    public void setConversationid(String conversationid) {
        this.conversationid = conversationid;
    }

    public void setMode(int mode) {
        this.mode = mode;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.conversationid);
        dest.writeInt(this.mode);
    }
}
