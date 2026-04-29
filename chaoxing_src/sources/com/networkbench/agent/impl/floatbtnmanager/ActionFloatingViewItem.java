package com.networkbench.agent.impl.floatbtnmanager;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.shapes.RectShape;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import com.networkbench.agent.impl.data.p392a.C29251a;
import com.networkbench.agent.impl.data.p392a.C29258h;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.ScreenNameManager;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.Logger;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ActionFloatingViewItem extends FloatingViewItem {

    /* renamed from: a */
    public static final String f110797a = "activity";

    /* renamed from: b */
    public static final String f110798b = "actionFetures";

    /* renamed from: c */
    public static Bitmap f110799c = null;

    /* renamed from: d */
    public static final String f110800d = "viewid";

    /* renamed from: p */
    private static final String f110801p = "NBSAgent.ActionFloatingViewItem";

    /* renamed from: v */
    private static final InterfaceC29242e f110802v = C29243f.m117462a();

    /* renamed from: w */
    private static final int f110803w = 1193046;

    /* renamed from: q */
    private View f110804q;

    /* renamed from: r */
    private boolean f110805r;

    /* renamed from: s */
    private View f110806s;

    /* renamed from: t */
    private WindowManager.LayoutParams f110807t;

    /* renamed from: u */
    private SubmitFragment f110808u;

    /* renamed from: x */
    private int f110809x;

    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    /* renamed from: a */
    public void mo118074a() {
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

    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    @TargetApi(11)
    /* renamed from: c */
    public void mo118082c() {
        try {
            View view = this.f110804q;
            if (view == null || !this.f110805r) {
                return;
            }
            Bitmap bitmapM118202a = C29367o.m118202a((View[]) null);
            f110799c = bitmapM118202a;
            if (bitmapM118202a == null) {
                return;
            }
            final FragmentManager fragmentManager = this.f110816e.getFragmentManager();
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            SubmitFragment submitFragment = this.f110808u;
            if (submitFragment != null) {
                fragmentTransactionBeginTransaction.remove(submitFragment);
            }
            this.f110808u = new SubmitFragment();
            Bundle bundle = new Bundle();
            bundle.putString(f110800d, C29258h.m117607c(view));
            bundle.putString("activity", m118077m());
            bundle.putSerializable(f110798b, new C29251a(view));
            this.f110808u.setArguments(bundle);
            this.f110809x = fragmentManager.getBackStackEntryCount();
            fragmentManager.addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() { // from class: com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem.1
                @Override // android.app.FragmentManager.OnBackStackChangedListener
                public void onBackStackChanged() {
                    if (ActionFloatingViewItem.this.f110809x >= fragmentManager.getBackStackEntryCount()) {
                        ActionFloatingViewItem.this.mo118081b();
                    }
                }
            });
            try {
                fragmentTransactionBeginTransaction.replace(f110803w, this.f110808u).addToBackStack(null).commitAllowingStateLoss();
            } catch (Throwable th2) {
                f110802v.mo117461e("action floating view item add fragment failed:" + th2.getMessage());
            }
            setVisible(4);
            m118084e();
        } catch (Throwable th3) {
            Logger.error(f110801p, "error doTouchUp", th3);
        }
    }

    /* renamed from: e */
    public void m118084e() {
        this.f110817f.m118174a(this.f110806s);
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    public int getPosBeginX() {
        return 500;
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    public int getPosBeginY() {
        return 1000;
    }

    @TargetApi(16)
    public ActionFloatingViewItem(Activity activity, C29363k c29363k) {
        super(activity, c29363k);
        this.f110805r = false;
        View view = new View(activity);
        this.f110806s = view;
        view.setBackground(m118086a(2013200384, new RectShape()));
        this.f110822k = C29357e.m118161a(activity) + File.separator + ConfigurationName.HANDLE_ENABLE_NEW_PNG;
        setId(f110803w);
        setOnTouchListener(new ViewOnTouchListenerC29354b(this));
        setOnClickListener(new ViewOnClickListenerC29344a(this));
        this.f110824m = "点选";
    }

    /* renamed from: m */
    private String m118077m() {
        return ScreenNameManager.getCurrentScreenName();
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    /* renamed from: a */
    public boolean mo118080a(FloatingViewItem floatingViewItem) {
        return floatingViewItem instanceof ActionFloatingViewItem;
    }

    /* renamed from: d */
    public void m118083d() {
        m118084e();
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.FloatingViewItem
    /* renamed from: a */
    public void mo118075a(MotionEvent motionEvent, int i11, int i12) {
        setViewXY(i11, i12);
        this.f110817f.m118176b(this.f110819h, this.f110818g);
        View viewM118228a = C29369q.m118228a(this.f110816e.getWindow().getDecorView(), motionEvent);
        if (viewM118228a != null) {
            View view = this.f110804q;
            if (view == null || view != viewM118228a) {
                m118083d();
                Rect rect = new Rect();
                viewM118228a.getGlobalVisibleRect(rect);
                Activity activity = this.f110816e;
                int i13 = rect.left;
                int i14 = rect.top;
                m118079a(activity, i13, i14, rect.right - i13, rect.bottom - i14);
                this.f110805r = true;
                this.f110804q = viewM118228a;
                return;
            }
            return;
        }
        m118083d();
        this.f110805r = false;
        this.f110804q = null;
    }

    /* renamed from: a */
    public void m118079a(Context context, int i11, int i12, int i13, int i14) {
        m118078a(i11, i12, i13, i14);
    }

    /* renamed from: a */
    public void m118078a(int i11, int i12, int i13, int i14) {
        WindowManager.LayoutParams layoutParamsM118091j = m118091j();
        this.f110807t = layoutParamsM118091j;
        layoutParamsM118091j.flags = 327992;
        layoutParamsM118091j.width = i13;
        layoutParamsM118091j.height = i14;
        layoutParamsM118091j.x = i11;
        layoutParamsM118091j.y = i12;
        this.f110817f.m118175a(this.f110806s, layoutParamsM118091j);
    }
}
