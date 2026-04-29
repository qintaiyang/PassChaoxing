package p881qd;

import com.chaoxing.android.file.UriFile;
import p878q9.C39260c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qd.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C39278d {
    /* renamed from: a */
    public static boolean m159851a(UriFile uriFile) {
        if (uriFile == null || uriFile.getUri() == null) {
            return false;
        }
        return UriFile.isFileUri(uriFile.getUri()) ? C39260c.m159716i(C39260c.m159710c(uriFile.getName())) : UriFile.isMediaImageUri(uriFile.getUri());
    }

    /* renamed from: b */
    public static boolean m159852b(UriFile uriFile) {
        if (uriFile == null || uriFile.getUri() == null) {
            return false;
        }
        return UriFile.isFileUri(uriFile.getUri()) ? C39260c.m159722o(C39260c.m159710c(uriFile.getName())) : UriFile.isMediaVideoUri(uriFile.getUri());
    }
}
