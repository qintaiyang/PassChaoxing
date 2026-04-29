package com.chaoxing.aicore.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiIntentExtra implements Parcelable {
    public static final Parcelable.Creator<AiIntentExtra> CREATOR = new C5727a();
    private String content;
    private int state;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.data.AiIntentExtra$a */
    public class C5727a implements Parcelable.Creator<AiIntentExtra> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiIntentExtra createFromParcel(Parcel in2) {
            return new AiIntentExtra(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiIntentExtra[] newArray(int size) {
            return new AiIntentExtra[size];
        }
    }

    public AiIntentExtra() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiIntentExtra(Parcel in2) {
        this.content = in2.readString();
        this.state = in2.readInt();
    }

    public String getContent() {
        return this.content;
    }

    public int getState() {
        return this.state;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setState(int state) {
        this.state = state;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.content);
        dest.writeInt(this.state);
    }
}
