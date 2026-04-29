package com.chaoxing.beacon;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelUuid;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.alibaba.fastjson.AbstractC3746g;
import com.iflytek.cloud.SpeechConstant;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BluetoothScanner implements LifecycleOwner {

    /* renamed from: n */
    public static final String f20057n = "BluetoothScanner";

    /* renamed from: o */
    public static final int f20058o = 10;

    /* renamed from: p */
    public static final int f20059p = 10;

    /* renamed from: q */
    public static final int f20060q = 3;

    /* renamed from: r */
    public static final int f20061r = 13;

    /* renamed from: a */
    public final LifecycleRegistry f20062a;

    /* renamed from: b */
    public int f20063b;

    /* renamed from: c */
    public final Context f20064c;

    /* renamed from: d */
    public boolean f20065d;

    /* renamed from: e */
    public boolean f20066e;

    /* renamed from: f */
    public ExecutorService f20067f;

    /* renamed from: g */
    public final Handler f20068g;

    /* renamed from: h */
    public final List<BluetoothDeviceEntity> f20069h;

    /* renamed from: i */
    public InterfaceC6534i f20070i;

    /* renamed from: j */
    public int f20071j;

    /* renamed from: k */
    public final HashMap<String, BluetoothDevices> f20072k;

    /* renamed from: l */
    public final ScanCallback f20073l;

    /* renamed from: m */
    public final Runnable f20074m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.beacon.BluetoothScanner$a */
    public class C6522a extends ScanCallback {
        public C6522a() {
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onBatchScanResults(List<ScanResult> list) {
            super.onBatchScanResults(list);
            Log.i("cx_blue_tooth_scan", "onBatchScanResults");
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int i11) {
            super.onScanFailed(i11);
            Log.i("cx_blue_tooth_scan", "onScanFailed" + i11);
            BluetoothScanner bluetoothScanner = BluetoothScanner.this;
            if (bluetoothScanner.m23656u(bluetoothScanner.f20070i)) {
                if (BluetoothScanner.this.f20071j == 0) {
                    BluetoothScanner.this.f20070i.mo23699a(BluetoothScanner.this.f20069h);
                    return;
                }
                if (BluetoothScanner.this.f20071j == 1) {
                    BluetoothScanner.this.f20070i.mo23700b(false, "", "");
                } else if (BluetoothScanner.this.f20071j == 2) {
                    String[] strArrM23653r = BluetoothScanner.this.m23653r();
                    BluetoothScanner.this.f20070i.mo23700b(false, strArrM23653r[0], strArrM23653r[1]);
                }
            }
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int i11, final ScanResult scanResult) {
            super.onScanResult(i11, scanResult);
            Log.i("cx_blue_tooth_scan", "onScanResult");
            if (!BluetoothScanner.this.f20066e) {
                if (BluetoothScanner.this.f20071j == 0) {
                    BluetoothScanner.this.f20067f.execute(new Runnable() { // from class: com.chaoxing.beacon.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            BluetoothScanner.this.m23654s(scanResult);
                        }
                    });
                    if (BluetoothScanner.this.f20065d && BluetoothScanner.this.f20063b >= 3) {
                        if (!C6532g.m23695a(BluetoothScanner.this.f20069h)) {
                            BluetoothScanner bluetoothScanner = BluetoothScanner.this;
                            if (bluetoothScanner.m23656u(bluetoothScanner.f20070i)) {
                                BluetoothScanner.this.f20070i.mo23699a(BluetoothScanner.this.f20069h);
                            }
                            BluetoothScanner.this.m23660y();
                            return;
                        }
                        if (BluetoothScanner.this.f20063b >= 10) {
                            BluetoothScanner bluetoothScanner2 = BluetoothScanner.this;
                            if (bluetoothScanner2.m23656u(bluetoothScanner2.f20070i)) {
                                BluetoothScanner.this.f20070i.mo23699a(BluetoothScanner.this.f20069h);
                            }
                            BluetoothScanner.this.m23660y();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (BluetoothScanner.this.f20071j == 1) {
                    boolean zM23651p = BluetoothScanner.this.m23651p(scanResult);
                    BluetoothScanner bluetoothScanner3 = BluetoothScanner.this;
                    if (bluetoothScanner3.m23656u(bluetoothScanner3.f20070i) && zM23651p) {
                        BluetoothScanner.this.m23660y();
                        BluetoothScanner.this.f20070i.mo23700b(true, "", "");
                        return;
                    }
                    BluetoothScanner bluetoothScanner4 = BluetoothScanner.this;
                    if (bluetoothScanner4.m23656u(bluetoothScanner4.f20070i) && BluetoothScanner.this.f20063b >= 10) {
                        BluetoothScanner.this.m23660y();
                        BluetoothScanner.this.f20070i.mo23700b(false, "", "");
                        return;
                    }
                    return;
                }
                if (BluetoothScanner.this.f20071j == 2) {
                    BluetoothScanner.this.f20067f.execute(new Runnable() { // from class: com.chaoxing.beacon.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            BluetoothScanner.this.m23654s(scanResult);
                        }
                    });
                    String[] strArrM23650o = BluetoothScanner.this.m23650o(scanResult);
                    BluetoothScanner bluetoothScanner5 = BluetoothScanner.this;
                    if (bluetoothScanner5.m23656u(bluetoothScanner5.f20070i) && !TextUtils.isEmpty(strArrM23650o[0])) {
                        BluetoothScanner.this.m23660y();
                        BluetoothScanner.this.f20070i.mo23700b(true, strArrM23650o[0], strArrM23650o[1]);
                        return;
                    }
                    BluetoothScanner bluetoothScanner6 = BluetoothScanner.this;
                    if (bluetoothScanner6.m23656u(bluetoothScanner6.f20070i) && BluetoothScanner.this.f20063b >= 10) {
                        String[] strArrM23653r = BluetoothScanner.this.m23653r();
                        BluetoothScanner.this.m23660y();
                        BluetoothScanner.this.f20070i.mo23700b(false, strArrM23653r[0], strArrM23653r[1]);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.beacon.BluetoothScanner$b */
    public class RunnableC6523b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC6523b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            BluetoothScanner.m23644i(BluetoothScanner.this);
            Log.i("cx_blue_tooth_scan", BluetoothScanner.this.f20063b + "秒");
            BluetoothScanner.this.f20068g.postDelayed(this, 1000L);
            if (!BluetoothScanner.this.f20066e && BluetoothScanner.this.f20063b >= 13) {
                BluetoothScanner bluetoothScanner = BluetoothScanner.this;
                if (bluetoothScanner.m23656u(bluetoothScanner.f20070i)) {
                    Log.i("cx_blue_tooth_scan", BluetoothScanner.this.f20063b + "秒 error end");
                    if (BluetoothScanner.this.f20071j == 2) {
                        String[] strArrM23653r = BluetoothScanner.this.m23653r();
                        BluetoothScanner.this.f20070i.mo23700b(false, strArrM23653r[0], strArrM23653r[1]);
                    } else if (BluetoothScanner.this.f20071j == 1) {
                        BluetoothScanner.this.f20070i.mo23700b(false, "", "");
                    } else {
                        BluetoothScanner.this.f20070i.mo23699a(BluetoothScanner.this.f20069h);
                    }
                    BluetoothScanner.this.m23660y();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: o */
    public final String[] m23650o(ScanResult scanResult) {
        BluetoothDevices bluetoothDevices;
        String[] strArr = {"", ""};
        if (m23656u(scanResult.getDevice()) && (bluetoothDevices = this.f20072k.get(scanResult.getDevice().getAddress())) != null) {
            strArr[0] = bluetoothDevices.getName();
            strArr[1] = bluetoothDevices.getMacAddress();
        }
        return strArr;
    }

    /* renamed from: r */
    public final String[] m23653r() {
        BluetoothDeviceEntity bluetoothDeviceEntity;
        String[] strArr = {"", ""};
        if (!C6532g.m23695a(this.f20069h) && (bluetoothDeviceEntity = this.f20069h.get(0)) != null) {
            strArr[0] = bluetoothDeviceEntity.getName();
            strArr[1] = bluetoothDeviceEntity.getMacAddress();
        }
        return strArr;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: y */
    public void m23660y() {
        BluetoothLeScanner bluetoothLeScanner;
        this.f20066e = true;
        this.f20063b = 0;
        this.f20069h.clear();
        this.f20062a.markState(Lifecycle.State.RESUMED);
        BluetoothManager bluetoothManager = (BluetoothManager) this.f20064c.getSystemService(SpeechConstant.BLUETOOTH);
        if (bluetoothManager != null && bluetoothManager.getAdapter() != null && (bluetoothLeScanner = bluetoothManager.getAdapter().getBluetoothLeScanner()) != null) {
            bluetoothLeScanner.stopScan(this.f20073l);
        }
        ExecutorService executorService = this.f20067f;
        if (executorService != null) {
            executorService.shutdown();
        }
        this.f20068g.removeCallbacks(this.f20074m);
        this.f20068g.removeCallbacksAndMessages(null);
    }

    /* renamed from: i */
    public static /* synthetic */ int m23644i(BluetoothScanner bluetoothScanner) {
        int i11 = bluetoothScanner.f20063b;
        bluetoothScanner.f20063b = i11 + 1;
        return i11;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f20062a;
    }

    /* renamed from: u */
    public final boolean m23656u(Object obj) {
        return obj != null;
    }

    /* renamed from: v */
    public void m23657v(InterfaceC6534i interfaceC6534i) {
        this.f20070i = interfaceC6534i;
    }

    /* renamed from: w */
    public void m23658w(boolean z11) {
        this.f20065d = z11;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: x */
    public void m23659x(String str, InterfaceC6534i interfaceC6534i) {
        BluetoothLeScanner bluetoothLeScanner;
        this.f20062a.markState(Lifecycle.State.RESUMED);
        m23655t(str);
        this.f20066e = false;
        m23658w(true);
        m23657v(interfaceC6534i);
        this.f20067f = Executors.newFixedThreadPool(10);
        BluetoothManager bluetoothManager = (BluetoothManager) this.f20064c.getSystemService(SpeechConstant.BLUETOOTH);
        if (bluetoothManager != null && bluetoothManager.getAdapter() != null && (bluetoothLeScanner = bluetoothManager.getAdapter().getBluetoothLeScanner()) != null) {
            ArrayList arrayList = new ArrayList();
            ScanFilter scanFilterBuild = new ScanFilter.Builder().setServiceData(ParcelUuid.fromString("00001802-0000-1000-8000-00805f9b34fb"), null).build();
            ScanFilter scanFilterBuild2 = new ScanFilter.Builder().setServiceData(ParcelUuid.fromString("0000fff0-0000-1000-8000-00805f9b34fb"), null).build();
            ScanFilter scanFilterBuild3 = new ScanFilter.Builder().setServiceData(ParcelUuid.fromString("0000fff1-0000-1000-8000-00805f9b34fb"), null).build();
            ScanFilter scanFilterBuild4 = new ScanFilter.Builder().setServiceData(ParcelUuid.fromString("0000fda5-0000-1000-8000-00805f9b34fb"), null).build();
            ScanFilter scanFilterBuild5 = new ScanFilter.Builder().setServiceData(ParcelUuid.fromString("0000ab81-0000-1000-8000-00805f9b34fb"), null).build();
            ScanFilter scanFilterBuild6 = new ScanFilter.Builder().setServiceData(ParcelUuid.fromString("0000ffe1-0000-1000-8000-00805f9b34fb"), null).build();
            ScanFilter scanFilterBuild7 = new ScanFilter.Builder().setServiceData(ParcelUuid.fromString("0000ffd1-0000-1000-8000-00805f9b34fb"), null).build();
            arrayList.add(scanFilterBuild);
            arrayList.add(scanFilterBuild2);
            arrayList.add(scanFilterBuild3);
            arrayList.add(scanFilterBuild4);
            arrayList.add(scanFilterBuild5);
            arrayList.add(scanFilterBuild6);
            arrayList.add(scanFilterBuild7);
            ScanSettings.Builder scanMode = new ScanSettings.Builder().setScanMode(2);
            scanMode.setReportDelay(0L);
            bluetoothLeScanner.startScan(arrayList, scanMode.build(), this.f20073l);
        }
        this.f20068g.post(this.f20074m);
    }

    @SuppressLint({"RestrictedApi"})
    public BluetoothScanner(Context context) {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f20062a = lifecycleRegistry;
        this.f20063b = 0;
        this.f20068g = new Handler(Looper.getMainLooper());
        this.f20069h = new ArrayList();
        this.f20072k = new HashMap<>();
        this.f20073l = new C6522a();
        this.f20074m = new RunnableC6523b();
        this.f20064c = context;
        lifecycleRegistry.markState(Lifecycle.State.CREATED);
        lifecycleRegistry.addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.beacon.BluetoothScanner.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    lifecycleOwner.getLifecycle().removeObserver(this);
                    BluetoothScanner.this.m23652q();
                }
            }
        });
    }

    /* renamed from: p */
    public final boolean m23651p(ScanResult scanResult) {
        if (!m23656u(scanResult.getDevice()) || this.f20072k.get(scanResult.getDevice().getAddress()) == null) {
            return false;
        }
        return true;
    }

    /* renamed from: q */
    public void m23652q() {
        m23660y();
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: s */
    public final void m23654s(ScanResult scanResult) {
        if (m23656u(scanResult)) {
            BluetoothDevice device = scanResult.getDevice();
            if (m23656u(device) && !TextUtils.isEmpty(device.getName()) && !device.getName().equalsIgnoreCase("N/A")) {
                BluetoothDeviceEntity bluetoothDeviceEntity = new BluetoothDeviceEntity();
                bluetoothDeviceEntity.setName(device.getName());
                bluetoothDeviceEntity.setMacAddress(device.getAddress());
                if (!this.f20069h.contains(bluetoothDeviceEntity)) {
                    this.f20069h.add(bluetoothDeviceEntity);
                }
            }
        }
    }

    /* renamed from: t */
    public final void m23655t(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                BluetoothSignEntity bluetoothSignEntity = (BluetoothSignEntity) AbstractC3746g.parseObject(str, BluetoothSignEntity.class);
                if (m23656u(bluetoothSignEntity)) {
                    int type = bluetoothSignEntity.getType();
                    this.f20071j = type;
                    if (type == 1 || type == 2) {
                        this.f20072k.clear();
                        for (BluetoothDevices bluetoothDevices : bluetoothSignEntity.getData()) {
                            this.f20072k.put(bluetoothDevices.getMacAddress(), bluetoothDevices);
                        }
                    }
                }
            } catch (Exception e11) {
                Log.e(f20057n, Log.getStackTraceString(e11));
            }
        }
    }
}
