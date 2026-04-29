package p285n3;

import android.net.Uri;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n3.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6280b {

    /* renamed from: a */
    public static final int f19334a = 512;

    /* renamed from: b */
    public static final int f19335b = 384;

    /* renamed from: b */
    public static boolean m20975b(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    /* renamed from: d */
    public static boolean m20977d(int i9, int i10) {
        return i9 != Integer.MIN_VALUE && i10 != Integer.MIN_VALUE && i9 <= 512 && i10 <= 384;
    }

    /* renamed from: a */
    public static boolean m20974a(Uri uri) {
        if (m20975b(uri) && !m20978e(uri)) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m20976c(Uri uri) {
        if (m20975b(uri) && m20978e(uri)) {
            return true;
        }
        return false;
    }

    /* renamed from: e */
    public static boolean m20978e(Uri uri) {
        return uri.getPathSegments().contains("video");
    }
}
