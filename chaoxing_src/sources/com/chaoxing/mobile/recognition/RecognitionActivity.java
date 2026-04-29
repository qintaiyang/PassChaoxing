package com.chaoxing.mobile.recognition;

import android.content.ClipData;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import bi.C2977b;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.recognition.C20753a;
import com.chaoxing.mobile.recognition.WordBean;
import com.chaoxing.ocr.p261ui.camera.CameraActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import java.util.List;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import p1157zh.InterfaceC41941b;
import p540e9.C32778a;
import p719kl.C35319a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RecognitionActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: m */
    public static final int f76213m = 1;

    /* renamed from: n */
    public static final String f76214n = "receive_content";

    /* renamed from: a */
    public TextView f76215a;

    /* renamed from: b */
    public EditText f76216b;

    /* renamed from: c */
    public RelativeLayout f76217c;

    /* renamed from: d */
    public RelativeLayout f76218d;

    /* renamed from: e */
    public RelativeLayout f76219e;

    /* renamed from: f */
    public ImageView f76220f;

    /* renamed from: g */
    public ImageView f76221g;

    /* renamed from: h */
    public ImageView f76222h;

    /* renamed from: i */
    public Button f76223i;

    /* renamed from: j */
    public Button f76224j;

    /* renamed from: k */
    public TextView f76225k;

    /* renamed from: l */
    public View f76226l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.recognition.RecognitionActivity$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC20747a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC20747a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            Rect rect = new Rect();
            RecognitionActivity.this.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            if (RecognitionActivity.this.getWindow().getDecorView().getRootView().getHeight() - rect.bottom > 200) {
                return;
            }
            RecognitionActivity.this.m82101g5(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.recognition.RecognitionActivity$b */
    public class C20748b implements C20753a.b {
        public C20748b() {
        }

        @Override // com.chaoxing.mobile.recognition.C20753a.b
        public void onResult(String result) {
            RecognitionActivity.this.m82099a5(result);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.recognition.RecognitionActivity$c */
    public class C20749c implements Observer<C32518b<Result>> {
        public C20749c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (!response.m132375f() && response.m132376g()) {
                Result result = response.f125855c;
                if (result.getStatus() == 1) {
                    try {
                        JSONObject jSONObject = new JSONObject(result.getRawData());
                        String string = jSONObject.getJSONObject("data").getString("url");
                        String string2 = jSONObject.getJSONObject("data").getString("logo");
                        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                            return;
                        }
                        AttWebPage attWebPage = new AttWebPage();
                        attWebPage.setTitle("文字识别结果");
                        attWebPage.setLogo(string2);
                        attWebPage.setUrl(string);
                        RecognitionActivity.this.m82102h5(attWebPage);
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.recognition.RecognitionActivity$d */
    public class C20750d extends AbstractC33340c<Result> {
        public C20750d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            Result result = new Result();
            String strString = responseBody.string();
            if (C26117w.m106867s(strString)) {
                return result;
            }
            result.setRawData(strString);
            DataParser.parseResultStatus(RecognitionActivity.this, result);
            return result;
        }
    }

    /* renamed from: b5 */
    private void m82095b5() {
        this.f76223i.setOnClickListener(this);
        this.f76224j.setOnClickListener(this);
        this.f76215a.setOnClickListener(this);
        this.f76217c.setOnClickListener(this);
        this.f76218d.setOnClickListener(this);
        this.f76219e.setOnClickListener(this);
    }

    /* renamed from: e5 */
    private void m82097e5() {
        View viewFindViewById = findViewById(C8207R.id.titleBar);
        this.f76226l = viewFindViewById;
        this.f76223i = (Button) viewFindViewById.findViewById(C8207R.id.btnLeft);
        this.f76224j = (Button) this.f76226l.findViewById(C8207R.id.btnRight);
        TextView textView = (TextView) this.f76226l.findViewById(C8207R.id.tvTitle);
        this.f76225k = textView;
        textView.setText("文字识别结果");
        this.f76224j.setText("");
        this.f76224j.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.recognition_finish, 0, 0, 0);
        this.f76224j.setVisibility(0);
    }

    /* renamed from: g5 */
    public final void m82101g5(boolean flag) {
        this.f76216b.setFocusable(flag);
        this.f76216b.setFocusableInTouchMode(flag);
        if (flag) {
            this.f76216b.requestFocus();
            this.f76216b.setSelection(0);
            ((InputMethodManager) getSystemService("input_method")).showSoftInput(this.f76216b, 0);
        }
    }

    /* renamed from: h5 */
    public final void m82102h5(AttWebPage attWebPage) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(25);
        sourceData.setAttWebPage(attWebPage);
        C13449m.m51823M(this, sourceData);
    }

    /* renamed from: i5 */
    public final void m82103i5() {
        Intent intent = new Intent(this, (Class<?>) CameraActivity.class);
        intent.putExtra(CameraActivity.f86730y, C35319a.m140660a(getApplication()).getAbsolutePath());
        intent.putExtra(CameraActivity.f86731z, CameraActivity.f86722A);
        startActivityForResult(intent, 1);
    }

    /* renamed from: c5 */
    private void m82096c5() {
        String stringExtra = getIntent().getStringExtra(f76214n);
        if (!TextUtils.isEmpty(stringExtra)) {
            m82099a5(stringExtra);
        }
    }

    private void initView() {
        m82097e5();
        EditText editText = (EditText) findViewById(C8207R.id.edt_content);
        this.f76216b = editText;
        editText.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC20747a());
        this.f76215a = (TextView) findViewById(C8207R.id.tv_start_camera);
        this.f76217c = (RelativeLayout) findViewById(C8207R.id.rl_copy);
        this.f76218d = (RelativeLayout) findViewById(C8207R.id.rl_forword);
        this.f76219e = (RelativeLayout) findViewById(C8207R.id.rl_edit);
        this.f76220f = (ImageView) findViewById(C8207R.id.iv_copy);
        this.f76221g = (ImageView) findViewById(C8207R.id.iv_forword);
        this.f76222h = (ImageView) findViewById(C8207R.id.iv_edit);
        m82095b5();
    }

    /* renamed from: X4 */
    public final void m82098X4(String content) {
        C32778a.m133243c(this).m133251i(ClipData.newPlainText("text", content));
        C6518a.m23606k(this, "复制成功").m23623s();
    }

    /* renamed from: a5 */
    public final void m82099a5(final String result) {
        C6335d.m22919d().mo22954v("识别的文字:    " + result);
        try {
            List<WordBean.WordsResultBean> words_result = ((WordBean) C2977b.m4394a(result, WordBean.class)).getWords_result();
            StringBuilder sb2 = new StringBuilder();
            for (int i11 = 0; i11 < words_result.size(); i11++) {
                sb2.append(words_result.get(i11).getWords() + "\n");
            }
            this.f76216b.setText(sb2);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: f5 */
    public final void m82100f5(String content) {
        ((InterfaceC41941b) C32535s.m132430b().m135176k(new C20750d()).m135168c("https://appswh.chaoxing.com/").m160426g(InterfaceC41941b.class)).m169813v(AccountManager.m97946E().m97969F().getPuid(), content).observe(this, new C20749c());
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == -1) {
            C20753a.m82110a(this, this, C35319a.m140660a(getApplicationContext()).getAbsolutePath(), new C20748b());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        String strTrim = this.f76216b.getText().toString().trim();
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft || id2 == C8207R.id.btnRight) {
            finish();
        } else if (id2 == C8207R.id.tv_start_camera) {
            m82103i5();
        } else if (id2 == C8207R.id.rl_copy) {
            if (TextUtils.isEmpty(strTrim)) {
                C6518a.m23606k(this, "文字为空").m23623s();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            m82098X4(strTrim);
        } else if (id2 == C8207R.id.rl_forword) {
            if (TextUtils.isEmpty(strTrim)) {
                C6518a.m23606k(this, "文字为空").m23623s();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            m82100f5(strTrim);
        } else if (id2 == C8207R.id.rl_edit && this.f76216b.length() > 0) {
            m82101g5(true);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_recognition_text);
        initView();
        m82096c5();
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
