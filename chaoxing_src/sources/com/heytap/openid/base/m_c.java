package com.heytap.openid.base;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.provider.C1286c;
import com.heytap.openid.sdk.m_h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class m_c {
    public Handler m_f;
    public HandlerThread m_g;
    public Context m_h;
    public volatile IInterface m_a = null;
    public String m_b = null;
    public String m_c = null;
    public final Object m_d = new Object();
    public ServiceConnection m_e = null;
    public boolean m_i = false;
    public boolean m_j = false;
    public boolean m_k = false;
    public volatile ContentProviderClient m_l = null;
    public IBinder.DeathRecipient m_m = new m_a();

    public class m_a implements IBinder.DeathRecipient {
        @Override // android.os.IBinder.DeathRecipient
        public native void binderDied();

        public m_a() {
        }
    }

    public Intent m_a() {
        throw null;
    }

    public boolean m_b(String str) {
        throw null;
    }

    public String m_c(String str) {
        throw null;
    }

    public void m_a(Context context, String str, String str2) {
        throw null;
    }

    public String m_d(String str) {
        m_h.m_a("2049");
        Bundle bundle = new Bundle();
        bundle.putString("packageName", this.m_b);
        bundle.putString("signature", this.m_c);
        try {
            return this.m_l != null ? this.m_l.call(str, null, bundle).getString(str) : "";
        } catch (RemoteException unused) {
            Log.e("IDHelper", "3149");
            return "";
        } catch (Exception e11) {
            m_h.m_a("3150", e11);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m_e(String str) {
        String str2;
        synchronized (this.m_d) {
            try {
                m_h.m_a(str + " 2023");
                Handler handler = this.m_f;
                if (handler != null) {
                    Message messageObtainMessage = handler.obtainMessage();
                    if (str.equals("RESET_OUID")) {
                        messageObtainMessage.what = 3;
                    } else {
                        messageObtainMessage.what = 1;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("IdType", str);
                    messageObtainMessage.setData(bundle);
                    this.m_f.sendMessage(messageObtainMessage);
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                int i11 = str.equals("DUID") ? 5000 : 2000;
                try {
                    this.m_d.wait(i11);
                } catch (InterruptedException e11) {
                    e = e11;
                    str2 = "1022";
                    m_h.m_a(str2, e);
                    if (SystemClock.uptimeMillis() - jUptimeMillis > i11) {
                    }
                    m_h.m_a(str + " 2024");
                } catch (Exception e12) {
                    e = e12;
                    str2 = "1058";
                    m_h.m_a(str2, e);
                    if (SystemClock.uptimeMillis() - jUptimeMillis > i11) {
                    }
                    m_h.m_a(str + " 2024");
                }
                if (SystemClock.uptimeMillis() - jUptimeMillis > i11) {
                    Log.e("IDHelper", "1023");
                }
                m_h.m_a(str + " 2024");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public synchronized void m_a(Context context, List<String> list, boolean z11) {
        try {
            if (this.m_f == null) {
                HandlerThread handlerThread = new HandlerThread("GetIDWorkThread");
                this.m_g = handlerThread;
                handlerThread.start();
                this.m_f = new m_d(this, this.m_g.getLooper());
            }
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (!(z11 ? m_b(str) : m_a(str))) {
                    arrayList.add(str);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            m_h.m_a("2010");
            if (TextUtils.isEmpty(this.m_b)) {
                this.m_b = context.getPackageName();
            }
            if (TextUtils.isEmpty(this.m_c)) {
                this.m_c = com.heytap.openid.sdk.m_a.m_a(context, this.m_b, "SHA1");
            }
            if (this.m_i) {
                try {
                    try {
                        if (this.m_l == null) {
                            this.m_l = context.getContentResolver().acquireUnstableContentProviderClient(Uri.parse("content://com.oplus.omes.ids_provider"));
                        }
                    } catch (Exception e11) {
                        m_h.m_a("3148", e11);
                        if (this.m_l != null) {
                            if (Build.VERSION.SDK_INT >= 24) {
                            }
                        }
                    }
                    if (this.m_l == null) {
                        m_a(arrayList);
                        Log.e("IDHelper", "3147");
                        if (this.m_l != null) {
                            if (Build.VERSION.SDK_INT >= 24) {
                                C1286c.m1759a(this.m_l);
                            } else {
                                this.m_l.release();
                            }
                            this.m_l = null;
                        }
                        return;
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        m_e((String) it.next());
                    }
                    if (this.m_l != null) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            C1286c.m1759a(this.m_l);
                        } else {
                            this.m_l.release();
                        }
                        this.m_l = null;
                    }
                } catch (Throwable th2) {
                    if (this.m_l != null) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            C1286c.m1759a(this.m_l);
                        } else {
                            this.m_l.release();
                        }
                        this.m_l = null;
                    }
                    throw th2;
                }
            } else {
                m_a(arrayList);
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m_a(List<String> list) {
        String str;
        m_h.m_a("2048");
        if (this.m_a == null) {
            m_h.m_a("2009");
            try {
                if (this.m_h.bindService(m_a(), this.m_e, 1)) {
                    m_h.m_a("2013");
                    if (this.m_a == null) {
                        synchronized (this.m_d) {
                            try {
                                if (this.m_a == null) {
                                    this.m_d.wait(10000L);
                                }
                            } catch (InterruptedException e11) {
                                e = e11;
                                str = "1006";
                                m_h.m_a(str, e);
                                if (this.m_a == null) {
                                }
                            } catch (Exception e12) {
                                e = e12;
                                str = "1057";
                                m_h.m_a(str, e);
                                if (this.m_a == null) {
                                }
                            }
                        }
                    }
                } else {
                    Log.e("IDHelper", "1007");
                }
            } catch (Exception e13) {
                m_h.m_a("1008", e13);
            }
        }
        if (this.m_a == null) {
            Log.e("IDHelper", "1004");
            return;
        }
        Handler handler = this.m_f;
        if (handler != null) {
            handler.removeMessages(2);
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            m_e(it.next());
        }
        Handler handler2 = this.m_f;
        if (handler2 == null) {
            return;
        }
        Message messageObtainMessage = handler2.obtainMessage();
        messageObtainMessage.what = 2;
        this.m_f.sendMessageDelayed(messageObtainMessage, 300000L);
    }

    public boolean m_a(String str) {
        throw null;
    }
}
