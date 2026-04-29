package com.chaoxing.aicore.persistent.find.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiQuickCommend implements Parcelable {
    public static final Parcelable.Creator<AiQuickCommend> CREATOR = new C5763a();
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.find.bean.AiQuickCommend$a */
    public class C5763a implements Parcelable.Creator<AiQuickCommend> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiQuickCommend createFromParcel(Parcel in2) {
            return new AiQuickCommend(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiQuickCommend[] newArray(int size) {
            return new AiQuickCommend[size];
        }
    }

    public AiQuickCommend() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiQuickCommend(Parcel in2) {
        this.title = in2.readString();
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.title);
    }
}
