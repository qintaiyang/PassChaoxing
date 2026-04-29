package com.chaoxing.booktransfer;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.location.LocationManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.document.Book;
import com.fanzhou.C25727R;
import com.iflytek.cloud.ErrorCode;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.Vector;
import p20.C38876c;
import p584ft.C33146f;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class WifiSendActivity extends DefaultActivity {

    /* renamed from: m */
    public static final String f20863m = "WifiSendActivity";

    /* renamed from: a */
    public Context f20864a;

    /* renamed from: b */
    public LinearLayout f20865b;

    /* renamed from: c */
    public LinearLayout f20866c;

    /* renamed from: d */
    public TextView f20867d;

    /* renamed from: e */
    public ProgressBar f20868e;

    /* renamed from: f */
    public TextView f20869f;

    /* renamed from: g */
    public LinearLayout f20870g;

    /* renamed from: h */
    public ListView f20871h;

    /* renamed from: i */
    public Book f20872i;

    /* renamed from: j */
    public WifiManager f20873j;

    /* renamed from: k */
    public List<C6702f> f20874k;

    /* renamed from: l */
    public Handler f20875l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.booktransfer.WifiSendActivity$a */
    public class HandlerC6687a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC6687a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 == 3) {
                WifiSendActivity.this.m24497w5();
            } else if (i11 == 4) {
                WifiSendActivity.this.f20869f.setText(C25727R.string.search_wifi);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.booktransfer.WifiSendActivity$b */
    public class ViewOnTouchListenerC6688b implements View.OnTouchListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.booktransfer.WifiSendActivity$b$a */
        public class a extends TimerTask {
            public a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                WifiSendActivity.this.finish();
            }
        }

        public ViewOnTouchListenerC6688b() {
        }

        /* renamed from: a */
        public final boolean m24499a(float x11, float y11, View view) {
            if (x11 > view.getLeft() && x11 < view.getRight() && y11 > view.getTop() && y11 < view.getBottom()) {
                return true;
            }
            return false;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            int id2 = v11.getId();
            if ((event.getAction() & 255) == 1 && id2 == C25727R.id.ll_bs) {
                boolean zM24499a = m24499a(event.getX(), event.getY(), WifiSendActivity.this.f20866c);
                C6335d.m22919d().mo22905d(WifiSendActivity.f20863m, "notColseFileSendWidow:" + zM24499a);
                if (!zM24499a) {
                    a aVar = new a();
                    Timer timer = new Timer();
                    m24500b();
                    timer.schedule(aVar, 450L);
                }
            }
            return true;
        }

        /* renamed from: b */
        public final void m24500b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.booktransfer.WifiSendActivity$c */
    public class C6689c extends TimerTask {
        public C6689c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            WifiSendActivity.this.m24498x5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.booktransfer.WifiSendActivity$d */
    public class C6690d extends TimerTask {
        public C6690d() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() throws Throwable {
            WifiSendActivity.this.m24496v5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.booktransfer.WifiSendActivity$e */
    public class C6691e extends TimerTask {
        final /* synthetic */ ServerSocket val$ss;

        public C6691e(final ServerSocket val$ss) {
            this.val$ss = val$ss;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() throws IOException {
            try {
                this.val$ss.close();
                WifiSendActivity.this.f20875l.sendEmptyMessage(3);
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.booktransfer.WifiSendActivity$f */
    public class RunnableC6692f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Socket val$socket;

        public RunnableC6692f(final Socket val$socket) {
            this.val$socket = val$socket;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            WifiSendActivity.this.m24491i5(this.val$socket);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.booktransfer.WifiSendActivity$g */
    public class C6693g implements AdapterView.OnItemClickListener {
        public C6693g() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            WifiSendActivity wifiSendActivity = WifiSendActivity.this;
            wifiSendActivity.m24493l5((C6702f) wifiSendActivity.f20874k.get(position));
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.booktransfer.WifiSendActivity$h */
    public class DialogInterfaceOnClickListenerC6694h implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC6694h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.cancel();
            WifiSendActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.booktransfer.WifiSendActivity$i */
    public class DialogInterfaceOnClickListenerC6695i implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC6695i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialoginterface, int which) {
            if (Build.VERSION.SDK_INT >= 29) {
                WifiSendActivity.this.startActivityForResult(new Intent("android.settings.panel.action.WIFI"), 65281);
            } else {
                WifiSendActivity.this.f20873j.setWifiEnabled(true);
                WifiSendActivity.this.m24494n5(ErrorCode.MSP_ERROR_HTTP_BASE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.booktransfer.WifiSendActivity$j */
    public class C6696j extends BaseAdapter {
        public C6696j() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return WifiSendActivity.this.f20874k.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return WifiSendActivity.this.f20874k.get(position);
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = WifiSendActivity.this.getLayoutInflater().inflate(C25727R.layout.file_send_item, (ViewGroup) null);
            }
            TextView textView = (TextView) convertView.findViewById(C25727R.id.tv_item);
            C6335d.m22919d().mo22905d(WifiSendActivity.f20863m, "wifiDev:" + WifiSendActivity.this.f20874k.get(position));
            textView.setText(((C6702f) WifiSendActivity.this.f20874k.get(position)).m24507c());
            return convertView;
        }
    }

    /* renamed from: i5 */
    public final void m24491i5(Socket socket) throws Throwable {
        DataInputStream dataInputStream;
        DataInputStream dataInputStream2 = null;
        try {
            try {
                try {
                    dataInputStream = new DataInputStream(socket.getInputStream());
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            } catch (IOException e12) {
                e = e12;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.f20874k.add(new C6702f(dataInputStream.readUTF(), socket.getInetAddress()));
            dataInputStream.close();
        } catch (IOException e13) {
            e = e13;
            dataInputStream2 = dataInputStream;
            e.printStackTrace();
            if (dataInputStream2 != null) {
                dataInputStream2.close();
            }
        } catch (Throwable th3) {
            th = th3;
            dataInputStream2 = dataInputStream;
            if (dataInputStream2 != null) {
                try {
                    dataInputStream2.close();
                } catch (IOException e14) {
                    e14.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* renamed from: q5 */
    private void m24488q5() {
        this.f20867d = (TextView) findViewById(C25727R.id.book_on_send);
        this.f20868e = (ProgressBar) findViewById(C25727R.id.wifi_pro);
        this.f20869f = (TextView) findViewById(C25727R.id.wifi_status);
        this.f20870g = (LinearLayout) findViewById(C25727R.id.wifi_tip);
        this.f20871h = (ListView) findViewById(C25727R.id.wifi_list);
        this.f20865b = (LinearLayout) findViewById(C25727R.id.ll_bs);
        this.f20866c = (LinearLayout) findViewById(C25727R.id.ll_booksend);
    }

    /* renamed from: s5 */
    private boolean m24489s5() {
        return Build.VERSION.SDK_INT >= 28;
    }

    /* renamed from: t5 */
    public static boolean m24490t5(Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        if (locationManager != null) {
            return locationManager.isProviderEnabled("gps");
        }
        return false;
    }

    /* renamed from: n5 */
    public final void m24494n5(int waitTime) {
        this.f20874k = new Vector();
        this.f20875l.sendEmptyMessage(4);
        long j11 = waitTime;
        new Timer().schedule(new C6689c(), j11);
        new Timer().schedule(new C6690d(), j11);
    }

    /* renamed from: x5 */
    public final void m24498x5() {
        try {
            ServerSocket serverSocket = new ServerSocket(InterfaceC6698b.f20889i);
            new Timer().schedule(new C6691e(serverSocket), 8000L);
            while (true) {
                new Thread(new RunnableC6692f(serverSocket.accept())).start();
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Q4 */
    public static /* synthetic */ void m24476Q4(WifiSendActivity wifiSendActivity, Boolean bool) {
        wifiSendActivity.getClass();
        if (!bool.booleanValue()) {
            C6518a.m23605j(wifiSendActivity, C25727R.string.fz_permission_locaiton).m23623s();
            wifiSendActivity.finish();
        }
    }

    /* renamed from: j5 */
    public final void m24492j5() {
        if (m24489s5()) {
            if (!m24490t5(this)) {
                C6518a.m23605j(this, C25727R.string.fz_gps).m23623s();
                finish();
            } else {
                new C38876c(this).m158743q("android.permission.ACCESS_COARSE_LOCATION").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.booktransfer.g
                    @Override // r40.InterfaceC39432g
                    public final void accept(Object obj) {
                        WifiSendActivity.m24476Q4(this.f20910a, (Boolean) obj);
                    }
                });
            }
        }
    }

    /* renamed from: l5 */
    public final void m24493l5(C6702f wifiBean) {
        C6335d.m22919d().mo22905d(f20863m, "userName:" + wifiBean.m24507c());
        new Thread(new C6700d(new InetSocketAddress(wifiBean.m24506b(), InterfaceC6698b.f20888h), this.f20872i, getApplicationContext())).start();
        finish();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        this.f20864a = this;
        setContentView(C25727R.layout.activity_wifi_send_file);
        m24488q5();
        m24492j5();
        this.f20872i = (Book) getIntent().getExtras().getSerializable(C6606a.f20459a);
        this.f20867d.setText(String.format(this.f20867d.getText().toString(), this.f20872i.title));
        this.f20875l = new HandlerC6687a();
        this.f20865b.setOnTouchListener(new ViewOnTouchListenerC6688b());
        m24495u5();
    }

    /* renamed from: u5 */
    public final boolean m24495u5() {
        WifiManager wifiManager = (WifiManager) getApplicationContext().getSystemService("wifi");
        this.f20873j = wifiManager;
        if (!wifiManager.isWifiEnabled()) {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(this).setTitle(C25727R.string.info).setCancelable(false).setMessage(C25727R.string.wifi_not_open).setPositiveButton(R.string.yes, new DialogInterfaceOnClickListenerC6695i()).setNegativeButton(R.string.cancel, new DialogInterfaceOnClickListenerC6694h()).create();
            alertDialogCreate.show();
            C6778g.m24682d().m24683a(alertDialogCreate);
            return true;
        }
        m24494n5(100);
        return true;
    }

    /* renamed from: v5 */
    public final void m24496v5() throws Throwable {
        InetAddress byName;
        MulticastSocket multicastSocket;
        C6335d.m22919d().mo22905d(f20863m, "sendNetBroadcast....");
        String strM134598b = C33146f.m134598b(this.f20873j.getDhcpInfo().ipAddress);
        MulticastSocket multicastSocket2 = null;
        try {
            byName = InetAddress.getByName(InterfaceC6698b.f20899s);
            try {
                try {
                    multicastSocket = new MulticastSocket(InterfaceC6698b.f20900t);
                } catch (IOException e11) {
                    e = e11;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                multicastSocket.joinGroup(byName);
                multicastSocket.send(new DatagramPacket(strM134598b.getBytes(), strM134598b.length(), byName, InterfaceC6698b.f20900t));
                try {
                    multicastSocket.leaveGroup(byName);
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
                multicastSocket.close();
            } catch (IOException e13) {
                e = e13;
                multicastSocket2 = multicastSocket;
                e.printStackTrace();
                if (multicastSocket2 != null) {
                    try {
                        multicastSocket2.leaveGroup(byName);
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                    multicastSocket2.close();
                }
            } catch (Throwable th3) {
                th = th3;
                multicastSocket2 = multicastSocket;
                if (multicastSocket2 != null) {
                    try {
                        multicastSocket2.leaveGroup(byName);
                    } catch (IOException e15) {
                        e15.printStackTrace();
                    }
                    multicastSocket2.close();
                }
                throw th;
            }
        } catch (IOException e16) {
            e = e16;
            byName = null;
        } catch (Throwable th4) {
            th = th4;
            byName = null;
        }
    }

    /* renamed from: w5 */
    public final void m24497w5() {
        C6335d.m22919d().mo22905d(f20863m, "showWifiDevList()");
        List<C6702f> list = this.f20874k;
        if (list != null && !list.isEmpty()) {
            C6335d.m22919d().mo22905d(f20863m, "wifiCount:" + this.f20874k.size());
            this.f20870g.setVisibility(8);
            this.f20871h.setVisibility(0);
            this.f20871h.setAdapter((ListAdapter) new C6696j());
            this.f20871h.setOnItemClickListener(new C6693g());
            return;
        }
        this.f20868e.setVisibility(4);
        this.f20869f.setText(C25727R.string.wifi_dev_not_found);
    }
}
