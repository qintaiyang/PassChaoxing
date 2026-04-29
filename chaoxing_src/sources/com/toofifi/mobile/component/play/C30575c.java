package com.toofifi.mobile.component.play;

import a30.ApplicationC0064a;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import androidx.core.internal.view.SupportMenu;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.base.C30496d;
import com.toofifi.mobile.component.mark.Paintview;
import com.toofifi.mobile.component.net.UdpService;
import com.toofifi.mobile.component.photo.TouchRemoteImageView;
import com.toofifi.mobile.utils.C30685a;
import com.toofifi.mobile.utils.C30688d;
import com.toofifi.mobile.utils.C30692h;
import com.toofifi.mobile.utils.HardVideoPlay;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import t20.C40140k;
import u20.C40428h;
import u20.C40430j;
import u20.InterfaceC40426f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.component.play.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30575c {

    /* renamed from: C */
    public static int f116573C = 1920;

    /* renamed from: D */
    public static int f116574D = 1080;

    /* renamed from: B */
    public j f116576B;

    /* renamed from: e */
    public g f116581e;

    /* renamed from: g */
    public h f116583g;

    /* renamed from: h */
    public f f116584h;

    /* renamed from: k */
    public HardVideoPlay f116587k;

    /* renamed from: n */
    public RelativeLayout f116590n;

    /* renamed from: o */
    public SurfaceView f116591o;

    /* renamed from: p */
    public TouchRemoteImageView f116592p;

    /* renamed from: q */
    public Paintview f116593q;

    /* renamed from: a */
    public String f116577a = "ScreenPicThread";

    /* renamed from: b */
    public int f116578b = 1;

    /* renamed from: c */
    public int f116579c = 1;

    /* renamed from: d */
    public int f116580d = 1;

    /* renamed from: f */
    public BlockingQueue<C40140k> f116582f = new ArrayBlockingQueue(10);

    /* renamed from: i */
    public int f116585i = 1;

    /* renamed from: j */
    public long f116586j = -1;

    /* renamed from: l */
    public i f116588l = new i(this);

    /* renamed from: m */
    public Lock f116589m = new ReentrantLock();

    /* renamed from: r */
    public long f116594r = 0;

    /* renamed from: s */
    public byte[] f116595s = new byte[72];

    /* renamed from: t */
    public Lock f116596t = new ReentrantLock();

    /* renamed from: u */
    public int f116597u = 3;

    /* renamed from: v */
    public int f116598v = SupportMenu.CATEGORY_MASK;

    /* renamed from: w */
    public int f116599w = 1280;

    /* renamed from: x */
    public int f116600x = 720;

    /* renamed from: y */
    public boolean f116601y = false;

    /* renamed from: z */
    public boolean f116602z = false;

    /* renamed from: A */
    public View.OnTouchListener f116575A = new d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.component.play.c$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f116603a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(int i11) {
            this.f116603a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f116603a == 1) {
                C30575c.this.f116592p.setVisibility(8);
                C30575c.this.f116591o.setVisibility(0);
            } else {
                C30575c.this.f116592p.setVisibility(0);
                C30575c.this.f116591o.setVisibility(8);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.play.c$b */
    public class b implements SurfaceHolder.Callback {
        public b() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) throws IOException {
            HardVideoPlay.f117330l.writeLock().unlock();
            C30685a.m124438h(C30575c.this.f116577a, "surfaceCreated --- MediaCodec_lock.writeLock().unlock() ");
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i11, int i12, int i13) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.component.play.c$c */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ RelativeLayout f116606a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c(RelativeLayout relativeLayout) {
            this.f116606a = relativeLayout;
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C30575c.this.f116599w = this.f116606a.getMeasuredWidth();
            C30575c.this.f116600x = this.f116606a.getMeasuredHeight();
            C30685a.m124438h(C30575c.this.f116577a, "m_subview.post() screenWidth = " + C30575c.this.f116599w + " , screenHeight = " + C30575c.this.f116600x);
            if (C30575c.this.f116599w < C30575c.this.f116600x) {
                int i11 = C30575c.this.f116600x;
                C30575c c30575c = C30575c.this;
                c30575c.f116600x = c30575c.f116599w;
                C30575c.this.f116599w = i11;
                C30685a.m124438h(C30575c.this.f116577a, "m_subview.post() after switch : screenWidth = " + C30575c.this.f116599w + " , screenHeight = " + C30575c.this.f116600x);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.play.c$d */
    public class d implements View.OnTouchListener {
        public d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            C30575c.m124054o(C30575c.this, motionEvent);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.component.play.c$e */
    public class e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C30575c.this.f116593q.m123679a();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.play.c$f */
    public class f extends Thread {
        public f() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            new ArrayList();
            Log.e(C30575c.this.f116577a, C30575c.this.f116577a + "ScreenPicThread.CheckTimeOutThread() enter loop.");
            while (1 == C30575c.this.f116580d) {
                if (C40428h.f147574U != 0 && C30575c.this.f116586j >= 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C30575c c30575c = C30575c.this;
                    if (jCurrentTimeMillis - c30575c.f116586j >= 10000) {
                        Log.e(c30575c.f116577a, "ScreenPicThread.CheckTimeOutThread() proc timeout , stop ServerScreenActivity !!");
                        Message messageObtain = Message.obtain();
                        messageObtain.what = InterfaceC40426f.f147477W;
                        messageObtain.arg1 = 0;
                        UdpService.m123723f0(messageObtain);
                    }
                }
                SystemClock.sleep(1000L);
            }
            Log.e(C30575c.this.f116577a, C30575c.this.f116577a + ", SendThreadMgr.CheckTimeOutThread() exit.");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.play.c$g */
    public class g extends Thread {
        public g() {
        }

        /* JADX WARN: Removed duplicated region for block: B:120:0x0282 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:122:0x01d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:125:0x01bd A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:129:0x00c5 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x012d  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x019e  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x02a1  */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws InterruptedException, IOException {
            boolean z11;
            int i11;
            ByteBuffer byteBuffer;
            int i12;
            int i13;
            int i14;
            int[] iArr = new int[2];
            int[] iArr2 = new int[4];
            int[] iArr3 = new int[5];
            int i15 = 14;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(14);
            int i16 = 8;
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(8);
            i iVar = new i(C30575c.this);
            C30685a.m124438h(C30575c.this.f116577a, "ReadScreenDataThread-->enter run.");
            C40140k c40140kM164341d = null;
            boolean z12 = false;
            int i17 = 0;
            while (1 == C30575c.this.f116578b) {
                C30575c.this.m124068n(iVar);
                if (iVar.f116614a == null) {
                    SystemClock.sleep(500L);
                } else {
                    byteBufferAllocate.clear();
                    byteBufferAllocate.position(0);
                    byteBufferAllocate.limit(i15);
                    System.currentTimeMillis();
                    int i18 = 14;
                    while (i18 > 0) {
                        try {
                            i14 = iVar.f116614a.read(byteBufferAllocate);
                        } catch (IOException e11) {
                            e11.printStackTrace();
                            C30685a.m124438h(C30575c.this.f116577a, "ReadScreenDataThread-->call socketChannelDataInfo.cur_client_socket.read(break_frame_tag_data) failed");
                        }
                        if (-1 == i14) {
                            C30685a.m124438h(C30575c.this.f116577a, "ReadScreenDataThread-->call socketChannelDataInfo.cur_client_socket.read(break_frame_tag_data),-1 == readBytes");
                            Message messageObtain = Message.obtain();
                            messageObtain.what = InterfaceC40426f.f147530w0;
                            messageObtain.arg1 = iVar.f116617d;
                            C30496d.m123640d().m123653n(messageObtain);
                            C30685a.m124438h(C30575c.this.f116577a, "ReadScreenDataThread() failed_1,socket read error,1 == tag_read_err,after send exit msg to screen activity,segId = " + iVar.f116617d);
                            break;
                        }
                        i18 -= i14;
                    }
                    byteBufferAllocate.flip();
                    byte[] bArrArray = byteBufferAllocate.array();
                    if (bArrArray[0] == 0 && bArrArray[1] == 0 && bArrArray[2] == 0 && bArrArray[3] == 0 && bArrArray[4] == 0 && 1 == bArrArray[5]) {
                        int i19 = ((bArrArray[i16] & 255) << 16) | ((bArrArray[9] & 255) << 24) | ((bArrArray[7] & 255) << i16) | (bArrArray[6] & 255);
                        byte b11 = bArrArray[13];
                        byte b12 = bArrArray[12];
                        byte b13 = bArrArray[11];
                        byte b14 = bArrArray[10];
                        if (i19 <= 0 || i19 > 1024000) {
                            i17 = i19;
                        } else {
                            i17 = i19;
                            z11 = false;
                            if (true != z11) {
                                if (C30575c.this.f116585i == 1) {
                                    byteBufferAllocate2.clear();
                                    byteBufferAllocate2.position(0);
                                    byteBufferAllocate2.limit(i16);
                                    int i21 = 8;
                                    while (i21 > 0) {
                                        try {
                                            i13 = iVar.f116614a.read(byteBufferAllocate2);
                                        } catch (IOException e12) {
                                            e12.printStackTrace();
                                            C30685a.m124438h(C30575c.this.f116577a, "ReadScreenDataThread-->call socketChannelDataInfo.cur_client_socket.read(break_frame_tag_data) failed");
                                        }
                                        if (-1 == i13) {
                                            C30685a.m124438h(C30575c.this.f116577a, "ReadScreenDataThread-->call socketChannelDataInfo.cur_client_socket.read(break_frame_tag_data),-1 == readBytes");
                                            Message messageObtain2 = Message.obtain();
                                            messageObtain2.what = InterfaceC40426f.f147530w0;
                                            messageObtain2.arg1 = iVar.f116617d;
                                            C30496d.m123640d().m123653n(messageObtain2);
                                            C30685a.m124438h(C30575c.this.f116577a, "ReadScreenDataThread() failed_1,socket read error,1 == tag_read_err,after send exit msg to screen activity,segId = " + iVar.f116617d);
                                            break;
                                        }
                                        i21 -= i13;
                                    }
                                    i17 -= 8;
                                    int i22 = i17;
                                    if (!z12) {
                                        c40140kM164341d = C40430j.m164341d();
                                        if (c40140kM164341d == null) {
                                            C30685a.m124438h(C30575c.this.f116577a, "ReadScreenDataThread-->ObjectManager.allocatePicDataInfoObj is null");
                                            i17 = i22;
                                        } else {
                                            c40140kM164341d.f146323d.clear();
                                            z12 = true;
                                        }
                                    }
                                    c40140kM164341d.f146323d.clear();
                                    c40140kM164341d.f146323d.position(0);
                                    c40140kM164341d.f146323d.limit(i22);
                                    System.currentTimeMillis();
                                    i11 = i22;
                                    while (i11 > 0) {
                                        try {
                                            i12 = iVar.f116614a.read(c40140kM164341d.f146323d);
                                        } catch (IOException e13) {
                                            C30685a.m124438h(C30575c.this.f116577a, "ReadScreenDataThread（）-->call socketChannelDataInfo.cur_client_socket.read(mPicDataInfo.picData) caught IOException,ex_name=" + e13.toString() + ",ex_Message=" + e13.getMessage());
                                            e13.printStackTrace();
                                        }
                                        if (-1 == i12) {
                                            C30685a.m124438h(C30575c.this.f116577a, "ReadScreenDataThread-->call socketChannelDataInfo.cur_client_socket.read(mPicDataInfo.picData.data),-1 == readBytes");
                                            Message messageObtain3 = Message.obtain();
                                            messageObtain3.what = InterfaceC40426f.f147530w0;
                                            messageObtain3.arg1 = iVar.f116617d;
                                            C30496d.m123640d().m123653n(messageObtain3);
                                            C30685a.m124438h(C30575c.this.f116577a, "ReadScreenDataThread() failed_2,socket read error,1 == tag_read_err,after send exit msg to screen activity,segId = " + iVar.f116617d);
                                            byteBuffer = byteBufferAllocate2;
                                            break;
                                        }
                                        i11 -= i12;
                                    }
                                    byteBuffer = byteBufferAllocate2;
                                    C30575c.this.f116586j = System.currentTimeMillis();
                                    c40140kM164341d.f146325f = 0;
                                    c40140kM164341d.f146326g = i22;
                                    c40140kM164341d.f146321b = 1;
                                    c40140kM164341d.f146322c = 1;
                                    c40140kM164341d.f146320a.append(iVar.f116615b);
                                    c40140kM164341d.f146323d.flip();
                                    c40140kM164341d.f146327h = System.currentTimeMillis();
                                    if (C30575c.this.f116585i != 0) {
                                        try {
                                            C30575c.this.f116582f.put(c40140kM164341d);
                                            i17 = i22;
                                            byteBufferAllocate2 = byteBuffer;
                                            i15 = 14;
                                            i16 = 8;
                                            z12 = false;
                                        } catch (InterruptedException e14) {
                                            e14.printStackTrace();
                                            C30685a.m124438h(C30575c.this.f116577a, "ReadScreenDataThread-->call decode_h264_data_msg_queue.put(mPicDataInfo) failed.");
                                        }
                                    } else if (C30575c.this.f116585i != 1) {
                                        i17 = i22;
                                        byteBufferAllocate2 = byteBuffer;
                                        i15 = 14;
                                        i16 = 8;
                                    } else {
                                        if (C30692h.m124486e(c40140kM164341d.f146323d.array(), iArr, iArr2, iArr3) != 7) {
                                            C30575c c30575c = C30575c.this;
                                            if (c30575c.f116576B != null) {
                                                try {
                                                    c30575c.f116587k.f117337k.put(c40140kM164341d);
                                                    i17 = i22;
                                                    byteBufferAllocate2 = byteBuffer;
                                                    i15 = 14;
                                                    i16 = 8;
                                                    c40140kM164341d = null;
                                                    z12 = false;
                                                } catch (InterruptedException e15) {
                                                    e15.printStackTrace();
                                                    C30685a.m124438h(C30575c.this.f116577a, "ReadScreenDataThread-->call decode_h264_data_msg_queue.put(mPicDataInfo) failed.");
                                                }
                                            }
                                        } else {
                                            C30575c c30575c2 = C30575c.this;
                                            if (c30575c2.f116576B == null) {
                                                c30575c2.f116576B = new j(c30575c2, null);
                                            }
                                            int i23 = iArr[0];
                                            C30575c c30575c3 = C30575c.this;
                                            j jVar = c30575c3.f116576B;
                                            if (i23 == jVar.f116621d && iArr[1] == jVar.f116622e) {
                                                try {
                                                    c30575c3.f116587k.f117337k.put(c40140kM164341d);
                                                    i17 = i22;
                                                    byteBufferAllocate2 = byteBuffer;
                                                    i15 = 14;
                                                    i16 = 8;
                                                    z12 = false;
                                                } catch (InterruptedException e16) {
                                                    e16.printStackTrace();
                                                    C30685a.m124438h(C30575c.this.f116577a, "ReadScreenDataThread-->call decode_h264_data_msg_queue.put(mPicDataInfo) failed.");
                                                }
                                            } else {
                                                Log.d(c30575c3.f116577a, "DecodeH264DataThread frame before changed: " + C30575c.this.f116576B.toString());
                                                C30575c c30575c4 = C30575c.this;
                                                j jVar2 = c30575c4.f116576B;
                                                int i24 = iArr[0];
                                                jVar2.f116621d = i24;
                                                int i25 = iArr[1];
                                                jVar2.f116622e = i25;
                                                jVar2.f116623f = i24;
                                                jVar2.f116624g = i25;
                                                Log.d(c30575c4.f116577a, "DecodeH264DataThread frame after changed: " + C30575c.this.f116576B.toString());
                                                int unused = C30575c.f116573C = iArr[0];
                                                int unused2 = C30575c.f116574D = iArr[1];
                                                C30575c c30575c5 = C30575c.this;
                                                int iM124425b = c30575c5.f116587k.m124425b(c30575c5.f116591o, C30575c.f116573C, C30575c.f116574D, 0);
                                                if (iM124425b != 0) {
                                                    C30685a.m124438h(C30575c.this.f116577a, "hardVideoPlay.procPlayMirrorCmd ERROR ,code = " + iM124425b);
                                                } else {
                                                    try {
                                                        C30575c.this.f116587k.f117337k.put(c40140kM164341d);
                                                        i17 = i22;
                                                        byteBufferAllocate2 = byteBuffer;
                                                        i15 = 14;
                                                        i16 = 8;
                                                        z12 = false;
                                                    } catch (InterruptedException e17) {
                                                        e17.printStackTrace();
                                                        C30685a.m124438h(C30575c.this.f116577a, "ReadScreenDataThread-->call decode_h264_data_msg_queue.put(mPicDataInfo) failed.");
                                                    }
                                                }
                                            }
                                        }
                                        c40140kM164341d.f146323d.clear();
                                        i17 = i22;
                                        byteBufferAllocate2 = byteBuffer;
                                        i15 = 14;
                                        i16 = 8;
                                    }
                                } else {
                                    int i222 = i17;
                                    if (!z12) {
                                    }
                                    c40140kM164341d.f146323d.clear();
                                    c40140kM164341d.f146323d.position(0);
                                    c40140kM164341d.f146323d.limit(i222);
                                    System.currentTimeMillis();
                                    i11 = i222;
                                    while (i11 > 0) {
                                    }
                                    byteBuffer = byteBufferAllocate2;
                                    C30575c.this.f116586j = System.currentTimeMillis();
                                    c40140kM164341d.f146325f = 0;
                                    c40140kM164341d.f146326g = i222;
                                    c40140kM164341d.f146321b = 1;
                                    c40140kM164341d.f146322c = 1;
                                    c40140kM164341d.f146320a.append(iVar.f116615b);
                                    c40140kM164341d.f146323d.flip();
                                    c40140kM164341d.f146327h = System.currentTimeMillis();
                                    if (C30575c.this.f116585i != 0) {
                                    }
                                }
                            }
                        }
                    }
                    z11 = true;
                    if (true != z11) {
                    }
                }
                i15 = 14;
            }
            C30685a.m124438h(C30575c.this.f116577a, "ReadScreenDataThread-->exit run.");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.component.play.c$h */
    public class h extends Thread {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.toofifi.mobile.component.play.c$h$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C30575c.this.f116592p.setImageBitmap(C40428h.f147578Y);
                C30575c.this.f116592p.m123967x(C40428h.f147578Y.getWidth(), C40428h.f147578Y.getHeight());
                C30575c.this.f116592p.m123956J(C40428h.f147555B, C40428h.f147556C);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public h() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0068, code lost:
        
            r4 = com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation.decodeByteArray(r2.f146323d.array(), 0, r2.f146326g);
            u20.C40428h.f147578Y = r4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0076, code lost:
        
            if (r4 == null) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x007e, code lost:
        
            if (r7.f116612a.f116592p != null) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0080, code lost:
        
            com.toofifi.mobile.base.C30496d.m123640d().m123646g(u20.InterfaceC40426f.f147528v0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x008a, code lost:
        
            com.toofifi.mobile.utils.C30685a.m124438h(r7.f116612a.f116577a, "RefreshSurfaceThread() TouchImageView.setImageBitmap");
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0098, code lost:
        
            r7.f116612a.f116592p.post(new com.toofifi.mobile.component.play.C30575c.h.a(r7));
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00a7, code lost:
        
            r4 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00a8, code lost:
        
            r4.printStackTrace();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws InterruptedException, IOException {
            super.run();
            C30685a.m124438h(C30575c.this.f116577a, "RefreshSurfaceThread() enter run.");
            loop0: while (true) {
                C40140k c40140kTake = null;
                while (true) {
                    if (1 != C30575c.this.f116579c) {
                        break loop0;
                    }
                    try {
                        c40140kTake = C30575c.this.f116582f.take();
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                    if (c40140kTake != null) {
                        if (1 == c40140kTake.f146324e) {
                            C40430j.m164345h(c40140kTake);
                            Log.e(C30575c.this.f116577a, C30575c.this.f116577a + ", RefreshSurfaceThread() accept exit_tag msg...");
                            break loop0;
                        }
                        if (C30575c.this.f116582f.size() <= 0 && C40428h.f147574U != 0) {
                            break;
                        } else {
                            C40430j.m164345h(c40140kTake);
                        }
                    }
                }
                C40430j.m164345h(c40140kTake);
            }
            C30685a.m124438h(C30575c.this.f116577a, "RefreshSurfaceThread() exit.");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.play.c$j */
    public class j {

        /* renamed from: a */
        public String f116618a;

        /* renamed from: b */
        public int f116619b;

        /* renamed from: c */
        public int f116620c;

        /* renamed from: d */
        public int f116621d;

        /* renamed from: e */
        public int f116622e;

        /* renamed from: f */
        public int f116623f;

        /* renamed from: g */
        public int f116624g;

        public j(C30575c c30575c) {
            this.f116618a = null;
            this.f116619b = 0;
            this.f116620c = 0;
            this.f116621d = 0;
            this.f116622e = 0;
            this.f116623f = 0;
            this.f116624g = 0;
        }

        public /* synthetic */ j(C30575c c30575c, a aVar) {
            this(c30575c);
        }

        public String toString() {
            return "{ip='" + this.f116618a + "', senderWidth=" + this.f116619b + ", senderHeight=" + this.f116620c + ", frameWidth=" + this.f116621d + ", frameHeight=" + this.f116622e + ", decoderWidth=" + this.f116623f + ", decoderHeight=" + this.f116624g + '}';
        }
    }

    /* renamed from: n */
    public void m124068n(i iVar) {
        iVar.f116614a = null;
        iVar.f116615b = "";
        iVar.f116616c = 0;
        this.f116589m.lock();
        i iVar2 = this.f116588l;
        SocketChannel socketChannel = iVar2.f116614a;
        if (socketChannel != null) {
            iVar.f116614a = socketChannel;
            iVar.f116615b = iVar2.f116615b;
            iVar.f116616c = iVar2.f116616c;
        }
        this.f116589m.unlock();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.play.c$i */
    public class i {

        /* renamed from: a */
        public SocketChannel f116614a = null;

        /* renamed from: b */
        public String f116615b = "";

        /* renamed from: c */
        public int f116616c = 0;

        /* renamed from: d */
        public int f116617d = 0;

        public i(C30575c c30575c) {
        }
    }

    /* renamed from: A */
    public void m124061A() {
        C40140k c40140kPoll;
        Log.e(this.f116577a, this.f116577a + ", stopThread() enter...");
        this.f116578b = 0;
        this.f116579c = 0;
        this.f116580d = 0;
        m124070u();
        C40140k c40140kM164341d = C40430j.m164341d();
        if (c40140kM164341d == null) {
            C30685a.m124438h(this.f116577a, "sendExitMsgToPicQ call ObjectManager.allocatePicDataInfoObj() is null.");
        } else {
            c40140kM164341d.f146324e = 1;
            this.f116582f.offer(c40140kM164341d);
            SystemClock.sleep(200L);
        }
        while (true) {
            c40140kPoll = this.f116582f.poll();
            if (this.f116582f.size() <= 0) {
                break;
            } else if (c40140kPoll != null) {
                C40430j.m164345h(c40140kPoll);
            }
        }
        if (c40140kPoll != null) {
            C40430j.m164345h(c40140kPoll);
        }
        Log.e(this.f116577a, this.f116577a + ", stopThread() exit...");
    }

    /* renamed from: e */
    public int m124062e(String str, int i11, int i12) {
        int i13;
        if (this.f116585i == 1) {
            HardVideoPlay hardVideoPlay = new HardVideoPlay(i11, "MirrorControl", 0);
            this.f116587k = hardVideoPlay;
            hardVideoPlay.m124424a();
            this.f116587k.m124425b(this.f116591o, 1920, 1080, 0);
        }
        this.f116589m.lock();
        SocketChannel socketChannel = this.f116588l.f116614a;
        if (socketChannel != null) {
            try {
                socketChannel.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        this.f116588l.f116614a = null;
        InetSocketAddress inetSocketAddress = new InetSocketAddress(str, i11);
        C30685a.m124438h("server_ip=" + str + ",port=" + i11, new Object[0]);
        try {
            SocketChannel socketChannelOpen = SocketChannel.open();
            socketChannelOpen.socket().setReuseAddress(true);
            socketChannelOpen.socket().setTcpNoDelay(true);
            socketChannelOpen.socket().setTrafficClass(16);
            socketChannelOpen.configureBlocking(true);
            socketChannelOpen.socket().setReceiveBufferSize(65536);
            if (socketChannelOpen.connect(inetSocketAddress)) {
                i iVar = this.f116588l;
                iVar.f116614a = socketChannelOpen;
                iVar.f116615b = str;
                iVar.f116616c = i11;
                iVar.f116617d = i12;
                C30685a.m124438h(this.f116577a, "openSocket call connect() success,rstResult=0");
                i13 = 0;
            } else {
                C30685a.m124438h(this.f116577a, "openSocket call connect() failed,rstResult=1");
                i13 = 1;
            }
        } catch (Exception e12) {
            e12.printStackTrace();
            String str2 = this.f116577a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("openSocket call connect() cause Exception,rstResult=");
            i13 = 2;
            sb2.append(2);
            C30685a.m124438h(str2, sb2.toString());
        }
        this.f116589m.unlock();
        if (i13 != 0) {
            Message messageObtain = Message.obtain();
            messageObtain.what = InterfaceC40426f.f147530w0;
            messageObtain.arg1 = i12;
            C30496d.m123640d().m123653n(messageObtain);
            C30685a.m124438h(this.f116577a, "openSocket() failed,after send exit msg to screen activity,segId = " + i12);
        } else {
            this.f116586j = System.currentTimeMillis();
        }
        return i13;
    }

    /* renamed from: i */
    public void m124063i() {
        Paintview paintview = this.f116593q;
        if (paintview != null) {
            paintview.postDelayed(new e(), 20L);
        }
    }

    /* renamed from: j */
    public void m124064j(float f11, float f12) {
        int i11 = (int) ((C40428h.f147555B * f11) / this.f116599w);
        int i12 = (int) ((C40428h.f147556C * f12) / this.f116600x);
        C30685a.m124438h(this.f116577a, "procClickEvent() win_x = " + i11 + " , win_y = " + i12);
        ApplicationC0064a.m247b().f216a.m123750H(C40428h.f147602n, 7, i11, i12);
    }

    /* renamed from: k */
    public final void m124065k(int i11) {
        String str = C40428h.f147602n;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ApplicationC0064a.m247b().f216a.m123750H(str, i11, this.f116597u, this.f116598v);
    }

    /* renamed from: l */
    public void m124066l(int i11, int i12) {
        Paintview paintview = this.f116593q;
        if (paintview != null) {
            this.f116598v = i12;
            this.f116597u = i11;
            paintview.setPenColor(i12);
            this.f116593q.setPenWidth((i11 * 1920.0f) / this.f116599w);
            m124065k(6);
        }
    }

    /* renamed from: m */
    public void m124067m(RelativeLayout relativeLayout) {
        this.f116590n = relativeLayout;
        this.f116591o = (SurfaceView) relativeLayout.findViewById(C30454R.id.surface_server_screen);
        this.f116592p = (TouchRemoteImageView) relativeLayout.findViewById(C30454R.id.image_server_screen);
        Paintview paintview = (Paintview) relativeLayout.findViewById(C30454R.id.my_paint_view);
        this.f116593q = paintview;
        paintview.setOnTouchListener(this.f116575A);
        this.f116597u = 3;
        this.f116598v = SupportMenu.CATEGORY_MASK;
        HardVideoPlay.f117330l.writeLock().lock();
        this.f116591o.getHolder().setType(3);
        this.f116591o.getHolder().addCallback(new b());
        this.f116599w = 1280;
        this.f116600x = 720;
        WindowManager windowManager = (WindowManager) ApplicationC0064a.m247b().getApplicationContext().getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        this.f116599w = displayMetrics.widthPixels;
        this.f116600x = displayMetrics.heightPixels;
        relativeLayout.post(new c(relativeLayout));
        int i11 = this.f116599w;
        int i12 = this.f116600x;
        if (i11 < i12) {
            this.f116600x = i11;
            this.f116599w = i12;
        }
    }

    /* renamed from: p */
    public boolean m124069p() {
        return this.f116602z;
    }

    /* renamed from: u */
    public void m124070u() {
        this.f116586j = -1L;
        this.f116589m.lock();
        SocketChannel socketChannel = this.f116588l.f116614a;
        if (socketChannel != null) {
            try {
                socketChannel.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        i iVar = this.f116588l;
        iVar.f116614a = null;
        iVar.f116615b = "";
        iVar.f116616c = 0;
        this.f116589m.unlock();
        HardVideoPlay hardVideoPlay = this.f116587k;
        if (hardVideoPlay != null) {
            hardVideoPlay.m124426d();
        }
    }

    /* renamed from: v */
    public void m124071v(int i11) {
        this.f116585i = i11;
        this.f116590n.post(new a(i11));
    }

    /* renamed from: x */
    public void m124072x() {
        Log.e(this.f116577a, this.f116577a + ", startThread() enter...");
        g gVar = new g();
        this.f116581e = gVar;
        gVar.start();
        h hVar = new h();
        this.f116583g = hVar;
        hVar.start();
        f fVar = new f();
        this.f116584h = fVar;
        fVar.start();
        Log.e(this.f116577a, this.f116577a + ", startThread() exit...");
    }

    /* renamed from: y */
    public void m124073y(int i11) {
        Log.e(this.f116577a, "setServerScreenPlayMode() mode = " + i11);
        if (i11 == -1) {
            this.f116593q.m123679a();
            this.f116593q.setVisibility(0);
            this.f116593q.setOnTouchListener(null);
            m124065k(5);
            return;
        }
        this.f116593q.setOnTouchListener(this.f116575A);
        if (i11 == 0) {
            C40428h.f147557D = 0;
            if (this.f116601y) {
                this.f116601y = false;
                Paintview paintview = this.f116593q;
                if (paintview != null) {
                    paintview.m123679a();
                    this.f116593q.setVisibility(0);
                }
                TouchRemoteImageView touchRemoteImageView = this.f116592p;
                if (touchRemoteImageView != null) {
                    touchRemoteImageView.setOnTouchListener(null);
                    this.f116592p.m123958O();
                }
            }
            Paintview paintview2 = this.f116593q;
            if (paintview2 != null) {
                paintview2.m123679a();
                this.f116593q.setVisibility(0);
            }
            m124065k(3);
        } else if (i11 == 1) {
            if (this.f116601y) {
                this.f116601y = false;
                Paintview paintview3 = this.f116593q;
                if (paintview3 != null) {
                    paintview3.m123679a();
                    this.f116593q.setVisibility(0);
                }
                TouchRemoteImageView touchRemoteImageView2 = this.f116592p;
                if (touchRemoteImageView2 != null) {
                    touchRemoteImageView2.setOnTouchListener(null);
                    this.f116592p.m123958O();
                }
            }
            C40428h.f147557D = 1;
            Paintview paintview4 = this.f116593q;
            if (paintview4 != null) {
                paintview4.setVisibility(0);
                this.f116593q.setPenColor(this.f116598v);
                this.f116593q.setPenWidth((this.f116597u * 1920.0f) / this.f116599w);
            }
            m124065k(4);
        } else if (i11 == 2) {
            C40428h.f147557D = 0;
            this.f116601y = true;
            Paintview paintview5 = this.f116593q;
            if (paintview5 != null) {
                paintview5.m123679a();
                this.f116593q.setVisibility(8);
                m124065k(3);
            }
            TouchRemoteImageView touchRemoteImageView3 = this.f116592p;
            if (touchRemoteImageView3 != null) {
                touchRemoteImageView3.m123960S();
            }
        } else if (i11 == 3 || i11 == 6) {
            Paintview paintview6 = this.f116593q;
            if (paintview6 != null) {
                paintview6.m123679a();
            }
            if (i11 == 3) {
                m124065k(5);
            }
        } else if (i11 == 4) {
            m124065k(1);
        } else if (i11 == 5) {
            m124065k(2);
        }
        if (i11 == 0 || i11 == 2 || i11 == 3) {
            this.f116602z = false;
        } else if (i11 == 1) {
            this.f116602z = true;
        }
    }

    /* renamed from: o */
    public static void m124054o(C30575c c30575c, MotionEvent motionEvent) {
        c30575c.getClass();
        int action = motionEvent.getAction();
        int actionMasked = motionEvent.getActionMasked();
        int pointerCount = motionEvent.getPointerCount();
        if (action == 2) {
            if (SystemClock.uptimeMillis() - c30575c.f116594r > 10) {
                c30575c.f116594r = SystemClock.uptimeMillis();
            } else {
                int i11 = C40428h.f147557D;
                return;
            }
        }
        if (C40428h.f147557D == 0) {
            c30575c.f116593q.m123679a();
        } else {
            c30575c.f116593q.m123681d(motionEvent.getX(), motionEvent.getY(), motionEvent.getAction());
            if (motionEvent.getAction() == 2) {
                c30575c.f116602z = true;
            }
        }
        c30575c.f116596t.lock();
        byte[] bArr = c30575c.f116595s;
        bArr[0] = 2;
        bArr[61] = (byte) pointerCount;
        bArr[62] = (byte) C40428h.f147557D;
        System.arraycopy(C30688d.m124467f(action), 0, c30575c.f116595s, 63, 4);
        System.arraycopy(C30688d.m124467f(c30575c.f116598v), 0, c30575c.f116595s, 67, 4);
        c30575c.f116595s[71] = (byte) c30575c.f116597u;
        for (int i12 = 0; i12 < pointerCount && i12 < 10; i12++) {
            byte[] bArr2 = c30575c.f116595s;
            int i13 = i12 * 6;
            bArr2[i13 + 1] = (byte) actionMasked;
            bArr2[i13 + 2] = (byte) i12;
            float x11 = (int) motionEvent.getX(i12);
            float y11 = (int) motionEvent.getY(i12);
            if (x11 <= 0.0f) {
                x11 = 1.0f;
            }
            int i14 = c30575c.f116599w;
            if (x11 >= i14) {
                x11 = i14 - 1;
            }
            if (y11 <= 0.0f) {
                y11 = 1.0f;
            }
            int i15 = c30575c.f116600x;
            if (y11 >= i15) {
                y11 = i15 - 1;
            }
            int i16 = (int) ((C40428h.f147555B * x11) / i14);
            byte[] bArr3 = c30575c.f116595s;
            bArr3[i13 + 3] = (byte) (i16 & 255);
            bArr3[i13 + 4] = (byte) ((i16 >> 8) & 255);
            int i17 = (int) ((C40428h.f147556C * y11) / i15);
            bArr3[i13 + 5] = (byte) (i17 & 255);
            bArr3[i13 + 6] = (byte) ((i17 >> 8) & 255);
        }
        ApplicationC0064a.m247b().f216a.m123757L(C40428h.f147602n, c30575c.f116595s);
        c30575c.f116596t.unlock();
    }
}
