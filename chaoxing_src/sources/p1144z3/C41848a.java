package p1144z3;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p005a4.InterfaceC0070f;
import p058c4.C3114l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z3.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41848a extends AbstractC41852e<Bitmap> {

    /* renamed from: d */
    public final int[] f151895d;

    /* renamed from: e */
    public final ComponentName f151896e;

    /* renamed from: f */
    public final RemoteViews f151897f;

    /* renamed from: g */
    public final Context f151898g;

    /* renamed from: h */
    public final int f151899h;

    public C41848a(Context context, int i11, int i12, int i13, RemoteViews remoteViews, int... iArr) {
        super(i11, i12);
        if (iArr.length == 0) {
            throw new IllegalArgumentException("WidgetIds must have length > 0");
        }
        this.f151898g = (Context) C3114l.m5083e(context, "Context can not be null!");
        this.f151897f = (RemoteViews) C3114l.m5083e(remoteViews, "RemoteViews object can not be null!");
        this.f151895d = (int[]) C3114l.m5083e(iArr, "WidgetIds can not be null!");
        this.f151899h = i13;
        this.f151896e = null;
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: f */
    public void mo17499f(@Nullable Drawable drawable) {
        m169240c(null);
    }

    /* renamed from: c */
    public final void m169240c(@Nullable Bitmap bitmap) {
        this.f151897f.setImageViewBitmap(this.f151899h, bitmap);
        m169241d();
    }

    /* renamed from: d */
    public final void m169241d() {
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(this.f151898g);
        ComponentName componentName = this.f151896e;
        if (componentName != null) {
            appWidgetManager.updateAppWidget(componentName, this.f151897f);
        } else {
            appWidgetManager.updateAppWidget(this.f151895d, this.f151897f);
        }
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo5112b(@NonNull Bitmap bitmap, @Nullable InterfaceC0070f<? super Bitmap> interfaceC0070f) {
        m169240c(bitmap);
    }

    public C41848a(Context context, int i11, RemoteViews remoteViews, int... iArr) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i11, remoteViews, iArr);
    }

    public C41848a(Context context, int i11, int i12, int i13, RemoteViews remoteViews, ComponentName componentName) {
        super(i11, i12);
        this.f151898g = (Context) C3114l.m5083e(context, "Context can not be null!");
        this.f151897f = (RemoteViews) C3114l.m5083e(remoteViews, "RemoteViews object can not be null!");
        this.f151896e = (ComponentName) C3114l.m5083e(componentName, "ComponentName can not be null!");
        this.f151899h = i13;
        this.f151895d = null;
    }

    public C41848a(Context context, int i11, RemoteViews remoteViews, ComponentName componentName) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i11, remoteViews, componentName);
    }
}
