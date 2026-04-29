package com.iflytek.cloud;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EvaluatorResult implements Parcelable {
    public static final Parcelable.Creator<EvaluatorResult> CREATOR = new z895z();

    /* renamed from: a */
    private String f105849a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class z895z implements Parcelable.Creator<EvaluatorResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public EvaluatorResult createFromParcel(Parcel parcel) {
            return new EvaluatorResult(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public EvaluatorResult[] newArray(int i11) {
            return new EvaluatorResult[i11];
        }
    }

    public /* synthetic */ EvaluatorResult(Parcel parcel, z895z z895zVar) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private EvaluatorResult(Parcel parcel) {
        this.f105849a = "";
        this.f105849a = parcel.readString();
    }

    public String getResultString() {
        return this.f105849a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f105849a);
    }

    public EvaluatorResult(String str) {
        this.f105849a = "";
        if (str != null) {
            this.f105849a = str;
        }
    }
}
