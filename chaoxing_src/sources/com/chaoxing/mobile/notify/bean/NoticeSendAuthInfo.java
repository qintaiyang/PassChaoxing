package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeSendAuthInfo implements Parcelable {
    public static final Parcelable.Creator<NoticeSendAuthInfo> CREATOR = new C19047a();
    public static final String REMIND_TYPE_SELF = "3";
    public static final String REMIND_TYPE_SEND = "2";
    private String remindType;
    private int showAppRemindSet;
    private int showEmailRemindSet;
    private int showSmsRemindSet;
    private int showVoiceRemindSet;
    private int showWxRemindSet;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.NoticeSendAuthInfo$a */
    public class C19047a implements Parcelable.Creator<NoticeSendAuthInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoticeSendAuthInfo createFromParcel(Parcel source) {
            return new NoticeSendAuthInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoticeSendAuthInfo[] newArray(int size) {
            return new NoticeSendAuthInfo[size];
        }
    }

    public NoticeSendAuthInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoticeSendAuthInfo(Parcel in2) {
        this.showSmsRemindSet = in2.readInt();
        this.showEmailRemindSet = in2.readInt();
        this.showVoiceRemindSet = in2.readInt();
        this.showAppRemindSet = in2.readInt();
        this.showWxRemindSet = in2.readInt();
    }

    public String getRemindType() {
        return this.remindType;
    }

    public int getShowAppRemindSet() {
        return this.showAppRemindSet;
    }

    public int getShowEmailRemindSet() {
        return this.showEmailRemindSet;
    }

    public int getShowSmsRemindSet() {
        return this.showSmsRemindSet;
    }

    public int getShowVoiceRemindSet() {
        return this.showVoiceRemindSet;
    }

    public int getShowWxRemindSet() {
        return this.showWxRemindSet;
    }

    public boolean isShowRemindSet() {
        return (((this.showEmailRemindSet | this.showSmsRemindSet) | this.showVoiceRemindSet) | this.showAppRemindSet) == 1;
    }

    public void setRemindType(String remindTypes) {
        this.remindType = remindTypes;
    }

    public void setShowAppRemindSet(int showAppRemindSet) {
        this.showAppRemindSet = showAppRemindSet;
    }

    public void setShowEmailRemindSet(int showEmailRemindSet) {
        this.showEmailRemindSet = showEmailRemindSet;
    }

    public void setShowSmsRemindSet(int showSmsRemindSet) {
        this.showSmsRemindSet = showSmsRemindSet;
    }

    public void setShowVoiceRemindSet(int showVoiceRemindSet) {
        this.showVoiceRemindSet = showVoiceRemindSet;
    }

    public void setShowWxRemindSet(int showWxRemindSet) {
        this.showWxRemindSet = showWxRemindSet;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.showSmsRemindSet);
        dest.writeInt(this.showEmailRemindSet);
        dest.writeInt(this.showVoiceRemindSet);
        dest.writeInt(this.showAppRemindSet);
        dest.writeInt(this.showWxRemindSet);
    }
}
