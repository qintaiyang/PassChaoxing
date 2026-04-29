package p775n3;

import android.net.Uri;
import com.umeng.socialize.common.SocializeConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n3.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C37860b {

    /* renamed from: a */
    public static final int f139806a = 512;

    /* renamed from: b */
    public static final int f139807b = 384;

    /* renamed from: b */
    public static boolean m155817b(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && SocializeConstants.KEY_PLATFORM.equals(uri.getAuthority());
    }

    /* renamed from: d */
    public static boolean m155819d(int i11, int i12) {
        return i11 != Integer.MIN_VALUE && i12 != Integer.MIN_VALUE && i11 <= 512 && i12 <= 384;
    }

    /* renamed from: a */
    public static boolean m155816a(Uri uri) {
        if (m155817b(uri) && !m155820e(uri)) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m155818c(Uri uri) {
        if (m155817b(uri) && m155820e(uri)) {
            return true;
        }
        return false;
    }

    /* renamed from: e */
    public static boolean m155820e(Uri uri) {
        return uri.getPathSegments().contains("video");
    }
}
