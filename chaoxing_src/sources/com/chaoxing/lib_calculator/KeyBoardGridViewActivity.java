package com.chaoxing.lib_calculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.android.arouter.utils.C3734b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class KeyBoardGridViewActivity extends AppCompatActivity {

    /* renamed from: a */
    public GridView f24700a;

    /* renamed from: b */
    public C7652e f24701b;

    /* renamed from: c */
    public EditText f24702c;

    /* renamed from: d */
    public String f24703d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.lib_calculator.KeyBoardGridViewActivity$a */
    public class ViewOnClickListenerC7637a implements View.OnClickListener {
        public ViewOnClickListenerC7637a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            KeyBoardGridViewActivity.this.f24702c.setVisibility(0);
            KeyBoardGridViewActivity.this.f24702c.setEnabled(false);
            KeyBoardGridViewActivity.this.f24700a.setVisibility(0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.lib_calculator.KeyBoardGridViewActivity$b */
    public class C7638b implements AdapterView.OnItemLongClickListener {
        public C7638b() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            if (((Integer) KeyBoardGridViewActivity.this.f24701b.getItem(i11)).intValue() != -5) {
                return true;
            }
            KeyBoardGridViewActivity.this.m28782i5();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.lib_calculator.KeyBoardGridViewActivity$c */
    public class C7639c implements AdapterView.OnItemClickListener {
        public C7639c() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            Editable text = KeyBoardGridViewActivity.this.f24702c.getText();
            int iM28779f5 = KeyBoardGridViewActivity.this.m28779f5();
            int iIntValue = ((Integer) KeyBoardGridViewActivity.this.f24701b.getItem(i11)).intValue();
            if (iIntValue != -5) {
                if (iIntValue != -3) {
                    if (iIntValue == 61) {
                        KeyBoardGridViewActivity.this.m28783j5();
                    } else if (iIntValue == 999) {
                        KeyBoardGridViewActivity.this.m28782i5();
                    } else if (iIntValue != 1000) {
                        if (iIntValue == 45 || iIntValue == 43 || iIntValue == 47 || iIntValue == 42) {
                            KeyBoardGridViewActivity.this.f24701b.m28864a(true);
                        }
                        String string = Character.toString((char) iIntValue);
                        KeyBoardGridViewActivity keyBoardGridViewActivity = KeyBoardGridViewActivity.this;
                        keyBoardGridViewActivity.f24703d = C7649b.m28822j(keyBoardGridViewActivity.m28781g5());
                        if ((!string.equalsIgnoreCase(C3734b.f7400h) || !C7649b.m28828p(KeyBoardGridViewActivity.this.m28781g5())) && !C7649b.m28833u(KeyBoardGridViewActivity.this.f24703d, string) && (!C7649b.m28826n(KeyBoardGridViewActivity.this.m28781g5()) || !C7649b.m28830r(string))) {
                            if (C7649b.m28832t(string) && C7649b.m28825m(KeyBoardGridViewActivity.this.m28781g5())) {
                                text.clear();
                                text.insert(KeyBoardGridViewActivity.this.m28779f5(), C7649b.m28814b());
                                KeyBoardGridViewActivity.this.m28784l5(string);
                                text.insert(KeyBoardGridViewActivity.this.m28779f5(), string);
                            } else if (C7649b.m28835w(KeyBoardGridViewActivity.this.m28781g5())) {
                                text.clear();
                                KeyBoardGridViewActivity.this.m28784l5(string);
                                text.insert(KeyBoardGridViewActivity.this.m28779f5(), string);
                            } else if (!string.equalsIgnoreCase(C3734b.f7400h) || !C7649b.m28831s(KeyBoardGridViewActivity.this.f24703d)) {
                                KeyBoardGridViewActivity.this.m28784l5(string);
                                text.insert(KeyBoardGridViewActivity.this.m28779f5(), string);
                            } else {
                                text.insert(KeyBoardGridViewActivity.this.m28779f5(), C7649b.m28814b());
                                text.insert(KeyBoardGridViewActivity.this.m28779f5(), string);
                            }
                        } else {
                            NBSActionInstrumentation.onItemClickExit();
                            return;
                        }
                    } else if (!((TextView) view.findViewById(C7647R.id.keyTv)).getText().equals(C7649b.f24733I)) {
                        KeyBoardGridViewActivity.this.m28783j5();
                    } else {
                        Toast.makeText(KeyBoardGridViewActivity.this.getApplicationContext(), "当前计算结果为:" + KeyBoardGridViewActivity.this.f24702c.getText().toString(), 0).show();
                    }
                } else {
                    KeyBoardGridViewActivity.this.f24702c.setVisibility(8);
                    KeyBoardGridViewActivity.this.f24700a.setVisibility(8);
                }
            } else if (text != null && text.length() > 0 && iM28779f5 > 0) {
                if (iM28779f5 == 1) {
                    text.delete(iM28779f5 - 1, iM28779f5);
                    KeyBoardGridViewActivity.this.m28782i5();
                } else {
                    text.delete(iM28779f5 - 1, iM28779f5);
                    KeyBoardGridViewActivity.this.m28785n5();
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f5 */
    public int m28779f5() {
        int selectionStart = this.f24702c.getSelectionStart();
        return selectionStart == 0 ? this.f24702c.getText().length() : selectionStart;
    }

    /* renamed from: h5 */
    private void m28780h5() {
        findViewById(C7647R.id.showKeyBoard).setOnClickListener(new ViewOnClickListenerC7637a());
        this.f24700a.setOnItemLongClickListener(new C7638b());
        this.f24700a.setOnItemClickListener(new C7639c());
    }

    /* renamed from: g5 */
    public String m28781g5() {
        return this.f24702c.getText().toString();
    }

    /* renamed from: i5 */
    public final void m28782i5() {
        this.f24702c.getEditableText().clear();
        this.f24702c.getEditableText().insert(m28779f5(), Character.toString('0'));
    }

    /* renamed from: j5 */
    public final void m28783j5() {
        if (TextUtils.isEmpty(this.f24702c.getText().toString())) {
            return;
        }
        try {
            try {
                this.f24702c.setText(C7649b.m28816d(this.f24702c.getText().toString()));
            } catch (Exception e11) {
                Toast.makeText(this.f24702c.getContext().getApplicationContext(), "输入表达式错误:" + e11.getLocalizedMessage(), 0).show();
                m28782i5();
            }
        } finally {
            this.f24701b.m28864a(false);
        }
    }

    /* renamed from: l5 */
    public final void m28784l5(String str) {
        if (C7649b.m28834v(this.f24703d, str)) {
            this.f24702c.getEditableText().delete(m28779f5() - 1, m28779f5());
        }
    }

    /* renamed from: n5 */
    public final void m28785n5() {
        this.f24701b.m28864a(C7649b.m28823k(this.f24702c.getText().toString()));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C7647R.layout.lib_cal_activity_keyboard);
        KeyBoardView keyBoardView = (KeyBoardView) findViewById(C7647R.id.keyboard);
        this.f24700a = (GridView) keyBoardView.findViewById(C7647R.id.keyBoardView);
        this.f24702c = (EditText) keyBoardView.findViewById(C7647R.id.editText);
        C7652e c7652e = new C7652e(this);
        this.f24701b = c7652e;
        this.f24700a.setAdapter((ListAdapter) c7652e);
        this.f24702c.setEnabled(false);
        m28780h5();
        m28782i5();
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

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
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
