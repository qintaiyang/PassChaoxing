package com.chaoxing.aicore.platform.star.session;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.config.AiRobotConfig;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiSession implements Parcelable {
    public static final Parcelable.Creator<AiSession> CREATOR = new C5866a();
    public static final int session_analysis_file = 1;
    public static final int session_analysis_image = 0;
    public static final int session_coze = 2;
    public static final int session_custom = 4;
    public static final int session_invalid = -1;
    public static final int session_robot = 3;
    private AiCozeConfig cozeConfig;
    private long createTime;
    private CustomSessionData customSessionData;

    /* renamed from: id */
    private String f17145id;
    private AiRobotConfig robotConfig;
    private String sessionId;
    private int type;
    private long updateTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.star.session.AiSession$a */
    public class C5866a implements Parcelable.Creator<AiSession> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiSession createFromParcel(Parcel in2) {
            return new AiSession(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiSession[] newArray(int size) {
            return new AiSession[size];
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.chaoxing.aicore.platform.star.session.AiSession$b */
    public @interface InterfaceC5867b {
    }

    public AiSession(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AiSession) {
            return TextUtils.equals(((AiSession) obj).getId(), this.f17145id);
        }
        return false;
    }

    public AiCozeConfig getCozeConfig() {
        return this.cozeConfig;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public CustomSessionData getCustomSessionData() {
        return this.customSessionData;
    }

    public String getId() {
        return this.f17145id;
    }

    public AiRobotConfig getRobotConfig() {
        return this.robotConfig;
    }

    public String getRobotId() {
        AiRobotConfig aiRobotConfig;
        int i11 = this.type;
        if (i11 == 2) {
            AiCozeConfig aiCozeConfig = this.cozeConfig;
            if (aiCozeConfig != null) {
                return aiCozeConfig.getRobotId();
            }
            return null;
        }
        if (i11 != 3 || (aiRobotConfig = this.robotConfig) == null) {
            return null;
        }
        return aiRobotConfig.getRobotId();
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public String getSessionName() {
        CustomSessionData customSessionData;
        int i11 = this.type;
        if (i11 == 1) {
            return "文档分析";
        }
        if (i11 == 2) {
            AiCozeConfig aiCozeConfig = this.cozeConfig;
            return aiCozeConfig != null ? aiCozeConfig.getRobotName() : "";
        }
        if (i11 != 3) {
            return (i11 != 4 || (customSessionData = this.customSessionData) == null) ? "" : customSessionData.getName();
        }
        AiRobotConfig aiRobotConfig = this.robotConfig;
        return aiRobotConfig != null ? aiRobotConfig.getRobotName() : "";
    }

    public int getType() {
        return this.type;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public boolean isHasContext() {
        int i11 = this.type;
        return i11 == 3 || i11 == 2;
    }

    public void setCozeConfig(AiCozeConfig cozeConfig) {
        this.cozeConfig = cozeConfig;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setCustomSessionData(CustomSessionData customSessionData) {
        this.customSessionData = customSessionData;
    }

    public void setId(String id2) {
        this.f17145id = id2;
    }

    public void setRobotConfig(AiRobotConfig robotConfig) {
        this.robotConfig = robotConfig;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.f17145id);
        dest.writeInt(this.type);
        dest.writeString(this.sessionId);
        dest.writeParcelable(this.robotConfig, flags);
        dest.writeParcelable(this.cozeConfig, flags);
        dest.writeParcelable(this.customSessionData, flags);
        dest.writeLong(this.createTime);
        dest.writeLong(this.updateTime);
    }

    public AiSession(Parcel in2) {
        this.type = -1;
        this.f17145id = in2.readString();
        this.type = in2.readInt();
        this.sessionId = in2.readString();
        this.robotConfig = (AiRobotConfig) in2.readParcelable(AiRobotConfig.class.getClassLoader());
        this.cozeConfig = (AiCozeConfig) in2.readParcelable(AiCozeConfig.class.getClassLoader());
        this.customSessionData = (CustomSessionData) in2.readParcelable(CustomSessionData.class.getClassLoader());
        this.createTime = in2.readLong();
        this.updateTime = in2.readLong();
    }
}
