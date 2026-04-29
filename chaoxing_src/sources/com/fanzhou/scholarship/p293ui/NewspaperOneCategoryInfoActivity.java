package com.fanzhou.scholarship.p293ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import bw.C3030c;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.core.widget.CustomerDialog;
import com.fanzhou.C25727R;
import com.fanzhou.document.SearchResultInfo;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26109o;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26117w;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import cw.C32307c;
import cw.C32308d;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p1100xv.C41488a;
import p1161zl.C41948a;
import p501d1.InterfaceC32369r;
import p556ew.C32910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class NewspaperOneCategoryInfoActivity extends OneCategoryInfoAcitvity {

    /* renamed from: G */
    public C25836a f99419G;

    /* renamed from: H */
    public boolean f99420H;

    /* renamed from: I */
    public C26023n f99421I;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.NewspaperOneCategoryInfoActivity$a */
    public class DialogInterfaceOnClickListenerC25965a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EditText f99422a;

        /* renamed from: b */
        public final /* synthetic */ String f99423b;

        public DialogInterfaceOnClickListenerC25965a(final EditText val$etEmail, final String val$url) {
            this.f99422a = val$etEmail;
            this.f99423b = val$url;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            String strM106265b = NewspaperOneCategoryInfoActivity.this.f99421I.m106265b();
            String string = this.f99422a.getText().toString();
            if (!C26109o.m106681a(string)) {
                C6518a.m23605j(NewspaperOneCategoryInfoActivity.this, C25727R.string.please_input_your_email_correctly).m23623s();
            } else if (TextUtils.isEmpty(strM106265b)) {
                C6518a.m23606k(NewspaperOneCategoryInfoActivity.this, "请输入验证码").m23623s();
            } else {
                NewspaperOneCategoryInfoActivity.this.mo106054q5(this.f99423b, string, strM106265b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.NewspaperOneCategoryInfoActivity$b */
    public class C25966b extends Thread {
        final /* synthetic */ String val$email;
        final /* synthetic */ String val$transferUrl;
        final /* synthetic */ String val$verifyCode;

        public C25966b(final String val$transferUrl, final String val$email, final String val$verifyCode) {
            this.val$transferUrl = val$transferUrl;
            this.val$email = val$email;
            this.val$verifyCode = val$verifyCode;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            String str = NewspaperOneCategoryInfoActivity.this.f99456z;
            NewspaperOneCategoryInfoActivity.this.m106067s5(this.val$transferUrl, this.val$email, str.substring(0, str.indexOf("&page=") + 6) + (NewspaperOneCategoryInfoActivity.this.m106065h5() + 1) + "&jpagesize=1", this.val$verifyCode);
        }
    }

    @Override // com.fanzhou.scholarship.p293ui.OneCategoryInfoAcitvity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(NewspaperOneCategoryInfoActivity.class, this, savedInstanceState, Integer.valueOf(InterfaceC32369r.f125181Y0));
    }

    @Override // com.fanzhou.scholarship.p293ui.OneCategoryInfoAcitvity
    /* renamed from: f5 */
    public void mo106049f5(ArrayList<Map<String, Object>> temList) {
        String str = String.format(C32308d.f124793Y, mo106051i5(), Integer.valueOf(this.f99425A));
        this.f99456z = str;
        this.f99426B = C32910b.m133796M(str, temList);
    }

    @Override // com.fanzhou.scholarship.p293ui.OneCategoryInfoAcitvity
    /* renamed from: g5 */
    public int mo106050g5() {
        return ResourceChannelActivity.f99469U;
    }

    @Override // com.fanzhou.scholarship.p293ui.OneCategoryInfoAcitvity
    /* renamed from: i5 */
    public String mo106051i5() {
        return this.f99444n.getcId();
    }

    @Override // com.fanzhou.scholarship.p293ui.OneCategoryInfoAcitvity
    /* renamed from: j5 */
    public String mo106052j5() {
        return this.f99444n.getName();
    }

    @Override // com.fanzhou.scholarship.p293ui.OneCategoryInfoAcitvity
    /* renamed from: l5 */
    public void mo106053l5() {
        Intent intent = new Intent(this, (Class<?>) NPCalendarActivity.class);
        intent.putExtra("npId", mo106051i5());
        intent.putExtra("title", mo106052j5());
        startActivity(intent);
    }

    @Override // com.fanzhou.scholarship.p293ui.OneCategoryInfoAcitvity
    /* renamed from: q5 */
    public void mo106054q5(final String transferUrl, final String email, final String verifyCode) {
        this.f99428D.setMessage(getString(C25727R.string.transmiting));
        this.f99428D.show();
        new C25966b(transferUrl, email, verifyCode).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00a8  */
    @Override // com.fanzhou.scholarship.p293ui.OneCategoryInfoAcitvity
    /* renamed from: t5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo106055t5() {
        Bitmap bitmapM105608m;
        this.f99447q.setText(mo106052j5());
        this.f99433c.setText("报名：" + mo106052j5());
        if (!C6782k.m24737l(this.f99444n.getIssn())) {
            this.f99434d.setText("ISSN：" + this.f99444n.getIssn());
        }
        if (!C6782k.m24737l(this.f99444n.getPeriod())) {
            this.f99435e.setText("出版周期：" + this.f99444n.getPeriod());
        }
        if (C6782k.m24737l(mo106051i5())) {
            return;
        }
        String strM4701j = C3030c.m4701j(mo106051i5());
        if (!C26117w.m106865q(strM4701j)) {
            File file = new File(strM4701j);
            bitmapM105608m = file.exists() ? this.f99419G.m105608m(Uri.fromFile(file).toString()) : null;
        }
        if (bitmapM105608m != null) {
            this.f99439i.setImageBitmap(bitmapM105608m);
        } else {
            this.f99439i.setImageResource(C25727R.drawable.newspaper_cover_content);
        }
    }

    /* renamed from: v5 */
    public final void m106056v5(final String url) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        View viewInflate = LayoutInflater.from(this).inflate(C25727R.layout.document_transfer, (ViewGroup) null);
        EditText editText = (EditText) viewInflate.findViewById(C25727R.id.etEmail);
        C26023n c26023n = new C26023n();
        this.f99421I = c26023n;
        c26023n.m106269f(viewInflate);
        C32307c c32307cM131657h = C32307c.m131657h();
        if (!TextUtils.isEmpty(c32307cM131657h.m131664g())) {
            editText.setText(c32307cM131657h.m131664g());
            editText.setFocusable(false);
        }
        customerDialog.m24870i(viewInflate);
        customerDialog.m24867L(C25727R.string.submit, new DialogInterfaceOnClickListenerC25965a(editText, url)).m24862G(C25727R.string.cancel, null);
        customerDialog.show();
        this.f99421I.m106266c();
    }

    @Override // com.fanzhou.scholarship.p293ui.OneCategoryInfoAcitvity
    /* renamed from: Q4 */
    public void mo106048Q4(final SearchResultInfo searchResultInfo) {
        String dxid = searchResultInfo.getDxid();
        if (!C6782k.m24737l(searchResultInfo.getReaderUrl())) {
            Intent intent = new Intent(this, (Class<?>) NewsPaperWebViewer.class);
            intent.putExtra("url", searchResultInfo.getReaderUrl());
            intent.putExtra("durl", searchResultInfo.getUrl());
            intent.putExtra("title", searchResultInfo.getTitle());
            if (C6782k.m24737l(dxid)) {
                dxid = C41488a.m167905e(searchResultInfo.getReaderUrl(), C41948a.c.f152355i, "");
            }
            intent.putExtra(C41948a.c.f152355i, dxid);
            intent.putExtra("from", searchResultInfo.getFrom());
            startActivity(intent);
            HashMap map = new HashMap();
            map.put("title", searchResultInfo.getTitle());
            map.put(C41948a.c.f152355i, dxid);
            map.put("url", searchResultInfo.getUrl());
            C26112r.m106768l0(this, C41488a.m167902b(map));
            return;
        }
        if (C6782k.m24737l(searchResultInfo.getFirsturl()) && !searchResultInfo.isHasFirst()) {
            C6518a.m23606k(this, "暂不能阅读！").m23623s();
        } else {
            this.f99420H = !C6782k.m24737l(C32307c.m131657h().m131664g());
            m106056v5(searchResultInfo.getFirsturl());
        }
    }

    @Override // com.fanzhou.scholarship.p293ui.OneCategoryInfoAcitvity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.fanzhou.scholarship.p293ui.OneCategoryInfoAcitvity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.fanzhou.scholarship.p293ui.OneCategoryInfoAcitvity, android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.fanzhou.scholarship.p293ui.OneCategoryInfoAcitvity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.fanzhou.scholarship.p293ui.OneCategoryInfoAcitvity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.fanzhou.scholarship.p293ui.OneCategoryInfoAcitvity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
