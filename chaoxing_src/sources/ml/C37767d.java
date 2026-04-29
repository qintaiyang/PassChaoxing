package ml;

import android.content.Context;
import tg.C40282a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ml.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C37767d extends C40282a {

    /* renamed from: e */
    public static final String f139339e = "lastMoveFolderId";

    /* renamed from: f */
    public static final String f139340f = "groupLastMoveFolderId";

    /* renamed from: j */
    public static long m155319j(Context context, String uid, long defaultValue) {
        return C40282a.m163627d(context, "lastMoveFolderId_" + uid, defaultValue);
    }

    /* renamed from: k */
    public static long m155320k(Context context, String uid, long defaultValue) {
        return C40282a.m163627d(context, "groupLastMoveFolderId_" + uid, defaultValue);
    }

    /* renamed from: l */
    public static void m155321l(Context context, String uid, long folderId) {
        C40282a.m163631h(context, "lastMoveFolderId_" + uid, folderId);
    }

    /* renamed from: m */
    public static void m155322m(Context context, String uid, long folderId) {
        C40282a.m163631h(context, "groupLastMoveFolderId_" + uid, folderId);
    }
}
