package io.noties.markwon;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C34196d implements InterfaceC34194c {

    /* renamed from: a */
    public static final String f129603a = "https";

    @NonNull
    /* renamed from: b */
    public static Uri m137469b(@NonNull String str) {
        Uri uri = Uri.parse(str);
        if (TextUtils.isEmpty(uri.getScheme())) {
            return uri.buildUpon().scheme("https").build();
        }
        return uri;
    }

    @Override // io.noties.markwon.InterfaceC34194c
    /* renamed from: a */
    public void mo135040a(@NonNull View view, @NonNull String str) {
        Uri uriM137469b = m137469b(str);
        Context context = view.getContext();
        Intent intent = new Intent("android.intent.action.VIEW", uriM137469b);
        intent.putExtra("com.android.browser.application_id", context.getPackageName());
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Log.w("LinkResolverDef", "Actvity was not found for the link: '" + str + "'");
        }
    }
}
