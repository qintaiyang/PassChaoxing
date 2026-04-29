package com.chaoxing.router.reader.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookFormat implements Parcelable {
    public static final Parcelable.Creator<BookFormat> CREATOR = new C24020a();
    public static final String FORMAT_EPUB = ".epub";
    public static final String FORMAT_EPUB2 = "epub";
    public static final String FORMAT_PDF = ".pdf";
    public static final String FORMAT_PDF2 = "pdf";
    public static final String FORMAT_PDG = ".pdg";
    public static final String FORMAT_PDG2 = "pdg";
    public static final String FORMAT_PDZ = ".pdz";
    public static final String FORMAT_PDZ2 = "pdz";
    public static final String FORMAT_PDZX = ".pdzx";
    public static final String FORMAT_PDZX2 = "pdzx";
    public static final String FORMAT_TXT = ".txt";
    public static final String FORMAT_TXT2 = "txt";
    private final String format;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.router.reader.bean.BookFormat$a */
    public class C24020a implements Parcelable.Creator<BookFormat> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BookFormat createFromParcel(Parcel parcel) {
            return new BookFormat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BookFormat[] newArray(int i11) {
            return new BookFormat[i11];
        }
    }

    private BookFormat(String str) {
        this.format = str;
    }

    public static boolean isEpub(String str) {
        return FORMAT_EPUB.equalsIgnoreCase(str) || "epub".equalsIgnoreCase(str);
    }

    public static boolean isPdf(String str) {
        return FORMAT_PDF.equalsIgnoreCase(str) || "pdf".equalsIgnoreCase(str);
    }

    public static boolean isPdg(String str) {
        return FORMAT_PDG.equalsIgnoreCase(str) || "pdg".equalsIgnoreCase(str);
    }

    public static boolean isPdz(String str) {
        return FORMAT_PDZ.equalsIgnoreCase(str) || "pdz".equalsIgnoreCase(str);
    }

    public static boolean isPdzx(String str) {
        return FORMAT_PDZX.equalsIgnoreCase(str) || "pdzx".equalsIgnoreCase(str);
    }

    public static boolean isTxt(String str) {
        return FORMAT_TXT.equalsIgnoreCase(str) || "txt".equalsIgnoreCase(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static BookFormat epub() {
        return new BookFormat(FORMAT_EPUB);
    }

    public static BookFormat get(String str) {
        if (FORMAT_EPUB.equalsIgnoreCase(str) || "epub".equalsIgnoreCase(str)) {
            return epub();
        }
        if (FORMAT_TXT.equalsIgnoreCase(str) || "txt".equalsIgnoreCase(str)) {
            return txt();
        }
        if (FORMAT_PDF.equalsIgnoreCase(str) || "pdf".equalsIgnoreCase(str)) {
            return pdf();
        }
        if (FORMAT_PDG.equalsIgnoreCase(str) || "pdg".equalsIgnoreCase(str)) {
            return pdg();
        }
        if (FORMAT_PDZ.equalsIgnoreCase(str) || "pdz".equalsIgnoreCase(str)) {
            return pdz();
        }
        if (FORMAT_PDZX.equalsIgnoreCase(str) || "pdzx".equalsIgnoreCase(str)) {
            return pdzx();
        }
        return null;
    }

    public static BookFormat pdf() {
        return new BookFormat(FORMAT_PDF);
    }

    public static BookFormat pdg() {
        return new BookFormat(FORMAT_PDG);
    }

    public static BookFormat pdz() {
        return new BookFormat(FORMAT_PDZ);
    }

    public static BookFormat pdzx() {
        return new BookFormat(FORMAT_PDZX);
    }

    public static BookFormat txt() {
        return new BookFormat(FORMAT_TXT);
    }

    public boolean isEpub() {
        return isEpub(this.format);
    }

    public boolean isPdf() {
        return isPdf(this.format);
    }

    public boolean isPdg() {
        return isPdg(this.format);
    }

    public boolean isPdz() {
        return isPdz(this.format);
    }

    public boolean isPdzx() {
        return isPdzx(this.format);
    }

    public boolean isTxt() {
        return isTxt(this.format);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.format);
    }

    public BookFormat(Parcel parcel) {
        this.format = parcel.readString();
    }
}
