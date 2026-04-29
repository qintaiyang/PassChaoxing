package com.networkbench.agent.impl.floatbtnmanager;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import com.networkbench.agent.impl.data.p392a.C29251a;
import com.networkbench.agent.impl.data.p395d.C29281h;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PageFloatingBtn extends FloatingViewItem {

    /* renamed from: a */
    public static Bitmap f110826a = null;

    /* renamed from: b */
    private static final String f110827b = "NBSAgent.PageFloatingBtn";

    /* renamed from: c */
    private static C29251a f110828c = null;

    /* renamed from: p */
    private static final int f110829p = 1193048;

    /* renamed from: r */
    private static final InterfaceC29242e f110830r = C29243f.m117462a();

    /* renamed from: d */
    private SubmitPageVisualFragment f110831d;

    /* renamed from: q */
    private int f110832q;

    public static void setActionFeatures(C29251a c29251a) {
        f110828c = c29251a;
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    /* renamed from: a */
    public void mo118074a() {
        m118088g();
        m118096d();
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    /* renamed from: b */
    public void mo118081b() {
        for (FloatingViewItem floatingViewItem : this.f110820i.m118183b()) {
            if (floatingViewItem instanceof OverviewFloatBtn) {
                floatingViewItem.setVisible(0);
                floatingViewItem.f110823l = false;
                floatingViewItem.f110822k = C29357e.m118161a(this.f110816e) + File.separator + ConfigurationName.WINDOW_PNG;
                floatingViewItem.setViewImage();
            } else {
                floatingViewItem.setVisible(4);
            }
        }
    }

    public PageFloatingBtn(Activity activity, C29363k c29363k) {
        super(activity, c29363k);
        setOnClickListener(new ViewOnClickListenerC29344a(this));
        setId(f110829p);
        this.f110822k = C29357e.m118161a(activity) + File.separator + ConfigurationName.PAGE_PNG;
        this.f110824m = "页面";
    }

    @TargetApi(11)
    /* renamed from: d */
    private void m118096d() {
        C29281h.m117782c();
        Bitmap bitmapM118202a = C29367o.m118202a((View[]) null);
        f110826a = bitmapM118202a;
        if (bitmapM118202a == null) {
            return;
        }
        final FragmentManager fragmentManager = this.f110816e.getFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        SubmitPageVisualFragment submitPageVisualFragment = this.f110831d;
        if (submitPageVisualFragment != null) {
            fragmentTransactionBeginTransaction.remove(submitPageVisualFragment);
        }
        this.f110831d = new SubmitPageVisualFragment();
        if (f110828c != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable(ActionFloatingViewItem.f110798b, f110828c);
            this.f110831d.setArguments(bundle);
        }
        this.f110832q = fragmentManager.getBackStackEntryCount();
        fragmentManager.addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() { // from class: com.networkbench.agent.impl.floatbtnmanager.PageFloatingBtn.1
            @Override // android.app.FragmentManager.OnBackStackChangedListener
            public void onBackStackChanged() {
                if (PageFloatingBtn.this.f110832q >= fragmentManager.getBackStackEntryCount()) {
                    PageFloatingBtn.this.mo118081b();
                }
            }
        });
        try {
            fragmentTransactionBeginTransaction.replace(f110829p, this.f110831d).addToBackStack(null).commitAllowingStateLoss();
        } catch (Throwable th2) {
            f110830r.mo117461e("action floating view item add fragment failed:" + th2.getMessage());
        }
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    public int getPosBeginX() {
        return super.getPosBeginX();
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    public int getPosBeginY() {
        return super.getPosBeginY() - 180;
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    /* renamed from: a */
    public void mo118075a(MotionEvent motionEvent, int i11, int i12) {
        throw new UnsupportedOperationException("OverviewFloatBtn not support this operation");
    }
}
