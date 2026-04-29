package com.chaoxing.mobile.notify.p239ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.notify.bean.KeywordsListInfo;
import com.chaoxing.mobile.notify.bean.NoticeFilter;
import com.chaoxing.mobile.notify.p239ui.TitleKeywordsAdapter;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeTitleKeywordsActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: p */
    public static final String f71008p = "NoticeTitleKeywordsActivity";

    /* renamed from: q */
    public static final int f71009q = 65282;

    /* renamed from: a */
    public Activity f71010a;

    /* renamed from: b */
    public TextView f71011b;

    /* renamed from: c */
    public Button f71012c;

    /* renamed from: d */
    public Button f71013d;

    /* renamed from: e */
    public ImageView f71014e;

    /* renamed from: f */
    public ImageView f71015f;

    /* renamed from: g */
    public SwipeRecyclerView f71016g;

    /* renamed from: h */
    public TitleKeywordsAdapter f71017h;

    /* renamed from: i */
    public NoticeKeywordsTipsDialog f71018i;

    /* renamed from: k */
    public int f71020k;

    /* renamed from: j */
    public final List<NoticeFilter> f71019j = new ArrayList();

    /* renamed from: l */
    public boolean f71021l = false;

    /* renamed from: m */
    public final InterfaceC37626h f71022m = new InterfaceC37626h() { // from class: com.chaoxing.mobile.notify.ui.m0
        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public final void mo23860a(C37624f c37624f, C37624f c37624f2, int i11) {
            NoticeTitleKeywordsActivity.m76407X4(this.f71987a, c37624f, c37624f2, i11);
        }
    };

    /* renamed from: n */
    public final TitleKeywordsAdapter.InterfaceC19587b f71023n = new C19394b();

    /* renamed from: o */
    public final InterfaceC37623e f71024o = new InterfaceC37623e() { // from class: com.chaoxing.mobile.notify.ui.n0
        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public final void mo23861a7(C37625g c37625g, int i11) {
            NoticeTitleKeywordsActivity.m76406W4(this.f71993a, c37625g, i11);
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeTitleKeywordsActivity$a */
    public class RunnableC19393a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19393a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            EditText editText;
            ImageView imageView;
            NBSRunnableInstrumentation.preRunMethod(this);
            ((LinearLayoutManager) NoticeTitleKeywordsActivity.this.f71016g.getLayoutManager()).scrollToPositionWithOffset(NoticeTitleKeywordsActivity.this.f71020k, 0);
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = NoticeTitleKeywordsActivity.this.f71016g.findViewHolderForAdapterPosition(NoticeTitleKeywordsActivity.this.f71020k);
            if (viewHolderFindViewHolderForAdapterPosition != null) {
                if (NoticeTitleKeywordsActivity.this.f71020k == 0) {
                    editText = (EditText) viewHolderFindViewHolderForAdapterPosition.itemView.findViewById(C8207R.id.etTitleKey);
                    imageView = (ImageView) viewHolderFindViewHolderForAdapterPosition.itemView.findViewById(C8207R.id.ivDeleteFirst);
                } else {
                    editText = (EditText) viewHolderFindViewHolderForAdapterPosition.itemView.findViewById(C8207R.id.et_keywords);
                    imageView = (ImageView) viewHolderFindViewHolderForAdapterPosition.itemView.findViewById(C8207R.id.ivDelete);
                }
                if (editText != null) {
                    editText.requestFocus();
                    if (!C26117w.m106867s(editText.getText().toString()) && imageView != null) {
                        imageView.setVisibility(0);
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeTitleKeywordsActivity$b */
    public class C19394b implements TitleKeywordsAdapter.InterfaceC19587b {
        public C19394b() {
        }

        @Override // com.chaoxing.mobile.notify.p239ui.TitleKeywordsAdapter.InterfaceC19587b
        /* renamed from: a */
        public void mo76420a() {
            NoticeTitleKeywordsActivity.this.f71021l = true;
            NoticeTitleKeywordsActivity.this.m76417l5();
        }
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m76407X4(NoticeTitleKeywordsActivity noticeTitleKeywordsActivity, C37624f c37624f, C37624f c37624f2, int i11) {
        if (i11 != 0) {
            c37624f2.m154641a(noticeTitleKeywordsActivity.m76415g5(C8207R.drawable.icon_right_sideslip_delete));
        } else {
            noticeTitleKeywordsActivity.getClass();
        }
    }

    private void initView() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f71012c = button;
        button.setVisibility(0);
        this.f71012c.setOnClickListener(this);
        this.f71011b = (TextView) findViewById(C8207R.id.tvTitle);
        ImageView imageView = (ImageView) findViewById(C8207R.id.ivTips);
        this.f71014e = imageView;
        imageView.setOnClickListener(this);
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f71013d = button2;
        button2.setOnClickListener(this);
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.notice_keywords_foot_view, (ViewGroup) null, false);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rv_keywords);
        this.f71016g = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f71017h = new TitleKeywordsAdapter(this, this.f71019j);
        this.f71016g.m131409b(viewInflate);
        this.f71016g.setSwipeMenuCreator(this.f71022m);
        this.f71016g.setOnItemMenuClickListener(this.f71024o);
        this.f71017h.m77369q(this.f71023n);
        this.f71016g.setAdapter(this.f71017h);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(C8207R.id.ivKeywordsAdd);
        this.f71015f = imageView2;
        imageView2.setOnClickListener(this);
    }

    /* renamed from: j5 */
    public static void m76413j5(Context context, Fragment fragment, List<NoticeFilter> list, int position) {
        Intent intent = new Intent(context, (Class<?>) NoticeTitleKeywordsActivity.class);
        KeywordsListInfo keywordsListInfo = new KeywordsListInfo();
        keywordsListInfo.setList(list);
        intent.putExtra("data", keywordsListInfo);
        intent.putExtra("position", position);
        fragment.startActivityForResult(intent, 65282);
    }

    /* renamed from: f5 */
    public final List<NoticeFilter> m76414f5() {
        ArrayList arrayList = new ArrayList();
        for (NoticeFilter noticeFilter : this.f71019j) {
            if (!C26117w.m106867s(noticeFilter.getKeyword()) && noticeFilter.getKeyword().length() > 0) {
                arrayList.add(noticeFilter);
            }
        }
        return arrayList;
    }

    /* renamed from: g5 */
    public final C37627i m76415g5(int icon) {
        return new C37627i(this).m154667p(icon).m154677z(-2).m154666o(-2);
    }

    /* renamed from: i5 */
    public final boolean m76416i5() {
        for (NoticeFilter noticeFilter : this.f71019j) {
            if (!C26117w.m106867s(noticeFilter.getKeyword()) && noticeFilter.getKeyword().length() > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: n5 */
    public final void m76418n5() {
        NoticeKeywordsTipsDialog noticeKeywordsTipsDialog = new NoticeKeywordsTipsDialog(this);
        this.f71018i = noticeKeywordsTipsDialog;
        if (noticeKeywordsTipsDialog.isShowing()) {
            return;
        }
        this.f71018i.show();
    }

    /* renamed from: q5 */
    public final void m76419q5() {
        CustomerDialog customerDialogM24869N = new CustomerDialog(this.f71010a).m24858C(this.f71010a.getString(C8207R.string.notice_save_modification)).m24864I(this.f71010a.getString(C8207R.string.comment_cancle), new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.notify.ui.o0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                NoticeTitleKeywordsActivity.m76405U4(this.f71999a, dialogInterface, i11);
            }
        }).m24869N(this.f71010a.getString(C8207R.string.common_save_en_done), new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.notify.ui.p0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                NoticeTitleKeywordsActivity.m76404T4(this.f72006a, dialogInterface, i11);
            }
        });
        if (customerDialogM24869N == null || customerDialogM24869N.isShowing()) {
            return;
        }
        customerDialogM24869N.show();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m76404T4(NoticeTitleKeywordsActivity noticeTitleKeywordsActivity, DialogInterface dialogInterface, int i11) {
        noticeTitleKeywordsActivity.getClass();
        dialogInterface.dismiss();
        Intent intent = new Intent();
        KeywordsListInfo keywordsListInfo = new KeywordsListInfo();
        keywordsListInfo.setList(noticeTitleKeywordsActivity.m76414f5());
        intent.putExtra("data", keywordsListInfo);
        noticeTitleKeywordsActivity.setResult(-1, intent);
        noticeTitleKeywordsActivity.finish();
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m76405U4(NoticeTitleKeywordsActivity noticeTitleKeywordsActivity, DialogInterface dialogInterface, int i11) {
        noticeTitleKeywordsActivity.getClass();
        dialogInterface.dismiss();
        noticeTitleKeywordsActivity.onBackPressed();
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m76406W4(NoticeTitleKeywordsActivity noticeTitleKeywordsActivity, C37625g c37625g, int i11) {
        noticeTitleKeywordsActivity.getClass();
        int iM154651c = c37625g.m154651c();
        noticeTitleKeywordsActivity.f71016g.m131421s();
        C6335d.m22919d().m23008u().mo22909i(f71008p, "OnItemClick ...pos=" + iM154651c + " adapterPosition " + i11);
        if (iM154651c == 0) {
            noticeTitleKeywordsActivity.f71019j.remove(i11);
            noticeTitleKeywordsActivity.f71017h.notifyItemRemoved(i11);
            noticeTitleKeywordsActivity.m76417l5();
        }
    }

    /* renamed from: h5 */
    private void m76412h5() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f71020k = intent.getIntExtra("position", 0);
            KeywordsListInfo keywordsListInfo = (KeywordsListInfo) intent.getParcelableExtra("data");
            if (keywordsListInfo != null && keywordsListInfo.getList() != null && !keywordsListInfo.getList().isEmpty()) {
                this.f71019j.clear();
                this.f71019j.addAll(keywordsListInfo.getList());
                this.f71017h.notifyDataSetChanged();
            } else {
                this.f71019j.add(new NoticeFilter());
                TitleKeywordsAdapter titleKeywordsAdapter = this.f71017h;
                titleKeywordsAdapter.notifyItemInserted(titleKeywordsAdapter.getItemCount());
            }
            this.f71016g.post(new RunnableC19393a());
        }
        m76417l5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: l5 */
    public final void m76417l5() {
        if (m76416i5()) {
            this.f71013d.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f71013d.setClickable(true);
        } else {
            this.f71013d.setTextColor(Color.parseColor(WheelView.f45511y));
            this.f71013d.setClickable(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f71012c) {
            if (m76416i5() && this.f71021l) {
                this.f71021l = false;
                m76419q5();
            } else {
                onBackPressed();
            }
        } else if (view == this.f71014e) {
            m76418n5();
        } else if (view == this.f71013d) {
            Intent intent = new Intent();
            KeywordsListInfo keywordsListInfo = new KeywordsListInfo();
            keywordsListInfo.setList(m76414f5());
            intent.putExtra("data", keywordsListInfo);
            setResult(-1, intent);
            finish();
        } else if (view == this.f71015f) {
            if (this.f71017h.getItemCount() >= 10) {
                C6518a.m23606k(this, this.f71010a.getString(C8207R.string.notice_keyword_limit)).m23618n(17, 0, 0).m23623s();
                NBSActionInstrumentation.onClickEventExit();
                return;
            } else {
                this.f71019j.add(new NoticeFilter());
                TitleKeywordsAdapter titleKeywordsAdapter = this.f71017h;
                titleKeywordsAdapter.notifyItemInserted(titleKeywordsAdapter.getItemCount());
                m76417l5();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        supportRequestWindowFeature(1);
        setContentView(C8207R.layout.activity_notice_title_keywords_add);
        this.f71010a = this;
        initView();
        m76412h5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        NoticeKeywordsTipsDialog noticeKeywordsTipsDialog = this.f71018i;
        if (noticeKeywordsTipsDialog != null && noticeKeywordsTipsDialog.isShowing()) {
            this.f71018i.dismiss();
        }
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
