package com.chaoxing.aicore.persistent.find.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiCommonQuestionTab implements Parcelable {
    public static final Parcelable.Creator<AiCommonQuestionTab> CREATOR = new C5762a();
    private String channel;

    /* renamed from: id */
    private String f16994id;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.find.bean.AiCommonQuestionTab$a */
    public class C5762a implements Parcelable.Creator<AiCommonQuestionTab> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiCommonQuestionTab createFromParcel(Parcel in2) {
            return new AiCommonQuestionTab(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiCommonQuestionTab[] newArray(int size) {
            return new AiCommonQuestionTab[size];
        }
    }

    public AiCommonQuestionTab() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiCommonQuestionTab(Parcel in2) {
        this.f16994id = in2.readString();
        this.channel = in2.readString();
    }

    public String getChannel() {
        return this.channel;
    }

    public String getId() {
        return this.f16994id;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public void setId(String id2) {
        this.f16994id = id2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.f16994id);
        dest.writeString(this.channel);
    }
}
