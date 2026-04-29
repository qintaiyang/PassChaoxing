package com.chaoxing.mobile.main.branch;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.common.view.BottomItem;
import com.chaoxing.mobile.main.branch.MessageSettingActivity;
import com.chaoxing.mobile.main.branch.NoticeStatusSetHelper;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.mobile.main.branch.model.WXNoticeResult;
import com.chaoxing.mobile.notify.widget.NoticePopupRemindType;
import com.chaoxing.mobile.push.C20714f;
import com.chaoxing.mobile.push.C20729q;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24070g0;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.account.model.UnitConfigInfo;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.hyphenate.EMValueCallBack;
import com.hyphenate.chat.EMPushManager;
import com.hyphenate.chat.EMSilentModeResult;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import ie.C33960f;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p011aa.C0117a;
import p1119yd.C41628a;
import p1167zs.InterfaceC41976a;
import p579fl.C33098b;
import p638hy.C33722g;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MessageSettingActivity extends BaseActivity {

    /* renamed from: s */
    public static final String f60132s = "MessageSettingActivity";

    /* renamed from: a */
    public CToolbar f60133a;

    /* renamed from: b */
    public SwitchButton f60134b;

    /* renamed from: c */
    public SwitchButton f60135c;

    /* renamed from: d */
    public SwitchButton f60136d;

    /* renamed from: e */
    public View f60137e;

    /* renamed from: f */
    public View f60138f;

    /* renamed from: g */
    public SwitchButton f60139g;

    /* renamed from: h */
    public SwitchButton f60140h;

    /* renamed from: i */
    public SwitchButton f60141i;

    /* renamed from: j */
    public SwitchButton f60142j;

    /* renamed from: k */
    public View f60143k;

    /* renamed from: l */
    public Activity f60144l;

    /* renamed from: m */
    public NoticeStatusSetHelper f60145m;

    /* renamed from: n */
    public NoticePopupRemindType f60146n;

    /* renamed from: o */
    public CompoundButton.OnCheckedChangeListener f60147o = new C16913m();

    /* renamed from: p */
    public CompoundButton.OnCheckedChangeListener f60148p = new C16917q();

    /* renamed from: q */
    public CompoundButton.OnCheckedChangeListener f60149q = new C16919s();

    /* renamed from: r */
    public CompoundButton.OnCheckedChangeListener f60150r = new C16904d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.MessageSettingActivity$a */
    public class C16901a implements NoticeStatusSetHelper.InterfaceC16925e {
        public C16901a() {
        }

        @Override // com.chaoxing.mobile.main.branch.NoticeStatusSetHelper.InterfaceC16925e
        /* renamed from: a */
        public void mo65512a(ResponseResult result) {
            MessageSettingActivity.this.m65486T4(result);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.MessageSettingActivity$b */
    public class C16902b implements NoticeStatusSetHelper.InterfaceC16925e {
        public C16902b() {
        }

        @Override // com.chaoxing.mobile.main.branch.NoticeStatusSetHelper.InterfaceC16925e
        /* renamed from: a */
        public void mo65512a(ResponseResult result) {
            MessageSettingActivity.this.m65485R5(result);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.MessageSettingActivity$c */
    public class C16903c implements NoticeStatusSetHelper.InterfaceC16925e {
        public C16903c() {
        }

        @Override // com.chaoxing.mobile.main.branch.NoticeStatusSetHelper.InterfaceC16925e
        /* renamed from: a */
        public void mo65512a(ResponseResult result) {
            MessageSettingActivity.this.m65488U5(result);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.MessageSettingActivity$d */
    public class C16904d implements CompoundButton.OnCheckedChangeListener {
        public C16904d() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                MessageSettingActivity.this.m65506p6(isChecked);
            } else {
                MessageSettingActivity.this.m65505o6(isChecked);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.MessageSettingActivity$e */
    public class C16905e implements C40279a.h {

        /* renamed from: a */
        public final /* synthetic */ boolean f60155a;

        public C16905e(final boolean val$isChecked) {
            this.f60155a = val$isChecked;
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, MessageSettingActivity.this.getString(C8207R.string.msg_disturb_open))) {
                MessageSettingActivity.this.m65489V5(this.f60155a);
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
            MessageSettingActivity.this.m65507q6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.MessageSettingActivity$f */
    public class C16906f implements C40279a.h {
        public C16906f() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, MessageSettingActivity.this.getString(C8207R.string.msg_notice_close))) {
                MessageSettingActivity.this.m65509s6(false);
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
            MessageSettingActivity.this.m65494a6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.MessageSettingActivity$g */
    public class C16907g implements C40279a.h {

        /* renamed from: a */
        public final /* synthetic */ boolean f60158a;

        public C16907g(final boolean val$isChecked) {
            this.f60158a = val$isChecked;
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, MessageSettingActivity.this.getString(C8207R.string.msg_notice_close))) {
                MessageSettingActivity.this.m65490W5(this.f60158a);
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
            MessageSettingActivity.this.m65508r6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.MessageSettingActivity$h */
    public class C16908h implements C40279a.h {

        /* renamed from: a */
        public final /* synthetic */ boolean f60160a;

        public C16908h(final boolean val$isChecked) {
            this.f60160a = val$isChecked;
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, MessageSettingActivity.this.getString(C8207R.string.msg_disturb_open))) {
                MessageSettingActivity.this.m65501j6(this.f60160a);
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
            MessageSettingActivity.this.m65511u6(!this.f60160a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.MessageSettingActivity$i */
    public class C16909i implements C40279a.h {

        /* renamed from: a */
        public final /* synthetic */ boolean f60162a;

        public C16909i(final boolean val$isChecked) {
            this.f60162a = val$isChecked;
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, MessageSettingActivity.this.getString(C8207R.string.msg_notice_close))) {
                MessageSettingActivity.this.m65501j6(this.f60162a);
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
            MessageSettingActivity.this.m65511u6(!this.f60162a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.MessageSettingActivity$j */
    public class C16910j implements NoticeStatusSetHelper.InterfaceC16925e {

        /* renamed from: a */
        public final /* synthetic */ boolean f60164a;

        public C16910j(final boolean val$isChecked) {
            this.f60164a = val$isChecked;
        }

        @Override // com.chaoxing.mobile.main.branch.NoticeStatusSetHelper.InterfaceC16925e
        /* renamed from: a */
        public void mo65512a(ResponseResult result) {
            MessageSettingActivity.this.m65499g6(result, this.f60164a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.MessageSettingActivity$k */
    public class C16911k implements CToolbar.InterfaceC8173c {
        public C16911k() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == MessageSettingActivity.this.f60133a.getLeftAction()) {
                MessageSettingActivity.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.MessageSettingActivity$l */
    public class C16912l implements TextView.OnEditorActionListener {
        public C16912l() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (CommonUtils.isFastClick()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.MessageSettingActivity$m */
    public class C16913m implements CompoundButton.OnCheckedChangeListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.main.branch.MessageSettingActivity$m$a */
        public class a implements C40279a.h {

            /* renamed from: a */
            public final /* synthetic */ CompoundButton f60169a;

            public a(final CompoundButton val$buttonView) {
                this.f60169a = val$buttonView;
            }

            @Override // tf.C40279a.h
            /* renamed from: a */
            public void mo26404a(String item) {
                if (C26117w.m106852d(item, MessageSettingActivity.this.getString(C8207R.string.msg_disturb_open))) {
                    MessageSettingActivity.this.m65483O5();
                }
            }

            @Override // tf.C40279a.h
            public void onCancel() {
                this.f60169a.setEnabled(true);
                MessageSettingActivity.this.m65497d6();
            }
        }

        public C16913m() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (buttonView == MessageSettingActivity.this.f60134b) {
                if (isChecked) {
                    MessageSettingActivity.this.m65509s6(true);
                    return;
                } else {
                    MessageSettingActivity.this.m65504n6();
                    return;
                }
            }
            if (buttonView == MessageSettingActivity.this.f60140h) {
                C20714f.m81886n().m81898H(isChecked);
                return;
            }
            if (buttonView == MessageSettingActivity.this.f60142j) {
                C8717g0.m33310t0().m33342P1(isChecked);
                return;
            }
            if (buttonView == MessageSettingActivity.this.f60141i) {
                buttonView.setEnabled(false);
                if (!buttonView.isChecked()) {
                    MessageSettingActivity.this.m65483O5();
                    return;
                }
                C40279a c40279a = new C40279a();
                ArrayList arrayList = new ArrayList();
                BottomItem bottomItem = new BottomItem();
                bottomItem.setTitle(MessageSettingActivity.this.getString(C8207R.string.msg_disturb_open));
                arrayList.add(bottomItem);
                c40279a.m163557B(MessageSettingActivity.this, arrayList, MessageSettingActivity.this.getString(C8207R.string.receive_private_message_tips), false);
                c40279a.m163574x(new a(buttonView));
                c40279a.m163576z(MessageSettingActivity.this.findViewById(C8207R.id.parentView));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.MessageSettingActivity$n */
    public class C16914n implements Observer<C32518b<DataModel<String>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.main.branch.MessageSettingActivity$n$a */
        public class a implements InterfaceC24070g0 {
            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24070g0
            /* renamed from: a */
            public boolean mo65079a(Account account) {
                int i11;
                int rights = account.getRights();
                if ((rights & 128) != 128) {
                    i11 = rights + 128;
                } else {
                    i11 = rights - 128;
                }
                account.setRights(i11);
                return true;
            }
        }

        public C16914n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<String>> apiResponse) {
            if (apiResponse.m132376g()) {
                MessageSettingActivity.this.f60141i.setEnabled(true);
                DataModel<String> dataModel = apiResponse.f125855c;
                if (dataModel != null && dataModel.getResult() == 1) {
                    AccountManager.m97946E().m98006X0(new a());
                    return;
                }
                if (!C0117a.m582d(apiResponse.f125855c.getErrorMsg())) {
                    C6518a.m23606k(MessageSettingActivity.this, apiResponse.f125855c.getErrorMsg()).m23623s();
                }
                MessageSettingActivity.this.m65497d6();
                return;
            }
            if (apiResponse.m132373d()) {
                MessageSettingActivity.this.f60141i.setEnabled(true);
                C6518a.m23606k(MessageSettingActivity.this, C41628a.m168537a(apiResponse.f125856d)).m23623s();
                MessageSettingActivity.this.m65497d6();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.MessageSettingActivity$o */
    public class C16915o implements EMValueCallBack<EMSilentModeResult> {

        /* renamed from: a */
        public final /* synthetic */ boolean f60173a;

        public C16915o(final boolean val$isChecked) {
            this.f60173a = val$isChecked;
        }

        /* renamed from: a */
        public static /* synthetic */ void m65514a(C16915o c16915o) {
            MessageSettingActivity.this.m65507q6();
            C6518a.m23606k(MessageSettingActivity.this.f60144l, "操作失败，请重试").m23623s();
            MessageSettingActivity.this.m65484P5();
        }

        /* renamed from: b */
        public static /* synthetic */ void m65515b(C16915o c16915o, boolean z11) {
            MessageSettingActivity.this.m65510t6(z11);
            MessageSettingActivity.this.m65489V5(z11);
            MessageSettingActivity.this.m65484P5();
        }

        @Override // com.hyphenate.EMValueCallBack
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSuccess(EMSilentModeResult emSilentModeResult) {
            MessageSettingActivity messageSettingActivity = MessageSettingActivity.this;
            final boolean z11 = this.f60173a;
            messageSettingActivity.runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.main.branch.o
                @Override // java.lang.Runnable
                public final void run() {
                    MessageSettingActivity.C16915o.m65515b(this.f60288a, z11);
                }
            });
            C6335d.m22919d().m23008u().mo22909i(MessageSettingActivity.f60132s, "updatePushStatus = " + emSilentModeResult.getRemindType());
        }

        @Override // com.hyphenate.EMValueCallBack
        public void onError(int i11, String s11) {
            MessageSettingActivity.this.runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.main.branch.n
                @Override // java.lang.Runnable
                public final void run() {
                    MessageSettingActivity.C16915o.m65514a(this.f60287a);
                }
            });
            C6335d.m22919d().m23008u().mo22909i(MessageSettingActivity.f60132s, "updatePushStatus onError = " + i11 + " = " + s11);
        }

        @Override // com.hyphenate.EMValueCallBack
        public /* synthetic */ void onProgress(int i11, String str) {
            C33722g.m136587a(this, i11, str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.MessageSettingActivity$p */
    public class C16916p implements TextView.OnEditorActionListener {
        public C16916p() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (CommonUtils.isFastClick()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.MessageSettingActivity$q */
    public class C16917q implements CompoundButton.OnCheckedChangeListener {
        public C16917q() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            MessageSettingActivity.this.m65492Y5(isChecked);
            if (MessageSettingActivity.this.f60136d.isChecked()) {
                MessageSettingActivity.this.f60146n.setVisibility(0);
            } else {
                MessageSettingActivity.this.f60146n.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.MessageSettingActivity$r */
    public class C16918r implements TextView.OnEditorActionListener {
        public C16918r() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (CommonUtils.isFastClick()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.MessageSettingActivity$s */
    public class C16919s implements CompoundButton.OnCheckedChangeListener {
        public C16919s() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                MessageSettingActivity.this.m65490W5(isChecked);
            } else {
                MessageSettingActivity.this.m65503m6(isChecked);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.branch.MessageSettingActivity$t */
    public class ViewOnClickListenerC16920t implements View.OnClickListener {
        public ViewOnClickListenerC16920t() {
        }

        public /* synthetic */ ViewOnClickListenerC16920t(MessageSettingActivity messageSettingActivity, C16911k c16911k) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == MessageSettingActivity.this.f60143k) {
                MessageSettingActivity.this.m65491X5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    private void initView() {
        this.f60133a = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f60134b = (SwitchButton) findViewById(C8207R.id.cbNewMsgTip);
        this.f60138f = findViewById(C8207R.id.rlNoticeDetailShow);
        this.f60135c = (SwitchButton) findViewById(C8207R.id.cbNoticeDetail);
        this.f60136d = (SwitchButton) findViewById(C8207R.id.cbNoticeDialog);
        this.f60137e = findViewById(C8207R.id.rlWXNotice);
        this.f60139g = (SwitchButton) findViewById(C8207R.id.cbWXNotice);
        this.f60140h = (SwitchButton) findViewById(C8207R.id.cbShake);
        View viewFindViewById = findViewById(C8207R.id.rlReceivePrivateMessage);
        List<UnitConfigInfo> unitConfigInfos = AccountManager.m97946E().m97969F().getUnitConfigInfos();
        if (unitConfigInfos != null) {
            Iterator<UnitConfigInfo> it = unitConfigInfos.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().getFid() == 1385) {
                    viewFindViewById.setVisibility(8);
                    break;
                }
            }
        }
        this.f60141i = (SwitchButton) findViewById(C8207R.id.cbReceivePrivateMessage);
        this.f60142j = (SwitchButton) findViewById(C8207R.id.cbClearTip);
        m65497d6();
        m65498e6();
        m65493Z5();
        this.f60141i.setOnCheckedChangeListener(this.f60147o);
        this.f60143k = findViewById(C8207R.id.rlNoticeManage);
        this.f60146n = (NoticePopupRemindType) findViewById(C8207R.id.noticePopupType);
        this.f60133a.setTitle(C8207R.string.new_message_tip);
        this.f60133a.setOnActionClickListener(new C16911k());
        m65494a6();
        m65496c6();
        m65495b6();
        m65484P5();
        this.f60143k.setOnClickListener(new ViewOnClickListenerC16920t(this, null));
    }

    /* renamed from: K5 */
    public final List<BottomItem> m65481K5() {
        ArrayList arrayList = new ArrayList();
        BottomItem bottomItem = new BottomItem();
        bottomItem.setTitle(getString(C8207R.string.msg_notice_close));
        bottomItem.setTextColor(Color.parseColor("#FF3B30"));
        arrayList.add(bottomItem);
        return arrayList;
    }

    /* renamed from: L5 */
    public final List<BottomItem> m65482L5() {
        ArrayList arrayList = new ArrayList();
        BottomItem bottomItem = new BottomItem();
        bottomItem.setTitle(getString(C8207R.string.msg_disturb_open));
        bottomItem.setTextColor(Color.parseColor("#FF3B30"));
        arrayList.add(bottomItem);
        return arrayList;
    }

    /* renamed from: O5 */
    public final void m65483O5() {
        ((InterfaceC41976a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41976a.class)).m170013e(AccountManager.m97946E().m97969F().getUid(), 128L).observe(this, new C16914n());
    }

    /* renamed from: P5 */
    public final void m65484P5() {
        boolean z11 = C16961r.f60296a == 0;
        C6784m.m24779o(this.f60138f, z11);
        if (z11) {
            m65487T5();
        }
    }

    /* renamed from: T5 */
    public final void m65487T5() {
        NoticeStatusSetHelper noticeStatusSetHelper = new NoticeStatusSetHelper();
        this.f60145m = noticeStatusSetHelper;
        noticeStatusSetHelper.m65518b(getApplicationContext(), new C16902b());
        this.f60145m.m65519c(new C16903c());
    }

    /* renamed from: U5 */
    public final void m65488U5(ResponseResult<WXNoticeResult> result) {
        if (result != null) {
            if (result.getResult() == 1) {
                WXNoticeResult data = result.getData();
                if (data != null) {
                    m65500i6(data.getRemindState() == 1);
                    return;
                }
                return;
            }
        }
        this.f60137e.setVisibility(8);
    }

    /* renamed from: V5 */
    public final void m65489V5(boolean z11) {
        C16961r.f60296a = !z11 ? 1 : 0;
        C16961r.m65663f(this.f60144l, C16961r.f60303h + AccountManager.m97946E().m97969F().getUid(), C16961r.f60296a);
        if (C26119y.m106919e0(this.f60144l)) {
            return;
        }
        C6518a.m23606k(this.f60144l, z11 ? getString(C8207R.string.setting_checkbox_tip_open) : getString(C8207R.string.setting_checkbox_tip_close)).m23623s();
    }

    /* renamed from: W5 */
    public final void m65490W5(boolean z11) {
        this.f60145m.m65521e(getApplicationContext(), z11 ? 1 : 0, new C16901a());
    }

    /* renamed from: X5 */
    public final void m65491X5() {
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", getPackageName(), null));
        startActivity(intent);
    }

    /* renamed from: Y5 */
    public final void m65492Y5(boolean z11) {
        C16961r.f60298c = !z11 ? 1 : 0;
        C16961r.m65663f(this, C16961r.f60302g + AccountManager.m97946E().m97969F().getUid(), C16961r.f60298c);
    }

    /* renamed from: Z5 */
    public final void m65493Z5() {
        this.f60142j.setOnCheckedChangeListener(null);
        this.f60142j.setChecked(C8717g0.m33310t0().m33359c0());
        this.f60142j.setOnCheckedChangeListener(this.f60147o);
    }

    /* renamed from: a6 */
    public final void m65494a6() {
        this.f60134b.setOnCheckedChangeListener(null);
        if (C16961r.f60296a == 0) {
            this.f60134b.setChecked(true);
        } else {
            this.f60134b.setChecked(false);
        }
        this.f60134b.setOnEditorActionListener(new C16912l());
        this.f60134b.setOnCheckedChangeListener(this.f60147o);
    }

    /* renamed from: b6 */
    public final void m65495b6() {
        this.f60136d.setChecked(C16961r.f60298c == 0);
        this.f60136d.setOnEditorActionListener(new C16916p());
        this.f60136d.setOnCheckedChangeListener(this.f60148p);
    }

    /* renamed from: c6 */
    public final void m65496c6() {
        if (C16961r.f60297b == 0) {
            this.f60135c.setChecked(false);
        } else {
            this.f60135c.setChecked(true);
        }
        this.f60135c.setOnEditorActionListener(new C16918r());
        this.f60135c.setOnCheckedChangeListener(this.f60149q);
    }

    /* renamed from: d6 */
    public final void m65497d6() {
        this.f60141i.setOnCheckedChangeListener(null);
        this.f60141i.setChecked((AccountManager.m97946E().m97969F().getRights() & 128) == 128);
        this.f60141i.setOnCheckedChangeListener(this.f60147o);
    }

    /* renamed from: e6 */
    public final void m65498e6() {
        this.f60140h.setOnCheckedChangeListener(null);
        this.f60140h.setChecked(C20714f.m81886n().m81912o());
        this.f60140h.setOnCheckedChangeListener(this.f60147o);
    }

    /* renamed from: i6 */
    public final void m65500i6(boolean state) {
        this.f60139g.setChecked(state);
        this.f60139g.setOnCheckedChangeListener(this.f60150r);
    }

    /* renamed from: j6 */
    public final void m65501j6(boolean z11) {
        this.f60145m.m65522f(z11 ? 1 : 0, new C16910j(z11));
    }

    /* renamed from: k6 */
    public final void m65502k6(boolean isChecked) {
        C40279a c40279a = new C40279a();
        c40279a.m163557B(this, m65482L5(), getString(C8207R.string.msg_distub_tip), false);
        c40279a.m163574x(new C16905e(isChecked));
        c40279a.m163576z(findViewById(C8207R.id.parentView));
    }

    /* renamed from: m6 */
    public final void m65503m6(boolean isChecked) {
        C40279a c40279a = new C40279a();
        c40279a.m163557B(this, m65481K5(), getString(C8207R.string.msg_notice_tip), false);
        c40279a.m163574x(new C16907g(isChecked));
        c40279a.m163576z(findViewById(C8207R.id.parentView));
    }

    /* renamed from: n6 */
    public final void m65504n6() {
        C40279a c40279a = new C40279a();
        c40279a.m163557B(this, m65481K5(), getString(C8207R.string.msg_push_tip), false);
        c40279a.m163574x(new C16906f());
        c40279a.m163576z(findViewById(C8207R.id.parentView));
    }

    /* renamed from: o6 */
    public final void m65505o6(boolean isChecked) {
        C40279a c40279a = new C40279a();
        c40279a.m163557B(this, m65481K5(), getString(C8207R.string.msg_WXNotice_close_tip), false);
        c40279a.m163574x(new C16909i(isChecked));
        c40279a.m163576z(findViewById(C8207R.id.parentView));
    }

    /* renamed from: p6 */
    public final void m65506p6(boolean isChecked) {
        C40279a c40279a = new C40279a();
        c40279a.m163557B(this, m65482L5(), getString(C8207R.string.msg_wxNotice_open_tip), false);
        c40279a.m163574x(new C16908h(isChecked));
        c40279a.m163576z(findViewById(C8207R.id.parentView));
    }

    /* renamed from: q6 */
    public final void m65507q6() {
        this.f60134b.setOnCheckedChangeListener(null);
        if (C16961r.f60296a == 0) {
            this.f60134b.setChecked(true);
        } else {
            this.f60134b.setChecked(false);
        }
        this.f60134b.setOnCheckedChangeListener(this.f60147o);
    }

    /* renamed from: r6 */
    public final void m65508r6() {
        this.f60135c.setOnCheckedChangeListener(null);
        if (C16961r.f60297b == 0) {
            this.f60135c.setChecked(false);
        } else {
            this.f60135c.setChecked(true);
        }
        this.f60135c.setOnCheckedChangeListener(this.f60149q);
    }

    /* renamed from: s6 */
    public final void m65509s6(boolean isChecked) {
        C20714f.m81870I(isChecked ? EMPushManager.EMPushRemindType.ALL : EMPushManager.EMPushRemindType.MENTION_ONLY, new C16915o(isChecked), true);
    }

    /* renamed from: t6 */
    public final void m65510t6(boolean isChecked) {
        if (isChecked) {
            C33098b.m134478b(this, 1);
            C20729q.m81990m().m82002r(getApplication());
        } else {
            C33098b.m134478b(this, 0);
            C20729q.m81990m().m81995j(getApplication(), null);
        }
    }

    /* renamed from: u6 */
    public final void m65511u6(boolean state) {
        this.f60139g.setOnCheckedChangeListener(null);
        this.f60139g.setChecked(state);
        this.f60139g.setOnCheckedChangeListener(this.f60150r);
    }

    /* renamed from: R5 */
    public final void m65485R5(ResponseResult result) {
        if (result.getResult() == 1) {
            m65508r6();
        }
    }

    /* renamed from: T4 */
    public final void m65486T4(ResponseResult result) {
        String string;
        if (result.getResult() == 1) {
            if (this.f60135c.isChecked()) {
                string = getString(C8207R.string.setting_checkbox_tip_open);
            } else {
                string = getString(C8207R.string.setting_checkbox_tip_close);
            }
            C6518a.m23606k(this.f60144l, string).m23623s();
            return;
        }
        String msg = result.getMsg();
        if (C33960f.m137127c(msg)) {
            if (this.f60135c.isChecked()) {
                msg = getString(C8207R.string.setting_checkbox_open_fail);
            } else {
                msg = getString(C8207R.string.setting_checkbox_close_fail);
            }
        }
        m65508r6();
        C6518a.m23606k(this.f60144l, msg).m23623s();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: g6 */
    public final void m65499g6(ResponseResult<WXNoticeResult> result, boolean isChecked) {
        if (result.getResult() == 1) {
            String msg = result.getMsg();
            WXNoticeResult data = result.getData();
            if (C26117w.m106867s(msg)) {
                if (data.getRemindState() == 1) {
                    msg = getString(C8207R.string.setting_wx_checkbox_tip_open);
                } else {
                    msg = getString(C8207R.string.setting_wx_checkbox_tip_close);
                }
            }
            C6518a.m23606k(this.f60144l, msg).m23623s();
            return;
        }
        String errorMsg = result.getErrorMsg();
        if (C33960f.m137127c(errorMsg)) {
            if (isChecked) {
                errorMsg = getString(C8207R.string.setting_wx_checkbox_open_fail);
            } else {
                errorMsg = getString(C8207R.string.setting_wx_checkbox_close_fail);
            }
        }
        m65511u6(!isChecked);
        C6518a.m23606k(this.f60144l, errorMsg).m23623s();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.layout_message_setting);
        this.f60144l = this;
        initView();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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
