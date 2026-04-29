package com.chaoxing.mobile.main.p235ui;

import android.app.DatePickerDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bi.C2980e;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CircleProgressBar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.UserProfile;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Calendar;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UserQRCodeView extends LinearLayout {

    /* renamed from: a */
    public ImageView f61048a;

    /* renamed from: b */
    public TextView f61049b;

    /* renamed from: c */
    public CircleProgressBar f61050c;

    /* renamed from: d */
    public TextView f61051d;

    /* renamed from: e */
    public TextView f61052e;

    /* renamed from: f */
    public Context f61053f;

    /* renamed from: g */
    public UserProfile f61054g;

    /* renamed from: h */
    public TextView f61055h;

    /* renamed from: i */
    public InterfaceC17110d f61056i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.UserQRCodeView$a */
    public class ViewOnClickListenerC17107a implements View.OnClickListener {
        public ViewOnClickListenerC17107a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (UserQRCodeView.this.f61056i != null) {
                UserQRCodeView.this.f61056i.m66305c();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.UserQRCodeView$b */
    public class ViewOnLongClickListenerC17108b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC17108b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            C26117w.m106850b(UserQRCodeView.this.f61053f, UserQRCodeView.this.f61054g.getInviteCode());
            C6518a.m23606k(UserQRCodeView.this.f61053f, "邀请码已复制到粘贴板").m23623s();
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.UserQRCodeView$c */
    public class ViewOnClickListenerC17109c implements View.OnClickListener {
        public ViewOnClickListenerC17109c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (UserQRCodeView.this.f61056i != null) {
                UserQRCodeView.this.f61056i.m66304b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.UserQRCodeView$d */
    public interface InterfaceC17110d {
        /* renamed from: a */
        void m66303a(long time);

        /* renamed from: b */
        void m66304b();

        /* renamed from: c */
        void m66305c();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.UserQRCodeView$e */
    public class C17111e implements DatePickerDialog.OnDateSetListener {
        public C17111e() {
        }

        @Override // android.app.DatePickerDialog.OnDateSetListener
        public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(year, monthOfYear, dayOfMonth, 23, 59, 0);
            UserQRCodeView.this.f61056i.m66303a(calendar.getTimeInMillis());
        }
    }

    public UserQRCodeView(Context context) {
        this(context, null);
    }

    /* renamed from: e */
    public final void m66300e(Context context) {
        setOrientation(1);
        View.inflate(context, C8207R.layout.user_qrcode_view, this);
        this.f61048a = (ImageView) findViewById(C8207R.id.ivQRCode);
        this.f61049b = (TextView) findViewById(C8207R.id.tvScanHint);
        this.f61050c = (CircleProgressBar) findViewById(C8207R.id.pbLoading);
        this.f61051d = (TextView) findViewById(C8207R.id.tvInvitCode);
        this.f61052e = (TextView) findViewById(C8207R.id.tvInstruct);
        TextView textView = (TextView) findViewById(C8207R.id.tvForwardInstructions);
        this.f61055h = textView;
        textView.setVisibility(0);
    }

    public UserQRCodeView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f61053f = context;
        m66300e(context);
    }

    /* renamed from: d */
    public final void m66299d() {
        if (C26117w.m106865q(this.f61054g.getInviteCode())) {
            C6518a.m23606k(getContext(), "邀请码获取失败了").m23623s();
            return;
        }
        this.f61050c.setVisibility(0);
        this.f61051d.setText(this.f61054g.getInviteCode());
        Bitmap bitmapM4417d = C2980e.m4417d(this.f61054g.getInviteCode(), (int) C6514d.m23592a(getContext(), 146.0f));
        if (bitmapM4417d != null) {
            this.f61048a.setImageBitmap(bitmapM4417d);
        }
        this.f61050c.setVisibility(8);
    }

    /* renamed from: f */
    public final void m66301f() {
        this.f61049b.setText(this.f61053f.getString(C8207R.string.something_xuexitong_users));
        this.f61049b.setOnClickListener(new ViewOnClickListenerC17107a());
        this.f61051d.setOnLongClickListener(new ViewOnLongClickListenerC17108b());
        this.f61055h.setOnClickListener(new ViewOnClickListenerC17109c());
        if (C26117w.m106865q(this.f61054g.getInviteCode())) {
            this.f61054g.setInviteCode("");
        }
        m66299d();
    }

    public void setOnViewClickListener(InterfaceC17110d clickListener) {
        this.f61056i = clickListener;
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        if (visibility == 0) {
            m66299d();
        }
        super.setVisibility(visibility);
    }

    public void settingQrcodeView(UserProfile userProfile) {
        if (userProfile == null) {
            return;
        }
        this.f61054g = userProfile;
        m66301f();
    }

    /* renamed from: g */
    public void m66302g(long time) {
    }
}
