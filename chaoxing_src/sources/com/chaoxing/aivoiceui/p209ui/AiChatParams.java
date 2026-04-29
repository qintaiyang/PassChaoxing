package com.chaoxing.aivoiceui.p209ui;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.persistent.message.AiPlatform;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiChatParams implements Parcelable {
    public static final Parcelable.Creator<AiChatParams> CREATOR = new C5990a();
    private String agentId;
    private CozeCourse cozeCourse;
    private int from;
    private boolean isUseToolbar;
    private String locateMsgId;
    private long locateMsgTime;
    private AiPlatform platform;
    private int prologueMode;
    private boolean showCozeMenu;
    private boolean showOtherPrologues;
    private boolean showPrologueQuestion;
    private String title;
    private boolean useGlobalSetting;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.AiChatParams$a */
    public class C5990a implements Parcelable.Creator<AiChatParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiChatParams createFromParcel(Parcel parcel) {
            return new AiChatParams(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiChatParams[] newArray(int i11) {
            return new AiChatParams[i11];
        }
    }

    public AiChatParams() {
        this.isUseToolbar = true;
        this.showPrologueQuestion = true;
        this.cozeCourse = new CozeCourse();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAgentId() {
        return this.agentId;
    }

    public CozeCourse getCozeCourse() {
        return this.cozeCourse;
    }

    public int getFrom() {
        return this.from;
    }

    public String getLocateMsgId() {
        return this.locateMsgId;
    }

    public long getLocateMsgTime() {
        return this.locateMsgTime;
    }

    public AiPlatform getPlatform() {
        return this.platform;
    }

    public int getPrologueMode() {
        return this.prologueMode;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isShowCozeMenu() {
        return this.showCozeMenu;
    }

    public boolean isShowOtherPrologues() {
        return this.showOtherPrologues;
    }

    public boolean isShowPrologueQuestion() {
        return this.showPrologueQuestion;
    }

    public boolean isUseGlobalSetting() {
        return this.useGlobalSetting;
    }

    public boolean isUseToolbar() {
        return this.isUseToolbar;
    }

    public void setAgentId(String str) {
        this.agentId = str;
    }

    public void setCozeCourse(CozeCourse cozeCourse) {
        this.cozeCourse = cozeCourse;
    }

    public void setFrom(int i11) {
        this.from = i11;
    }

    public void setLocateMsgId(String str) {
        this.locateMsgId = str;
    }

    public void setLocateMsgTime(long j11) {
        this.locateMsgTime = j11;
    }

    public void setPlatform(AiPlatform aiPlatform) {
        this.platform = aiPlatform;
    }

    public void setPrologueMode(int i11) {
        this.prologueMode = i11;
    }

    public void setShowCozeMenu(boolean z11) {
        this.showCozeMenu = z11;
    }

    public void setShowOtherPrologues(boolean z11) {
        this.showOtherPrologues = z11;
    }

    public void setShowPrologueQuestion(boolean z11) {
        this.showPrologueQuestion = z11;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUseGlobalSetting(boolean z11) {
        this.useGlobalSetting = z11;
    }

    public void setUseToolbar(boolean z11) {
        this.isUseToolbar = z11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.agentId);
        parcel.writeString(this.title);
        parcel.writeByte(this.isUseToolbar ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.prologueMode);
        parcel.writeByte(this.showPrologueQuestion ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showOtherPrologues ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.useGlobalSetting ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showCozeMenu ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.cozeCourse, i11);
        parcel.writeString(this.locateMsgId);
        parcel.writeLong(this.locateMsgTime);
        parcel.writeInt(this.from);
        AiPlatform aiPlatform = this.platform;
        parcel.writeString(aiPlatform != null ? aiPlatform.name() : null);
    }

    public AiChatParams(Parcel parcel) {
        this.isUseToolbar = true;
        this.showPrologueQuestion = true;
        this.cozeCourse = new CozeCourse();
        this.agentId = parcel.readString();
        this.title = parcel.readString();
        this.isUseToolbar = parcel.readByte() != 0;
        this.prologueMode = parcel.readInt();
        this.showPrologueQuestion = parcel.readByte() != 0;
        this.showOtherPrologues = parcel.readByte() != 0;
        this.useGlobalSetting = parcel.readByte() != 0;
        this.showCozeMenu = parcel.readByte() != 0;
        this.cozeCourse = (CozeCourse) parcel.readParcelable(CozeCourse.class.getClassLoader());
        this.locateMsgId = parcel.readString();
        this.locateMsgTime = parcel.readLong();
        this.from = parcel.readInt();
        this.platform = AiPlatform.get(parcel.readString());
    }
}
