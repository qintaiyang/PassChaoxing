package ie;

import android.app.Activity;
import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.request.C5576h;
import com.bumptech.glide.request.InterfaceC5573e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ie.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33962h {
    /* renamed from: a */
    public static void m137152a(Context context, String imageUrl, ImageView ivImage) {
        m137156e(context, imageUrl, ivImage, 0, 0, 0, 0, true);
    }

    /* renamed from: b */
    public static void m137153b(Context context, String imageUrl, ImageView ivImage, int placeholder) {
        m137156e(context, imageUrl, ivImage, placeholder, placeholder, 0, 0, true);
    }

    /* renamed from: c */
    public static void m137154c(Context context, String imageUrl, ImageView ivImage, int placeholder, final int error) {
        m137156e(context, imageUrl, ivImage, placeholder, error, 0, 0, true);
    }

    /* renamed from: d */
    public static void m137155d(Context context, String imageUrl, ImageView ivImage, int placeholder, int error, int width, int height) {
        m137156e(context, imageUrl, ivImage, placeholder, error, width, height, true);
    }

    /* renamed from: g */
    public static void m137158g(Context context, String imageUrl, ImageView ivImage) {
        m137162k(context, imageUrl, ivImage, 0, 0, 0, 0, true);
    }

    /* renamed from: h */
    public static void m137159h(Context context, String imageUrl, ImageView ivImage, int placeholder) {
        m137162k(context, imageUrl, ivImage, placeholder, placeholder, 0, 0, true);
    }

    /* renamed from: i */
    public static void m137160i(Context context, String imageUrl, ImageView ivImage, int placeholder, final int error) {
        m137162k(context, imageUrl, ivImage, placeholder, error, 0, 0, true);
    }

    /* renamed from: j */
    public static void m137161j(Context context, String imageUrl, ImageView ivImage, int placeholder, int error, int width, int height) {
        m137162k(context, imageUrl, ivImage, placeholder, error, width, height, true);
    }

    /* renamed from: e */
    public static void m137156e(Context context, String imageUrl, ImageView ivImage, int placeholder, int error, int width, int height, boolean cache) {
        C5576h c5576hMo18337y = C5576h.m18358Y0(AbstractC5467h.f16001a).mo18336x0(placeholder).mo18257A(error).mo18337y(error);
        if (width > 0 && height > 0) {
            c5576hMo18337y.mo18334w0(width, height);
        }
        if (!cache) {
            c5576hMo18337y.mo18325s(AbstractC5467h.f16002b).mo18272H0(true);
        }
        m137157f(context, imageUrl, ivImage, c5576hMo18337y);
    }

    /* renamed from: f */
    public static void m137157f(Context context, String imageUrl, ImageView ivImage, C5576h requestOptions) {
        if (context == null || ivImage == null) {
            return;
        }
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return;
        }
        if (!(ivImage.getTag() instanceof InterfaceC5573e)) {
            ivImage.setTag(null);
        }
        try {
            ComponentCallbacks2C5403c.m17354E(context).mo17582U(requestOptions).mo17592t().load(imageUrl).m17547m1(ivImage);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: k */
    public static void m137162k(Context context, String imageUrl, ImageView ivImage, int placeholder, int error, int width, int height, boolean cache) {
        C5576h c5576hMo18332v0 = C5576h.m18358Y0(AbstractC5467h.f16001a).mo18336x0(placeholder).mo18257A(error).mo18337y(error).mo18332v0(Integer.MIN_VALUE);
        if (width > 0 && height > 0) {
            c5576hMo18332v0.mo18334w0(width, height);
        }
        if (!cache) {
            c5576hMo18332v0.mo18325s(AbstractC5467h.f16002b).mo18272H0(true);
        }
        m137157f(context, imageUrl, ivImage, c5576hMo18332v0);
    }
}
