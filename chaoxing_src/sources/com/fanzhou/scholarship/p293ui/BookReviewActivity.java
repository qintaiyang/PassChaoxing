package com.fanzhou.scholarship.p293ui;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultActivity;
import com.fanzhou.C25727R;
import com.fanzhou.scholarship.document.BookReview;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cw.C32308d;
import java.util.ArrayList;
import java.util.List;
import p1161zl.C41948a;
import p556ew.C32910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BookReviewActivity extends DefaultActivity implements TextWatcher, AbsListView.OnScrollListener, View.OnClickListener {

    /* renamed from: A */
    public int f99183A;

    /* renamed from: E */
    public GestureDetector f99187E;

    /* renamed from: c */
    public InputMethodManager f99190c;

    /* renamed from: d */
    public ListView f99191d;

    /* renamed from: e */
    public View f99192e;

    /* renamed from: f */
    public View f99193f;

    /* renamed from: g */
    public View f99194g;

    /* renamed from: h */
    public View f99195h;

    /* renamed from: i */
    public RelativeLayout f99196i;

    /* renamed from: j */
    public EditText f99197j;

    /* renamed from: k */
    public TextView f99198k;

    /* renamed from: l */
    public CheckBox f99199l;

    /* renamed from: m */
    public Button f99200m;

    /* renamed from: n */
    public RelativeLayout f99201n;

    /* renamed from: o */
    public Button f99202o;

    /* renamed from: p */
    public TextView f99203p;

    /* renamed from: q */
    public List<BookReview> f99204q;

    /* renamed from: r */
    public C26013d f99205r;

    /* renamed from: s */
    public String f99206s;

    /* renamed from: t */
    public String f99207t;

    /* renamed from: u */
    public String f99208u;

    /* renamed from: v */
    public int f99209v;

    /* renamed from: w */
    public HandlerC25921d f99210w;

    /* renamed from: x */
    public C25922e f99211x;

    /* renamed from: a */
    public String f99188a = "https://mc.m.5read.com/api/note/comment/getComments.jspx?dxid=";

    /* renamed from: b */
    public String f99189b = "&pageSize=20&pageNum=";

    /* renamed from: y */
    public int f99212y = 500;

    /* renamed from: z */
    public int f99213z = 1;

    /* renamed from: B */
    public int f99184B = 500;

    /* renamed from: C */
    public boolean f99185C = false;

    /* renamed from: D */
    public boolean f99186D = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.BookReviewActivity$a */
    public class ViewOnClickListenerC25918a implements View.OnClickListener {
        public ViewOnClickListenerC25918a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            BookReviewActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.BookReviewActivity$b */
    public class C25919b extends GestureDetectorOnGestureListenerC26105k {
        public C25919b(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: g */
        public void mo43977g() {
            BookReviewActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.BookReviewActivity$c */
    public class C25920c extends Thread {
        final /* synthetic */ String val$msg;
        final /* synthetic */ String val$url;

        public C25920c(final String val$url, final String val$msg) {
            this.val$url = val$url;
            this.val$msg = val$msg;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            BookReviewActivity.this.f99183A = C32910b.m133801a(this.val$url, this.val$msg);
            BookReviewActivity.this.f99210w.obtainMessage(4, this.val$msg).sendToTarget();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.BookReviewActivity$d */
    public class HandlerC25921d extends Handler {
        private static final int ADD_BOOK_REVIEW = 4;
        private static final int DATA_MORE = 2;
        private static final int DATA_MORE_OK = 3;
        private static final int DATA_READY = 1;
        private static final int DATA_RESET = 0;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC25921d() {
        }

        private void addData(List<BookReview> tempList) {
            if (tempList != null) {
                BookReviewActivity.this.f99204q.addAll(tempList);
                tempList.clear();
            }
            if (BookReviewActivity.this.f99204q.size() >= BookReviewActivity.this.f99209v) {
                BookReviewActivity.this.f99191d.removeFooterView(BookReviewActivity.this.f99193f);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 == 4) {
                                if (BookReviewActivity.this.f99183A == 1) {
                                    C6518a.m23606k(BookReviewActivity.this, "评论成功").m23623s();
                                    BookReviewActivity.this.f99186D = false;
                                    BookReviewActivity.this.f99197j.setText("");
                                    if (BookReviewActivity.this.f99190c.isActive()) {
                                        BookReviewActivity.this.f99190c.hideSoftInputFromWindow(BookReviewActivity.this.f99197j.getWindowToken(), 0);
                                    }
                                    if (BookReviewActivity.this.f99203p.getVisibility() != 8) {
                                        BookReviewActivity.this.f99203p.setVisibility(8);
                                    }
                                    BookReviewActivity.this.f99213z = 1;
                                    BookReviewActivity.this.m105895v5(false);
                                } else if (BookReviewActivity.this.f99183A == 0) {
                                    C6518a.m23606k(BookReviewActivity.this, "评论失败").m23623s();
                                    BookReviewActivity.this.f99186D = false;
                                }
                            }
                        } else {
                            BookReviewActivity.this.f99201n.setVisibility(8);
                            addData((List) msg.obj);
                            BookReviewActivity.this.f99205r.notifyDataSetChanged();
                            BookReviewActivity.this.f99185C = false;
                        }
                    } else if (BookReviewActivity.this.f99209v > BookReviewActivity.this.f99204q.size()) {
                        BookReviewActivity.this.f99201n.setVisibility(0);
                        BookReviewActivity.m105887i5(BookReviewActivity.this);
                        BookReviewActivity.this.m105895v5(true);
                    }
                } else {
                    BookReviewActivity.this.f99201n.setVisibility(8);
                    addData((List) msg.obj);
                    BookReviewActivity.this.f99205r.notifyDataSetChanged();
                    if (BookReviewActivity.this.f99209v == 0) {
                        BookReviewActivity.this.f99203p.setVisibility(0);
                    }
                    BookReviewActivity.this.f99195h.setVisibility(8);
                }
            } else {
                BookReviewActivity.this.f99204q.clear();
                BookReviewActivity.this.f99205r.notifyDataSetChanged();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.BookReviewActivity$e */
    public class C25922e extends Thread {
        private boolean finished = false;
        private boolean more;

        public C25922e(boolean more) {
            this.more = more;
        }

        public boolean isFinished() {
            return this.finished;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (!this.more) {
                BookReviewActivity.this.f99210w.obtainMessage(0).sendToTarget();
            }
            ArrayList arrayList = new ArrayList();
            BookReviewActivity.this.f99209v = C32910b.m133805e(BookReviewActivity.this.f99207t + BookReviewActivity.this.f99189b + BookReviewActivity.this.f99213z, arrayList);
            if (isFinished()) {
                return;
            }
            if (this.more) {
                BookReviewActivity.this.f99210w.obtainMessage(3, arrayList).sendToTarget();
            } else {
                BookReviewActivity.this.f99210w.obtainMessage(1, arrayList).sendToTarget();
            }
        }

        public void setFinished(boolean finished) {
            this.finished = finished;
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        if (totalItemCount <= 2 || totalItemCount != firstVisibleItem + visibleItemCount || this.f99185C) {
            return;
        }
        this.f99185C = true;
        this.f99201n.setVisibility(0);
        this.f99210w.obtainMessage(2).sendToTarget();
    }

    /* renamed from: i5 */
    public static /* synthetic */ int m105887i5(BookReviewActivity bookReviewActivity) {
        int i11 = bookReviewActivity.f99213z;
        bookReviewActivity.f99213z = i11 + 1;
        return i11;
    }

    private void initView() {
        findViewById(C25727R.id.tv_left).setOnClickListener(new ViewOnClickListenerC25918a());
        this.f99191d = (ListView) findViewById(C25727R.id.lvReview);
        this.f99196i = (RelativeLayout) findViewById(C25727R.id.rlSending);
        View viewFindViewById = findViewById(C25727R.id.pbLoading);
        this.f99195h = viewFindViewById;
        viewFindViewById.setVisibility(0);
        View viewInflate = LayoutInflater.from(this).inflate(C25727R.layout.book_review_list_item_header_view, (ViewGroup) null);
        this.f99192e = viewInflate;
        this.f99197j = (EditText) viewInflate.findViewById(C25727R.id.etBookReview);
        TextView textView = (TextView) this.f99192e.findViewById(C25727R.id.tvReviewLimit);
        this.f99198k = textView;
        textView.setText(String.format(getResources().getString(C25727R.string.book_review_num_limit), Integer.valueOf(this.f99212y)));
        this.f99199l = (CheckBox) this.f99192e.findViewById(C25727R.id.cbShareTo);
        this.f99200m = (Button) this.f99192e.findViewById(C25727R.id.ibtnReview);
        this.f99191d.addHeaderView(this.f99192e);
        View viewInflate2 = LayoutInflater.from(this).inflate(C25727R.layout.listview_footer_more, (ViewGroup) null);
        this.f99193f = viewInflate2;
        this.f99201n = (RelativeLayout) viewInflate2.findViewById(C25727R.id.rlWaitMore);
        this.f99202o = (Button) this.f99193f.findViewById(C25727R.id.btnMore);
        this.f99191d.addFooterView(this.f99193f);
        this.f99202o.setVisibility(8);
        this.f99191d.setFooterDividersEnabled(false);
        this.f99201n.setVisibility(8);
        View viewInflate3 = LayoutInflater.from(this).inflate(C25727R.layout.book_review_no_infor, (ViewGroup) null);
        this.f99194g = viewInflate3;
        TextView textView2 = (TextView) viewInflate3.findViewById(C25727R.id.tvNoInfor);
        this.f99203p = textView2;
        textView2.setVisibility(8);
        this.f99191d.addFooterView(this.f99194g);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s11) {
        this.f99184B = this.f99212y - s11.length();
        this.f99198k.setText(String.format(getResources().getString(C25727R.string.book_review_num_limit), Integer.valueOf(this.f99184B)));
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s11, int start, int before, int count) {
        int i11 = this.f99184B;
        if (i11 == 0) {
            s11.subSequence(0, start);
        } else if (count > i11) {
            s11.subSequence(0, start + i11);
        }
    }

    /* renamed from: v5 */
    public void m105895v5(boolean more) {
        C25922e c25922e = this.f99211x;
        if (c25922e != null) {
            c25922e.setFinished(true);
        }
        C25922e c25922e2 = new C25922e(more);
        this.f99211x = c25922e2;
        c25922e2.start();
    }

    /* renamed from: w5 */
    public final void m105896w5() {
        this.f99187E = new GestureDetector(this, new C25919b(this));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        NBSGestureInstrument.dispatchTouchEvent(ev2);
        if (this.f99187E.onTouchEvent(ev2)) {
            return true;
        }
        return super.dispatchTouchEvent(ev2);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C25727R.id.ibtnReview) {
            String string = this.f99197j.getText().toString();
            string.getClass();
            if (string.equals("")) {
                C6518a.m23606k(this, "评论内容不能为空！").m23623s();
            } else {
                String str = this.f99206s;
                if (str != null && !str.equals("") && !this.f99186D) {
                    try {
                        String strM106669b = C26107m.m106669b(string);
                        String str2 = String.format(C32308d.f124830r0, this.f99206s, C26107m.m106669b(this.f99208u), strM106669b);
                        this.f99186D = true;
                        new C25920c(str2, null).start();
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                } else {
                    this.f99183A = 0;
                    this.f99210w.obtainMessage(4).sendToTarget();
                }
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.book_review);
        initView();
        m105896w5();
        this.f99204q = new ArrayList();
        this.f99210w = new HandlerC25921d();
        C26013d c26013d = new C26013d(this, this.f99204q);
        this.f99205r = c26013d;
        this.f99191d.setAdapter((ListAdapter) c26013d);
        this.f99206s = getIntent().getStringExtra(C41948a.c.f152355i);
        this.f99208u = getIntent().getStringExtra("bookName");
        String stringExtra = getIntent().getStringExtra("commentUrl");
        this.f99207t = stringExtra;
        if (stringExtra != null && !stringExtra.equals("")) {
            m105895v5(false);
        }
        this.f99190c = (InputMethodManager) getSystemService("input_method");
        this.f99197j.addTextChangedListener(this);
        this.f99191d.setOnScrollListener(this);
        this.f99200m.setOnClickListener(this);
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

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
    }
}
