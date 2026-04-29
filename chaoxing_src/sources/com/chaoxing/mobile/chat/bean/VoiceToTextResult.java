package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class VoiceToTextResult implements Parcelable {
    public static final Parcelable.Creator<VoiceToTextResult> CREATOR = new C8611a();
    private int err_no;
    private String result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.VoiceToTextResult$a */
    public class C8611a implements Parcelable.Creator<VoiceToTextResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VoiceToTextResult createFromParcel(Parcel source) {
            return new VoiceToTextResult(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VoiceToTextResult[] newArray(int size) {
            return new VoiceToTextResult[size];
        }
    }

    public VoiceToTextResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VoiceToTextResult(Parcel in2) {
        this.result = in2.readString();
        this.err_no = in2.readInt();
    }

    public int getErr_no() {
        return this.err_no;
    }

    public String getResult() {
        return this.result;
    }

    public void setErr_no(int err_no) {
        this.err_no = err_no;
    }

    public void setResult(String result) {
        this.result = result;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.result);
        dest.writeInt(this.err_no);
    }
}
