package com.huawei.hms.hmsscankit;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.huawei.hms.scankit.C27555R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hmsscankit.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DialogInterfaceC27480a implements DialogInterface {

    /* renamed from: a */
    private final Context f103392a;

    /* renamed from: b */
    private final CharSequence f103393b;

    /* renamed from: c */
    private final CharSequence f103394c;

    /* renamed from: d */
    private final String f103395d;

    /* renamed from: e */
    private final String f103396e;

    /* renamed from: f */
    private final int f103397f;

    /* renamed from: g */
    private final int f103398g;

    /* renamed from: h */
    private final int f103399h;

    /* renamed from: i */
    private final int f103400i;

    /* renamed from: j */
    private final boolean f103401j;

    /* renamed from: k */
    private final int f103402k;

    /* renamed from: l */
    private final DialogInterface.OnClickListener f103403l;

    /* renamed from: m */
    private final DialogInterface.OnClickListener f103404m;

    /* renamed from: n */
    private AlertDialog f103405n;

    /* renamed from: o */
    TextView f103406o;

    /* renamed from: p */
    TextView f103407p;

    /* renamed from: q */
    TextView f103408q;

    /* renamed from: r */
    TextView f103409r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.hmsscankit.a$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (DialogInterfaceC27480a.this.f103404m != null) {
                DialogInterfaceC27480a.this.f103404m.onClick(DialogInterfaceC27480a.this, -2);
            }
            DialogInterfaceC27480a.this.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.hmsscankit.a$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (DialogInterfaceC27480a.this.f103403l != null) {
                DialogInterfaceC27480a.this.f103403l.onClick(DialogInterfaceC27480a.this, -1);
            }
            DialogInterfaceC27480a.this.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.hmsscankit.a$c */
    public static class c {

        /* renamed from: a */
        private final Context f103412a;

        /* renamed from: b */
        private CharSequence f103413b;

        /* renamed from: c */
        private CharSequence f103414c;

        /* renamed from: d */
        private String f103415d;

        /* renamed from: e */
        private String f103416e;

        /* renamed from: f */
        private int f103417f;

        /* renamed from: g */
        private int f103418g;

        /* renamed from: h */
        private int f103419h;

        /* renamed from: i */
        private int f103420i;

        /* renamed from: j */
        private boolean f103421j = true;

        /* renamed from: k */
        private int f103422k = 80;

        /* renamed from: l */
        private DialogInterface.OnClickListener f103423l;

        /* renamed from: m */
        private DialogInterface.OnClickListener f103424m;

        /* renamed from: a */
        public c m110575a(CharSequence charSequence) {
            this.f103414c = charSequence;
            return this;
        }

        /* renamed from: b */
        public c m110578b(CharSequence charSequence) {
            this.f103413b = charSequence;
            return this;
        }

        public c(Context context) {
            this.f103412a = context;
        }

        /* renamed from: a */
        public c m110576a(String str, DialogInterface.OnClickListener onClickListener) {
            this.f103415d = str;
            this.f103424m = onClickListener;
            return this;
        }

        /* renamed from: b */
        public c m110579b(String str, DialogInterface.OnClickListener onClickListener) {
            this.f103416e = str;
            this.f103423l = onClickListener;
            return this;
        }

        /* renamed from: a */
        public DialogInterfaceC27480a m110577a() {
            return new DialogInterfaceC27480a(this, null);
        }
    }

    public /* synthetic */ DialogInterfaceC27480a(c cVar, a aVar) {
        this(cVar);
    }

    private DialogInterfaceC27480a(c cVar) {
        this.f103392a = cVar.f103412a;
        this.f103393b = cVar.f103413b;
        this.f103394c = cVar.f103414c;
        this.f103395d = cVar.f103416e;
        this.f103396e = cVar.f103415d;
        this.f103397f = cVar.f103417f;
        this.f103398g = cVar.f103418g;
        this.f103399h = cVar.f103420i;
        this.f103400i = cVar.f103419h;
        this.f103401j = cVar.f103421j;
        this.f103402k = cVar.f103422k;
        this.f103403l = cVar.f103423l;
        this.f103404m = cVar.f103424m;
        m110558a();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: a */
    private void m110558a() {
        if (this.f103392a != null) {
            this.f103405n = new AlertDialog.Builder(this.f103392a, C27555R.style.BottomFullDialogStyle).create();
            View viewInflate = LayoutInflater.from(this.f103392a).inflate(C27555R.layout.scankit_dialog_custom, (ViewGroup) null);
            Window window = this.f103405n.getWindow();
            if (window != null) {
                window.setGravity(this.f103402k);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.y = 16;
                window.setAttributes(attributes);
            }
            this.f103406o = (TextView) viewInflate.findViewById(C27555R.id.dialog_title);
            this.f103407p = (TextView) viewInflate.findViewById(C27555R.id.dialog_message);
            this.f103408q = (TextView) viewInflate.findViewById(C27555R.id.dialog_negative);
            this.f103409r = (TextView) viewInflate.findViewById(C27555R.id.dialog_positive);
            this.f103405n.setView(viewInflate);
            CharSequence charSequence = this.f103393b;
            if (charSequence != null) {
                this.f103406o.setText(charSequence);
            }
            this.f103405n.setCanceledOnTouchOutside(false);
            this.f103406o.setMovementMethod(LinkMovementMethod.getInstance());
            this.f103407p.setMovementMethod(LinkMovementMethod.getInstance());
            this.f103407p.setText(this.f103394c);
            m110560b();
        }
    }

    /* renamed from: b */
    private void m110560b() {
        this.f103408q.setText(this.f103396e);
        int i11 = this.f103400i;
        if (i11 != 0) {
            this.f103408q.setTextColor(i11);
        }
        this.f103408q.setOnClickListener(new a());
        if (TextUtils.isEmpty(this.f103396e)) {
            this.f103408q.setVisibility(8);
        } else {
            this.f103408q.setVisibility(0);
        }
        this.f103409r.setText(this.f103395d);
        int i12 = this.f103399h;
        if (i12 != 0) {
            this.f103409r.setTextColor(i12);
        }
        this.f103409r.setOnClickListener(new b());
        if (TextUtils.isEmpty(this.f103395d)) {
            this.f103409r.setVisibility(8);
        } else {
            this.f103409r.setVisibility(0);
        }
        this.f103405n.setCancelable(this.f103401j);
    }

    /* renamed from: c */
    public void m110561c() {
        AlertDialog alertDialog = this.f103405n;
        if (alertDialog != null) {
            alertDialog.show();
        }
    }

    @Override // android.content.DialogInterface
    public void cancel() {
        AlertDialog alertDialog = this.f103405n;
        if (alertDialog != null) {
            alertDialog.cancel();
        }
    }

    @Override // android.content.DialogInterface
    public void dismiss() {
        AlertDialog alertDialog = this.f103405n;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.f103405n.dismiss();
    }
}
