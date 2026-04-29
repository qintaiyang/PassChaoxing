package com.taobao.agoo;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.utl.ALog;
import org.android.agoo.control.AgooFactory;
import org.android.agoo.control.NotifManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.agoo.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30269a implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Intent f115190a;

    /* renamed from: b */
    final /* synthetic */ BaseNotifyClick f115191b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30269a(BaseNotifyClick baseNotifyClick, Intent intent) {
        this.f115191b = baseNotifyClick;
        this.f115190a = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        Intent intent = null;
        try {
            Intent intent2 = this.f115190a;
            if (intent2 != null) {
                String msgByThirdPush = this.f115191b.parseMsgByThirdPush(intent2);
                if (TextUtils.isEmpty(msgByThirdPush) || TextUtils.isEmpty(this.f115191b.msgSource)) {
                    ALog.m122467e("BaseNotifyClick", "parseMsgFromNotifyListener null!!", "source", this.f115191b.msgSource);
                } else {
                    if (this.f115191b.notifyManager == null) {
                        this.f115191b.notifyManager = new NotifManager();
                    }
                    if (this.f115191b.agooFactory == null) {
                        this.f115191b.agooFactory = new AgooFactory();
                        this.f115191b.agooFactory.init(this.f115191b.context, this.f115191b.notifyManager, null);
                    }
                    Bundle bundleMsgReceiverPreHandler = this.f115191b.agooFactory.msgReceiverPreHandler(msgByThirdPush.getBytes("UTF-8"), this.f115191b.msgSource, null, false);
                    String string = bundleMsgReceiverPreHandler.getString("body");
                    ALog.m122468i("BaseNotifyClick", "begin parse EncryptedMsg", new Object[0]);
                    String encryptedMsg = AgooFactory.parseEncryptedMsg(string);
                    int i11 = bundleMsgReceiverPreHandler.getInt("channel", -1);
                    if (TextUtils.isEmpty(encryptedMsg)) {
                        ALog.m122467e("BaseNotifyClick", "parse EncryptedMsg fail, empty", new Object[0]);
                    } else {
                        bundleMsgReceiverPreHandler.putString("body", encryptedMsg);
                        bundleMsgReceiverPreHandler.putInt("channel", i11);
                    }
                    Intent intent3 = new Intent();
                    try {
                        intent3.putExtras(bundleMsgReceiverPreHandler);
                        this.f115191b.agooFactory.saveMsg(msgByThirdPush.getBytes("UTF-8"), "2");
                        this.f115191b.reportClickNotifyMsg(intent3);
                        intent = intent3;
                    } catch (Throwable th2) {
                        intent = intent3;
                        th = th2;
                        try {
                            ALog.m122466e("BaseNotifyClick", "buildMessage", th, new Object[0]);
                            try {
                                this.f115191b.onMessage(intent);
                            } catch (Throwable th3) {
                                ALog.m122466e("BaseNotifyClick", "onMessage", th3, new Object[0]);
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        } catch (Throwable th4) {
                            try {
                                this.f115191b.onMessage(intent);
                            } catch (Throwable th5) {
                                ALog.m122466e("BaseNotifyClick", "onMessage", th5, new Object[0]);
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th4;
                        }
                    }
                }
            }
            try {
                this.f115191b.onMessage(intent);
            } catch (Throwable th6) {
                ALog.m122466e("BaseNotifyClick", "onMessage", th6, new Object[0]);
            }
        } catch (Throwable th7) {
            th = th7;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
