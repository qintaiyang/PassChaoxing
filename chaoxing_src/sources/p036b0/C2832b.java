package p036b0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import androidx.annotation.Nullable;
import com.airbnb.lottie.C3690o0;
import com.airbnb.lottie.InterfaceC3663d;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import p641i0.C33735f;
import p641i0.C33739j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: b0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2832b {

    /* renamed from: e */
    public static final Object f2794e = new Object();

    /* renamed from: a */
    public final Context f2795a;

    /* renamed from: b */
    public final String f2796b;

    /* renamed from: c */
    @Nullable
    public InterfaceC3663d f2797c;

    /* renamed from: d */
    public final Map<String, C3690o0> f2798d;

    @Nullable
    /* renamed from: a */
    public Bitmap m3056a(String str) {
        C3690o0 c3690o0 = this.f2798d.get(str);
        if (c3690o0 == null) {
            return null;
        }
        Bitmap bitmapM9518a = c3690o0.m9518a();
        if (bitmapM9518a != null) {
            return bitmapM9518a;
        }
        InterfaceC3663d interfaceC3663d = this.f2797c;
        if (interfaceC3663d != null) {
            Bitmap bitmapM9359a = interfaceC3663d.m9359a(c3690o0);
            if (bitmapM9359a != null) {
                m3059d(str, bitmapM9359a);
            }
            return bitmapM9359a;
        }
        String strM9520c = c3690o0.m9520c();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strM9520c.startsWith("data:") && strM9520c.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strM9520c.substring(strM9520c.indexOf(44) + 1), 0);
                return m3059d(str, NBSBitmapFactoryInstrumentation.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
            } catch (IllegalArgumentException e11) {
                C33735f.m136629f("data URL did not have correct base64 format.", e11);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.f2796b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                return m3059d(str, C33739j.m136680m(NBSBitmapFactoryInstrumentation.decodeStream(this.f2795a.getAssets().open(this.f2796b + strM9520c), null, options), c3690o0.m9523f(), c3690o0.m9521d()));
            } catch (IllegalArgumentException e12) {
                C33735f.m136629f("Unable to decode image.", e12);
                return null;
            }
        } catch (IOException e13) {
            C33735f.m136629f("Unable to open asset.", e13);
            return null;
        }
    }

    @Nullable
    /* renamed from: b */
    public C3690o0 m3057b(String str) {
        return this.f2798d.get(str);
    }

    /* renamed from: c */
    public boolean m3058c(Context context) {
        return (context == null && this.f2795a == null) || this.f2795a.equals(context);
    }

    /* renamed from: d */
    public final Bitmap m3059d(String str, @Nullable Bitmap bitmap) {
        synchronized (f2794e) {
            this.f2798d.get(str).m9525h(bitmap);
        }
        return bitmap;
    }

    /* renamed from: e */
    public void m3060e(@Nullable InterfaceC3663d interfaceC3663d) {
        this.f2797c = interfaceC3663d;
    }

    @Nullable
    /* renamed from: f */
    public Bitmap m3061f(String str, @Nullable Bitmap bitmap) {
        if (bitmap != null) {
            Bitmap bitmapM9518a = this.f2798d.get(str).m9518a();
            m3059d(str, bitmap);
            return bitmapM9518a;
        }
        C3690o0 c3690o0 = this.f2798d.get(str);
        Bitmap bitmapM9518a2 = c3690o0.m9518a();
        c3690o0.m9525h(null);
        return bitmapM9518a2;
    }

    public C2832b(Drawable.Callback callback, String str, InterfaceC3663d interfaceC3663d, Map<String, C3690o0> map) {
        if (!TextUtils.isEmpty(str) && str.charAt(str.length() - 1) != '/') {
            this.f2796b = str + '/';
        } else {
            this.f2796b = str;
        }
        if (!(callback instanceof View)) {
            C33735f.m136628e("LottieDrawable must be inside of a view for images to work.");
            this.f2798d = new HashMap();
            this.f2795a = null;
        } else {
            this.f2795a = ((View) callback).getContext();
            this.f2798d = map;
            m3060e(interfaceC3663d);
        }
    }
}
