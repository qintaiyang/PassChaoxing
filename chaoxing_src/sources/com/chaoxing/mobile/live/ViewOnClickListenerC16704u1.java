package com.chaoxing.mobile.live;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.live.LiveBeautyView;
import com.chaoxing.mobile.live.LiveFilterView;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.live.u1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC16704u1 extends RelativeLayout implements View.OnClickListener, LiveFilterView.InterfaceC16471b, LiveBeautyView.InterfaceC16404e {

    /* renamed from: a */
    public TextView f59502a;

    /* renamed from: b */
    public TextView f59503b;

    /* renamed from: c */
    public LiveBeautyView f59504c;

    /* renamed from: d */
    public LiveFilterView f59505d;

    /* renamed from: e */
    public boolean f59506e;

    /* renamed from: f */
    public LiveBeautyRatio f59507f;

    /* renamed from: g */
    public int f59508g;

    /* renamed from: h */
    public a f59509h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.u1$a */
    public interface a {
        /* renamed from: a */
        void mo64440a(LiveBeautyRatio liveBeautyRatio, int selFilterPosition);
    }

    public ViewOnClickListenerC16704u1(Context context) {
        super(context);
        this.f59508g = 1;
    }

    @Override // com.chaoxing.mobile.live.LiveBeautyView.InterfaceC16404e
    /* renamed from: a */
    public void mo63431a(LiveBeautyRatio liveBeautyRatio) {
        this.f59507f = liveBeautyRatio;
        a aVar = this.f59509h;
        if (aVar != null) {
            aVar.mo64440a(liveBeautyRatio, this.f59508g);
        }
    }

    @Override // com.chaoxing.mobile.live.LiveFilterView.InterfaceC16471b
    /* renamed from: b */
    public void mo63789b(int selFilterPosition) {
        this.f59508g = selFilterPosition;
        a aVar = this.f59509h;
        if (aVar != null) {
            aVar.mo64440a(this.f59507f, selFilterPosition);
        }
    }

    /* renamed from: c */
    public final void m64794c(int beautyColor, int filterColor) {
        this.f59502a.setTextColor(getResources().getColor(beautyColor));
        this.f59502a.setTypeface(Typeface.defaultFromStyle(1));
        this.f59503b.setTextColor(getResources().getColor(filterColor));
        this.f59503b.setTypeface(Typeface.defaultFromStyle(1));
    }

    /* renamed from: d */
    public final void m64795d() {
        if (this.f59506e) {
            m64794c(C8207R.color.white, C25727R.color.color_999999);
        } else {
            m64794c(C8207R.color.color_333333, C25727R.color.color_999999);
        }
        this.f59504c.setVisibility(0);
        this.f59505d.setVisibility(8);
    }

    /* renamed from: e */
    public final void m64796e() {
        if (this.f59506e) {
            m64794c(C25727R.color.color_999999, C8207R.color.white);
        } else {
            m64794c(C25727R.color.color_999999, C8207R.color.color_333333);
        }
        this.f59504c.setVisibility(8);
        this.f59505d.setVisibility(0);
    }

    /* renamed from: f */
    public void m64797f(boolean isLandScape, LiveBeautyRatio liveBeautyRatio, int filterPosition) {
        this.f59506e = isLandScape;
        View.inflate(getContext(), isLandScape ? C8207R.layout.view_live_makeup_landscape : C8207R.layout.view_live_makeup_portrait, this);
        this.f59502a = (TextView) findViewById(C8207R.id.beauty_txt);
        this.f59503b = (TextView) findViewById(C8207R.id.filter_txt);
        LiveBeautyView liveBeautyView = (LiveBeautyView) findViewById(C8207R.id.view_beauty);
        this.f59504c = liveBeautyView;
        liveBeautyView.m63427c(isLandScape, liveBeautyRatio);
        LiveFilterView liveFilterView = (LiveFilterView) findViewById(C8207R.id.view_filter);
        this.f59505d = liveFilterView;
        liveFilterView.m63786c(isLandScape, filterPosition);
        this.f59502a.setOnClickListener(this);
        this.f59503b.setOnClickListener(this);
        this.f59504c.m63430f(this);
        this.f59505d.m63788e(this);
        m64795d();
    }

    /* renamed from: g */
    public void m64798g(a onLiveMakeUpListener) {
        this.f59509h = onLiveMakeUpListener;
    }

    public ViewOnClickListenerC16704u1(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f59508g = 1;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.beauty_txt) {
            m64795d();
        } else if (id2 == C8207R.id.filter_txt) {
            m64796e();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public ViewOnClickListenerC16704u1(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f59508g = 1;
    }
}
