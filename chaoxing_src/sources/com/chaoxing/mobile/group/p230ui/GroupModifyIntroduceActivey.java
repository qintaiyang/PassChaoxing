package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.group.C14183l;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupModifyIntroduceActivey extends BaseActivity implements View.OnClickListener {

    /* renamed from: k */
    public static final int f52091k = 65281;

    /* renamed from: a */
    public EditText f52092a;

    /* renamed from: b */
    public ImageButton f52093b;

    /* renamed from: c */
    public Button f52094c;

    /* renamed from: d */
    public Button f52095d;

    /* renamed from: e */
    public TextView f52096e;

    /* renamed from: f */
    public Group f52097f;

    /* renamed from: g */
    public InputMethodManager f52098g;

    /* renamed from: h */
    public View f52099h;

    /* renamed from: i */
    public Context f52100i;

    /* renamed from: j */
    public TextWatcher f52101j = new C14931a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupModifyIntroduceActivey$a */
    public class C14931a implements TextWatcher {
        public C14931a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (C26115u.m106829l(s11.toString().trim())) {
                GroupModifyIntroduceActivey.this.f52093b.setVisibility(8);
            } else if (GroupModifyIntroduceActivey.this.f52093b.getVisibility() == 8) {
                GroupModifyIntroduceActivey.this.f52093b.setVisibility(0);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupModifyIntroduceActivey$b */
    public class C14932b implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public final String f52103a;

        public C14932b(String introduce) {
            this.f52103a = introduce;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            GroupModifyIntroduceActivey.this.getSupportLoaderManager().destroyLoader(65281);
            GroupModifyIntroduceActivey.this.f52099h.setVisibility(8);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，小组简介修改失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(GroupModifyIntroduceActivey.this.f52100i, errorMsg).m23623s();
                return;
            }
            C14183l.m54785a().m54786b();
            C6518a.m23606k(GroupModifyIntroduceActivey.this.f52100i, data.getMsg()).m23623s();
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            GroupModifyIntroduceActivey.this.f52097f.setIntroduce(this.f52103a);
            bundle.putParcelable("group", GroupModifyIntroduceActivey.this.f52097f);
            intent.putExtra("data", bundle);
            GroupModifyIntroduceActivey.this.m57862b5();
            GroupModifyIntroduceActivey.this.setResult(-1, intent);
            GroupModifyIntroduceActivey.this.finish();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65281) {
                return new DepDataLoader(GroupModifyIntroduceActivey.this, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    public void cancel() {
        setResult(0);
        m57862b5();
        finish();
    }

    /* renamed from: c5 */
    private void m57860c5() {
        this.f52094c.setOnClickListener(this);
        this.f52095d.setOnClickListener(this);
        this.f52093b.setOnClickListener(this);
        this.f52092a.addTextChangedListener(this.f52101j);
    }

    private void initView() {
        this.f52092a = (EditText) findViewById(C8207R.id.groupIntroduct);
        this.f52093b = (ImageButton) findViewById(C8207R.id.introductBtn_clear);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f52094c = button;
        button.setText(EditorForHtmlFragment.f41743O1);
        this.f52094c.setTextSize(16.0f);
        this.f52094c.setTextColor(getResources().getColor(C8207R.color.account_gray));
        this.f52094c.setCompoundDrawables(null, null, null, null);
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f52095d = button2;
        button2.setText(C8207R.string.btn_right_save);
        this.f52095d.setTextColor(getResources().getColor(C8207R.color.user_change_btn));
        this.f52095d.setTextSize(16.0f);
        this.f52095d.setVisibility(0);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f52096e = textView;
        textView.setText("小组简介");
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f52099h = viewFindViewById;
        viewFindViewById.setVisibility(8);
    }

    /* renamed from: a5 */
    public final void m57861a5() {
        String strTrim = this.f52092a.getText().toString().trim();
        if (!C26117w.m106867s(this.f52097f.getIntroduce()) && this.f52097f.getIntroduce().equals(strTrim)) {
            cancel();
        }
        if (C26117w.m106867s(strTrim)) {
            C6518a.m23606k(this.f52100i, "小组简介不能为空!!").m23623s();
        } else {
            m57864f5(strTrim);
        }
    }

    /* renamed from: b5 */
    public void m57862b5() {
        this.f52098g.hideSoftInputFromWindow(this.f52092a.getWindowToken(), 0);
    }

    /* renamed from: e5 */
    public final void m57863e5() {
        C6518a.m23606k(this, "小组信息获取错误!!").m23623s();
    }

    private void initData() {
        this.f52098g = (InputMethodManager) getApplicationContext().getSystemService("input_method");
        Intent intent = getIntent();
        if (intent != null) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                Group group = (Group) extras.getParcelable("group");
                this.f52097f = group;
                if (group != null) {
                    String introduce = group.getIntroduce();
                    if (!C26117w.m106867s(introduce)) {
                        this.f52092a.setText(introduce);
                        return;
                    }
                    return;
                }
                m57863e5();
                return;
            }
            m57863e5();
            return;
        }
        m57863e5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: f5 */
    public final void m57864f5(String introduce) {
        String bbsid;
        getSupportLoaderManager().destroyLoader(65281);
        this.f52099h.setVisibility(0);
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        Group group = this.f52097f;
        if (group != null) {
            if (!TextUtils.isEmpty(group.getBbsid())) {
                bbsid = this.f52097f.getBbsid();
                arrayList.add(new BasicNameValuePair("bbsid", bbsid));
            } else {
                arrayList.add(new BasicNameValuePair("id", this.f52097f.getId()));
                bbsid = "";
            }
        } else {
            bbsid = "";
        }
        arrayList.add(new BasicNameValuePair("introduce", introduce));
        arrayList.add(new BasicNameValuePair("puid", AccountManager.m97946E().m97969F().getPuid()));
        bundle.putString("url", C21883s.m87104id(arrayList, bbsid));
        getSupportLoaderManager().initLoader(65281, bundle, new C14932b(introduce));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            cancel();
        } else if (id2 == C8207R.id.btnRight) {
            m57861a5();
        } else if (id2 == C8207R.id.introductBtn_clear) {
            this.f52092a.setText("");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_modifyintroduce);
        this.f52100i = this;
        initView();
        initData();
        m57860c5();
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
