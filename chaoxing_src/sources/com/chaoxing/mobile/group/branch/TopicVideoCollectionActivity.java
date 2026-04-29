package com.chaoxing.mobile.group.branch;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import ax.C2815a;
import com.android.common.utils.CommonUtils;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.TData;
import com.chaoxing.mobile.group.bean.VideoCollectionData;
import com.chaoxing.mobile.group.bean.VideoCollectionList;
import com.chaoxing.mobile.group.branch.C14110g0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p1063wv.C41243d;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import sd.C40045b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicVideoCollectionActivity extends BaseActivity implements View.OnClickListener, AdapterView.OnItemClickListener, C14110g0.b {

    /* renamed from: u */
    public static final String f48332u = "option";

    /* renamed from: v */
    public static final String f48333v = "move";

    /* renamed from: w */
    public static final int f48334w = 36912;

    /* renamed from: x */
    public static int f48335x = 0;

    /* renamed from: y */
    public static String f48336y = "https://lcyd.chaoxing.com/apis/data/getDataList?type=2701&puid=%s&bbsid=%s&lastValue=%s";

    /* renamed from: z */
    public static final int f48337z = 10011;

    /* renamed from: c */
    public CToolbar f48340c;

    /* renamed from: d */
    public ActionView f48341d;

    /* renamed from: e */
    public ActionView f48342e;

    /* renamed from: f */
    public AppCompatTextView f48343f;

    /* renamed from: g */
    public ActionView f48344g;

    /* renamed from: h */
    public ListView f48345h;

    /* renamed from: j */
    public C14110g0 f48347j;

    /* renamed from: k */
    public View f48348k;

    /* renamed from: m */
    public VideoCollectionData f48350m;

    /* renamed from: o */
    public TextView f48352o;

    /* renamed from: p */
    public TextView f48353p;

    /* renamed from: q */
    public String f48354q;

    /* renamed from: a */
    public Map<Long, Integer> f48338a = new HashMap();

    /* renamed from: b */
    public List<VideoCollectionData> f48339b = new ArrayList();

    /* renamed from: i */
    public List<VideoCollectionData> f48346i = new ArrayList();

    /* renamed from: l */
    public List<VideoCollectionData> f48349l = new ArrayList();

    /* renamed from: n */
    public List<VideoCollectionData> f48351n = new ArrayList();

    /* renamed from: r */
    public Handler f48355r = new HandlerC14090a();

    /* renamed from: s */
    public C14110g0.b f48356s = new C14091b();

    /* renamed from: t */
    public CToolbar.InterfaceC8173c f48357t = new C14094e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicVideoCollectionActivity$a */
    public class HandlerC14090a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC14090a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 1) {
                if (TopicVideoCollectionActivity.this.f48347j != null) {
                    TopicVideoCollectionActivity.this.f48347j.m54234e(TopicVideoCollectionActivity.this.f48349l);
                }
                TopicVideoCollectionActivity.this.m54155n5();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicVideoCollectionActivity$b */
    public class C14091b implements C14110g0.b {
        @Override // com.chaoxing.mobile.group.branch.C14110g0.b
        /* renamed from: b1 */
        public void mo54157b1(CompoundButton compoundButton, VideoCollectionData item, boolean checked) {
            CheckBox checkBox;
            if (!checked) {
                int unused = TopicVideoCollectionActivity.f48335x = -1;
                TopicVideoCollectionActivity.this.f48350m = null;
                return;
            }
            if (TopicVideoCollectionActivity.f48335x != -1 && (checkBox = (CheckBox) TopicVideoCollectionActivity.this.findViewById(TopicVideoCollectionActivity.f48335x)) != null) {
                checkBox.setChecked(false);
            }
            int unused2 = TopicVideoCollectionActivity.f48335x = compoundButton.getId();
            TopicVideoCollectionActivity.this.f48350m = item;
        }

        public C14091b() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14110g0.b
        /* renamed from: q1 */
        public boolean mo54158q1(VideoCollectionData item) {
            return TopicVideoCollectionActivity.this.f48350m != null && TopicVideoCollectionActivity.this.f48350m.getUuid() == item.getUuid();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicVideoCollectionActivity$c */
    public class C14092c implements InterfaceC40499d<TData<VideoCollectionList>> {
        public C14092c() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<VideoCollectionList> data) {
            VideoCollectionList data2;
            TopicVideoCollectionActivity.this.f48348k.setVisibility(8);
            if (data != null && data.getResult() == 1 && (data2 = data.getData()) != null) {
                TopicVideoCollectionActivity.this.f48349l = data2.getList();
            }
            Message message = new Message();
            message.what = 1;
            TopicVideoCollectionActivity.this.f48355r.sendMessage(message);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicVideoCollectionActivity$d */
    public class C14093d implements InterfaceC40498c<TData<VideoCollectionList>> {

        /* renamed from: a */
        public final /* synthetic */ String f48360a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.branch.TopicVideoCollectionActivity$d$a */
        public class a extends C2815a<TData<VideoCollectionList>> {
            public a() {
            }
        }

        public C14093d(final String val$bbsid) {
            this.f48360a = val$bbsid;
        }

        /* renamed from: a */
        public TData<VideoCollectionList> m54162a() {
            VideoCollectionList data;
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<VideoCollectionList> tData = null;
            String str = "";
            int i11 = 0;
            while (true) {
                int lastPage = 1;
                if (i11 == 1) {
                    break;
                }
                try {
                    TData<VideoCollectionList> tData2 = (TData) C41243d.m166798a().m107936s(C33627c.m135962j(String.format(TopicVideoCollectionActivity.f48336y, AccountManager.m97946E().m97969F().getPuid(), this.f48360a, str), new C40045b().mo132436a()), new a().m2969g());
                    if (tData2 != null) {
                        try {
                            if (tData2.getResult() == 1 && (data = tData2.getData()) != null) {
                                str = data.getLastValue() + "";
                                lastPage = data.getLastPage();
                            }
                        } catch (Exception e11) {
                            e = e11;
                            tData = tData2;
                            e.printStackTrace();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return tData;
                        }
                    }
                    tData = tData2;
                    i11 = lastPage;
                } catch (Exception e12) {
                    e = e12;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tData;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<VideoCollectionList> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<VideoCollectionList> tDataM54162a = m54162a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM54162a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicVideoCollectionActivity$e */
    public class C14094e implements CToolbar.InterfaceC8173c {
        public C14094e() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == TopicVideoCollectionActivity.this.f48341d) {
                TopicVideoCollectionActivity.this.onBackPressed();
            } else if (view == TopicVideoCollectionActivity.this.f48344g) {
                TopicVideoCollectionActivity.this.m54159q5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicVideoCollectionActivity$f */
    public class C14095f extends ClickableSpan {
        public C14095f() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            TopicVideoCollectionActivity.this.m54159q5();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setColor(Color.parseColor("#0099ff"));
            ds2.setUnderlineText(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n5 */
    public void m54155n5() {
        List<VideoCollectionData> list = this.f48349l;
        if (list == null || list.size() >= 1) {
            this.f48352o.setVisibility(8);
            this.f48353p.setVisibility(0);
            return;
        }
        String string = getString(C8207R.string.vedio_list_createfolder);
        int iIndexOf = string.indexOf("创建合集");
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new C14095f(), iIndexOf, iIndexOf + 4, 33);
        this.f48352o.setText(spannableString);
        this.f48352o.setMovementMethod(LinkMovementMethod.getInstance());
        this.f48352o.setVisibility(0);
        this.f48353p.setVisibility(8);
    }

    /* renamed from: s5 */
    private void m54156s5() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f48340c = cToolbar;
        cToolbar.setOnActionClickListener(this.f48357t);
        this.f48341d = this.f48340c.getLeftAction();
        ActionView rightAction = this.f48340c.getRightAction();
        this.f48344g = rightAction;
        rightAction.setVisibility(0);
        this.f48344g.setCompoundDrawablesWithIntrinsicBounds(C8096R.drawable.cl_ic_toolbar_plus_24dp, 0, 0, 0);
        AppCompatTextView titleView = this.f48340c.getTitleView();
        this.f48343f = titleView;
        titleView.setText(getString(C8207R.string.top_upload_file_compilation));
    }

    @Override // com.chaoxing.mobile.group.branch.C14110g0.b
    /* renamed from: b1 */
    public void mo54157b1(CompoundButton compoundButton, VideoCollectionData item, boolean checked) {
        if (checked) {
            this.f48350m = item;
        } else {
            this.f48350m = null;
        }
    }

    @Override // com.chaoxing.mobile.group.branch.C14110g0.b
    /* renamed from: q1 */
    public boolean mo54158q1(VideoCollectionData item) {
        VideoCollectionData videoCollectionData = this.f48350m;
        return videoCollectionData != null && videoCollectionData.getUuid() == item.getUuid();
    }

    /* renamed from: q5 */
    public final void m54159q5() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl("https://lcyd.chaoxing.com/res/know/app/video/createCollection.html?bbsid=cd518dd2-bb60-481a-bc09-a7834654a368");
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 10011);
    }

    private void initView() {
        m54156s5();
        this.f48345h = (ListView) findViewById(C8207R.id.lv_vedio);
        C14110g0 c14110g0 = new C14110g0(this, this.f48349l);
        this.f48347j = c14110g0;
        c14110g0.m54239j(this.f48356s);
        this.f48345h.setOnItemClickListener(this);
        this.f48345h.setAdapter((ListAdapter) this.f48347j);
        this.f48348k = findViewById(C8207R.id.loading);
        TextView textView = (TextView) findViewById(C8207R.id.tvEmptyTag);
        this.f48352o = textView;
        textView.setVisibility(8);
        TextView textView2 = (TextView) findViewById(C8207R.id.btn_ok);
        this.f48353p = textView2;
        textView2.setOnClickListener(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 10011) {
            m54160t5(this.f48354q);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C8207R.id.btn_ok) {
            if (this.f48350m != null) {
                Intent intent = new Intent();
                intent.putExtra("title", this.f48350m.getTitle());
                intent.putExtra("pUuid", this.f48350m.getUuid());
                setResult(-1, intent);
            }
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_video_collection_list_select);
        this.f48354q = getIntent().getExtras().getString("bbsid");
        initView();
        m54160t5(this.f48354q);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        if (CommonUtils.isFastClick(100L)) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        if (((VideoCollectionData) adapterView.getItemAtPosition(position)) == null) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        CheckBox checkBox = (CheckBox) view.findViewById(position);
        if (checkBox != null) {
            checkBox.setChecked(!checkBox.isChecked());
        }
        NBSActionInstrumentation.onItemClickExit();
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

    /* renamed from: t5 */
    public void m54160t5(String bbsid) {
        if (TextUtils.isEmpty(bbsid)) {
            return;
        }
        this.f48348k.setVisibility(0);
        C40496a.m164886b().mo31222a(new C14093d(bbsid)).mo31205b(new C14092c());
    }
}
