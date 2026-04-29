package com.chaoxing.mobile.group.p230ui;

import android.R;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.e2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15864e2 {

    /* renamed from: a */
    public String f55832a = "0";

    /* renamed from: b */
    public int f55833b;

    /* renamed from: c */
    public Activity f55834c;

    /* renamed from: d */
    public LoaderManager f55835d;

    /* renamed from: e */
    public Group f55836e;

    /* renamed from: f */
    public e f55837f;

    /* renamed from: g */
    public PopupWindow f55838g;

    /* renamed from: h */
    public RelativeLayout f55839h;

    /* renamed from: i */
    public ProgressBar f55840i;

    /* renamed from: j */
    public Button f55841j;

    /* renamed from: k */
    public EditText f55842k;

    /* renamed from: l */
    public String f55843l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.e2$a */
    public class a implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ e f55844a;

        public a(final e val$requestListener) {
            this.f55844a = val$requestListener;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            C15864e2.this.f55835d.destroyLoader(C15864e2.this.f55833b);
            e eVar = this.f55844a;
            if (eVar != null) {
                eVar.mo53607c();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.e2$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ e f55846a;

        public b(final e val$requestListener) {
            this.f55846a = val$requestListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15864e2 c15864e2 = C15864e2.this;
            c15864e2.m61155l(c15864e2.f55842k);
            C15864e2.this.f55838g.dismiss();
            e eVar = this.f55846a;
            if (eVar != null) {
                eVar.mo53607c();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.e2$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15864e2 c15864e2 = C15864e2.this;
            c15864e2.m61156m(c15864e2.f55842k.getText().toString().trim());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.e2$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15864e2 c15864e2 = C15864e2.this;
            c15864e2.m61156m(c15864e2.f55842k.getText().toString().trim());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.e2$e */
    public interface e {
        /* renamed from: a */
        void mo53606a(TData<String> data);

        /* renamed from: c */
        void mo53607c();

        /* renamed from: d */
        void mo53608d(Group group, String msg);

        /* renamed from: e */
        void mo53609e(String failedMessage);

        void onRequestStart();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.e2$f */
    public class f implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public HashMap<String, String> f55850a;

        public f(HashMap<String, String> fieldsMap) {
            this.f55850a = fieldsMap;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            C15864e2.this.f55835d.destroyLoader(C15864e2.this.f55833b);
            C15864e2.this.f55840i.setVisibility(4);
            C15864e2.this.f55839h.setEnabled(true);
            C15864e2.this.f55841j.setEnabled(true);
            C15864e2.this.f55841j.setTextColor(Color.parseColor("#FF0099FF"));
            if (data.getResult() == 1) {
                C6518a.m23605j(C15864e2.this.f55834c, C8207R.string.send_success).m23623s();
                C15864e2 c15864e2 = C15864e2.this;
                c15864e2.m61155l(c15864e2.f55842k);
                C15864e2.this.f55838g.dismiss();
                if (C15864e2.this.f55837f != null) {
                    C15864e2.this.f55837f.mo53608d(C15864e2.this.f55836e, data.getMsg());
                }
            } else if (C15864e2.this.f55837f != null) {
                C15864e2.this.f55837f.mo53609e(data.getErrorMsg());
            }
            if (C15864e2.this.f55837f != null) {
                C15864e2.this.f55837f.mo53606a(data);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 != C15864e2.this.f55833b) {
                return null;
            }
            args.putSerializable("fieldsMap", this.f55850a);
            return new DepDataLoader(C15864e2.this.f55834c, args, String.class);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* renamed from: l */
    public final void m61155l(View view) {
        ((InputMethodManager) this.f55834c.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* renamed from: m */
    public void m61156m(String content) {
        this.f55835d.destroyLoader(this.f55833b);
        this.f55840i.setVisibility(0);
        this.f55839h.setEnabled(false);
        this.f55841j.setEnabled(false);
        this.f55841j.setTextColor(Color.parseColor("#FF666666"));
        e eVar = this.f55837f;
        if (eVar != null) {
            eVar.onRequestStart();
        }
        Bundle bundle = new Bundle();
        Group group = this.f55836e;
        String strM86772Lb = C21883s.m86772Lb(AccountManager.m97946E().m97969F().getUid(), this.f55836e.getId(), 1, this.f55832a, (group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f55836e.getBbsid());
        HashMap map = new HashMap();
        try {
            if (!C26117w.m106865q(content)) {
                map.put("joinDesc", content);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        bundle.putString("url", strM86772Lb);
        this.f55835d.initLoader(this.f55833b, bundle, new f(map));
    }

    /* renamed from: n */
    public void m61157n(String folderId) {
        this.f55832a = folderId;
    }

    /* renamed from: o */
    public void m61158o(e requestListener) {
        this.f55837f = requestListener;
    }

    public C15864e2(Activity context, Group group, String dialogTitle, LoaderManager loaderManager, int loaderId) {
        this.f55834c = context;
        this.f55836e = group;
        this.f55835d = loaderManager;
        this.f55833b = loaderId;
        this.f55843l = dialogTitle;
    }

    /* renamed from: p */
    public void m61159p(View parentView, final e requestListener) {
        m61158o(requestListener);
        View viewInflate = LayoutInflater.from(this.f55834c).inflate(C8207R.layout.pw_join_group_request, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        this.f55838g = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(this.f55834c.getResources().getColor(R.color.transparent)));
        this.f55838g.setOutsideTouchable(true);
        this.f55838g.setInputMethodMode(1);
        this.f55838g.setSoftInputMode(16);
        this.f55838g.setOnDismissListener(new a(requestListener));
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.joinTip);
        if (!C26117w.m106867s(this.f55843l)) {
            textView.setText(this.f55843l);
        }
        this.f55842k = (EditText) viewInflate.findViewById(C8207R.id.etContent);
        ((Button) viewInflate.findViewById(C8207R.id.btnNegative)).setOnClickListener(new b(requestListener));
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(C8207R.id.rlPositive);
        this.f55839h = relativeLayout;
        relativeLayout.setOnClickListener(new c());
        this.f55840i = (ProgressBar) viewInflate.findViewById(C8207R.id.pbLoading);
        Button button = (Button) viewInflate.findViewById(C8207R.id.btnPositive);
        this.f55841j = button;
        button.setOnClickListener(new d());
        this.f55838g.showAtLocation(parentView, 17, 0, 0);
        C6778g.m24682d().m24684b(this.f55838g);
    }
}
