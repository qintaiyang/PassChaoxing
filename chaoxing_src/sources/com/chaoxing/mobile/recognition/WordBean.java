package com.chaoxing.mobile.recognition;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WordBean implements Parcelable {
    public static final Parcelable.Creator<WordBean> CREATOR = new C20752a();
    private int direction;
    private long log_id;
    private List<WordsResultBean> words_result;
    private int words_result_num;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class WordsResultBean implements Parcelable {
        public static final Parcelable.Creator<WordsResultBean> CREATOR = new C20751a();
        private String words;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.recognition.WordBean$WordsResultBean$a */
        public class C20751a implements Parcelable.Creator<WordsResultBean> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public WordsResultBean createFromParcel(Parcel in2) {
                return new WordsResultBean(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public WordsResultBean[] newArray(int size) {
                return new WordsResultBean[size];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getWords() {
            return this.words;
        }

        public void setWords(String words) {
            this.words = words;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.words);
        }

        public WordsResultBean(Parcel in2) {
            this.words = in2.readString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.recognition.WordBean$a */
    public class C20752a implements Parcelable.Creator<WordBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WordBean createFromParcel(Parcel in2) {
            return new WordBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WordBean[] newArray(int size) {
            return new WordBean[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getDirection() {
        return this.direction;
    }

    public long getLog_id() {
        return this.log_id;
    }

    public List<WordsResultBean> getWords_result() {
        return this.words_result;
    }

    public int getWords_result_num() {
        return this.words_result_num;
    }

    public void setDirection(int direction) {
        this.direction = direction;
    }

    public void setLog_id(long log_id) {
        this.log_id = log_id;
    }

    public void setWords_result(List<WordsResultBean> words_result) {
        this.words_result = words_result;
    }

    public void setWords_result_num(int words_result_num) {
        this.words_result_num = words_result_num;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.log_id);
        dest.writeInt(this.direction);
        dest.writeInt(this.words_result_num);
    }

    public WordBean(Parcel in2) {
        this.log_id = in2.readLong();
        this.direction = in2.readInt();
        this.words_result_num = in2.readInt();
    }
}
