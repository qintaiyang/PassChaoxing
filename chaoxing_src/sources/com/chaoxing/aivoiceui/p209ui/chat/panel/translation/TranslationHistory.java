package com.chaoxing.aivoiceui.p209ui.chat.panel.translation;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class TranslationHistory implements Parcelable {
    public static final Parcelable.Creator<TranslationHistory> CREATOR = new C6060a();
    private String from;

    /* renamed from: to */
    private String f18255to;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.translation.TranslationHistory$a */
    public class C6060a implements Parcelable.Creator<TranslationHistory> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TranslationHistory createFromParcel(Parcel parcel) {
            return new TranslationHistory(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TranslationHistory[] newArray(int i11) {
            return new TranslationHistory[i11];
        }
    }

    public TranslationHistory() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TranslationHistory(Parcel parcel) {
        this.from = parcel.readString();
        this.f18255to = parcel.readString();
    }

    public String getFrom() {
        return this.from;
    }

    public String getTo() {
        return this.f18255to;
    }

    public void setFrom(String str) {
        this.from = str;
    }

    public void setTo(String str) {
        this.f18255to = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.from);
        parcel.writeString(this.f18255to);
    }
}
