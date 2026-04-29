package com.chaoxing.aicore.config;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiCozeConfig implements Parcelable {
    public static final Parcelable.Creator<AiCozeConfig> CREATOR = new C5684a();
    private String appId;
    private boolean isPrepared;
    private String prologue;
    private String robotIcon;
    private String robotId;
    private String robotName;
    private List<String> suggested_questions;
    private boolean upload;
    private boolean useOwnIcon;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.config.AiCozeConfig$a */
    public class C5684a implements Parcelable.Creator<AiCozeConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiCozeConfig createFromParcel(Parcel in2) {
            return new AiCozeConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiCozeConfig[] newArray(int size) {
            return new AiCozeConfig[size];
        }
    }

    public AiCozeConfig() {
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
            AiCozeConfig aiCozeConfig = (AiCozeConfig) o11;
            if (TextUtils.equals(this.appId, aiCozeConfig.appId) && TextUtils.equals(this.robotId, aiCozeConfig.robotId)) {
                return true;
            }
        }
        return false;
    }

    public AiCozeConfig(Parcel in2) {
        this.appId = in2.readString();
        this.robotId = in2.readString();
        this.robotName = in2.readString();
        this.robotIcon = in2.readString();
        this.upload = in2.readByte() != 0;
        this.prologue = in2.readString();
        this.suggested_questions = in2.createStringArrayList();
        this.isPrepared = in2.readByte() != 0;
        this.useOwnIcon = in2.readByte() != 0;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getPrologue() {
        return this.prologue;
    }

    public String getRobotIcon() {
        return this.robotIcon;
    }

    public String getRobotId() {
        return this.robotId;
    }

    public String getRobotName() {
        return this.robotName;
    }

    public List<String> getSuggested_questions() {
        return this.suggested_questions;
    }

    public boolean isPrepared() {
        return this.isPrepared;
    }

    public boolean isUpload() {
        return this.upload;
    }

    public boolean isUseOwnIcon() {
        return this.useOwnIcon;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public void setPrepared(boolean prepared) {
        this.isPrepared = prepared;
    }

    public void setPrologue(String prologue) {
        this.prologue = prologue;
    }

    public void setRobotIcon(String robotIcon) {
        this.robotIcon = robotIcon;
    }

    public void setRobotId(String robotId) {
        this.robotId = robotId;
    }

    public void setRobotName(String robotName) {
        this.robotName = robotName;
    }

    public void setSuggested_questions(List<String> suggested_questions) {
        this.suggested_questions = suggested_questions;
    }

    public void setUpload(boolean upload) {
        this.upload = upload;
    }

    public void setUseOwnIcon(boolean useOwnIcon) {
        this.useOwnIcon = useOwnIcon;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.appId);
        parcel.writeString(this.robotId);
        parcel.writeString(this.robotName);
        parcel.writeString(this.robotIcon);
        parcel.writeByte(this.upload ? (byte) 1 : (byte) 0);
        parcel.writeString(this.prologue);
        parcel.writeStringList(this.suggested_questions);
        parcel.writeByte(this.isPrepared ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.useOwnIcon ? (byte) 1 : (byte) 0);
    }
}
