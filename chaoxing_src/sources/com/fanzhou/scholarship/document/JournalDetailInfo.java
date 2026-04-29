package com.fanzhou.scholarship.document;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.android.log.C6335d;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class JournalDetailInfo implements Parcelable {
    public static final Parcelable.Creator<JournalDetailInfo> CREATOR = new C25887a();
    private String author;
    private String authorUnit;
    private String from;
    private String keyWord;
    private String kname;
    private String page;
    private String publishDate;
    private String qihao;
    private String ssnum;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.document.JournalDetailInfo$a */
    public class C25887a implements Parcelable.Creator<JournalDetailInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public JournalDetailInfo createFromParcel(Parcel source) {
            return new JournalDetailInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public JournalDetailInfo[] newArray(int size) {
            return new JournalDetailInfo[size];
        }
    }

    public JournalDetailInfo(Parcel source) {
        this.kname = source.readString();
        this.author = source.readString();
        this.publishDate = source.readString();
        this.qihao = source.readString();
        this.authorUnit = source.readString();
        this.from = source.readString();
        this.keyWord = source.readString();
        this.page = source.readString();
        this.ssnum = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getAuthorUnit() {
        return this.authorUnit;
    }

    public String getFrom() {
        return this.from;
    }

    public String getKeyWord() {
        return this.keyWord;
    }

    public String getKname() {
        return this.kname;
    }

    public String getPage() {
        return this.page;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006b A[PHI: r9
  0x006b: PHI (r9v2 int) = (r9v1 int), (r9v6 int) binds: [B:20:0x0063, B:23:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0071 A[LOOP:1: B:27:0x006f->B:28:0x0071, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList<Integer> getPageNums() throws NumberFormatException {
        ArrayList<Integer> arrayList = new ArrayList<>();
        boolean z11 = true;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (String str : this.page.contains("，") ? this.page.split("，") : this.page.split(",")) {
            String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            if (strArrSplit.length == 1) {
                i12 = Integer.parseInt(strArrSplit[0]);
                arrayList.add(Integer.valueOf(i12));
                i11++;
            } else if (strArrSplit.length > 1) {
                String str2 = strArrSplit[0];
                String str3 = strArrSplit[1];
                int i15 = Integer.parseInt(str2);
                i13 = Integer.parseInt(str3);
                if (i15 > i13) {
                    i14 = i15;
                } else {
                    i14 = i13;
                    i13 = i15;
                }
                z11 = false;
            }
        }
        if (z11) {
            if (i11 == 2 && arrayList.get(0).intValue() > arrayList.get(1).intValue()) {
                Integer num = arrayList.get(0);
                num.intValue();
                arrayList.set(0, arrayList.get(1));
                arrayList.set(1, num);
            }
        } else if (i12 <= 0) {
            i12 = i14;
            arrayList.clear();
            while (i13 <= i12) {
                arrayList.add(Integer.valueOf(i13));
                i13++;
            }
        } else {
            if (i12 < i13) {
                i13 = i12;
            }
            if (i12 <= i14) {
            }
            arrayList.clear();
            while (i13 <= i12) {
            }
        }
        C6335d.m22919d().mo22909i("Jour", "pageNums =  " + arrayList);
        return arrayList;
    }

    public String getPublishDate() {
        return this.publishDate;
    }

    public String getQihao() {
        return this.qihao;
    }

    public String getSsnum() {
        return this.ssnum;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setAuthorUnit(String authorUnit) {
        this.authorUnit = authorUnit;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public void setKeyWord(String keyWord) {
        this.keyWord = keyWord;
    }

    public void setKname(String kname) {
        this.kname = kname;
    }

    public void setPage(String page) {
        this.page = page;
    }

    public void setPublishDate(String publishDate) {
        this.publishDate = publishDate;
    }

    public void setQihao(String qihao) {
        this.qihao = qihao;
    }

    public void setSsnum(String ssnum) {
        this.ssnum = ssnum;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.kname);
        dest.writeString(this.author);
        dest.writeString(this.publishDate);
        dest.writeString(this.qihao);
        dest.writeString(this.authorUnit);
        dest.writeString(this.from);
        dest.writeString(this.keyWord);
        dest.writeString(this.page);
        dest.writeString(this.ssnum);
    }

    public JournalDetailInfo() {
    }
}
