package com.chaoxing.mobile.live;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveStatusResult implements Parcelable {
    public static final Parcelable.Creator<LiveStatusResult> CREATOR = new C16554a();
    private List<LiveStatus> data;
    private String msg;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveStatusResult$a */
    public class C16554a implements Parcelable.Creator<LiveStatusResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LiveStatusResult createFromParcel(Parcel in2) {
            return new LiveStatusResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LiveStatusResult[] newArray(int size) {
            return new LiveStatusResult[size];
        }
    }

    public LiveStatusResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LiveStatusResult(Parcel in2) {
        this.result = in2.readInt();
        this.msg = in2.readString();
        this.data = in2.createTypedArrayList(LiveStatus.CREATOR);
    }

    public List<LiveStatus> getData() {
        return this.data;
    }

    public String getMessage() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public void setData(List<LiveStatus> data) {
        this.data = data;
    }

    public void setMessage(String message) {
        this.msg = message;
    }

    public void setResult(int result) {
        this.result = result;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.result);
        dest.writeString(this.msg);
        dest.writeTypedList(this.data);
    }
}
