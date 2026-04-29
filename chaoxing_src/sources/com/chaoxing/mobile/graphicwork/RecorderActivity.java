package com.chaoxing.mobile.graphicwork;

import android.content.Intent;
import android.media.MediaRecorder;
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
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.graphicwork.HeartBeatShapeView1;
import com.fanzhou.document.ChineseWordInfo;
import com.fanzhou.document.SpeechInfo;
import com.fanzhou.document.WordInfo;
import com.iflytek.cloud.InitListener;
import com.iflytek.cloud.RecognizerListener;
import com.iflytek.cloud.RecognizerResult;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechRecognizer;
import com.iflytek.cloud.SpeechUtility;
import com.ksyun.media.streamer.kit.StreamerConstants;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.connect.common.Constants;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class RecorderActivity extends DefaultActivity {

    /* renamed from: s */
    public static final String f46406s = "RecorderActivity";

    /* renamed from: t */
    public static final int f46407t = 0;

    /* renamed from: u */
    public static final int f46408u = 1;

    /* renamed from: v */
    public static final int f46409v = 4;

    /* renamed from: w */
    public static final int f46410w = 7;

    /* renamed from: x */
    public static final int f46411x = 6;

    /* renamed from: y */
    public static final int f46412y = 5;

    /* renamed from: b */
    public SpeechRecognizer f46414b;

    /* renamed from: c */
    public TextView f46415c;

    /* renamed from: d */
    public Button f46416d;

    /* renamed from: e */
    public Button f46417e;

    /* renamed from: f */
    public TextView f46418f;

    /* renamed from: g */
    public TextView f46419g;

    /* renamed from: i */
    public MediaRecorder f46421i;

    /* renamed from: j */
    public String f46422j;

    /* renamed from: k */
    public File f46423k;

    /* renamed from: l */
    public HeartBeatShapeView1 f46424l;

    /* renamed from: n */
    public boolean f46426n;

    /* renamed from: o */
    public SpeechInfo f46427o;

    /* renamed from: a */
    public InitListener f46413a = new C13481a();

    /* renamed from: h */
    public boolean f46420h = false;

    /* renamed from: m */
    public long f46425m = 0;

    /* renamed from: p */
    public RecognizerListener f46428p = new C13483c();

    /* renamed from: q */
    public Handler f46429q = new HandlerC13488h(this, null);

    /* renamed from: r */
    public long f46430r = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.graphicwork.RecorderActivity$a */
    public class C13481a implements InitListener {
        public C13481a() {
        }

        @Override // com.iflytek.cloud.InitListener
        public void onInit(int code) {
            C6335d.m22919d().mo22905d(RecorderActivity.f46406s, "SpeechRecognizer init() code = " + code);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.graphicwork.RecorderActivity$b */
    public class RunnableC13482b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC13482b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            RecorderActivity.this.f46414b.startListening(RecorderActivity.this.f46428p);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.graphicwork.RecorderActivity$c */
    public class C13483c implements RecognizerListener {
        public C13483c() {
        }

        /* renamed from: a */
        public final SpeechInfo m52011a(String resultString) {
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
                RecorderActivity.this.f46429q.sendEmptyMessage(4);
            } else {
                RecorderActivity.this.f46429q.sendEmptyMessage(5);
                SpeechInfo speechInfoM52011a = m52011a(results.getResultString());
                RecorderActivity.this.f46427o = speechInfoM52011a;
                String str = "";
                if (speechInfoM52011a != null) {
                    Iterator<WordInfo> it = speechInfoM52011a.getWords().iterator();
                    while (it.hasNext()) {
                        for (ChineseWordInfo chineseWordInfo : it.next().getChineseWordInfos()) {
                            str = str + chineseWordInfo.getWord();
                            C6335d.m22919d().mo22905d(RecorderActivity.f46406s, "onResult " + chineseWordInfo.getWord() + ", " + chineseWordInfo.getScore());
                        }
                    }
                }
                RecorderActivity.this.f46429q.obtainMessage(7, str).sendToTarget();
            }
            C6335d.m22919d().mo22909i(RecorderActivity.f46406s, "onResult " + results.getResultString() + ", isLast " + isLast);
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onVolumeChanged(int volume, byte[] bytes) {
            RecorderActivity.this.f46429q.obtainMessage(0, Integer.valueOf(volume)).sendToTarget();
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onBeginOfSpeech() {
            C6335d.m22919d().mo22909i(RecorderActivity.f46406s, "onBeginOfSpeech");
            RecorderActivity.this.f46429q.sendEmptyMessage(6);
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onEndOfSpeech() {
            C6335d.m22919d().mo22909i(RecorderActivity.f46406s, "onEndOfSpeech");
            RecorderActivity.this.f46429q.sendEmptyMessage(4);
            RecorderActivity.this.f46426n = false;
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onError(SpeechError error) {
            C6335d.m22919d().mo22909i(RecorderActivity.f46406s, "onError " + error.getPlainDescription(true));
            RecorderActivity.this.f46429q.sendEmptyMessage(4);
            RecorderActivity.this.f46426n = false;
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onEvent(int i11, int i12, int i22, Bundle bundle) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.graphicwork.RecorderActivity$d */
    public class ViewOnLongClickListenerC13484d implements View.OnLongClickListener {
        public ViewOnLongClickListenerC13484d() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) throws IllegalStateException, IOException {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            RecorderActivity.this.f46420h = true;
            RecorderActivity.this.f46419g.setVisibility(8);
            RecorderActivity.this.m52009y5();
            RecorderActivity.this.m52004A5();
            RecorderActivity.this.f46424l.m51982x();
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.graphicwork.RecorderActivity$e */
    public class ViewOnTouchListenerC13485e implements View.OnTouchListener {
        public ViewOnTouchListenerC13485e() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) throws IllegalStateException {
            if (RecorderActivity.this.f46420h && event.getAction() == 1) {
                RecorderActivity.this.m52010z5();
                RecorderActivity.this.m52006u5();
                RecorderActivity.this.f46420h = false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.graphicwork.RecorderActivity$f */
    public class ViewOnClickListenerC13486f implements View.OnClickListener {
        public ViewOnClickListenerC13486f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws IllegalStateException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            RecorderActivity.this.m52010z5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.graphicwork.RecorderActivity$g */
    public class C13487g implements HeartBeatShapeView1.InterfaceC13480d {
        public C13487g() {
        }

        @Override // com.chaoxing.mobile.graphicwork.HeartBeatShapeView1.InterfaceC13480d
        /* renamed from: a */
        public void mo51984a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.graphicwork.RecorderActivity$h */
    public class HandlerC13488h extends Handler {
        private static final int CHECK_USER_VOICE = 2;
        private int bigVoiceValueTime;
        private boolean hasResult;
        public transient NBSRunnableInspect nbsHandler;
        private int startParse;
        final /* synthetic */ RecorderActivity this$0;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.graphicwork.RecorderActivity$h$a */
        public class a implements HeartBeatShapeView1.InterfaceC13480d {
            public a() {
            }

            @Override // com.chaoxing.mobile.graphicwork.HeartBeatShapeView1.InterfaceC13480d
            /* renamed from: a */
            public void mo51984a() {
                String string = HandlerC13488h.this.this$0.f46415c.getText().toString();
                if (string == null || string.equals("")) {
                    return;
                }
                HandlerC13488h.this.this$0.finish();
            }
        }

        private HandlerC13488h(final RecorderActivity this$0) {
            this.nbsHandler = new NBSRunnableInspect();
            this.this$0 = this$0;
            this.bigVoiceValueTime = 0;
            this.startParse = 0;
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            String string = this.this$0.f46415c.getText().toString();
            int i11 = msg.what;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 4) {
                        if (i11 != 5) {
                            if (i11 != 6) {
                                if (i11 == 7) {
                                    String str = (String) msg.obj;
                                    if (str != null && !str.equals("")) {
                                        this.hasResult = true;
                                    }
                                    this.this$0.f46415c.setText(string + str);
                                    this.startParse = this.startParse - 1;
                                }
                            } else {
                                if (string == null || string.equals("")) {
                                    this.hasResult = false;
                                    this.bigVoiceValueTime = 0;
                                    this.this$0.f46415c.setHint("请开始讲话");
                                }
                                this.this$0.f46424l.m51982x();
                            }
                        } else {
                            this.startParse++;
                        }
                    } else {
                        if (!this.hasResult && this.startParse == 0) {
                            this.this$0.f46415c.setHint("未识别出您的语音。");
                            this.this$0.m52006u5();
                        }
                        this.this$0.f46424l.m51983y(new a());
                    }
                } else {
                    RecorderActivity recorderActivity = this.this$0;
                    recorderActivity.f46425m = RecorderActivity.m51991b5(recorderActivity);
                    this.this$0.f46418f.setText(C13490a.m52015b(this.this$0.f46425m));
                    this.this$0.m52004A5();
                }
            } else {
                int iIntValue = ((Integer) msg.obj).intValue();
                if (iIntValue > 10) {
                    this.bigVoiceValueTime++;
                }
                if (this.bigVoiceValueTime > 5 && this.this$0.f46426n && (string == null || string.equals(""))) {
                    this.this$0.f46415c.setHint("正在识别...");
                }
                this.this$0.f46424l.m51981w(iIntValue);
            }
            super.handleMessage(msg);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ HandlerC13488h(RecorderActivity recorderActivity, C13481a c13481a) {
            this(recorderActivity);
            this.nbsHandler = new NBSRunnableInspect();
        }
    }

    /* renamed from: b5 */
    public static /* synthetic */ long m51991b5(RecorderActivity recorderActivity) {
        long j11 = recorderActivity.f46430r + 1;
        recorderActivity.f46430r = j11;
        return j11;
    }

    private void initView() {
        this.f46416d = (Button) findViewById(C8207R.id.btnStartSpeech);
        this.f46417e = (Button) findViewById(C8207R.id.btnEndSpeech);
        this.f46418f = (TextView) findViewById(C8207R.id.time_count);
        this.f46424l = (HeartBeatShapeView1) findViewById(C8207R.id.myHeartBeatShapeView);
        this.f46415c = (TextView) findViewById(C8207R.id.tvContent);
        this.f46419g = (TextView) findViewById(C8207R.id.tv_down_speak);
        m52003v5();
    }

    /* renamed from: v5 */
    private void m52003v5() {
        this.f46416d.setOnLongClickListener(new ViewOnLongClickListenerC13484d());
        this.f46416d.setOnTouchListener(new ViewOnTouchListenerC13485e());
        this.f46417e.setOnClickListener(new ViewOnClickListenerC13486f());
    }

    /* renamed from: A5 */
    public void m52004A5() {
        this.f46429q.sendEmptyMessageDelayed(1, 1000L);
    }

    /* renamed from: u5 */
    public final void m52006u5() {
        UploadRecorderInfo uploadRecorderInfo = new UploadRecorderInfo();
        uploadRecorderInfo.setAudioPath(this.f46423k.getAbsolutePath());
        uploadRecorderInfo.setAudioName(this.f46423k.getName());
        uploadRecorderInfo.setAudioLegth(this.f46425m);
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putSerializable("recorder", uploadRecorderInfo);
        intent.putExtra("args", bundle);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: w5 */
    public void m52007w5() {
        this.f46414b.setParameter("params", null);
        this.f46414b.setParameter("language", "zh_cn");
        this.f46414b.setParameter(SpeechConstant.ACCENT, "mandarin");
        this.f46414b.setParameter(SpeechConstant.VAD_BOS, "4000");
        this.f46414b.setParameter(SpeechConstant.VAD_EOS, Constants.DEFAULT_UIN);
        this.f46414b.setParameter(SpeechConstant.ASR_PTT, "1");
        this.f46414b.setParameter(SpeechConstant.AUDIO_FORMAT, "wav");
        this.f46414b.setParameter(SpeechConstant.ASR_AUDIO_PATH, this.f46423k.getAbsolutePath());
    }

    /* renamed from: y5 */
    public final void m52009y5() throws IllegalStateException, IOException {
        this.f46418f.setVisibility(0);
        if (this.f46421i == null) {
            this.f46421i = new MediaRecorder();
        }
        try {
            this.f46421i.reset();
            this.f46421i.setAudioSource(1);
            this.f46421i.setOutputFormat(2);
            this.f46421i.setAudioChannels(2);
            this.f46421i.setAudioEncoder(1);
            this.f46421i.setAudioEncodingBitRate(16);
            this.f46421i.setAudioSamplingRate(StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE);
            this.f46421i.setOutputFile(this.f46423k.getAbsolutePath());
            this.f46421i.prepare();
            this.f46421i.start();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: z5 */
    public final void m52010z5() throws IllegalStateException {
        MediaRecorder mediaRecorder = this.f46421i;
        if (mediaRecorder != null) {
            mediaRecorder.stop();
            this.f46421i.release();
            this.f46421i = null;
            this.f46424l.m51983y(new C13487g());
            this.f46429q.removeCallbacksAndMessages(null);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws IllegalStateException, IOException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_recorder);
        initView();
        m52005t5();
        if (this.f46414b == null) {
            SpeechUtility.createUtility(this, "appid=5c90818a");
            this.f46414b = SpeechRecognizer.createRecognizer(this, this.f46413a);
        }
        m52009y5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() throws IllegalStateException {
        m52010z5();
        super.onDestroy();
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
        super.onResume();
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

    /* renamed from: t5 */
    public final void m52005t5() {
        this.f46422j = String.valueOf(System.currentTimeMillis());
        File file = new File(C39258a.m159705g(this, "audio", new String[0]).getDirectory(), this.f46422j + ".mp3");
        this.f46423k = file;
        if (!file.getParentFile().exists()) {
            this.f46423k.getParentFile().mkdirs();
        }
        if (this.f46423k.exists()) {
            this.f46423k.delete();
        }
    }

    /* renamed from: x5 */
    public final void m52008x5(View view) {
        m52004A5();
        this.f46426n = true;
        C6335d.m22919d().mo22909i(f46406s, "startListening");
        m52007w5();
        view.postDelayed(new RunnableC13482b(), 100L);
    }
}
