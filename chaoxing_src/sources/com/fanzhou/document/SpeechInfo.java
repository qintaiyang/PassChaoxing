package com.fanzhou.document;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SpeechInfo implements Parcelable {
    public static final String BEGIN = "bg";
    public static final String CHINESE_WORD = "cw";
    public static final Parcelable.Creator<SpeechInfo> CREATOR = new C25817a();
    public static final String END = "end";
    public static final String IS_LAST_SENTENCE = "ls";
    public static final String NUMBER_OF_SENTENCE = "sn";
    public static final String SCORE = "sc";
    public static final String WORD = "w";
    public static final String WORDS = "ws";
    private int begin;
    private int end;
    private boolean isLastSententce;
    private int numberOfSententce;
    private List<WordInfo> words = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.document.SpeechInfo$a */
    public class C25817a implements Parcelable.Creator<SpeechInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SpeechInfo createFromParcel(Parcel source) {
            return new SpeechInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpeechInfo[] newArray(int size) {
            return new SpeechInfo[size];
        }
    }

    public SpeechInfo(Parcel source) {
        this.numberOfSententce = source.readInt();
        boolean[] zArr = new boolean[1];
        source.readBooleanArray(zArr);
        this.isLastSententce = zArr[0];
        this.begin = source.readInt();
        this.end = source.readInt();
        source.readList(this.words, WordInfo.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void addWords(WordInfo word) {
        this.words.add(word);
    }

    public int getBegin() {
        return this.begin;
    }

    public int getEnd() {
        return this.end;
    }

    public int getNumberOfSententce() {
        return this.numberOfSententce;
    }

    public List<WordInfo> getWords() {
        return this.words;
    }

    public boolean isLastSententce() {
        return this.isLastSententce;
    }

    public void setBegin(int begin) {
        this.begin = begin;
    }

    public void setEnd(int end) {
        this.end = end;
    }

    public void setLastSententce(boolean isLastSententce) {
        this.isLastSententce = isLastSententce;
    }

    public void setNumberOfSententce(int numberOfSententce) {
        this.numberOfSententce = numberOfSententce;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.numberOfSententce);
        dest.writeBooleanArray(new boolean[]{this.isLastSententce});
        dest.writeInt(this.begin);
        dest.writeInt(this.end);
        dest.writeList(this.words);
    }

    public SpeechInfo() {
    }
}
