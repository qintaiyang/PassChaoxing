package p1152zc;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import com.chaoxing.input.CInput;
import java.io.IOException;
import java.io.InputStream;
import p682jd.C35137c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zc.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41923d {
    /* renamed from: a */
    public static Drawable m169613a(int i11) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i11);
        return gradientDrawable;
    }

    /* renamed from: b */
    public static Drawable m169614b(String str) throws IOException {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.endsWith(".png")) {
            int iM169591g = C41921b.m169591g(str);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(iM169591g);
            return gradientDrawable;
        }
        Context contextM28644e = CInput.m28633f().m28644e();
        if (C35137c.m139327b(contextM28644e) <= 2.0f) {
            str2 = "rime/theme/default/xhdpi";
        } else {
            str2 = "rime/theme/default/xxhdpi";
        }
        try {
            InputStream inputStreamOpen = contextM28644e.getAssets().open(str2 + "/" + str);
            try {
                TypedValue typedValue = new TypedValue();
                typedValue.density = 65535;
                Drawable drawableCreateFromResourceStream = Drawable.createFromResourceStream(contextM28644e.getResources(), typedValue, inputStreamOpen, null);
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                return drawableCreateFromResourceStream;
            } finally {
            }
        } catch (Exception unused) {
            return null;
        }
    }
}
