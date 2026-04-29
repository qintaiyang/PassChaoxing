package p883qf;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import bi.C2980e;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: qf.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DialogC39284e extends Dialog {

    /* renamed from: a */
    public Context f142812a;

    /* renamed from: b */
    public TextView f142813b;

    /* renamed from: c */
    public ImageView f142814c;

    /* renamed from: d */
    public View f142815d;

    /* renamed from: e */
    public TextView f142816e;

    /* renamed from: f */
    public View f142817f;

    /* renamed from: g */
    public ImageView f142818g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: qf.e$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DialogC39284e.this.m159892h();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: qf.e$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DialogC39284e.this.m159893i();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: qf.e$c */
    public class c implements View.OnLongClickListener {
        public c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            C26117w.m106850b(DialogC39284e.this.f142812a, DialogC39284e.this.f142813b.getText().toString());
            C6518a.m23606k(DialogC39284e.this.f142812a, "邀请码已复制到粘贴板").m23623s();
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public DialogC39284e(Context context) {
        super(context, C8207R.style.customer_dialog);
        this.f142812a = context;
        m159895k();
    }

    /* renamed from: j */
    public final void m159894j() {
        ((Button) findViewById(C8207R.id.btnShare)).setOnClickListener(new a());
        ((TextView) findViewById(C8207R.id.tvScanHint)).setOnClickListener(new b());
        this.f142813b.setOnLongClickListener(new c());
        this.f142818g.setOnClickListener(new View.OnClickListener() { // from class: qf.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC39284e.m159885a(this.f142811a, view);
            }
        });
    }

    /* renamed from: k */
    public final void m159895k() {
        super.setContentView(C8207R.layout.dialog_qrcode_view);
        this.f142813b = (TextView) findViewById(C8207R.id.tvInvitCode);
        this.f142814c = (ImageView) findViewById(C8207R.id.ivQRCode);
        View viewFindViewById = findViewById(C8207R.id.rl_class_name);
        this.f142815d = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f142816e = (TextView) findViewById(C8207R.id.tvCourseName);
        View viewFindViewById2 = findViewById(C8207R.id.ivForward);
        this.f142817f = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f142818g = (ImageView) findViewById(C8207R.id.iv_copy);
        m159894j();
    }

    /* renamed from: a */
    public static /* synthetic */ void m159885a(DialogC39284e dialogC39284e, View view) {
        dialogC39284e.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C26117w.m106850b(dialogC39284e.f142812a, dialogC39284e.f142813b.getText().toString().trim());
        C6518a.m23606k(dialogC39284e.f142812a, "邀请码已复制到粘贴板").m23623s();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: g */
    public void m159891g(String folderName, String inviteCode, String url) {
        if (!C26117w.m106865q(folderName)) {
            this.f142816e.setText(folderName);
            this.f142816e.setVisibility(0);
        } else {
            this.f142816e.setVisibility(8);
        }
        if (!C26117w.m106865q(inviteCode)) {
            this.f142813b.setText("  " + inviteCode);
        }
        if (C26117w.m106865q(url)) {
            C6518a.m23606k(getContext(), "邀请码获取失败了").m23623s();
            return;
        }
        Bitmap bitmapM4418e = C2980e.m4418e(url, (int) C6514d.m23592a(getContext(), 182.0f));
        if (bitmapM4418e != null) {
            this.f142814c.setImageBitmap(bitmapM4418e);
        }
    }

    /* renamed from: f */
    public void m159890f(boolean canGotoUserInfoActivity) {
    }

    /* renamed from: h */
    public final void m159892h() {
    }

    /* renamed from: i */
    public final void m159893i() {
    }
}
