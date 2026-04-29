package com.networkbench.agent.impl.floatbtnmanager;

import android.app.Activity;
import android.view.MotionEvent;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ActionFloagintBtn extends FloatingViewItem {
    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    /* renamed from: a */
    public void mo118074a() {
        m118088g();
        m118073d();
    }

    /* renamed from: d */
    private void m118073d() {
        for (FloatingViewItem floatingViewItem : this.f110820i.m118183b()) {
            if (floatingViewItem instanceof ActionFloatingViewItem) {
                floatingViewItem.setVisible(0);
            }
        }
    }

    public ActionFloagintBtn(Activity activity, C29363k c29363k) {
        super(activity, c29363k);
        setOnClickListener(new ViewOnClickListenerC29344a(this));
        this.f110822k = C29357e.m118161a(activity) + File.separator + ConfigurationName.HAND_PNG;
        this.f110824m = "点选";
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    /* renamed from: a */
    public void mo118075a(MotionEvent motionEvent, int i11, int i12) {
        throw new UnsupportedOperationException("OverviewFloatBtn not support this operation");
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    public int getPosBeginX() {
        return super.getPosBeginX() - 150;
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    public int getPosBeginY() {
        return super.getPosBeginY() - 150;
    }
}
