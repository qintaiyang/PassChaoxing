package com.chaoxing.mobile.note.p238ui;

import android.content.ClipData;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Patterns;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.InterfaceC17299a;
import com.chaoxing.mobile.note.widget.Listen2PasteEditText;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.open.SocialConstants;
import de.C32518b;
import de.C32535s;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import p540e9.C32778a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteLinkerActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public TextView f64839a;

    /* renamed from: b */
    public ImageView f64840b;

    /* renamed from: c */
    public EditText f64841c;

    /* renamed from: d */
    public EditText f64842d;

    /* renamed from: e */
    public Listen2PasteEditText f64843e;

    /* renamed from: f */
    public Button f64844f;

    /* renamed from: g */
    public View f64845g;

    /* renamed from: h */
    public String f64846h = "";

    /* renamed from: i */
    public boolean f64847i = false;

    /* renamed from: j */
    public CharSequence f64848j = "";

    /* renamed from: k */
    public Handler f64849k = new HandlerC18007a();

    /* renamed from: l */
    public TextWatcher f64850l = new C18009c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteLinkerActivity$a */
    public class HandlerC18007a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC18007a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(msg);
            if (msg.what == 1) {
                NoteLinkerActivity.this.f64849k.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.note.ui.x0
                    @Override // java.lang.Runnable
                    public final void run() {
                        NoteLinkerActivity.this.m70642s5();
                    }
                }, 15L);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteLinkerActivity$b */
    public class C18008b implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f64851a;

        public C18008b(final String val$strurl) {
            this.f64851a = val$strurl;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> apiResponse) {
            if (apiResponse.m132375f()) {
                NoteLinkerActivity.this.f64845g.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                NoteLinkerActivity.this.f64845g.setVisibility(8);
                String str = apiResponse.f125855c;
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.optInt("result", 0) == 1) {
                            NoteLinkerActivity.this.f64847i = true;
                            JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                            NoteLinkerActivity.this.f64841c.setText(jSONObject2.optString("title"));
                            NoteLinkerActivity.this.f64846h = jSONObject2.optString("imgUrl");
                            NoteLinkerActivity.this.m70641q5(this.f64851a);
                        } else {
                            NoteLinkerActivity.this.f64847i = false;
                            NoteLinkerActivity.this.m70641q5(this.f64851a);
                        }
                        return;
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                        return;
                    }
                }
                return;
            }
            apiResponse.m132373d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteLinkerActivity$c */
    public class C18009c implements TextWatcher {
        public C18009c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (s11.toString().length() >= 50) {
                C6518a.m23606k(NoteLinkerActivity.this, "标题限制在50字内").m23623s();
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
    /* renamed from: com.chaoxing.mobile.note.ui.NoteLinkerActivity$d */
    public class C18010d implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ int f64854a;

        /* renamed from: b */
        public final /* synthetic */ String f64855b;

        public C18010d(final int val$type, final String val$strurl) {
            this.f64854a = val$type;
            this.f64855b = val$strurl;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> apiResponse) {
            if (apiResponse.m132375f()) {
                NoteLinkerActivity.this.f64845g.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                NoteLinkerActivity.this.f64845g.setVisibility(8);
                String str = apiResponse.f125855c;
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.optInt("result", 0) != 1) {
                            NoteLinkerActivity.this.m70641q5(this.f64855b);
                            NoteLinkerActivity.this.f64849k.sendEmptyMessage(this.f64854a);
                            return;
                        }
                        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                        if (this.f64854a != 1 || TextUtils.isEmpty(NoteLinkerActivity.this.f64841c.getText())) {
                            NoteLinkerActivity.this.f64841c.setText(jSONObject2.optString("title"));
                        }
                        NoteLinkerActivity.this.f64846h = jSONObject2.optString("imgUrl");
                        NoteLinkerActivity.this.m70641q5(this.f64855b);
                        NoteLinkerActivity.this.f64849k.sendEmptyMessage(this.f64854a);
                        return;
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                        return;
                    }
                }
                return;
            }
            apiResponse.m132373d();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public int getBaseStatusBarColor() {
        return 0;
    }

    private void initView() {
        this.f64839a = (TextView) findViewById(C8207R.id.tv_linker_title);
        EditText editText = (EditText) findViewById(C8207R.id.et_linker_title);
        this.f64841c = editText;
        editText.addTextChangedListener(this.f64850l);
        this.f64841c.clearFocus();
        EditText editText2 = (EditText) findViewById(C8207R.id.et_share_info);
        this.f64842d = editText2;
        editText2.setVisibility(8);
        Listen2PasteEditText listen2PasteEditText = (Listen2PasteEditText) findViewById(C8207R.id.et_show_linker);
        this.f64843e = listen2PasteEditText;
        listen2PasteEditText.requestFocus();
        ImageView imageView = (ImageView) findViewById(C8207R.id.im_linker_close);
        this.f64840b = imageView;
        imageView.setOnClickListener(this);
        Button button = (Button) findViewById(C8207R.id.bn_submit_linker);
        this.f64844f = button;
        button.setOnClickListener(this);
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f64845g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f64843e.setIClipCallback(new Listen2PasteEditText.InterfaceC18784a() { // from class: com.chaoxing.mobile.note.ui.v0
            @Override // com.chaoxing.mobile.note.widget.Listen2PasteEditText.InterfaceC18784a
            /* renamed from: a */
            public final void mo72990a(String str) {
                NoteLinkerActivity.m70627U4(this.f67287a, str);
            }
        });
    }

    /* renamed from: j5 */
    public static boolean m70635j5(String str) {
        return Pattern.compile("[一-龥]").matcher(str).find();
    }

    /* renamed from: n5 */
    public static boolean m70637n5(String url) {
        return Patterns.WEB_URL.matcher(url).matches();
    }

    /* renamed from: g5 */
    public final String m70638g5() {
        runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.note.ui.w0
            @Override // java.lang.Runnable
            public final void run() {
                NoteLinkerActivity.m70626T4(this.f67333a);
            }
        });
        return this.f64848j.toString();
    }

    /* renamed from: q5 */
    public final void m70641q5(String strurl) {
        if (strurl.startsWith("https") || strurl.startsWith("http")) {
            this.f64843e.setText(strurl);
            this.f64843e.setFocusable(true);
            Listen2PasteEditText listen2PasteEditText = this.f64843e;
            listen2PasteEditText.setSelection(listen2PasteEditText.length());
        } else {
            this.f64843e.setText("http://" + strurl);
            this.f64843e.setFocusable(true);
            Listen2PasteEditText listen2PasteEditText2 = this.f64843e;
            listen2PasteEditText2.setSelection(listen2PasteEditText2.length());
        }
        TextUtils.isEmpty(strurl);
    }

    /* renamed from: s5 */
    public final void m70642s5() {
        String strTrim = this.f64841c.getText().toString().trim();
        String strTrim2 = this.f64842d.getText().toString().trim();
        String strTrim3 = this.f64843e.getText().toString().trim();
        if (!m70637n5(strTrim3) && !TextUtils.isEmpty(strTrim3)) {
            C6518a.m23605j(this, C8207R.string.note_weblink_input_error).m23623s();
            return;
        }
        if (TextUtils.isEmpty(strTrim)) {
            strTrim = "无标题链接";
        }
        if (TextUtils.isEmpty(strTrim3)) {
            C6518a.m23605j(this, C8207R.string.note_weblink_input).m23623s();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("title", strTrim);
        intent.putExtra("text", strTrim2 + "");
        intent.putExtra(SocialConstants.PARAM_IMG_URL, this.f64846h);
        intent.putExtra("linker_url", strTrim3 + "");
        setResult(-1, intent);
        finish();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m70626T4(NoteLinkerActivity noteLinkerActivity) {
        noteLinkerActivity.getClass();
        ClipData clipDataM133246d = C32778a.m133243c(noteLinkerActivity).m133246d();
        if (clipDataM133246d != null && clipDataM133246d.getItemCount() > 0) {
            noteLinkerActivity.f64848j = clipDataM133246d.getItemAt(0).coerceToText(noteLinkerActivity);
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m70627U4(NoteLinkerActivity noteLinkerActivity, String str) {
        noteLinkerActivity.getClass();
        String strTrim = str.toString().trim();
        noteLinkerActivity.f64847i = true;
        if (!TextUtils.isEmpty(strTrim)) {
            if (!strTrim.startsWith("https") && !strTrim.startsWith("http")) {
                strTrim = "http://" + strTrim;
                noteLinkerActivity.f64843e.setText(strTrim);
                noteLinkerActivity.f64843e.setFocusable(true);
                Listen2PasteEditText listen2PasteEditText = noteLinkerActivity.f64843e;
                listen2PasteEditText.setSelection(listen2PasteEditText.length());
            }
            noteLinkerActivity.m70640i5(strTrim, 3);
            return;
        }
        C6518a.m23605j(noteLinkerActivity, C8207R.string.note_weblink_input_error).m23623s();
    }

    private void initData() {
        String strM70638g5 = m70638g5();
        if (!TextUtils.isEmpty(strM70638g5) && m70637n5(strM70638g5)) {
            if (!strM70638g5.startsWith("https") && !strM70638g5.startsWith("http")) {
                strM70638g5 = "http://" + strM70638g5;
                this.f64843e.setText(strM70638g5);
                this.f64843e.setFocusable(true);
                Listen2PasteEditText listen2PasteEditText = this.f64843e;
                listen2PasteEditText.setSelection(listen2PasteEditText.length());
            }
            this.f64843e.setText("" + strM70638g5);
            this.f64843e.setFocusable(true);
            Listen2PasteEditText listen2PasteEditText2 = this.f64843e;
            listen2PasteEditText2.setSelection(listen2PasteEditText2.length());
            m70639h5(strM70638g5);
        }
    }

    /* renamed from: l5 */
    public static boolean m70636l5(String str) {
        return Pattern.compile("^((https|http|ftp|rtsp|mms)?://)?(([0-9a-z_!~*'().&=+$%-]+: )?[0-9a-z_!~*'().&=+$%-]+@)?(([0-9]{1,3}\\.){3}[0-9]{1,3}|(([0-9a-z][0-9a-z-]{0,61})?[0-9a-z]+\\.)?([0-9a-z][0-9a-z-]{0,61})?[0-9a-z]\\.(com.cn|net.cn|org.cn|gov.cn|com.hk|公司|中国|网络|com|net|org|int|edu|gov|mil|arpa|Asia|biz|info|name|pro|coop|aero|museum|ac|ad|ae|af|ag|ai|al|am|an|ao|aq|ar|as|at|au|aw|az|ba|bb|bd|be|bf|bg|bh|bi|bj|bm|bn|bo|br|bs|bt|bv|bw|by|bz|ca|cc|cf|cg|ch|ci|ck|cl|cm|cn|co|cq|cr|cu|cv|cx|cy|cz|de|dj|dk|dm|do|dz|ec|ee|eg|eh|es|et|ev|fi|fj|fk|fm|fo|fr|ga|gb|gd|ge|gf|gh|gi|gl|gm|gn|gp|gr|gt|gu|gw|gy|hk|hm|hn|hr|ht|hu|id|ie|il|in|io|iq|ir|is|it|jm|jo|jp|ke|kg|kh|ki|km|kn|kp|kr|kw|ky|kz|la|lb|lc|li|lk|lr|ls|lt|lu|lv|ly|ma|mc|md|me|mg|mh|ml|mm|mn|mo|mp|mq|mr|ms|mt|mv|mw|mx|my|mz|na|nc|ne|nf|ng|ni|nl|no|np|nr|nt|nu|nz|om|pa|pe|pf|pg|ph|pk|pl|pm|pn|pr|pt|pw|py|qa|re|ro|ru|rw|sa|sb|sc|sd|se|sg|sh|si|sj|sk|sl|sm|sn|so|sr|st|su|sy|sz|tc|td|tf|tg|th|tj|tk|tm|tn|to|tp|tr|tt|tv|tw|tz|ua|ug|uk|us|uy|va|vc|ve|vg|vn|vu|wf|ws|ye|yu|za|zm|zr|zw))(:[0-9]{1,4})?((/?)|(/[0-9a-z_!~*'().;?:@&=+$,%#-]+)+/?)$").matcher(str.toLowerCase()).matches();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: h5 */
    public final void m70639h5(final String strurl) {
        ((InterfaceC17299a) C32535s.m132430b().m135168c("https://sharewh.chaoxing.com/").m160426g(InterfaceC17299a.class)).m66983a(C21883s.m87097i6(strurl)).observe(this, new C18008b(strurl));
    }

    /* renamed from: i5 */
    public final void m70640i5(final String strurl, int type) {
        ((InterfaceC17299a) C32535s.m132430b().m135168c("https://sharewh.chaoxing.com/").m160426g(InterfaceC17299a.class)).m66983a(C21883s.m87097i6(strurl)).observe(this, new C18010d(type, strurl));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C8207R.id.im_linker_close) {
            finish();
        } else if (id2 == C8207R.id.bn_submit_linker) {
            String strTrim = this.f64843e.getText().toString().trim();
            if (!TextUtils.isEmpty(strTrim)) {
                if (!strTrim.startsWith("https") && !strTrim.startsWith("http")) {
                    strTrim = "http://" + strTrim;
                    this.f64843e.setText(strTrim);
                    this.f64843e.setFocusable(true);
                    Listen2PasteEditText listen2PasteEditText = this.f64843e;
                    listen2PasteEditText.setSelection(listen2PasteEditText.length());
                }
                m70640i5(strTrim, 1);
            } else {
                C6518a.m23605j(this, C8207R.string.note_weblink_input_error).m23623s();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_linker_ui);
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().getDecorView().setSystemUiVisibility(1280);
        }
        C18492b.m72522b(this);
        initView();
        initData();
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
