package com.chaoxing.mobile.study.account.cache;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LoginCachePopupWindow implements LifecycleOwner {

    /* renamed from: a */
    public Context f81512a;

    /* renamed from: b */
    public C22089e f81513b;

    /* renamed from: c */
    public PopupWindow f81514c;

    /* renamed from: d */
    public LifecycleRegistry f81515d = new LifecycleRegistry(this);

    /* renamed from: e */
    public List<LoginCache> f81516e = new ArrayList();

    /* renamed from: f */
    public InterfaceC22092h f81517f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.cache.LoginCachePopupWindow$a */
    public class C22085a implements PopupWindow.OnDismissListener {
        public C22085a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            LoginCachePopupWindow.this.f81515d.markState(Lifecycle.State.DESTROYED);
            if (LoginCachePopupWindow.this.f81517f != null) {
                LoginCachePopupWindow.this.f81517f.onDismiss();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.cache.LoginCachePopupWindow$b */
    public class C22086b implements Observer<List<LoginCache>> {
        public C22086b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<LoginCache> loginCaches) {
            if (loginCaches != null) {
                LoginCachePopupWindow.this.f81516e.clear();
                LoginCachePopupWindow.this.f81516e.addAll(loginCaches);
            }
            LoginCachePopupWindow.this.f81513b.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.cache.LoginCachePopupWindow$c */
    public class DialogInterfaceOnClickListenerC22087c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC22087c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.cache.LoginCachePopupWindow$d */
    public class DialogInterfaceOnClickListenerC22088d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ LoginCache f81521a;

        public DialogInterfaceOnClickListenerC22088d(final LoginCache val$loginCache) {
            this.f81521a = val$loginCache;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            LoginCachePopupWindow.this.f81516e.remove(this.f81521a);
            LoginCachePopupWindow.this.f81513b.notifyDataSetChanged();
            if (LoginCachePopupWindow.this.f81517f != null) {
                LoginCachePopupWindow.this.f81517f.mo87926c(this.f81521a.getMobile());
            }
            C22096d.m88031f().m88033e(this.f81521a.getMobile());
            if (LoginCachePopupWindow.this.f81516e.isEmpty()) {
                LoginCachePopupWindow.this.f81514c.dismiss();
                if (LoginCachePopupWindow.this.f81517f != null) {
                    LoginCachePopupWindow.this.f81517f.mo87925b();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.account.cache.LoginCachePopupWindow$e */
    public class C22089e extends RecyclerView.Adapter<C22090f> {

        /* renamed from: a */
        public Context f81523a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.study.account.cache.LoginCachePopupWindow$e$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ LoginCache f81525a;

            public a(final LoginCache val$loginCache) {
                this.f81525a = val$loginCache;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (LoginCachePopupWindow.this.f81517f != null) {
                    LoginCachePopupWindow.this.f81517f.mo87924a(this.f81525a.getMobile(), this.f81525a.getEncryptPwd());
                }
                if (LoginCachePopupWindow.this.f81514c != null) {
                    LoginCachePopupWindow.this.f81514c.dismiss();
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.study.account.cache.LoginCachePopupWindow$e$b */
        public class b implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ LoginCache f81527a;

            public b(final LoginCache val$loginCache) {
                this.f81527a = val$loginCache;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                LoginCachePopupWindow.this.m88024k(this.f81527a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C22089e(Context context) {
            this.f81523a = context;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (LoginCachePopupWindow.this.f81516e == null) {
                return 0;
            }
            return LoginCachePopupWindow.this.f81516e.size();
        }

        /* renamed from: n */
        public void m88026n(@NonNull C22090f holder, int position) {
            LoginCache loginCache = (LoginCache) LoginCachePopupWindow.this.f81516e.get(position);
            holder.f81529a.setText(loginCache.getMobile());
            holder.itemView.setOnClickListener(new a(loginCache));
            holder.f81530b.setOnClickListener(new b(loginCache));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public C22090f onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return new C22090f(LayoutInflater.from(this.f81523a).inflate(C8207R.layout.item_login_cache, parent, false));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            m88026n((C22090f) holder, position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.cache.LoginCachePopupWindow$g */
    public static class C22091g extends RecyclerView {

        /* renamed from: a */
        public int f81531a;

        public C22091g(@NonNull Context context) {
            this(context, null);
        }

        public C22091g(@NonNull Context context, @Nullable AttributeSet attrs) {
            this(context, attrs, 0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        public void onMeasure(int widthSpec, int heightSpec) {
            int i11 = this.f81531a;
            if (i11 > 0) {
                heightSpec = View.MeasureSpec.makeMeasureSpec(i11, Integer.MIN_VALUE);
            }
            super.onMeasure(widthSpec, heightSpec);
        }

        public void setMaxHeight(int maxHeight) {
            this.f81531a = maxHeight;
        }

        public C22091g(@NonNull Context context, @Nullable AttributeSet attrs, int defStyle) {
            super(context, attrs, defStyle);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.cache.LoginCachePopupWindow$h */
    public interface InterfaceC22092h {
        /* renamed from: N */
        void mo87923N();

        /* renamed from: a */
        void mo87924a(String mobile, String pwd);

        /* renamed from: b */
        void mo87925b();

        /* renamed from: c */
        void mo87926c(String mobile);

        void onDismiss();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.cache.LoginCachePopupWindow$f */
    public static class C22090f extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f81529a;

        /* renamed from: b */
        public ImageView f81530b;

        public C22090f(View itemView) {
            super(itemView);
            this.f81529a = (TextView) itemView.findViewById(C8207R.id.tv_login_cache_mobile);
            this.f81530b = (ImageView) itemView.findViewById(C8207R.id.iv_login_cache_delete);
        }
    }

    /* renamed from: g */
    private void m88020g() {
        LinearLayout linearLayout = new LinearLayout(this.f81512a);
        linearLayout.setBackgroundResource(C8207R.drawable.bg_login_cache);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        C22091g c22091g = new C22091g(this.f81512a);
        c22091g.setMaxHeight((int) C6514d.m23592a(this.f81512a, 132.0f));
        c22091g.setLayoutManager(new LinearLayoutManager(this.f81512a));
        c22091g.setScrollBarSize((int) C6514d.m23592a(this.f81512a, 2.0f));
        c22091g.setVerticalScrollBarEnabled(true);
        C22089e c22089e = new C22089e(this.f81512a);
        this.f81513b = c22089e;
        c22091g.setAdapter(c22089e);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.topMargin = (int) C6514d.m23592a(this.f81512a, 10.0f);
        marginLayoutParams.bottomMargin = (int) C6514d.m23592a(this.f81512a, 10.0f);
        c22091g.setLayoutParams(marginLayoutParams);
        linearLayout.addView(c22091g);
        PopupWindow popupWindow = new PopupWindow(linearLayout, -1, -2);
        this.f81514c = popupWindow;
        popupWindow.setOutsideTouchable(true);
        this.f81514c.setFocusable(true);
        this.f81514c.setWidth((int) ((C6515e.m23597b(C6515e.m23600e(this.f81512a)).getWidth() - C6514d.m23592a(this.f81512a, 52.0f)) + 20.0f));
        this.f81514c.setBackgroundDrawable(null);
        this.f81514c.setOnDismissListener(new C22085a());
        this.f81515d.markState(Lifecycle.State.CREATED);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f81515d;
    }

    /* renamed from: i */
    public void m88022i(InterfaceC22092h onLoginCacheListener) {
        this.f81517f = onLoginCacheListener;
    }

    /* renamed from: j */
    public void m88023j(View view, int x11, int y11) {
        if (this.f81514c.isShowing()) {
            this.f81514c.dismiss();
            return;
        }
        this.f81514c.showAsDropDown(view, x11 - 10, y11);
        this.f81515d.markState(Lifecycle.State.RESUMED);
        InterfaceC22092h interfaceC22092h = this.f81517f;
        if (interfaceC22092h != null) {
            interfaceC22092h.mo87923N();
        }
    }

    /* renamed from: k */
    public final void m88024k(LoginCache loginCache) {
        CustomerDialog customerDialogM24864I = new CustomerDialog(this.f81512a).m24858C(this.f81512a.getString(C8207R.string.delete_account_login_cache)).m24869N(this.f81512a.getString(C25727R.string.delete), new DialogInterfaceOnClickListenerC22088d(loginCache)).m24864I(this.f81512a.getString(C8207R.string.validate_listview_Cancel), new DialogInterfaceOnClickListenerC22087c());
        customerDialogM24864I.setCancelable(false);
        customerDialogM24864I.show();
    }

    public LoginCachePopupWindow(Context context) {
        this.f81512a = context;
        m88020g();
        m88021h();
    }

    /* renamed from: h */
    private void m88021h() {
        C22096d.m88031f().m88035h().observe(this, new C22086b());
    }
}
