package com.chaoxing.study.screencast.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.libraryscreencast.C8175R;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.C24748c;
import com.chaoxing.study.screencast.C24781d;
import com.chaoxing.study.screencast.C24782e;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.view.RockerView;
import com.chaoxing.study.screencast.view.ScreenCastDragView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33961g;
import ie.C33967m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ScreenCastController extends FrameLayout {

    /* renamed from: a */
    public String f94238a;

    /* renamed from: b */
    public View f94239b;

    /* renamed from: c */
    public ScreenCastDragView f94240c;

    /* renamed from: d */
    public View f94241d;

    /* renamed from: e */
    public ImageView f94242e;

    /* renamed from: f */
    public ImageView f94243f;

    /* renamed from: g */
    public RockerView f94244g;

    /* renamed from: h */
    public InterfaceC24791e f94245h;

    /* renamed from: i */
    public InterfaceC24790d f94246i;

    /* renamed from: j */
    public ImageView f94247j;

    /* renamed from: k */
    public InterfaceC24792f f94248k;

    /* renamed from: l */
    public boolean f94249l;

    /* renamed from: m */
    public View f94250m;

    /* renamed from: n */
    public boolean f94251n;

    /* renamed from: o */
    public int f94252o;

    /* renamed from: p */
    public int f94253p;

    /* renamed from: q */
    public int f94254q;

    /* renamed from: r */
    public int f94255r;

    /* renamed from: s */
    public int f94256s;

    /* renamed from: t */
    public int f94257t;

    /* renamed from: u */
    public int f94258u;

    /* renamed from: v */
    public float f94259v;

    /* renamed from: w */
    public float f94260w;

    /* renamed from: x */
    public long f94261x;

    /* renamed from: y */
    public View.OnTouchListener f94262y;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.view.ScreenCastController$a */
    public class ViewOnTouchListenerC24787a implements View.OnTouchListener {
        public ViewOnTouchListenerC24787a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                ScreenCastController.this.f94251n = true;
                ScreenCastController.this.f94257t = (int) motionEvent.getRawX();
                ScreenCastController.this.f94258u = (int) motionEvent.getRawY();
                ScreenCastController.this.f94259v = motionEvent.getX();
                ScreenCastController.this.f94261x = motionEvent.getEventTime();
                ScreenCastController.this.f94260w = motionEvent.getY();
                ScreenCastController screenCastController = ScreenCastController.this;
                screenCastController.f94252o = screenCastController.f94257t;
                ScreenCastController screenCastController2 = ScreenCastController.this;
                screenCastController2.f94253p = screenCastController2.f94258u;
            } else {
                int height = 0;
                if (action != 1) {
                    if (action == 2) {
                        int rawX = (int) (motionEvent.getRawX() - ScreenCastController.this.f94257t);
                        int rawY = (int) (motionEvent.getRawY() - ScreenCastController.this.f94258u);
                        if (Math.abs(motionEvent.getX() - ScreenCastController.this.f94259v) > ViewConfiguration.getTouchSlop() || Math.abs(motionEvent.getY() - ScreenCastController.this.f94260w) > ViewConfiguration.getTouchSlop()) {
                            ScreenCastController.this.f94251n = false;
                        }
                        int left = view.getLeft() + rawX;
                        int right = view.getRight() + rawX;
                        int top2 = view.getTop() + rawY;
                        int bottom = view.getBottom() + rawY;
                        if (left < 0) {
                            right = view.getWidth();
                            left = 0;
                        }
                        if (right > ScreenCastController.this.f94254q) {
                            right = ScreenCastController.this.f94254q;
                            left = right - view.getWidth();
                        }
                        if (top2 < 0) {
                            bottom = view.getHeight();
                        } else {
                            height = top2;
                        }
                        if (bottom > ScreenCastController.this.f94255r - ScreenCastController.this.f94256s) {
                            bottom = ScreenCastController.this.f94255r - ScreenCastController.this.f94256s;
                            height = (ScreenCastController.this.f94255r - ScreenCastController.this.f94256s) - view.getHeight();
                        }
                        view.layout(left, height, right, bottom);
                        ScreenCastController.this.f94257t = (int) motionEvent.getRawX();
                        ScreenCastController.this.f94258u = (int) motionEvent.getRawY();
                    }
                } else {
                    if (Math.abs(motionEvent.getX() - ScreenCastController.this.f94259v) > ViewConfiguration.getTouchSlop() || Math.abs(motionEvent.getY() - ScreenCastController.this.f94260w) > ViewConfiguration.getTouchSlop()) {
                        ScreenCastController.this.f94251n = false;
                    }
                    if (ScreenCastController.this.f94251n && motionEvent.getEventTime() - ScreenCastController.this.f94261x <= ViewConfiguration.getLongPressTimeout()) {
                        if (ClassCastScreenManager.m101093h().m101129m() == 1) {
                            ScreenCastController.this.m101357v();
                        }
                        if (ScreenCastController.this.f94248k != null) {
                            ScreenCastController.this.f94248k.mo59569a(ScreenCastController.this.f94249l);
                        }
                    }
                    ScreenCastController.this.f94251n = false;
                }
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.screencast.view.ScreenCastController$b */
    public class ViewOnClickListenerC24788b implements View.OnClickListener {
        public ViewOnClickListenerC24788b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C33967m.m137211r(ScreenCastController.this.getContext(), ScreenCastController.this.f94238a, AccountManager.m97946E().m97969F().getPuid() + "_" + ScreenCastController.this.f94238a, true);
            ScreenCastController.this.f94241d.setVisibility(8);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.view.ScreenCastController$c */
    public class C24789c implements ScreenCastDragView.InterfaceC24794b {

        /* renamed from: a */
        public final /* synthetic */ boolean f94265a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.screencast.view.ScreenCastController$c$a */
        public class a implements C24748c.b {

            /* renamed from: a */
            public final /* synthetic */ int f94267a;

            public a(int i11) {
                this.f94267a = i11;
            }

            @Override // com.chaoxing.study.screencast.C24748c.b
            /* renamed from: a */
            public void mo101157a(int i11) {
                int i12 = this.f94267a;
                if (i12 == 1) {
                    if (ScreenCastController.this.f94245h != null) {
                        ScreenCastController.this.f94245h.mo25892a(2);
                    }
                } else if (i12 == 2) {
                    if (ScreenCastController.this.f94245h != null) {
                        ScreenCastController.this.f94245h.mo25893c(2);
                    }
                } else if (i12 == 3) {
                    if (ScreenCastController.this.f94245h != null) {
                        ScreenCastController.this.f94245h.mo25895e(2);
                    }
                } else {
                    if (i12 != 4 || ScreenCastController.this.f94245h == null) {
                        return;
                    }
                    ScreenCastController.this.f94245h.mo25894d(2);
                }
            }
        }

        public C24789c(boolean z11) {
            this.f94265a = z11;
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastDragView.InterfaceC24794b
        /* renamed from: a */
        public void mo101359a(int i11) {
            if (i11 == 1) {
                if (this.f94265a) {
                    C24782e.m101318c(ScreenCastController.this.getContext(), 50L);
                }
                if (ScreenCastController.this.f94245h != null) {
                    ScreenCastController.this.f94245h.mo25892a(1);
                    C6518a.m23606k(ScreenCastController.this.getContext(), "长按启用激光笔").m23623s();
                    return;
                }
                return;
            }
            if (i11 == 2) {
                if (this.f94265a) {
                    C24782e.m101318c(ScreenCastController.this.getContext(), 50L);
                }
                if (ScreenCastController.this.f94245h != null) {
                    ScreenCastController.this.f94245h.mo25893c(1);
                    C6518a.m23606k(ScreenCastController.this.getContext(), "长按启用聚光灯").m23623s();
                    return;
                }
                return;
            }
            if (i11 == 3) {
                if (this.f94265a) {
                    C24782e.m101318c(ScreenCastController.this.getContext(), 50L);
                }
                if (ScreenCastController.this.f94245h != null) {
                    ScreenCastController.this.f94245h.mo25895e(1);
                    return;
                }
                return;
            }
            if (i11 == 4) {
                if (this.f94265a) {
                    C24782e.m101318c(ScreenCastController.this.getContext(), 50L);
                }
                if (ScreenCastController.this.f94245h != null) {
                    ScreenCastController.this.f94245h.mo25894d(1);
                }
            }
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastDragView.InterfaceC24794b
        /* renamed from: b */
        public void mo101360b(int i11) {
            if (this.f94265a) {
                C24782e.m101318c(ScreenCastController.this.getContext(), 50L);
            }
            C24748c.m101152e().m101154g(new a(i11));
            C24748c.m101152e().m101155h();
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastDragView.InterfaceC24794b
        public void onRelease() {
            C24748c.m101152e().m101156i();
            if (ScreenCastController.this.f94245h != null) {
                ScreenCastController.this.f94245h.mo25896t();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.view.ScreenCastController$d */
    public interface InterfaceC24790d {
        /* renamed from: a */
        void m101361a(RockerView.Direction direction);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.view.ScreenCastController$e */
    public interface InterfaceC24791e {
        /* renamed from: a */
        void mo25892a(int i11);

        /* renamed from: c */
        void mo25893c(int i11);

        /* renamed from: d */
        void mo25894d(int i11);

        /* renamed from: e */
        void mo25895e(int i11);

        /* renamed from: t */
        void mo25896t();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.view.ScreenCastController$f */
    public interface InterfaceC24792f {
        /* renamed from: a */
        void mo59569a(boolean z11);
    }

    public ScreenCastController(Context context) {
        this(context, null);
    }

    public ScreenCastController(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public InterfaceC24791e getOnOptionListener() {
        return this.f94245h;
    }

    public void setOnOptionListener(InterfaceC24791e interfaceC24791e) {
        this.f94245h = interfaceC24791e;
    }

    public void setOnWordCloudListener(InterfaceC24792f interfaceC24792f) {
        this.f94248k = interfaceC24792f;
    }

    public void setmOnDirectionListener(InterfaceC24790d interfaceC24790d) {
        this.f94246i = interfaceC24790d;
    }

    /* renamed from: v */
    public final void m101357v() {
        if (this.f94249l) {
            this.f94247j.setImageResource(C8175R.drawable.study_screencast_img_topic_screen_word_close);
        } else {
            this.f94247j.setImageResource(C8175R.drawable.study_screencast_img_topic_screen_word);
        }
    }

    public ScreenCastController(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f94238a = "show_screen_tips";
        this.f94249l = false;
        this.f94251n = false;
        this.f94256s = 0;
        this.f94262y = new ViewOnTouchListenerC24787a();
        m101355t(context);
    }

    public void setShowWord(boolean z11) {
        ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
        m101357v();
        if (classCastScreenManagerM101093h.m101129m() == 1 && z11) {
            this.f94247j.setVisibility(0);
        } else {
            this.f94247j.setVisibility(8);
        }
    }

    /* renamed from: t */
    public final void m101355t(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8175R.layout.study_screencast_screen_cast_controller, (ViewGroup) this, true);
        this.f94250m = viewInflate;
        View viewFindViewById = viewInflate.findViewById(C8175R.id.screen_cast_control_rock);
        this.f94239b = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = this.f94250m.findViewById(C8175R.id.guide_page);
        this.f94241d = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f94242e = (ImageView) this.f94250m.findViewById(C8175R.id.iv_screen_up);
        this.f94243f = (ImageView) this.f94250m.findViewById(C8175R.id.iv_screen_down);
        this.f94244g = (RockerView) this.f94250m.findViewById(C8175R.id.rocker_view);
        this.f94247j = (ImageView) this.f94250m.findViewById(C8175R.id.ivWord);
        this.f94254q = C33961g.m137146d(getContext());
        this.f94255r = C33961g.m137144b(getContext());
        this.f94240c = (ScreenCastDragView) this.f94250m.findViewById(C8175R.id.screen_cast_control);
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            this.f94256s = getResources().getDimensionPixelSize(identifier);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f94247j.getLayoutParams();
        layoutParams.gravity = 53;
        layoutParams.topMargin = C33961g.m137143a(getContext(), 100.0f) - this.f94256s;
        layoutParams.rightMargin = C33961g.m137143a(getContext(), 16.0f);
        this.f94247j.setLayoutParams(layoutParams);
        this.f94247j.setOnTouchListener(this.f94262y);
        m101356u();
    }

    /* renamed from: u */
    public void m101356u() {
        if (ClassCastScreenManager.m101093h().m101129m() == 1) {
            if (!C33967m.m137199f(getContext(), this.f94238a, AccountManager.m97946E().m97969F().getPuid() + "_" + this.f94238a, false)) {
                this.f94241d.setVisibility(0);
            } else {
                this.f94241d.setVisibility(8);
            }
            this.f94241d.setOnClickListener(new ViewOnClickListenerC24788b());
            this.f94240c.setVisibility(0);
            this.f94240c.setOnTouchListener(new C24789c(C24781d.m101314a(getContext())));
            return;
        }
        this.f94240c.setVisibility(8);
    }

    /* renamed from: w */
    public void m101358w(boolean z11) {
        m101357v();
        if (z11) {
            this.f94247j.setVisibility(0);
        } else {
            this.f94247j.setVisibility(8);
        }
    }
}
