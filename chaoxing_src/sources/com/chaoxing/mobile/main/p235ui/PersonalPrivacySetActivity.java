package com.chaoxing.mobile.main.p235ui;

import android.app.LoaderManager;
import android.content.Loader;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.Model.PersonalPrivacy;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataLoader;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.Switch;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PersonalPrivacySetActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: f */
    public static final int f60983f = 65297;

    /* renamed from: g */
    public static final int f60984g = 65298;

    /* renamed from: a */
    public View f60985a;

    /* renamed from: b */
    public Button f60986b;

    /* renamed from: c */
    public TextView f60987c;

    /* renamed from: d */
    public LinearLayout f60988d;

    /* renamed from: e */
    public LoaderManager f60989e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.PersonalPrivacySetActivity$b */
    public class C17092b implements LoaderManager.LoaderCallbacks<Result> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.main.ui.PersonalPrivacySetActivity$b$a */
        public class a implements DataLoader.OnCompleteListener {
            public a() {
            }

            @Override // com.fanzhou.loader.DataLoader.OnCompleteListener
            public void onCompleteInBackground(int loaderId, Result result) {
                DataParser.parseList4(PersonalPrivacySetActivity.this, result, PersonalPrivacy.class);
            }
        }

        public C17092b() {
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            PersonalPrivacySetActivity.this.f60989e.destroyLoader(65297);
            PersonalPrivacySetActivity.this.f60985a.setVisibility(8);
            if (data == null) {
                return;
            }
            if (data.getStatus() == 1) {
                List list = (List) data.getData();
                if (list.size() > 0) {
                    PersonalPrivacySetActivity.this.m66237b5(list);
                    return;
                }
                return;
            }
            String message = data.getMessage();
            if (C26117w.m106865q(message)) {
                message = "获取数据失败了";
            }
            C6518a.m23606k(PersonalPrivacySetActivity.this, message).m23623s();
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(PersonalPrivacySetActivity.this, args);
            dataLoader.setOnCompleteListener(new a());
            return dataLoader;
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.PersonalPrivacySetActivity$c */
    public class C17093c implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public Switch f60992a;

        /* renamed from: b */
        public boolean f60993b;

        /* renamed from: c */
        public long f60994c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.main.ui.PersonalPrivacySetActivity$c$a */
        public class a implements DataLoader.OnCompleteListener {
            public a() {
            }

            @Override // com.fanzhou.loader.DataLoader.OnCompleteListener
            public void onCompleteInBackground(int loaderId, Result result) {
                DataParser.parseResultStatus(PersonalPrivacySetActivity.this, result);
            }
        }

        public C17093c(Switch cbSet, boolean status, long code) {
            this.f60992a = cbSet;
            this.f60993b = status;
            this.f60994c = code;
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            PersonalPrivacySetActivity.this.f60989e.destroyLoader(65298);
            PersonalPrivacySetActivity.this.f60985a.setVisibility(8);
            if (data == null) {
                return;
            }
            if (data.getStatus() == 1) {
                C6518a.m23606k(PersonalPrivacySetActivity.this, data.getMessage()).m23623s();
                return;
            }
            this.f60992a.setOnCheckedChangeListener(null);
            this.f60992a.setChecked(true ^ this.f60993b);
            Switch r52 = this.f60992a;
            r52.setOnCheckedChangeListener(PersonalPrivacySetActivity.this.new C17094d(r52, this.f60994c));
            C6518a.m23606k(PersonalPrivacySetActivity.this, data.getMessage()).m23623s();
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(PersonalPrivacySetActivity.this, args);
            dataLoader.setOnCompleteListener(new a());
            return dataLoader;
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.PersonalPrivacySetActivity$d */
    public class C17094d implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public Switch f60997a;

        /* renamed from: b */
        public long f60998b;

        public C17094d(Switch cbSet, long code) {
            this.f60997a = cbSet;
            this.f60998b = code;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            PersonalPrivacySetActivity.this.m66236T4(this.f60997a, isChecked, this.f60998b);
        }
    }

    /* renamed from: b5 */
    public final void m66237b5(List<PersonalPrivacy> items) {
        for (int i11 = 0; i11 < items.size(); i11++) {
            PersonalPrivacy personalPrivacy = items.get(i11);
            View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.item_personal_privacy, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvLabel);
            Switch r52 = (Switch) viewInflate.findViewById(C8207R.id.cbSet);
            textView.setText(personalPrivacy.getTypeName());
            boolean z11 = true;
            if (personalPrivacy.getStatus() != 1) {
                z11 = false;
            }
            r52.setChecked(z11);
            r52.setOnCheckedChangeListener(new C17094d(r52, personalPrivacy.getCode()));
            this.f60988d.addView(viewInflate);
        }
    }

    /* renamed from: T4 */
    public final void m66236T4(Switch cbSet, boolean status, long code) {
        this.f60989e.destroyLoader(65298);
        ((TextView) this.f60985a.findViewById(C8207R.id.tvLoading)).setText(C8207R.string.set_personalprivacy_status_tip);
        this.f60985a.setVisibility(0);
        String strM86954Yb = C21883s.m86954Yb(AccountManager.m97946E().m97969F().getUid(), code);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86954Yb);
        this.f60989e.initLoader(65298, bundle, new C17093c(cbSet, status, code));
    }

    /* renamed from: c5 */
    public final void m66238c5() {
        this.f60989e.destroyLoader(65297);
        this.f60985a.setVisibility(0);
        String strM86865S6 = C21883s.m86865S6(AccountManager.m97946E().m97969F().getUid(), "", "4,32");
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86865S6);
        this.f60989e.initLoader(65297, bundle, new C17092b());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f60986b) {
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.layout_personal_set);
        this.f60989e = getLoaderManager();
        this.f60988d = (LinearLayout) findViewById(C8207R.id.llItemContain);
        this.f60985a = findViewById(C8207R.id.pbWait);
        this.f60986b = (Button) findViewById(C8207R.id.btnLeft);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f60987c = textView;
        textView.setText(C8207R.string.personcenter_personalPrivacy);
        this.f60986b.setOnClickListener(this);
        m66238c5();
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
