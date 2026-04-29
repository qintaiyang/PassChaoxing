package com.chaoxing.aicore.persistent.setting;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AgentSetting implements Parcelable {
    public static final Parcelable.Creator<AgentSetting> CREATOR = new C5837a();
    private boolean enableReadMsg;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.setting.AgentSetting$a */
    public class C5837a implements Parcelable.Creator<AgentSetting> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AgentSetting createFromParcel(Parcel in2) {
            return new AgentSetting(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AgentSetting[] newArray(int size) {
            return new AgentSetting[size];
        }
    }

    public AgentSetting() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AgentSetting(Parcel in2) {
        this.enableReadMsg = in2.readByte() != 0;
    }

    public boolean isEnableReadMsg() {
        return this.enableReadMsg;
    }

    public void setEnableReadMsg(boolean enableReadMsg) {
        this.enableReadMsg = enableReadMsg;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeByte(this.enableReadMsg ? (byte) 1 : (byte) 0);
    }
}
