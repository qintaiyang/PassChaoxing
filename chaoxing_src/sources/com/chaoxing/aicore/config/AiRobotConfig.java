package com.chaoxing.aicore.config;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiRobotConfig implements Parcelable {
    public static final Parcelable.Creator<AiRobotConfig> CREATOR = new C5685a();
    private final String robotAppId;
    private final String robotAppKey;
    private String robotIcon;
    private final String robotId;
    private String robotName;
    private final String robotUid;
    private List<String> welList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.config.AiRobotConfig$a */
    public class C5685a implements Parcelable.Creator<AiRobotConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiRobotConfig createFromParcel(Parcel in2) {
            return new AiRobotConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiRobotConfig[] newArray(int size) {
            return new AiRobotConfig[size];
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.config.AiRobotConfig$b */
    public static class C5686b {

        /* renamed from: a */
        public String f16889a = "";

        /* renamed from: b */
        public String f16890b = "";

        /* renamed from: c */
        public String f16891c = "";

        /* renamed from: d */
        public String f16892d = "";

        /* renamed from: e */
        public String f16893e = "";

        /* renamed from: f */
        public String f16894f = "";

        /* renamed from: g */
        public AiRobotConfig m18992g() {
            return new AiRobotConfig(this, null);
        }

        /* renamed from: h */
        public C5686b m18993h(String robotAppId) {
            this.f16889a = robotAppId;
            return this;
        }

        /* renamed from: i */
        public C5686b m18994i(String robotAppKey) {
            this.f16892d = robotAppKey;
            return this;
        }

        /* renamed from: j */
        public C5686b m18995j(String robotIcon) {
            this.f16894f = robotIcon;
            return this;
        }

        /* renamed from: k */
        public C5686b m18996k(String robotId) {
            this.f16891c = robotId;
            return this;
        }

        /* renamed from: l */
        public C5686b m18997l(String robotName) {
            this.f16893e = robotName;
            return this;
        }

        /* renamed from: m */
        public C5686b m18998m(String robotUid) {
            this.f16890b = robotUid;
            return this;
        }
    }

    public /* synthetic */ AiRobotConfig(C5686b c5686b, C5685a c5685a) {
        this(c5686b);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private AiRobotConfig(C5686b builder) {
        this.robotAppId = builder.f16889a;
        this.robotUid = builder.f16890b;
        this.robotId = builder.f16891c;
        this.robotAppKey = builder.f16892d;
        this.robotName = builder.f16893e;
        this.robotIcon = builder.f16894f;
    }

    public String getRobotAppId() {
        return this.robotAppId;
    }

    public String getRobotAppKey() {
        return this.robotAppKey;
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

    public String getRobotUid() {
        return this.robotUid;
    }

    public List<String> getWelList() {
        return this.welList;
    }

    public void setRobotIcon(String robotIcon) {
        this.robotIcon = robotIcon;
    }

    public void setRobotName(String robotName) {
        this.robotName = robotName;
    }

    public void setWelList(List<String> welList) {
        this.welList = welList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.robotAppId);
        dest.writeString(this.robotUid);
        dest.writeString(this.robotId);
        dest.writeString(this.robotAppKey);
        dest.writeString(this.robotName);
        dest.writeString(this.robotIcon);
        dest.writeStringList(this.welList);
    }

    public AiRobotConfig(Parcel in2) {
        this.robotAppId = in2.readString();
        this.robotUid = in2.readString();
        this.robotId = in2.readString();
        this.robotAppKey = in2.readString();
        this.robotName = in2.readString();
        this.robotIcon = in2.readString();
        this.welList = in2.createStringArrayList();
    }
}
