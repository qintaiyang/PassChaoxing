package com.baidu.mapsdkplatform.comapi;

import android.content.Context;
import android.content.IntentFilter;
import android.util.Log;
import com.baidu.mapapi.JNIInitializer;
import com.baidu.mapapi.VersionInfo;
import com.baidu.mapapi.common.BaiduMapSDKException;
import com.baidu.mapsdkplatform.comapi.util.C5018c;
import com.baidu.mapsdkplatform.comapi.util.C5021f;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.mapsdkplatform.comapi.util.SysUpdateObservable;
import com.baidu.mapsdkplatform.comjni.tools.C5022a;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BMapManagerInternal implements PermissionCheck.InterfaceC5015d {

    /* renamed from: a */
    private static BMapManagerInternal f13833a;

    /* renamed from: b */
    private Context f13834b;

    /* renamed from: c */
    private NetworkListener f13835c;

    /* renamed from: d */
    private int f13836d;

    /* renamed from: e */
    private CopyOnWriteArrayList<MapAuthListener> f13837e = new CopyOnWriteArrayList<>();

    /* renamed from: a */
    public void m14785a(Context context) {
        this.f13834b = context;
    }

    /* renamed from: a */
    private void m14783a() {
        NetworkListener networkListener;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        Context context = this.f13834b;
        if (context == null || (networkListener = this.f13835c) == null) {
            return;
        }
        context.registerReceiver(networkListener, intentFilter);
    }

    /* renamed from: b */
    private void m14784b() {
        Context context;
        NetworkListener networkListener = this.f13835c;
        if (networkListener == null || (context = this.f13834b) == null) {
            return;
        }
        context.unregisterReceiver(networkListener);
    }

    public static BMapManagerInternal getInstance() {
        if (f13833a == null) {
            f13833a = new BMapManagerInternal();
        }
        return f13833a;
    }

    /* renamed from: c */
    public void m14787c() {
        int i11 = this.f13836d - 1;
        this.f13836d = i11;
        if (i11 == 0) {
            m14784b();
            Iterator<MapAuthListener> it = this.f13837e.iterator();
            while (it.hasNext()) {
                this.f13837e.remove(it.next());
            }
            C5021f.m15232u();
        }
    }

    /* renamed from: d */
    public Context m14788d() {
        if (this.f13834b == null) {
            this.f13834b = JNIInitializer.getCachedContext();
        }
        return this.f13834b;
    }

    /* renamed from: e */
    public void m14789e() {
        if (this.f13836d == 0) {
            if (this.f13834b == null) {
                Context cachedContext = JNIInitializer.getCachedContext();
                this.f13834b = cachedContext;
                if (cachedContext == null) {
                    Log.e("BDMapSDK", "BDMapSDKException: you have not supplyed the global app context info from SDKInitializer.initialize(Context) function.");
                    return;
                }
            }
            this.f13835c = new NetworkListener();
            m14783a();
            SysUpdateObservable.getInstance().updateNetworkInfo(this.f13834b);
        }
        this.f13836d++;
    }

    public boolean permcheck() {
        if (this.f13834b == null) {
            Context cachedContext = JNIInitializer.getCachedContext();
            this.f13834b = cachedContext;
            if (cachedContext == null) {
                Log.e("BDMapSDK", "BDMapSDKException: you have not supplyed the global app context info from SDKInitializer.initialize(Context) function.");
                return false;
            }
        }
        C5021f.m15216e(this.f13834b);
        if (Initializer.isAgreePrivacyMode()) {
            PermissionCheck.setPrivacyMode(true);
        } else {
            PermissionCheck.setPrivacyMode(false);
        }
        C5021f.m15209b(this.f13834b);
        C5018c.m15184a().m15186a(this.f13834b);
        C5021f.m15233v();
        PermissionCheck.init(this.f13834b);
        PermissionCheck.setPermissionCheckResultListener(this);
        PermissionCheck.permissionCheck();
        if (Initializer.isAgreePrivacyMode()) {
            return true;
        }
        throw new BaiduMapSDKException("not agree privacyMode, please invoke SDKInitializer.setAgreePrivacy(Context, boolean) function");
    }

    public void removeMapAuthListener(MapAuthListener mapAuthListener) {
        if (mapAuthListener != null) {
            this.f13837e.remove(mapAuthListener);
        }
    }

    public void setMapAuthListener(MapAuthListener mapAuthListener) {
        if (mapAuthListener != null) {
            this.f13837e.add(mapAuthListener);
        }
    }

    static {
        NativeLoader.getInstance().loadLibrary(VersionInfo.getKitName());
        C5022a.m15236a();
    }

    private BMapManagerInternal() {
    }

    @Override // com.baidu.mapsdkplatform.comapi.util.PermissionCheck.InterfaceC5015d
    /* renamed from: a */
    public void mo14786a(PermissionCheck.C5014c c5014c) {
        if (c5014c == null) {
            return;
        }
        if (c5014c.f14196a == 0) {
            C5021f.f14236F = c5014c.f14200e;
            Iterator<MapAuthListener> it = this.f13837e.iterator();
            while (it.hasNext()) {
                MapAuthListener next = it.next();
                if (next != null) {
                    next.setAuthParam(C5021f.f14236F);
                }
            }
            C5021f.m15204a(c5014c.f14197b, c5014c.f14198c);
        } else {
            Log.e("baidumapsdk", "Authentication Error\n" + c5014c.toString());
        }
        int i11 = c5014c.f14196a;
        if (i11 == PermissionCheck.f14194k || i11 == PermissionCheck.f14193j || i11 == PermissionCheck.f14195l) {
            return;
        }
        C5018c.m15184a().m15187b(c5014c.f14201f);
    }
}
