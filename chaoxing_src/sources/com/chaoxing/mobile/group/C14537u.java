package com.chaoxing.mobile.group;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.widget.ChaoXingScoreRatingBar;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14537u {

    /* renamed from: a */
    public PopupWindow f50228a;

    /* renamed from: b */
    public EditText f50229b;

    /* renamed from: f */
    public TextView f50233f;

    /* renamed from: h */
    public TextView f50235h;

    /* renamed from: i */
    public ChaoXingScoreRatingBar f50236i;

    /* renamed from: k */
    public f f50238k;

    /* renamed from: c */
    public int f50230c = 100;

    /* renamed from: d */
    public int f50231d = 0;

    /* renamed from: e */
    public Handler f50232e = new Handler();

    /* renamed from: g */
    public int f50234g = 0;

    /* renamed from: j */
    public View.OnTouchListener f50237j = new d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.u$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;

        public a(final Context val$context) {
            this.val$context = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C26119y.m106951u0(this.val$context, C14537u.this.f50229b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.u$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.u$c */
    public class c implements TextWatcher {

        /* renamed from: a */
        public final /* synthetic */ Context f50240a;

        public c(final Context val$context) {
            this.f50240a = val$context;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
        @Override // android.text.TextWatcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onTextChanged(CharSequence s11, int start, int before, int count) throws NumberFormatException {
            boolean z11;
            String string = s11.toString();
            if (C26117w.m106867s(string)) {
                C14537u.this.f50229b.setText("0");
                C14537u.this.m56078m(0);
                return;
            }
            if (string.startsWith("0")) {
                z11 = true;
                if (string.length() <= 1) {
                    z11 = false;
                }
            }
            if (!string.equalsIgnoreCase(Constants.ACCEPT_TIME_SEPARATOR_SERVER) && !string.equalsIgnoreCase("+")) {
                int i11 = Integer.parseInt(string);
                C14537u.this.f50233f.setVisibility(8);
                if (i11 > C14537u.this.f50230c) {
                    C14537u c14537u = C14537u.this;
                    c14537u.m56078m(c14537u.f50230c);
                    C14537u.this.f50229b.setText(C14537u.this.f50230c + "");
                    C14537u.this.f50233f.setText(this.f50240a.getString(C8207R.string.topiclist_markscore_tag1) + C14537u.this.f50230c + this.f50240a.getString(C8207R.string.topiclist_markscore_tag2));
                    C14537u.this.f50233f.setVisibility(0);
                } else if (i11 < C14537u.this.f50231d) {
                    C14537u c14537u2 = C14537u.this;
                    c14537u2.m56078m(c14537u2.f50231d);
                    C14537u.this.f50229b.setText(C14537u.this.f50231d + "");
                    C14537u.this.f50233f.setText(this.f50240a.getString(C8207R.string.topiclist_markscore_tag3));
                    C14537u.this.f50233f.setVisibility(0);
                }
                if (z11) {
                    C14537u.this.m56078m(i11);
                    C14537u.this.f50229b.setText(i11 + "");
                } else {
                    C14537u.this.m56078m(i11);
                }
                Editable text = C14537u.this.f50229b.getText();
                Selection.setSelection(text, text.length());
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.u$d */
    public class d implements View.OnTouchListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.u$d$a */
        public class a implements ChaoXingScoreRatingBar.InterfaceC15968a {
            public a() {
            }

            @Override // com.chaoxing.mobile.group.widget.ChaoXingScoreRatingBar.InterfaceC15968a
            /* renamed from: a */
            public void mo56082a(int progress) {
                if (C14537u.this.f50229b != null) {
                    C14537u.this.f50229b.setText(progress + "");
                }
            }
        }

        public d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            C14537u.this.f50236i.setOnProgressChangeListener(new a());
            return C14537u.this.f50236i.onTouchEvent(motionEvent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.u$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final Context f50244a;

        public e(Context context) {
            this.f50244a = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.rlReduce) {
                int i11 = Integer.parseInt(C14537u.this.f50229b.getText().toString()) - 1;
                C14537u.this.f50229b.setText(i11 + "");
                if (C14537u.this.f50236i != null && i11 >= 0) {
                    C14537u.this.m56078m(i11);
                }
            } else if (id2 == C8207R.id.rlAdd) {
                int i12 = Integer.parseInt(C14537u.this.f50229b.getText().toString()) + 1;
                C14537u.this.f50229b.setText(i12 + "");
                if (C14537u.this.f50236i != null && i12 >= 0) {
                    C14537u.this.m56078m(i12);
                }
            } else if (id2 == C8207R.id.tvCancel) {
                C14537u.this.m56073h(this.f50244a);
            } else if (id2 == C8207R.id.tvSure) {
                if (C14537u.this.f50238k != null) {
                    C14537u.this.f50238k.mo49484a(Integer.parseInt(C14537u.this.f50229b.getText().toString()));
                }
                C14537u.this.m56073h(this.f50244a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.u$f */
    public interface f {
        /* renamed from: a */
        void mo49484a(int sore);
    }

    /* renamed from: j */
    public void m56075j(double initScore) {
        this.f50234g = (int) initScore;
    }

    /* renamed from: k */
    public void m56076k(float min, float max) {
        this.f50230c = (int) max;
        this.f50231d = (int) min;
    }

    /* renamed from: h */
    public void m56073h(Context context) {
        if (context != null) {
            C26119y.m106911a0(context, this.f50229b);
        }
        PopupWindow popupWindow = this.f50228a;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    /* renamed from: i */
    public void m56074i(View view, final Context context, String showTitle) {
        ChaoXingScoreRatingBar chaoXingScoreRatingBar = (ChaoXingScoreRatingBar) view.findViewById(C8207R.id.srv_ratable);
        this.f50236i = chaoXingScoreRatingBar;
        chaoXingScoreRatingBar.setMax(this.f50230c);
        if (this.f50230c > 100) {
            this.f50236i.setVisibility(8);
        } else {
            this.f50236i.setVisibility(0);
        }
        this.f50235h = (TextView) view.findViewById(C8207R.id.tv_title);
        if (C26117w.m106865q(showTitle)) {
            this.f50235h.setVisibility(8);
        } else {
            this.f50235h.setVisibility(0);
            this.f50235h.setText(showTitle);
        }
        view.setOnClickListener(new b());
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C8207R.id.rlReduce);
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(C8207R.id.rlAdd);
        TextView textView = (TextView) view.findViewById(C8207R.id.tvCancel);
        TextView textView2 = (TextView) view.findViewById(C8207R.id.tvSure);
        this.f50229b = (EditText) view.findViewById(C8207R.id.etScore);
        TextView textView3 = (TextView) view.findViewById(C8207R.id.tvMessage);
        this.f50233f = textView3;
        textView3.setVisibility(8);
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            relativeLayout.setOnClickListener(new e(applicationContext));
            relativeLayout2.setOnClickListener(new e(applicationContext));
            textView.setOnClickListener(new e(applicationContext));
            textView2.setOnClickListener(new e(applicationContext));
        }
        this.f50229b.setText(this.f50234g + "");
        m56078m(this.f50234g);
        Editable text = this.f50229b.getText();
        Selection.setSelection(text, text.length());
        this.f50229b.addTextChangedListener(new c(context));
        this.f50236i.setOnTouchListener(this.f50237j);
    }

    /* renamed from: l */
    public void m56077l(f onClickListener) {
        this.f50238k = onClickListener;
    }

    /* renamed from: m */
    public final void m56078m(int num) {
        ChaoXingScoreRatingBar chaoXingScoreRatingBar = this.f50236i;
        if (chaoXingScoreRatingBar != null) {
            chaoXingScoreRatingBar.setOnProgressChangeListener(null);
            this.f50236i.setProgress(num);
        }
    }

    /* renamed from: p */
    public void m56081p(View parent, final Context context, boolean isCourseGroups) {
        Resources resources;
        int i11;
        if (isCourseGroups) {
            resources = context.getResources();
            i11 = C8207R.string.topic_course_rate;
        } else {
            resources = context.getResources();
            i11 = C8207R.string.topic_rate;
        }
        m56080o(parent, context, resources.getString(i11));
    }

    /* renamed from: n */
    public void m56079n(View parent, final Context context) {
        m56080o(parent, context, context.getResources().getString(C8207R.string.topic_rate));
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: o */
    public void m56080o(View parent, final Context context, String showTitle) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.layout_mark_score, (ViewGroup) null);
        m56074i(viewInflate, context, showTitle);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        this.f50228a = popupWindow;
        popupWindow.setOutsideTouchable(true);
        this.f50228a.setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        this.f50228a.setSoftInputMode(1);
        this.f50228a.setSoftInputMode(16);
        this.f50228a.showAtLocation(parent, 17, 0, 0);
        C6778g.m24682d().m24684b(this.f50228a);
        this.f50232e.postDelayed(new a(context), 200L);
    }
}
