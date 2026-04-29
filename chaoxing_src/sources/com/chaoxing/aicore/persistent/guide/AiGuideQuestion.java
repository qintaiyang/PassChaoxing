package com.chaoxing.aicore.persistent.guide;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiGuideQuestion implements Parcelable {
    public static final Parcelable.Creator<AiGuideQuestion> CREATOR = new C5777a();

    /* renamed from: id */
    private String f17013id;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.guide.AiGuideQuestion$a */
    public class C5777a implements Parcelable.Creator<AiGuideQuestion> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiGuideQuestion createFromParcel(Parcel in2) {
            return new AiGuideQuestion(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiGuideQuestion[] newArray(int size) {
            return new AiGuideQuestion[size];
        }
    }

    public AiGuideQuestion() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiGuideQuestion(Parcel in2) {
        this.f17013id = in2.readString();
        this.title = in2.readString();
    }

    public String getId() {
        return this.f17013id;
    }

    public String getTitle() {
        return this.title;
    }

    public void setId(String id2) {
        this.f17013id = id2;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.f17013id);
        dest.writeString(this.title);
    }
}
