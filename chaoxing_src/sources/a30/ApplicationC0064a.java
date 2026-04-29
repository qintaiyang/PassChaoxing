package a30;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Point;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.StrictMode;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import androidx.multidex.MultiDex;
import com.alibaba.android.arouter.utils.C3734b;
import com.toofifi.mobile.component.net.UdpService;
import com.toofifi.mobile.p456ui.activity.MainActivityNew;
import com.toofifi.mobile.smallball.FeituBoxMasterControlService;
import com.toofifi.mobile.utils.C30685a;
import com.toofifi.mobile.utils.C30686b;
import java.util.Arrays;
import u20.C40427g;
import u20.C40428h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a30.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class ApplicationC0064a extends Application {

    /* renamed from: e */
    public static ApplicationC0064a f214e = null;

    /* renamed from: f */
    public static boolean f215f = true;

    /* renamed from: a */
    public UdpService f216a;

    /* renamed from: b */
    public FeituBoxMasterControlService f217b;

    /* renamed from: c */
    public MainActivityNew f218c;

    /* renamed from: d */
    public Context f219d;

    /* renamed from: f */
    public void m253f() {
        int iMin;
        int i11;
        int[] iArr = new int[3];
        Display defaultDisplay = ((WindowManager) getApplicationContext().getSystemService("window")).getDefaultDisplay();
        defaultDisplay.getMetrics(new DisplayMetrics());
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        int i12 = point.x;
        int i13 = point.y;
        int i14 = C40428h.f147563J;
        int i15 = C40428h.f147564K;
        boolean z11 = C40428h.f147562I == 1;
        if (z11) {
            iMin = i12 > i13 ? Math.min(i14, i15) : Math.max(i14, i15);
        } else {
            i15 = 1080;
            i14 = 1920;
            if (i12 > i13) {
                iMin = i12 > 1920 ? (i13 * 1920) / i12 : i13;
            } else {
                iMin = 1152;
                if (i13 <= 1152) {
                    iMin = 1080;
                }
            }
        }
        int i16 = (((i12 * iMin) / i13) + 15) & (-16);
        iArr[0] = Math.max(i16, iMin);
        iArr[1] = Math.min(i16, iMin);
        iArr[2] = 1;
        if (Math.max(i16, iMin) > Math.max(i14, i15)) {
            iArr[0] = Math.max(i14, i15);
            iArr[1] = Math.max(i14, i15) / (Math.max(i16, iMin) / Math.min(i16, iMin));
        } else if (Math.min(i16, iMin) > Math.min(i14, i15)) {
            iArr[0] = (Math.min(i14, i15) * Math.max(i16, iMin)) / Math.min(i16, iMin);
            iArr[1] = Math.min(i14, i15);
        }
        int i17 = iArr[0];
        iArr[0] = i17 - (i17 % 16);
        int i18 = iArr[1];
        iArr[1] = i18 - (i18 % 2);
        Log.i("print_wh", "isReceiverAppointWH=" + z11 + ", x=" + i12 + ", y=" + i13 + ", x2=" + i14 + ", y2=" + i15 + ", w=" + i16 + ", h=" + iMin + ", m_whd=" + Arrays.toString(iArr));
        Log.e("tag_portrait", "setResolutionSet_v2() before call isScreenOriatationPortrait()");
        boolean zM251i = m251i();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("setResolutionSet_v2() after call isScreenOriatationPortrait() is_portrait=");
        sb2.append(zM251i);
        Log.e("tag_portrait", sb2.toString());
        if (zM251i) {
            C40428h.f147592g = iArr[1];
            i11 = iArr[0];
        } else {
            C40428h.f147592g = iArr[0];
            i11 = iArr[1];
        }
        C40428h.f147594h = i11;
        C40428h.f147590f = iArr[2];
        Log.e("tag_portrait", "setResolutionSet_v2() RECORD_WIDTH=" + C40428h.f147592g + ",RECORD_HEIGHT=" + C40428h.f147594h + ",isShuPing=" + zM251i + ",DEVICE_DPI_v2=" + C40428h.f147590f);
    }

    /* renamed from: a */
    public static int m246a() {
        byte b11 = C40428h.f147560G;
        byte b12 = C40428h.f147561H;
        if (b11 != b12) {
            i = b12 != 0 ? ((b12 < 3 || C40428h.f147560G >= 3) && (C40428h.f147561H >= 3 || C40428h.f147560G < 3)) ? 2 : 1 : 0;
            Log.i("screen_count", "isScreenCountChaged() isChaged=" + i + ", pre_receiverScreenCount=" + ((int) C40428h.f147561H) + ", cur_receiverScreenCount=" + ((int) C40428h.f147560G));
            C40428h.f147561H = C40428h.f147560G;
        }
        return i;
    }

    /* renamed from: b */
    public static ApplicationC0064a m247b() {
        if (f214e == null) {
            f214e = new ApplicationC0064a();
        }
        return f214e;
    }

    /* renamed from: e */
    public static boolean m249e() {
        if (C40428h.f147563J == C40428h.f147565L && C40428h.f147564K == C40428h.f147566M) {
            return false;
        }
        C40428h.f147565L = C40428h.f147563J;
        C40428h.f147566M = C40428h.f147564K;
        return true;
    }

    /* renamed from: d */
    public void m252d(Context context) {
        Log.e("ClientApplication", "init() context=" + context);
        this.f219d = context;
        C30685a.m124441k("ClientApplication", "FLAVOR=TffMobileSdk\nBUILD_TYPE=release\nVERSION_CODE=40\nVERSION_NAME=2.7.0.13\nAPP_SVN_INFO=\nAPP_SVN_REVISION=0\nAPP_BUILD_TIME=20230602-15:34:52\ncompatible_id=7\nplugin_is_type=1\nencoder_type=1\n");
        Display defaultDisplay = ((WindowManager) m247b().getApplicationContext().getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        int[] iArr = {Math.max(point.x, point.y), Math.min(point.x, point.y), displayMetrics.densityDpi};
        C40428h.f147596i = point.x;
        C40428h.f147598j = point.y;
        C40428h.f147586d = 40;
        C40428h.f147584c = "2.7.0.13";
        C40428h.f147580a = Build.BRAND + " " + Build.MODEL;
        C40428h.f147582b = Build.VERSION.RELEASE;
        C40428h.f147592g = iArr[0];
        C40428h.f147594h = iArr[1];
        C40428h.f147590f = iArr[2];
        C30685a.m124438h("ClientApplication", "getDeviceInfo() info:DEVICE_DPI_v2=" + C40428h.f147590f + "APP_VERSION_CODE=" + C40428h.f147586d + ",APP_VERSION_NAME=" + C40428h.f147584c + "\nDEVICE_NAME=" + C40428h.f147580a + ",DEVICE_OS_VERSION=" + C40428h.f147582b + "\nRECORD_WIDTH=" + C40428h.f147592g + ",RECORD_HEIGHT=" + C40428h.f147594h + "\n");
        C40428h.f147588e = (m247b().getApplicationContext().getResources().getConfiguration().screenLayout & 15) >= 3;
        int iM124453b = C30686b.m124453b("spkey_hd_switch");
        int iM124453b2 = C30686b.m124453b("spkey_screenon_switch");
        int iIntValue = ((Integer) C30686b.m124455d("spkey_support_acrossip_play", 0)).intValue();
        if (iM124453b == 0) {
            C30686b.m124459h("spkey_hd_switch", 1);
        }
        if (iM124453b2 == 0) {
            C30686b.m124459h("spkey_screenon_switch", 2);
        }
        C40427g.m164312i(iIntValue);
        StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();
        StrictMode.setVmPolicy(builder.build());
        builder.detectFileUriExposure();
        int ipAddress = ((WifiManager) getApplicationContext().getSystemService("wifi")).getConnectionInfo().getIpAddress();
        String str = (ipAddress & 255) + C3734b.f7400h + ((ipAddress >> 8) & 255) + C3734b.f7400h + ((ipAddress >> 16) & 255) + C3734b.f7400h + ((ipAddress >> 24) & 255);
        C40428h.f147601m = "UNKNOWN";
        if (str == null) {
            str = "UNKNOWN";
        }
        C40428h.f147599k = str;
        C40428h.f147600l = Integer.parseInt(C40428h.f147599k.substring(str.lastIndexOf(C3734b.f7400h) + 1));
        Log.e("ClientApplication", "TffMobileSdk init() finished： plugin_is_type=1,wifi_ssid=UNKNOWN,GlobalData.CURRENT_WIFI_SSID=" + C40428h.f147601m + ",GlobalData.LOCAL_IP=" + C40428h.f147599k + ",GlobalData.LOCAL_IP_SUFFIX=" + C40428h.f147600l);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        return this.f219d;
    }

    /* renamed from: c */
    public static void m248c() {
        System.gc();
        System.runFinalization();
    }

    /* renamed from: g */
    public static boolean m250g() {
        StringBuilder sb2;
        String str;
        boolean zM251i = m251i();
        int i11 = C40428h.f147592g;
        int i12 = C40428h.f147594h;
        if (zM251i) {
            if (i11 > i12) {
                sb2 = new StringBuilder();
                str = "isScreenOriatationChaged_v2() 1,RECORD_WIDTH=";
            } else {
                return false;
            }
        } else if (i11 < i12) {
            sb2 = new StringBuilder();
            str = "isScreenOriatationChaged_v2() 2,RECORD_WIDTH=";
        } else {
            return false;
        }
        sb2.append(str);
        sb2.append(C40428h.f147592g);
        sb2.append(",RECORD_HEIGHT=");
        sb2.append(C40428h.f147594h);
        sb2.append(",isShuPing=");
        sb2.append(zM251i);
        sb2.append(",isChaged=");
        sb2.append(true);
        Log.e("tag_portrait", sb2.toString());
        return true;
    }

    /* renamed from: i */
    public static boolean m251i() {
        if (m247b().getApplicationContext().getResources().getConfiguration().orientation == 1) {
            return true;
        }
        return false;
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        MultiDex.install(context);
        Log.e("ClientApplication", "attachBaseContext()");
    }

    /* renamed from: h */
    public void m254h() {
        getApplicationContext().stopService(new Intent(getApplicationContext(), (Class<?>) UdpService.class));
        getApplicationContext().stopService(new Intent(getApplicationContext(), (Class<?>) FeituBoxMasterControlService.class));
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Display defaultDisplay = ((WindowManager) m247b().getApplicationContext().getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        C40428h.f147596i = point.x;
        C40428h.f147598j = point.y;
        Log.e("ClientApplication", "onConfigurationChanged()  REALSIZE_WIDTH=" + point.x + ", REALSIZE_HEIGHT=" + point.y);
        FeituBoxMasterControlService feituBoxMasterControlService = this.f217b;
        if (feituBoxMasterControlService != null) {
            feituBoxMasterControlService.m124179C();
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        f214e = this;
        m252d(this);
    }
}
