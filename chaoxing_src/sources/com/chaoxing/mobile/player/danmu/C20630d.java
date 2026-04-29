package com.chaoxing.mobile.player.danmu;

import android.content.Context;
import com.chaoxing.android.log.C6335d;
import com.ndk.cxim.CXIMChatManager;
import com.ndk.cxim.CXIMClient;
import com.ndk.cxim.CXIMConfig;
import com.ndk.cxim.CXIMDefines;
import com.ndk.cxim.room.CXIMChatRoomManager;
import p753lz.InterfaceC37576b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.player.danmu.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20630d {

    /* renamed from: c */
    public static final String f75850c = "d";

    /* renamed from: d */
    public static C20630d f75851d;

    /* renamed from: a */
    public Context f75852a;

    /* renamed from: b */
    public InterfaceC37576b f75853b = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.d$a */
    public class a implements InterfaceC37576b {
        public a() {
        }

        @Override // p753lz.InterfaceC37576b
        /* renamed from: a */
        public void mo32980a(int state) {
        }

        @Override // p753lz.InterfaceC37576b
        /* renamed from: c */
        public void mo32982c(int state) {
        }

        @Override // p753lz.InterfaceC37576b
        /* renamed from: b */
        public void mo32981b() {
        }
    }

    /* renamed from: d */
    public static C20630d m81637d(Context context) {
        if (f75851d == null) {
            f75851d = new C20630d(context);
        }
        return f75851d;
    }

    /* renamed from: c */
    public String m81640c() {
        return this.f75852a.getFilesDir().getParent();
    }

    /* renamed from: e */
    public final void m81641e() {
        CXIMConfig cXIMConfig = new CXIMConfig();
        cXIMConfig.Device = CXIMDefines.CXDevice.CXDevice_android;
        String strM81640c = m81640c();
        cXIMConfig.fileDir = strM81640c;
        C6335d.m22919d().mo22907e(f75850c, "=======the chat db path is : " + strM81640c);
        CXIMClient.getInstance().delegate = this.f75853b;
        CXIMClient.getInstance().init(cXIMConfig);
    }

    public C20630d(Context context) {
        this.f75852a = context;
        m81641e();
    }

    /* renamed from: a */
    public CXIMChatManager m81638a() {
        return CXIMClient.getInstance().chatManager;
    }

    /* renamed from: b */
    public CXIMChatRoomManager m81639b() {
        return CXIMClient.getInstance().chatRoomManager;
    }

    /* renamed from: f */
    public boolean m81642f() {
        return CXIMClient.getInstance().isConnect();
    }

    /* renamed from: g */
    public void m81643g(String userId) {
        CXIMClient.getInstance().login(userId);
        CXIMClient.getInstance().setIsAutoLoginObj(true);
    }

    /* renamed from: h */
    public void m81644h() {
        CXIMClient.getInstance().logout();
    }
}
