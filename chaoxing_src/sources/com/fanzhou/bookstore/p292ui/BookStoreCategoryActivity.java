package com.fanzhou.bookstore.p292ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.C6660m;
import com.chaoxing.core.DefaultFragmentActivity;
import com.fanzhou.C25727R;
import com.fanzhou.bookstore.document.OpdsLibraryInfo;
import com.fanzhou.bookstore.document.RssCataInfo;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fanzhou.widget.GestureRelativeLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import tv.C40381e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookStoreCategoryActivity extends DefaultFragmentActivity implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* renamed from: a */
    public ImageView f98495a;

    /* renamed from: b */
    public ImageView f98496b;

    /* renamed from: c */
    public TextView f98497c;

    /* renamed from: d */
    public ListView f98498d;

    /* renamed from: e */
    public C25744c f98499e;

    /* renamed from: f */
    public GestureRelativeLayout f98500f;

    /* renamed from: g */
    public GestureDetector f98501g;

    /* renamed from: h */
    public List<RssCataInfo> f98502h;

    /* renamed from: i */
    public OpdsLibraryInfo f98503i;

    /* renamed from: j */
    public View f98504j;

    /* renamed from: k */
    public C40381e f98505k;

    /* renamed from: l */
    public Context f98506l = this;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.BookStoreCategoryActivity$a */
    public class C25742a extends GestureDetectorOnGestureListenerC26105k {
        public C25742a(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: g */
        public void mo43977g() {
            BookStoreCategoryActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.BookStoreCategoryActivity$b */
    public class C25743b extends C26058b {
        public C25743b() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            BookStoreCategoryActivity.this.f98499e.notifyDataSetChanged();
            if (BookStoreCategoryActivity.this.f98502h.size() <= 0) {
                C6518a.m23606k(BookStoreCategoryActivity.this.f98506l, "数据加载失败").m23623s();
            }
            BookStoreCategoryActivity.this.f98504j.setVisibility(8);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            BookStoreCategoryActivity.this.f98502h.clear();
            BookStoreCategoryActivity.this.f98504j.setVisibility(0);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            BookStoreCategoryActivity.this.f98502h.add((RssCataInfo) obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.BookStoreCategoryActivity$c */
    public class C25744c extends BaseAdapter {

        /* renamed from: a */
        public List<RssCataInfo> f98509a;

        /* renamed from: b */
        public LayoutInflater f98510b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.bookstore.ui.BookStoreCategoryActivity$c$a */
        public class a {

            /* renamed from: a */
            public TextView f98512a;

            public a() {
            }
        }

        @Override // android.widget.Adapter
        public long getItemId(int arg0) {
            return arg0;
        }

        public C25744c(List<RssCataInfo> cataList) {
            this.f98509a = cataList;
            this.f98510b = (LayoutInflater) BookStoreCategoryActivity.this.f98506l.getSystemService("layout_inflater");
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f98509a.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int arg0) {
            return this.f98509a.get(arg0);
        }

        @Override // android.widget.Adapter
        public View getView(int arg0, View arg1, ViewGroup arg2) {
            View viewInflate;
            a aVar;
            if (arg1 == null) {
                aVar = new a();
                viewInflate = this.f98510b.inflate(C25727R.layout.opds_search_book_list_item, (ViewGroup) null);
                aVar.f98512a = (TextView) viewInflate.findViewById(C25727R.id.tvRssCataItemName);
                viewInflate.setTag(aVar);
            } else {
                viewInflate = arg1;
                aVar = (a) arg1.getTag();
            }
            RssCataInfo rssCataInfo = this.f98509a.get(arg0);
            if (rssCataInfo != null) {
                aVar.f98512a.setVisibility(0);
                aVar.f98512a.setText(rssCataInfo.getCataName());
            }
            return viewInflate;
        }
    }

    /* renamed from: a5 */
    private void m105187a5() {
        this.f98502h = new ArrayList();
        C25744c c25744c = new C25744c(this.f98502h);
        this.f98499e = c25744c;
        this.f98498d.setAdapter((ListAdapter) c25744c);
        OpdsLibraryInfo opdsLibraryInfo = (OpdsLibraryInfo) getIntent().getParcelableExtra("lib");
        this.f98503i = opdsLibraryInfo;
        if (opdsLibraryInfo != null) {
            this.f98497c.setText(opdsLibraryInfo.getTitle());
            m105190X4(this.f98503i.getMainUrl());
        }
    }

    /* renamed from: b5 */
    private void m105188b5() {
        this.f98495a.setOnClickListener(this);
        this.f98496b.setOnClickListener(this);
        this.f98498d.setOnItemClickListener(this);
        this.f98500f = (GestureRelativeLayout) findViewById(C25727R.id.libContentConter);
        GestureDetector gestureDetector = new GestureDetector(this, new C25742a(this));
        this.f98501g = gestureDetector;
        this.f98500f.setGestureDetector(gestureDetector);
    }

    /* renamed from: c5 */
    private void m105189c5() {
        this.f98497c = (TextView) findViewById(C25727R.id.title);
        this.f98495a = (ImageView) findViewById(C25727R.id.btnBack);
        ImageView imageView = (ImageView) findViewById(C25727R.id.btnSearch);
        this.f98496b = imageView;
        imageView.setVisibility(0);
        this.f98498d = (ListView) findViewById(C25727R.id.categoryListView);
        this.f98504j = findViewById(C25727R.id.pbContentWait);
    }

    /* renamed from: X4 */
    public final void m105190X4(String categoryUrl) {
        C40381e c40381e = this.f98505k;
        if (c40381e != null && !c40381e.m106461l()) {
            this.f98505k.m106455d(true);
        }
        C40381e c40381e2 = new C40381e(new C25743b());
        this.f98505k = c40381e2;
        c40381e2.m106456f(categoryUrl);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C25727R.id.btnBack) {
            finish();
        } else if (id2 == C25727R.id.btnSearch) {
            if (this.f98503i == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            } else {
                Intent intent = new Intent();
                intent.putExtra("lib", this.f98503i);
                C6660m.m24253m().m24260G(this.f98506l, intent, -1);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.activity_book_source_category);
        m105189c5();
        m105188b5();
        m105187a5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C40381e c40381e = this.f98505k;
        if (c40381e != null && !c40381e.m106461l()) {
            this.f98505k.m106455d(true);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
        NBSActionInstrumentation.onItemClickEnter(arg1, arg2);
        if (!C33960f.m137136l(this.f98506l)) {
            C6518a.m23605j(this.f98506l, C25727R.string.message_no_network).m23623s();
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        RssCataInfo rssCataInfo = this.f98502h.get(arg2);
        if (rssCataInfo != null) {
            Intent intent = new Intent(this.f98506l, (Class<?>) BookCateDetailInfoActivity.class);
            intent.putExtra("cataName", rssCataInfo.getCataName());
            intent.putExtra("bookType", getIntent().getIntExtra("bookType", 1));
            startActivity(intent);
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

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
