package p822oo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: oo.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C38268a {
    /* renamed from: a */
    public static void m158000a(Context context, String puid, String reportType, String domain, String url) {
        Intent intent = new Intent(context, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("puid", puid);
        bundle.putString("type", reportType);
        bundle.putString("sourceIdstr", domain);
        bundle.putString("sourceContent", url);
        intent.putExtra("args", bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }
}
