package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.account.LoginParams;
import com.chaoxing.mobile.chat.bean.DeviceDetectResponse;
import com.chaoxing.mobile.chat.bean.DeviceInfo;
import com.chaoxing.mobile.chat.bean.LoginReportResponse;
import com.chaoxing.mobile.login.util.C16861a;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.util.C22799v0;
import com.chaoxing.study.account.AccountManager;
import com.hyphenate.util.DeviceUuidFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import ke.C35304b;
import p678j9.C35095f;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.g2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8719g2 {

    /* renamed from: j */
    public static final String f28828j = "DeviceDetectManager";

    /* renamed from: k */
    public static C8719g2 f28829k = null;

    /* renamed from: l */
    public static final String f28830l = "ChaoXingStudy";

    /* renamed from: m */
    public static final long f28831m = 5;

    /* renamed from: n */
    public static final TimeUnit f28832n = TimeUnit.MINUTES;

    /* renamed from: b */
    public ScheduledExecutorService f28834b;

    /* renamed from: h */
    public long f28840h;

    /* renamed from: c */
    public boolean f28835c = false;

    /* renamed from: d */
    public boolean f28836d = false;

    /* renamed from: e */
    public String f28837e = "";

    /* renamed from: i */
    public final MutableLiveData<List<DeviceInfo>> f28841i = new MutableLiveData<>();

    /* renamed from: a */
    public final InterfaceC41629a f28833a = (InterfaceC41629a) C35095f.m139223e(InterfaceC41629a.f151110g).m140462o(InterfaceC41629a.class);

    /* renamed from: f */
    public final String f28838f = C6759c.m24571b(C8207R.string.app_name_study);

    /* renamed from: g */
    public final String f28839g = m33402g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g2$a */
    public class a implements InterfaceC39534f<DeviceDetectResponse> {
        public a() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<DeviceDetectResponse> call, C39533e0<DeviceDetectResponse> response) {
            C8719g2.this.f28836d = false;
            try {
                if (!response.m160417g() || response.m160413a() == null) {
                    C6335d.m22919d().m23008u().mo22911w(C8719g2.f28828j, "HTTP错误: " + response.m160414b() + " " + response.m160418h());
                    C8719g2.this.f28841i.postValue(null);
                    return;
                }
                DeviceDetectResponse deviceDetectResponseM160413a = response.m160413a();
                List<DeviceInfo> list = deviceDetectResponseM160413a.data;
                if (list != null) {
                    C6335d.m22919d().m23008u().mo22909i(C8719g2.f28828j, "设备信息获取成功，设备数量: " + list.size());
                    C8719g2.this.f28841i.postValue(list);
                    return;
                }
                String str = deviceDetectResponseM160413a.message;
                C6335d.m22919d().m23008u().mo22911w(C8719g2.f28828j, "设备信息API返回错误: " + str);
                C8719g2.this.f28841i.postValue(null);
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(C8719g2.f28828j, "解析设备信息响应失败", e11);
                C8719g2.this.f28841i.postValue(null);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<DeviceDetectResponse> call, Throwable t11) {
            C6335d.m22919d().m23008u().mo22908e(C8719g2.f28828j, "获取设备信息网络请求失败", t11);
            C8719g2.this.f28841i.postValue(null);
            C8719g2.this.f28836d = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g2$b */
    public class b implements InterfaceC39534f<LoginReportResponse> {
        public b() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<LoginReportResponse> call, C39533e0<LoginReportResponse> response) {
            DeviceInfo deviceInfo;
            try {
                if (!response.m160417g() || response.m160413a() == null) {
                    C6335d.m22919d().m23008u().mo22911w(C8719g2.f28828j, "登录信息上报失败，HTTP状态: " + response.m160414b());
                    return;
                }
                LoginReportResponse loginReportResponseM160413a = response.m160413a();
                if (!loginReportResponseM160413a.isSuccess() || (deviceInfo = loginReportResponseM160413a.data) == null) {
                    C6335d.m22919d().m23008u().mo22911w(C8719g2.f28828j, "登录信息上报失败: " + loginReportResponseM160413a.message + " code=" + loginReportResponseM160413a.code + " status=" + loginReportResponseM160413a.status);
                    return;
                }
                C8719g2.this.f28840h = deviceInfo.loginTime;
                C6335d.m22919d().m23008u().mo22909i(C8719g2.f28828j, "登录信息上报成功，设备ID: " + deviceInfo.deviceId + ", 登录时间: " + deviceInfo.loginTime);
                C8719g2.this.m33420x();
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(C8719g2.f28828j, "处理登录信息上报响应失败", e11);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<LoginReportResponse> call, Throwable t11) {
            C6335d.m22919d().m23008u().mo22908e(C8719g2.f28828j, "登录信息上报网络请求失败", t11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g2$c */
    public class c implements InterfaceC39534f<String> {
        public c() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            try {
                if (!response.m160417g() || response.m160413a() == null) {
                    C6335d.m22919d().m23008u().mo22911w(C8719g2.f28828j, "下线信息上报失败，HTTP状态: " + response.m160414b());
                    return;
                }
                String strM160413a = response.m160413a();
                C6335d.m22919d().m23008u().mo22909i(C8719g2.f28828j, "下线信息上报成功，响应: " + strM160413a);
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(C8719g2.f28828j, "处理下线信息上报响应失败", e11);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
            C6335d.m22919d().m23008u().mo22908e(C8719g2.f28828j, "下线信息上报网络请求失败", t11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g2$d */
    public class d implements InterfaceC39534f<LoginReportResponse> {
        public d() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<LoginReportResponse> call, C39533e0<LoginReportResponse> response) {
            try {
                if (!response.m160417g() || response.m160413a() == null) {
                    C6335d.m22919d().m23008u().mo22911w(C8719g2.f28828j, "心跳上报失败，HTTP状态: " + response.m160414b());
                    return;
                }
                LoginReportResponse loginReportResponseM160413a = response.m160413a();
                int i11 = loginReportResponseM160413a.code;
                String str = loginReportResponseM160413a.message;
                C6335d.m22919d().m23008u().mo22909i(C8719g2.f28828j, "心跳上报成功，响应: " + i11 + " message=" + str);
                if (i11 == 200) {
                    C6335d.m22919d().m23008u().mo22905d(C8719g2.f28828j, "心跳正常，返回当前设备信息");
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(C8719g2.f28828j, "处理心跳上报响应失败", e11);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<LoginReportResponse> call, Throwable t11) {
            C6335d.m22919d().m23008u().mo22908e(C8719g2.f28828j, "心跳上报网络请求失败", t11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g2$e */
    public class e implements InterfaceC39534f<String> {
        public e() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            try {
                if (!response.m160417g() || response.m160413a() == null) {
                    C6335d.m22919d().m23008u().mo22911w(C8719g2.f28828j, "踢设备下线失败，HTTP状态: " + response.m160414b());
                    return;
                }
                String strM160413a = response.m160413a();
                C6335d.m22919d().m23008u().mo22909i(C8719g2.f28828j, "踢设备下线成功，响应: " + strM160413a);
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(C8719g2.f28828j, "处理踢设备下线响应失败", e11);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
            C6335d.m22919d().m23008u().mo22908e(C8719g2.f28828j, "踢设备下线网络请求失败", t11);
        }
    }

    /* renamed from: f */
    public static C8719g2 m33401f() {
        if (f28829k == null) {
            synchronized (C8719g2.class) {
                try {
                    if (f28829k == null) {
                        f28829k = new C8719g2();
                    }
                } finally {
                }
            }
        }
        return f28829k;
    }

    /* renamed from: g */
    public static String m33402g() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        if (str2.toLowerCase().startsWith(str.toLowerCase())) {
            return str2;
        }
        return str + " " + str2;
    }

    /* renamed from: i */
    public static String m33403i() {
        return Build.MANUFACTURER;
    }

    /* renamed from: j */
    public static String m33404j(List<DeviceInfo> deviceList) {
        if (deviceList == null || deviceList.isEmpty()) {
            return "";
        }
        ArrayList arrayList = new ArrayList(m33405k(deviceList).values());
        if (arrayList.isEmpty()) {
            return "";
        }
        if (arrayList.size() == 1) {
            DeviceInfo deviceInfo = (DeviceInfo) arrayList.get(0);
            return "已登录" + m33406m(deviceInfo.f28157os) + deviceInfo.appName;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            String str = ((DeviceInfo) arrayList.get(i11)).appName;
            if (sb2.length() > 0) {
                sb2.append("、");
            }
            if (str == null) {
                str = "";
            }
            sb2.append(str);
        }
        return "已在其他设备上登录" + ((Object) sb2);
    }

    /* renamed from: k */
    public static Map<String, DeviceInfo> m33405k(List<DeviceInfo> deviceList) {
        HashMap map = new HashMap();
        if (deviceList != null && !deviceList.isEmpty()) {
            for (DeviceInfo deviceInfo : deviceList) {
                String str = deviceInfo.product;
                if (str != null && !map.containsKey(str) && !TextUtils.equals(str, f28830l)) {
                    map.put(str, deviceInfo);
                }
            }
        }
        return map;
    }

    /* renamed from: m */
    public static String m33406m(String os2) {
        if (os2 == null) {
            return "";
        }
        String lowerCase = os2.toLowerCase();
        lowerCase.getClass();
        switch (lowerCase) {
            case "android":
                return "Android";
            case "ios":
                return "iOS";
            case "mac":
            case "macos":
                return "Mac";
            case "linux":
                return "Linux";
            case "windows":
                return "Windows";
            default:
                return os2;
        }
    }

    /* renamed from: q */
    public static void m33407q(Context context) {
        if (context == null) {
            context = C6759c.m24570a();
        }
        C6335d.m22919d().mo22935D("openDeviceList...");
        C22799v0.m91521c(context, context.getString(C8207R.string.pcenter_message_pc_status), "https://detect.chaoxing.com/api/detect/device_list", 0);
    }

    /* renamed from: e */
    public void m33408e() {
        this.f28841i.postValue(null);
        this.f28836d = false;
        this.f28837e = "";
        this.f28840h = 0L;
        m33421y();
    }

    /* renamed from: h */
    public MutableLiveData<List<DeviceInfo>> m33409h() {
        return this.f28841i;
    }

    /* renamed from: l */
    public final String m33410l() {
        if (TextUtils.isEmpty(this.f28837e)) {
            DeviceUuidFactory deviceUuidFactory = new DeviceUuidFactory(C6759c.m24570a());
            if (deviceUuidFactory.getDeviceUuid() != null) {
                this.f28837e = deviceUuidFactory.getDeviceUuid().toString();
            }
        }
        return this.f28837e;
    }

    /* renamed from: n */
    public boolean m33411n() {
        return this.f28835c;
    }

    /* renamed from: o */
    public void m33412o(String product, String deviceId) {
        try {
            if (!TextUtils.isEmpty(product) && !TextUtils.isEmpty(deviceId)) {
                C6335d.m22919d().m23008u().mo22905d(f28828j, "开始踢设备下线: product=" + product + ", deviceId=" + deviceId);
                this.f28833a.m168548K(product, deviceId).mo160392i(new e());
                return;
            }
            C6335d.m22919d().m23008u().mo22911w(f28828j, "踢设备下线参数不完整: product=" + product + ", deviceId=" + deviceId);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f28828j, "踢设备下线异常", e11);
        }
    }

    /* renamed from: r */
    public void m33414r() {
        m33415s("");
    }

    /* renamed from: s */
    public void m33415s(String product) {
        if (this.f28836d) {
            C6335d.m22919d().m23008u().mo22911w(f28828j, "正在刷新设备信息，请稍后再试");
            return;
        }
        this.f28836d = true;
        C6335d.m22919d().m23008u().mo22905d(f28828j, "开始获取设备信息: product=" + product);
        this.f28833a.m168589q(product).mo160392i(new a());
    }

    /* renamed from: t */
    public void m33416t(boolean refresh) {
        if (refresh) {
            m33414r();
        } else if (m33405k(this.f28841i.getValue()).isEmpty()) {
            m33414r();
        }
    }

    /* renamed from: u */
    public void m33417u(String huanxinId) {
        try {
            if (TextUtils.isEmpty(huanxinId)) {
                C6335d.m22919d().m23008u().mo22911w(f28828j, "心跳上报参数不完整: huanxinId=" + huanxinId);
                return;
            }
            C6335d.m22919d().m23008u().mo22905d(f28828j, "开始心跳上报: product=ChaoXingStudy, appName=" + this.f28838f + ", deviceName=" + this.f28839g + ", huanxinId=" + huanxinId);
            this.f28833a.m168577g0(f28830l, this.f28838f, this.f28839g, huanxinId, this.f28840h).mo160392i(new d());
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f28828j, "心跳上报异常", e11);
        }
    }

    /* renamed from: x */
    public void m33420x() {
        if (this.f28835c) {
            C6335d.m22919d().m23008u().mo22911w(f28828j, "心跳任务已在运行中");
            return;
        }
        if (TextUtils.isEmpty(m33410l())) {
            C6335d.m22919d().m23008u().mo22911w(f28828j, "设备信息为空，无法启动心跳任务");
            return;
        }
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.f28834b = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        Runnable runnable = new Runnable() { // from class: com.chaoxing.mobile.chat.manager.f2
            @Override // java.lang.Runnable
            public final void run() {
                C8719g2.m33397a(this.f28729a);
            }
        };
        TimeUnit timeUnit = f28832n;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleWithFixedDelay(runnable, 5L, 5L, timeUnit);
        this.f28835c = true;
        C6335d.m22919d().m23008u().mo22909i(f28828j, "心跳任务已启动，5分钟后开始执行，然后每5 " + timeUnit + "执行一次");
    }

    /* renamed from: y */
    public void m33421y() {
        ScheduledExecutorService scheduledExecutorService = this.f28834b;
        if (scheduledExecutorService != null && !scheduledExecutorService.isShutdown()) {
            this.f28834b.shutdown();
            try {
                if (!this.f28834b.awaitTermination(1L, TimeUnit.SECONDS)) {
                    this.f28834b.shutdownNow();
                }
            } catch (InterruptedException unused) {
                this.f28834b.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }
        this.f28835c = false;
        C6335d.m22919d().m23008u().mo22909i(f28828j, "心跳任务已停止");
    }

    /* renamed from: a */
    public static /* synthetic */ void m33397a(C8719g2 c8719g2) {
        c8719g2.getClass();
        try {
            String strM33410l = c8719g2.m33410l();
            if (TextUtils.isEmpty(strM33410l)) {
                C6335d.m22919d().m23008u().mo22911w(f28828j, "设备信息为空，停止心跳任务");
                c8719g2.m33421y();
            } else {
                c8719g2.m33417u(strM33410l);
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f28828j, "心跳任务执行异常", e11);
        }
    }

    /* renamed from: p */
    public final void m33413p(int code, String message) {
        Context contextM24570a = C6759c.m24570a();
        Intent intentM140469b = C35304b.m140469b(contextM24570a, LoginParams.create(LoginParams.Params2.create(message)));
        Intent intent = new Intent(contextM24570a, (Class<?>) MainTabActivity.class);
        intent.addFlags(32768);
        AccountManager.m97946E().m97966D(new Intent[]{intent, intentM140469b});
        C16861a.m65272a(contextM24570a);
    }

    /* renamed from: v */
    public void m33418v() {
        String strM33410l = m33410l();
        if (TextUtils.isEmpty(strM33410l)) {
            C6335d.m22919d().m23008u().mo22911w(f28828j, "上报登录信息参数不完整: huanxinId=" + strM33410l);
            return;
        }
        C6335d.m22919d().m23008u().mo22905d(f28828j, "开始上报登录信息: product=ChaoXingStudy, appName=" + this.f28838f + ", deviceName=" + this.f28839g + ", huanxinId=" + strM33410l);
        this.f28833a.m168554Q(f28830l, this.f28838f, this.f28839g, strM33410l).mo160392i(new b());
    }

    /* renamed from: w */
    public void m33419w() {
        String strM33410l = m33410l();
        if (TextUtils.isEmpty(strM33410l)) {
            C6335d.m22919d().m23008u().mo22911w(f28828j, "上报下线信息失败，设备信息为空");
            return;
        }
        C6335d.m22919d().m23008u().mo22905d(f28828j, "开始上报下线信息: huanxinId=" + strM33410l);
        this.f28833a.m168569c0(f28830l, strM33410l, this.f28840h).mo160392i(new c());
    }
}
