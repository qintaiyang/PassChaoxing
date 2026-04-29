package com.chaoxing.imageeditlibrary;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import com.chaoxing.library.app.BaseActivity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BaseEditActivity extends BaseActivity {
    /* renamed from: U4 */
    public static Dialog m27856U4(Context context, String str, boolean z11) {
        ProgressDialog progressDialog = new ProgressDialog(context);
        progressDialog.setCancelable(z11);
        progressDialog.setMessage(str);
        return progressDialog;
    }

    /* renamed from: T4 */
    public static Dialog m27855T4(Context context, int i11, boolean z11) {
        return m27856U4(context, context.getString(i11), z11);
    }
}
