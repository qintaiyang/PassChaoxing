package com.chaoxing.mobile.resource.p246ui;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8750m3;
import com.chaoxing.mobile.chat.util.C10013f;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import p744lj.InterfaceC37470d;
import p770mj.C37762k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AttentionByScanCodeActivity extends BaseActivity {

    /* renamed from: a */
    public String f78280a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AttentionByScanCodeActivity$a */
    public class C21294a implements Observer<C32518b<ResponseResult>> {

        /* renamed from: a */
        public final /* synthetic */ String f78281a;

        /* renamed from: b */
        public final /* synthetic */ String f78282b;

        public C21294a(final String val$followedUid, final String val$followedPuid) {
            this.f78281a = val$followedUid;
            this.f78282b = val$followedPuid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<ResponseResult> response) {
            if (!response.m132376g() && !response.m132373d()) {
                return;
            }
            if (response.f125855c == null) {
                new ResponseResult();
            }
            C37762k.m155291a(AttentionByScanCodeActivity.this, this.f78281a, this.f78282b);
            AttentionByScanCodeActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AttentionByScanCodeActivity$b */
    public class C21295b implements C8750m3.n {

        /* renamed from: a */
        public final /* synthetic */ String f78284a;

        /* renamed from: b */
        public final /* synthetic */ String f78285b;

        public C21295b(final String val$followedUid, final String val$tip) {
            this.f78284a = val$followedUid;
            this.f78285b = val$tip;
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: b */
        public void mo32714b(boolean isLimite, String msg) {
            if (!isLimite) {
                C10013f.m38221e(AttentionByScanCodeActivity.this, this.f78284a, this.f78285b);
            } else {
                if (C26117w.m106867s(msg)) {
                    return;
                }
                C6518a.m23606k(AttentionByScanCodeActivity.this, msg).m23618n(17, 0, 0).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: a */
        public void mo32713a(boolean isLimite, String msg) {
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: c */
        public void mo32715c(boolean isLimite, int canSendCount, String msg) {
        }
    }

    /* renamed from: T4 */
    public final void m84070T4(String curPuid, String followedUid, String followedPuid) {
        ((InterfaceC37470d) C32535s.m132431c("https://learn.chaoxing.com/").m160426g(InterfaceC37470d.class)).m153982b(C21883s.m86655E(curPuid, followedPuid, followedUid, this.f78280a)).observe(this, new C21294a(followedUid, followedPuid));
    }

    /* renamed from: U4 */
    public final void m84071U4(String followedUid, String followedPuid) {
        Account accountM97969F = AccountManager.m97946E().m97969F();
        String puid = accountM97969F.getPuid();
        String uid = accountM97969F.getUid();
        if (!C26117w.m106852d(puid, followedPuid) && !C26117w.m106852d(uid, followedUid)) {
            m84070T4(puid, followedUid, followedPuid);
        } else {
            C37762k.m155291a(this, uid, puid);
            finish();
        }
    }

    /* renamed from: W4 */
    public final void m84072W4(String followedUid, String tip) {
        if (C26117w.m106865q(followedUid)) {
            C6518a.m23605j(this, C8207R.string.uid_empty_tip).m23623s();
        } else {
            C8750m3.m33574y(this).m33587o(followedUid, new C21295b(followedUid, tip));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.wait_circle_bar_with_text_match_parent_transprent);
        C8121c.m31110c(this).m31129n(false);
        Bundle extras = getIntent().getExtras();
        String string = extras.getString("uid");
        String string2 = extras.getString("puid");
        this.f78280a = extras.getString("from", "");
        m84071U4(string, string2);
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

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
