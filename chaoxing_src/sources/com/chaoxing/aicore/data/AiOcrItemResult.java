package com.chaoxing.aicore.data;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiOcrItemResult implements Parcelable {
    public static final Parcelable.Creator<AiOcrItemResult> CREATOR = new C5734a();
    private Rect location;
    private String polygon;
    private String text;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.data.AiOcrItemResult$a */
    public class C5734a implements Parcelable.Creator<AiOcrItemResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiOcrItemResult createFromParcel(Parcel in2) {
            return new AiOcrItemResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiOcrItemResult[] newArray(int size) {
            return new AiOcrItemResult[size];
        }
    }

    public AiOcrItemResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiOcrItemResult(Parcel in2) {
        this.polygon = in2.readString();
        this.text = in2.readString();
        this.location = (Rect) in2.readParcelable(Rect.class.getClassLoader());
    }

    public Rect getLocation() {
        return this.location;
    }

    public String getPolygon() {
        return this.polygon;
    }

    public String getText() {
        return this.text;
    }

    public void setLocation(Rect location) {
        this.location = location;
    }

    public void setPolygon(String polygon) {
        this.polygon = polygon;
    }

    public void setText(String text) {
        this.text = text;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.polygon);
        dest.writeString(this.text);
        dest.writeParcelable(this.location, flags);
    }
}
