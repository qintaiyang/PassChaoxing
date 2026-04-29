package p774n2;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.alipay.sdk.app.EnvUtils;
import p502d2.C32376a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n2.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37854j {

    /* renamed from: a */
    public static final String f139780a = "content://com.alipay.android.app.settings.data.ServerProvider/current_server";

    /* renamed from: a */
    public static String m155728a(Context context) {
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse(f139780a), null, null, null, null);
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
    public static String m155729b(Context context) {
        if (EnvUtils.m11984b()) {
            return C32376a.f125322b;
        }
        if (context == null) {
            return C32376a.f125321a;
        }
        String str = C32376a.f125321a;
        if (TextUtils.isEmpty(str)) {
            return C32376a.f125321a;
        }
        return str;
    }
}
