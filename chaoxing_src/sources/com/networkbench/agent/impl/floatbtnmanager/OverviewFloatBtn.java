package com.networkbench.agent.impl.floatbtnmanager;

import android.app.Activity;
import android.view.MotionEvent;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class OverviewFloatBtn extends FloatingViewItem {

    /* renamed from: a */
    private static final float f110825a = 66.0f;

    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    /* renamed from: a */
    public boolean mo118080a(FloatingViewItem floatingViewItem) {
        return (floatingViewItem instanceof OverviewFloatBtn) || (floatingViewItem instanceof ActionFloatingViewItem);
    }

    /* renamed from: d */
    private void m118094d() {
        for (FloatingViewItem floatingViewItem : this.f110820i.m118183b()) {
            if (!mo118080a(floatingViewItem)) {
                floatingViewItem.m118093l();
            }
        }
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    /* renamed from: a */
    public void mo118074a() {
        m118087f();
        if (this.f110823l) {
            mo118081b();
            this.f110822k = C29357e.m118161a(this.f110816e) + File.separator + ConfigurationName.WINDOW_CLICK_PNG;
            setViewImage();
            return;
        }
        m118088g();
        this.f110822k = C29357e.m118161a(this.f110816e) + File.separator + ConfigurationName.WINDOW_PNG;
        setViewImage();
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    public float getBtnRadius() {
        return f110825a;
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    /* renamed from: k */
    public boolean mo118092k() {
        return !this.f110823l;
    }

    public OverviewFloatBtn(Activity activity, C29363k c29363k) {
        super(activity, c29363k);
        this.f110821j = true;
        setOnTouchListener(new ViewOnTouchListenerC29354b(this));
        setOnClickListener(new ViewOnClickListenerC29344a(this));
        this.f110822k = C29357e.m118161a(activity) + File.separator + ConfigurationName.WINDOW_PNG;
        this.f110824m = "功能";
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    /* renamed from: a */
    public void mo118075a(MotionEvent motionEvent, int i11, int i12) {
        if (this.f110823l) {
            return;
        }
        setViewXY(i11, i12);
        this.f110817f.m118176b(this.f110819h, this.f110818g);
        FloatingViewItem.f110813n = i11;
        FloatingViewItem.f110814o = i12;
        m118094d();
    }
}
