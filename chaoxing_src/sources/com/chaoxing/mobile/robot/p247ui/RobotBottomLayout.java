package com.chaoxing.mobile.robot.p247ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RobotBottomLayout extends RelativeLayout {

    /* renamed from: a */
    public RobotOperationBar f80360a;

    /* renamed from: b */
    public RobotSpeechBar f80361b;

    /* renamed from: c */
    public LinearLayout f80362c;

    /* renamed from: d */
    public final C21802d f80363d;

    /* renamed from: e */
    public final C21801c f80364e;

    /* renamed from: f */
    public InterfaceC21812d f80365f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.ui.RobotBottomLayout$a */
    public class C21799a extends C21813e {
        public C21799a() {
        }

        @Override // com.chaoxing.mobile.robot.p247ui.C21813e, com.chaoxing.mobile.robot.p247ui.InterfaceC21806b
        /* renamed from: c */
        public void mo86159c() {
            super.mo86159c();
            if (RobotBottomLayout.this.f80365f != null) {
                RobotBottomLayout.this.f80365f.mo86149f();
            }
        }

        @Override // com.chaoxing.mobile.robot.p247ui.C21813e, com.chaoxing.mobile.robot.p247ui.InterfaceC21806b
        /* renamed from: d */
        public void mo86147d() {
            super.mo86147d();
            if (RobotBottomLayout.this.f80365f != null) {
                RobotBottomLayout.this.f80365f.mo86147d();
            }
        }

        @Override // com.chaoxing.mobile.robot.p247ui.C21813e, com.chaoxing.mobile.robot.p247ui.InterfaceC21806b
        /* renamed from: e */
        public void mo86148e() {
            super.mo86148e();
            if (RobotBottomLayout.this.f80365f != null) {
                RobotBottomLayout.this.f80365f.mo86148e();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.ui.RobotBottomLayout$b */
    public class C21800b extends C21813e {
        public C21800b() {
        }

        @Override // com.chaoxing.mobile.robot.p247ui.C21813e, com.chaoxing.mobile.robot.p247ui.InterfaceC21806b
        /* renamed from: c */
        public void mo86159c() {
            super.mo86159c();
            if (RobotBottomLayout.this.f80365f != null) {
                RobotBottomLayout.this.f80365f.mo86150g();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.ui.RobotBottomLayout$c */
    public final class C21801c {
        public /* synthetic */ C21801c(RobotBottomLayout robotBottomLayout, C21799a c21799a) {
            this();
        }

        public C21801c() {
        }

        /* renamed from: a */
        public void m86209a(View view) {
            RobotBottomLayout.this.f80362c.addView(view);
        }

        /* renamed from: b */
        public void m86210b() {
            RobotBottomLayout.this.f80362c.removeAllViews();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.ui.RobotBottomLayout$d */
    public final class C21802d {
        public /* synthetic */ C21802d(RobotBottomLayout robotBottomLayout, C21799a c21799a) {
            this();
        }

        public C21802d() {
        }

        /* renamed from: a */
        public void m86211a(int value) {
            RobotBottomLayout.this.f80361b.setLeftVolume(value);
        }

        /* renamed from: b */
        public void m86212b(int minValue, int maxValue) {
            RobotBottomLayout.this.f80361b.m86225c(minValue, maxValue);
        }

        /* renamed from: c */
        public void m86213c(int value) {
            RobotBottomLayout.this.f80361b.setRightVolume(value);
        }

        /* renamed from: d */
        public void m86214d(int minValue, int maxValue) {
            RobotBottomLayout.this.f80361b.m86226d(minValue, maxValue);
        }
    }

    public RobotBottomLayout(Context context) {
        this(context, null);
    }

    /* renamed from: j */
    public void m86206j() {
        m86200d(0, 8, 8);
    }

    public RobotBottomLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: d */
    public final void m86200d(int operationBarVisibility, int speechBarVisibility, int feedBackVisibility) {
        this.f80360a.setVisibility(operationBarVisibility);
        this.f80361b.setVisibility(speechBarVisibility);
        this.f80362c.setVisibility(feedBackVisibility);
        setVisibility(0);
    }

    /* renamed from: e */
    public C21801c m86201e() {
        return this.f80364e;
    }

    /* renamed from: f */
    public void m86202f() {
        setVisibility(8);
    }

    /* renamed from: h */
    public final void m86204h() {
        this.f80360a.setOnRobotListener(new C21799a());
        this.f80361b.setOnRobotListener(new C21800b());
    }

    /* renamed from: i */
    public void m86205i() {
        m86200d(8, 8, 0);
    }

    /* renamed from: k */
    public void m86207k() {
        m86200d(8, 0, 8);
    }

    /* renamed from: l */
    public C21802d m86208l() {
        return this.f80363d;
    }

    public void setOnRobotListener(InterfaceC21812d onRobotListener) {
        this.f80365f = onRobotListener;
    }

    public RobotBottomLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        C21799a c21799a = null;
        this.f80363d = new C21802d(this, c21799a);
        this.f80364e = new C21801c(this, c21799a);
        m86203g();
    }

    /* renamed from: g */
    public final void m86203g() {
        View.inflate(getContext(), C8207R.layout.view_robot_bottom_layout, this);
        this.f80360a = (RobotOperationBar) findViewById(C8207R.id.operation_bar);
        this.f80361b = (RobotSpeechBar) findViewById(C8207R.id.speech_bar);
        this.f80362c = (LinearLayout) findViewById(C8207R.id.feedback_bar);
        m86204h();
    }
}
