package cg;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cg.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C3189b {

    /* renamed from: a */
    public static String f3897a = "b";

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m5486a(Context context) {
        Configuration configuration;
        boolean z11 = false;
        try {
            Resources resources = context.getResources();
            if (resources != null && (configuration = resources.getConfiguration()) != null) {
                String string = configuration.toString();
                if (string.contains("hwMultiwindow-magic") || string.contains("miui-magic-windows")) {
                    z11 = true;
                } else if (string.contains("hw-magic-windows")) {
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        C6335d.m22919d().mo22905d(f3897a, "hwMagicWindows:" + z11);
        return z11;
    }
}
