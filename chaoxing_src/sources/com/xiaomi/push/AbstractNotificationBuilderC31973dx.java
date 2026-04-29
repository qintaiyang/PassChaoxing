package com.xiaomi.push;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.service.C32152af;
import com.xiaomi.push.service.C32153ag;
import com.xiaomi.push.service.C32211x;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.dx */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractNotificationBuilderC31973dx extends NotificationBuilderC31971dv {

    /* renamed from: a */
    private int f122471a;

    /* renamed from: a */
    protected Bitmap f122472a;

    /* renamed from: a */
    private RemoteViews f122473a;

    /* renamed from: a */
    protected CharSequence f122474a;

    /* renamed from: a */
    private String f122475a;

    /* renamed from: a */
    private ArrayList<Notification.Action> f122476a;

    /* renamed from: a */
    protected Map<String, String> f122477a;

    /* renamed from: a */
    private boolean f122478a;

    /* renamed from: b */
    private int f122479b;

    /* renamed from: b */
    protected CharSequence f122480b;

    /* renamed from: b */
    private boolean f122481b;

    public AbstractNotificationBuilderC31973dx(Context context, String str) {
        this(context, 0, str);
    }

    /* renamed from: c */
    private boolean m129441c() {
        Map<String, String> map = this.f122477a;
        return map != null && Boolean.parseBoolean(map.get("custom_builder_set_title"));
    }

    /* renamed from: d */
    private void m129442d() {
        super.setContentTitle(this.f122474a);
        super.setContentText(this.f122480b);
    }

    /* renamed from: a */
    public abstract String mo129422a();

    /* renamed from: a */
    public void m129453a(int i11, Notification.Action action) {
    }

    /* renamed from: a */
    public abstract boolean mo129424a();

    @Override // android.app.Notification.Builder
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractNotificationBuilderC31973dx setContentText(CharSequence charSequence) {
        this.f122480b = charSequence;
        return this;
    }

    /* renamed from: b */
    public abstract String mo129426b();

    public AbstractNotificationBuilderC31973dx(Context context, int i11, String str) {
        super(context);
        this.f122476a = new ArrayList<>();
        this.f122479b = 0;
        this.f122475a = str;
        this.f122471a = i11;
        m129440c();
    }

    @Override // android.app.Notification.Builder
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractNotificationBuilderC31973dx setContentTitle(CharSequence charSequence) {
        this.f122474a = charSequence;
        return this;
    }

    /* renamed from: b */
    public final void m129456b() {
        super.setContentTitle(this.f122474a);
        super.setContentText(this.f122480b);
        Bitmap bitmap = this.f122472a;
        if (bitmap != null) {
            super.setLargeIcon(bitmap);
        }
    }

    /* renamed from: d */
    private boolean m129443d() {
        return (TextUtils.isEmpty(mo129426b()) || TextUtils.isEmpty(this.f122475a)) ? false : true;
    }

    /* renamed from: e */
    private boolean m129444e() {
        if (m129443d() && m129445f()) {
            return true;
        }
        return false;
    }

    /* renamed from: f */
    private boolean m129445f() {
        List<StatusBarNotification> listM130779b = C32152af.m130756a(m129429a(), this.f122475a).m130779b();
        if (listM130779b != null && !listM130779b.isEmpty()) {
            for (StatusBarNotification statusBarNotification : listM130779b) {
                if (statusBarNotification.getId() == this.f122471a) {
                    if (statusBarNotification.getNotification() == null) {
                        return false;
                    }
                    return !r0.extras.getBoolean("mipush.customCopyLayout", true);
                }
            }
        }
        return false;
    }

    @Override // android.app.Notification.Builder
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractNotificationBuilderC31973dx setLargeIcon(Bitmap bitmap) {
        this.f122472a = bitmap;
        return this;
    }

    /* renamed from: c */
    private void m129440c() {
        int iM129427a = m129427a(m129429a().getResources(), m129439c(), "layout", m129429a().getPackageName());
        if (iM129427a != 0) {
            this.f122473a = new RemoteViews(m129429a().getPackageName(), iM129427a);
            this.f122478a = mo129424a();
        } else {
            AbstractC31818b.m128227a("create RemoteViews failed, no such layout resource was found");
        }
    }

    @Override // com.xiaomi.push.NotificationBuilderC31971dv
    /* renamed from: a */
    public NotificationBuilderC31971dv mo129432a(Map<String, String> map) {
        this.f122477a = map;
        return this;
    }

    @Override // android.app.Notification.Builder
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractNotificationBuilderC31973dx addAction(int i11, CharSequence charSequence, PendingIntent pendingIntent) {
        addAction(new Notification.Action(i11, charSequence, pendingIntent));
        return this;
    }

    @Override // android.app.Notification.Builder
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractNotificationBuilderC31973dx addAction(Notification.Action action) {
        if (action != null) {
            this.f122476a.add(action);
        }
        int i11 = this.f122479b;
        this.f122479b = i11 + 1;
        m129453a(i11, action);
        return this;
    }

    /* renamed from: b */
    public final boolean m129457b() {
        return this.f122478a;
    }

    @Override // com.xiaomi.push.NotificationBuilderC31971dv
    /* renamed from: a */
    public void mo129423a() {
        super.mo129423a();
        Bundle bundle = new Bundle();
        if (m129443d()) {
            bundle.putBoolean("mipush.customCopyLayout", this.f122481b);
        } else {
            bundle.putBoolean("mipush.customCopyLayout", false);
        }
        bundle.putBoolean("miui.customHeight", false);
        bundle.putBoolean("mipush.customNotification", true);
        bundle.putInt("mipush.customLargeIconId", m129428a("large_icon"));
        if (this.f122476a.size() > 0) {
            Notification.Action[] actionArr = new Notification.Action[this.f122476a.size()];
            this.f122476a.toArray(actionArr);
            bundle.putParcelableArray("mipush.customActions", actionArr);
        }
        if (!m129441c() && C32153ag.m130798a(m129429a().getContentResolver())) {
            bundle.putCharSequence("mipush.customTitle", this.f122474a);
            bundle.putCharSequence("mipush.customContent", this.f122480b);
        } else {
            m129442d();
        }
        addExtras(bundle);
    }

    /* renamed from: c */
    private String m129439c() {
        boolean zM129444e = m129444e();
        this.f122481b = zM129444e;
        return zM129444e ? mo129426b() : mo129422a();
    }

    /* renamed from: a */
    public final RemoteViews m129448a() {
        return this.f122473a;
    }

    /* renamed from: a */
    public void m129452a(int i11) {
        Bitmap bitmapM129438a = m129438a();
        if (bitmapM129438a != null) {
            m129448a().setImageViewBitmap(i11, bitmapM129438a);
            return;
        }
        int iM129817b = C32030g.m129817b(m129429a(), this.f122475a);
        if (iM129817b != 0) {
            m129448a().setImageViewResource(i11, iM129817b);
        }
    }

    /* renamed from: a */
    private Bitmap m129438a() {
        return C32211x.m131193a(C32030g.m129808a(m129429a(), this.f122475a));
    }

    /* renamed from: a */
    public int m129446a(float f11) {
        return (int) ((f11 * m129429a().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a */
    public Bitmap m129447a(Bitmap bitmap, float f11) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        canvas.drawRoundRect(new RectF(rect), f11, f11, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    /* renamed from: a */
    public final boolean m129454a(int i11) {
        return ((((double) Color.red(i11)) * 0.299d) + (((double) Color.green(i11)) * 0.587d)) + (((double) Color.blue(i11)) * 0.114d) < 192.0d;
    }
}
