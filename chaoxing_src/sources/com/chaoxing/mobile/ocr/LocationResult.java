package com.chaoxing.mobile.ocr;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LocationResult implements Parcelable {
    public static final Parcelable.Creator<LocationResult> CREATOR = new C19748a();
    private int direction;
    private long logId;
    private List<WordsResult> words_result;
    private int words_result_num;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocr.LocationResult$a */
    public class C19748a implements Parcelable.Creator<LocationResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LocationResult createFromParcel(Parcel in2) {
            return new LocationResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LocationResult[] newArray(int size) {
            return new LocationResult[size];
        }
    }

    public LocationResult() {
        this.direction = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getDirection() {
        return this.direction;
    }

    public long getLogId() {
        return this.logId;
    }

    public List<WordsResult> getWords_result() {
        return this.words_result;
    }

    public int getWords_result_num() {
        return this.words_result_num;
    }

    public void setDirection(int direction) {
        this.direction = direction;
    }

    public void setLogId(long logId) {
        this.logId = logId;
    }

    public void setWords_result(List<WordsResult> words_result) {
        this.words_result = words_result;
    }

    public void setWords_result_num(int words_result_num) {
        this.words_result_num = words_result_num;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.logId);
        dest.writeInt(this.direction);
        dest.writeInt(this.words_result_num);
        dest.writeTypedList(this.words_result);
    }

    public LocationResult(Parcel in2) {
        this.direction = -1;
        this.logId = in2.readLong();
        this.direction = in2.readInt();
        this.words_result_num = in2.readInt();
        this.words_result = in2.createTypedArrayList(WordsResult.CREATOR);
    }
}
