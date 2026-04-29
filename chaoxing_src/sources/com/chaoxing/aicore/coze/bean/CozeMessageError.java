package com.chaoxing.aicore.coze.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CozeMessageError implements Parcelable {
    public static final Parcelable.Creator<CozeMessageError> CREATOR = new C5698a();
    private int code;
    private String msg;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.coze.bean.CozeMessageError$a */
    public class C5698a implements Parcelable.Creator<CozeMessageError> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CozeMessageError createFromParcel(Parcel in2) {
            return new CozeMessageError(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CozeMessageError[] newArray(int size) {
            return new CozeMessageError[size];
        }
    }

    public CozeMessageError() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CozeMessageError(Parcel in2) {
        this.code = in2.readInt();
        this.msg = in2.readString();
    }

    public int getCode() {
        return this.code;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(this.code);
        dest.writeString(this.msg);
    }
}
