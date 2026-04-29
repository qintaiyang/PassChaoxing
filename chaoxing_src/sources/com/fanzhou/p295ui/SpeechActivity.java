package com.fanzhou.p295ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.libspeechrecognizer.C8179c;
import com.fanzhou.C25727R;
import com.fanzhou.document.ChineseWordInfo;
import com.fanzhou.document.SpeechInfo;
import com.fanzhou.document.WordInfo;
import com.fanzhou.widget.CircleShapeView;
import com.fanzhou.widget.HeartBeatShapeView;
import com.iflytek.cloud.InitListener;
import com.iflytek.cloud.RecognizerListener;
import com.iflytek.cloud.RecognizerResult;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechRecognizer;
import com.iflytek.cloud.SpeechUtility;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.connect.common.Constants;
import ie.C33960f;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SpeechActivity extends DefaultActivity implements View.OnClickListener {

    /* renamed from: j */
    public static final String f100126j = "SpeechActivity";

    /* renamed from: k */
    public static final int f100127k = 1;

    /* renamed from: l */
    public static final int f100128l = 0;

    /* renamed from: m */
    public static final int f100129m = 2;

    /* renamed from: n */
    public static final int f100130n = 3;

    /* renamed from: o */
    public static final int f100131o = 4;

    /* renamed from: p */
    public static final int f100132p = 5;

    /* renamed from: a */
    public SpeechRecognizer f100133a;

    /* renamed from: b */
    public TextView f100134b;

    /* renamed from: d */
    public boolean f100136d;

    /* renamed from: e */
    public HeartBeatShapeView f100137e;

    /* renamed from: g */
    public boolean f100139g;

    /* renamed from: h */
    public SpeechInfo f100140h;

    /* renamed from: c */
    public InitListener f100135c = new C26074a();

    /* renamed from: f */
    public Handler f100138f = new HandlerC26076c();

    /* renamed from: i */
    public RecognizerListener f100141i = new C26077d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.ui.SpeechActivity$a */
    public class C26074a implements InitListener {
        public C26074a() {
        }

        @Override // com.iflytek.cloud.InitListener
        public void onInit(int code) {
            C6335d.m22919d().mo22905d(SpeechActivity.f100126j, "SpeechRecognizer init() code = " + code);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.ui.SpeechActivity$b */
    public class RunnableC26075b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ CircleShapeView val$child;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.ui.SpeechActivity$b$a */
        public class a implements CircleShapeView.InterfaceC26123c {
            public a() {
            }

            @Override // com.fanzhou.widget.CircleShapeView.InterfaceC26123c
            /* renamed from: a */
            public void mo106506a() {
                String string = SpeechActivity.this.f100134b.getText().toString();
                if (string != null && !string.equals("")) {
                    Intent intent = new Intent();
                    intent.putExtra("result", string);
                    SpeechInfo speechInfo = SpeechActivity.this.f100140h;
                    if (speechInfo != null) {
                        intent.putExtra("parcelObject", speechInfo);
                    }
                    SpeechActivity.this.setResult(-1, intent);
                }
                SpeechActivity.this.finish();
            }
        }

        public RunnableC26075b(final CircleShapeView val$child) {
            this.val$child = val$child;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.val$child.m106971g(new a());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.ui.SpeechActivity$c */
    public class HandlerC26076c extends Handler {
        private boolean hasResult;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private int bigVoiceValueTime = 0;
        private int startParse = 0;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.ui.SpeechActivity$c$a */
        public class a implements HeartBeatShapeView.InterfaceC26133d {
            public a() {
            }

            @Override // com.fanzhou.widget.HeartBeatShapeView.InterfaceC26133d
            /* renamed from: a */
            public void mo106507a() {
                String string = SpeechActivity.this.f100134b.getText().toString();
                if (string == null || string.equals("")) {
                    return;
                }
                SpeechActivity.this.onBackPressed();
            }
        }

        public HandlerC26076c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(msg);
            String string = SpeechActivity.this.f100134b.getText().toString();
            int i11 = msg.what;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 != 4) {
                                if (i11 == 5) {
                                    SpeechActivity.this.f100134b.setHint("没有网络");
                                }
                            } else {
                                this.startParse++;
                            }
                        } else {
                            if (!this.hasResult && this.startParse == 0) {
                                SpeechActivity.this.f100134b.setHint("未识别出您的语音。");
                            }
                            SpeechActivity.this.f100137e.m107014y(new a());
                        }
                    } else {
                        if (string == null || string.equals("")) {
                            this.hasResult = false;
                            this.bigVoiceValueTime = 0;
                            SpeechActivity.this.f100134b.setHint("请开始讲话");
                        }
                        SpeechActivity.this.f100137e.m107013x();
                    }
                } else {
                    int iIntValue = ((Integer) msg.obj).intValue();
                    if (iIntValue > 10) {
                        this.bigVoiceValueTime++;
                    }
                    if (this.bigVoiceValueTime > 5 && SpeechActivity.this.f100139g && (string == null || string.equals(""))) {
                        SpeechActivity.this.f100134b.setHint("正在识别...");
                    }
                    SpeechActivity.this.f100137e.m107012w(iIntValue);
                }
            } else {
                String str = (String) msg.obj;
                if (str != null && !str.equals("")) {
                    this.hasResult = true;
                }
                SpeechActivity.this.f100134b.setText(string + str);
                this.startParse = this.startParse - 1;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.ui.SpeechActivity$d */
    public class C26077d implements RecognizerListener {
        public C26077d() {
        }

        /* renamed from: a */
        private SpeechInfo m106508a(String resultString) {
            SpeechInfo speechInfo;
            SpeechInfo speechInfo2 = null;
            try {
                speechInfo = new SpeechInfo();
            } catch (JSONException e11) {
                e = e11;
            }
            try {
                JSONObject jSONObject = new JSONObject(resultString);
                speechInfo.setNumberOfSententce(jSONObject.optInt("sn"));
                speechInfo.setLastSententce(jSONObject.optBoolean(SpeechInfo.IS_LAST_SENTENCE));
                speechInfo.setBegin(jSONObject.optInt(SpeechInfo.BEGIN));
                speechInfo.setEnd(jSONObject.optInt("end"));
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ws");
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.opt(i11);
                    WordInfo wordInfo = new WordInfo();
                    wordInfo.setBegin(jSONObject2.optInt(SpeechInfo.BEGIN));
                    JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray(SpeechInfo.CHINESE_WORD);
                    for (int i12 = 0; i12 < jSONArrayOptJSONArray2.length(); i12++) {
                        ChineseWordInfo chineseWordInfo = new ChineseWordInfo();
                        JSONObject jSONObject3 = (JSONObject) jSONArrayOptJSONArray2.opt(i12);
                        chineseWordInfo.setWord(jSONObject3.optString(SpeechInfo.WORD));
                        chineseWordInfo.setScore(jSONObject3.optInt(SpeechInfo.SCORE));
                        wordInfo.addChineseWordInfos(chineseWordInfo);
                    }
                    speechInfo.addWords(wordInfo);
                }
                return speechInfo;
            } catch (JSONException e12) {
                e = e12;
                speechInfo2 = speechInfo;
                e.printStackTrace();
                return speechInfo2;
            }
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onResult(RecognizerResult results, boolean isLast) {
            if (isLast) {
                SpeechActivity.this.f100138f.sendEmptyMessage(3);
            } else {
                SpeechActivity.this.f100138f.sendEmptyMessage(4);
                SpeechInfo speechInfoM106508a = m106508a(results.getResultString());
                SpeechActivity.this.f100140h = speechInfoM106508a;
                String str = "";
                if (speechInfoM106508a != null) {
                    Iterator<WordInfo> it = speechInfoM106508a.getWords().iterator();
                    while (it.hasNext()) {
                        for (ChineseWordInfo chineseWordInfo : it.next().getChineseWordInfos()) {
                            str = str + chineseWordInfo.getWord();
                            C6335d.m22919d().mo22905d(SpeechActivity.f100126j, "onResult " + chineseWordInfo.getWord() + ", " + chineseWordInfo.getScore());
                        }
                    }
                }
                SpeechActivity.this.f100138f.obtainMessage(0, str).sendToTarget();
            }
            C6335d.m22919d().mo22909i(SpeechActivity.f100126j, "onResult " + results.getResultString() + ", isLast " + isLast);
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onVolumeChanged(int volume, byte[] bytes) {
            SpeechActivity.this.f100138f.obtainMessage(1, Integer.valueOf(volume)).sendToTarget();
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onBeginOfSpeech() {
            C6335d.m22919d().mo22909i(SpeechActivity.f100126j, "onBeginOfSpeech");
            SpeechActivity.this.f100138f.sendEmptyMessage(2);
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onEndOfSpeech() {
            C6335d.m22919d().mo22909i(SpeechActivity.f100126j, "onEndOfSpeech");
            SpeechActivity.this.f100138f.sendEmptyMessage(3);
            SpeechActivity.this.f100139g = false;
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onError(SpeechError error) {
            C6335d.m22919d().mo22909i(SpeechActivity.f100126j, "onError " + error.getPlainDescription(true));
            SpeechActivity.this.f100138f.sendEmptyMessage(3);
            SpeechActivity.this.f100139g = false;
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onEvent(int i11, int i12, int i22, Bundle bundle) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.ui.SpeechActivity$e */
    public class C26078e implements HeartBeatShapeView.InterfaceC26133d {
        public C26078e() {
        }

        @Override // com.fanzhou.widget.HeartBeatShapeView.InterfaceC26133d
        /* renamed from: a */
        public void mo106507a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.ui.SpeechActivity$f */
    public class RunnableC26079f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC26079f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SpeechActivity.this.f100133a.startListening(SpeechActivity.this.f100141i);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: e5 */
    private void m106502e5() {
        this.f100136d = true;
        Button button = (Button) findViewById(C25727R.id.btnStartSpeech);
        Button button2 = (Button) findViewById(C25727R.id.btnEndSpeech);
        this.f100134b = (TextView) findViewById(C25727R.id.tvContent);
        button.bringToFront();
        button2.bringToFront();
        button.setOnClickListener(this);
        button2.setOnClickListener(this);
        this.f100137e = (HeartBeatShapeView) findViewById(C25727R.id.myHeartBeatShapeView);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f100136d = false;
        m106505h5();
        CircleShapeView circleShapeView = new CircleShapeView(this);
        setContentView(circleShapeView);
        circleShapeView.post(new RunnableC26075b(circleShapeView));
    }

    /* renamed from: f5 */
    public void m106503f5() {
        this.f100133a.setParameter("language", "zh_cn");
        this.f100133a.setParameter(SpeechConstant.ACCENT, "mandarin");
        this.f100133a.setParameter(SpeechConstant.VAD_BOS, "4000");
        this.f100133a.setParameter(SpeechConstant.VAD_EOS, Constants.DEFAULT_UIN);
        this.f100133a.setParameter(SpeechConstant.ASR_PTT, "1");
        this.f100133a.setParameter(SpeechConstant.ASR_AUDIO_PATH, "/sdcard/iflytek/wavaudio.pcm");
    }

    /* renamed from: h5 */
    public final void m106505h5() {
        String string = this.f100134b.getText().toString();
        if (string == null || string.equals("")) {
            this.f100134b.setHint("未识别出您的语音。");
        }
        this.f100139g = false;
        C6335d.m22919d().mo22909i(f100126j, "stopListening");
        this.f100133a.stopListening();
        this.f100133a.cancel();
        this.f100137e.m107014y(new C26078e());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f100137e.m107008s();
        super.onDestroy();
        SpeechRecognizer speechRecognizer = this.f100133a;
        if (speechRecognizer != null) {
            speechRecognizer.cancel();
            this.f100133a.destroy();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: g5 */
    public final void m106504g5(View view) {
        if (!C33960f.m137136l(this)) {
            this.f100138f.sendEmptyMessage(5);
            return;
        }
        this.f100139g = true;
        C6335d.m22919d().mo22909i(f100126j, "startListening");
        m106503f5();
        view.postDelayed(new RunnableC26079f(), 100L);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C25727R.id.btnStartSpeech) {
            if (!this.f100139g) {
                m106504g5(view);
            } else {
                m106505h5();
            }
        } else if (id2 == C25727R.id.btnEndSpeech) {
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.activity_speech);
        m106502e5();
        C8179c.m31363a(this);
        if (this.f100133a == null) {
            this.f100133a = SpeechRecognizer.createRecognizer(this, this.f100135c);
        }
        m106504g5(this.f100137e);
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

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        SpeechUtility.getUtility().checkServiceInstalled();
        super.onResume();
        if (!this.f100136d) {
            setContentView(C25727R.layout.activity_speech);
        }
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
