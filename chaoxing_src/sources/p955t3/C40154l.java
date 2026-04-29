package p955t3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import java.util.List;
import p058c4.C3114l;
import p758m3.C37614d;
import p758m3.C37615e;
import p758m3.InterfaceC37616f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t3.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40154l implements InterfaceC37616f<Uri, Drawable> {

    /* renamed from: b */
    public static final C37614d<Resources.Theme> f146356b = C37614d.m154611f("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme");

    /* renamed from: c */
    public static final String f146357c = "android";

    /* renamed from: d */
    public static final int f146358d = 0;

    /* renamed from: e */
    public static final int f146359e = 2;

    /* renamed from: f */
    public static final int f146360f = 0;

    /* renamed from: g */
    public static final int f146361g = 1;

    /* renamed from: h */
    public static final int f146362h = 1;

    /* renamed from: i */
    public static final int f146363i = 0;

    /* renamed from: a */
    public final Context f146364a;

    @NonNull
    /* renamed from: d */
    public final Context m163160d(Uri uri, String str) {
        if (str.equals(this.f146364a.getPackageName())) {
            return this.f146364a;
        }
        try {
            return this.f146364a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e11) {
            if (str.contains(this.f146364a.getPackageName())) {
                return this.f146364a;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e11);
        }
    }

    public C40154l(Context context) {
        this.f146364a = context.getApplicationContext();
    }

    @Override // p758m3.InterfaceC37616f
    @Nullable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC5482s<Drawable> mo17955b(@NonNull Uri uri, int i11, int i12, @NonNull C37615e c37615e) {
        boolean z11;
        Drawable drawableM163143a;
        String authority = uri.getAuthority();
        Context contextM163160d = m163160d(uri, authority);
        int iM163163g = m163163g(contextM163160d, uri);
        Resources.Theme theme = (Resources.Theme) c37615e.m154617c(f146356b);
        if (!contextM163160d.getPackageName().equals(authority) && theme != null) {
            z11 = false;
        } else {
            z11 = true;
        }
        C3114l.m5079a(z11, "Can't get a theme from another package");
        if (theme == null) {
            drawableM163143a = C40150h.m163144b(this.f146364a, contextM163160d, iM163163g);
        } else {
            drawableM163143a = C40150h.m163143a(this.f146364a, iM163163g, theme);
        }
        return C40153k.m163158c(drawableM163143a);
    }

    @DrawableRes
    /* renamed from: e */
    public final int m163161e(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e11) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e11);
        }
    }

    @DrawableRes
    /* renamed from: f */
    public final int m163162f(Context context, Uri uri) {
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
    public final int m163163g(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return m163162f(context, uri);
        }
        if (pathSegments.size() == 1) {
            return m163161e(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    @Override // p758m3.InterfaceC37616f
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public boolean mo17954a(@NonNull Uri uri, @NonNull C37615e c37615e) {
        return uri.getScheme().equals("android.resource");
    }
}
