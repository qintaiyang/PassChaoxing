package com.chaoxing.mobile.course.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CozeAuth implements Parcelable {
    public static final Parcelable.Creator<CozeAuth> CREATOR = new C11528a();
    private boolean showAiAssistant;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.bean.CozeAuth$a */
    public class C11528a implements Parcelable.Creator<CozeAuth> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CozeAuth createFromParcel(Parcel in2) {
            return new CozeAuth(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CozeAuth[] newArray(int size) {
            return new CozeAuth[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isShowAiAssistant() {
        return this.showAiAssistant;
    }

    public void setShowAiAssistant(boolean showAiAssistant) {
        this.showAiAssistant = showAiAssistant;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.showAiAssistant ? (byte) 1 : (byte) 0);
    }

    public CozeAuth(Parcel in2) {
        this.showAiAssistant = false;
        this.showAiAssistant = in2.readByte() != 0;
    }
}
