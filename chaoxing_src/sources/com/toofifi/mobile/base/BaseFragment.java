package com.toofifi.mobile.base;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.SupplicantState;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.utils.C3734b;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.utils.C30685a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import v20.DialogC40620d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class BaseFragment extends Fragment {

    /* renamed from: n */
    public static final int f116048n = 1;

    /* renamed from: o */
    public static final int f116049o = 2;

    /* renamed from: p */
    public static final int f116050p = 3;

    /* renamed from: d */
    public HandlerC30465b f116051d;

    /* renamed from: e */
    public DialogC40620d f116052e;

    /* renamed from: f */
    public String f116053f;

    /* renamed from: g */
    public boolean f116054g;

    /* renamed from: h */
    public boolean f116055h;

    /* renamed from: i */
    public View f116056i;

    /* renamed from: j */
    public Toast f116057j;

    /* renamed from: l */
    public boolean f116059l;

    /* renamed from: k */
    public List<Toast> f116058k = new ArrayList();

    /* renamed from: m */
    public BroadcastReceiver f116060m = new C30464a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.base.BaseFragment$a */
    public class C30464a extends BroadcastReceiver {
        public C30464a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws IOException {
            if (BaseFragment.this.f116055h) {
                if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                    BaseFragment baseFragment = BaseFragment.this;
                    baseFragment.m123602o9(baseFragment.m123601l9());
                    return;
                }
                if (intent.getAction().equals("android.net.wifi.supplicant.STATE_CHANGE")) {
                    SupplicantState supplicantState = (SupplicantState) intent.getParcelableExtra("newState");
                    C30685a.m124434d("SUPPLICANT_STATE_CHANGED_ACTION:state=" + supplicantState);
                    if (supplicantState == SupplicantState.ASSOCIATING || supplicantState == SupplicantState.ASSOCIATED || supplicantState == SupplicantState.FOUR_WAY_HANDSHAKE) {
                        BaseFragment.this.m123603p9(1);
                        return;
                    }
                    if (supplicantState == SupplicantState.GROUP_HANDSHAKE || supplicantState == SupplicantState.COMPLETED) {
                        BaseFragment.this.m123603p9(2);
                    } else if (supplicantState == SupplicantState.DISCONNECTED || supplicantState == SupplicantState.SCANNING) {
                        BaseFragment.this.m123603p9(3);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.base.BaseFragment$b */
    public final class HandlerC30465b extends AbstractHandlerC30493a {
        public HandlerC30465b(Fragment fragment) {
            super(fragment);
        }

        @Override // com.toofifi.mobile.base.AbstractHandlerC30493a
        public void handleMessage(Message message, int i11) throws IOException {
            BaseFragment.this.mo63014m9(message, i11);
        }
    }

    /* renamed from: m9 */
    public void mo63014m9(Message message, int i11) throws IOException {
        if (i11 != -1 || this.f116051d == null) {
            return;
        }
        C30685a.m124434d("removeCallbacksAndMessages && removeHandler");
        this.f116051d.removeCallbacksAndMessages(null);
        C30496d.m123640d().m123644e(this.f116051d);
        this.f116051d = null;
    }

    /* renamed from: n9 */
    public abstract void mo63015n9();

    /* renamed from: q9 */
    private void m123594q9() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.net.wifi.supplicant.STATE_CHANGE");
        getActivity().registerReceiver(this.f116060m, intentFilter);
    }

    /* renamed from: A9 */
    public void m123595A9(int i11) throws Resources.NotFoundException {
        if (this.f116052e == null) {
            this.f116052e = new DialogC40620d(getActivity());
        }
        this.f116052e.m165274a(i11);
        this.f116052e.show();
    }

    /* renamed from: B9 */
    public void m123596B9(String str) throws Resources.NotFoundException {
        if (this.f116052e == null) {
            this.f116052e = new DialogC40620d(getActivity());
        }
        this.f116052e.m165275b(str);
        this.f116052e.show();
    }

    /* renamed from: i9 */
    public void m123598i9() {
        DialogC40620d dialogC40620d = this.f116052e;
        if (dialogC40620d == null || !dialogC40620d.isShowing()) {
            return;
        }
        this.f116052e.m165275b(null);
        this.f116052e.dismiss();
    }

    /* renamed from: j9 */
    public void m123599j9() {
        for (Toast toast : this.f116058k) {
            if (toast != null) {
                toast.cancel();
            }
        }
        this.f116058k.clear();
    }

    /* renamed from: k9 */
    public Handler m123600k9() throws IOException {
        if (this.f116051d == null) {
            this.f116051d = new HandlerC30465b(this);
            C30496d.m123640d().m123641a(C30496d.m123640d().m123642b(2), this.f116051d);
        }
        return this.f116051d;
    }

    /* renamed from: o9 */
    public void m123602o9(boolean z11) throws IOException {
        this.f116059l = z11;
        C30685a.m124434d("isWifiConnected=" + z11);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) throws IOException {
        String className = new Throwable().getStackTrace()[1].getClassName();
        this.f116053f = className;
        int iLastIndexOf = className.lastIndexOf(C3734b.f7400h);
        this.f116053f = this.f116053f.substring(iLastIndexOf < 0 ? 0 : iLastIndexOf + 1);
        C30685a.m124434d("childName=" + this.f116053f);
        mo63015n9();
        m123594q9();
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() throws IOException {
        C30685a.m124434d("childName=" + this.f116053f);
        if (this.f116051d != null) {
            C30685a.m124434d("removeCallbacksAndMessages && removeHandler");
            this.f116051d.removeCallbacksAndMessages(null);
            C30496d.m123640d().m123644e(this.f116051d);
            this.f116051d = null;
        }
        try {
            if (this.f116060m != null) {
                getActivity().unregisterReceiver(this.f116060m);
            }
        } catch (IllegalArgumentException unused) {
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws IOException {
        C30685a.m124434d("childName=" + this.f116053f);
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws IOException {
        C30685a.m124434d("childName=" + this.f116053f);
        super.onResume();
    }

    /* renamed from: r9 */
    public void m123604r9(int i11) {
        m123605s9(i11, 0L);
    }

    /* renamed from: s9 */
    public void m123605s9(int i11, long j11) {
        HandlerC30465b handlerC30465b = this.f116051d;
        if (handlerC30465b != null) {
            handlerC30465b.sendEmptyMessageDelayed(i11, j11);
        }
    }

    /* renamed from: u9 */
    public void m123607u9(Message message) {
        m123608v9(message, 0L);
    }

    /* renamed from: v9 */
    public void m123608v9(Message message, long j11) {
        HandlerC30465b handlerC30465b = this.f116051d;
        if (handlerC30465b != null) {
            handlerC30465b.sendMessageDelayed(message, j11);
        }
    }

    /* renamed from: w9 */
    public void m123609w9(Runnable runnable) {
        m123610x9(runnable, 0L);
    }

    /* renamed from: x9 */
    public void m123610x9(Runnable runnable, long j11) {
        HandlerC30465b handlerC30465b = this.f116051d;
        if (handlerC30465b != null) {
            handlerC30465b.postDelayed(runnable, j11);
        }
    }

    /* renamed from: y9 */
    public void m123611y9(View view) {
        this.f116056i = view;
    }

    /* renamed from: z9 */
    public void m123612z9() throws Resources.NotFoundException {
        if (this.f116052e == null) {
            this.f116052e = new DialogC40620d(getActivity());
        }
        this.f116052e.show();
    }

    /* renamed from: C9 */
    public void m123597C9(int i11) throws Resources.NotFoundException {
        Toast toastMakeText = Toast.makeText(getActivity(), i11, 0);
        this.f116057j = toastMakeText;
        toastMakeText.show();
        this.f116058k.add(this.f116057j);
    }

    /* renamed from: D9 */
    public void mo63010D9(String str) {
        Toast toastMakeText = Toast.makeText(getActivity(), str, 0);
        this.f116057j = toastMakeText;
        toastMakeText.show();
        this.f116058k.add(this.f116057j);
    }

    /* renamed from: l9 */
    public boolean m123601l9() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) getActivity().getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && 1 == activeNetworkInfo.getType()) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        this.f116054g = z11;
        if (z11) {
            m123599j9();
        }
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }

    /* renamed from: t9 */
    public void m123606t9(int i11, Object obj) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i11;
        messageObtain.obj = obj;
        m123607u9(messageObtain);
    }

    /* renamed from: p9 */
    public void m123603p9(int i11) {
    }
}
