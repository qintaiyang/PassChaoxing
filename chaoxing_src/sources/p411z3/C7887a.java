package p411z3;

import a4.f;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p028c4.C2669l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z3.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7887a extends AbstractC7891e<Bitmap> {

    /* renamed from: d */
    public final int[] f24621d;

    /* renamed from: e */
    public final ComponentName f24622e;

    /* renamed from: f */
    public final RemoteViews f24623f;

    /* renamed from: g */
    public final Context f24624g;

    /* renamed from: h */
    public final int f24625h;

    public C7887a(Context context, int i9, int i10, int i11, RemoteViews remoteViews, int... iArr) {
        super(i9, i10);
        if (iArr.length == 0) {
            throw new IllegalArgumentException("WidgetIds must have length > 0");
        }
        this.f24624g = (Context) C2669l.m2152e(context, "Context can not be null!");
        this.f24623f = (RemoteViews) C2669l.m2152e(remoteViews, "RemoteViews object can not be null!");
        this.f24621d = (int[]) C2669l.m2152e(iArr, "WidgetIds can not be null!");
        this.f24625h = i11;
        this.f24622e = null;
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: f */
    public void mo14229f(@Nullable Drawable drawable) {
        m26052c(null);
    }

    /* renamed from: c */
    public final void m26052c(@Nullable Bitmap bitmap) {
        this.f24623f.setImageViewBitmap(this.f24625h, bitmap);
        m26053d();
    }

    /* renamed from: d */
    public final void m26053d() {
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(this.f24624g);
        ComponentName componentName = this.f24622e;
        if (componentName != null) {
            appWidgetManager.updateAppWidget(componentName, this.f24623f);
        } else {
            appWidgetManager.updateAppWidget(this.f24621d, this.f24623f);
        }
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo2181b(@NonNull Bitmap bitmap, @Nullable f<? super Bitmap> fVar) {
        m26052c(bitmap);
    }

    public C7887a(Context context, int i9, RemoteViews remoteViews, int... iArr) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i9, remoteViews, iArr);
    }

    public C7887a(Context context, int i9, int i10, int i11, RemoteViews remoteViews, ComponentName componentName) {
        super(i9, i10);
        this.f24624g = (Context) C2669l.m2152e(context, "Context can not be null!");
        this.f24623f = (RemoteViews) C2669l.m2152e(remoteViews, "RemoteViews object can not be null!");
        this.f24622e = (ComponentName) C2669l.m2152e(componentName, "ComponentName can not be null!");
        this.f24625h = i11;
        this.f24621d = null;
    }

    public C7887a(Context context, int i9, RemoteViews remoteViews, ComponentName componentName) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i9, remoteViews, componentName);
    }
}
