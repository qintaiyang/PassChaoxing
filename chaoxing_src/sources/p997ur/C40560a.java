package p997ur;

import com.chaoxing.router.reader.bean.BookFormat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ur.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40560a {
    /* renamed from: a */
    public static int m165030a(BookFormat bookFormat) {
        if (bookFormat == null) {
            return -1;
        }
        if (bookFormat.isEpub()) {
            return 4;
        }
        if (bookFormat.isPdzx()) {
            return 6;
        }
        return bookFormat.isTxt() ? 5 : -1;
    }

    /* renamed from: b */
    public static BookFormat m165031b(int i11) {
        if (i11 == 0 || i11 == 1) {
            return BookFormat.pdg();
        }
        if (i11 == 2 || i11 == 3) {
            return BookFormat.pdz();
        }
        if (i11 == 4 || i11 == 6) {
            return BookFormat.epub();
        }
        if (i11 == 5) {
            return BookFormat.txt();
        }
        if (i11 == 10) {
            return BookFormat.pdf();
        }
        return null;
    }
}
