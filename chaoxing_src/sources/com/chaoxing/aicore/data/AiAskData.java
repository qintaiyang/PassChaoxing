package com.chaoxing.aicore.data;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAskData implements Parcelable {
    public static final Parcelable.Creator<AiAskData> CREATOR = new C5714a();
    private String ask;
    private String askType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.data.AiAskData$a */
    public class C5714a implements Parcelable.Creator<AiAskData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiAskData createFromParcel(Parcel in2) {
            return new AiAskData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiAskData[] newArray(int size) {
            return new AiAskData[size];
        }
    }

    public AiAskData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiAskData(Parcel in2) {
        this.askType = in2.readString();
        this.ask = in2.readString();
    }

    public String getAsk() {
        return this.ask;
    }

    public String getAskType() {
        return this.askType;
    }

    public void setAsk(String ask) {
        this.ask = ask;
    }

    public void setAskType(String askType) {
        this.askType = askType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.askType);
        dest.writeString(this.ask);
    }
}
