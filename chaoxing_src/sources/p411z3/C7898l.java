package p411z3;

import a4.f;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p028c4.C2669l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z3.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7898l extends AbstractC7891e<Bitmap> {

    /* renamed from: d */
    public final RemoteViews f24655d;

    /* renamed from: e */
    public final Context f24656e;

    /* renamed from: f */
    public final int f24657f;

    /* renamed from: g */
    public final String f24658g;

    /* renamed from: h */
    public final Notification f24659h;

    /* renamed from: i */
    public final int f24660i;

    public C7898l(Context context, int i9, RemoteViews remoteViews, Notification notification, int i10) {
        this(context, i9, remoteViews, notification, i10, null);
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: f */
    public void mo14229f(@Nullable Drawable drawable) {
        m26088c(null);
    }

    public C7898l(Context context, int i9, RemoteViews remoteViews, Notification notification, int i10, String str) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i9, remoteViews, notification, i10, str);
    }

    /* renamed from: c */
    private void m26088c(@Nullable Bitmap bitmap) {
        this.f24655d.setImageViewBitmap(this.f24660i, bitmap);
        m26089d();
    }

    /* renamed from: d */
    private void m26089d() {
        ((NotificationManager) C2669l.m2151d((NotificationManager) this.f24656e.getSystemService("notification"))).notify(this.f24658g, this.f24657f, this.f24659h);
    }

    public C7898l(Context context, int i9, int i10, int i11, RemoteViews remoteViews, Notification notification, int i12, String str) {
        super(i9, i10);
        this.f24656e = (Context) C2669l.m2152e(context, "Context must not be null!");
        this.f24659h = (Notification) C2669l.m2152e(notification, "Notification object can not be null!");
        this.f24655d = (RemoteViews) C2669l.m2152e(remoteViews, "RemoteViews object can not be null!");
        this.f24660i = i11;
        this.f24657f = i12;
        this.f24658g = str;
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo2181b(@NonNull Bitmap bitmap, @Nullable f<? super Bitmap> fVar) {
        m26088c(bitmap);
    }
}
