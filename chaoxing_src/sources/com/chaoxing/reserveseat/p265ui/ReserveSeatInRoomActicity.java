package com.chaoxing.reserveseat.p265ui;

import android.app.Activity;
import android.app.LoaderManager;
import android.content.Loader;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.reserveseat.C23985R;
import com.chaoxing.reserveseat.model.Library;
import com.chaoxing.reserveseat.model.LibraryRoom;
import com.chaoxing.reserveseat.model.Seat;
import com.chaoxing.reserveseat.p265ui.C24018b;
import com.chaoxing.reserveseat.p265ui.SeatAdapter;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataLoader;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.AnalyticsConfig;
import java.util.ArrayList;
import java.util.List;
import p825or.C38282b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ReserveSeatInRoomActicity extends DefaultActivity implements View.OnClickListener {

    /* renamed from: t */
    public static final int f90502t = 64257;

    /* renamed from: u */
    public static final int f90503u = 64258;

    /* renamed from: a */
    public Button f90504a;

    /* renamed from: b */
    public TextView f90505b;

    /* renamed from: c */
    public TextView f90506c;

    /* renamed from: d */
    public TextView f90507d;

    /* renamed from: e */
    public TextView f90508e;

    /* renamed from: f */
    public RecyclerView f90509f;

    /* renamed from: g */
    public Button f90510g;

    /* renamed from: h */
    public View f90511h;

    /* renamed from: i */
    public LoaderManager f90512i;

    /* renamed from: j */
    public Activity f90513j;

    /* renamed from: k */
    public LibraryRoom f90514k;

    /* renamed from: l */
    public SeatAdapter f90515l;

    /* renamed from: o */
    public C24018b f90518o;

    /* renamed from: p */
    public long f90519p;

    /* renamed from: q */
    public long f90520q;

    /* renamed from: r */
    public String f90521r;

    /* renamed from: m */
    public List<Seat> f90516m = new ArrayList();

    /* renamed from: n */
    public List<Seat> f90517n = new ArrayList();

    /* renamed from: s */
    public DataLoader.OnCompleteListener f90522s = new C24012c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.ReserveSeatInRoomActicity$a */
    public class C24010a implements SeatAdapter.InterfaceC24015b {
        public C24010a() {
        }

        @Override // com.chaoxing.reserveseat.p265ui.SeatAdapter.InterfaceC24015b
        /* renamed from: a */
        public void mo97918a(Seat seat) {
            ReserveSeatInRoomActicity reserveSeatInRoomActicity = ReserveSeatInRoomActicity.this;
            Seat seatM97914n5 = reserveSeatInRoomActicity.m97914n5(reserveSeatInRoomActicity.f90517n, seat);
            if (seatM97914n5 != null) {
                ReserveSeatInRoomActicity.this.f90517n.remove(seatM97914n5);
            } else {
                ReserveSeatInRoomActicity.this.f90517n.clear();
                ReserveSeatInRoomActicity.this.f90517n.add(seat);
            }
            ReserveSeatInRoomActicity.this.f90515l.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.ReserveSeatInRoomActicity$b */
    public class C24011b implements C24018b.c {
        public C24011b() {
        }

        @Override // com.chaoxing.reserveseat.p265ui.C24018b.c
        /* renamed from: a */
        public void mo97834a(String str, long j11, long j12) {
            ReserveSeatInRoomActicity.this.f90519p = j11;
            ReserveSeatInRoomActicity.this.f90520q = j12;
            ReserveSeatInRoomActicity.this.f90521r = str;
            ReserveSeatInRoomActicity.this.m97915q5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.ReserveSeatInRoomActicity$c */
    public class C24012c implements DataLoader.OnCompleteListener {
        public C24012c() {
        }

        @Override // com.fanzhou.loader.DataLoader.OnCompleteListener
        public void onCompleteInBackground(int i11, Result result) {
            switch (i11) {
                case ReserveSeatInRoomActicity.f90502t /* 64257 */:
                    DataParser.parseMsgObject(ReserveSeatInRoomActicity.this.f90513j, result, LibraryRoom.class);
                    break;
                case 64258:
                    DataParser.parseResultStatus(ReserveSeatInRoomActicity.this.f90513j, result);
                    break;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.ReserveSeatInRoomActicity$d */
    public class C24013d implements LoaderManager.LoaderCallbacks<Result> {
        public C24013d() {
        }

        public /* synthetic */ C24013d(ReserveSeatInRoomActicity reserveSeatInRoomActicity, C24010a c24010a) {
            this();
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result result) {
            ReserveSeatInRoomActicity.this.f90512i.destroyLoader(loader.getId());
            ReserveSeatInRoomActicity.this.f90511h.setVisibility(8);
            switch (loader.getId()) {
                case ReserveSeatInRoomActicity.f90502t /* 64257 */:
                    ReserveSeatInRoomActicity.this.m97912Q4(result);
                    break;
                case 64258:
                    ReserveSeatInRoomActicity.this.m97913T4(result);
                    break;
            }
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int i11, Bundle bundle) {
            DataLoader dataLoader = new DataLoader(ReserveSeatInRoomActicity.this.f90513j, bundle);
            dataLoader.setOnCompleteListener(ReserveSeatInRoomActicity.this.f90522s);
            return dataLoader;
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    private void initView() {
        this.f90504a = (Button) findViewById(C25727R.id.btnLeft);
        this.f90505b = (TextView) findViewById(C23985R.id.tvTitle);
        this.f90506c = (TextView) findViewById(C23985R.id.tvFloorName);
        this.f90507d = (TextView) findViewById(C23985R.id.tvTime);
        this.f90508e = (TextView) findViewById(C23985R.id.tvRoomName);
        RecyclerView recyclerView = (RecyclerView) findViewById(C23985R.id.rvSeat);
        this.f90509f = recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(this, 10));
        this.f90509f.addItemDecoration(new GridSpacingItemDecoration(10, 10, false));
        this.f90510g = (Button) findViewById(C23985R.id.btnSelectOK);
        View viewFindViewById = findViewById(C23985R.id.pbLoading);
        this.f90511h = viewFindViewById;
        viewFindViewById.setClickable(true);
        this.f90505b.setText(C23985R.string.autoseat);
        SeatAdapter seatAdapter = new SeatAdapter(this.f90513j, this.f90516m, this.f90517n);
        this.f90515l = seatAdapter;
        seatAdapter.m97923q(new C24010a());
        this.f90509f.setAdapter(this.f90515l);
        this.f90504a.setOnClickListener(this);
        this.f90510g.setOnClickListener(this);
        this.f90518o.m97934g(new C24011b());
    }

    /* renamed from: q5 */
    public final void m97915q5() {
        this.f90512i.destroyLoader(f90502t);
        this.f90511h.setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C38282b.m158010e(this.f90514k.getRid(), this.f90519p, this.f90520q));
        this.f90512i.initLoader(f90502t, bundle, new C24013d(this, null));
    }

    /* renamed from: s5 */
    public final void m97916s5() {
        if (this.f90517n.isEmpty()) {
            C6518a.m23606k(this, "您还没有选座位").m23623s();
            return;
        }
        this.f90511h.setVisibility(0);
        int sid = this.f90517n.get(0).getSid();
        this.f90512i.destroyLoader(64258);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C38282b.m158016k(sid, this.f90519p, this.f90520q));
        this.f90512i.initLoader(64258, bundle, new C24013d(this, null));
    }

    /* renamed from: Q4 */
    public final void m97912Q4(Result result) {
        if (result.getStatus() == 1) {
            LibraryRoom libraryRoom = (LibraryRoom) result.getData();
            if (libraryRoom != null) {
                Library library = libraryRoom.getLibrary();
                this.f90506c.setText(library.getCname() + library.getLname());
                this.f90507d.setText(this.f90521r);
                this.f90508e.setText(libraryRoom.getRname());
                List<Seat> seats = libraryRoom.getSeats();
                if (seats != null && !seats.isEmpty()) {
                    this.f90516m.clear();
                    this.f90516m.addAll(seats);
                    this.f90515l.notifyDataSetChanged();
                    return;
                }
                return;
            }
            return;
        }
        m97917t5(result.getMessage(), "获取座位信息失败了");
    }

    /* renamed from: T4 */
    public final void m97913T4(Result result) {
        if (result.getStatus() == 1) {
            setResult(-1);
            this.f90513j.finish();
        } else {
            m97917t5(result.getMessage(), "预约座位失败了");
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: n5 */
    public final Seat m97914n5(List<Seat> list, Seat seat) {
        for (Seat seat2 : list) {
            if (seat2.getSid() == seat.getSid()) {
                return seat2;
            }
        }
        return null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f90504a) {
            this.f90513j.finish();
        } else if (view == this.f90510g) {
            m97916s5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C23985R.layout.activity_choose_seat);
        this.f90513j = this;
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        if (bundleExtra != null) {
            this.f90514k = (LibraryRoom) bundleExtra.getParcelable("roomInfo");
            this.f90519p = bundleExtra.getLong(AnalyticsConfig.RTD_START_TIME);
            this.f90520q = bundleExtra.getLong("endTime");
            this.f90521r = bundleExtra.getString("timeQuantum");
        }
        if (this.f90514k == null) {
            this.f90513j.finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        this.f90512i = getLoaderManager();
        this.f90518o = new C24018b(this.f90513j);
        initView();
        m97915q5();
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
    public final void m97917t5(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = str2;
        }
        C6518a.m23606k(this.f90513j, str).m23623s();
    }
}
