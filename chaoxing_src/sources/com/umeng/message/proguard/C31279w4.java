package com.umeng.message.proguard;

import android.content.Intent;
import com.taobao.accs.base.AccsConnectStateListener;
import com.taobao.accs.base.TaoBaseService;
import com.umeng.message.UmengMessageService;
import com.umeng.message.api.UPushConnectStateListener;
import com.umeng.message.common.UPLog;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.w4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31279w4 implements AccsConnectStateListener {

    /* renamed from: a */
    public final /* synthetic */ AtomicBoolean f120316a;

    /* renamed from: b */
    public final /* synthetic */ RunnableC31280w5 f120317b;

    public C31279w4(RunnableC31280w5 runnableC31280w5, AtomicBoolean atomicBoolean) {
        this.f120317b = runnableC31280w5;
        this.f120316a = atomicBoolean;
    }

    @Override // com.taobao.accs.base.AccsConnectStateListener
    public final void onConnected(TaoBaseService.ConnectInfo connectInfo) {
        UPLog.m126627i("Mgr", "onConnected");
        C31284w9 c31284w9 = this.f120317b.f120321d;
        c31284w9.f120341q = true;
        c31284w9.f120340p = System.currentTimeMillis();
        if (this.f120316a.get()) {
            return;
        }
        this.f120316a.set(true);
        try {
            UPushConnectStateListener uPushConnectStateListener = this.f120317b.f120321d.f120336l;
            if (uPushConnectStateListener != null) {
                uPushConnectStateListener.onConnectStateChanged(true);
            }
        } catch (Throwable th2) {
            UPLog.m126625e("Mgr", th2);
        }
        try {
            Class clsM126917a = AbstractC31317z9.m126917a(this.f120317b.f120318a);
            if (UmengMessageService.class.isAssignableFrom(clsM126917a)) {
                Intent intent = new Intent("com.umeng.message.action");
                intent.putExtra("um_command", "connect");
                intent.putExtra("connect", true);
                AbstractServiceC31016ao.enqueueWork(this.f120317b.f120318a, clsM126917a, intent);
            }
        } catch (Throwable th3) {
            UPLog.m126625e("Mgr", th3);
        }
    }

    @Override // com.taobao.accs.base.AccsConnectStateListener
    public final void onDisconnected(TaoBaseService.ConnectInfo connectInfo) {
        UPLog.m126627i("Mgr", "onDisconnected");
        C31284w9 c31284w9 = this.f120317b.f120321d;
        c31284w9.f120341q = false;
        c31284w9.f120340p = System.currentTimeMillis();
        if (this.f120316a.get()) {
            this.f120316a.set(false);
            try {
                UPushConnectStateListener uPushConnectStateListener = this.f120317b.f120321d.f120336l;
                if (uPushConnectStateListener != null) {
                    uPushConnectStateListener.onConnectStateChanged(false);
                }
            } catch (Throwable th2) {
                UPLog.m126625e("Mgr", th2);
            }
            try {
                Class clsM126917a = AbstractC31317z9.m126917a(this.f120317b.f120318a);
                if (UmengMessageService.class.isAssignableFrom(clsM126917a)) {
                    Intent intent = new Intent("com.umeng.message.action");
                    intent.putExtra("um_command", "connect");
                    intent.putExtra("connect", false);
                    AbstractServiceC31016ao.enqueueWork(this.f120317b.f120318a, clsM126917a, intent);
                }
            } catch (Throwable th3) {
                UPLog.m126625e("Mgr", th3);
            }
        }
    }
}
