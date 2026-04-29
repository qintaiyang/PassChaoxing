package com.heytap.openid;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface m_a extends IInterface {

    /* renamed from: com.heytap.openid.m_a$m_a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC42205m_a extends Binder implements m_a {
        public static final String m_a = com.heytap.openid.sdk.m_a.m_a("Y29tLmhleXRhcC5vcGVuaWQuSU9wZW5JRA==");

        public static native m_a m_a(IBinder iBinder);

        /* renamed from: com.heytap.openid.m_a$m_a$m_a, reason: collision with other inner class name */
        public static class C42206m_a implements m_a {
            public IBinder m_a;

            @Override // android.os.IInterface
            public native IBinder asBinder();

            @Override // com.heytap.openid.m_a
            public native String m_a(String str, String str2, String str3);

            public C42206m_a(IBinder iBinder) {
                this.m_a = iBinder;
            }
        }
    }

    String m_a(String str, String str2, String str3);
}
