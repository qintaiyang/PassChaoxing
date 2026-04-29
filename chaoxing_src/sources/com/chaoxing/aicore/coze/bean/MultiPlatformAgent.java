package com.chaoxing.aicore.coze.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import p007a6.C0100a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MultiPlatformAgent implements Parcelable {
    public static final Parcelable.Creator<MultiPlatformAgent> CREATOR = new C5700a();
    private String agentDesc;
    private transient String agentId;
    private String cmdVisitUrl;
    private transient CozeCourse cozeCourse;
    private String iconUrl;
    private transient boolean isRobot;
    private transient boolean isSelected;
    private String name;
    private transient Object nativeAgent;
    private transient AiPlatform platform;
    private String publishStatus;
    private transient C0100a requestConfig;
    private String visitUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.coze.bean.MultiPlatformAgent$a */
    public class C5700a implements Parcelable.Creator<MultiPlatformAgent> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MultiPlatformAgent createFromParcel(Parcel in2) {
            return new MultiPlatformAgent(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MultiPlatformAgent[] newArray(int size) {
            return new MultiPlatformAgent[size];
        }
    }

    public MultiPlatformAgent() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MultiPlatformAgent(Parcel in2) {
        this.name = in2.readString();
        this.iconUrl = in2.readString();
        this.agentDesc = in2.readString();
        this.visitUrl = in2.readString();
        this.cmdVisitUrl = in2.readString();
        this.publishStatus = in2.readString();
    }

    public String getAgentDesc() {
        return this.agentDesc;
    }

    public String getAgentId() {
        return this.agentId;
    }

    public String getCmdVisitUrl() {
        return this.cmdVisitUrl;
    }

    public CozeCourse getCozeCourse() {
        return this.cozeCourse;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getName() {
        return this.name;
    }

    public Object getNativeAgent() {
        return this.nativeAgent;
    }

    public <T> T getNativeAgnet(Class<T> cls) {
        Object obj = this.nativeAgent;
        if (obj == null || !obj.getClass().isAssignableFrom(cls)) {
            return null;
        }
        return (T) this.nativeAgent;
    }

    public AiPlatform getPlatform() {
        return this.platform;
    }

    public String getPublishStatus() {
        return this.publishStatus;
    }

    public C0100a getRequestConfig() {
        return this.requestConfig;
    }

    public String getVisitUrl() {
        return this.visitUrl;
    }

    public boolean isRobot() {
        return this.isRobot;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setAgentDesc(String agentDesc) {
        this.agentDesc = agentDesc;
    }

    public void setAgentId(String agentId) {
        this.agentId = agentId;
    }

    public void setCmdVisitUrl(String cmdVisitUrl) {
        this.cmdVisitUrl = cmdVisitUrl;
    }

    public void setCozeCourse(CozeCourse cozeCourse) {
        this.cozeCourse = cozeCourse;
    }

    public void setIconUrl(String iconUrl) {
        this.iconUrl = iconUrl;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNativeAgent(Object nativeAgent) {
        this.nativeAgent = nativeAgent;
    }

    public void setPlatform(AiPlatform platform) {
        this.platform = platform;
    }

    public void setPublishStatus(String publishStatus) {
        this.publishStatus = publishStatus;
    }

    public void setRequestConfig(C0100a requestConfig) {
        this.requestConfig = requestConfig;
    }

    public void setRobot(boolean robot) {
        this.isRobot = robot;
    }

    public void setSelected(boolean selected) {
        this.isSelected = selected;
    }

    public void setVisitUrl(String visitUrl) {
        this.visitUrl = visitUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.name);
        dest.writeString(this.iconUrl);
        dest.writeString(this.agentDesc);
        dest.writeString(this.visitUrl);
        dest.writeString(this.cmdVisitUrl);
        dest.writeString(this.publishStatus);
    }
}
