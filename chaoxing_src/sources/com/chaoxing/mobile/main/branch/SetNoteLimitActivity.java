package com.chaoxing.mobile.main.branch;

import android.app.Activity;
import android.app.LoaderManager;
import android.content.Intent;
import android.content.Loader;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataLoader;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SetNoteLimitActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: l */
    public static final int f60212l = 65473;

    /* renamed from: a */
    public Button f60213a;

    /* renamed from: b */
    public TextView f60214b;

    /* renamed from: c */
    public Button f60215c;

    /* renamed from: d */
    public LinearLayout f60216d;

    /* renamed from: e */
    public View f60217e;

    /* renamed from: f */
    public Activity f60218f;

    /* renamed from: h */
    public View[] f60220h;

    /* renamed from: k */
    public LoaderManager f60223k;

    /* renamed from: g */
    public int[] f60219g = {0, InterfaceC32369r.f125213j1, 30};

    /* renamed from: i */
    public int f60221i = 0;

    /* renamed from: j */
    public int f60222j = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.branch.SetNoteLimitActivity$a */
    public class ViewOnClickListenerC16931a implements View.OnClickListener {
        public ViewOnClickListenerC16931a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SetNoteLimitActivity.this.m65553f5(v11);
            SetNoteLimitActivity.this.m65554g5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.SetNoteLimitActivity$b */
    public class C16932b implements LoaderManager.LoaderCallbacks<Result> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.main.branch.SetNoteLimitActivity$b$a */
        public class a implements DataLoader.OnCompleteListener {
            public a() {
            }

            @Override // com.fanzhou.loader.DataLoader.OnCompleteListener
            public void onCompleteInBackground(int loaderId, Result result) {
                DataParser.parseResultStatus(SetNoteLimitActivity.this.f60218f, result);
            }
        }

        public C16932b() {
        }

        public /* synthetic */ C16932b(SetNoteLimitActivity setNoteLimitActivity, ViewOnClickListenerC16931a viewOnClickListenerC16931a) {
            this();
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            SetNoteLimitActivity.this.f60223k.destroyLoader(loader.getId());
            SetNoteLimitActivity.this.f60217e.setVisibility(8);
            if (data.getStatus() != 1) {
                String message = data.getMessage();
                if (C26117w.m106865q(message)) {
                    message = SetNoteLimitActivity.this.getString(C8207R.string.set_data_fail);
                }
                C6518a.m23606k(SetNoteLimitActivity.this.f60218f, message).m23623s();
                return;
            }
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putInt("setLimitTime", SetNoteLimitActivity.this.f60221i);
            intent.putExtras(bundle);
            SetNoteLimitActivity.this.setResult(-1, intent);
            SetNoteLimitActivity.this.f60218f.finish();
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(SetNoteLimitActivity.this.f60218f, args);
            dataLoader.setOnCompleteListener(new a());
            return dataLoader;
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: c5 */
    public final void m65551c5(int defaultLimit) {
        int i11 = 0;
        while (true) {
            View[] viewArr = this.f60220h;
            if (i11 >= viewArr.length) {
                return;
            }
            View view = viewArr[i11];
            ImageView imageView = (ImageView) view.findViewById(C8207R.id.ivlimit);
            if (defaultLimit == ((Integer) view.getTag()).intValue()) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
            i11++;
        }
    }

    private void initView() throws Resources.NotFoundException {
        this.f60213a = (Button) findViewById(C8207R.id.btnLeft);
        this.f60214b = (TextView) findViewById(C8207R.id.tvTitle);
        Button button = (Button) findViewById(C8207R.id.btnRight);
        this.f60215c = button;
        button.setText(C8207R.string.oprate_ok);
        this.f60215c.setVisibility(0);
        this.f60216d = (LinearLayout) findViewById(C8207R.id.llItemContainer);
        this.f60217e = findViewById(C8207R.id.vLoading);
        m65552e5();
        int i11 = getIntent().getExtras().getInt("defaultLimit", this.f60219g[0]);
        this.f60221i = i11;
        this.f60222j = i11;
        m65551c5(i11);
        this.f60214b.setText(C8207R.string.setting_note_time_limit);
        this.f60213a.setOnClickListener(this);
        this.f60215c.setOnClickListener(this);
        m65554g5();
    }

    /* renamed from: f5 */
    public final void m65553f5(View clickView) {
        if (clickView == null) {
            return;
        }
        int i11 = 0;
        while (true) {
            View[] viewArr = this.f60220h;
            if (i11 >= viewArr.length) {
                return;
            }
            View view = viewArr[i11];
            ImageView imageView = (ImageView) view.findViewById(C8207R.id.ivlimit);
            TextView textView = (TextView) view.findViewById(C8207R.id.tvLimit);
            if (view == clickView) {
                imageView.setVisibility(0);
                textView.setTextColor(Color.parseColor(WheelView.f45509w));
                this.f60221i = ((Integer) clickView.getTag()).intValue();
            } else {
                textView.setTextColor(Color.parseColor("#333333"));
                imageView.setVisibility(8);
            }
            i11++;
        }
    }

    /* renamed from: g5 */
    public final void m65554g5() {
        if (this.f60222j == this.f60221i) {
            this.f60215c.setTextColor(Color.parseColor("#999999"));
            this.f60215c.setEnabled(false);
        } else {
            this.f60215c.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f60215c.setEnabled(true);
        }
    }

    /* renamed from: h5 */
    public final void m65555h5() {
        this.f60223k.destroyLoader(f60212l);
        this.f60217e.setVisibility(0);
        String strM86898Ub = C21883s.m86898Ub(AccountManager.m97946E().m97969F().getPuid(), this.f60221i);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86898Ub);
        this.f60223k.initLoader(f60212l, bundle, new C16932b(this, null));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e5 */
    public final void m65552e5() throws Resources.NotFoundException {
        int i11;
        String[] stringArray = getResources().getStringArray(C8207R.array.note_time_limit);
        this.f60220h = new View[stringArray.length];
        for (int i12 = 0; i12 < stringArray.length; i12++) {
            String str = stringArray[i12];
            View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.item_note_time_limit, (ViewGroup) null);
            if (i12 < stringArray.length) {
                i11 = this.f60219g[i12];
            } else {
                i11 = 0;
            }
            viewInflate.setTag(Integer.valueOf(i11));
            ((TextView) viewInflate.findViewById(C8207R.id.tvLimit)).setText(str);
            viewInflate.setOnClickListener(new ViewOnClickListenerC16931a());
            this.f60216d.addView(viewInflate);
            this.f60220h[i12] = viewInflate;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f60213a) {
            finish();
        } else if (v11 == this.f60215c) {
            m65555h5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.layout_note_limit);
        this.f60218f = this;
        this.f60223k = getLoaderManager();
        initView();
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
