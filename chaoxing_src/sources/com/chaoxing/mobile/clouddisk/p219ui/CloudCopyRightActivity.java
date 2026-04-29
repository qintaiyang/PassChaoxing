package com.chaoxing.mobile.clouddisk.p219ui;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudCopyRightResponse;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import okhttp3.ResponseBody;
import p047bk.C2986a;
import p1063wv.C41243d;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p740le.C37443h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudCopyRightActivity extends BaseActivity {

    /* renamed from: q */
    public static final int f35485q = 37009;

    /* renamed from: a */
    public TextView f35486a;

    /* renamed from: b */
    public EditText f35487b;

    /* renamed from: c */
    public TextView f35488c;

    /* renamed from: d */
    public Button f35489d;

    /* renamed from: e */
    public Button f35490e;

    /* renamed from: f */
    public View f35491f;

    /* renamed from: g */
    public CloudCopyRightResponse.CopyRight f35492g;

    /* renamed from: i */
    public View f35494i;

    /* renamed from: j */
    public TextView f35495j;

    /* renamed from: k */
    public TextView f35496k;

    /* renamed from: l */
    public RoundedImageView f35497l;

    /* renamed from: m */
    public String f35498m;

    /* renamed from: h */
    public boolean f35493h = false;

    /* renamed from: n */
    public TextWatcher f35499n = new C10488b();

    /* renamed from: o */
    public boolean f35500o = false;

    /* renamed from: p */
    public View.OnClickListener f35501p = new ViewOnClickListenerC10489c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCopyRightActivity$a */
    public class ViewOnClickListenerC10487a implements View.OnClickListener {
        public ViewOnClickListenerC10487a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CloudCopyRightActivity.this.m40029g5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCopyRightActivity$b */
    public class C10488b implements TextWatcher {
        public C10488b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            CloudCopyRightActivity.this.f35500o = true;
            CloudCopyRightActivity cloudCopyRightActivity = CloudCopyRightActivity.this;
            cloudCopyRightActivity.m40032j5(cloudCopyRightActivity.f35500o);
            CloudCopyRightActivity.this.m40033n5(s11);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCopyRightActivity$c */
    public class ViewOnClickListenerC10489c implements View.OnClickListener {
        public ViewOnClickListenerC10489c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                CloudCopyRightActivity.this.onBackPressed();
            } else if (id2 == C8207R.id.btnRight) {
                C37443h.m153810a(CloudCopyRightActivity.this.getWindow().getDecorView());
                CloudCopyRightActivity.this.m40031i5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCopyRightActivity$d */
    public class C10490d implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ String f35505a;

        public C10490d(final String val$content) {
            this.f35505a = val$content;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudCopyRightActivity.this.f35491f.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudCopyRightActivity.this.f35491f.setVisibility(8);
                CloudCopyRightActivity.this.m40028f5(apiResponse.f125855c, this.f35505a);
            } else if (apiResponse.m132373d()) {
                CloudCopyRightActivity.this.f35491f.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudCopyRightActivity$e */
    public class C10491e extends AbstractC33340c<CloudBaseResponse> {
        public C10491e() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudBaseResponse.class);
        }
    }

    private void initView() throws Resources.NotFoundException {
        this.f35486a = (TextView) findViewById(C8207R.id.tvTitle);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f35489d = button;
        button.setOnClickListener(this.f35501p);
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f35490e = button2;
        button2.setOnClickListener(this.f35501p);
        this.f35494i = findViewById(C8207R.id.ll_user);
        this.f35495j = (TextView) findViewById(C8207R.id.tv_school);
        this.f35496k = (TextView) findViewById(C8207R.id.tv_name);
        this.f35497l = (RoundedImageView) findViewById(C8207R.id.logo);
        EditText editText = (EditText) findViewById(C8207R.id.et_content);
        this.f35487b = editText;
        editText.addTextChangedListener(this.f35499n);
        TextView textView = (TextView) findViewById(C8207R.id.tv_content);
        this.f35488c = textView;
        textView.setOnClickListener(new ViewOnClickListenerC10487a());
        View viewFindViewById = findViewById(C8207R.id.loading_transparent);
        this.f35491f = viewFindViewById;
        viewFindViewById.setVisibility(8);
        m40030h5();
    }

    /* renamed from: l5 */
    private void m40027l5(String content) {
        if (!this.f35493h) {
            this.f35486a.setText(C8207R.string.cloud_copy_right);
            this.f35488c.setVisibility(0);
            this.f35487b.setVisibility(8);
            this.f35488c.setText(content);
            return;
        }
        this.f35487b.setVisibility(0);
        this.f35488c.setVisibility(8);
        this.f35487b.setText(content);
        EditText editText = this.f35487b;
        editText.setSelection(editText.length());
        this.f35486a.setText(C8207R.string.edit_cloud_copy_right);
    }

    /* renamed from: f5 */
    public final void m40028f5(CloudBaseResponse data, String content) {
        if (data == null || !data.getResult()) {
            return;
        }
        Intent intent = new Intent();
        this.f35492g.setIntro(content);
        intent.putExtra("copyRight", this.f35492g);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: g5 */
    public final void m40029g5() {
        if (this.f35492g == null || !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), this.f35492g.getPuid())) {
            return;
        }
        Intent intent = new Intent(this, (Class<?>) CloudCopyRightActivity.class);
        intent.putExtra("copyRight", this.f35492g);
        intent.putExtra("edit", true);
        intent.putExtra("token", this.f35498m);
        startActivityForResult(intent, 37009);
    }

    /* renamed from: h5 */
    public final void m40030h5() throws Resources.NotFoundException {
        CloudCopyRightResponse.CopyRight.UserInfo userInfo;
        CloudCopyRightResponse.CopyRight copyRight = this.f35492g;
        if (copyRight == null || (userInfo = copyRight.getUserInfo()) == null) {
            return;
        }
        this.f35496k.setText(userInfo.getRealname());
        this.f35495j.setText(userInfo.getSchoolname());
        String photo = userInfo.getPhoto();
        RoundedImageView roundedImageView = this.f35497l;
        int i11 = C25727R.drawable.icon_user_head_portrait;
        C26119y.m106944r(this, photo, roundedImageView, i11, i11);
        String intro = this.f35492g.getIntro();
        if (C26117w.m106867s(intro)) {
            if (this.f35493h) {
                if (C26117w.m106867s(this.f35492g.getIntro())) {
                    intro = getResources().getString(C8207R.string.cloud_copy_right_edit_tip);
                }
            } else if (C26117w.m106867s(this.f35492g.getIntro())) {
                intro = C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), userInfo.getPuid()) ? getResources().getString(C8207R.string.cloud_copy_right_tips1) : getResources().getString(C8207R.string.cloud_copy_right_tips);
            }
        }
        m40027l5(intro);
    }

    /* renamed from: i5 */
    public final void m40031i5() {
        if (this.f35492g == null) {
            return;
        }
        C37443h.m153810a(getWindow().getDecorView());
        String string = this.f35487b.getText().toString();
        try {
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new C10491e()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140585m1(this.f35492g.getObjectid(), this.f35492g.getPuid(), string).observe(this, new C10490d(string));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: j5 */
    public final void m40032j5(boolean canSubmit) {
        if (!this.f35493h) {
            this.f35490e.setVisibility(8);
            C37443h.m153810a(getWindow().getDecorView());
            return;
        }
        C37443h.m153810a(getWindow().getDecorView());
        this.f35500o = true;
        this.f35490e.setText(C8207R.string.commen_Save);
        if (canSubmit) {
            this.f35490e.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f35490e.setVisibility(0);
            this.f35490e.setEnabled(true);
        } else {
            this.f35490e.setTextColor(Color.parseColor("#999999"));
            this.f35490e.setVisibility(0);
            this.f35490e.setEnabled(false);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        intent.putExtra("copyRight", this.f35492g);
        setResult(0, intent);
        super.onBackPressed();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: n5 */
    public final void m40033n5(Editable s11) {
        if (s11.length() > 200) {
            m40027l5(s11.subSequence(0, 200).toString());
            C6518a.m23606k(this, String.format(getString(C8207R.string.group_interduce_message), 200)).m23623s();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws Resources.NotFoundException {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 37009 && resultCode == -1 && data != null) {
            this.f35492g = (CloudCopyRightResponse.CopyRight) data.getParcelableExtra("copyRight");
            m40030h5();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        setContentView(C8207R.layout.activity_cloud_copy_right);
        this.f35492g = (CloudCopyRightResponse.CopyRight) getIntent().getParcelableExtra("copyRight");
        this.f35493h = getIntent().getBooleanExtra("edit", false);
        this.f35498m = getIntent().getStringExtra("token");
        if (!this.f35493h) {
            getWindow().setSoftInputMode(2);
        } else {
            getWindow().setSoftInputMode(4);
        }
        super.onCreate(savedInstanceState);
        initView();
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
