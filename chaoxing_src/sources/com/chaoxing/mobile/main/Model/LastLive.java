package com.chaoxing.mobile.main.Model;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.live.LiveParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LastLive implements Parcelable {
    public static final Parcelable.Creator<LastLive> CREATOR = new C16883a();
    private LiveParams liveParams;
    private String liveParamsStr;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.Model.LastLive$a */
    public class C16883a implements Parcelable.Creator<LastLive> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LastLive createFromParcel(Parcel in2) {
            return new LastLive(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LastLive[] newArray(int size) {
            return new LastLive[size];
        }
    }

    public LastLive() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LastLive(Parcel in2) {
        this.result = in2.readInt();
        this.liveParamsStr = in2.readString();
        this.liveParams = (LiveParams) in2.readParcelable(LiveParams.class.getClassLoader());
    }

    public LiveParams getLiveParams() {
        return this.liveParams;
    }

    public String getLiveParamsStr() {
        String str = this.liveParamsStr;
        return str == null ? "" : str;
    }

    public int getResult() {
        return this.result;
    }

    public void setLiveParams(LiveParams liveParams) {
        this.liveParams = liveParams;
    }

    public void setLiveParamsStr(String liveParamsStr) {
        this.liveParamsStr = liveParamsStr;
    }

    public void setResult(int result) {
        this.result = result;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.result);
        dest.writeString(this.liveParamsStr);
        dest.writeParcelable(this.liveParams, flags);
    }
}
