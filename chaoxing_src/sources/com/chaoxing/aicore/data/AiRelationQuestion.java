package com.chaoxing.aicore.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.aicore.persistent.message.AiPlatform;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiRelationQuestion implements Parcelable {
    public static final Parcelable.Creator<AiRelationQuestion> CREATOR = new C5736a();
    private String appId;
    private String conversationId;
    private String platform;
    private String robotId;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.data.AiRelationQuestion$a */
    public class C5736a implements Parcelable.Creator<AiRelationQuestion> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiRelationQuestion createFromParcel(Parcel in2) {
            return new AiRelationQuestion(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiRelationQuestion[] newArray(int size) {
            return new AiRelationQuestion[size];
        }
    }

    public AiRelationQuestion() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiRelationQuestion(Parcel in2) {
        this.title = in2.readString();
        this.appId = in2.readString();
        this.robotId = in2.readString();
        this.conversationId = in2.readString();
        this.platform = in2.readString();
    }

    public String getAppId() {
        return this.appId;
    }

    public String getConversationId() {
        return this.conversationId;
    }

    public AiPlatform getPlatform() {
        return AiPlatform.get(this.platform);
    }

    public String getRobotId() {
        return this.robotId;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public void setConversationId(String conversationId) {
        this.conversationId = conversationId;
    }

    public void setRobotId(String robotId) {
        this.robotId = robotId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.title);
        dest.writeString(this.appId);
        dest.writeString(this.robotId);
        dest.writeString(this.conversationId);
        dest.writeString(this.platform);
    }

    public void setPlatform(AiPlatform platform) {
        this.platform = platform.name();
    }
}
