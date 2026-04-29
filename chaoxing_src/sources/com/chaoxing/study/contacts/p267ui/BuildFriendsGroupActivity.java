package com.chaoxing.study.contacts.p267ui;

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
import android.widget.ImageView;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.FriendGroup;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.loader.MsgLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.HashMap;
import p693js.C35197k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BuildFriendsGroupActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: k */
    public static final int f91608k = 21;

    /* renamed from: l */
    public static final int f91609l = 22;

    /* renamed from: a */
    public TextView f91610a;

    /* renamed from: b */
    public Button f91611b;

    /* renamed from: c */
    public Button f91612c;

    /* renamed from: d */
    public ImageView f91613d;

    /* renamed from: e */
    public EditText f91614e;

    /* renamed from: f */
    public View f91615f;

    /* renamed from: g */
    public InputMethodManager f91616g;

    /* renamed from: h */
    public LoaderManager f91617h;

    /* renamed from: i */
    public TextView f91618i;

    /* renamed from: j */
    public FriendGroup f91619j = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.BuildFriendsGroupActivity$a */
    public class C24261a implements TextWatcher {
        public C24261a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.BuildFriendsGroupActivity$b */
    public class C24262b implements LoaderManager.LoaderCallbacks<TMsg<FriendGroup>> {

        /* renamed from: a */
        public int f91621a;

        /* renamed from: b */
        public String f91622b;

        public C24262b(String name) {
            this.f91622b = name;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<FriendGroup>> loader, TMsg<FriendGroup> data) {
            BuildFriendsGroupActivity.this.f91617h.destroyLoader(this.f91621a);
            BuildFriendsGroupActivity.this.f91615f.setVisibility(8);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg) && this.f91621a == 21) {
                    errorMsg = "抱歉，创建分组失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(BuildFriendsGroupActivity.this, errorMsg).m23623s();
                return;
            }
            if (data.getMsg() != null) {
                FriendGroup msg = data.getMsg();
                Intent intent = new Intent();
                intent.putExtra("friendGroup", msg);
                BuildFriendsGroupActivity.this.setResult(-1, intent);
            }
            BuildFriendsGroupActivity.this.finish();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TMsg<FriendGroup>> onCreateLoader(int id2, Bundle args) {
            this.f91621a = id2;
            if (id2 == 21) {
                BuildFriendsGroupActivity.this.f91618i.setText("正在创建分组，请稍等...");
            }
            return new MsgLoader(BuildFriendsGroupActivity.this, args, FriendGroup.class);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<FriendGroup>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.BuildFriendsGroupActivity$c */
    public static class C24263c {

        /* renamed from: a */
        public int f91624a;

        /* renamed from: a */
        public int m99133a() {
            return this.f91624a;
        }

        /* renamed from: b */
        public void m99134b(int gid) {
            this.f91624a = gid;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.BuildFriendsGroupActivity$d */
    public class C24264d implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public int f91625a;

        /* renamed from: b */
        public FriendGroup f91626b;

        /* renamed from: c */
        public String f91627c;

        public C24264d(FriendGroup friendGroup, String name) {
            this.f91626b = friendGroup;
            this.f91627c = name;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            BuildFriendsGroupActivity.this.f91617h.destroyLoader(this.f91625a);
            BuildFriendsGroupActivity.this.f91615f.setVisibility(8);
            if (data.getResult() == 1) {
                this.f91626b.setName(this.f91627c);
                Intent intent = new Intent();
                intent.putExtra("friendGroup", this.f91626b);
                BuildFriendsGroupActivity.this.setResult(-1, intent);
                BuildFriendsGroupActivity.this.finish();
                return;
            }
            String errorMsg = data.getErrorMsg();
            if (C26117w.m106865q(errorMsg) && this.f91625a == 22) {
                errorMsg = "抱歉，修改分组名失败~~(>_<)~~，请稍后再试";
            }
            C6518a.m23606k(BuildFriendsGroupActivity.this, errorMsg).m23623s();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            this.f91625a = id2;
            if (id2 == 22) {
                BuildFriendsGroupActivity.this.f91618i.setText("正在修改分组名，请稍等...");
            }
            return new DepDataLoader(BuildFriendsGroupActivity.this, args, String.class);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* renamed from: X4 */
    private void m99128X4() {
        String strTrim = this.f91614e.getText().toString().trim();
        if (C26115u.m106829l(strTrim)) {
            C6518a.m23606k(this, "分组名不能为空").m23623s();
            return;
        }
        FriendGroup friendGroup = this.f91619j;
        if (friendGroup == null) {
            m99130c5(strTrim);
        } else if (strTrim.equals(friendGroup.getName())) {
            C6518a.m23606k(this, "分组名没有变化").m23623s();
        } else {
            m99129b5(strTrim);
        }
    }

    /* renamed from: b5 */
    private void m99129b5(String name) {
        this.f91617h.destroyLoader(22);
        this.f91615f.setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m87359zd(this, this.f91619j.getId(), name));
        this.f91617h.initLoader(22, bundle, new C24264d(this.f91619j, name));
    }

    /* renamed from: c5 */
    private void m99130c5(String name) {
        this.f91617h.destroyLoader(21);
        this.f91615f.setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m87330y());
        HashMap map = new HashMap();
        map.put("uid", AccountManager.m97946E().m97969F().getUid());
        map.put(C35197k.f132975C, "");
        map.put("name", name);
        map.put("fids", "");
        bundle.putSerializable("fieldsMap", map);
        this.f91617h.initLoader(21, bundle, new C24262b(name));
    }

    private void initView() {
        TextView textView = (TextView) findViewById(C24133R.id.tvTitle);
        this.f91610a = textView;
        textView.setText(getString(C24133R.string.pcenter_new_grrop));
        if (this.f91619j != null) {
            this.f91610a.setText(getString(C25727R.string.common_rename));
        }
        EditText editText = (EditText) findViewById(C24133R.id.editName);
        this.f91614e = editText;
        editText.setHint("请输入名称");
        FriendGroup friendGroup = this.f91619j;
        if (friendGroup != null && !TextUtils.isEmpty(friendGroup.getName())) {
            String name = this.f91619j.getName();
            this.f91614e.setText(name);
            this.f91614e.setSelection(name.length());
        }
        ImageView imageView = (ImageView) findViewById(C24133R.id.iv_delete);
        this.f91613d = imageView;
        imageView.setOnClickListener(this);
        Button button = (Button) findViewById(C24133R.id.btnLeft);
        this.f91611b = button;
        button.setText(getString(C25727R.string.comment_cancle));
        this.f91611b.setTextSize(16.0f);
        this.f91611b.setTextColor(getResources().getColor(C24133R.color.account_gray));
        this.f91611b.setCompoundDrawables(null, null, null, null);
        this.f91611b.setOnClickListener(this);
        Button button2 = (Button) findViewById(C24133R.id.btnRight);
        this.f91612c = button2;
        button2.setText(getString(C24133R.string.comment_sure));
        this.f91612c.setTextColor(getResources().getColor(C24133R.color.user_change_btn));
        this.f91612c.setTextSize(16.0f);
        this.f91612c.setVisibility(0);
        this.f91612c.setOnClickListener(this);
        View viewFindViewById = findViewById(C24133R.id.pbWait);
        this.f91615f = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f91618i = (TextView) findViewById(C25727R.id.tvLoading);
        this.f91614e.addTextChangedListener(new C24261a());
    }

    /* renamed from: a5 */
    public void m99131a5() {
        this.f91616g.hideSoftInputFromWindow(this.f91614e.getWindowToken(), 0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f91611b)) {
            m99131a5();
            setResult(0);
            finish();
        } else if (v11.equals(this.f91612c)) {
            m99128X4();
        } else if (v11.equals(this.f91613d)) {
            this.f91614e.setText("");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C24133R.layout.fragment_self_dept_edit);
        this.f91619j = (FriendGroup) getIntent().getParcelableExtra("friendGroup");
        initView();
        this.f91617h = getSupportLoaderManager();
        this.f91616g = (InputMethodManager) getApplicationContext().getSystemService("input_method");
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
