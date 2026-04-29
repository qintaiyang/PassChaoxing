package com.xiaomi.push;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"NewApi"})
/* renamed from: com.xiaomi.push.dv */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NotificationBuilderC31971dv extends Notification.Builder {

    /* renamed from: a */
    private Context f122464a;

    /* renamed from: a */
    public NotificationBuilderC31971dv mo129432a(Map<String, String> map) {
        return this;
    }

    /* renamed from: a */
    public void mo129423a() {
    }

    public NotificationBuilderC31971dv(Context context) {
        super(context);
        this.f122464a = context;
    }

    /* renamed from: a */
    public Context m129429a() {
        return this.f122464a;
    }

    @Override // android.app.Notification.Builder
    public Notification build() {
        mo129423a();
        return super.build();
    }

    /* renamed from: a */
    public int m129427a(Resources resources, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        return resources.getIdentifier(str, str2, str3);
    }

    /* renamed from: a */
    public final int m129428a(String str) {
        return m129427a(m129429a().getResources(), str, "id", m129429a().getPackageName());
    }

    @Override // android.app.Notification.Builder
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public NotificationBuilderC31971dv addExtras(Bundle bundle) {
        super.addExtras(bundle);
        return this;
    }

    @Override // android.app.Notification.Builder
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public NotificationBuilderC31971dv setCustomContentView(RemoteViews remoteViews) {
        if (Build.VERSION.SDK_INT >= 24) {
            super.setCustomContentView(remoteViews);
            return this;
        }
        super.setContent(remoteViews);
        return this;
    }

    /* renamed from: a */
    public NotificationBuilderC31971dv mo129421a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                C31891aw.m128703a((Object) this, "setColor", Integer.valueOf(Color.parseColor(str)));
                return this;
            } catch (Exception e11) {
                AbstractC31818b.m128241d("fail to set color. " + e11);
            }
        }
        return this;
    }
}
