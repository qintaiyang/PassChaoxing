package com.heytap.openid.framework;

import android.app.OplusNotificationManager;
import android.os.Build;
import com.android.id.impl.IdProviderImpl;
import com.heytap.openid.sdk.m_h;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class m_a {
    public IdProviderImpl m_a;
    public OplusNotificationManager m_b = null;

    /* renamed from: com.heytap.openid.framework.m_a$m_a, reason: collision with other inner class name */
    public static class C42204m_a {
        public static final m_a m_a = new m_a();
    }

    public final native void m_a();

    public m_a() {
        String localizedMessage;
        this.m_a = null;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 != 31 && i11 != 32) {
            try {
                this.m_a = new IdProviderImpl();
                return;
            } catch (Error | Exception e11) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("1084: ");
                if (e11.getMessage() != null) {
                    localizedMessage = e11.getMessage();
                } else {
                    localizedMessage = e11.getLocalizedMessage();
                }
                sb2.append(localizedMessage);
                m_h.m_b(sb2.toString());
                m_a();
                return;
            }
        }
        m_a();
    }
}
