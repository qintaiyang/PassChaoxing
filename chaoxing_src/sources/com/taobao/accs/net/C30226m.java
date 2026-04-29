package com.taobao.accs.net;

import android.content.Intent;
import anet.channel.ISessionListener;
import com.taobao.accs.base.AccsConnectStateListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.net.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C30226m implements ISessionListener {

    /* renamed from: a */
    final /* synthetic */ C30224k f114993a;

    public C30226m(C30224k c30224k) {
        this.f114993a = c30224k;
    }

    @Override // anet.channel.ISessionListener
    public void onConnectionChanged(Intent intent) {
        if (intent != null) {
            boolean booleanExtra = intent.getBooleanExtra(Constants.KEY_CONNECT_AVAILABLE, false);
            String stringExtra = intent.getStringExtra("host");
            ALog.m122467e(this.f114993a.mo122385d(), "onConnectionChanged", "currentHost", "https://" + this.f114993a.f114950i.getInappHost(), "changeHost", stringExtra, "state", Boolean.valueOf(booleanExtra));
            if (("https://" + this.f114993a.f114950i.getInappHost()).equals(stringExtra)) {
                AbstractC30220g.m122397a(GlobalClientInfo.getContext()).m122399a();
                int intExtra = intent.getIntExtra(Constants.KEY_ERROR_CODE, -1);
                String stringExtra2 = intent.getStringExtra(Constants.KEY_ERROR_DETAIL);
                boolean booleanExtra2 = intent.getBooleanExtra(Constants.KEY_TYPE_INAPP, false);
                boolean booleanExtra3 = intent.getBooleanExtra(Constants.KEY_CENTER_HOST, false);
                TaoBaseService.ConnectInfo connectInfo = booleanExtra ? new TaoBaseService.ConnectInfo(stringExtra, booleanExtra2, booleanExtra3) : new TaoBaseService.ConnectInfo(stringExtra, booleanExtra2, booleanExtra3, intExtra, stringExtra2);
                connectInfo.connected = booleanExtra;
                Iterator<AccsConnectStateListener> it = this.f114993a.m122395n().iterator();
                while (it.hasNext()) {
                    this.f114993a.f114983r.post(new RunnableC30227n(this, connectInfo, it.next()));
                }
            }
        }
    }
}
