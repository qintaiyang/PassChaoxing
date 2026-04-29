package com.fanzhou.document;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ChineseWordInfo implements Parcelable {
    public static final Parcelable.Creator<ChineseWordInfo> CREATOR = new C25813a();
    private int score;
    private String word;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.document.ChineseWordInfo$a */
    public class C25813a implements Parcelable.Creator<ChineseWordInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChineseWordInfo createFromParcel(Parcel source) {
            return new ChineseWordInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChineseWordInfo[] newArray(int size) {
            return new ChineseWordInfo[size];
        }
    }

    public ChineseWordInfo(Parcel source) {
        this.score = source.readInt();
        this.word = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getScore() {
        return this.score;
    }

    public String getWord() {
        return this.word;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void setWord(String word) {
        this.word = word;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.score);
        dest.writeString(this.word);
    }

    public ChineseWordInfo() {
    }
}
