package com.chaoxing.reserveseat.p265ui;

import android.app.Activity;
import android.app.LoaderManager;
import android.content.Intent;
import android.content.Loader;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.reserveseat.C23985R;
import com.chaoxing.reserveseat.model.Library;
import com.chaoxing.reserveseat.model.MyLearnInfo;
import com.chaoxing.reserveseat.model.ReserveInfo;
import com.chaoxing.reserveseat.model.School;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataLoader;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p633hq.ViewOnClickListenerC33682a;
import p691jq.InterfaceC35179a;
import p825or.C38282b;
import pr.C39130b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ChooseSeatMainActivity extends DefaultActivity implements View.OnClickListener {

    /* renamed from: A */
    public static final int f90408A = 64003;

    /* renamed from: B */
    public static final int f90409B = 64017;

    /* renamed from: C */
    public static final int f90410C = 64018;

    /* renamed from: D */
    public static final int f90411D = 64019;

    /* renamed from: y */
    public static final int f90412y = 64001;

    /* renamed from: z */
    public static final int f90413z = 64002;

    /* renamed from: a */
    public TextView f90414a;

    /* renamed from: b */
    public Button f90415b;

    /* renamed from: c */
    public TextView f90416c;

    /* renamed from: d */
    public TextView f90417d;

    /* renamed from: e */
    public TextView f90418e;

    /* renamed from: f */
    public TextView f90419f;

    /* renamed from: g */
    public TextView f90420g;

    /* renamed from: h */
    public View f90421h;

    /* renamed from: i */
    public View f90422i;

    /* renamed from: j */
    public View f90423j;

    /* renamed from: k */
    public View f90424k;

    /* renamed from: l */
    public View f90425l;

    /* renamed from: m */
    public TextView f90426m;

    /* renamed from: n */
    public ViewOnClickListenerC33682a f90427n;

    /* renamed from: o */
    public LoaderManager f90428o;

    /* renamed from: p */
    public Activity f90429p;

    /* renamed from: q */
    public List<School> f90430q = new ArrayList();

    /* renamed from: r */
    public List<ArrayList<Library>> f90431r = new ArrayList();

    /* renamed from: s */
    public List<ArrayList<ArrayList<String>>> f90432s = new ArrayList();

    /* renamed from: t */
    public int[] f90433t;

    /* renamed from: u */
    public boolean f90434u;

    /* renamed from: v */
    public int f90435v;

    /* renamed from: w */
    public int f90436w;

    /* renamed from: x */
    public int f90437x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.ChooseSeatMainActivity$a */
    public class C23998a implements InterfaceC35179a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.reserveseat.ui.ChooseSeatMainActivity$a$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                ChooseSeatMainActivity.this.f90427n.m136229y();
                ChooseSeatMainActivity chooseSeatMainActivity = ChooseSeatMainActivity.this;
                chooseSeatMainActivity.m97854s5(chooseSeatMainActivity.f90435v, chooseSeatMainActivity.f90436w, chooseSeatMainActivity.f90437x);
                ChooseSeatMainActivity.this.f90427n.m94428d();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.reserveseat.ui.ChooseSeatMainActivity$a$b */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                ChooseSeatMainActivity.this.f90427n.m94428d();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C23998a() {
        }

        @Override // p691jq.InterfaceC35179a
        /* renamed from: a */
        public void mo97835a(View view) {
            TextView textView = (TextView) view.findViewById(C23985R.id.tvOk);
            TextView textView2 = (TextView) view.findViewById(C23985R.id.tvCancel);
            textView.setOnClickListener(new a());
            textView2.setOnClickListener(new b());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.ChooseSeatMainActivity$b */
    public class C23999b implements ViewOnClickListenerC33682a.b {
        public C23999b() {
        }

        @Override // p633hq.ViewOnClickListenerC33682a.b
        /* renamed from: a */
        public void mo80376a(int i11, int i12, int i13, View view) {
            ChooseSeatMainActivity chooseSeatMainActivity = ChooseSeatMainActivity.this;
            chooseSeatMainActivity.f90435v = i11;
            chooseSeatMainActivity.f90436w = i12;
            chooseSeatMainActivity.f90437x = i13;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.ChooseSeatMainActivity$c */
    public class C24000c implements LoaderManager.LoaderCallbacks<Result> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.reserveseat.ui.ChooseSeatMainActivity$c$a */
        public class a implements DataLoader.OnCompleteListener {
            public a() {
            }

            @Override // com.fanzhou.loader.DataLoader.OnCompleteListener
            public void onCompleteInBackground(int i11, Result result) {
                DataParser.parseMsgObject(ChooseSeatMainActivity.this.f90429p, result, MyLearnInfo.class);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.reserveseat.ui.ChooseSeatMainActivity$c$b */
        public class b implements DataLoader.OnCompleteListener {
            public b() {
            }

            @Override // com.fanzhou.loader.DataLoader.OnCompleteListener
            public void onCompleteInBackground(int i11, Result result) {
                DataParser.parseList4(ChooseSeatMainActivity.this.f90429p, result, School.class);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.reserveseat.ui.ChooseSeatMainActivity$c$c */
        public class c implements DataLoader.OnCompleteListener {
            public c() {
            }

            @Override // com.fanzhou.loader.DataLoader.OnCompleteListener
            public void onCompleteInBackground(int i11, Result result) {
                DataParser.parseMsgObject(ChooseSeatMainActivity.this.f90429p, result, ReserveInfo.class);
            }
        }

        public C24000c() {
        }

        public /* synthetic */ C24000c(ChooseSeatMainActivity chooseSeatMainActivity, C23998a c23998a) {
            this();
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result result) throws Resources.NotFoundException {
            ChooseSeatMainActivity.this.f90428o.destroyLoader(loader.getId());
            ChooseSeatMainActivity.this.f90425l.setVisibility(8);
            switch (loader.getId()) {
                case 64001:
                    ChooseSeatMainActivity.this.m97849i5(result);
                    break;
                case ChooseSeatMainActivity.f90413z /* 64002 */:
                    ChooseSeatMainActivity.this.m97850j5(result);
                    break;
                case ChooseSeatMainActivity.f90408A /* 64003 */:
                    ChooseSeatMainActivity.this.m97855t5(result);
                    break;
            }
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int i11, Bundle bundle) {
            switch (i11) {
                case 64001:
                    DataLoader dataLoader = new DataLoader(ChooseSeatMainActivity.this.f90429p, bundle);
                    dataLoader.setOnCompleteListener(new a());
                    return dataLoader;
                case ChooseSeatMainActivity.f90413z /* 64002 */:
                    DataLoader dataLoader2 = new DataLoader(ChooseSeatMainActivity.this.f90429p, bundle);
                    dataLoader2.setOnCompleteListener(new b());
                    return dataLoader2;
                case ChooseSeatMainActivity.f90408A /* 64003 */:
                    DataLoader dataLoader3 = new DataLoader(ChooseSeatMainActivity.this.f90429p, bundle);
                    dataLoader3.setOnCompleteListener(new c());
                    return dataLoader3;
                default:
                    return null;
            }
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    private void initView() {
        findViewById(C23985R.id.toplbar).setBackgroundResource(C23985R.color.bg_top_bar);
        TextView textView = (TextView) findViewById(C23985R.id.tvTitle);
        this.f90414a = textView;
        textView.setTextColor(-1);
        Button button = (Button) findViewById(C25727R.id.btnLeft);
        this.f90415b = button;
        button.setCompoundDrawablesWithIntrinsicBounds(C23985R.drawable.img_back_button, 0, 0, 0);
        this.f90416c = (TextView) findViewById(C23985R.id.tvInfo);
        this.f90417d = (TextView) findViewById(C23985R.id.tvInfo1);
        this.f90418e = (TextView) findViewById(C23985R.id.tvInfo2);
        this.f90419f = (TextView) findViewById(C23985R.id.tvInfo3);
        this.f90420g = (TextView) findViewById(C23985R.id.tvTipInfo);
        this.f90425l = findViewById(C23985R.id.pbLoading);
        this.f90426m = (TextView) findViewById(C25727R.id.tvLoading);
        this.f90421h = findViewById(C23985R.id.llQuickSeat);
        this.f90422i = findViewById(C23985R.id.llAutoSeat);
        this.f90423j = findViewById(C23985R.id.llreserve);
        this.f90424k = findViewById(C23985R.id.llHelp);
        this.f90414a.setText(C23985R.string.moduleName);
        this.f90415b.setOnClickListener(this);
        this.f90421h.setOnClickListener(this);
        this.f90422i.setOnClickListener(this);
        this.f90423j.setOnClickListener(this);
        this.f90424k.setOnClickListener(this);
    }

    /* renamed from: e5 */
    public final void m97845e5() {
        this.f90429p.startActivityForResult(new Intent(this.f90429p, (Class<?>) AutoSeatActivity.class), f90410C);
    }

    /* renamed from: g5 */
    public final void m97847g5() {
        this.f90429p.startActivityForResult(new Intent(this.f90429p, (Class<?>) MyReserveListActivity.class), f90409B);
    }

    /* renamed from: h5 */
    public final void m97848h5(List<School> list, List<ArrayList<Library>> list2, List<ArrayList<ArrayList<String>>> list3) {
        ViewOnClickListenerC33682a viewOnClickListenerC33682aM136265I = new ViewOnClickListenerC33682a.a(this, new C23999b()).m136276T(C23985R.layout.quick_seat_pickerview, new C23998a()).m136267K(true).m136265I();
        this.f90427n = viewOnClickListenerC33682aM136265I;
        viewOnClickListenerC33682aM136265I.m136223C(list, list2, list3);
        this.f90427n.m94443t();
    }

    /* renamed from: l5 */
    public final void m97851l5() {
        this.f90428o.destroyLoader(64001);
        this.f90425l.setVisibility(0);
        String strM158013h = C38282b.m158013h();
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM158013h);
        this.f90428o.initLoader(64001, bundle, new C24000c(this, null));
    }

    /* renamed from: n5 */
    public final void m97852n5() {
        this.f90428o.destroyLoader(f90413z);
        this.f90425l.setVisibility(0);
        String strM158012g = C38282b.m158012g();
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM158012g);
        this.f90428o.initLoader(f90413z, bundle, new C24000c(this, null));
    }

    /* renamed from: q5 */
    public final void m97853q5(int i11, int i12) {
        this.f90428o.destroyLoader(f90408A);
        this.f90425l.setVisibility(0);
        String strM158015j = C38282b.m158015j(i11, i12);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM158015j);
        this.f90428o.initLoader(f90408A, bundle, new C24000c(this, null));
    }

    /* renamed from: s5 */
    public final void m97854s5(int i11, int i12, int i13) {
        School school = this.f90430q.get(i11);
        Library library = !school.getLibrarys().isEmpty() ? this.f90431r.get(i11).get(i12) : null;
        m97853q5(library == null ? school.getCid() : library.getLid(), this.f90433t[i13]);
    }

    /* renamed from: u5 */
    public final void m97856u5(boolean z11) {
        this.f90434u = !z11;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: f5 */
    public final void m97846f5() {
        C39130b.m159343a().m159344b(this, "", C38282b.m158009d());
    }

    /* renamed from: i5 */
    public final void m97849i5(Result result) {
        if (result.getStatus() == 1) {
            MyLearnInfo myLearnInfo = (MyLearnInfo) result.getData();
            this.f90418e.setVisibility(8);
            this.f90419f.setVisibility(8);
            this.f90420g.setVisibility(8);
            if (myLearnInfo.getHaveAppointmentAtThisMonth() > 0) {
                m97856u5(true);
                if (myLearnInfo.getApm() == null) {
                    long totalLearningMinutes = myLearnInfo.getTotalLearningMinutes() / 60;
                    this.f90416c.setText("你在图书馆累计学习：" + totalLearningMinutes + "小时");
                    int readerCountBeyondByMe = myLearnInfo.getReaderCountBeyondByMe();
                    this.f90417d.setText(String.format(this.f90429p.getString(C23985R.string.tip_Beyondbyme), readerCountBeyondByMe + ""));
                    return;
                }
                ReserveInfo apm = myLearnInfo.getApm();
                this.f90416c.setText(C23985R.string.seatinfo);
                this.f90417d.setText(getString(C23985R.string.time) + C24017a.m97927c(apm.getStime(), apm.getEtime()));
                this.f90418e.setText(getString(C23985R.string.address) + C24017a.m97925a(apm));
                this.f90419f.setText(getString(C23985R.string.seat) + apm.getSnumber());
                this.f90418e.setVisibility(0);
                this.f90419f.setVisibility(0);
                String string = getString(C23985R.string.seat_tipinfo);
                if (apm.getSigntime() > 0) {
                    string = getString(C23985R.string.state_end_sign);
                }
                this.f90420g.setText(string);
                this.f90420g.setVisibility(0);
                m97856u5(false);
                return;
            }
            this.f90416c.setText(C23985R.string.no_seatinfo);
            int readerCountBeyondMe = myLearnInfo.getReaderCountBeyondMe();
            this.f90417d.setText(String.format(this.f90429p.getString(C23985R.string.tip_Beyondme), readerCountBeyondMe + ""));
            return;
        }
        String message = result.getMessage();
        if (C26117w.m106865q(message)) {
            message = "获取数据失败了，稍候再试吧";
        }
        C6518a.m23606k(this.f90429p, message).m23623s();
    }

    /* renamed from: j5 */
    public final void m97850j5(Result result) throws Resources.NotFoundException {
        if (result.getStatus() == 1) {
            ArrayList arrayList = (ArrayList) result.getData();
            if (arrayList.isEmpty()) {
                C6518a.m23606k(this.f90429p, "没有图书馆列表").m23623s();
                return;
            } else {
                this.f90430q.addAll(arrayList);
                m97857v5();
                return;
            }
        }
        String message = result.getMessage();
        if (C26117w.m106865q(message)) {
            message = "获取数据失败了，稍候再试吧";
        }
        C6518a.m23606k(this.f90429p, message).m23623s();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 64017) {
            if (i12 == -1 && intent != null && intent.getBundleExtra("args").getBoolean("isCancelReserve")) {
                m97851l5();
                return;
            }
            return;
        }
        if (i11 == 64018) {
            if (i12 == -1) {
                m97851l5();
                return;
            }
            return;
        }
        super.onActivityResult(i11, i12, intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f90415b) {
            finish();
        } else if (view == this.f90421h) {
            if (this.f90434u) {
                C6518a.m23606k(this, "你已预约过").m23623s();
                NBSActionInstrumentation.onClickEventExit();
                return;
            } else if (this.f90430q.isEmpty()) {
                m97852n5();
            } else {
                m97857v5();
            }
        } else if (view == this.f90422i) {
            if (this.f90434u) {
                C6518a.m23606k(this, "你已预约过").m23623s();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            m97845e5();
        } else if (view == this.f90423j) {
            m97847g5();
        } else if (view == this.f90424k) {
            m97846f5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C23985R.layout.activity_seat_main);
        this.f90429p = this;
        this.f90428o = getLoaderManager();
        initView();
        m97851l5();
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

    /* renamed from: t5 */
    public final void m97855t5(Result result) {
        if (result.getStatus() == 1) {
            ReserveInfo reserveInfo = (ReserveInfo) result.getData();
            if (reserveInfo != null) {
                this.f90416c.setText(C23985R.string.seatinfo);
                this.f90417d.setText(getString(C23985R.string.time) + C24017a.m97927c(reserveInfo.getStime(), reserveInfo.getEtime()));
                this.f90418e.setText(getString(C23985R.string.address) + C24017a.m97925a(reserveInfo));
                this.f90419f.setText(getString(C23985R.string.seat) + reserveInfo.getSnumber());
                this.f90418e.setVisibility(0);
                this.f90419f.setVisibility(0);
                this.f90420g.setVisibility(0);
                m97856u5(false);
                return;
            }
            return;
        }
        String message = result.getMessage();
        if (C26117w.m106865q(message)) {
            message = "获取数据失败了，稍候再试吧";
        }
        C6518a.m23606k(this.f90429p, message).m23623s();
    }

    /* renamed from: v5 */
    public final void m97857v5() throws Resources.NotFoundException {
        String[] stringArray = getResources().getStringArray(C23985R.array.time_array);
        ArrayList<String> arrayList = new ArrayList<>();
        Collections.addAll(arrayList, stringArray);
        this.f90433t = getResources().getIntArray(C23985R.array.time_int_array);
        for (School school : this.f90430q) {
            ArrayList<Library> arrayList2 = new ArrayList<>();
            if (school.getLibrarys() != null && !school.getLibrarys().isEmpty()) {
                arrayList2.addAll(school.getLibrarys());
            }
            this.f90431r.add(arrayList2);
            ArrayList<ArrayList<String>> arrayList3 = new ArrayList<>();
            if (arrayList2.isEmpty()) {
                arrayList3.add(arrayList);
            } else {
                Iterator<Library> it = arrayList2.iterator();
                while (it.hasNext()) {
                    it.next();
                    arrayList3.add(arrayList);
                }
            }
            this.f90432s.add(arrayList3);
        }
        m97848h5(this.f90430q, this.f90431r, this.f90432s);
    }
}
