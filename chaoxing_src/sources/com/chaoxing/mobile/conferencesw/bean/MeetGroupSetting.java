package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MeetGroupSetting implements Parcelable {
    public static final Parcelable.Creator<MeetGroupSetting> CREATOR = new C11260a();
    public int allowMember;
    public String autoLeaveSecond;
    public int endOper;
    public String expirationTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.MeetGroupSetting$a */
    public class C11260a implements Parcelable.Creator<MeetGroupSetting> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MeetGroupSetting createFromParcel(Parcel in2) {
            return new MeetGroupSetting(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MeetGroupSetting[] newArray(int size) {
            return new MeetGroupSetting[size];
        }
    }

    public MeetGroupSetting() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MeetGroupSetting(int endOper, int allowMember, String autoLeaveSecond, String expirationTime) {
        this.endOper = endOper;
        this.allowMember = allowMember;
        this.autoLeaveSecond = autoLeaveSecond;
        this.expirationTime = expirationTime;
    }

    public int getAllowMember() {
        return this.allowMember;
    }

    public String getAutoLeaveSecond() {
        return this.autoLeaveSecond;
    }

    public int getEndOper() {
        return this.endOper;
    }

    public String getExpirationTime() {
        return this.expirationTime;
    }

    public void setAllowMember(int allowMember) {
        this.allowMember = allowMember;
    }

    public void setAutoLeaveSecond(String autoLeaveSecond) {
        this.autoLeaveSecond = autoLeaveSecond;
    }

    public void setEndOper(int endOper) {
        this.endOper = endOper;
    }

    public void setExpirationTime(String expirationTime) {
        this.expirationTime = expirationTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.endOper);
        dest.writeInt(this.allowMember);
        dest.writeString(this.autoLeaveSecond);
        dest.writeString(this.expirationTime);
    }

    public MeetGroupSetting(Parcel in2) {
        this.endOper = in2.readInt();
        this.allowMember = in2.readInt();
        this.autoLeaveSecond = in2.readString();
        this.expirationTime = in2.readString();
    }
}
