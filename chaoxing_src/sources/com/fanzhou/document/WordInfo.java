package com.fanzhou.document;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WordInfo implements Parcelable {
    public static final Parcelable.Creator<WordInfo> CREATOR = new C25818a();
    private int begin;
    private List<ChineseWordInfo> chineseWordInfos = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.document.WordInfo$a */
    public class C25818a implements Parcelable.Creator<WordInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WordInfo createFromParcel(Parcel source) {
            return new WordInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WordInfo[] newArray(int size) {
            return new WordInfo[size];
        }
    }

    public WordInfo(Parcel source) {
        this.begin = source.readInt();
        source.readList(this.chineseWordInfos, ChineseWordInfo.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void addChineseWordInfos(ChineseWordInfo chineseWordInfo) {
        this.chineseWordInfos.add(chineseWordInfo);
    }

    public int getBegin() {
        return this.begin;
    }

    public List<ChineseWordInfo> getChineseWordInfos() {
        return this.chineseWordInfos;
    }

    public void setBegin(int begin) {
        this.begin = begin;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.begin);
        dest.writeList(this.chineseWordInfos);
    }

    public WordInfo() {
    }
}
