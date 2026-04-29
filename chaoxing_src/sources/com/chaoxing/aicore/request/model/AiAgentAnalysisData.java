package com.chaoxing.aicore.request.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAgentAnalysisData implements Parcelable {
    public static final Parcelable.Creator<AiAgentAnalysisData> CREATOR = new C5916a();
    public String content;
    public boolean no_answer;
    public boolean stop;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.model.AiAgentAnalysisData$a */
    public class C5916a implements Parcelable.Creator<AiAgentAnalysisData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiAgentAnalysisData createFromParcel(Parcel in2) {
            return new AiAgentAnalysisData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiAgentAnalysisData[] newArray(int size) {
            return new AiAgentAnalysisData[size];
        }
    }

    public AiAgentAnalysisData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiAgentAnalysisData(Parcel in2) {
        this.content = in2.readString();
        this.stop = in2.readByte() != 0;
        this.no_answer = in2.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.content);
        parcel.writeByte(this.stop ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.no_answer ? (byte) 1 : (byte) 0);
    }
}
