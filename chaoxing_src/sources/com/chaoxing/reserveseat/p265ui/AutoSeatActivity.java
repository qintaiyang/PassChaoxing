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
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.reserveseat.C23985R;
import com.chaoxing.reserveseat.model.Library;
import com.chaoxing.reserveseat.model.LibraryRoom;
import com.chaoxing.reserveseat.model.School;
import com.chaoxing.reserveseat.p265ui.C24018b;
import com.chaoxing.reserveseat.p265ui.LibRoomAdapter;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataLoader;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.AnalyticsConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p633hq.ViewOnClickListenerC33682a;
import p691jq.InterfaceC35179a;
import p825or.C38282b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AutoSeatActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: w */
    public static final int f90374w = 64513;

    /* renamed from: x */
    public static final int f90375x = 64514;

    /* renamed from: y */
    public static final int f90376y = 64528;

    /* renamed from: a */
    public Button f90377a;

    /* renamed from: b */
    public TextView f90378b;

    /* renamed from: c */
    public TextView f90379c;

    /* renamed from: d */
    public TextView f90380d;

    /* renamed from: e */
    public View f90381e;

    /* renamed from: f */
    public View f90382f;

    /* renamed from: g */
    public RecyclerView f90383g;

    /* renamed from: h */
    public View f90384h;

    /* renamed from: i */
    public ViewOnClickListenerC33682a f90385i;

    /* renamed from: j */
    public Activity f90386j;

    /* renamed from: k */
    public LoaderManager f90387k;

    /* renamed from: l */
    public List<School> f90388l = new ArrayList();

    /* renamed from: m */
    public List<ArrayList<Library>> f90389m = new ArrayList();

    /* renamed from: n */
    public List<LibraryRoom> f90390n = new ArrayList();

    /* renamed from: o */
    public LibRoomAdapter f90391o;

    /* renamed from: p */
    public C24018b f90392p;

    /* renamed from: q */
    public long f90393q;

    /* renamed from: r */
    public long f90394r;

    /* renamed from: s */
    public int f90395s;

    /* renamed from: t */
    public int f90396t;

    /* renamed from: u */
    public School f90397u;

    /* renamed from: v */
    public Library f90398v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.AutoSeatActivity$a */
    public class C23993a implements LibRoomAdapter.InterfaceC24002b {
        public C23993a() {
        }

        @Override // com.chaoxing.reserveseat.p265ui.LibRoomAdapter.InterfaceC24002b
        /* renamed from: a */
        public void mo97833a(LibraryRoom libraryRoom) {
            AutoSeatActivity.this.m97827h5(libraryRoom);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.AutoSeatActivity$b */
    public class C23994b implements C24018b.c {
        public C23994b() {
        }

        @Override // com.chaoxing.reserveseat.p265ui.C24018b.c
        /* renamed from: a */
        public void mo97834a(String str, long j11, long j12) {
            AutoSeatActivity.this.f90393q = j11;
            AutoSeatActivity.this.f90394r = j12;
            AutoSeatActivity.this.f90379c.setText(str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.AutoSeatActivity$c */
    public class C23995c implements InterfaceC35179a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.reserveseat.ui.AutoSeatActivity$c$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                AutoSeatActivity.this.f90385i.m136229y();
                AutoSeatActivity.this.m97826g5();
                AutoSeatActivity.this.f90385i.m94428d();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.reserveseat.ui.AutoSeatActivity$c$b */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                AutoSeatActivity.this.f90385i.m94428d();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C23995c() {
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
    /* renamed from: com.chaoxing.reserveseat.ui.AutoSeatActivity$d */
    public class C23996d implements ViewOnClickListenerC33682a.b {
        public C23996d() {
        }

        @Override // p633hq.ViewOnClickListenerC33682a.b
        /* renamed from: a */
        public void mo80376a(int i11, int i12, int i13, View view) {
            AutoSeatActivity autoSeatActivity = AutoSeatActivity.this;
            autoSeatActivity.f90395s = i11;
            autoSeatActivity.f90396t = i12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.AutoSeatActivity$e */
    public class C23997e implements LoaderManager.LoaderCallbacks<Result> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.reserveseat.ui.AutoSeatActivity$e$a */
        public class a implements DataLoader.OnCompleteListener {
            public a() {
            }

            @Override // com.fanzhou.loader.DataLoader.OnCompleteListener
            public void onCompleteInBackground(int i11, Result result) {
                DataParser.parseList4(AutoSeatActivity.this.f90386j, result, School.class);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.reserveseat.ui.AutoSeatActivity$e$b */
        public class b implements DataLoader.OnCompleteListener {
            public b() {
            }

            @Override // com.fanzhou.loader.DataLoader.OnCompleteListener
            public void onCompleteInBackground(int i11, Result result) {
                DataParser.parseList4(AutoSeatActivity.this.f90386j, result, LibraryRoom.class);
            }
        }

        public C23997e() {
        }

        public /* synthetic */ C23997e(AutoSeatActivity autoSeatActivity, C23993a c23993a) {
            this();
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result result) throws Resources.NotFoundException {
            AutoSeatActivity.this.f90387k.destroyLoader(loader.getId());
            AutoSeatActivity.this.f90384h.setVisibility(8);
            switch (loader.getId()) {
                case AutoSeatActivity.f90374w /* 64513 */:
                    AutoSeatActivity.this.m97824j5(result);
                    break;
                case AutoSeatActivity.f90375x /* 64514 */:
                    AutoSeatActivity.this.m97830n5(result);
                    break;
            }
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int i11, Bundle bundle) {
            switch (i11) {
                case AutoSeatActivity.f90374w /* 64513 */:
                    DataLoader dataLoader = new DataLoader(AutoSeatActivity.this.f90386j, bundle);
                    dataLoader.setOnCompleteListener(new a());
                    return dataLoader;
                case AutoSeatActivity.f90375x /* 64514 */:
                    DataLoader dataLoader2 = new DataLoader(AutoSeatActivity.this.f90386j, bundle);
                    dataLoader2.setOnCompleteListener(new b());
                    return dataLoader2;
                default:
                    return null;
            }
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    private void initView() {
        this.f90377a = (Button) findViewById(C25727R.id.btnLeft);
        this.f90378b = (TextView) findViewById(C23985R.id.tvTitle);
        this.f90379c = (TextView) findViewById(C23985R.id.tvAuto_time);
        this.f90380d = (TextView) findViewById(C23985R.id.tvAuto_address);
        this.f90381e = findViewById(C23985R.id.rlAuto_time);
        this.f90382f = findViewById(C23985R.id.rlAuto_address);
        this.f90384h = findViewById(C23985R.id.pbLoading);
        RecyclerView recyclerView = (RecyclerView) findViewById(C23985R.id.rvRoom);
        this.f90383g = recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        this.f90383g.addItemDecoration(new GridSpacingItemDecoration(2, 15, false));
        LibRoomAdapter libRoomAdapter = new LibRoomAdapter(this.f90386j, this.f90390n);
        this.f90391o = libRoomAdapter;
        this.f90383g.setAdapter(libRoomAdapter);
        this.f90378b.setText(C23985R.string.autoseat);
        this.f90377a.setOnClickListener(this);
        this.f90381e.setOnClickListener(this);
        this.f90382f.setOnClickListener(this);
        this.f90391o.m97860o(new C23993a());
        this.f90392p.m97934g(new C23994b());
    }

    /* renamed from: s5 */
    private void m97825s5() {
        this.f90387k.destroyLoader(f90374w);
        this.f90384h.setVisibility(0);
        String strM158012g = C38282b.m158012g();
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM158012g);
        this.f90387k.initLoader(f90374w, bundle, new C23997e(this, null));
    }

    /* renamed from: g5 */
    public final void m97826g5() {
        School school = this.f90388l.get(this.f90395s);
        this.f90397u = school;
        if (!school.getLibrarys().isEmpty()) {
            this.f90398v = this.f90389m.get(this.f90395s).get(this.f90396t);
        }
        String cname = this.f90397u.getCname();
        if (this.f90398v != null) {
            cname = cname + this.f90398v.getLname();
        }
        this.f90380d.setText(cname);
        m97829l5();
    }

    /* renamed from: h5 */
    public final void m97827h5(LibraryRoom libraryRoom) {
        Intent intent = new Intent(this.f90386j, (Class<?>) ReserveSeatInRoomActicity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("roomInfo", libraryRoom);
        bundle.putLong(AnalyticsConfig.RTD_START_TIME, this.f90393q);
        bundle.putLong("endTime", this.f90394r);
        bundle.putString("timeQuantum", this.f90379c.getText().toString());
        intent.putExtra("args", bundle);
        this.f90386j.startActivityForResult(intent, f90376y);
    }

    /* renamed from: l5 */
    public final void m97829l5() {
        if (this.f90393q == 0 || this.f90394r == 0) {
            return;
        }
        School school = this.f90397u;
        if (school == null && this.f90398v == null) {
            return;
        }
        Library library = this.f90398v;
        m97831q5(library == null ? school.getCid() : library.getLid(), this.f90393q, this.f90394r);
    }

    /* renamed from: q5 */
    public final void m97831q5(int i11, long j11, long j12) {
        this.f90387k.destroyLoader(f90375x);
        this.f90384h.setVisibility(0);
        String strM158008c = C38282b.m158008c(i11, j11, j12);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM158008c);
        this.f90387k.initLoader(f90375x, bundle, new C23997e(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j5 */
    public void m97824j5(Result result) throws Resources.NotFoundException {
        if (result.getStatus() == 1) {
            ArrayList arrayList = (ArrayList) result.getData();
            if (arrayList.isEmpty()) {
                C6518a.m23606k(this.f90386j, "没有图书馆列表").m23623s();
                return;
            }
            this.f90388l.addAll(arrayList);
            Collections.addAll(new ArrayList(), getResources().getStringArray(C23985R.array.time_array));
            for (School school : this.f90388l) {
                ArrayList<Library> arrayList2 = new ArrayList<>();
                if (school.getLibrarys() != null && !school.getLibrarys().isEmpty()) {
                    arrayList2.addAll(school.getLibrarys());
                }
                this.f90389m.add(arrayList2);
            }
            return;
        }
        m97832t5(result);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i5 */
    public final void m97828i5(List<School> list, List<ArrayList<Library>> list2) {
        if (list.isEmpty()) {
            return;
        }
        ViewOnClickListenerC33682a viewOnClickListenerC33682aM136265I = new ViewOnClickListenerC33682a.a(this, new C23996d()).m136276T(C23985R.layout.quick_seat_pickerview, new C23995c()).m136267K(true).m136265I();
        this.f90385i = viewOnClickListenerC33682aM136265I;
        viewOnClickListenerC33682aM136265I.m136222B(list, list2);
        this.f90385i.m94443t();
    }

    /* renamed from: n5 */
    public final void m97830n5(Result result) {
        if (result.getStatus() == 1) {
            this.f90390n.clear();
            List list = (List) result.getData();
            if (list != null && !list.isEmpty()) {
                this.f90390n.addAll(list);
                this.f90391o.notifyDataSetChanged();
                return;
            }
            return;
        }
        m97832t5(result);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 64528) {
            if (i12 == -1) {
                setResult(-1);
                this.f90386j.finish();
                return;
            }
            return;
        }
        super.onActivityResult(i11, i12, intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f90377a) {
            this.f90386j.finish();
        } else if (view == this.f90381e) {
            this.f90392p.m97935h();
        } else if (view == this.f90382f) {
            m97828i5(this.f90388l, this.f90389m);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C23985R.layout.activity_seat_autochoose);
        this.f90386j = this;
        this.f90387k = getLoaderManager();
        this.f90392p = new C24018b(this.f90386j);
        initView();
        m97825s5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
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

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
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
    public final void m97832t5(Result result) {
        String message = result.getMessage();
        if (C26117w.m106865q(message)) {
            message = "获取数据失败了，稍候再试吧";
        }
        C6518a.m23606k(this.f90386j, message).m23623s();
    }
}
