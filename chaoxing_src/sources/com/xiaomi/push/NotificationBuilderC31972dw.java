package com.xiaomi.push;

import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.fanzhou.document.SpeechInfo;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.service.C32211x;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.dw */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NotificationBuilderC31972dw extends AbstractNotificationBuilderC31973dx {

    /* renamed from: a */
    private int f122465a;

    /* renamed from: a */
    private PendingIntent f122466a;

    /* renamed from: b */
    private int f122467b;

    /* renamed from: b */
    private Bitmap f122468b;

    /* renamed from: c */
    private int f122469c;

    /* renamed from: c */
    private CharSequence f122470c;

    @Override // com.xiaomi.push.AbstractNotificationBuilderC31973dx
    /* renamed from: a */
    public String mo129422a() {
        return "notification_colorful";
    }

    @Override // com.xiaomi.push.AbstractNotificationBuilderC31973dx
    /* renamed from: b */
    public String mo129426b() {
        return "notification_colorful_copy";
    }

    @Override // com.xiaomi.push.AbstractNotificationBuilderC31973dx
    /* renamed from: a */
    public boolean mo129424a() {
        if (!C32097j.m130561a()) {
            return false;
        }
        Resources resources = m129429a().getResources();
        String packageName = m129429a().getPackageName();
        return (m129427a(resources, "icon", "id", packageName) == 0 || m129427a(resources, "title", "id", packageName) == 0 || m129427a(resources, "content", "id", packageName) == 0) ? false : true;
    }

    /* renamed from: b */
    public NotificationBuilderC31972dw m129436b(String str) {
        if (m129457b() && !TextUtils.isEmpty(str)) {
            try {
                this.f122465a = Color.parseColor(str);
                return this;
            } catch (Exception unused) {
                AbstractC31818b.m128227a("parse colorful notification bg color error");
            }
        }
        return this;
    }

    public NotificationBuilderC31972dw(Context context, int i11, String str) {
        super(context, i11, str);
        this.f122465a = 16777216;
        this.f122467b = 16777216;
        this.f122469c = 16777216;
    }

    /* renamed from: c */
    public NotificationBuilderC31972dw m129437c(String str) {
        if (m129457b() && !TextUtils.isEmpty(str)) {
            try {
                this.f122469c = Color.parseColor(str);
                return this;
            } catch (Exception unused) {
                AbstractC31818b.m128227a("parse colorful notification image text color error");
            }
        }
        return this;
    }

    /* renamed from: a */
    public NotificationBuilderC31972dw m129435a(CharSequence charSequence, PendingIntent pendingIntent) {
        if (m129457b()) {
            super.addAction(0, charSequence, pendingIntent);
            this.f122470c = charSequence;
            this.f122466a = pendingIntent;
        }
        return this;
    }

    @Override // com.xiaomi.push.NotificationBuilderC31971dv
    /* renamed from: a */
    public NotificationBuilderC31972dw mo129421a(String str) {
        if (m129457b() && !TextUtils.isEmpty(str)) {
            try {
                this.f122467b = Color.parseColor(str);
                return this;
            } catch (Exception unused) {
                AbstractC31818b.m128227a("parse colorful notification button bg color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.AbstractNotificationBuilderC31973dx
    /* renamed from: a */
    public NotificationBuilderC31972dw setLargeIcon(Bitmap bitmap) {
        if (m129457b() && bitmap != null) {
            if (bitmap.getWidth() == 984 && bitmap.getHeight() >= 177 && bitmap.getHeight() <= 207) {
                this.f122468b = bitmap;
                return this;
            }
            AbstractC31818b.m128227a("colorful notification bg image resolution error, must [984*177, 984*207]");
        }
        return this;
    }

    @Override // com.xiaomi.push.AbstractNotificationBuilderC31973dx, com.xiaomi.push.NotificationBuilderC31971dv
    /* renamed from: a */
    public void mo129423a() {
        if (m129457b()) {
            super.mo129423a();
            Resources resources = m129429a().getResources();
            String packageName = m129429a().getPackageName();
            int iM129427a = m129427a(resources, "icon", "id", packageName);
            if (((AbstractNotificationBuilderC31973dx) this).f122472a == null) {
                m129452a(iM129427a);
            } else {
                m129448a().setImageViewBitmap(iM129427a, ((AbstractNotificationBuilderC31973dx) this).f122472a);
            }
            int iM129427a2 = m129427a(resources, "title", "id", packageName);
            int iM129427a3 = m129427a(resources, "content", "id", packageName);
            m129448a().setTextViewText(iM129427a2, ((AbstractNotificationBuilderC31973dx) this).f122474a);
            m129448a().setTextViewText(iM129427a3, ((AbstractNotificationBuilderC31973dx) this).f122480b);
            if (!TextUtils.isEmpty(this.f122470c)) {
                int iM129427a4 = m129427a(resources, "buttonContainer", "id", packageName);
                int iM129427a5 = m129427a(resources, "button", "id", packageName);
                int iM129427a6 = m129427a(resources, "buttonBg", "id", packageName);
                m129448a().setViewVisibility(iM129427a4, 0);
                m129448a().setTextViewText(iM129427a5, this.f122470c);
                m129448a().setOnClickPendingIntent(iM129427a4, this.f122466a);
                if (this.f122467b != 16777216) {
                    int iM129446a = m129446a(70.0f);
                    int iM129446a2 = m129446a(29.0f);
                    m129448a().setImageViewBitmap(iM129427a6, C32211x.m131193a(m129433a(this.f122467b, iM129446a, iM129446a2, iM129446a2 / 2.0f)));
                    m129448a().setTextColor(iM129427a5, m129454a(this.f122467b) ? -1 : -16777216);
                }
            }
            int iM129427a7 = m129427a(resources, SpeechInfo.BEGIN, "id", packageName);
            int iM129427a8 = m129427a(resources, "container", "id", packageName);
            if (this.f122465a != 16777216) {
                if (C32097j.m130554a(m129429a()) >= 10) {
                    m129448a().setImageViewBitmap(iM129427a7, C32211x.m131193a(m129433a(this.f122465a, 984, 192, 30.0f)));
                } else {
                    m129448a().setImageViewBitmap(iM129427a7, C32211x.m131193a(m129433a(this.f122465a, 984, 192, 0.0f)));
                }
                m129434a(m129448a(), iM129427a8, iM129427a2, iM129427a3, m129454a(this.f122465a));
            } else if (this.f122468b != null) {
                if (C32097j.m130554a(m129429a()) >= 10) {
                    m129448a().setImageViewBitmap(iM129427a7, m129447a(this.f122468b, 30.0f));
                } else {
                    m129448a().setImageViewBitmap(iM129427a7, this.f122468b);
                }
                Map<String, String> map = ((AbstractNotificationBuilderC31973dx) this).f122477a;
                if (map != null && this.f122469c == 16777216) {
                    m129437c(map.get("notification_image_text_color"));
                }
                int i11 = this.f122469c;
                m129434a(m129448a(), iM129427a8, iM129427a2, iM129427a3, i11 == 16777216 || !m129454a(i11));
            } else if (Build.VERSION.SDK_INT >= 24) {
                m129448a().setViewVisibility(iM129427a, 8);
                m129448a().setViewVisibility(iM129427a7, 8);
                try {
                    C31891aw.m128703a((Object) this, "setStyle", C32106r.m130597a(m129429a(), "android.app.Notification$DecoratedCustomViewStyle").getConstructor(null).newInstance(null));
                } catch (Exception unused) {
                    AbstractC31818b.m128227a("load class DecoratedCustomViewStyle failed");
                }
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("miui.customHeight", true);
            addExtras(bundle);
            setCustomContentView(m129448a());
            return;
        }
        m129456b();
    }

    /* renamed from: a */
    private void m129434a(RemoteViews remoteViews, int i11, int i12, int i13, boolean z11) {
        int iM129446a = m129446a(6.0f);
        remoteViews.setViewPadding(i11, iM129446a, 0, iM129446a, 0);
        if (z11) {
            remoteViews.setTextColor(i12, -1);
            remoteViews.setTextColor(i13, -1);
        } else {
            remoteViews.setTextColor(i12, -16777216);
            remoteViews.setTextColor(i13, -16777216);
        }
    }

    /* renamed from: a */
    private Drawable m129433a(int i11, int i12, int i13, float f11) {
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShape(new RoundRectShape(new float[]{f11, f11, f11, f11, f11, f11, f11, f11}, null, null));
        shapeDrawable.getPaint().setColor(i11);
        shapeDrawable.getPaint().setStyle(Paint.Style.FILL);
        shapeDrawable.setIntrinsicWidth(i12);
        shapeDrawable.setIntrinsicHeight(i13);
        return shapeDrawable;
    }
}
