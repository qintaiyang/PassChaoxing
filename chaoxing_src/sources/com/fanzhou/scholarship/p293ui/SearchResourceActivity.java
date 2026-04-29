package com.fanzhou.scholarship.p293ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultActivity;
import com.fanzhou.C25727R;
import com.fanzhou.scholarship.widget.SelectBar;
import com.fanzhou.util.C26112r;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cw.C32308d;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SearchResourceActivity extends DefaultActivity implements View.OnClickListener, TextView.OnEditorActionListener, View.OnTouchListener {

    /* renamed from: l */
    public static final int f99601l = 0;

    /* renamed from: m */
    public static final int f99602m = 1;

    /* renamed from: n */
    public static final int f99603n = 2;

    /* renamed from: o */
    public static final int f99604o = 3;

    /* renamed from: p */
    public static final int f99605p = 3;

    /* renamed from: q */
    public static final int f99606q = 4;

    /* renamed from: b */
    public EditText f99608b;

    /* renamed from: c */
    public ImageView f99609c;

    /* renamed from: d */
    public ImageView f99610d;

    /* renamed from: e */
    public LinearLayout f99611e;

    /* renamed from: f */
    public SelectBar f99612f;

    /* renamed from: g */
    public LinearLayout f99613g;

    /* renamed from: h */
    public String f99614h;

    /* renamed from: i */
    public Intent f99615i;

    /* renamed from: a */
    public int f99607a = 1;

    /* renamed from: j */
    public int f99616j = InterfaceC32369r.f125177W0;

    /* renamed from: k */
    public SelectBar.InterfaceC26041c f99617k = new C25994c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.SearchResourceActivity$a */
    public class RunnableC25992a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC25992a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SearchResourceActivity.this.f99612f.fullScroll(66);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.SearchResourceActivity$b */
    public class RunnableC25993b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC25993b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SearchResourceActivity.this.f99612f.fullScroll(17);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.SearchResourceActivity$c */
    public class C25994c implements SelectBar.InterfaceC26041c {
        public C25994c() {
        }

        @Override // com.fanzhou.scholarship.widget.SelectBar.InterfaceC26041c
        /* renamed from: a */
        public void mo106130a(View view) {
            if (view.getId() == C25727R.id.llChapter) {
                SearchResourceActivity.this.f99607a = 0;
                SearchResourceActivity.this.f99608b.setHint(C25727R.string.please_input_chapter_keyword);
                return;
            }
            if (view.getId() == C25727R.id.llBook) {
                SearchResourceActivity.this.f99607a = 1;
                SearchResourceActivity.this.f99608b.setHint(C25727R.string.please_input_book_keyword);
                return;
            }
            if (view.getId() == C25727R.id.llJournal) {
                SearchResourceActivity.this.f99607a = 2;
                SearchResourceActivity.this.f99608b.setHint(C25727R.string.please_input_journal_keyword);
            } else if (view.getId() == C25727R.id.llVideo) {
                SearchResourceActivity.this.f99607a = 3;
                SearchResourceActivity.this.f99608b.setHint(C25727R.string.please_input_video_keyword);
            } else if (view.getId() == C25727R.id.llThesis) {
                SearchResourceActivity.this.f99607a = 4;
                SearchResourceActivity.this.f99608b.setHint(C25727R.string.please_input_thesis_keyword);
            }
        }

        @Override // com.fanzhou.scholarship.widget.SelectBar.InterfaceC26041c
        public void moveAnimationOver() {
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m106164W4(false);
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) throws UnsupportedEncodingException {
        if (actionId == 3 || actionId == 6 || actionId == 5 || (event != null && event.getAction() == 1 && event.getKeyCode() == 66)) {
            m106163U4();
        }
        return true;
    }

    /* renamed from: X4 */
    private void m106161X4(Intent intent, String searchPath) {
        intent.putExtra("searchPath", searchPath);
        startActivity(intent);
        m106164W4(true);
    }

    /* renamed from: d */
    private void m106162d(String keyWord) {
        int i11 = this.f99607a;
        if (i11 == 0) {
            this.f99615i = new Intent(this, (Class<?>) SearchChapterActivity.class);
            String str = String.format(C32308d.f124784P, keyWord);
            this.f99614h = str;
            m106161X4(this.f99615i, str);
            C26112r.m106782s0(this);
            return;
        }
        if (i11 == 1) {
            Intent intent = new Intent(this, (Class<?>) SearchBookActivity.class);
            this.f99615i = intent;
            m106161X4(intent, keyWord);
            C26112r.m106780r0(this);
            return;
        }
        if (i11 == 2) {
            Intent intent2 = new Intent(this, (Class<?>) SearchJournalActivity.class);
            this.f99615i = intent2;
            intent2.putExtra("searchPath", keyWord);
            this.f99615i.putExtra("type", 0);
            startActivity(this.f99615i);
            m106164W4(true);
            C26112r.m106786u0(this);
            return;
        }
        if (i11 == 3) {
            Intent intent3 = new Intent(this, (Class<?>) SearchVideoActivity.class);
            this.f99615i = intent3;
            intent3.putExtra("keywords", keyWord);
            startActivity(this.f99615i);
            m106164W4(true);
            C26112r.m106792x0(this);
            return;
        }
        if (i11 != 4) {
            return;
        }
        this.f99615i = new Intent(this, (Class<?>) SearchThesisActivity.class);
        String str2 = String.format(C32308d.f124798b0, keyWord);
        this.f99614h = str2;
        m106161X4(this.f99615i, str2);
        C26112r.m106784t0(this);
    }

    private void initView() {
        this.f99608b = (EditText) findViewById(C25727R.id.etSearch);
        this.f99610d = (ImageView) findViewById(C25727R.id.ivDelete);
        this.f99609c = (ImageView) findViewById(C25727R.id.ivSearch);
        this.f99611e = (LinearLayout) findViewById(C25727R.id.llSearch);
        this.f99612f = (SelectBar) findViewById(C25727R.id.selectBar);
        this.f99613g = (LinearLayout) findViewById(C25727R.id.llNull);
    }

    /* renamed from: U4 */
    public void m106163U4() throws UnsupportedEncodingException {
        String strEncode;
        String string = this.f99608b.getText().toString();
        if (string == null || string.equals("")) {
            C6518a.m23606k(this, "请输入搜索内容").m23623s();
            return;
        }
        try {
            strEncode = URLEncoder.encode(string, "GBK");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            strEncode = null;
        }
        m106162d(strEncode);
    }

    /* renamed from: W4 */
    public void m106164W4(boolean isFinish) {
        Intent intent = new Intent();
        intent.putExtra("isFinish", isFinish);
        setResult(-1, intent);
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws UnsupportedEncodingException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C25727R.id.ivSearch) {
            m106163U4();
        } else if (id2 == C25727R.id.ivDelete) {
            this.f99608b.setText("");
        } else if (id2 == C25727R.id.llSearch) {
            m106163U4();
        } else if (id2 == C25727R.id.llNull) {
            m106164W4(false);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.search_channel_resource);
        initView();
        this.f99612f.post(new RunnableC25992a());
        this.f99612f.postDelayed(new RunnableC25993b(), 1000L);
        this.f99609c.setOnClickListener(this);
        this.f99608b.setImeOptions(3);
        this.f99608b.setOnEditorActionListener(this);
        this.f99610d.setOnClickListener(this);
        this.f99611e.setOnClickListener(this);
        this.f99612f.setSelectedViewOnClickListener(this.f99617k);
        this.f99613g.setOnClickListener(this);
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

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v11, MotionEvent event) {
        if (event.getAction() == 0 && event.getY() > C6514d.m23592a(this, this.f99616j)) {
            m106164W4(false);
            return true;
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() == 0 && event.getY() > C6514d.m23592a(this, this.f99616j)) {
            m106164W4(false);
            return true;
        }
        return super.onTouchEvent(event);
    }
}
