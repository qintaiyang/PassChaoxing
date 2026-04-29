package com.chaoxing.bookshelf.wifi;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.bookshelf.dao.C6619i;
import com.chaoxing.bookshelf.wifi.util.CommonUtil;
import com.chaoxing.core.DefaultFragment;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.dao.SqliteBookDao;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.net.SocketException;
import mm.C37784b;
import p20.C38876c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class WifiSendFragment extends DefaultFragment implements View.OnClickListener, InterfaceC6683a {

    /* renamed from: g */
    public ImageView f20826g;

    /* renamed from: h */
    public TextView f20827h;

    /* renamed from: i */
    public TextView f20828i;

    /* renamed from: j */
    public TextView f20829j;

    /* renamed from: k */
    public TextView f20830k;

    /* renamed from: l */
    public TextView f20831l;

    /* renamed from: m */
    public CirceScaleView f20832m;

    /* renamed from: n */
    public ProgressBar f20833n;

    /* renamed from: q */
    public LinearLayout f20836q;

    /* renamed from: r */
    public IntentFilter f20837r;

    /* renamed from: s */
    public SimpleWebServer f20838s;

    /* renamed from: u */
    public Context f20840u;

    /* renamed from: v */
    public InterfaceC6834g f20841v;

    /* renamed from: w */
    public InterfaceC6831d f20842w;

    /* renamed from: y */
    public C38876c f20844y;

    /* renamed from: o */
    public int f20834o = 0;

    /* renamed from: p */
    public int f20835p = 0;

    /* renamed from: t */
    public WebNetBroadcastReceiver f20839t = new WebNetBroadcastReceiver();

    /* renamed from: x */
    public String f20843x = C37784b.m155439e();

    /* renamed from: z */
    @SuppressLint({"HandlerLeak"})
    public Handler f20845z = new HandlerC6682a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class WebNetBroadcastReceiver extends BroadcastReceiver {
        public WebNetBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws InterruptedException {
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                if (CommonUtil.m24464g(WifiSendFragment.this.f20840u)) {
                    if (WifiSendFragment.this.f20838s == null || !WifiSendFragment.this.f20838s.m24368j()) {
                        WifiSendFragment.this.m24449N9();
                        return;
                    }
                    return;
                }
                if (WifiSendFragment.this.f20838s != null) {
                    WifiSendFragment.this.f20838s.m24374s();
                }
                WifiSendFragment.this.f20845z.sendEmptyMessage(7);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.wifi.WifiSendFragment$a */
    public class HandlerC6682a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC6682a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) throws SocketException {
            NBSRunnableInstrumentation.preRunMethod(this);
            switch (msg.what) {
                case 0:
                    int iIntValue = ((Integer) msg.obj).intValue();
                    WifiSendFragment.this.f20828i.setText(C25727R.string.pc_input);
                    String strM24461d = CommonUtil.m24461d(WifiSendFragment.this.f20840u);
                    WifiSendFragment.this.f20827h.setText("http://" + strM24461d + Constants.COLON_SEPARATOR + iIntValue);
                    break;
                case 1:
                    WifiSendFragment.this.f20836q.setVisibility(0);
                    WifiSendFragment.this.f20831l.setText(C25727R.string.noclose);
                    WifiSendFragment.this.f20830k.setText(C25727R.string.wifi_connected);
                    break;
                case 2:
                    WifiSendFragment.this.f20832m.m24352c();
                    WifiSendFragment.this.f20833n.setVisibility(0);
                    WifiSendFragment.this.f20833n.setMax(100);
                    break;
                case 3:
                    WifiSendFragment.this.f20830k.setText((String) msg.obj);
                    break;
                case 4:
                    WifiSendFragment.this.f20833n.setProgress((int) ((msg.arg1 / msg.arg2) * 100.0d));
                    break;
                case 5:
                    String str = (String) msg.obj;
                    WifiSendFragment.this.f20833n.setVisibility(4);
                    WifiSendFragment.this.f20832m.m24355f();
                    WifiSendFragment.this.f20830k.setText("传输失败" + str);
                    WifiSendFragment.m24437H9(WifiSendFragment.this);
                    TextView textView = WifiSendFragment.this.f20831l;
                    WifiSendFragment wifiSendFragment = WifiSendFragment.this;
                    textView.setText(wifiSendFragment.getString(C25727R.string.wifi_send_over, Integer.valueOf(wifiSendFragment.f20834o + WifiSendFragment.this.f20835p), Integer.valueOf(WifiSendFragment.this.f20835p)));
                    break;
                case 6:
                    WifiSendFragment.this.f20832m.m24355f();
                    WifiSendFragment.this.f20833n.setVisibility(4);
                    WifiSendFragment.this.f20833n.setProgress(0);
                    String str2 = (String) msg.obj;
                    WifiSendFragment.this.f20830k.setText("传输完成" + str2);
                    WifiSendFragment.m24439J9(WifiSendFragment.this);
                    TextView textView2 = WifiSendFragment.this.f20831l;
                    WifiSendFragment wifiSendFragment2 = WifiSendFragment.this;
                    textView2.setText(wifiSendFragment2.getString(C25727R.string.wifi_send_over, Integer.valueOf(wifiSendFragment2.f20834o), Integer.valueOf(WifiSendFragment.this.f20835p)));
                    break;
                case 7:
                    WifiSendFragment.this.f20829j.setText("WIFI服务已关闭");
                    WifiSendFragment.this.f20827h.setText("网络连接异常");
                    break;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: H9 */
    public static /* synthetic */ int m24437H9(WifiSendFragment wifiSendFragment) {
        int i11 = wifiSendFragment.f20835p;
        wifiSendFragment.f20835p = i11 + 1;
        return i11;
    }

    /* renamed from: J9 */
    public static /* synthetic */ int m24439J9(WifiSendFragment wifiSendFragment) {
        int i11 = wifiSendFragment.f20834o;
        wifiSendFragment.f20834o = i11 + 1;
        return i11;
    }

    /* renamed from: L9 */
    private void m24440L9(View v11) {
        this.f20826g = (ImageView) m24555u9(v11, C25727R.id.btnBack);
        this.f20828i = (TextView) m24555u9(v11, C25727R.id.tv_pc_input);
        this.f20827h = (TextView) m24555u9(v11, C25727R.id.tv_severAddress);
        this.f20829j = (TextView) m24555u9(v11, C25727R.id.tv_wifi_open_state);
        this.f20830k = (TextView) m24555u9(v11, C25727R.id.tvSendState);
        this.f20831l = (TextView) m24555u9(v11, C25727R.id.tvSendTip);
        this.f20833n = (ProgressBar) m24555u9(v11, C25727R.id.upload_proBar);
        this.f20836q = (LinearLayout) m24555u9(v11, C25727R.id.llWifi_connnect);
        this.f20832m = (CirceScaleView) m24555u9(v11, C25727R.id.circeView);
    }

    /* renamed from: M9 */
    private void m24441M9() {
        this.f20826g.setOnClickListener(this);
    }

    /* renamed from: K9 */
    public void m24447K9() {
        if (CommonUtil.m24464g(this.f20840u)) {
            this.f20828i.setText("正在获取地址..");
            m24449N9();
        } else {
            this.f20828i.setText("");
            this.f20829j.setText("WIFI服务未开启");
        }
    }

    @Override // com.chaoxing.bookshelf.wifi.InterfaceC6683a
    /* renamed from: M4 */
    public void mo24448M4(Throwable error, String fileName) {
        this.f20845z.obtainMessage(5, fileName).sendToTarget();
    }

    /* renamed from: N9 */
    public void m24449N9() {
        if (this.f20838s != null) {
            return;
        }
        SimpleWebServer simpleWebServer = new SimpleWebServer(CommonUtil.m24461d(this.f20840u), this.f20841v, this.f20842w, this, this.f20843x, this.f20840u);
        this.f20838s = simpleWebServer;
        if (simpleWebServer.m24368j()) {
            return;
        }
        try {
            this.f20838s.m24424R();
        } catch (IOException e11) {
            e11.printStackTrace();
            this.f20828i.setText("创建服务失败");
        } catch (Exception e12) {
            C6335d.m22919d().mo22907e("server", e12.toString());
            e12.printStackTrace();
        }
    }

    @Override // com.chaoxing.bookshelf.wifi.InterfaceC6683a
    /* renamed from: Q8 */
    public void mo24451Q8() {
        this.f20838s.m24414H();
        this.f20838s = null;
    }

    @Override // com.chaoxing.bookshelf.wifi.InterfaceC6683a
    /* renamed from: X3 */
    public void mo24452X3(int port) {
        this.f20845z.obtainMessage(0, Integer.valueOf(port)).sendToTarget();
    }

    @Override // com.chaoxing.bookshelf.wifi.InterfaceC6683a
    /* renamed from: c4 */
    public void mo24453c4(long existLength, long totalLength) {
        this.f20845z.obtainMessage(4, (int) existLength, (int) totalLength).sendToTarget();
    }

    @Override // com.chaoxing.bookshelf.wifi.InterfaceC6683a
    /* renamed from: f5 */
    public void mo24454f5() {
        this.f20845z.sendEmptyMessage(1);
    }

    @Override // com.chaoxing.bookshelf.wifi.InterfaceC6683a
    /* renamed from: o6 */
    public void mo24455o6(String fileName) {
        this.f20845z.obtainMessage(3, fileName).sendToTarget();
    }

    @Override // com.chaoxing.bookshelf.wifi.InterfaceC6683a
    /* renamed from: q2 */
    public void mo24456q2(String fileName) {
        this.f20845z.obtainMessage(6, fileName).sendToTarget();
    }

    @Override // com.chaoxing.bookshelf.wifi.InterfaceC6683a
    /* renamed from: w5 */
    public void mo24457w5(long totalLength) {
        this.f20845z.sendEmptyMessage(2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C25727R.id.btnBack) {
            getActivity().finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f20841v = new C6619i(requireContext());
        this.f20842w = new SqliteBookDao(requireContext());
        this.f20844y = new C38876c(this);
        this.f20840u = getActivity();
        IntentFilter intentFilter = new IntentFilter();
        this.f20837r = intentFilter;
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        LocalBroadcastManager.getInstance(this.f20840u).registerReceiver(this.f20839t, this.f20837r);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C25727R.layout.wifi_send_fragment, (ViewGroup) null);
        m24440L9(viewInflate);
        m24447K9();
        m24441M9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onDestroy() throws InterruptedException {
        super.onDestroy();
        SimpleWebServer simpleWebServer = this.f20838s;
        if (simpleWebServer != null) {
            simpleWebServer.m24374s();
            this.f20838s = null;
        }
        LocalBroadcastManager.getInstance(this.f20840u).unregisterReceiver(this.f20839t);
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

    @Override // com.chaoxing.bookshelf.wifi.InterfaceC6683a
    /* renamed from: P5 */
    public void mo24450P5() {
    }
}
