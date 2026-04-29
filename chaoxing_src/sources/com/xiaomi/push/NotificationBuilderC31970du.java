package com.xiaomi.push;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.fanzhou.document.SpeechInfo;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.du */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NotificationBuilderC31970du extends AbstractNotificationBuilderC31973dx {

    /* renamed from: a */
    private int f122461a;

    /* renamed from: b */
    private Bitmap f122462b;

    /* renamed from: c */
    private Bitmap f122463c;

    @Override // com.xiaomi.push.AbstractNotificationBuilderC31973dx, android.app.Notification.Builder
    /* renamed from: a */
    public AbstractNotificationBuilderC31973dx setLargeIcon(Bitmap bitmap) {
        return this;
    }

    @Override // com.xiaomi.push.AbstractNotificationBuilderC31973dx
    /* renamed from: b */
    public String mo129426b() {
        return null;
    }

    @Override // com.xiaomi.push.AbstractNotificationBuilderC31973dx
    /* renamed from: a */
    public String mo129422a() {
        return "notification_banner";
    }

    /* renamed from: b */
    public NotificationBuilderC31970du m129425b(Bitmap bitmap) {
        if (m129457b() && bitmap != null) {
            this.f122463c = bitmap;
        }
        return this;
    }

    public NotificationBuilderC31970du(Context context, String str) {
        super(context, str);
        this.f122461a = 16777216;
    }

    @Override // com.xiaomi.push.AbstractNotificationBuilderC31973dx
    /* renamed from: a */
    public boolean mo129424a() {
        if (!C32097j.m130561a()) {
            return false;
        }
        Resources resources = m129429a().getResources();
        String packageName = m129429a().getPackageName();
        return (m129427a(m129429a().getResources(), SpeechInfo.BEGIN, "id", m129429a().getPackageName()) == 0 || m129427a(resources, "icon", "id", packageName) == 0 || m129427a(resources, "title", "id", packageName) == 0 || C32097j.m130554a(m129429a()) < 9) ? false : true;
    }

    @Override // com.xiaomi.push.AbstractNotificationBuilderC31973dx
    /* renamed from: a */
    public NotificationBuilderC31970du setLargeIcon(Bitmap bitmap) {
        if (m129457b() && bitmap != null) {
            if (bitmap.getWidth() == 984 && 184 <= bitmap.getHeight() && bitmap.getHeight() <= 1678) {
                this.f122462b = bitmap;
                return this;
            }
            AbstractC31818b.m128227a("colorful notification banner image resolution error, must belong to [984*184, 984*1678]");
        }
        return this;
    }

    @Override // com.xiaomi.push.NotificationBuilderC31971dv
    /* renamed from: a */
    public NotificationBuilderC31970du mo129421a(String str) {
        if (m129457b() && !TextUtils.isEmpty(str)) {
            try {
                this.f122461a = Color.parseColor(str);
                return this;
            } catch (Exception unused) {
                AbstractC31818b.m128227a("parse banner notification image text color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.AbstractNotificationBuilderC31973dx, com.xiaomi.push.NotificationBuilderC31971dv
    /* renamed from: a */
    public void mo129423a() {
        if (m129457b() && this.f122462b != null) {
            super.mo129423a();
            Resources resources = m129429a().getResources();
            String packageName = m129429a().getPackageName();
            int iM129427a = m129427a(resources, SpeechInfo.BEGIN, "id", packageName);
            if (C32097j.m130554a(m129429a()) >= 10) {
                m129448a().setImageViewBitmap(iM129427a, m129447a(this.f122462b, 30.0f));
            } else {
                m129448a().setImageViewBitmap(iM129427a, this.f122462b);
            }
            int iM129427a2 = m129427a(resources, "icon", "id", packageName);
            if (this.f122463c != null) {
                m129448a().setImageViewBitmap(iM129427a2, this.f122463c);
            } else {
                m129452a(iM129427a2);
            }
            int iM129427a3 = m129427a(resources, "title", "id", packageName);
            m129448a().setTextViewText(iM129427a3, ((AbstractNotificationBuilderC31973dx) this).f122474a);
            Map<String, String> map = ((AbstractNotificationBuilderC31973dx) this).f122477a;
            if (map != null && this.f122461a == 16777216) {
                mo129421a(map.get("notification_image_text_color"));
            }
            RemoteViews remoteViewsM129448a = m129448a();
            int i11 = this.f122461a;
            remoteViewsM129448a.setTextColor(iM129427a3, (i11 == 16777216 || !m129454a(i11)) ? -1 : -16777216);
            setCustomContentView(m129448a());
            Bundle bundle = new Bundle();
            bundle.putBoolean("miui.customHeight", true);
            addExtras(bundle);
            return;
        }
        m129456b();
    }
}
