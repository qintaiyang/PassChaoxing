package p681jc;

import android.content.Context;
import java.io.File;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jc.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35132b {

    /* renamed from: a */
    public static final String f132684a = "watermark";

    /* renamed from: b */
    public static final String f132685b = "font";

    /* renamed from: a */
    public static File m139300a(Context context) {
        return C39258a.m159704f(context).createDirectory("watermark").getDirectory();
    }

    /* renamed from: b */
    public static File m139301b(Context context) {
        return C39258a.m159706h(context).createDirectory("watermark").createDirectory("font").getDirectory();
    }
}
