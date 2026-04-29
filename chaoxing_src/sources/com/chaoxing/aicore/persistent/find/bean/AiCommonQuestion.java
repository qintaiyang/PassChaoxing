package com.chaoxing.aicore.persistent.find.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiCommonQuestion implements Parcelable {
    public static final Parcelable.Creator<AiCommonQuestion> CREATOR = new C5761a();
    private String question;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.find.bean.AiCommonQuestion$a */
    public class C5761a implements Parcelable.Creator<AiCommonQuestion> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiCommonQuestion createFromParcel(Parcel in2) {
            return new AiCommonQuestion(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiCommonQuestion[] newArray(int size) {
            return new AiCommonQuestion[size];
        }
    }

    public AiCommonQuestion() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiCommonQuestion(Parcel in2) {
        this.question = in2.readString();
        this.url = in2.readString();
    }

    public String getQuestion() {
        return this.question;
    }

    public String getUrl() {
        return this.url;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.question);
        dest.writeString(this.url);
    }
}
