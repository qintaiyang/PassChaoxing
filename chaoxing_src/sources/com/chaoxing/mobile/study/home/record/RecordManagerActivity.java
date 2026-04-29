package com.chaoxing.mobile.study.home.record;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage.view.ScalePagerTitleView;
import com.chaoxing.mobile.study.home.micro.SelectMicroUnitActivity;
import com.chaoxing.mobile.study.home.record.RecordManagerActivity;
import com.chaoxing.mobile.study.home.record.adapter.RecordManagerPagerAdapter;
import com.chaoxing.mobile.study.home.record.viewmodel.RecordManagerViewModel;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import f80.C32994e;
import i80.AbstractC33877a;
import i80.InterfaceC33879c;
import i80.InterfaceC33880d;
import ie.C33960f;
import java.util.ArrayList;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p926rm.C39588a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecordManagerActivity extends BaseActivity implements CToolbar.InterfaceC8173c {

    /* renamed from: h */
    public static final int f83549h = 0;

    /* renamed from: i */
    public static final int f83550i = 1;

    /* renamed from: j */
    public static final int f83551j = 2;

    /* renamed from: k */
    public static final int f83552k = 3;

    /* renamed from: a */
    public CToolbar f83553a;

    /* renamed from: b */
    public ViewPager f83554b;

    /* renamed from: c */
    public MagicIndicator f83555c;

    /* renamed from: d */
    public RecordManagerPagerAdapter f83556d;

    /* renamed from: e */
    public RecordManagerViewModel f83557e;

    /* renamed from: f */
    public final Observer<Boolean> f83558f = new C22617a();

    /* renamed from: g */
    public final AbstractC33877a f83559g = new C22618b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C22616a();
        public String dwcode;
        public String fid;
        public int mode;
        public String title;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.home.record.RecordManagerActivity$Params$a */
        public class C22616a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params createFromParcel(Parcel in2) {
                return new Params(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params[] newArray(int size) {
                return new Params[size];
            }
        }

        private Params() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params(Parcel in2) {
            this.fid = in2.readString();
            this.title = in2.readString();
            this.dwcode = in2.readString();
            this.mode = in2.readInt();
        }

        public static Params add(String fid, String title, String dwcode) {
            Params params = new Params();
            params.fid = fid;
            params.title = title;
            params.dwcode = dwcode;
            params.mode = 1;
            return params;
        }

        public static Params all(String fid, String dwcode) {
            Params params = new Params();
            params.fid = fid;
            params.dwcode = dwcode;
            params.mode = 0;
            return params;
        }

        public static Params manager() {
            Params params = new Params();
            params.mode = 2;
            return params;
        }

        public static Params manager2() {
            Params params = new Params();
            params.mode = 3;
            return params;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.fid);
            dest.writeString(this.title);
            dest.writeString(this.dwcode);
            dest.writeInt(this.mode);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.RecordManagerActivity$a */
    public class C22617a implements Observer<Boolean> {
        public C22617a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean aBoolean) {
            RecordManagerActivity.this.f83553a.getRightAction().setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.RecordManagerActivity$b */
    public class C22618b extends AbstractC33877a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.study.home.record.RecordManagerActivity$b$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f83562a;

            public a(final int val$index) {
                this.f83562a = val$index;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) throws Resources.NotFoundException {
                NBSActionInstrumentation.onClickEventEnter(v11);
                RecordManagerActivity.this.f83554b.setCurrentItem(this.f83562a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C22618b() {
        }

        @Override // i80.AbstractC33877a
        /* renamed from: a */
        public int mo21812a() {
            return RecordManagerActivity.this.f83556d.getCount();
        }

        @Override // i80.AbstractC33877a
        /* renamed from: b */
        public InterfaceC33879c mo21813b(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setColors(Integer.valueOf(Color.parseColor("#0099ff")));
            linePagerIndicator.setMode(2);
            linePagerIndicator.setRoundRadius(C6514d.m23592a(context, 2.0f));
            linePagerIndicator.setLineHeight(C6514d.m23592a(context, 3.0f));
            linePagerIndicator.setLineWidth(C6514d.m23592a(context, 32.0f));
            return linePagerIndicator;
        }

        @Override // i80.AbstractC33877a
        /* renamed from: c */
        public InterfaceC33880d mo21814c(Context context, int index) {
            ScalePagerTitleView scalePagerTitleView = new ScalePagerTitleView(context);
            scalePagerTitleView.setText(RecordManagerActivity.this.f83556d.getPageTitle(index));
            scalePagerTitleView.setTextSize(1, 17.0f);
            scalePagerTitleView.setNormalColor(Color.parseColor("#999999"));
            scalePagerTitleView.setSelectedColor(Color.parseColor("#333333"));
            scalePagerTitleView.setOnClickListener(new a(index));
            return scalePagerTitleView;
        }
    }

    /* renamed from: e5 */
    private void m90491e5() {
        Params paramsM90655s = this.f83557e.m90655s();
        if (C33960f.m137137m(paramsM90655s.title)) {
            this.f83553a.setTitle(paramsM90655s.title);
        } else {
            this.f83553a.setTitle(this.f83557e.m90649m().get(0));
        }
        int i11 = paramsM90655s.mode;
        if (i11 == 0 || i11 == 1 || i11 == 3) {
            this.f83553a.getRightAction().setActionText("确认");
            this.f83553a.getRightAction().setVisibility(8);
        } else if (i11 == 2) {
            this.f83553a.getRightAction().setActionIcon(C8207R.drawable.toolbar_add);
        }
    }

    /* renamed from: f5 */
    public static void m90492f5(Context context, String title, String fid, String dwcode) {
        Intent intent = new Intent(context, (Class<?>) RecordManagerActivity.class);
        intent.putExtra("params", Params.add(fid, title, dwcode));
        context.startActivity(intent);
    }

    /* renamed from: g5 */
    public static void m90493g5(Context context, String fid, String dwcode) {
        Intent intent = new Intent(context, (Class<?>) RecordManagerActivity.class);
        intent.putExtra("params", Params.all(fid, dwcode));
        context.startActivity(intent);
    }

    /* renamed from: h5 */
    public static void m90494h5(Context context) {
        Intent intent = new Intent(context, (Class<?>) RecordManagerActivity.class);
        intent.putExtra("params", Params.manager());
        context.startActivity(intent);
    }

    /* renamed from: i5 */
    public static void m90495i5(Context context) {
        Intent intent = new Intent(context, (Class<?>) RecordManagerActivity.class);
        intent.putExtra("params", Params.manager2());
        context.startActivity(intent);
    }

    private void initView() {
        this.f83553a = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f83554b = (ViewPager) findViewById(C8207R.id.vp_record_manager);
        this.f83555c = (MagicIndicator) findViewById(C8207R.id.indicator_record_manager);
        this.f83553a.setOnActionClickListener(this);
        EventBus.getDefault().register(this);
    }

    /* renamed from: b5 */
    public final void m90496b5() {
        this.f83557e.m90641e().observe(this, new Observer() { // from class: eo.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RecordManagerActivity.m90486T4(this.f126697a, (Boolean) obj);
            }
        });
    }

    /* renamed from: c5 */
    public final void m90497c5() throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        int i11 = this.f83557e.m90655s().mode;
        if (i11 == 0) {
            arrayList.add(RecordAddFragment.m90481s9());
            arrayList.add(RecordManagerFragment.m90521z9());
        } else if (i11 == 1) {
            arrayList.add(RecordAddFragment.m90481s9());
        } else if (i11 == 2 || i11 == 3) {
            arrayList.add(RecordManagerFragment.m90521z9());
        }
        RecordManagerPagerAdapter recordManagerPagerAdapter = new RecordManagerPagerAdapter(getSupportFragmentManager(), arrayList, this.f83557e.m90649m());
        this.f83556d = recordManagerPagerAdapter;
        this.f83554b.setAdapter(recordManagerPagerAdapter);
        CommonNavigator commonNavigator = new CommonNavigator(this);
        commonNavigator.setAdapter(this.f83559g);
        commonNavigator.setAdjustMode(true);
        commonNavigator.setIndicatorOnTop(true);
        this.f83555c.setNavigator(commonNavigator);
        this.f83555c.setVisibility(this.f83557e.m90649m().size() == 2 ? 0 : 8);
        C32994e.m134097a(this.f83555c, this.f83554b);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f83557e.m90655s().mode == 2) {
            m90496b5();
        } else {
            super.onBackPressed();
        }
    }

    @Subscribe
    public void onReceiveRecordChange(C39588a event) {
        if (event == null || !event.f143648a) {
            return;
        }
        this.f83557e.m90646j();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m90486T4(RecordManagerActivity recordManagerActivity, Boolean bool) {
        recordManagerActivity.getClass();
        super.onBackPressed();
    }

    private void init() throws Resources.NotFoundException {
        m90491e5();
        m90497c5();
        this.f83557e.m90645i().observe(this, this.f83558f);
        this.f83557e.m90646j();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
    public void onActionClick(CToolbar cToolbar, View view) {
        if (view == cToolbar.getLeftAction()) {
            onBackPressed();
            return;
        }
        if (view == cToolbar.getRightAction()) {
            int i11 = this.f83557e.m90655s().mode;
            if (i11 != 0 && i11 != 1 && i11 != 3) {
                if (i11 == 2) {
                    SelectMicroUnitActivity.m90373a5(this);
                    return;
                }
                return;
            }
            m90496b5();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_main_recorder_manager);
        this.f83557e = (RecordManagerViewModel) new ViewModelProvider(this).get(RecordManagerViewModel.class);
        Params params = (Params) getIntent().getParcelableExtra("params");
        if (params == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            this.f83557e.m90638B(params);
            initView();
            init();
            NBSAppInstrumentation.activityCreateEndIns();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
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

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        this.f83557e.m90646j();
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
