package p584ft;

import android.content.Context;
import android.net.Uri;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ft.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33153m {
    /* renamed from: a */
    public static JSONObject m134634a(Context context) {
        try {
            return new JSONObject(context.getContentResolver().getType(Uri.parse("content://live.chaoxing.dao.StudentProvider/ur")));
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static String m134635b(Context context) {
        JSONObject jSONObjectM134634a = m134634a(context);
        if (jSONObjectM134634a == null) {
            return null;
        }
        try {
            return jSONObjectM134634a.getString("username");
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
