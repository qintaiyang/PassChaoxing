package p284n2;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.alipay.sdk.app.EnvUtils;
import p180d2.C5692a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n2.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6277j {

    /* renamed from: a */
    public static final String f19321a = "content://com.alipay.android.app.settings.data.ServerProvider/current_server";

    /* renamed from: a */
    public static String m20916a(Context context) {
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse(f19321a), null, null, null, null);
        String string = null;
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            if (cursorQuery.moveToFirst()) {
                string = cursorQuery.getString(cursorQuery.getColumnIndex("url"));
            }
            cursorQuery.close();
        }
        return string;
    }

    /* renamed from: b */
    public static String m20917b(Context context) {
        if (EnvUtils.m8702b()) {
            return C5692a.f17664b;
        }
        if (context == null) {
            return C5692a.f17663a;
        }
        String str = C5692a.f17663a;
        if (TextUtils.isEmpty(str)) {
            return C5692a.f17663a;
        }
        return str;
    }
}
