package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import bi.C2980e;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultFragment;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CircleProgressBar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.widget.GroupHead;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import org.android.agoo.message.MessageService;
import org.apache.http.message.BasicNameValuePair;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupQRCoceFragment extends DefaultFragment implements View.OnClickListener {

    /* renamed from: r */
    public static final int f52529r = 8;

    /* renamed from: g */
    public int f52530g = 16;

    /* renamed from: h */
    public Activity f52531h;

    /* renamed from: i */
    public LoaderManager f52532i;

    /* renamed from: j */
    public Bundle f52533j;

    /* renamed from: k */
    public Button f52534k;

    /* renamed from: l */
    public Group f52535l;

    /* renamed from: m */
    public TextView f52536m;

    /* renamed from: n */
    public GroupHead f52537n;

    /* renamed from: o */
    public TextView f52538o;

    /* renamed from: p */
    public CircleProgressBar f52539p;

    /* renamed from: q */
    public ImageView f52540q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupQRCoceFragment$a */
    public class ViewOnLongClickListenerC15063a implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ Bitmap f52541a;

        public ViewOnLongClickListenerC15063a(final Bitmap val$bitmap) {
            this.f52541a = val$bitmap;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            GroupQRCoceFragment.this.m58302C9(this.f52541a);
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupQRCoceFragment$b */
    public class ViewOnClickListenerC15064b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f52543a;

        public ViewOnClickListenerC15064b(final PopupWindow val$pwGroupQRCode) {
            this.f52543a = val$pwGroupQRCode;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f52543a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f52543a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupQRCoceFragment$c */
    public class ViewOnClickListenerC15065c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f52545a;

        /* renamed from: b */
        public final /* synthetic */ Bitmap f52546b;

        public ViewOnClickListenerC15065c(final PopupWindow val$pwGroupQRCode, final Bitmap val$bitmap) {
            this.f52545a = val$pwGroupQRCode;
            this.f52546b = val$bitmap;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f52545a.dismiss();
            C26119y.m106941p0(GroupQRCoceFragment.this.getActivity(), this.f52546b, "二维码保存成功", "二维码保存失败");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupQRCoceFragment$d */
    public class ViewOnClickListenerC15066d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f52548a;

        public ViewOnClickListenerC15066d(final PopupWindow val$pwGroupQRCode) {
            this.f52548a = val$pwGroupQRCode;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f52548a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupQRCoceFragment$e */
    public class C15067e implements LoaderManager.LoaderCallbacks<TData<Group>> {
        public C15067e() {
        }

        public /* synthetic */ C15067e(GroupQRCoceFragment groupQRCoceFragment, ViewOnLongClickListenerC15063a viewOnLongClickListenerC15063a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<Group>> loader, TData<Group> data) {
            GroupQRCoceFragment.this.f52532i.destroyLoader(8);
            if (data.getResult() == 1) {
                GroupQRCoceFragment.this.m58307B9(data.getData());
            } else {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = GroupQRCoceFragment.this.getString(C8207R.string.message_group_null);
                }
                C6518a.m23606k(GroupQRCoceFragment.this.f52531h, errorMsg).m23623s();
            }
            GroupQRCoceFragment.this.f52539p.setVisibility(8);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<Group>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 8) {
                return new DepDataLoader(GroupQRCoceFragment.this.f52531h, args, Group.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<Group>> loader) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C9 */
    public void m58302C9(final Bitmap bitmap) {
        View viewInflate = LayoutInflater.from(this.f52531h).inflate(C8207R.layout.pw_group_qrcode_toolbar, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(getResources().getColor(C8207R.color.transparent)));
        popupWindow.setOutsideTouchable(false);
        popupWindow.setAnimationStyle(C25727R.style.popup_window);
        viewInflate.findViewById(C8207R.id.viewContainer).setOnClickListener(new ViewOnClickListenerC15064b(popupWindow));
        popupWindow.showAtLocation(m24545j9(C8207R.id.viewContainer), 17, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
        ((Button) viewInflate.findViewById(C8207R.id.btnSave)).setOnClickListener(new ViewOnClickListenerC15065c(popupWindow, bitmap));
        ((Button) viewInflate.findViewById(C8207R.id.btnCancel)).setOnClickListener(new ViewOnClickListenerC15066d(popupWindow));
    }

    private void initView(View view) {
        TextView textView = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f52536m = textView;
        textView.setText(NewGroupInfoFragment.f53231Z0);
        this.f52537n = (GroupHead) view.findViewById(C8207R.id.ivGroupAvatar);
        this.f52538o = (TextView) view.findViewById(C8207R.id.tvGroupName);
        this.f52534k = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f52539p = (CircleProgressBar) view.findViewById(C8207R.id.pbLoading);
        this.f52540q = (ImageView) view.findViewById(C8207R.id.ivQRCode);
        if (this.f52535l.getLogo_img() == null) {
            this.f52537n.setPhotoList(this.f52535l.getPhotoList());
        } else {
            this.f52537n.setUrl(this.f52535l.getLogo_img().getLitimg());
        }
        this.f52538o.setText(this.f52535l.getName());
        this.f52534k.setOnClickListener(this);
    }

    /* renamed from: B9 */
    public final void m58307B9(Group groupInfo) {
        if (groupInfo == null) {
            C6518a.m23605j(this.f52531h, C8207R.string.message_group_null).m23623s();
            return;
        }
        Bitmap bitmapM4416c = C2980e.m4416c(groupInfo.getId(), groupInfo.getNowTime(), (int) C6514d.m23592a(this.f52531h, 146.0f));
        if (bitmapM4416c != null) {
            this.f52540q.setImageBitmap(bitmapM4416c);
            this.f52540q.setOnLongClickListener(new ViewOnLongClickListenerC15063a(bitmapM4416c));
        }
    }

    /* renamed from: v9 */
    public final void m58308v9() {
        this.f52532i.destroyLoader(8);
        this.f52539p.setVisibility(0);
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("bbsid", this.f52535l.getBbsid()));
        arrayList.add(new BasicNameValuePair("uid", AccountManager.m97946E().m97969F().getUid()));
        arrayList.add(new BasicNameValuePair("maxW", MessageService.MSG_DB_COMPLETE));
        bundle.putString("url", C21883s.m86645D4(arrayList, this.f52535l.getBbsid()));
        this.f52532i.initLoader(8, bundle, new C15067e(this, null));
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f52531h = activity;
        this.f52532i = getLoaderManager();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f52534k)) {
            this.f52531h.finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            this.f52531h.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        Bundle arguments = getArguments();
        this.f52533j = arguments;
        if (arguments != null) {
            this.f52535l = (Group) arguments.getParcelable(CreateTopicActivityNew.f51311b1);
        }
        if (this.f52535l == null) {
            C6518a.m23606k(this.f52531h, "获取小组信息失败").m23623s();
            this.f52531h.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        View viewInflate = inflater.inflate(C8207R.layout.view_group_qrcode, container, false);
        initView(viewInflate);
        m58308v9();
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
