package com.chaoxing.mobile.attention.p216ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.document.Book;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attention.model.SharedData;
import com.chaoxing.mobile.attention.model.SharedDataList;
import com.chaoxing.mobile.attention.p216ui.C8497c;
import com.chaoxing.mobile.resource.p246ui.HisSubscripeDataFragment;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.C25727R;
import com.fanzhou.bookstore.p292ui.OpdsBookDetailActivity;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.scholarship.p293ui.BookDetailActivity;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p1161zl.C41948a;
import p740le.C37442g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SharedDataFragment extends AttentionBaseFragment implements View.OnClickListener {

    /* renamed from: w */
    public static final int f27696w = 65432;

    /* renamed from: x */
    public static final int f27697x = 52377;

    /* renamed from: y */
    public static final int f27698y = 20;

    /* renamed from: p */
    public C8497c f27699p;

    /* renamed from: s */
    public List<SharedData> f27702s;

    /* renamed from: t */
    public SharedData f27703t;

    /* renamed from: u */
    public Button f27704u;

    /* renamed from: q */
    public int f27700q = 1;

    /* renamed from: r */
    public int f27701r = 0;

    /* renamed from: v */
    public InterfaceC24057a f27705v = new C8493e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attention.ui.SharedDataFragment$a */
    public class C8489a implements AdapterView.OnItemClickListener {
        public C8489a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0078  */
        @Override // android.widget.AdapterView.OnItemClickListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (id2 != -1) {
                SharedData sharedData = (SharedData) SharedDataFragment.this.f27702s.get((int) id2);
                if (!C26117w.m106852d(sharedData.getType() + "", "100000001")) {
                    if (C26117w.m106852d(sharedData.getType() + "", "100000006")) {
                        SharedDataFragment.this.m32171x9(sharedData, 2);
                    } else {
                        if (C26117w.m106852d(sharedData.getType() + "", "100000004")) {
                            SharedDataFragment.this.m32170w9(sharedData);
                        }
                    }
                }
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attention.ui.SharedDataFragment$b */
    public class ViewOnClickListenerC8490b implements View.OnClickListener {
        public ViewOnClickListenerC8490b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.ui.SharedDataFragment$c */
    public class C8491c implements InterfaceC24110v {

        /* renamed from: a */
        public final /* synthetic */ SharedData f27708a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.attention.ui.SharedDataFragment$c$a */
        public class a implements InterfaceC24110v {
            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                Bundle bundle = new Bundle();
                bundle.putInt("type", 6);
                bundle.putString(C41948a.a.f152335q, C8491c.this.f27708a.getInterfdetailurl());
                Intent intent = new Intent(SharedDataFragment.this.f27650e, (Class<?>) BookDetailActivity.class);
                intent.putExtras(bundle);
                SharedDataFragment.this.f27650e.startActivity(intent);
                SharedDataFragment.this.f27703t = null;
            }
        }

        public C8491c(final SharedData val$sharedData) {
            this.f27708a = val$sharedData;
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            AccountManager.m97946E().m98038u0(1, SharedDataFragment.this, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.ui.SharedDataFragment$d */
    public class C8492d implements C8497c.d {
        public C8492d() {
        }

        @Override // com.chaoxing.mobile.attention.p216ui.C8497c.d
        /* renamed from: a */
        public void mo32172a(SharedData sharedData) {
            Intent intent = new Intent(SharedDataFragment.this.f27650e, (Class<?>) HisSubscripeDataFragment.class);
            intent.putExtra("uid", sharedData.getUid() + "");
            intent.putExtra("puid", sharedData.getPuid() + "");
            intent.putExtra("name", sharedData.getUname());
            C37442g.m153804b(SharedDataFragment.this.getContext(), intent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.ui.SharedDataFragment$e */
    public class C8493e extends C24062c0 {
        public C8493e() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            SharedDataFragment.this.mo32125l9();
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: b */
        public void mo25593b() {
            SharedDataFragment.this.f27702s.clear();
            SharedDataFragment.this.mo32125l9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.ui.SharedDataFragment$f */
    public class C8494f implements LoaderManager.LoaderCallbacks<TData<SharedDataList>> {
        public C8494f() {
        }

        public /* synthetic */ C8494f(SharedDataFragment sharedDataFragment, C8489a c8489a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<SharedDataList>> loader, TData<SharedDataList> data) {
            SharedDataFragment.this.f27652g.destroyLoader(SharedDataFragment.f27696w);
            if (data != null) {
                if (data.getResult() == 1) {
                    SharedDataFragment sharedDataFragment = SharedDataFragment.this;
                    if (sharedDataFragment.f27656k) {
                        sharedDataFragment.f27702s.clear();
                    }
                    if (data.getData() != null) {
                        SharedDataFragment.this.f27701r = data.getData().getPageCount();
                        SharedDataFragment.this.f27700q = data.getData().getPage();
                        if (data.getData().getList() != null && !data.getData().getList().isEmpty()) {
                            SharedDataFragment.this.f27702s.addAll(data.getData().getList());
                            SharedDataFragment.this.f27699p.notifyDataSetChanged();
                        }
                    }
                    if (SharedDataFragment.this.f27700q >= SharedDataFragment.this.f27701r) {
                        SharedDataFragment sharedDataFragment2 = SharedDataFragment.this;
                        sharedDataFragment2.f27660o.m107020f(sharedDataFragment2.getString(C8207R.string.list_end));
                    } else {
                        SharedDataFragment.this.f27660o.m107021g();
                    }
                    if (SharedDataFragment.this.f27702s == null || SharedDataFragment.this.f27702s.isEmpty()) {
                        SharedDataFragment.this.f27655j.setVisibility(0);
                        if (!C26117w.m106865q(data.getMsg())) {
                            ((TextView) SharedDataFragment.this.f27655j.findViewById(C8207R.id.tv_no_data_tip)).setText(data.getMsg());
                        }
                    }
                } else {
                    SharedDataFragment.this.f27660o.m107021g();
                    if (SharedDataFragment.this.f27702s == null || SharedDataFragment.this.f27702s.isEmpty()) {
                        SharedDataFragment.this.f27654i.setVisibility(0);
                    }
                    String errorMsg = data.getErrorMsg();
                    if (C26117w.m106865q(errorMsg)) {
                        errorMsg = SharedDataFragment.this.f27650e.getString(C25727R.string.exception_data_get_error);
                    }
                    C6518a.m23606k(SharedDataFragment.this.f27650e, errorMsg).m23623s();
                }
            }
            if (SharedDataFragment.this.f27653h.getVisibility() == 0) {
                SharedDataFragment.this.f27653h.setVisibility(8);
            }
            SharedDataFragment.this.f27651f.m107074y();
            if (SharedDataFragment.this.f27651f.m107122f()) {
                SharedDataFragment.this.f27651f.m107125i();
                SharedDataFragment.this.f27656k = false;
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<SharedDataList>> onCreateLoader(int id2, Bundle args) {
            return new DepDataLoader(SharedDataFragment.this.f27650e, args, SharedDataList.class);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<SharedDataList>> loader) {
        }
    }

    /* renamed from: x9 */
    public final void m32171x9(SharedData sharedData, int useClientTool) {
        Intent intent = useClientTool == 2 ? new Intent(this.f27650e, (Class<?>) WebAppCommonViewer.class) : new Intent(this.f27650e, (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(useClientTool);
        webViewerParams.setUrl(sharedData.getInterfdetailurl());
        webViewerParams.setTitle(sharedData.getTitle());
        intent.putExtra("webViewerParams", webViewerParams);
        this.f27650e.startActivity(intent);
    }

    /* renamed from: v9 */
    public static SharedDataFragment m32169v9(boolean isShowTitle) {
        SharedDataFragment sharedDataFragment = new SharedDataFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("isShowTitle", isShowTitle);
        sharedDataFragment.setArguments(bundle);
        return sharedDataFragment;
    }

    @Override // com.chaoxing.mobile.attention.p216ui.AttentionBaseFragment
    /* renamed from: j9 */
    public void mo32123j9() {
        this.f27702s = new ArrayList();
        C8497c c8497c = new C8497c(this.f27650e, this.f27702s);
        this.f27699p = c8497c;
        c8497c.m32198e(new C8492d());
        this.f27651f.setAdapter((BaseAdapter) this.f27699p);
    }

    @Override // com.chaoxing.mobile.attention.p216ui.AttentionBaseFragment
    /* renamed from: k9 */
    public void mo32124k9(View view) {
        this.f27651f.setOnItemClickListener(new C8489a());
        boolean z11 = getArguments() != null ? getArguments().getBoolean("isShowTitle") : false;
        if (z11) {
            this.f27659n.setVisibility(0);
            this.f27657l.setText(C8207R.string.focus_friendAction);
        } else {
            this.f27659n.setVisibility(8);
        }
        if (z11) {
            Button button = (Button) view.findViewById(C8207R.id.btnMyFriend);
            this.f27704u = button;
            button.setVisibility(0);
            this.f27704u.setOnClickListener(new ViewOnClickListenerC8490b());
        }
    }

    @Override // com.chaoxing.mobile.attention.p216ui.AttentionBaseFragment
    /* renamed from: l9 */
    public void mo32125l9() {
        this.f27652g.destroyLoader(f27696w);
        Bundle bundle = new Bundle();
        List<SharedData> list = this.f27702s;
        int i11 = (list == null || list.isEmpty() || this.f27656k) ? 1 : this.f27700q + 1;
        Account accountM97969F = AccountManager.m97946E().m97969F();
        bundle.putString("url", C21883s.m86964Z7(accountM97969F.getUid(), accountM97969F.getPuid(), i11, 20));
        if (i11 == 1 && !this.f27656k) {
            this.f27653h.setVisibility(0);
        }
        this.f27654i.setVisibility(8);
        this.f27655j.setVisibility(8);
        this.f27652g.initLoader(f27696w, bundle, new C8494f(this, null));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        AccountManager.m97946E().m98021l(this, this.f27705v);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        SharedData sharedData;
        if (requestCode == 52377 && resultCode == -1 && (sharedData = this.f27703t) != null) {
            m32170w9(sharedData);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        AccountManager.m97946E().m97972G0(this.f27705v);
        super.onDestroy();
    }

    /* renamed from: w9 */
    public final void m32170w9(SharedData sharedData) {
        int source = sharedData.getSource();
        if (source != 0 && source != 2) {
            if (Book.isFromShuCheng(source)) {
                Intent intent = new Intent(this.f27650e, (Class<?>) OpdsBookDetailActivity.class);
                intent.putExtra(OpdsBookDetailActivity.f98531f, sharedData.getBookuid());
                this.f27650e.startActivity(intent);
                return;
            }
            return;
        }
        AccountManager.m97946E().m98008Y0(this, new C8491c(sharedData));
    }
}
