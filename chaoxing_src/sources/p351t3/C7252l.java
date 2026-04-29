package p351t3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import java.util.List;
import p028c4.C2669l;
import p275m3.C6225d;
import p275m3.C6226e;
import p275m3.InterfaceC6227f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t3.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7252l implements InterfaceC6227f<Uri, Drawable> {

    /* renamed from: b */
    public static final C6225d<Resources.Theme> f22703b = C6225d.m20702f("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme");

    /* renamed from: c */
    public static final String f22704c = "android";

    /* renamed from: d */
    public static final int f22705d = 0;

    /* renamed from: e */
    public static final int f22706e = 2;

    /* renamed from: f */
    public static final int f22707f = 0;

    /* renamed from: g */
    public static final int f22708g = 1;

    /* renamed from: h */
    public static final int f22709h = 1;

    /* renamed from: i */
    public static final int f22710i = 0;

    /* renamed from: a */
    public final Context f22711a;

    @NonNull
    /* renamed from: d */
    public final Context m24260d(Uri uri, String str) {
        if (str.equals(this.f22711a.getPackageName())) {
            return this.f22711a;
        }
        try {
            return this.f22711a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e10) {
            if (str.contains(this.f22711a.getPackageName())) {
                return this.f22711a;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e10);
        }
    }

    public C7252l(Context context) {
        this.f22711a = context.getApplicationContext();
    }

    @Override // p275m3.InterfaceC6227f
    @Nullable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC4956s<Drawable> mo14685b(@NonNull Uri uri, int i9, int i10, @NonNull C6226e c6226e) {
        boolean z9;
        Drawable drawableM24243a;
        String authority = uri.getAuthority();
        Context contextM24260d = m24260d(uri, authority);
        int iM24263g = m24263g(contextM24260d, uri);
        Resources.Theme theme = (Resources.Theme) c6226e.m20708c(f22703b);
        if (!contextM24260d.getPackageName().equals(authority) && theme != null) {
            z9 = false;
        } else {
            z9 = true;
        }
        C2669l.m2148a(z9, "Can't get a theme from another package");
        if (theme == null) {
            drawableM24243a = C7248h.m24244b(this.f22711a, contextM24260d, iM24263g);
        } else {
            drawableM24243a = C7248h.m24243a(this.f22711a, iM24263g, theme);
        }
        return C7251k.m24258c(drawableM24243a);
    }

    @DrawableRes
    /* renamed from: e */
    public final int m24261e(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e10) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e10);
        }
    }

    @DrawableRes
    /* renamed from: f */
    public final int m24262f(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, "android");
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException("Failed to find resource id for: " + uri);
    }

    @DrawableRes
    /* renamed from: g */
    public final int m24263g(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return m24262f(context, uri);
        }
        if (pathSegments.size() == 1) {
            return m24261e(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    @Override // p275m3.InterfaceC6227f
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public boolean mo14684a(@NonNull Uri uri, @NonNull C6226e c6226e) {
        return uri.getScheme().equals("android.resource");
    }
}
