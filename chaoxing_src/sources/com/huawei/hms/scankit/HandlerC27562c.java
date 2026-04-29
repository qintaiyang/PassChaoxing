package com.huawei.hms.scankit;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.hmsscankit.C27485f;
import com.huawei.hms.hmsscankit.C27486g;
import com.huawei.hms.hmsscankit.DetailRect;
import com.huawei.hms.hmsscankit.api.IRemoteDecoderCreator;
import com.huawei.hms.hmsscankit.api.IRemoteFrameDecoderDelegate;
import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.scankit.p319p.BinderC27648h4;
import com.huawei.hms.scankit.p319p.C27634g0;
import com.huawei.hms.scankit.p319p.C27662i8;
import com.huawei.hms.scankit.p319p.C27664j0;
import com.huawei.hms.scankit.p319p.C27674k0;
import com.huawei.hms.scankit.p319p.C27694m0;
import com.huawei.hms.scankit.p319p.C27718o4;
import com.huawei.hms.scankit.p319p.C27758s6;
import com.huawei.hms.scankit.p319p.C27791w3;
import com.huawei.hms.scankit.p319p.C27812y6;
import com.huawei.hms.scankit.p319p.EnumC27685l1;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.huawei.hms.scankit.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class HandlerC27562c extends Handler {

    /* renamed from: j */
    private static a f103725j;

    /* renamed from: k */
    private static long f103726k;

    /* renamed from: a */
    private final Context f103727a;

    /* renamed from: b */
    private final C27664j0 f103728b;

    /* renamed from: c */
    private final HandlerC27559a f103729c;

    /* renamed from: f */
    private Rect f103732f;

    /* renamed from: g */
    private int f103733g;

    /* renamed from: h */
    private IRemoteFrameDecoderDelegate f103734h;

    /* renamed from: i */
    private boolean f103735i;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: d */
    private boolean f103730d = true;

    /* renamed from: e */
    private int f103731e = 50;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.scankit.c$a */
    public static class a extends AsyncTask<Object, Object, Object> {

        /* renamed from: a */
        private WeakReference<HandlerC27562c> f103736a;

        /* renamed from: e */
        private List<C27674k0.a> f103740e;

        /* renamed from: f */
        private List<C27674k0.a> f103741f;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* renamed from: b */
        private boolean f103737b = true;

        /* renamed from: c */
        private boolean f103738c = false;

        /* renamed from: d */
        private int f103739d = 0;

        /* renamed from: g */
        private int f103742g = 0;

        /* renamed from: h */
        private int f103743h = 0;

        /* renamed from: b */
        public void m110919b(int i11) {
            this.f103743h = i11;
            HandlerC27562c handlerC27562c = this.f103736a.get();
            if (handlerC27562c != null) {
                try {
                    handlerC27562c.m110910a(this.f103743h, this.f103741f);
                    C27718o4.m111794d("DecodeHandler", "ScanCode handle global value" + this.f103743h);
                } catch (RuntimeException e11) {
                    C27718o4.m111792b("DecodeHandler", "RuntimeException: " + e11.getMessage());
                } catch (Exception unused) {
                    C27718o4.m111792b("DecodeHandler", "Exception");
                }
            }
        }

        public a(HandlerC27562c handlerC27562c) {
            this.f103736a = new WeakReference<>(handlerC27562c);
        }

        /* renamed from: a */
        public void m110917a(int i11) {
            this.f103739d += i11;
            this.f103742g++;
        }

        @Override // android.os.AsyncTask
        public Object doInBackground(Object... objArr) throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Log.i("ScankitDecode", "doInBackground: ");
            if (HandlerC27562c.f103725j.isCancelled()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            while (!this.f103738c) {
                if (this.f103737b) {
                    try {
                        Thread.sleep(400L);
                    } catch (InterruptedException unused) {
                        C27718o4.m111794d("ScankitDecode", "doInBackground  get InterruptedException  error!!!");
                    }
                    this.f103737b = false;
                } else {
                    HandlerC27562c handlerC27562c = this.f103736a.get();
                    int i11 = this.f103742g;
                    if (i11 == 0) {
                        this.f103737b = true;
                    } else if (handlerC27562c != null) {
                        try {
                            handlerC27562c.m110910a(this.f103739d / i11, this.f103740e);
                            C27718o4.m111794d("DecodeHandler", "ScanCode handle auto value" + (this.f103739d / this.f103742g));
                            m110915a();
                            this.f103737b = true;
                        } catch (RuntimeException e11) {
                            C27718o4.m111792b("DecodeHandler", "RuntimeException: " + e11.getMessage());
                        } catch (Exception unused2) {
                            C27718o4.m111792b("DecodeHandler", "Exception");
                        }
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        /* renamed from: a */
        public void m110918a(List<Rect> list, int i11, int i12, boolean z11) {
            if (list == null) {
                C27718o4.m111789a("ScankitDecode", "areas is null");
                return;
            }
            if (list.size() == 0) {
                this.f103741f = Collections.singletonList(new C27674k0.a(new Rect(-100, -100, 100, 100), 1000));
                return;
            }
            this.f103741f = new ArrayList();
            for (Rect rect : list) {
                int iCenterX = ((rect.centerX() * 2000) / i11) - 1000;
                int iCenterY = ((rect.centerY() * 2000) / i12) - 1000;
                int iWidth = ((rect.width() * 2000) / i11) / 2;
                int iHeight = ((rect.height() * 2000) / i12) / 2;
                this.f103741f.add(new C27674k0.a(new Rect(iCenterX - (iWidth / 2), iCenterY - (iHeight / 2), iCenterX + iWidth, iCenterY + iHeight), 1000 / list.size()));
            }
            list.clear();
        }

        /* renamed from: b */
        public void m110920b(List<Rect> list, int i11, int i12, boolean z11) {
            if (list == null) {
                C27718o4.m111789a("ScankitDecode", "areas is null");
                return;
            }
            if (list.size() == 0) {
                this.f103740e = Collections.singletonList(new C27674k0.a(new Rect(-100, -100, 100, 100), 1000));
                return;
            }
            this.f103740e = new ArrayList();
            if (z11) {
                int i13 = (i12 > i11 ? i12 - i11 : i11 - i12) >> 1;
                for (Rect rect : list) {
                    int iCenterY = (((rect.centerY() + i13) * 2000) / i11) - 1000;
                    int iCenterX = ((rect.centerX() * 2000) / i12) - 1000;
                    int iHeight = ((rect.height() * 2000) / i11) / 2;
                    int iWidth = ((rect.width() * 2000) / i12) / 2;
                    this.f103740e.add(new C27674k0.a(new Rect(iCenterY - (iHeight / 2), iCenterX - (iWidth / 2), iCenterY + iHeight, iCenterX + iWidth), 1000 / list.size()));
                }
                return;
            }
            for (Rect rect2 : list) {
                int iCenterX2 = ((rect2.centerX() * 2000) / i11) - 1000;
                int iCenterY2 = ((rect2.centerY() * 2000) / i12) - 1000;
                int iWidth2 = ((rect2.width() * 2000) / i11) / 2;
                int iHeight2 = ((rect2.height() * 2000) / i12) / 2;
                this.f103740e.add(new C27674k0.a(new Rect(iCenterX2 - (iWidth2 / 2), iCenterY2 - (iHeight2 / 2), iCenterX2 + iWidth2, iCenterY2 + iHeight2), 1000 / list.size()));
            }
            list.clear();
        }

        /* renamed from: a */
        private void m110915a() {
            this.f103739d = 0;
            this.f103742g = 0;
        }
    }

    /* renamed from: b */
    public boolean m110913b(float f11) {
        boolean z11;
        HandlerC27559a handlerC27559a = this.f103729c;
        if (handlerC27559a != null && handlerC27559a.m110858a()) {
            return false;
        }
        try {
            C27694m0 c27694m0M111524g = this.f103728b.m111524g();
            if (c27694m0M111524g == null) {
                C27718o4.m111794d("ScankitDecode", "Zoom not supported,data is null");
                return false;
            }
            int iM111650c = c27694m0M111524g.m111650c();
            int iM111649b = c27694m0M111524g.m111649b();
            float fIntValue = ((r1.get(iM111649b).intValue() * 1.0f) / 100.0f) * f11;
            if (((int) (fIntValue * 100.0f)) > c27694m0M111524g.m111648a().get(iM111650c).intValue()) {
                fIntValue = (iM111650c * 1.0f) / 100.0f;
            }
            if (!this.f103728b.m111527j()) {
                C27718o4.m111794d("ScankitDecode", "Zoom not supported");
                return false;
            }
            int iM110909a = m110909a(fIntValue);
            if (iM110909a > iM111649b) {
                this.f103728b.m111521d(iM110909a);
                z11 = true;
            } else {
                this.f103728b.m111521d(iM111649b);
                z11 = false;
            }
            this.f103728b.m111515a(Collections.singletonList(new C27674k0.a(new Rect(-150, -150, 150, 150), 1000)));
            return z11;
        } catch (RuntimeException unused) {
            C27718o4.m111792b("ScankitDecode", "Zoom not supported,RuntimeException happen");
            return false;
        } catch (Exception unused2) {
            C27718o4.m111792b("ScankitDecode", "Zoom not supported,Exception happen");
            return false;
        }
    }

    public HandlerC27562c(Context context, C27664j0 c27664j0, HandlerC27559a handlerC27559a, Map<EnumC27685l1, Object> map, Rect rect, boolean z11) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        this.f103735i = false;
        this.f103727a = context;
        this.f103728b = c27664j0;
        this.f103729c = handlerC27559a;
        this.f103732f = rect;
        if (f103725j == null) {
            a aVar = new a(this);
            f103725j = aVar;
            aVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
        }
        this.f103733g = 0;
        this.f103735i = z11;
        m110903a(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051 A[Catch: RemoteException -> 0x0069, TryCatch #2 {RemoteException -> 0x0069, blocks: (B:14:0x004d, B:16:0x0051, B:17:0x005e, B:19:0x0062), top: B:26:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005e A[Catch: RemoteException -> 0x0069, TryCatch #2 {RemoteException -> 0x0069, blocks: (B:14:0x004d, B:16:0x0051, B:17:0x005e, B:19:0x0062), top: B:26:0x004d }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m110903a(Context context) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Object objNewInstance;
        try {
            try {
                if (this.f103735i) {
                    Log.d("ScankitDecode", "use local decoder");
                    objNewInstance = DecoderCreator.class.newInstance();
                } else {
                    Log.d("ScankitDecode", "use remote decoder");
                    try {
                        context = C27486g.m110599e(context);
                    } catch (NoSuchMethodException | InvocationTargetException unused) {
                    }
                    Class<?> clsLoadClass = context.getClassLoader().loadClass("com.huawei.hms.scankit.DecoderCreator");
                    context.getClassLoader().loadClass("com.huawei.hms.scankit.aiscan.common.BarcodeFormat");
                    objNewInstance = clsLoadClass.newInstance();
                }
            } catch (ClassNotFoundException unused2) {
                C27718o4.m111789a("ScankitDecode", "ClassNotFoundException");
                objNewInstance = null;
                if (!(objNewInstance instanceof IBinder)) {
                }
            } catch (IllegalAccessException unused3) {
                C27718o4.m111789a("ScankitDecode", "IllegalAccessException");
                objNewInstance = null;
                if (!(objNewInstance instanceof IBinder)) {
                }
            } catch (InstantiationException unused4) {
                C27718o4.m111789a("ScankitDecode", "InstantiationException");
                objNewInstance = null;
                if (!(objNewInstance instanceof IBinder)) {
                }
            }
            if (!(objNewInstance instanceof IBinder)) {
                this.f103734h = IRemoteDecoderCreator.Stub.asInterface((IBinder) objNewInstance).newRemoteFrameDecoderDelegate();
            } else if (this.f103734h == null) {
                this.f103734h = BinderC27648h4.m111404a();
            }
        } catch (RemoteException unused5) {
            C27718o4.m111789a("ScankitDecode", "RemoteException");
        }
    }

    /* renamed from: d */
    private boolean m110908d() {
        Context context = this.f103727a;
        if (context == null) {
            return true;
        }
        Object systemService = context.getSystemService("window");
        if (!(systemService instanceof WindowManager)) {
            C27718o4.m111794d("ScankitDecode", "isScreenPortrait  getSystemService  WINDOW_SERVICE  error!!!");
            return true;
        }
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        return point.x < point.y;
    }

    /* renamed from: c */
    public float m110914c() {
        if (m110912b() == null) {
            return 1.0f;
        }
        return Math.round(r0.get(r0.size() - 1).intValue() / 100.0f);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IOException {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (message != null && this.f103730d) {
            int i11 = message.what;
            if (i11 == C27555R.id.scankit_decode) {
                int i12 = this.f103733g;
                if (i12 <= 1) {
                    this.f103733g = i12 + 1;
                    this.f103729c.sendEmptyMessage(C27555R.id.scankit_decode_failed);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } else {
                    Object obj = message.obj;
                    if (obj instanceof byte[]) {
                        m110905a((byte[]) obj, m110908d());
                    }
                }
            } else if (i11 == C27555R.id.scankit_quit) {
                this.f103730d = false;
                a aVar = f103725j;
                if (aVar != null) {
                    aVar.f103738c = true;
                    f103725j.cancel(true);
                }
                Looper.myLooper().quit();
            } else {
                C27718o4.m111794d("ScankitDecode", "handleMessage  message.what:" + message.what);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: b */
    public List<Integer> m110912b() {
        return this.f103728b.m111524g().m111648a();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m110905a(byte[] bArr, boolean z11) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IOException {
        byte[] bArr2;
        C27758s6[] c27758s6ArrDecode;
        int i11 = this.f103728b.m111522e().x;
        int i12 = this.f103728b.m111522e().y;
        Context context = this.f103727a;
        int rotation = (context == null || !(context instanceof Activity)) ? 0 : ((Activity) context).getWindowManager().getDefaultDisplay().getRotation();
        if (this.f103729c != null) {
            C27791w3.c cVarM112227a = C27561b.f103687J != null ? C27561b.f103687J.m112227a(false, i11 * i12) : null;
            Bundle bundle = new Bundle();
            bundle.putParcelable("Rect", this.f103732f);
            Point pointM111504b = C27662i8.m111504b(this.f103727a);
            if (pointM111504b != null) {
                bundle.putParcelable("Screen", pointM111504b);
            }
            bundle.putBoolean(DetailRect.SUPPORT_ROLLBACK, C27486g.f103438c);
            bundle.putBoolean(DetailRect.USE_APK, C27486g.f103436a);
            try {
                if (C27561b.f103686I != null) {
                    C27561b.f103686I.m112179a(System.currentTimeMillis());
                }
                bArr2 = bArr;
                try {
                    c27758s6ArrDecode = this.f103734h.decode(bArr2, i11, i12, rotation, this.f103729c.m110859b(), ObjectWrapper.wrap(bundle));
                } catch (RemoteException unused) {
                    c27758s6ArrDecode = null;
                    Log.e("ScankitDecode", "RemoteException");
                    if (c27758s6ArrDecode == null) {
                    }
                    C27791w3.c cVar = cVarM112227a;
                    this.f103729c.sendEmptyMessage(C27555R.id.scankit_decode_failed);
                    if (C27561b.f103687J != null) {
                    }
                }
                try {
                    C27485f.m110589a(c27758s6ArrDecode);
                    if (C27486g.m110595a()) {
                        Log.e("ScankitDecode", "iRemoteFrameDecoderDelegate decode rollback");
                        m110903a(this.f103727a);
                        c27758s6ArrDecode = this.f103734h.decode(bArr2, i11, i12, rotation, this.f103729c.m110859b(), ObjectWrapper.wrap(bundle));
                    }
                } catch (RemoteException unused2) {
                    Log.e("ScankitDecode", "RemoteException");
                    if (c27758s6ArrDecode == null) {
                    }
                    C27791w3.c cVar2 = cVarM112227a;
                    this.f103729c.sendEmptyMessage(C27555R.id.scankit_decode_failed);
                    if (C27561b.f103687J != null) {
                    }
                }
            } catch (RemoteException unused3) {
                bArr2 = bArr;
            }
            if (c27758s6ArrDecode == null && c27758s6ArrDecode.length > 0 && c27758s6ArrDecode[0] != null) {
                if (this.f103729c.m110863d() && c27758s6ArrDecode[0].m112046l() != 1.0f && System.currentTimeMillis() - f103726k > 1000) {
                    C27718o4.m111794d("ScankitDecode", "need to zoom" + c27758s6ArrDecode[0].m112046l());
                    if (m110907a(c27758s6ArrDecode[0].m112046l(), c27758s6ArrDecode, cVarM112227a)) {
                        f103726k = System.currentTimeMillis();
                        return;
                    }
                }
                if (c27758s6ArrDecode[0].m112045k() == null) {
                    if (c27758s6ArrDecode[0].m112049o()) {
                        C27718o4.m111794d("ScankitDecode", "ScanCode need to focus area");
                        m110911a(c27758s6ArrDecode[0].m112038d().get(0), z11);
                    } else if (c27758s6ArrDecode[0].m112048n()) {
                        C27718o4.m111794d("ScankitDecode", "ScanCode need to globalexposure" + c27758s6ArrDecode[0].m112042h());
                        f103725j.m110918a(c27758s6ArrDecode[0].m112041g(), i11, i12, false);
                        f103725j.m110919b(c27758s6ArrDecode[0].m112042h());
                    } else {
                        C27718o4.m111794d("ScankitDecode", "ScanCode need to exposure" + c27758s6ArrDecode[0].m112040f());
                        f103725j.m110917a(c27758s6ArrDecode[0].m112040f());
                        f103725j.m110920b(c27758s6ArrDecode[0].m112038d(), i11, i12, z11);
                    }
                }
                m110906a(c27758s6ArrDecode, bArr2, i11, i12, cVarM112227a);
                return;
            }
            C27791w3.c cVar22 = cVarM112227a;
            this.f103729c.sendEmptyMessage(C27555R.id.scankit_decode_failed);
            if (C27561b.f103687J != null) {
                C27561b.f103687J.m112229a((HmsScan[]) null, cVar22);
            }
        }
    }

    /* renamed from: a */
    private boolean m110907a(float f11, C27758s6[] c27758s6Arr, C27791w3.c cVar) {
        if (!m110913b(f11)) {
            return false;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = C27555R.id.scankit_decode_succeeded;
        HmsScan[] hmsScanArrM112432a = C27812y6.m112432a(c27758s6Arr);
        messageObtain.obj = hmsScanArrM112432a;
        if (C27561b.f103687J != null) {
            C27561b.f103687J.m112229a(hmsScanArrM112432a, cVar);
        }
        this.f103729c.sendMessage(messageObtain);
        return true;
    }

    /* renamed from: a */
    private void m110906a(C27758s6[] c27758s6Arr, byte[] bArr, int i11, int i12, C27791w3.c cVar) throws IOException {
        if (this.f103729c != null) {
            Message messageObtain = Message.obtain(this.f103729c, C27555R.id.scankit_decode_succeeded, C27812y6.m112432a(c27758s6Arr));
            Log.d("ScankitDecode", "scankit decode succeed msg SCAN_MODE: FULLSDK VERSION_CODE: 21200301 VERSION_NAME: 2.12.0.301");
            try {
                if (C27561b.f103686I != null) {
                    C27561b.f103686I.m112180a(c27758s6Arr[0].m112039e(), c27758s6Arr[0].m112030b(), c27758s6Arr[0].m112047m());
                }
            } catch (Exception unused) {
                Log.d("ScankitDecode", "ha is null");
            }
            if (this.f103729c.m110862c()) {
                Bundle bundle = new Bundle();
                m110904a(bArr, i11, i12, bundle);
                messageObtain.setData(bundle);
            }
            messageObtain.sendToTarget();
        }
    }

    /* renamed from: a */
    private static void m110904a(byte[] bArr, int i11, int i12, Bundle bundle) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        YuvImage yuvImage = new YuvImage(bArr, 17, i11, i12, null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(new Rect(0, 0, i11, i12), 100, byteArrayOutputStream);
        bundle.putByteArray("barcode_bitmap", byteArrayOutputStream.toByteArray());
        bundle.putFloat("barcode_scaled_factor", 1.0f);
        try {
            byteArrayOutputStream.close();
        } catch (IOException unused) {
            Log.e("ScankitDecode", "RemoteException");
        }
    }

    /* renamed from: a */
    public void m110911a(Rect rect, boolean z11) {
        HandlerC27559a handlerC27559a = this.f103729c;
        if (handlerC27559a == null || !handlerC27559a.m110858a()) {
            this.f103728b.m111510a(rect, z11);
        }
    }

    /* renamed from: a */
    public void m110910a(int i11, List<C27674k0.a> list) {
        C27634g0 c27634g0M111516b = this.f103728b.m111516b();
        int iM111345b = c27634g0M111516b.m111345b();
        int iM111346c = c27634g0M111516b.m111346c();
        int iM111344a = c27634g0M111516b.m111344a();
        if (i11 == 0) {
            return;
        }
        int i12 = iM111344a + i11;
        if (i12 <= iM111345b) {
            iM111345b = i12 < iM111346c ? iM111346c : i12;
        }
        this.f103728b.m111519c(iM111345b);
        C27674k0 c27674k0M111518c = this.f103728b.m111518c();
        Rect rectM111591b = c27674k0M111518c.m111591b();
        if (c27674k0M111518c.m111590a() > 0) {
            if (c27674k0M111518c.m111590a() == 1) {
                int iCenterX = rectM111591b.centerX();
                int iCenterY = rectM111591b.centerY();
                if (Math.sqrt(((iCenterX - list.get(0).f104374a.centerX()) * (iCenterX - list.get(0).f104374a.centerX())) + (iCenterY - list.get(0).f104374a.centerY()) + (iCenterY - list.get(0).f104374a.centerY())) > this.f103731e) {
                    list.set(0, new C27674k0.a(list.get(0).f104374a, 1000));
                    this.f103728b.m111515a(list.subList(0, 1));
                    return;
                }
                return;
            }
            this.f103728b.m111515a(list);
        }
    }

    /* renamed from: a */
    public int m110909a(float f11) {
        List<Integer> listM110912b = m110912b();
        if (listM110912b == null) {
            return -3;
        }
        if (listM110912b.size() <= 0) {
            return -4;
        }
        if (Math.abs(f11 - 1.0f) < 1.0E-6f) {
            return 0;
        }
        if (f11 == m110914c()) {
            return listM110912b.size() - 1;
        }
        for (int i11 = 1; i11 < listM110912b.size(); i11++) {
            float f12 = 100.0f * f11;
            if (listM110912b.get(i11).intValue() >= f12 && listM110912b.get(i11 - 1).intValue() <= f12) {
                return i11;
            }
        }
        return -1;
    }
}
