package com.chaoxing.mobile.webapp;

import android.annotation.TargetApi;
import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import com.alipay.sdk.widget.C4504d;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.downloadcenter.download.C12049g;
import com.chaoxing.mobile.downloadcenter.download.DownloadState;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e;
import com.chaoxing.mobile.webapp.ExecutorData;
import com.chaoxing.mobile.webapp.RunCmdHandler;
import com.fanzhou.util.C26104j;
import com.iflytek.cloud.SpeechConstant;
import com.landicorp.android.band.LDBandControllerProxy;
import com.landicorp.android.band.interfaces.BandBtStateListener;
import com.landicorp.robert.comm.api.DeviceInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p823op.C38269a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LakalaBandManager {

    /* renamed from: n */
    public static final String f84409n = "LakalaBandManager";

    /* renamed from: o */
    public static final String f84410o = "handerThread";

    /* renamed from: p */
    public static final int f84411p = 65280;

    /* renamed from: q */
    public static LakalaBandManager f84412q;

    /* renamed from: a */
    public LDBandControllerProxy f84413a;

    /* renamed from: b */
    public RunCmdHandler f84414b;

    /* renamed from: c */
    public Context f84415c;

    /* renamed from: e */
    public DeviceInfo f84417e;

    /* renamed from: g */
    public C12049g f84419g;

    /* renamed from: h */
    public DownloadTask f84420h;

    /* renamed from: m */
    public InterfaceC22858g f84425m;

    /* renamed from: d */
    public Cmd f84416d = new Cmd();

    /* renamed from: f */
    public List<String> f84418f = new ArrayList();

    /* renamed from: i */
    public String f84421i = "";

    /* renamed from: j */
    public RunCmdHandler.InterfaceC22870d f84422j = new C22855d();

    /* renamed from: k */
    public BandBtStateListener f84423k = new C22856e();

    /* renamed from: l */
    @RequiresApi(api = 18)
    public BluetoothAdapter.LeScanCallback f84424l = new C22857f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DownloadResult implements Parcelable {
        public static final Parcelable.Creator<DownloadResult> CREATOR = new C22851a();
        public long finishedSize;
        public int speed;
        public int status;
        public long totalSize;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.LakalaBandManager$DownloadResult$a */
        public class C22851a implements Parcelable.Creator<DownloadResult> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public DownloadResult createFromParcel(Parcel in2) {
                return new DownloadResult(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public DownloadResult[] newArray(int size) {
                return new DownloadResult[size];
            }
        }

        public DownloadResult() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public DownloadResult(Parcel in2) {
            this.finishedSize = in2.readLong();
            this.totalSize = in2.readLong();
            this.speed = in2.readInt();
            this.status = in2.readInt();
        }

        public void clear() {
            this.finishedSize = 0L;
            this.totalSize = 0L;
            this.speed = 0;
            this.status = 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeLong(this.finishedSize);
            dest.writeLong(this.totalSize);
            dest.writeInt(this.speed);
            dest.writeInt(this.status);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.LakalaBandManager$a */
    public class C22852a implements InterfaceC12047e {

        /* renamed from: a */
        public final /* synthetic */ String f84426a;

        /* renamed from: b */
        public final /* synthetic */ DownloadResult f84427b;

        /* renamed from: c */
        public final /* synthetic */ ExecutorData f84428c;

        public C22852a(final String val$id, final DownloadResult val$downloadResult, final ExecutorData val$data) {
            this.f84426a = val$id;
            this.f84427b = val$downloadResult;
            this.f84428c = val$data;
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: a */
        public void mo733a(String downloadId) {
            if (LakalaBandManager.this.f84425m == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                if (this.f84426a.equals(downloadId)) {
                    this.f84427b.clear();
                    jSONObject.put("cmd", this.f84428c.getCmd());
                    jSONObject.put("result", 1);
                    this.f84427b.status = 1;
                    jSONObject.put("data", C41243d.m166798a().m107913D(this.f84427b));
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            LakalaBandManager.this.f84425m.mo91810b(jSONObject.toString());
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: d */
        public void mo736d(long finishedSize, long totalSize, int speed, String downloadId) {
            if (LakalaBandManager.this.f84425m == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                if (this.f84426a.equals(downloadId)) {
                    this.f84427b.clear();
                    jSONObject.put("cmd", this.f84428c.getCmd());
                    jSONObject.put("result", 1);
                    DownloadResult downloadResult = this.f84427b;
                    downloadResult.finishedSize = finishedSize;
                    downloadResult.totalSize = totalSize;
                    downloadResult.speed = speed;
                    downloadResult.status = 2;
                    jSONObject.put("data", C41243d.m166798a().m107913D(this.f84427b));
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            LakalaBandManager.this.f84425m.mo91810b(jSONObject.toString());
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: e */
        public void mo737e(String filepath, String downloadId) {
            if (LakalaBandManager.this.f84425m == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                if (this.f84426a.equals(downloadId)) {
                    this.f84427b.clear();
                    jSONObject.put("cmd", this.f84428c.getCmd());
                    jSONObject.put("result", 1);
                    this.f84427b.status = 4;
                    jSONObject.put("data", C41243d.m166798a().m107913D(this.f84427b));
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            LakalaBandManager.this.f84425m.mo91810b(jSONObject.toString());
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: f */
        public void mo738f(String downloadId) {
            if (LakalaBandManager.this.f84425m == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                if (this.f84426a.equals(downloadId)) {
                    this.f84427b.clear();
                    jSONObject.put("cmd", this.f84428c.getCmd());
                    jSONObject.put("result", 1);
                    this.f84427b.status = 3;
                    jSONObject.put("data", C41243d.m166798a().m107913D(this.f84427b));
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            LakalaBandManager.this.f84425m.mo91810b(jSONObject.toString());
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: b */
        public void mo734b(String id2) {
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: c */
        public void mo735c(String id2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.LakalaBandManager$b */
    public class DialogInterfaceOnClickListenerC22853b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC22853b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (LakalaBandManager.this.f84420h == null || LakalaBandManager.this.f84419g == null) {
                return;
            }
            LakalaBandManager.this.f84419g.m46453x(LakalaBandManager.this.f84420h);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.LakalaBandManager$c */
    public class RunnableC22854c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ BluetoothAdapter val$bluetoothAdapter;

        public RunnableC22854c(final BluetoothAdapter val$bluetoothAdapter) {
            this.val$bluetoothAdapter = val$bluetoothAdapter;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (Build.VERSION.SDK_INT >= 29 && ContextCompat.checkSelfPermission(LakalaBandManager.this.f84415c, "android.permission.ACCESS_FINE_LOCATION") != 0) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                this.val$bluetoothAdapter.stopLeScan(LakalaBandManager.this.f84424l);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.LakalaBandManager$d */
    public class C22855d implements RunCmdHandler.InterfaceC22870d {
        public C22855d() {
        }

        @Override // com.chaoxing.mobile.webapp.RunCmdHandler.InterfaceC22870d
        /* renamed from: a */
        public void mo91808a(String json) {
            if (LakalaBandManager.this.f84425m != null) {
                LakalaBandManager.this.f84425m.mo91810b(json);
            }
        }

        @Override // com.chaoxing.mobile.webapp.RunCmdHandler.InterfaceC22870d
        public void onDisconnect() {
            LakalaBandManager lakalaBandManager = LakalaBandManager.this;
            if (lakalaBandManager.m91793m(lakalaBandManager.f84417e)) {
                return;
            }
            LakalaBandManager lakalaBandManager2 = LakalaBandManager.this;
            lakalaBandManager2.m91796p(lakalaBandManager2.f84417e.getIdentifier());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.LakalaBandManager$e */
    public class C22856e implements BandBtStateListener {
        public C22856e() {
        }

        @Override // com.landicorp.android.band.interfaces.BandBtStateListener
        public void onBandDisconnect() {
            if (LakalaBandManager.this.f84416d.cmd == 65535) {
                LakalaBandManager.this.m91803x(65535, 1);
                return;
            }
            LakalaBandManager lakalaBandManager = LakalaBandManager.this;
            if (lakalaBandManager.m91793m(lakalaBandManager.f84417e)) {
                return;
            }
            LakalaBandManager lakalaBandManager2 = LakalaBandManager.this;
            lakalaBandManager2.m91796p(lakalaBandManager2.f84417e.getIdentifier());
        }

        @Override // com.landicorp.android.band.interfaces.BandBtStateListener
        public void onBandReconnectFail() {
            LakalaBandManager lakalaBandManager = LakalaBandManager.this;
            lakalaBandManager.m91803x(lakalaBandManager.f84416d.cmd, 0);
        }

        @Override // com.landicorp.android.band.interfaces.BandBtStateListener
        public void onBandReconnectSucc() {
            LakalaBandManager lakalaBandManager = LakalaBandManager.this;
            lakalaBandManager.m91803x(lakalaBandManager.f84416d.cmd, 1);
        }

        @Override // com.landicorp.android.band.interfaces.BandBtStateListener
        public void onConnectBandFail() {
            LakalaBandManager lakalaBandManager = LakalaBandManager.this;
            lakalaBandManager.m91803x(lakalaBandManager.f84416d.cmd, 0);
        }

        @Override // com.landicorp.android.band.interfaces.BandBtStateListener
        public void onConnectBandSucc() throws NoSuchAlgorithmException {
            if (LakalaBandManager.this.f84416d.cmd != 65535 && LakalaBandManager.this.f84416d.cmd != 65280 && LakalaBandManager.this.f84416d.cmd != 40966) {
                LakalaBandManager lakalaBandManager = LakalaBandManager.this;
                lakalaBandManager.m91804y(lakalaBandManager.f84416d.data);
                return;
            }
            if (LakalaBandManager.this.f84416d.cmd != 40966) {
                LakalaBandManager lakalaBandManager2 = LakalaBandManager.this;
                lakalaBandManager2.m91803x(lakalaBandManager2.f84416d.cmd, 1);
            } else if (LakalaBandManager.this.f84425m != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cmd", LakalaBandManager.this.f84416d.cmd);
                    jSONObject.put("result", 1);
                    jSONObject.put("restart", 1);
                    LakalaBandManager.this.f84425m.mo91810b(jSONObject.toString());
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.landicorp.android.band.interfaces.BandBtStateListener
        public void onBTSwitchOff() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.LakalaBandManager$f */
    public class C22857f implements BluetoothAdapter.LeScanCallback {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.webapp.LakalaBandManager$f$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ BluetoothDevice val$arg0;

            public a(final BluetoothDevice val$arg0) {
                this.val$arg0 = val$arg0;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LakalaBandManager.this.f84418f.add(this.val$arg0.getAddress());
                if (LakalaBandManager.this.f84425m != null) {
                    LakalaBandManager.this.f84425m.mo91811c(this.val$arg0);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C22857f() {
        }

        @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
        public void onLeScan(final BluetoothDevice arg0, int rssi, byte[] scanRecord) {
            if (LakalaBandManager.this.f84418f.contains(arg0.getAddress())) {
                return;
            }
            C6335d.m22919d().mo22907e(LakalaBandManager.f84409n, "Find one Le device = " + arg0.getAddress() + "  name = " + arg0.getName());
            if (arg0.getName() == null || TextUtils.isEmpty(LakalaBandManager.this.f84421i) || !arg0.getName().startsWith(LakalaBandManager.this.f84421i)) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new a(arg0));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.LakalaBandManager$g */
    public interface InterfaceC22858g {
        /* renamed from: a */
        void mo91809a(int cmd, int result);

        /* renamed from: b */
        void mo91810b(String data);

        /* renamed from: c */
        void mo91811c(BluetoothDevice device);
    }

    /* renamed from: u */
    public static LakalaBandManager m91789u(Context context) {
        if (f84412q == null) {
            f84412q = new LakalaBandManager(context.getApplicationContext());
        }
        return f84412q;
    }

    /* renamed from: A */
    public void m91790A(InterfaceC22858g onGetInfoListener) {
        this.f84425m = onGetInfoListener;
    }

    /* renamed from: B */
    public final void m91791B() {
        if (this.f84415c == null) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this.f84415c);
        customerDialog.m24883z(C8207R.string.comment_no_wifi_message_without_size);
        customerDialog.m24867L(C8207R.string.comment_done, new DialogInterfaceOnClickListenerC22853b());
        customerDialog.m24862G(C8207R.string.comment_cancle, null);
        customerDialog.show();
    }

    @TargetApi(18)
    /* renamed from: C */
    public final void m91792C(boolean sendResult) {
        Context context = this.f84415c;
        if (context == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 29 || ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            ((BluetoothManager) this.f84415c.getSystemService(SpeechConstant.BLUETOOTH)).getAdapter().stopLeScan(this.f84424l);
            InterfaceC22858g interfaceC22858g = this.f84425m;
            if (interfaceC22858g == null || !sendResult) {
                return;
            }
            interfaceC22858g.mo91809a(65282, 1);
        }
    }

    /* renamed from: m */
    public final boolean m91793m(DeviceInfo deviceInfo) {
        return deviceInfo == null;
    }

    /* renamed from: n */
    public final void m91794n(ExecutorData data) {
        ExecutorData.DownloadDate downloadDate = data.getDownloadDate();
        if (downloadDate == null) {
            InterfaceC22858g interfaceC22858g = this.f84425m;
            if (interfaceC22858g != null) {
                interfaceC22858g.mo91809a(data.getCmd(), 0);
                return;
            }
            return;
        }
        String absolutePath = new File(C38269a.m158002b(this.f84415c, C38269a.f141192b).getDirectory(), downloadDate.name).getAbsolutePath();
        if (this.f84425m != null) {
            boolean zExists = new File(absolutePath).exists();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("cmd", data.getCmd());
                if (zExists) {
                    jSONObject.put(C4504d.f9772z, 1);
                } else {
                    jSONObject.put(C4504d.f9772z, 0);
                }
                jSONObject.put("result", 1);
            } catch (Exception e11) {
                e11.printStackTrace();
                try {
                    jSONObject.put("result", 0);
                    jSONObject.put("msg", "检查出错");
                } catch (JSONException e12) {
                    e12.printStackTrace();
                }
            }
            this.f84425m.mo91810b(jSONObject.toString());
        }
    }

    @TargetApi(18)
    /* renamed from: o */
    public void m91795o(Activity activity, int cmd) {
        BluetoothAdapter adapter = ((BluetoothManager) activity.getSystemService(SpeechConstant.BLUETOOTH)).getAdapter();
        if (adapter == null) {
            m91803x(cmd, 0);
            C6518a.m23606k(activity, "系统版本过低").m23623s();
        } else if (adapter.isEnabled()) {
            m91803x(cmd, 1);
        } else {
            m91802w(activity, adapter);
        }
    }

    /* renamed from: q */
    public void m91797q() {
        DownloadTask downloadTask;
        this.f84414b.quit();
        this.f84415c = null;
        this.f84414b = null;
        this.f84413a = null;
        f84412q = null;
        if (this.f84419g == null || (downloadTask = this.f84420h) == null) {
            return;
        }
        if (downloadTask.getDownloadState() != DownloadState.FINISHED) {
            this.f84419g.m46448s(this.f84420h);
        }
        this.f84419g.m46452w(this.f84420h);
    }

    /* renamed from: r */
    public final void m91798r() {
        LDBandControllerProxy lDBandControllerProxy = this.f84413a;
        if (lDBandControllerProxy == null || !lDBandControllerProxy.isDeviceConnect()) {
            return;
        }
        this.f84413a.disconnectBand();
    }

    /* renamed from: t */
    public final void m91800t(int cmd, ExecutorData data) {
        RunCmdHandler runCmdHandler = this.f84414b;
        if (runCmdHandler == null) {
            return;
        }
        runCmdHandler.sendCmdMessage(cmd, data);
    }

    /* renamed from: x */
    public final void m91803x(int cmd, int result) {
        InterfaceC22858g interfaceC22858g = this.f84425m;
        if (interfaceC22858g != null) {
            interfaceC22858g.mo91809a(cmd, result);
        }
    }

    @TargetApi(18)
    /* renamed from: z */
    public final void m91805z(ExecutorData data) {
        if (this.f84415c == null) {
            return;
        }
        String bindNameTag = data.getBindNameTag();
        if (TextUtils.isEmpty(bindNameTag)) {
            return;
        }
        this.f84421i = bindNameTag;
        BluetoothAdapter adapter = ((BluetoothManager) this.f84415c.getSystemService(SpeechConstant.BLUETOOTH)).getAdapter();
        if (adapter.isEnabled()) {
            adapter.enable();
        }
        new Handler().postDelayed(new RunnableC22854c(adapter), data.getScanTime() * 1000);
        adapter.startLeScan(this.f84424l);
    }

    public LakalaBandManager(Context context) {
        this.f84415c = context;
        this.f84413a = new LDBandControllerProxy(context);
        RunCmdHandler runCmdHandler = new RunCmdHandler(context, f84410o);
        this.f84414b = runCmdHandler;
        runCmdHandler.init(this.f84413a);
        this.f84414b.setRunCmdListener(this.f84422j);
    }

    /* renamed from: p */
    public final void m91796p(String address) {
        if (TextUtils.isEmpty(address)) {
            C6518a.m23606k(this.f84415c, "服务端传递的设备地址为空!!").m23623s();
            return;
        }
        m91792C(false);
        DeviceInfo deviceInfo = new DeviceInfo();
        this.f84417e = deviceInfo;
        deviceInfo.setIdentifier(address);
        LDBandControllerProxy lDBandControllerProxy = this.f84413a;
        if (lDBandControllerProxy != null) {
            lDBandControllerProxy.connectBand(address, this.f84423k);
        }
    }

    /* renamed from: s */
    public final void m91799s(ExecutorData data) throws NoSuchAlgorithmException {
        ExecutorData.DownloadDate downloadDate = data.getDownloadDate();
        if (downloadDate != null && !TextUtils.isEmpty(downloadDate.url) && !TextUtils.isEmpty(downloadDate.name)) {
            String strM106657c = C26104j.m106657c(downloadDate.url);
            DownloadTask downloadTask = new DownloadTask();
            this.f84420h = downloadTask;
            downloadTask.setId(strM106657c);
            this.f84420h.setUrl(downloadDate.url);
            this.f84420h.setFileName(downloadDate.name);
            this.f84420h.setFilePath(C38269a.m158002b(this.f84415c, C38269a.f141192b).getDirectory().getAbsolutePath());
            this.f84420h.setCateId(-2);
            this.f84419g = C12049g.m46431n(C6759c.m24570a());
            this.f84419g.m46451v(this.f84420h, new C22852a(strM106657c, new DownloadResult(), data));
            try {
                if (!new File(new File(C38269a.m158002b(this.f84415c, C38269a.f141192b).getDirectory(), downloadDate.name).getAbsolutePath()).exists()) {
                    if (C33960f.m137142r(C6759c.m24570a())) {
                        this.f84419g.m46453x(this.f84420h);
                        return;
                    } else if (C33960f.m137136l(C6759c.m24570a())) {
                        m91791B();
                        return;
                    } else {
                        C6518a.m23606k(C6759c.m24570a(), C6759c.m24570a().getString(C8207R.string.downloadres_Network_connection_exception)).m23623s();
                        return;
                    }
                }
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        InterfaceC22858g interfaceC22858g = this.f84425m;
        if (interfaceC22858g != null) {
            interfaceC22858g.mo91809a(data.getCmd(), 0);
        }
    }

    /* renamed from: v */
    public void m91801v(int requestCode, int resultCode, Intent data, Activity activity) {
        if (requestCode == 65280) {
            if (resultCode == -1) {
                m91803x(this.f84416d.cmd, 1);
            } else {
                m91803x(this.f84416d.cmd, 0);
            }
        }
    }

    /* renamed from: w */
    public final void m91802w(Activity activity, BluetoothAdapter adapter) {
        if (!adapter.enable()) {
            activity.startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 65280);
        }
    }

    /* renamed from: y */
    public void m91804y(ExecutorData data) throws NoSuchAlgorithmException {
        int cmd = data.getCmd();
        Cmd cmd2 = this.f84416d;
        cmd2.lastCmd = cmd2.cmd;
        cmd2.cmd = cmd;
        cmd2.data = data;
        if (cmd == 65281) {
            m91805z(data);
            return;
        }
        if (cmd == 65535) {
            m91798r();
            return;
        }
        if (cmd == 65282) {
            m91792C(true);
            return;
        }
        if (cmd == 65280) {
            m91796p(data.getAddress());
            return;
        }
        if (cmd == 65286) {
            m91799s(data);
        } else if (cmd == 65287) {
            m91794n(data);
        } else {
            m91800t(cmd, data);
        }
    }
}
