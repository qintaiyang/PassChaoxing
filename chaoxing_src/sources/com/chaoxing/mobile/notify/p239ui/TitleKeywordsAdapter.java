package com.chaoxing.mobile.notify.p239ui;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.notify.bean.NoticeFilter;
import com.chaoxing.mobile.notify.p239ui.TitleKeywordsAdapter;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.C26167c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p584ft.C33147g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TitleKeywordsAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public final Context f71844a;

    /* renamed from: b */
    public final List<NoticeFilter> f71845b;

    /* renamed from: c */
    public InterfaceC19587b f71846c;

    /* renamed from: d */
    public View f71847d;

    /* renamed from: e */
    public View f71848e;

    /* renamed from: f */
    public final int f71849f = 0;

    /* renamed from: g */
    public final int f71850g = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.TitleKeywordsAdapter$a */
    public class C19586a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public Context f71851a;

        /* renamed from: b */
        public EditText f71852b;

        /* renamed from: c */
        public ImageView f71853c;

        /* renamed from: d */
        public TextView f71854d;

        /* renamed from: e */
        public ImageView f71855e;

        /* renamed from: f */
        public LinearLayout f71856f;

        /* renamed from: g */
        public LinearLayout f71857g;

        /* renamed from: h */
        public TextView f71858h;

        /* renamed from: i */
        public ImageView f71859i;

        /* renamed from: j */
        public EditText f71860j;

        /* renamed from: k */
        public ImageView f71861k;

        /* renamed from: l */
        public LinearLayout f71862l;

        /* renamed from: m */
        public TextView f71863m;

        /* renamed from: n */
        public ImageView f71864n;

        /* renamed from: o */
        public boolean f71865o;

        /* renamed from: p */
        public boolean f71866p;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.TitleKeywordsAdapter$a$a */
        public class a implements View.OnFocusChangeListener {
            public a() {
            }

            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean hasFocus) {
                if (C19586a.this.f71852b.getText().length() <= 0 || !hasFocus) {
                    C19586a.this.f71853c.setVisibility(8);
                } else {
                    C19586a.this.f71853c.setVisibility(0);
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.TitleKeywordsAdapter$a$b */
        public class b implements TextWatcher {

            /* renamed from: a */
            public final /* synthetic */ NoticeFilter f71869a;

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (editable != null) {
                    String string = editable.toString();
                    if (string.length() > 10) {
                        String strSubstring = string.substring(0, 10);
                        C19586a.this.f71852b.setText(string.substring(0, 10));
                        C19586a.this.f71852b.setSelection(10);
                        if (C33147g.m134601b(1000L)) {
                            return;
                        }
                        C6518a.m23606k(C19586a.this.f71851a, C19586a.this.f71851a.getString(C8207R.string.notice_current_keyword_limit)).m23618n(17, 0, 0).m23623s();
                        string = strSubstring;
                    }
                    this.f71869a.setKeyword(string);
                    if (TitleKeywordsAdapter.this.f71846c != null) {
                        TitleKeywordsAdapter.this.f71846c.mo76420a();
                    }
                }
                if (C19586a.this.f71852b.getText().length() <= 0 || !C19586a.this.f71852b.hasFocus()) {
                    C19586a.this.f71853c.setVisibility(8);
                } else {
                    C19586a.this.f71853c.setVisibility(0);
                }
            }

            public b(final NoticeFilter val$info) {
                this.f71869a = val$info;
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i22) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i11, int i12, int i22) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.TitleKeywordsAdapter$a$c */
        public class c implements View.OnClickListener {
            public c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                C19586a.this.f71852b.setText("");
                C19586a.this.f71852b.setSelection(0);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.TitleKeywordsAdapter$a$d */
        public class d implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ NoticeFilter f71872a;

            /* renamed from: b */
            public final /* synthetic */ int f71873b;

            public d(final NoticeFilter val$info, final int val$position) {
                this.f71872a = val$info;
                this.f71873b = val$position;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                C8162a.m31301a(C19586a.this.f71857g);
                C19586a c19586a = C19586a.this;
                c19586a.m77389C(c19586a.f71855e, this.f71872a, this.f71873b);
                C19586a.this.f71855e.setSelected(C19586a.this.f71866p);
                C19586a.this.f71866p = !r4.f71866p;
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.TitleKeywordsAdapter$a$e */
        public class e implements View.OnFocusChangeListener {
            public e() {
            }

            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean hasFocus) {
                if (C19586a.this.f71860j.getText().length() <= 0 || !hasFocus) {
                    C19586a.this.f71861k.setVisibility(8);
                } else {
                    C19586a.this.f71861k.setVisibility(0);
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.TitleKeywordsAdapter$a$f */
        public class f implements TextWatcher {

            /* renamed from: a */
            public final /* synthetic */ NoticeFilter f71876a;

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (editable != null) {
                    String string = editable.toString();
                    if (string.length() > 10) {
                        String strSubstring = string.substring(0, 10);
                        C19586a.this.f71860j.setText(string.substring(0, 10));
                        C19586a.this.f71860j.setSelection(10);
                        if (C33147g.m134601b(1000L)) {
                            return;
                        }
                        C6518a.m23606k(C19586a.this.f71851a, C19586a.this.f71851a.getString(C8207R.string.notice_current_keyword_limit)).m23618n(17, 0, 0).m23623s();
                        string = strSubstring;
                    }
                    this.f71876a.setKeyword(string);
                    if (TitleKeywordsAdapter.this.f71846c != null) {
                        TitleKeywordsAdapter.this.f71846c.mo76420a();
                    }
                }
                if (C19586a.this.f71860j.getText().length() <= 0 || !C19586a.this.f71860j.hasFocus()) {
                    C19586a.this.f71861k.setVisibility(8);
                } else {
                    C19586a.this.f71861k.setVisibility(0);
                }
            }

            public f(final NoticeFilter val$info) {
                this.f71876a = val$info;
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i22) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i11, int i12, int i22) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.TitleKeywordsAdapter$a$g */
        public class g implements C26167c.d {
            public g() {
            }

            @Override // com.fanzhou.widget.C26167c.d
            public void onDismiss() {
                C19586a.this.f71865o = true;
                C19586a.this.f71859i.setSelected(false);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.TitleKeywordsAdapter$a$h */
        public class h implements C26167c.d {

            /* renamed from: a */
            public final /* synthetic */ int f71879a;

            public h(final int val$position) {
                this.f71879a = val$position;
            }

            @Override // com.fanzhou.widget.C26167c.d
            public void onDismiss() {
                C19586a.this.f71866p = true;
                if (this.f71879a == 0) {
                    C19586a.this.f71855e.setSelected(false);
                } else {
                    C19586a.this.f71864n.setSelected(false);
                }
            }
        }

        public C19586a(Context context, View itemView) {
            super(itemView);
            this.f71865o = true;
            this.f71866p = true;
            this.f71851a = context;
            if (itemView == TitleKeywordsAdapter.this.f71847d) {
                this.f71857g = (LinearLayout) itemView.findViewById(C8207R.id.ll_contain_first);
                EditText editText = (EditText) itemView.findViewById(C8207R.id.etTitleKey);
                this.f71852b = editText;
                editText.requestFocus();
                this.f71853c = (ImageView) itemView.findViewById(C8207R.id.ivDeleteFirst);
                this.f71854d = (TextView) itemView.findViewById(C8207R.id.with_or_without);
                this.f71855e = (ImageView) itemView.findViewById(C8207R.id.ivExport);
                return;
            }
            this.f71856f = (LinearLayout) itemView.findViewById(C8207R.id.ll_condition);
            this.f71858h = (TextView) itemView.findViewById(C8207R.id.tv_condition);
            this.f71859i = (ImageView) itemView.findViewById(C8207R.id.iv_condition);
            EditText editText2 = (EditText) itemView.findViewById(C8207R.id.et_keywords);
            this.f71860j = editText2;
            editText2.requestFocus();
            this.f71861k = (ImageView) itemView.findViewById(C8207R.id.ivDelete);
            this.f71862l = (LinearLayout) itemView.findViewById(C8207R.id.ll_contain);
            this.f71863m = (TextView) itemView.findViewById(C8207R.id.tv_contain);
            this.f71864n = (ImageView) itemView.findViewById(C8207R.id.iv_contain);
        }

        /* renamed from: B */
        public final void m77388B(View view, final NoticeFilter info, int position) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f71851a.getString(C8207R.string.notice_and));
            arrayList.add(this.f71851a.getString(C8207R.string.notice_or));
            final C26167c c26167c = new C26167c();
            Context context = this.f71851a;
            c26167c.m107250d(context, arrayList, (int) C6514d.m23592a(context, 68.0f));
            c26167c.m107254h(this.f71851a, C8207R.drawable.bg_popup_mid_notice1);
            c26167c.m107259m(view, 8388693, (int) C6514d.m23592a(this.f71851a, 15.0f), (int) C6514d.m23592a(this.f71851a, 1.0f));
            c26167c.m107256j(new C26167c.e() { // from class: com.chaoxing.mobile.notify.ui.n1
                @Override // com.fanzhou.widget.C26167c.e
                public final void onClickItem(String str) {
                    TitleKeywordsAdapter.C19586a.m77373l(this.f71994a, c26167c, info, str);
                }
            });
            c26167c.m107255i(new g());
        }

        /* renamed from: C */
        public final void m77389C(View view, final NoticeFilter info, final int position) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f71851a.getString(C8207R.string.notice_include));
            arrayList.add(this.f71851a.getString(C8207R.string.notice_exclude));
            final C26167c c26167c = new C26167c();
            c26167c.m107249c(this.f71851a, arrayList);
            c26167c.m107259m(view, 8388693, (int) C6514d.m23592a(this.f71851a, 15.0f), (int) C6514d.m23592a(this.f71851a, 1.0f));
            c26167c.m107256j(new C26167c.e() { // from class: com.chaoxing.mobile.notify.ui.o1
                @Override // com.fanzhou.widget.C26167c.e
                public final void onClickItem(String str) {
                    TitleKeywordsAdapter.C19586a.m77374m(this.f72000a, c26167c, position, info, str);
                }
            });
            c26167c.m107255i(new h(position));
        }

        /* renamed from: D */
        public void m77390D(final NoticeFilter info, final int position) {
            Context context;
            int i11;
            Context context2;
            int i12;
            Context context3;
            int i13;
            if (position == 0) {
                this.f71852b.setText(info.getKeyword());
                if (!C26117w.m106867s(info.getKeyword())) {
                    this.f71852b.setSelection(info.getKeyword().length());
                }
                TextView textView = this.f71854d;
                if (info.getKeywordType() == 0) {
                    context3 = TitleKeywordsAdapter.this.f71844a;
                    i13 = C8207R.string.notice_include;
                } else {
                    context3 = TitleKeywordsAdapter.this.f71844a;
                    i13 = C8207R.string.notice_exclude;
                }
                textView.setText(context3.getString(i13));
                this.f71852b.setOnFocusChangeListener(new a());
                this.f71852b.addTextChangedListener(new b(info));
                this.f71853c.setOnClickListener(new c());
                this.f71857g.setOnClickListener(new d(info, position));
                return;
            }
            TextView textView2 = this.f71858h;
            if (info.getLogic() == 0) {
                context = this.f71851a;
                i11 = C8207R.string.notice_and;
            } else {
                context = this.f71851a;
                i11 = C8207R.string.notice_or;
            }
            textView2.setText(context.getString(i11));
            this.f71860j.setText(info.getKeyword());
            if (!C26117w.m106867s(info.getKeyword())) {
                this.f71860j.setSelection(info.getKeyword().length());
            }
            TextView textView3 = this.f71863m;
            if (info.getKeywordType() == 0) {
                context2 = TitleKeywordsAdapter.this.f71844a;
                i12 = C8207R.string.notice_include;
            } else {
                context2 = TitleKeywordsAdapter.this.f71844a;
                i12 = C8207R.string.notice_exclude;
            }
            textView3.setText(context2.getString(i12));
            this.f71856f.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.notify.ui.k1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TitleKeywordsAdapter.C19586a.m77372k(this.f71941a, info, position, view);
                }
            });
            this.f71860j.setOnFocusChangeListener(new e());
            this.f71860j.addTextChangedListener(new f(info));
            this.f71861k.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.notify.ui.l1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TitleKeywordsAdapter.C19586a.m77375n(this.f71975a, view);
                }
            });
            this.f71862l.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.notify.ui.m1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TitleKeywordsAdapter.C19586a.m77371j(this.f71988a, info, position, view);
                }
            });
        }

        /* renamed from: j */
        public static /* synthetic */ void m77371j(C19586a c19586a, NoticeFilter noticeFilter, int i11, View view) {
            c19586a.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            C8162a.m31301a(c19586a.f71862l);
            c19586a.m77389C(c19586a.f71864n, noticeFilter, i11);
            c19586a.f71864n.setSelected(c19586a.f71866p);
            c19586a.f71866p = !c19586a.f71866p;
            NBSActionInstrumentation.onClickEventExit();
        }

        /* renamed from: k */
        public static /* synthetic */ void m77372k(C19586a c19586a, NoticeFilter noticeFilter, int i11, View view) {
            c19586a.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            C8162a.m31301a(c19586a.f71856f);
            c19586a.m77388B(c19586a.f71859i, noticeFilter, i11);
            c19586a.f71859i.setSelected(c19586a.f71865o);
            c19586a.f71865o = !c19586a.f71865o;
            NBSActionInstrumentation.onClickEventExit();
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
        /* renamed from: l */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static /* synthetic */ void m77373l(C19586a c19586a, C26167c c26167c, NoticeFilter noticeFilter, String str) {
            int i11;
            c19586a.getClass();
            if (!CommonUtils.isFastClick()) {
                c26167c.m107252f();
                if (C26117w.m106852d(str, c19586a.f71851a.getString(C8207R.string.notice_and))) {
                    c19586a.f71858h.setText(c19586a.f71851a.getString(C8207R.string.notice_and));
                } else {
                    if (C26117w.m106852d(str, c19586a.f71851a.getString(C8207R.string.notice_or))) {
                        c19586a.f71858h.setText(c19586a.f71851a.getString(C8207R.string.notice_or));
                        i11 = 1;
                    }
                    noticeFilter.setLogic(i11);
                    if (TitleKeywordsAdapter.this.f71846c == null) {
                        TitleKeywordsAdapter.this.f71846c.mo76420a();
                        return;
                    }
                    return;
                }
                i11 = 0;
                noticeFilter.setLogic(i11);
                if (TitleKeywordsAdapter.this.f71846c == null) {
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0073  */
        /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
        /* renamed from: m */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static /* synthetic */ void m77374m(C19586a c19586a, C26167c c26167c, int i11, NoticeFilter noticeFilter, String str) {
            int i12;
            c19586a.getClass();
            if (!CommonUtils.isFastClick()) {
                c26167c.m107252f();
                if (C26117w.m106852d(str, c19586a.f71851a.getString(C8207R.string.notice_include))) {
                    if (i11 == 0) {
                        c19586a.f71854d.setText(c19586a.f71851a.getString(C8207R.string.notice_include));
                    } else {
                        c19586a.f71863m.setText(c19586a.f71851a.getString(C8207R.string.notice_include));
                    }
                } else {
                    if (C26117w.m106852d(str, c19586a.f71851a.getString(C8207R.string.notice_exclude))) {
                        if (i11 == 0) {
                            c19586a.f71854d.setText(c19586a.f71851a.getString(C8207R.string.notice_exclude));
                        } else {
                            c19586a.f71863m.setText(c19586a.f71851a.getString(C8207R.string.notice_exclude));
                        }
                        i12 = 1;
                    }
                    noticeFilter.setKeywordType(i12);
                    if (TitleKeywordsAdapter.this.f71846c == null) {
                        TitleKeywordsAdapter.this.f71846c.mo76420a();
                        return;
                    }
                    return;
                }
                i12 = 0;
                noticeFilter.setKeywordType(i12);
                if (TitleKeywordsAdapter.this.f71846c == null) {
                }
            }
        }

        /* renamed from: n */
        public static /* synthetic */ void m77375n(C19586a c19586a, View view) {
            c19586a.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            c19586a.f71860j.setText("");
            c19586a.f71860j.setSelection(0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.TitleKeywordsAdapter$b */
    public interface InterfaceC19587b {
        /* renamed from: a */
        void mo76420a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == 0) {
            this.f71847d = LayoutInflater.from(this.f71844a).inflate(C8207R.layout.item_notice_keywords_first, parent, false);
            return new C19586a(this.f71844a, this.f71847d);
        }
        this.f71848e = LayoutInflater.from(this.f71844a).inflate(C8207R.layout.item_notice_keywords, parent, false);
        return new C19586a(this.f71844a, this.f71848e);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<NoticeFilter> list = this.f71845b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return position == 0 ? 0 : 1;
    }

    /* renamed from: q */
    public void m77369q(InterfaceC19587b onItemClickListener) {
        this.f71846c = onItemClickListener;
    }

    public TitleKeywordsAdapter(Context context, List<NoticeFilter> keywordsList) {
        this.f71844a = context;
        this.f71845b = keywordsList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ((C19586a) holder).m77390D(this.f71845b.get(position), position);
    }
}
