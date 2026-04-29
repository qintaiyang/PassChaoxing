package com.chaoxing.mobile.notify.p239ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.notify.C19073m;
import com.chaoxing.mobile.notify.bean.Folders;
import com.chaoxing.mobile.notify.bean.KeywordsListInfo;
import com.chaoxing.mobile.notify.bean.NoticeFilter;
import com.chaoxing.mobile.notify.bean.NoticeFolderOperInfo;
import com.chaoxing.mobile.notify.bean.PullFilter;
import com.chaoxing.mobile.notify.p239ui.FolderKeywordsAdapter;
import com.chaoxing.mobile.notify.p239ui.ListFooterKeywords;
import com.chaoxing.mobile.notify.p239ui.MailRulesAdapter;
import com.chaoxing.mobile.notify.persistence.C19075a;
import com.chaoxing.mobile.notify.viewmodel.NoticeViewModel;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.p267ui.AllContactNewFragment2;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import hk.C33655d;
import hk.C33656e;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1119yd.C41628a;
import p790ns.C38006a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeListFolderFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: K */
    public static final String f70522K = "NoticeListFolderFragment";

    /* renamed from: L */
    public static final int f70523L = 65281;

    /* renamed from: M */
    public static final int f70524M = 65282;

    /* renamed from: C */
    public boolean f70527C;

    /* renamed from: F */
    public int f70530F;

    /* renamed from: J */
    public int f70534J;

    /* renamed from: e */
    public Activity f70535e;

    /* renamed from: f */
    public Button f70536f;

    /* renamed from: g */
    public Button f70537g;

    /* renamed from: h */
    public EditText f70538h;

    /* renamed from: i */
    public ImageView f70539i;

    /* renamed from: j */
    public View f70540j;

    /* renamed from: k */
    public Folders f70541k;

    /* renamed from: l */
    public C33655d f70542l;

    /* renamed from: m */
    public C33656e f70543m;

    /* renamed from: n */
    public C19073m f70544n;

    /* renamed from: o */
    public NoticeViewModel f70545o;

    /* renamed from: p */
    public ImageView f70546p;

    /* renamed from: q */
    public ImageView f70547q;

    /* renamed from: r */
    public SwipeRecyclerView f70548r;

    /* renamed from: s */
    public SwipeRecyclerView f70549s;

    /* renamed from: t */
    public ListFooterKeywords f70550t;

    /* renamed from: u */
    public ListFooterKeywords f70551u;

    /* renamed from: v */
    public MailRulesAdapter f70552v;

    /* renamed from: w */
    public FolderKeywordsAdapter f70553w;

    /* renamed from: x */
    public String f70554x;

    /* renamed from: y */
    public List<NoticeFilter> f70555y = new ArrayList();

    /* renamed from: z */
    public final List<NoticeFilter> f70556z = new ArrayList();

    /* renamed from: A */
    public final List<NoticeFilter> f70525A = new ArrayList();

    /* renamed from: B */
    public Handler f70526B = new Handler();

    /* renamed from: D */
    public boolean f70528D = true;

    /* renamed from: E */
    public boolean f70529E = true;

    /* renamed from: G */
    public final List<Integer> f70531G = new ArrayList();

    /* renamed from: H */
    public final List<Integer> f70532H = new ArrayList();

    /* renamed from: I */
    public boolean f70533I = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFolderFragment$a */
    public class C19273a implements ListFooterKeywords.InterfaceC19201b {
        public C19273a() {
        }

        @Override // com.chaoxing.mobile.notify.p239ui.ListFooterKeywords.InterfaceC19201b
        /* renamed from: a */
        public void mo75641a(boolean isMore) {
            NoticeListFolderFragment.this.f70528D = !r3.f70528D;
            C6335d.m22919d().m23008u().mo22935D("mKeywordFooter onFootViewClick" + NoticeListFolderFragment.this.f70528D);
            NoticeListFolderFragment.this.f70553w.m75627s(NoticeListFolderFragment.this.f70528D);
            NoticeListFolderFragment.this.f70550t.m75640h(NoticeListFolderFragment.this.f70528D);
            NoticeListFolderFragment.this.f70553w.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFolderFragment$b */
    public class C19274b implements ListFooterKeywords.InterfaceC19201b {
        public C19274b() {
        }

        @Override // com.chaoxing.mobile.notify.p239ui.ListFooterKeywords.InterfaceC19201b
        /* renamed from: a */
        public void mo75641a(boolean isMore) {
            NoticeListFolderFragment.this.f70529E = !r3.f70529E;
            C6335d.m22919d().m23008u().mo22935D("mRulesFooter onFootViewClick" + NoticeListFolderFragment.this.f70529E);
            NoticeListFolderFragment.this.f70552v.m75646r(NoticeListFolderFragment.this.f70529E);
            NoticeListFolderFragment.this.f70551u.m75640h(NoticeListFolderFragment.this.f70529E);
            NoticeListFolderFragment.this.f70552v.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFolderFragment$c */
    public class C19275c implements MailRulesAdapter.InterfaceC19202a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFolderFragment$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NoticeListFolderFragment.this.m75970X9(true);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C19275c() {
        }

        @Override // com.chaoxing.mobile.notify.p239ui.MailRulesAdapter.InterfaceC19202a
        /* renamed from: a */
        public void mo75647a(NoticeFilter info) {
            NoticeListFolderFragment.this.f70533I = true;
            NoticeListFolderFragment.this.f70555y.remove(info);
            NoticeListFolderFragment noticeListFolderFragment = NoticeListFolderFragment.this;
            if (noticeListFolderFragment.f70541k != null) {
                noticeListFolderFragment.f70531G.add(Integer.valueOf(info.getId()));
                NoticeListFolderFragment.this.f70527C = true;
                NoticeListFolderFragment.this.m75941Z9();
            }
            NoticeListFolderFragment.this.f70552v.notifyDataSetChanged();
            NoticeListFolderFragment.this.f70526B.postDelayed(new a(), 50L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFolderFragment$d */
    public class C19276d implements FolderKeywordsAdapter.InterfaceC19199b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFolderFragment$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NoticeListFolderFragment.this.m75970X9(false);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C19276d() {
        }

        @Override // com.chaoxing.mobile.notify.p239ui.FolderKeywordsAdapter.InterfaceC19199b
        /* renamed from: a */
        public void mo75631a(NoticeFilter info, int position) {
            NoticeListFolderFragment noticeListFolderFragment = NoticeListFolderFragment.this;
            if (noticeListFolderFragment.f70541k != null) {
                noticeListFolderFragment.f70527C = true;
                NoticeListFolderFragment.this.m75941Z9();
            }
            Context context = NoticeListFolderFragment.this.getContext();
            NoticeListFolderFragment noticeListFolderFragment2 = NoticeListFolderFragment.this;
            NoticeTitleKeywordsActivity.m76413j5(context, noticeListFolderFragment2, noticeListFolderFragment2.f70525A, position);
        }

        @Override // com.chaoxing.mobile.notify.p239ui.FolderKeywordsAdapter.InterfaceC19199b
        /* renamed from: b */
        public void mo75632b(NoticeFilter info, int position) {
            NoticeListFolderFragment.this.f70533I = true;
            NoticeListFolderFragment.this.f70525A.remove(info);
            NoticeListFolderFragment noticeListFolderFragment = NoticeListFolderFragment.this;
            if (noticeListFolderFragment.f70541k != null) {
                if (position == 0 && noticeListFolderFragment.f70525A.isEmpty()) {
                    NoticeListFolderFragment.this.f70532H.add(Integer.valueOf(NoticeListFolderFragment.this.f70530F));
                }
                NoticeListFolderFragment.this.f70527C = true;
                NoticeListFolderFragment.this.m75941Z9();
            }
            NoticeListFolderFragment.this.f70553w.notifyDataSetChanged();
            NoticeListFolderFragment.this.f70526B.postDelayed(new a(), 50L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFolderFragment$e */
    public class C19277e implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (s11 != null) {
                String string = s11.toString();
                if (string.length() > 16) {
                    NoticeListFolderFragment.this.f70538h.setText(string.substring(0, 16));
                    NoticeListFolderFragment.this.f70538h.setSelection(16);
                    C6518a.m23606k(NoticeListFolderFragment.this.f70535e, "最多16个字哦").m23623s();
                }
            }
            if (NoticeListFolderFragment.this.f70538h.getText().length() > 0) {
                NoticeListFolderFragment.this.f70539i.setVisibility(0);
            } else {
                NoticeListFolderFragment.this.f70539i.setVisibility(8);
            }
            NoticeListFolderFragment.this.m75941Z9();
        }

        public C19277e() {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFolderFragment$f */
    public class C19278f implements Observer<C32518b<TData<PullFilter>>> {
        public C19278f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<PullFilter>> response) {
            TData<PullFilter> tData;
            PullFilter data;
            if (response.m132376g() && (tData = response.f125855c) != null && tData.getResult() == 1 && (data = tData.getData()) != null) {
                if (NoticeListFolderFragment.this.f70554x == null) {
                    NoticeListFolderFragment.this.f70555y.clear();
                    NoticeListFolderFragment.this.f70525A.clear();
                }
                NoticeListFolderFragment.this.f70554x = data.getLastValue() + "";
                List<NoticeFilter> list = data.getList();
                if (!C33960f.m137131g(list)) {
                    NoticeListFolderFragment.this.m75961O9(list);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFolderFragment$g */
    public class C19279g implements Observer<C32518b<TData<Folders>>> {

        /* renamed from: a */
        public final /* synthetic */ String f70563a;

        public C19279g(final String val$folderName) {
            this.f70563a = val$folderName;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<Folders>> response) {
            if (C26119y.m106919e0(NoticeListFolderFragment.this.f70535e)) {
                return;
            }
            if (response.m132375f()) {
                NoticeListFolderFragment.this.f70540j.setVisibility(0);
                return;
            }
            if (response.m132373d()) {
                C6518a.m23606k(NoticeListFolderFragment.this.f70535e, C41628a.m168537a(response.f125856d)).m23623s();
                return;
            }
            if (response.m132376g()) {
                NoticeListFolderFragment.this.f70540j.setVisibility(8);
                TData<Folders> tData = response.f125855c;
                if (tData == null) {
                    return;
                }
                if (tData.getResult() == 1) {
                    NoticeListFolderFragment.this.m75971Y9(this.f70563a, false);
                } else {
                    C6518a.m23606k(NoticeListFolderFragment.this.f70535e, tData.getErrorMsg()).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFolderFragment$h */
    public class C19280h implements Observer<C32518b<TData<Folders>>> {
        public C19280h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<Folders>> response) {
            if (C26119y.m106919e0(NoticeListFolderFragment.this.f70535e)) {
                return;
            }
            if (response.m132375f()) {
                NoticeListFolderFragment.this.f70540j.setVisibility(0);
                return;
            }
            if (response.m132376g()) {
                NoticeListFolderFragment.this.f70540j.setVisibility(8);
                TData<Folders> tData = response.f125855c;
                if (tData == null) {
                    return;
                }
                if (tData.getResult() != 1) {
                    C6518a.m23606k(NoticeListFolderFragment.this.f70535e, tData.getErrorMsg()).m23623s();
                    return;
                }
                Folders data = tData.getData();
                if (data != null) {
                    if (TextUtils.isEmpty(data.getNoticeFilters())) {
                        NoticeListFolderFragment noticeListFolderFragment = NoticeListFolderFragment.this;
                        data.setNoticeFilters(noticeListFolderFragment.m75963Q9(noticeListFolderFragment.f70555y, NoticeListFolderFragment.this.f70525A));
                    }
                    NoticeListFolderFragment.this.f70542l.m136038q(data);
                    C6518a.m23606k(NoticeListFolderFragment.this.f70535e, tData.getMsg()).m23623s();
                }
                Intent intent = new Intent();
                intent.putExtra("folders", data);
                NoticeListFolderFragment.this.f70535e.setResult(-1, intent);
                NoticeListFolderFragment.this.f70535e.finish();
            }
        }
    }

    /* renamed from: X9 */
    public final void m75970X9(boolean isRules) {
        if (isRules) {
            if (this.f70555y.size() <= 3) {
                this.f70551u.m75635c();
                return;
            }
            this.f70552v.m75646r(this.f70529E);
            this.f70551u.m75639g();
            this.f70551u.m75640h(this.f70529E);
            return;
        }
        if (this.f70525A.size() <= 3) {
            this.f70550t.m75635c();
            return;
        }
        this.f70553w.m75627s(this.f70528D);
        this.f70550t.m75639g();
        this.f70550t.m75640h(this.f70528D);
    }

    /* renamed from: M9 */
    private void m75940M9() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putString("from", "addGroupMember");
        bundle.putBoolean("onlyChoicePerson", true);
        bundle.putInt("fromNotice", 1);
        bundle.putInt("functionalDept", 1);
        bundle.putInt("fromType", 0);
        C38006a.m156581c(m75967U9());
        C8107h.m31050e(this, AllContactNewFragment2.class, bundle, 65281);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z9 */
    public void m75941Z9() {
        if (this.f70538h.getText().length() <= 0) {
            this.f70537g.setTextColor(Color.parseColor(WheelView.f45511y));
            this.f70537g.setClickable(false);
            return;
        }
        Folders folders = this.f70541k;
        if (folders == null || !TextUtils.equals(folders.getFolderName(), this.f70538h.getText()) || this.f70527C) {
            this.f70537g.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f70537g.setClickable(true);
        } else {
            this.f70537g.setTextColor(Color.parseColor(WheelView.f45511y));
            this.f70537g.setClickable(false);
        }
    }

    /* renamed from: aa */
    private void m75942aa() {
        CustomerDialog customerDialogM24869N = new CustomerDialog(this.f70535e).m24858C(this.f70535e.getString(C8207R.string.notice_save_modification)).m24864I(this.f70535e.getString(C8207R.string.comment_cancle), new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.notify.ui.s
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                NoticeListFolderFragment.m75943j9(this.f72063a, dialogInterface, i11);
            }
        }).m24869N(this.f70535e.getString(C8207R.string.common_save_en_done), new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.notify.ui.t
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                NoticeListFolderFragment.m75944k9(this.f72065a, dialogInterface, i11);
            }
        });
        if (customerDialogM24869N == null || customerDialogM24869N.isShowing()) {
            return;
        }
        customerDialogM24869N.show();
    }

    private void initView(final View view) {
        TextView textView = (TextView) view.findViewById(C8207R.id.tvTitle);
        EditText editText = (EditText) view.findViewById(C8207R.id.editName);
        this.f70538h = editText;
        editText.requestFocus();
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.iv_delete);
        this.f70539i = imageView;
        imageView.setOnClickListener(this);
        Folders folders = this.f70541k;
        if (folders == null || TextUtils.isEmpty(folders.getFolderName())) {
            textView.setText(getString(C8207R.string.menu_group_list_new_folder));
        } else {
            textView.setText(getString(C8207R.string.note_Rename));
            this.f70538h.setText(this.f70541k.getFolderName());
            this.f70538h.setSelection(this.f70541k.getFolderName().length());
            this.f70539i.setVisibility(0);
        }
        Button button = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f70536f = button;
        button.setOnClickListener(this);
        Button button2 = (Button) view.findViewById(C8207R.id.btnRight);
        this.f70537g = button2;
        button2.setOnClickListener(this);
        View viewFindViewById = view.findViewById(C8207R.id.pbWait);
        this.f70540j = viewFindViewById;
        viewFindViewById.setVisibility(8);
        ((TextView) view.findViewById(C8207R.id.tvLoading)).setText("正在保存..");
        ImageView imageView2 = (ImageView) view.findViewById(C8207R.id.ivAdd);
        this.f70546p = imageView2;
        imageView2.setOnClickListener(this);
        ImageView imageView3 = (ImageView) view.findViewById(C8207R.id.ivTitleAdd);
        this.f70547q = imageView3;
        imageView3.setOnClickListener(this);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_rules);
        this.f70548r = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this.f70535e));
        this.f70548r.setSwipeItemMenuEnabled(false);
        SwipeRecyclerView swipeRecyclerView2 = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_keywords);
        this.f70549s = swipeRecyclerView2;
        swipeRecyclerView2.setLayoutManager(new LinearLayoutManager(this.f70535e));
        this.f70549s.setSwipeItemMenuEnabled(false);
        this.f70550t = new ListFooterKeywords(this.f70535e);
        this.f70551u = new ListFooterKeywords(this.f70535e);
        this.f70550t.setOnFootViewClickListener(new C19273a());
        this.f70551u.setOnFootViewClickListener(new C19274b());
        this.f70550t.m75635c();
        this.f70551u.m75635c();
        this.f70548r.m131409b(this.f70551u);
        this.f70549s.m131409b(this.f70550t);
        MailRulesAdapter mailRulesAdapter = new MailRulesAdapter(this.f70535e, this.f70555y);
        this.f70552v = mailRulesAdapter;
        mailRulesAdapter.m75644p(new C19275c());
        this.f70548r.setAdapter(this.f70552v);
        FolderKeywordsAdapter folderKeywordsAdapter = new FolderKeywordsAdapter(this.f70535e, this.f70525A);
        this.f70553w = folderKeywordsAdapter;
        folderKeywordsAdapter.m75625q(new C19276d());
        this.f70549s.setAdapter(this.f70553w);
        if (this.f70541k != null) {
            m75968V9();
        }
        this.f70538h.addTextChangedListener(new C19277e());
        m75941Z9();
    }

    /* renamed from: N9 */
    public final boolean m75960N9(String id2, int type) {
        for (NoticeFilter noticeFilter : this.f70555y) {
            if (TextUtils.equals(noticeFilter.getDataId(), id2) && noticeFilter.getType() == type) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: O9 */
    public final void m75961O9(List<NoticeFilter> list) {
        ArrayList arrayList = new ArrayList();
        for (NoticeFilter noticeFilter : list) {
            if (noticeFilter.getType() == 0) {
                this.f70530F = noticeFilter.getId();
                String extendParams = noticeFilter.getExtendParams();
                ArrayList arrayList2 = new ArrayList();
                try {
                    JSONArray jSONArray = new JSONObject(extendParams).getJSONArray("keyword");
                    if (jSONArray != null) {
                        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                            if (jSONObjectOptJSONObject != null) {
                                NoticeFilter noticeFilter2 = new NoticeFilter();
                                String strOptString = jSONObjectOptJSONObject.optString("keyword");
                                int iOptInt = jSONObjectOptJSONObject.optInt("logic");
                                int iOptInt2 = jSONObjectOptJSONObject.optInt("type");
                                noticeFilter2.setKeyword(strOptString);
                                noticeFilter2.setLogic(iOptInt);
                                noticeFilter2.setKeywordType(iOptInt2);
                                arrayList2.add(noticeFilter2);
                            }
                        }
                    }
                    this.f70525A.clear();
                    this.f70525A.addAll(arrayList2);
                    m75970X9(false);
                    this.f70553w.notifyDataSetChanged();
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            } else {
                arrayList.add(noticeFilter);
                this.f70555y.clear();
                this.f70555y.addAll(arrayList);
                m75970X9(true);
                this.f70552v.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: P9 */
    public final void m75962P9(String folder_name) {
        if (!C33960f.m137136l(this.f70535e)) {
            C6518a.m23605j(this.f70535e, C25727R.string.message_no_network).m23623s();
        } else if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
        } else {
            this.f70545o.m77468c(folder_name, m75966T9(this.f70555y), m75965S9(this.f70525A)).observe(this, new C19280h());
        }
    }

    /* renamed from: Q9 */
    public final String m75963Q9(List<NoticeFilter> rulesList, List<NoticeFilter> keywordRulesList) {
        JSONArray jSONArray = new JSONArray();
        if (!C33960f.m137131g(rulesList)) {
            try {
                for (NoticeFilter noticeFilter : rulesList) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("name", noticeFilter.getName());
                    jSONArray.put(jSONObject);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        if (!C33960f.m137131g(keywordRulesList)) {
            try {
                for (NoticeFilter noticeFilter2 : keywordRulesList) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("keyword", noticeFilter2.getKeyword());
                    jSONArray.put(jSONObject2);
                }
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
        }
        return jSONArray.toString();
    }

    /* renamed from: R9 */
    public final String m75964R9(List<Integer> list) {
        JSONArray jSONArray = new JSONArray();
        if (C33960f.m137131g(list)) {
            return "";
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().intValue());
        }
        return jSONArray.toString();
    }

    /* renamed from: S9 */
    public final String m75965S9(List<NoticeFilter> list) {
        JSONArray jSONArray = new JSONArray();
        if (C33960f.m137131g(list)) {
            return "";
        }
        try {
            for (NoticeFilter noticeFilter : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("keyword", noticeFilter.getKeyword());
                jSONObject.put("logic", noticeFilter.getLogic());
                jSONObject.put("type", noticeFilter.getKeywordType());
                jSONArray.put(jSONObject);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONArray.toString();
    }

    /* renamed from: T9 */
    public final String m75966T9(List<NoticeFilter> list) {
        JSONArray jSONArray = new JSONArray();
        if (C33960f.m137131g(list)) {
            return null;
        }
        try {
            for (NoticeFilter noticeFilter : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", noticeFilter.getType());
                jSONObject.put("dataId", noticeFilter.getDataId());
                jSONObject.put("name", noticeFilter.getName());
                if (noticeFilter.isFuncDept()) {
                    jSONObject.put("funDept", 1);
                }
                jSONArray.put(jSONObject);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONArray.toString();
    }

    /* renamed from: U9 */
    public final ArrayList<ContactPersonInfo> m75967U9() {
        ArrayList<ContactPersonInfo> arrayList = new ArrayList<>();
        List<NoticeFilter> list = this.f70555y;
        if (list != null) {
            for (NoticeFilter noticeFilter : list) {
                if (noticeFilter != null && noticeFilter.getType() == 1) {
                    ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                    contactPersonInfo.setPuid(noticeFilter.getDataId());
                    contactPersonInfo.setName(noticeFilter.getName());
                    contactPersonInfo.setPic(noticeFilter.getPic());
                    arrayList.add(contactPersonInfo);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: V9 */
    public final void m75968V9() {
        this.f70545o.m77476k(this.f70541k.getId() + "", this.f70554x).observe(getViewLifecycleOwner(), new C19278f());
    }

    /* renamed from: Y9 */
    public final void m75971Y9(String folderName, boolean needSync) {
        NoticeFolderOperInfo noticeFolderOperInfoM75102s;
        this.f70541k.setFolderName(folderName);
        this.f70541k.setNoticeFilters(m75963Q9(this.f70555y, this.f70525A));
        this.f70542l.m136038q(this.f70541k);
        if (needSync && (noticeFolderOperInfoM75102s = this.f70544n.m75102s(this.f70541k, 1)) != null) {
            this.f70543m.m136050n(noticeFolderOperInfoM75102s);
        }
        Intent intent = new Intent();
        intent.putExtra("folders", this.f70541k);
        this.f70535e.setResult(-1, intent);
        this.f70535e.finish();
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m75943j9(NoticeListFolderFragment noticeListFolderFragment, DialogInterface dialogInterface, int i11) {
        noticeListFolderFragment.getClass();
        dialogInterface.dismiss();
        noticeListFolderFragment.f70535e.setResult(0);
        noticeListFolderFragment.f70535e.finish();
    }

    /* renamed from: k9 */
    public static /* synthetic */ void m75944k9(NoticeListFolderFragment noticeListFolderFragment, DialogInterface dialogInterface, int i11) {
        noticeListFolderFragment.getClass();
        dialogInterface.dismiss();
        Folders folders = noticeListFolderFragment.f70541k;
        if (folders != null) {
            noticeListFolderFragment.m75969W9(folders, noticeListFolderFragment.f70538h.getText().toString());
        } else {
            noticeListFolderFragment.m75962P9(noticeListFolderFragment.f70538h.getText().toString());
        }
    }

    /* renamed from: W9 */
    public final void m75969W9(Folders noticeFolder, String folderName) {
        String str;
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        if (!C33960f.m137136l(this.f70535e)) {
            Activity activity = this.f70535e;
            C6518a.m23606k(activity, activity.getString(C8207R.string.notice_network_connection_failed)).m23618n(17, 0, 0).m23623s();
            return;
        }
        C19075a c19075aM75128q = C19075a.m75128q();
        String uuid = noticeFolder.getUuid();
        if (TextUtils.equals(noticeFolder.getFolderName(), folderName)) {
            str = null;
        } else {
            str = folderName;
        }
        c19075aM75128q.m75149U(this, uuid, str, m75966T9(this.f70556z), m75965S9(this.f70525A), m75964R9(this.f70531G), m75964R9(this.f70532H), new C19279g(folderName));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList<ContactPersonInfo> arrayListM156580b;
        ArrayList parcelableArrayListExtra;
        boolean z11;
        if (requestCode == 65281 && resultCode == -1) {
            if (data != null) {
                arrayListM156580b = data.getParcelableArrayListExtra("selectedItems");
                parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedDeptItems");
            } else {
                arrayListM156580b = null;
                parcelableArrayListExtra = null;
            }
            if (C33960f.m137131g(arrayListM156580b)) {
                arrayListM156580b = C38006a.m156580b(true);
            }
            ArrayList arrayList = new ArrayList();
            if (!C33960f.m137131g(arrayListM156580b)) {
                Iterator<ContactPersonInfo> it = arrayListM156580b.iterator();
                while (it.hasNext()) {
                    ContactPersonInfo next = it.next();
                    if (!m75960N9(next.getPuid(), 1)) {
                        NoticeFilter noticeFilter = new NoticeFilter();
                        noticeFilter.setType(1);
                        noticeFilter.setDataId(next.getPuid());
                        noticeFilter.setName(next.getShowName());
                        noticeFilter.setPic(next.getPic());
                        arrayList.add(noticeFilter);
                    }
                }
            }
            if (!C33960f.m137131g(parcelableArrayListExtra)) {
                Iterator it2 = parcelableArrayListExtra.iterator();
                while (it2.hasNext()) {
                    ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) it2.next();
                    if (!m75960N9(contactsDepartmentInfo.getId(), 3)) {
                        NoticeFilter noticeFilter2 = new NoticeFilter();
                        noticeFilter2.setType(3);
                        noticeFilter2.setDataId(contactsDepartmentInfo.getId());
                        noticeFilter2.setName(contactsDepartmentInfo.getName());
                        if (contactsDepartmentInfo.getOpen() == 2) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        noticeFilter2.setFuncDept(z11);
                        arrayList.add(noticeFilter2);
                    }
                }
            }
            if (!C33960f.m137131g(arrayList)) {
                this.f70534J++;
                this.f70533I = true;
                C6335d.m22919d().m23008u().mo22909i(f70522K, " REQUEST_CODE_SELF_CONTACT " + this.f70534J + "  list.size()= " + arrayList.size() + " listFilter.size()= " + this.f70555y.size());
                if (arrayList.size() + this.f70555y.size() > 10 && (this.f70534J > 1 || this.f70541k != null)) {
                    Activity activity = this.f70535e;
                    C6518a.m23606k(activity, activity.getString(C8207R.string.notice_from_limit)).m23618n(17, 0, 0).m23623s();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.addAll(0, arrayList.subList(0, 10 - this.f70555y.size()));
                    arrayList.clear();
                    arrayList.addAll(0, arrayList2);
                }
                if (this.f70541k != null) {
                    this.f70556z.clear();
                    this.f70556z.addAll(arrayList);
                    this.f70527C = true;
                    m75941Z9();
                }
                this.f70555y.addAll(0, arrayList);
                if (this.f70555y.size() > 10) {
                    ArrayList arrayList3 = new ArrayList();
                    if (this.f70534J == 1 && this.f70541k == null) {
                        arrayList3.addAll(0, this.f70555y.subList(0, 10));
                    } else {
                        arrayList3.addAll(0, arrayList);
                    }
                    this.f70555y.clear();
                    this.f70555y.addAll(0, arrayList3);
                    Activity activity2 = this.f70535e;
                    C6518a.m23606k(activity2, activity2.getString(C8207R.string.notice_from_limit)).m23618n(17, 0, 0).m23623s();
                }
                m75970X9(true);
                this.f70552v.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (requestCode == 65282 && resultCode == -1 && data != null) {
            List<NoticeFilter> list = ((KeywordsListInfo) data.getParcelableExtra("data")).getList();
            if (!C33960f.m137131g(list)) {
                this.f70533I = true;
                if (this.f70541k != null) {
                    this.f70527C = true;
                    m75941Z9();
                }
                this.f70525A.clear();
                this.f70525A.addAll(list);
                m75970X9(false);
                this.f70553w.notifyDataSetChanged();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f70535e = activity;
        this.f70542l = C33655d.m136028m(activity);
        this.f70543m = C33656e.m136045l(this.f70535e);
        this.f70544n = C19073m.m75081t(this.f70535e);
        this.f70545o = (NoticeViewModel) new ViewModelProvider(this).get(NoticeViewModel.class);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (CommonUtils.isFastClick(300L)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (v11.equals(this.f70536f)) {
            if (this.f70533I) {
                this.f70533I = false;
                m75942aa();
            } else {
                this.f70535e.setResult(0);
                this.f70535e.finish();
            }
        } else if (v11.equals(this.f70537g)) {
            Folders folders = this.f70541k;
            if (folders != null) {
                m75969W9(folders, this.f70538h.getText().toString());
            } else {
                m75962P9(this.f70538h.getText().toString());
            }
        } else if (v11.equals(this.f70539i)) {
            this.f70538h.setText("");
            this.f70538h.setSelection(0);
        } else if (v11.equals(this.f70546p)) {
            List<NoticeFilter> list = this.f70555y;
            if (list != null && list.size() >= 10) {
                Activity activity = this.f70535e;
                C6518a.m23606k(activity, activity.getString(C8207R.string.notice_from_limit)).m23618n(17, 0, 0).m23623s();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            m75940M9();
        } else if (v11.equals(this.f70547q)) {
            List<NoticeFilter> list2 = this.f70525A;
            if (list2 != null && list2.size() >= 10) {
                Activity activity2 = this.f70535e;
                C6518a.m23606k(activity2, activity2.getString(C8207R.string.notice_keyword_limit)).m23618n(17, 0, 0).m23623s();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            NoticeTitleKeywordsActivity.m76413j5(getContext(), this, this.f70525A, this.f70553w.getItemCount() - 1);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_noticefolder_edit, container, false);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f70541k = (Folders) arguments.getParcelable("noticeFolder");
        }
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
