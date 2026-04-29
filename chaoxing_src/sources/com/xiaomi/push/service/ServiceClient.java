package com.xiaomi.push.service;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.C31889au;
import com.xiaomi.push.C31974dy;
import com.xiaomi.push.C32015fl;
import com.xiaomi.push.C32016fm;
import com.xiaomi.push.C32017fn;
import com.xiaomi.push.C32020fq;
import com.xiaomi.push.C32027fx;
import com.xiaomi.push.C32097j;
import com.xiaomi.push.C32106r;
import com.xiaomi.push.C32218x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.http.NameValuePair;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ServiceClient {

    /* renamed from: a */
    private static ServiceClient f123824a;

    /* renamed from: a */
    private static String f123825a;

    /* renamed from: a */
    private Context f123828a;

    /* renamed from: a */
    private boolean f123831a;

    /* renamed from: b */
    private Messenger f123832b;

    /* renamed from: b */
    private static String f123826b = C32027fx.m129781a(5) + Constants.ACCEPT_TIME_SEPARATOR_SERVER;

    /* renamed from: a */
    private static long f123823a = 0;

    /* renamed from: a */
    private Messenger f123829a = null;

    /* renamed from: a */
    private final BroadcastReceiver f123827a = new BroadcastReceiver() { // from class: com.xiaomi.push.service.ServiceClient.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C31889au.m128678a();
        }
    };

    /* renamed from: a */
    private List<Message> f123830a = new ArrayList();

    /* renamed from: b */
    private boolean f123833b = false;

    public boolean closeChannel() {
        Intent intentM130612a = m130612a();
        intentM130612a.setAction(AbstractC32160an.f124030i);
        return startServiceSafely(intentM130612a);
    }

    @Deprecated
    public boolean forceReconnection(String str, String str2, String str3, String str4, String str5, boolean z11, List<NameValuePair> list, List<NameValuePair> list2) {
        return forceReconnection(str, str2, str3, str4, str5, z11, m130619a(list), m130619a(list2));
    }

    @Deprecated
    public int openChannel(String str, String str2, String str3, String str4, String str5, boolean z11, List<NameValuePair> list, List<NameValuePair> list2) {
        return openChannel(str, str2, str3, str4, str5, m130619a(list), m130619a(list2), z11);
    }

    @Deprecated
    public void resetConnection(String str, String str2, String str3, String str4, String str5, boolean z11, List<NameValuePair> list, List<NameValuePair> list2) {
        resetConnection(str, str2, str3, str4, str5, z11, m130619a(list), m130619a(list2));
    }

    public boolean sendMessage(C32017fn c32017fn, boolean z11) {
        if (!C31889au.m128680a(this.f123828a)) {
            return false;
        }
        Intent intentM130612a = m130612a();
        String strM129458a = C31974dy.m129458a();
        if (!TextUtils.isEmpty(strM129458a)) {
            C32015fl c32015fl = new C32015fl("pf", null, null, null);
            C32015fl c32015fl2 = new C32015fl("sent", null, null, null);
            c32015fl2.m129704a(strM129458a);
            c32015fl.m129703a(c32015fl2);
            c32017fn.m129742a(c32015fl);
        }
        Bundle bundleMo129708a = c32017fn.mo129708a();
        if (bundleMo129708a == null) {
            return false;
        }
        AbstractC31818b.m128239c("SEND:" + c32017fn.mo129710a());
        intentM130612a.setAction(AbstractC32160an.f124026e);
        intentM130612a.putExtra(AbstractC32160an.f124013J, f123825a);
        intentM130612a.putExtra("ext_packet", bundleMo129708a);
        intentM130612a.putExtra("ext_encrypt", z11);
        return startServiceSafely(intentM130612a);
    }

    @Deprecated
    public void updateChannelInfo(String str, List<NameValuePair> list, List<NameValuePair> list2) {
        updateChannelInfo(str, m130619a(list), m130619a(list2));
    }

    /* renamed from: b */
    private void m130626b() {
        this.f123828a.getPackageManager().setComponentEnabledSetting(new ComponentName(this.f123828a, (Class<?>) XMPushService.class), 1, 1);
    }

    public static ServiceClient getInstance(Context context) {
        if (f123824a == null) {
            f123824a = new ServiceClient(context);
        }
        return f123824a;
    }

    public static String getSession() {
        return f123825a;
    }

    public static void setSession(String str) {
        f123825a = str;
    }

    public boolean batchSendMessage(C32017fn[] c32017fnArr, boolean z11) {
        if (!C31889au.m128680a(this.f123828a)) {
            return false;
        }
        Intent intentM130612a = m130612a();
        int length = c32017fnArr.length;
        Bundle[] bundleArr = new Bundle[length];
        for (int i11 = 0; i11 < c32017fnArr.length; i11++) {
            String strM129458a = C31974dy.m129458a();
            if (!TextUtils.isEmpty(strM129458a)) {
                C32015fl c32015fl = new C32015fl("pf", null, null, null);
                C32015fl c32015fl2 = new C32015fl("sent", null, null, null);
                c32015fl2.m129704a(strM129458a);
                c32015fl.m129703a(c32015fl2);
                c32017fnArr[i11].m129742a(c32015fl);
            }
            AbstractC31818b.m128239c("SEND:" + c32017fnArr[i11].mo129710a());
            bundleArr[i11] = c32017fnArr[i11].mo129708a();
        }
        if (length <= 0) {
            return false;
        }
        intentM130612a.setAction(AbstractC32160an.f124028g);
        intentM130612a.putExtra(AbstractC32160an.f124013J, f123825a);
        intentM130612a.putExtra("ext_packets", bundleArr);
        intentM130612a.putExtra("ext_encrypt", z11);
        return startServiceSafely(intentM130612a);
    }

    public boolean forceReconnection(String str, String str2, String str3, String str4, String str5, boolean z11, Map<String, String> map, Map<String, String> map2) {
        Intent intentM130612a = m130612a();
        intentM130612a.setAction(AbstractC32160an.f124031j);
        m130623a(intentM130612a, str, str2, str3, str4, str5, z11, map, map2);
        return startServiceSafely(intentM130612a);
    }

    public boolean isMiuiPushServiceEnabled() {
        return this.f123831a;
    }

    public boolean notifyMessage(Bundle bundle, String str, String str2) {
        if (bundle == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            AbstractC31818b.m128227a("Failed to notify message: bundle|userId|chid may be empty");
            return false;
        }
        Intent intentM130612a = m130612a();
        intentM130612a.setAction(AbstractC32160an.f124036o);
        intentM130612a.putExtras(bundle);
        AbstractC31818b.m128243e("notify: chid=" + str2 + " bundle:" + bundle);
        return startServiceSafely(intentM130612a);
    }

    public int openChannel(String str, String str2, String str3, String str4, String str5, Map<String, String> map, Map<String, String> map2, boolean z11) {
        Intent intentM130612a = m130612a();
        intentM130612a.setAction(AbstractC32160an.f124025d);
        m130623a(intentM130612a, str, str2, str3, str4, str5, z11, map, map2);
        startServiceSafely(intentM130612a);
        return 0;
    }

    public void resetConnection(String str, String str2, String str3, String str4, String str5, boolean z11, Map<String, String> map, Map<String, String> map2) {
        Intent intentM130612a = m130612a();
        intentM130612a.setAction(AbstractC32160an.f124032k);
        m130623a(intentM130612a, str, str2, str3, str4, str5, z11, map, map2);
        startServiceSafely(intentM130612a);
    }

    public boolean sendIQ(C32016fm c32016fm) {
        if (!C31889au.m128680a(this.f123828a)) {
            return false;
        }
        Intent intentM130612a = m130612a();
        Bundle bundleMo129708a = c32016fm.mo129708a();
        if (bundleMo129708a == null) {
            return false;
        }
        AbstractC31818b.m128239c("SEND:" + c32016fm.mo129710a());
        intentM130612a.setAction(AbstractC32160an.f124027f);
        intentM130612a.putExtra(AbstractC32160an.f124013J, f123825a);
        intentM130612a.putExtra("ext_packet", bundleMo129708a);
        return startServiceSafely(intentM130612a);
    }

    public boolean sendPresence(C32020fq c32020fq) {
        if (!C31889au.m128680a(this.f123828a)) {
            return false;
        }
        Intent intentM130612a = m130612a();
        Bundle bundleMo129708a = c32020fq.mo129708a();
        if (bundleMo129708a == null) {
            return false;
        }
        AbstractC31818b.m128239c("SEND:" + c32020fq.mo129710a());
        intentM130612a.setAction(AbstractC32160an.f124029h);
        intentM130612a.putExtra(AbstractC32160an.f124013J, f123825a);
        intentM130612a.putExtra("ext_packet", bundleMo129708a);
        return startServiceSafely(intentM130612a);
    }

    public void setMessenger(Messenger messenger) {
        this.f123829a = messenger;
    }

    public void updateChannelInfo(String str, Map<String, String> map, Map<String, String> map2) {
        Intent intentM130612a = m130612a();
        intentM130612a.setAction(AbstractC32160an.f124033l);
        if (map != null) {
            String strM130617a = m130617a(map);
            if (!TextUtils.isEmpty(strM130617a)) {
                intentM130612a.putExtra(AbstractC32160an.f124007D, strM130617a);
            }
        }
        if (map2 != null) {
            String strM130617a2 = m130617a(map2);
            if (!TextUtils.isEmpty(strM130617a2)) {
                intentM130612a.putExtra(AbstractC32160an.f124008E, strM130617a2);
            }
        }
        intentM130612a.putExtra(AbstractC32160an.f124043v, str);
        startServiceSafely(intentM130612a);
    }

    private ServiceClient(Context context) {
        this.f123831a = false;
        Context applicationContext = context.getApplicationContext();
        this.f123828a = applicationContext;
        C32106r.m130599a(applicationContext);
        m130621a(this.f123828a);
        if (m130624a()) {
            AbstractC31818b.m128239c("use miui push service");
            this.f123831a = true;
        }
    }

    public void checkAlive() {
        Intent intentM130612a = m130612a();
        intentM130612a.setAction("com.xiaomi.push.check_alive");
        startServiceSafely(intentM130612a);
    }

    public boolean startServiceSafely(Intent intent) {
        try {
            if (!C32097j.m130561a() && Build.VERSION.SDK_INT >= 26) {
                m130622a(intent);
                return true;
            }
            this.f123828a.startService(intent);
            return true;
        } catch (Exception e11) {
            AbstractC31818b.m128231a(e11);
            return false;
        }
    }

    public boolean closeChannel(String str) {
        Intent intentM130612a = m130612a();
        intentM130612a.setAction(AbstractC32160an.f124030i);
        intentM130612a.putExtra(AbstractC32160an.f124043v, str);
        return startServiceSafely(intentM130612a);
    }

    /* renamed from: a */
    private void m130621a(Context context) {
        try {
            C31889au.m128669a(context);
        } catch (Throwable th2) {
            AbstractC31818b.m128227a("add network status listener failed:" + th2);
        }
    }

    /* renamed from: a */
    private Map<String, String> m130619a(List<NameValuePair> list) {
        HashMap map = new HashMap();
        if (list != null && list.size() > 0) {
            for (NameValuePair nameValuePair : list) {
                if (nameValuePair != null) {
                    map.put(nameValuePair.getName(), nameValuePair.getValue());
                }
            }
        }
        return map;
    }

    public boolean closeChannel(String str, String str2) {
        Intent intentM130612a = m130612a();
        intentM130612a.setAction(AbstractC32160an.f124030i);
        intentM130612a.putExtra(AbstractC32160an.f124043v, str);
        intentM130612a.putExtra(AbstractC32160an.f124040s, str2);
        return startServiceSafely(intentM130612a);
    }

    /* renamed from: a */
    private void m130623a(Intent intent, String str, String str2, String str3, String str4, String str5, boolean z11, Map<String, String> map, Map<String, String> map2) {
        intent.putExtra(AbstractC32160an.f124040s, str);
        intent.putExtra(AbstractC32160an.f124043v, str2);
        intent.putExtra(AbstractC32160an.f124047z, str3);
        intent.putExtra(AbstractC32160an.f124005B, str5);
        intent.putExtra(AbstractC32160an.f124004A, str4);
        intent.putExtra(AbstractC32160an.f124006C, z11);
        intent.putExtra(AbstractC32160an.f124013J, f123825a);
        intent.putExtra(AbstractC32160an.f124017N, this.f123829a);
        if (map != null && map.size() > 0) {
            String strM130617a = m130617a(map);
            if (!TextUtils.isEmpty(strM130617a)) {
                intent.putExtra(AbstractC32160an.f124007D, strM130617a);
            }
        }
        if (map2 == null || map2.size() <= 0) {
            return;
        }
        String strM130617a2 = m130617a(map2);
        if (TextUtils.isEmpty(strM130617a2)) {
            return;
        }
        intent.putExtra(AbstractC32160an.f124008E, strM130617a2);
    }

    public boolean sendMessage(byte[] bArr, String str, String str2) {
        String strSubstring;
        if (C31889au.m128680a(this.f123828a) && bArr != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Intent intentM130612a = m130612a();
            intentM130612a.setAction(AbstractC32160an.f124026e);
            intentM130612a.putExtra(AbstractC32160an.f124013J, f123825a);
            intentM130612a.putExtra("ext_raw_packet", bArr);
            int iIndexOf = str.indexOf("@");
            String strSubstring2 = null;
            String strSubstring3 = iIndexOf != -1 ? str.substring(0, iIndexOf) : null;
            int iLastIndexOf = str.lastIndexOf("/");
            if (iLastIndexOf != -1) {
                strSubstring2 = str.substring(iIndexOf + 1, iLastIndexOf);
                strSubstring = str.substring(iLastIndexOf + 1);
            } else {
                strSubstring = null;
            }
            intentM130612a.putExtra(AbstractC32160an.f124040s, strSubstring3);
            intentM130612a.putExtra(AbstractC32160an.f124041t, strSubstring2);
            intentM130612a.putExtra(AbstractC32160an.f124042u, strSubstring);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(f123826b);
            long j11 = f123823a;
            f123823a = 1 + j11;
            sb2.append(j11);
            String string = sb2.toString();
            intentM130612a.putExtra("ext_pkt_id", string);
            intentM130612a.putExtra("ext_chid", str2);
            AbstractC31818b.m128243e("SEND: chid=" + str2 + ", packetId=" + string);
            return startServiceSafely(intentM130612a);
        }
        AbstractC31818b.m128227a("Failed to send message: message|userId|chid may be empty, or the network is unavailable.");
        return false;
    }

    /* renamed from: a */
    private String m130617a(Map<String, String> map) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 1;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append(entry.getValue());
            if (i11 < map.size()) {
                sb2.append(",");
            }
            i11++;
        }
        return sb2.toString();
    }

    /* renamed from: a */
    private boolean m130624a() throws PackageManager.NameNotFoundException {
        if (C32218x.f124259a) {
            return false;
        }
        try {
            PackageInfo packageInfo = this.f123828a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode >= 104;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    private String m130616a() {
        try {
            if (this.f123828a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 106) {
                return "com.xiaomi.push.service.XMPushService";
            }
            return "com.xiaomi.xmsf.push.service.XMPushService";
        } catch (Exception unused) {
            return "com.xiaomi.xmsf.push.service.XMPushService";
        }
    }

    /* renamed from: a */
    private Intent m130612a() {
        if (isMiuiPushServiceEnabled()) {
            Intent intent = new Intent();
            intent.setPackage("com.xiaomi.xmsf");
            intent.setClassName("com.xiaomi.xmsf", m130616a());
            intent.putExtra(AbstractC32160an.f124009F, this.f123828a.getPackageName());
            m130620a();
            return intent;
        }
        Intent intent2 = new Intent(this.f123828a, (Class<?>) XMPushService.class);
        intent2.putExtra(AbstractC32160an.f124009F, this.f123828a.getPackageName());
        m130626b();
        return intent2;
    }

    /* renamed from: a */
    private void m130620a() {
        this.f123828a.getPackageManager().setComponentEnabledSetting(new ComponentName(this.f123828a, (Class<?>) XMPushService.class), 2, 1);
    }

    /* renamed from: a */
    private synchronized void m130622a(Intent intent) {
        try {
            if (this.f123833b) {
                Message messageM130613a = m130613a(intent);
                if (this.f123830a.size() >= 50) {
                    this.f123830a.remove(0);
                }
                this.f123830a.add(messageM130613a);
                return;
            }
            if (this.f123832b == null) {
                this.f123828a.bindService(intent, new ServiceConnection() { // from class: com.xiaomi.push.service.ServiceClient.2
                    @Override // android.content.ServiceConnection
                    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                        synchronized (ServiceClient.this) {
                            ServiceClient.this.f123832b = new Messenger(iBinder);
                            ServiceClient.this.f123833b = false;
                            Iterator it = ServiceClient.this.f123830a.iterator();
                            while (it.hasNext()) {
                                try {
                                    ServiceClient.this.f123832b.send((Message) it.next());
                                } catch (RemoteException e11) {
                                    AbstractC31818b.m128231a(e11);
                                }
                            }
                            ServiceClient.this.f123830a.clear();
                        }
                    }

                    @Override // android.content.ServiceConnection
                    public void onServiceDisconnected(ComponentName componentName) {
                        ServiceClient.this.f123832b = null;
                        ServiceClient.this.f123833b = false;
                    }
                }, 1);
                this.f123833b = true;
                this.f123830a.clear();
                this.f123830a.add(m130613a(intent));
            } else {
                try {
                    this.f123832b.send(m130613a(intent));
                } catch (RemoteException unused) {
                    this.f123832b = null;
                    this.f123833b = false;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    private Message m130613a(Intent intent) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 17;
        messageObtain.obj = intent;
        return messageObtain;
    }
}
