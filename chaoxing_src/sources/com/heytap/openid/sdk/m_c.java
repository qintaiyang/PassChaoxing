package com.heytap.openid.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class m_c extends com.heytap.openid.base.m_c {

    public class m_a implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public native void onServiceConnected(ComponentName componentName, IBinder iBinder);

        @Override // android.content.ServiceConnection
        public native void onServiceDisconnected(ComponentName componentName);

        public m_a() {
        }
    }

    public static class m_b {
        public static final m_c m_a = new m_c();
    }

    @Override // com.heytap.openid.base.m_c
    public native Intent m_a();

    @Override // com.heytap.openid.base.m_c
    public native void m_a(Context context, String str, String str2);

    public native boolean m_a(Context context);

    @Override // com.heytap.openid.base.m_c
    public native boolean m_a(String str);

    @Override // com.heytap.openid.base.m_c
    public native boolean m_b(String str);

    @Override // com.heytap.openid.base.m_c
    public native String m_c(String str);

    public m_c() {
        this.m_e = new m_a();
    }
}
