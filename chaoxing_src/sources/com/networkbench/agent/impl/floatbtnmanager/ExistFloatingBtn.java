package com.networkbench.agent.impl.floatbtnmanager;

import android.app.Activity;
import android.view.MotionEvent;
import anet.channel.util.ErrorConstant;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ExistFloatingBtn extends FloatingViewItem {
    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    /* renamed from: a */
    public void mo118074a() {
        m118088g();
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    /* renamed from: a */
    public void mo118075a(MotionEvent motionEvent, int i11, int i12) {
        throw new UnsupportedOperationException("OverviewFloatBtn not support this operation");
    }

    public ExistFloatingBtn(Activity activity, C29363k c29363k) {
        super(activity, c29363k);
        setOnClickListener(new ViewOnClickListenerC29344a(this));
        this.f110822k = C29357e.m118161a(activity) + File.separator + ConfigurationName.EXIT_PNG;
        this.f110824m = "退出";
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    public int getPosBeginX() {
        return super.getPosBeginX() + ErrorConstant.ERROR_NO_NETWORK;
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    public int getPosBeginY() {
        return super.getPosBeginY();
    }
}
