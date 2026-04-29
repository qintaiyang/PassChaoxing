package com.chaoxing.mobile.chat.p217ui;

import android.content.Intent;
import android.graphics.Color;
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
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8709e2;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.statistic.C24204b;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26115u;
import com.hyphenate.exceptions.HyphenateException;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import java.io.IOException;
import java.util.HashMap;
import p740le.C37443h;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GroupNameEditActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: n */
    public static final int f32316n = 5;

    /* renamed from: o */
    public static boolean f32317o;

    /* renamed from: a */
    public TextView f32318a;

    /* renamed from: b */
    public Button f32319b;

    /* renamed from: c */
    public Button f32320c;

    /* renamed from: d */
    public ImageView f32321d;

    /* renamed from: e */
    public EditText f32322e;

    /* renamed from: f */
    public View f32323f;

    /* renamed from: g */
    public InputMethodManager f32324g;

    /* renamed from: h */
    public String f32325h;

    /* renamed from: i */
    public String f32326i;

    /* renamed from: j */
    public TextView f32327j;

    /* renamed from: k */
    public View f32328k;

    /* renamed from: l */
    public boolean f32329l;

    /* renamed from: m */
    public boolean f32330m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupNameEditActivity$a */
    public class C9687a extends C26058b {
        public C9687a() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            GroupNameEditActivity.this.f32323f.setVisibility(8);
            if ((obj instanceof Integer) && ((Integer) obj).intValue() == 1) {
                GroupNameEditActivity.this.finish();
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            GroupNameEditActivity.this.f32323f.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupNameEditActivity$b */
    public class C9688b extends C26058b {
        public C9688b() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            GroupNameEditActivity.this.f32323f.setVisibility(8);
            if ((obj instanceof Integer) && ((Integer) obj).intValue() == 1) {
                GroupNameEditActivity.this.finish();
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            GroupNameEditActivity.this.f32323f.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupNameEditActivity$c */
    public class C9689c implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String f32333a;

        /* renamed from: b */
        public final /* synthetic */ String[] f32334b;

        public C9689c(final String val$name, final String[] val$errorMsg) {
            this.f32333a = val$name;
            this.f32334b = val$errorMsg;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            GroupNameEditActivity.this.f32323f.setVisibility(8);
            C6518a.m23606k(GroupNameEditActivity.this, "群组重命名失败").m23623s();
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            String str;
            if (aBoolean.booleanValue()) {
                GroupNameEditActivity.this.m37302s5(this.f32333a);
                Intent intent = new Intent();
                intent.putExtra("imGroupId", GroupNameEditActivity.this.f32325h);
                intent.putExtra("imGroupName", this.f32333a);
                GroupNameEditActivity.this.setResult(1, intent);
                GroupNameEditActivity.this.finish();
                return;
            }
            GroupNameEditActivity.this.f32323f.setVisibility(8);
            if (!TextUtils.isEmpty(this.f32334b[0])) {
                str = this.f32334b[0];
            } else {
                str = "群组重命名失败";
            }
            C6518a.m23606k(GroupNameEditActivity.this, str).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupNameEditActivity$d */
    public class C9690d implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String f32336a;

        /* renamed from: b */
        public final /* synthetic */ String[] f32337b;

        public C9690d(final String val$name, final String[] val$errorMsg) {
            this.f32336a = val$name;
            this.f32337b = val$errorMsg;
        }

        /* renamed from: a */
        public Boolean m37304a() {
            C39533e0<String> c39533e0Execute;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C8717g0.m33298n0(GroupNameEditActivity.this.f32325h);
                C39533e0<TData<String>> c39533e0Execute2 = ((InterfaceC41629a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168546I(GroupNameEditActivity.this.f32325h, this.f32336a).execute();
                if (c39533e0Execute2 != null && c39533e0Execute2.m160413a() != null) {
                    if (c39533e0Execute2.m160413a().getResult() == 1) {
                        C8717g0.m33259Y(C8717g0.m33300o0(GroupNameEditActivity.this.f32325h));
                        if (GroupNameEditActivity.this.f32329l && (c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f("https://cv-p.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168582j(GroupNameEditActivity.this.f32325h, this.f32336a).execute()) != null && c39533e0Execute.m160413a() != null) {
                            C6335d.m22919d().mo22952m("updChatName --- response: " + c39533e0Execute.m160413a());
                        }
                        Boolean bool = Boolean.TRUE;
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return bool;
                    }
                    this.f32337b[0] = c39533e0Execute2.m160413a().getErrorMsg();
                }
            } catch (HyphenateException e11) {
                e = e11;
                e.printStackTrace();
                Boolean bool2 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            } catch (IOException e12) {
                e = e12;
                e.printStackTrace();
                Boolean bool22 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool22;
            }
            Boolean bool222 = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool222;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM37304a = m37304a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM37304a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupNameEditActivity$e */
    public class C9691e implements Observer<C32518b<TData<String>>> {
        public C9691e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            TData<String> tData;
            if (GroupNameEditActivity.this.isFinishing() || !apiResponse.m132376g() || (tData = apiResponse.f125855c) == null) {
                return;
            }
            tData.getResult();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupNameEditActivity$f */
    public class C9692f implements TextWatcher {

        /* renamed from: a */
        public int f32340a;

        /* renamed from: b */
        public int f32341b;

        public C9692f() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (!GroupNameEditActivity.this.f32330m) {
                C24204b.m98727l();
                GroupNameEditActivity.this.f32330m = true;
            }
            GroupNameEditActivity.this.m37297q5();
            if (C26115u.m106829l(s11.toString().trim())) {
                GroupNameEditActivity.this.f32321d.setVisibility(8);
            } else if (GroupNameEditActivity.this.f32321d.getVisibility() == 8) {
                GroupNameEditActivity.this.f32321d.setVisibility(0);
            }
            String string = s11.toString();
            if (string.length() > 16) {
                int i11 = this.f32340a;
                int i12 = this.f32341b;
                String strSubstring = i11 + i12 < 16 ? string.substring(i11 + i12) : "";
                String strSubstring2 = string.substring(0, 16 - strSubstring.length());
                GroupNameEditActivity.this.f32322e.setText(strSubstring2 + strSubstring);
                GroupNameEditActivity.this.f32322e.setSelection(strSubstring2.length());
                GroupNameEditActivity groupNameEditActivity = GroupNameEditActivity.this;
                C6518a.m23606k(groupNameEditActivity, groupNameEditActivity.getString(C8207R.string.pcenter_wechat_chat_name_max)).m23623s();
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
            this.f32340a = start;
            this.f32341b = count;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }
    }

    private void initView() {
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f32318a = textView;
        textView.setText(getString(C8207R.string.note_Rename));
        this.f32322e = (EditText) findViewById(C8207R.id.editName);
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_delete);
        this.f32321d = imageView;
        imageView.setOnClickListener(this);
        this.f32319b = (Button) findViewById(C8207R.id.btnLeft);
        this.f32328k = findViewById(C8207R.id.tvFaceToFace);
        this.f32319b.setTextSize(16.0f);
        this.f32319b.setTextColor(getResources().getColor(C8207R.color.account_gray));
        this.f32319b.setOnClickListener(this);
        Button button = (Button) findViewById(C8207R.id.btnRight);
        this.f32320c = button;
        button.setText(getString(C8207R.string.btn_right_save));
        this.f32320c.setTextColor(getResources().getColor(C8207R.color.user_change_btn));
        this.f32320c.setTextSize(15.0f);
        this.f32320c.setVisibility(0);
        this.f32320c.setOnClickListener(this);
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f32323f = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f32327j = (TextView) findViewById(C8207R.id.tvLoading);
        this.f32322e.addTextChangedListener(new C9692f());
    }

    /* renamed from: n5 */
    private void m37296n5() {
        if (CommonUtils.isFastClick(this.f32320c.hashCode() + "", C23470c.f86893b)) {
            return;
        }
        String strTrim = this.f32322e.getText().toString().trim();
        if (TextUtils.isEmpty(this.f32325h)) {
            if (this.f32329l) {
                m37299h5(strTrim);
                return;
            } else {
                m37298g5(strTrim);
                return;
            }
        }
        if (C26115u.m106829l(strTrim)) {
            C6518a.m23606k(this, getString(C8207R.string.group_name_cannot_be_empty)).m23623s();
        } else if (strTrim.equals(this.f32326i)) {
            finish();
        } else {
            m37300i5(strTrim);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q5 */
    public void m37297q5() {
        if (this.f32322e.getText().length() > 0 || TextUtils.isEmpty(this.f32325h)) {
            this.f32320c.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f32320c.setVisibility(0);
        } else {
            this.f32320c.setTextColor(Color.parseColor(WheelView.f45511y));
            this.f32320c.setVisibility(0);
        }
    }

    /* renamed from: g5 */
    public final void m37298g5(String name) {
        this.f32323f.setVisibility(0);
        this.f32327j.setText(C8207R.string.common_please_wait);
        C8709e2 c8709e2 = new C8709e2(this, new SelPersonInfo(), new C9688b());
        C37443h.m153810a(this.f32322e);
        c8709e2.m33073K(name, true, 0);
        C24204b.m98705a();
    }

    /* renamed from: h5 */
    public final void m37299h5(String name) {
        this.f32323f.setVisibility(0);
        this.f32327j.setText(C8207R.string.common_please_wait);
        C8709e2 c8709e2 = new C8709e2(this, new SelPersonInfo(), new C9687a());
        C37443h.m153810a(this.f32322e);
        c8709e2.m33072J(name);
    }

    /* renamed from: i5 */
    public final void m37300i5(final String name) {
        this.f32323f.setVisibility(0);
        this.f32327j.setText(C8207R.string.message_rename_wait);
        String[] strArr = new String[1];
        C40496a.m164887c().mo31222a(new C9690d(name, strArr)).mo31205b(new C9689c(name, strArr));
    }

    /* renamed from: j5 */
    public void m37301j5() {
        this.f32324g.hideSoftInputFromWindow(this.f32322e.getWindowToken(), 0);
    }

    /* renamed from: s5 */
    public final void m37302s5(String groupName) {
        HashMap map = new HashMap();
        map.put("chatId", this.f32325h);
        map.put("chatName", groupName);
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        ((InterfaceC41629a) C32535s.m132434f("https://im.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168598z(map).observeForever(new C9691e());
    }

    /* renamed from: l5 */
    public static boolean m37295l5(String emGroupId, String emGroupName) {
        if (!TextUtils.isEmpty(emGroupId) && !"".equals(emGroupName)) {
            if (!emGroupName.endsWith("_" + emGroupId)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 5 && resultCode == -1) {
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f32319b)) {
            m37301j5();
            finish();
        } else if (v11.equals(this.f32320c)) {
            m37296n5();
        } else if (v11.equals(this.f32321d)) {
            this.f32322e.setText("");
        } else if (v11 == this.f32328k) {
            FaceToFaceCreateGroupActivity.m37146x5(this, 5);
            C24204b.m98725k();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String str;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.fragment_im_group_name_edit);
        initView();
        this.f32324g = (InputMethodManager) getApplicationContext().getSystemService("input_method");
        this.f32325h = getIntent().getStringExtra("imGroupId");
        this.f32326i = getIntent().getStringExtra("imGroupName");
        this.f32329l = getIntent().getBooleanExtra("classChat", false);
        String stringExtra = getIntent().getStringExtra("pageTitle");
        if (m37295l5(this.f32325h, this.f32326i)) {
            str = "";
        } else {
            str = this.f32326i;
        }
        this.f32322e.setText(str);
        EditText editText = this.f32322e;
        editText.setSelection(editText.length());
        if (TextUtils.isEmpty(this.f32325h)) {
            this.f32318a.setText(getString(C8207R.string.pcenter_message_conversation));
            this.f32328k.setVisibility(0);
            this.f32328k.setOnClickListener(this);
            if (this.f32329l) {
                this.f32318a.setText(C8207R.string.create_class_title);
                this.f32320c.setText(C8207R.string.confirm);
                this.f32322e.setHint("请输入班级名称");
                this.f32328k.setVisibility(8);
            }
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            this.f32318a.setText(stringExtra);
        }
        m37297q5();
        C8162a.m31305e(this.f32322e);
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
