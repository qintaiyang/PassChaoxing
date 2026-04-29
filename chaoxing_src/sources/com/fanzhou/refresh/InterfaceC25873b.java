package com.fanzhou.refresh;

import android.view.View;
import android.view.animation.Interpolator;
import com.fanzhou.refresh.PullToRefreshBase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.refresh.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC25873b<T extends View> {
    /* renamed from: d */
    boolean mo105652d();

    /* renamed from: e */
    boolean mo105653e();

    /* renamed from: f */
    boolean mo105654f();

    /* renamed from: g */
    boolean mo105655g();

    PullToRefreshBase.Mode getCurrentMode();

    boolean getFilterTouchEvents();

    InterfaceC25872a getLoadingLayoutProxy();

    PullToRefreshBase.Mode getMode();

    T getRefreshableView();

    boolean getShowViewWhileRefreshing();

    PullToRefreshBase.State getState();

    /* renamed from: h */
    InterfaceC25872a mo105656h(boolean includeStart, boolean includeEnd);

    /* renamed from: i */
    void mo105657i();

    /* renamed from: j */
    void mo105658j();

    /* renamed from: k */
    boolean mo105659k();

    void setFilterTouchEvents(boolean filterEvents);

    void setMode(PullToRefreshBase.Mode mode);

    void setOnPullEventListener(PullToRefreshBase.InterfaceC25856f<T> listener);

    void setOnRefreshListener(PullToRefreshBase.InterfaceC25857g<T> listener);

    void setOnRefreshListener(PullToRefreshBase.InterfaceC25858h<T> listener);

    void setPullToRefreshOverScrollEnabled(boolean enabled);

    void setRefreshing(boolean doScroll);

    void setScrollAnimationInterpolator(Interpolator interpolator);

    void setScrollingWhileRefreshingEnabled(boolean scrollingWhileRefreshingEnabled);

    void setShowViewWhileRefreshing(boolean showView);
}
