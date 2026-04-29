package com.fanzhou.scholarship.p293ui;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.dao.C6619i;
import com.chaoxing.core.util.C6773b;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.pathserver.AbstractHandlerC23484a;
import com.chaoxing.pathserver.PathRequestActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.document.SearchResultInfo;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26109o;
import com.fanzhou.util.C26112r;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import cw.C32307c;
import cw.C32308d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import mm.C37784b;
import p1100xv.C41488a;
import p1161zl.C41948a;
import p556ew.C32910b;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SearchThesisActivity extends SearchResultsActivity {

    /* renamed from: A1 */
    public static final int f99706A1 = 1026561;

    /* renamed from: B1 */
    public static String f99707B1 = "fbf.email";

    /* renamed from: t1 */
    public AbstractHandlerC23484a f99708t1;

    /* renamed from: u1 */
    public String f99709u1;

    /* renamed from: v1 */
    public String f99710v1;

    /* renamed from: w1 */
    public InterfaceC6834g f99711w1;

    /* renamed from: x1 */
    public String f99712x1 = C37784b.m155439e();

    /* renamed from: y1 */
    public boolean f99713y1;

    /* renamed from: z1 */
    public C26023n f99714z1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.SearchThesisActivity$a */
    public class DialogInterfaceOnClickListenerC26002a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EditText f99715a;

        public DialogInterfaceOnClickListenerC26002a(final EditText val$etEmail) {
            this.f99715a = val$etEmail;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            String strM106265b = SearchThesisActivity.this.f99714z1.m106265b();
            String string = this.f99715a.getText().toString();
            if (!C26109o.m106681a(string)) {
                C6518a.m23605j(SearchThesisActivity.this, C25727R.string.please_input_your_email_correctly).m23623s();
            } else if (TextUtils.isEmpty(strM106265b)) {
                C6518a.m23606k(SearchThesisActivity.this, "请输入验证码").m23623s();
            } else {
                SearchThesisActivity.this.m106196P5(string, strM106265b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.SearchThesisActivity$b */
    public class C26003b extends Thread {
        final /* synthetic */ String val$email;
        final /* synthetic */ String val$verifyCode;

        public C26003b(final String val$email, final String val$verifyCode) {
            this.val$email = val$email;
            this.val$verifyCode = val$verifyCode;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            String str = SearchThesisActivity.this.f99710v1 + (SearchThesisActivity.this.m106179f5() + 1) + "&jpagesize=1";
            SearchThesisActivity searchThesisActivity = SearchThesisActivity.this;
            searchThesisActivity.m106175E5(searchThesisActivity.f99709u1, this.val$email, str, this.val$verifyCode);
        }
    }

    /* renamed from: K5 */
    private boolean m106193K5(String url) throws NumberFormatException {
        try {
            Uri uri = Uri.parse(url);
            String queryParameter = uri.getQueryParameter("ssid");
            int i11 = Integer.parseInt(uri.getQueryParameter("usestyle"));
            if (TextUtils.isEmpty(queryParameter)) {
                return false;
            }
            if (i11 == 2 && this.f99711w1.isExist(queryParameter)) {
                Activity parent = getParent();
                if (parent == null) {
                    parent = this;
                }
                C6773b.m24663b(parent, "这本书已经存在!");
                return false;
            }
            try {
                Intent intent = new Intent();
                intent.setFlags(1073741824);
                intent.setClass(this, PathRequestActivity.class);
                intent.putExtra("bookProtocal", url);
                intent.putExtra(C41199a.f149530c, C32307c.m131657h().m131669m());
                intent.putExtra("uniqueId", this.f99712x1);
                startActivityForResult(intent, 1026561);
                return true;
            } catch (ActivityNotFoundException unused) {
                return true;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: J5 */
    private String m106192J5(String url) {
        return C41488a.m167905e(url, f99707B1, "");
    }

    /* renamed from: L5 */
    private void m106194L5(String url) throws NumberFormatException {
        if (!url.startsWith(C32308d.f124808g0)) {
            if (url.contains(C32308d.f124816k0)) {
                String strM167905e = C41488a.m167905e(url, C41948a.c.f152355i, "");
                Intent intent = new Intent(this, (Class<?>) LoadingJournalActivity.class);
                intent.putExtra(C41948a.c.f152355i, strM167905e);
                startActivityForResult(intent, 3);
                return;
            }
            return;
        }
        int iIndexOf = url.indexOf("book://");
        if (iIndexOf > -1) {
            m106193K5(url.substring(iIndexOf));
            return;
        }
        String strSubstring = url.substring(url.indexOf("readurl=") + 8);
        Intent intent2 = new Intent(this, (Class<?>) ReadOnlinePdf.class);
        intent2.putExtra("url", strSubstring);
        startActivityForResult(intent2, 2);
    }

    /* renamed from: O5 */
    private void m106195O5() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        View viewInflate = LayoutInflater.from(this).inflate(C25727R.layout.document_transfer, (ViewGroup) null);
        EditText editText = (EditText) viewInflate.findViewById(C25727R.id.etEmail);
        EditText editText2 = (EditText) viewInflate.findViewById(C25727R.id.etVerifyCode);
        C26023n c26023n = new C26023n();
        this.f99714z1 = c26023n;
        c26023n.m106269f(viewInflate);
        String email = AccountManager.m97946E().m97969F().getEmail();
        if ((email == null || email.trim().length() == 0) && !C6782k.m24737l(this.f99709u1)) {
            email = m106192J5(this.f99709u1);
        }
        boolean zIsEmpty = TextUtils.isEmpty(email);
        this.f99713y1 = !zIsEmpty;
        if (zIsEmpty) {
            editText.setText("");
        } else {
            editText.setText(email);
        }
        customerDialog.m24870i(viewInflate);
        customerDialog.m24867L(C25727R.string.submit, new DialogInterfaceOnClickListenerC26002a(editText)).m24862G(C25727R.string.cancel, null);
        customerDialog.show();
        this.f99714z1.m106266c();
        if (editText.length() == 0) {
            editText.requestFocus();
        } else {
            editText2.requestFocus();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P5 */
    public void m106196P5(final String email, final String verifyCode) {
        this.f99635N.setMessage(getString(C25727R.string.transmiting));
        this.f99635N.show();
        C6778g.m24682d().m24683a(this.f99635N);
        new C26003b(email, verifyCode).start();
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: e5 */
    public ArrayList<Map<String, Object>> mo105914e5() {
        ArrayList<Map<String, Object>> arrayList = new ArrayList<>();
        this.f99632K = C32910b.m133796M(this.f99710v1 + this.f99634M, arrayList);
        String strM106670c = C26107m.m106670c(this.f99688p1, "GBK");
        C26107m.m106675h(String.format(C32308d.f124811i, C32308d.f124801d, 16, strM106670c, strM106670c) + this.f99632K);
        return arrayList;
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: j5 */
    public void mo106135j5(SearchResultInfo searchResultInfo) {
        if (searchResultInfo == null) {
            return;
        }
        try {
            String readerUrl = searchResultInfo.getReaderUrl();
            this.f99709u1 = searchResultInfo.getFirsturl();
            if (readerUrl != null && !readerUrl.equals("")) {
                m106194L5(readerUrl);
                return;
            }
            if (TextUtils.isEmpty(this.f99709u1) && !searchResultInfo.isHasFirst()) {
                this.f99629H.obtainMessage(8).sendToTarget();
                return;
            }
            this.f99713y1 = !C6782k.m24737l(C32307c.m131657h().m131664g());
            m106195O5();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: u5 */
    public void mo106136u5() {
        C26022m c26022m = new C26022m(this, this.f99627F, C25727R.layout.search_results_journal_list_item);
        this.f99631J = c26022m;
        c26022m.m106261k(this.f99667f);
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: y5 */
    public void mo105915y5() {
        this.f99621A.setText("论文");
        this.f99625D.setVisibility(8);
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1026561) {
            if (resultCode != -1) {
                this.f99708t1.sendEmptyMessage(resultCode);
                return;
            }
            return;
        }
        if (requestCode == this.f99654a) {
            if (data != null && data.getBooleanExtra("isFinish", false)) {
                finish();
                return;
            }
            return;
        }
        if (requestCode == 2) {
            if (resultCode == -1 && data != null) {
                HashMap map = new HashMap();
                map.put("title", data.getStringExtra("title"));
                C26112r.m106762i0(this, C41488a.m167902b(map));
                return;
            }
            return;
        }
        if (requestCode == 3 && resultCode == -1 && data != null) {
            HashMap map2 = new HashMap();
            map2.put("title", data.getStringExtra("title"));
            C26112r.m106762i0(this, C41488a.m167902b(map2));
        }
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f99711w1 = new C6619i(this);
        this.f99710v1 = String.format(C32308d.f124798b0, C26107m.m106670c(this.f99688p1, "GBK"));
        this.f99633L = false;
        mo105915y5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
