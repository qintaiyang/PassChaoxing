package p1144z3;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p005a4.InterfaceC0070f;
import p058c4.C3114l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z3.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41859l extends AbstractC41852e<Bitmap> {

    /* renamed from: d */
    public final RemoteViews f151929d;

    /* renamed from: e */
    public final Context f151930e;

    /* renamed from: f */
    public final int f151931f;

    /* renamed from: g */
    public final String f151932g;

    /* renamed from: h */
    public final Notification f151933h;

    /* renamed from: i */
    public final int f151934i;

    public C41859l(Context context, int i11, RemoteViews remoteViews, Notification notification, int i12) {
        this(context, i11, remoteViews, notification, i12, null);
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: f */
    public void mo17499f(@Nullable Drawable drawable) {
        m169272c(null);
    }

    public C41859l(Context context, int i11, RemoteViews remoteViews, Notification notification, int i12, String str) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i11, remoteViews, notification, i12, str);
    }

    /* renamed from: c */
    private void m169272c(@Nullable Bitmap bitmap) {
        this.f151929d.setImageViewBitmap(this.f151934i, bitmap);
        m169273d();
    }

    /* renamed from: d */
    private void m169273d() {
        ((NotificationManager) C3114l.m5082d((NotificationManager) this.f151930e.getSystemService("notification"))).notify(this.f151932g, this.f151931f, this.f151933h);
    }

    public C41859l(Context context, int i11, int i12, int i13, RemoteViews remoteViews, Notification notification, int i14, String str) {
        super(i11, i12);
        this.f151930e = (Context) C3114l.m5083e(context, "Context must not be null!");
        this.f151933h = (Notification) C3114l.m5083e(notification, "Notification object can not be null!");
        this.f151929d = (RemoteViews) C3114l.m5083e(remoteViews, "RemoteViews object can not be null!");
        this.f151934i = i13;
        this.f151931f = i14;
        this.f151932g = str;
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo5112b(@NonNull Bitmap bitmap, @Nullable InterfaceC0070f<? super Bitmap> interfaceC0070f) {
        m169272c(bitmap);
    }
}
