package com.chaoxing.mobile.ocr;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WordsResult implements Parcelable {
    public static final Parcelable.Creator<WordsResult> CREATOR = new C19756a();
    private OcrLocation location;
    private Rect locationMapping;
    private String words;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocr.WordsResult$a */
    public class C19756a implements Parcelable.Creator<WordsResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WordsResult createFromParcel(Parcel in2) {
            return new WordsResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WordsResult[] newArray(int size) {
            return new WordsResult[size];
        }
    }

    public WordsResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WordsResult(Parcel in2) {
        this.words = in2.readString();
        this.location = (OcrLocation) in2.readParcelable(OcrLocation.class.getClassLoader());
        this.locationMapping = (Rect) in2.readParcelable(Rect.class.getClassLoader());
    }

    public OcrLocation getLocation() {
        return this.location;
    }

    public Rect getLocationMapping() {
        return this.locationMapping;
    }

    public String getWords() {
        return this.words;
    }

    public void setLocation(OcrLocation location) {
        this.location = location;
    }

    public void setLocationMapping(Rect locationMapping) {
        this.locationMapping = locationMapping;
    }

    public void setWords(String words) {
        this.words = words;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.words);
        dest.writeParcelable(this.location, flags);
        dest.writeParcelable(this.locationMapping, flags);
    }
}
