package com.fanzhou.scholarship.p293ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.scholarship.document.C25893a;
import com.fanzhou.util.C26109o;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fanzhou.widget.Switch;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cw.C32308d;
import java.net.URLEncoder;
import org.json.JSONObject;
import p1100xv.C41488a;
import p1119yd.C41628a;
import p1161zl.C41948a;
import p556ew.C32910b;
import p678j9.C35095f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BookDocumentTransfer extends DefaultActivity implements View.OnClickListener, TextView.OnEditorActionListener, CompoundButton.OnCheckedChangeListener {

    /* renamed from: x */
    public static String f99140x = "fbf.email";

    /* renamed from: y */
    public static String f99141y = "fbf.bookname";

    /* renamed from: b */
    public EditText f99143b;

    /* renamed from: c */
    public EditText f99144c;

    /* renamed from: d */
    public EditText f99145d;

    /* renamed from: e */
    public TextView f99146e;

    /* renamed from: f */
    public TextView f99147f;

    /* renamed from: g */
    public TextView f99148g;

    /* renamed from: h */
    public TextView f99149h;

    /* renamed from: i */
    public LinearLayout f99150i;

    /* renamed from: j */
    public LinearLayout f99151j;

    /* renamed from: k */
    public LinearLayout f99152k;

    /* renamed from: l */
    public Button f99153l;

    /* renamed from: m */
    public Button f99154m;

    /* renamed from: n */
    public Switch f99155n;

    /* renamed from: o */
    public String f99156o;

    /* renamed from: p */
    public String f99157p;

    /* renamed from: r */
    public InputMethodManager f99159r;

    /* renamed from: s */
    public ProgressDialog f99160s;

    /* renamed from: t */
    public HandlerC25913d f99161t;

    /* renamed from: u */
    public GestureDetector f99162u;

    /* renamed from: v */
    public boolean f99163v;

    /* renamed from: w */
    public C26023n f99164w;

    /* renamed from: a */
    public String f99142a = C32308d.f124834t0;

    /* renamed from: q */
    public boolean f99158q = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.BookDocumentTransfer$a */
    public class DialogInterfaceOnDismissListenerC25910a implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC25910a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            BookDocumentTransfer.this.f99164w.m106266c();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.BookDocumentTransfer$b */
    public class C25911b extends GestureDetectorOnGestureListenerC26105k {
        public C25911b(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: g */
        public void mo43977g() {
            BookDocumentTransfer.this.m105859i5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.BookDocumentTransfer$c */
    public class C25912c extends Thread {
        final /* synthetic */ String val$email;
        final /* synthetic */ String val$endPage;
        final /* synthetic */ String val$startPage;
        final /* synthetic */ String val$verifyCode;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.fanzhou.scholarship.ui.BookDocumentTransfer$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                BookDocumentTransfer.this.isFinishing();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C25912c(final String val$email, final String val$startPage, final String val$endPage, final String val$verifyCode) {
            this.val$email = val$email;
            this.val$startPage = val$startPage;
            this.val$endPage = val$endPage;
            this.val$verifyCode = val$verifyCode;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (!C6782k.m24737l(this.val$email)) {
                C25893a c25893aM105864q5 = BookDocumentTransfer.this.m105864q5(this.val$email);
                if (c25893aM105864q5 != null && c25893aM105864q5.m105746a() == 0) {
                    C6518a.m23606k(BookDocumentTransfer.this, c25893aM105864q5.m105747b()).m23623s();
                    BookDocumentTransfer.this.f99160s.dismiss();
                    return;
                }
                BookDocumentTransfer bookDocumentTransfer = BookDocumentTransfer.this;
                bookDocumentTransfer.f99157p = C32910b.m133812l(bookDocumentTransfer.getIntent().getStringExtra(C41948a.a.f152335q));
                if (C6782k.m24737l(BookDocumentTransfer.this.f99157p)) {
                    BookDocumentTransfer.this.f99161t.obtainMessage(2, "获取文献传递地址失败").sendToTarget();
                    BookDocumentTransfer.this.f99160s.dismiss();
                    return;
                } else {
                    BookDocumentTransfer.this.f99163v = !TextUtils.isEmpty(BookDocumentTransfer.m105857f5(r0.f99157p));
                    if (BookDocumentTransfer.this.f99163v) {
                        BookDocumentTransfer.this.f99161t.post(new a());
                    }
                }
            }
            String strM105858g5 = BookDocumentTransfer.m105858g5(BookDocumentTransfer.this.f99157p, this.val$email);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strM105858g5);
            BookDocumentTransfer bookDocumentTransfer2 = BookDocumentTransfer.this;
            sb2.append(String.format(bookDocumentTransfer2.f99142a, this.val$startPage, this.val$endPage, Integer.valueOf(bookDocumentTransfer2.f99158q ? 1 : 0), this.val$verifyCode));
            C25893a c25893aM133802b = C32910b.m133802b(sb2.toString());
            int iM105746a = c25893aM133802b.m105746a();
            if (iM105746a == 0 || iM105746a == 1) {
                BookDocumentTransfer.this.f99161t.obtainMessage(1, c25893aM133802b.m105747b()).sendToTarget();
            } else {
                BookDocumentTransfer.this.f99161t.obtainMessage(2, c25893aM133802b.m105747b()).sendToTarget();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.BookDocumentTransfer$d */
    public class HandlerC25913d extends Handler {
        private static final int TRANSFER_ERROR = 2;
        private static final int TRANSFER_OK = 1;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC25913d() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 1) {
                if (i11 == 2) {
                    BookDocumentTransfer.this.f99160s.dismiss();
                    BookDocumentTransfer.this.m105862l5((String) msg.obj);
                }
            } else {
                BookDocumentTransfer.this.f99160s.dismiss();
                BookDocumentTransfer.this.m105862l5((String) msg.obj);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) throws NumberFormatException {
        if (actionId == 3 || actionId == 6 || actionId == 5 || (event != null && event.getAction() == 1 && event.getKeyCode() == 66)) {
            m105861h5();
        }
        return true;
    }

    /* renamed from: f5 */
    public static String m105857f5(String url) {
        return C41488a.m167905e(url, f99140x, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i5 */
    public void m105859i5() {
        if (!C6782k.m24737l(this.f99157p)) {
            Intent intent = new Intent();
            intent.putExtra("transferUrl", this.f99157p);
            setResult(-1, intent);
        }
        finish();
    }

    private void initView() {
        TextView textView = (TextView) findViewById(C25727R.id.tvTitle);
        this.f99147f = textView;
        textView.setText("文献传递");
        this.f99150i = (LinearLayout) findViewById(C25727R.id.startPage);
        this.f99151j = (LinearLayout) findViewById(C25727R.id.endPage);
        TextView textView2 = (TextView) this.f99150i.findViewById(C25727R.id.labelInfo);
        this.f99148g = textView2;
        textView2.setText("起始页");
        this.f99143b = (EditText) this.f99150i.findViewById(C25727R.id.editInfo);
        TextView textView3 = (TextView) this.f99151j.findViewById(C25727R.id.labelInfo);
        this.f99149h = textView3;
        textView3.setText("结束页");
        this.f99144c = (EditText) this.f99151j.findViewById(C25727R.id.editInfo);
        Switch r02 = (Switch) findViewById(C25727R.id.swh_select);
        this.f99155n = r02;
        r02.setChecked(false);
        this.f99155n.setOnCheckedChangeListener(this);
        Button button = (Button) findViewById(C25727R.id.btnSubmit);
        this.f99153l = button;
        button.setVisibility(0);
        this.f99154m = (Button) findViewById(C25727R.id.btnBack);
        this.f99146e = (TextView) findViewById(C25727R.id.tvPageNumNotice);
        this.f99154m.setOnClickListener(this);
        this.f99153l.setOnClickListener(this);
        this.f99144c.setImeOptions(3);
        this.f99144c.setOnEditorActionListener(this);
        this.f99152k = (LinearLayout) findViewById(C25727R.id.vEmailGroup);
        this.f99145d = (EditText) findViewById(C25727R.id.etEmail);
        C26023n c26023n = new C26023n();
        this.f99164w = c26023n;
        c26023n.m106268e(this);
    }

    /* renamed from: j5 */
    private void m105860j5() {
        this.f99162u = new GestureDetector(this, new C25911b(this));
    }

    /* renamed from: h5 */
    public final void m105861h5() throws NumberFormatException {
        String string = this.f99143b.getText().toString();
        String string2 = this.f99144c.getText().toString();
        String strM106265b = this.f99164w.m106265b();
        String strValueOf = String.valueOf(this.f99145d.getText());
        if (!C26109o.m106681a(strValueOf)) {
            C6518a.m23605j(this, C25727R.string.please_input_your_email_correctly).m23623s();
            return;
        }
        if (string.equals("") || string2.equals("")) {
            C6518a.m23606k(this, "请输入起始页和结束页").m23623s();
            return;
        }
        int i11 = Integer.parseInt(string);
        int i12 = Integer.parseInt(string2);
        int i13 = i12 - i11;
        if (i13 > 50) {
            C6518a.m23606k(this, "传递页数不能大于50").m23623s();
            return;
        }
        if (i13 < 1) {
            C6518a.m23606k(this, "传递页数不能小于1").m23623s();
            return;
        }
        String str = this.f99156o;
        if (str == null || str.equals("")) {
            C6518a.m23606k(this, "图书页码初始化失败").m23623s();
            return;
        }
        int i14 = Integer.parseInt(this.f99156o);
        if (i11 > i14 || i12 > i14) {
            C6518a.m23606k(this, String.format("页码无效，本书共有%d页", Integer.valueOf(i14))).m23623s();
            return;
        }
        if (TextUtils.isEmpty(strM106265b)) {
            C6518a.m23606k(this, "请输入验证码").m23623s();
            return;
        }
        C6335d.m22919d().mo22909i("Book", "switchOn ：" + this.f99158q);
        m105863n5(string, string2, strValueOf, strM106265b);
    }

    /* renamed from: l5 */
    public final void m105862l5(String msg) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(msg);
        customerDialog.m24867L(C25727R.string.ok_button, null);
        customerDialog.show();
    }

    /* renamed from: n5 */
    public void m105863n5(final String startPage, final String endPage, final String email, final String verifyCode) {
        this.f99160s.setMessage("正在进行文献传递…");
        this.f99160s.show();
        C6778g.m24682d().m24683a(this.f99160s);
        new C25912c(email, startPage, endPage, verifyCode).start();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        if (isChecked) {
            this.f99158q = true;
        } else {
            this.f99158q = false;
        }
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent event) {
        this.f99162u.onTouchEvent(event);
        return super.onTouchEvent(event);
    }

    /* renamed from: q5 */
    public C25893a m105864q5(String email) {
        C25893a c25893a = new C25893a();
        try {
            JSONObject jSONObject = new JSONObject(C35095f.m139230l(String.format(C32308d.f124771C0, URLEncoder.encode(email, "UTF-8"))).m139277n().m139179k());
            c25893a.m105748c(jSONObject.optInt("result"));
            c25893a.m105749d(jSONObject.optString("errorMsg"));
            return c25893a;
        } catch (Exception e11) {
            e11.printStackTrace();
            c25893a.m105749d(C41628a.m168537a(e11));
            return c25893a;
        }
    }

    /* renamed from: g5 */
    public static String m105858g5(String url, String email) {
        int iIndexOf;
        if (!C6782k.m24737l(url) && (iIndexOf = url.indexOf(f99141y)) > 0) {
            return C32308d.f124824o0 + url.substring(iIndexOf);
        }
        return "";
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m105859i5();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws NumberFormatException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C25727R.id.btnSubmit) {
            m105861h5();
        } else if (id2 == C25727R.id.btnBack) {
            this.f99160s.dismiss();
            m105859i5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String strM105857f5;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.book_detail_transfer);
        initView();
        m105860j5();
        this.f99161t = new HandlerC25913d();
        this.f99159r = (InputMethodManager) getSystemService("input_method");
        ProgressDialog progressDialog = new ProgressDialog(this);
        this.f99160s = progressDialog;
        progressDialog.setCancelable(true);
        this.f99160s.setOnDismissListener(new DialogInterfaceOnDismissListenerC25910a());
        this.f99156o = getIntent().getStringExtra("pageNum");
        String stringExtra = getIntent().getStringExtra("transferUrl");
        this.f99157p = stringExtra;
        if (!C6782k.m24737l(stringExtra)) {
            strM105857f5 = m105857f5(this.f99157p);
        } else {
            strM105857f5 = null;
        }
        boolean zIsEmpty = TextUtils.isEmpty(strM105857f5);
        this.f99163v = !zIsEmpty;
        if (!zIsEmpty) {
            this.f99145d.setText(strM105857f5);
        } else {
            this.f99145d.setText(AccountManager.m97946E().m97969F().getEmail());
        }
        this.f99146e.setText(getString(C25727R.string.transmit_pagenum_notice, this.f99156o));
        this.f99143b.requestFocus();
        this.f99159r.showSoftInput(this.f99143b, 0);
        this.f99164w.m106266c();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
