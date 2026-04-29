package com.chaoxing.core.widget;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.chaoxing.core.ActivityGroupC6757a;
import com.chaoxing.core.widget.GLViewSwitcher;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.core.widget.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ActivityGroupC6820b extends ActivityGroupC6757a {

    /* renamed from: a */
    public GLViewSwitcher f21232a;

    /* renamed from: g */
    public boolean m24972g(String uniqueId, Intent intent) {
        return m24973h(uniqueId, intent, null);
    }

    /* renamed from: i */
    public boolean m24974i(String uniqueId, Intent intent) {
        return m24975j(uniqueId, intent, null);
    }

    /* renamed from: d */
    public int m24969d() {
        return C25727R.layout.tab_host_activity;
    }

    /* renamed from: c */
    public final View m24968c(String uniqueId, Intent intent) {
        m24971f();
        Window windowStartActivity = getLocalActivityManager().startActivity(uniqueId, intent);
        m24970e();
        return windowStartActivity.getDecorView();
    }

    /* renamed from: h */
    public boolean m24973h(String uniqueId, Intent intent, GLViewSwitcher.InterfaceC6802g configer) {
        return this.f21232a.m24905v(m24968c(uniqueId, intent), configer);
    }

    /* renamed from: j */
    public boolean m24975j(String uniqueId, Intent intent, GLViewSwitcher.InterfaceC6802g configer) {
        return this.f21232a.m24907x(m24968c(uniqueId, intent), configer);
    }

    @Override // android.app.ActivityGroup, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(m24969d());
        this.f21232a = (GLViewSwitcher) m24565b(C25727R.id.glView);
    }

    @Override // android.app.ActivityGroup, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f21232a.m24898o();
    }

    @Override // android.app.ActivityGroup, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f21232a.m24899p();
    }

    /* renamed from: e */
    public void m24970e() {
    }

    /* renamed from: f */
    public void m24971f() {
    }
}
