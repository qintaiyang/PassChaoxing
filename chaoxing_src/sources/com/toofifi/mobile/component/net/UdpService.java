package com.toofifi.mobile.component.net;

import a30.ApplicationC0064a;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Point;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.text.Html;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.baidu.platform.comapi.UIMsg;
import com.chaoxing.android.media.audioplayer.p210ui.C6402c;
import com.chaoxing.android.media.audioplayer.p210ui.C6411l;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.base.C30496d;
import com.toofifi.mobile.base.C30497e;
import com.toofifi.mobile.bean.AppDataInfo;
import com.toofifi.mobile.bean.DeviceInfo;
import com.toofifi.mobile.common.AppStatusManager;
import com.toofifi.mobile.component.play.C30575c;
import com.toofifi.mobile.component.play.VideoRecordThread;
import com.toofifi.mobile.p456ui.activity.ActivityC30644b;
import com.toofifi.mobile.p456ui.activity.MainActivityNew;
import com.toofifi.mobile.p456ui.activity.PlayVideoActivity;
import com.toofifi.mobile.p456ui.activity.ServerScreenNewActivity;
import com.toofifi.mobile.receiver.OemApiBroadcastReceiver;
import com.toofifi.mobile.receiver.VolumeChangeReceiver;
import com.toofifi.mobile.utils.C30685a;
import com.toofifi.mobile.utils.C30686b;
import com.toofifi.mobile.utils.C30688d;
import com.toofifi.mobile.utils.C30691g;
import com.toofifi.mobile.utils.C30695k;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p501d1.C32362k;
import p501d1.InterfaceC32369r;
import p886qi.C39290b;
import t20.C40132c;
import t20.C40138i;
import t20.C40141l;
import u20.C40421a;
import u20.C40423c;
import u20.C40425e;
import u20.C40427g;
import u20.C40428h;
import u20.C40430j;
import u20.InterfaceC40426f;
import y20.C41514a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UdpService extends Service {

    /* renamed from: k1 */
    public static final String f116152k1 = "UdpService";

    /* renamed from: l1 */
    public static Lock f116153l1 = new ReentrantLock();

    /* renamed from: m1 */
    public static Lock f116154m1 = new ReentrantLock();

    /* renamed from: n1 */
    public static BlockingQueue<C40132c> f116155n1 = new ArrayBlockingQueue(512);

    /* renamed from: o1 */
    public static BlockingQueue<C40132c> f116156o1 = new ArrayBlockingQueue(128);

    /* renamed from: p1 */
    public static BlockingQueue<C40132c> f116157p1 = new ArrayBlockingQueue(32);

    /* renamed from: q1 */
    public static BlockingQueue<C40132c> f116158q1 = new ArrayBlockingQueue(32);

    /* renamed from: r1 */
    public static BlockingQueue<C40132c> f116159r1 = new ArrayBlockingQueue(32);

    /* renamed from: s1 */
    public static BlockingQueue<C40132c> f116160s1 = new ArrayBlockingQueue(128);

    /* renamed from: t1 */
    public static BlockingQueue<C40132c> f116161t1 = new ArrayBlockingQueue(128);

    /* renamed from: u1 */
    public static BlockingQueue<C40132c> f116162u1 = new ArrayBlockingQueue(128);

    /* renamed from: v1 */
    public static BlockingQueue<C40138i> f116163v1 = new ArrayBlockingQueue(32);

    /* renamed from: w1 */
    public static volatile long f116164w1;

    /* renamed from: A */
    public String f116165A;

    /* renamed from: B */
    public int f116166B;

    /* renamed from: C */
    public float f116167C;

    /* renamed from: C0 */
    public int f116168C0;

    /* renamed from: D */
    public float f116169D;

    /* renamed from: E */
    public float f116170E;

    /* renamed from: F */
    public byte f116171F;

    /* renamed from: G */
    public byte f116172G;

    /* renamed from: H */
    public byte f116173H;

    /* renamed from: L */
    public MediaProjection f116177L;

    /* renamed from: M */
    public long f116178M;

    /* renamed from: N */
    public Lock f116179N;

    /* renamed from: O */
    public MediaProjectionManager f116180O;

    /* renamed from: P */
    public Intent f116181P;

    /* renamed from: P0 */
    public int f116182P0;

    /* renamed from: Q */
    public int f116183Q;

    /* renamed from: R */
    public int f116184R;

    /* renamed from: S */
    public int f116185S;

    /* renamed from: T */
    public int f116186T;

    /* renamed from: U */
    public byte[] f116187U;

    /* renamed from: V */
    public String f116188V;

    /* renamed from: V0 */
    public String f116189V0;

    /* renamed from: W */
    public long f116190W;

    /* renamed from: W0 */
    public int f116191W0;

    /* renamed from: X */
    public long f116192X;

    /* renamed from: X0 */
    public C30529b f116193X0;

    /* renamed from: Y */
    public String f116194Y;

    /* renamed from: Y0 */
    public C30531d f116195Y0;

    /* renamed from: Z */
    public String f116196Z;

    /* renamed from: Z0 */
    public int f116197Z0;

    /* renamed from: a0 */
    public String f116199a0;

    /* renamed from: a1 */
    public WindowManager f116200a1;

    /* renamed from: b0 */
    public int f116202b0;

    /* renamed from: b1 */
    public RelativeLayout f116203b1;

    /* renamed from: c */
    public DatagramSocket f116204c;

    /* renamed from: c0 */
    public int f116205c0;

    /* renamed from: c1 */
    public TextView f116206c1;

    /* renamed from: d */
    public DatagramSocket f116207d;

    /* renamed from: d1 */
    public WindowManager.LayoutParams f116208d1;

    /* renamed from: e */
    public DatagramSocket f116209e;

    /* renamed from: e1 */
    public float f116210e1;

    /* renamed from: f */
    public DatagramSocket f116211f;

    /* renamed from: f1 */
    public float f116212f1;

    /* renamed from: g */
    public DatagramSocket f116213g;

    /* renamed from: g1 */
    public WindowManager f116214g1;

    /* renamed from: h */
    public DatagramSocket f116215h;

    /* renamed from: h1 */
    public WindowManager.LayoutParams f116216h1;

    /* renamed from: i */
    public DatagramSocket f116217i;

    /* renamed from: i1 */
    public LinearLayout f116218i1;

    /* renamed from: j */
    public DatagramSocket f116219j;

    /* renamed from: j1 */
    public C30514l f116220j1;

    /* renamed from: k */
    public DatagramSocket f116221k;

    /* renamed from: l */
    public DatagramSocket f116222l;

    /* renamed from: m */
    public DatagramSocket f116223m;

    /* renamed from: n */
    public DatagramSocket f116224n;

    /* renamed from: o */
    public DatagramSocket f116225o;

    /* renamed from: x */
    public String f116234x;

    /* renamed from: y */
    public String f116235y;

    /* renamed from: z */
    public String f116236z;

    /* renamed from: a */
    public final IBinder f116198a = new BinderC30510h(this);

    /* renamed from: b */
    public VolumeChangeReceiver f116201b = new VolumeChangeReceiver();

    /* renamed from: p */
    public boolean f116226p = true;

    /* renamed from: q */
    public short f116227q = 101;

    /* renamed from: r */
    public short f116228r = 102;

    /* renamed from: s */
    public short f116229s = 103;

    /* renamed from: t */
    public short f116230t = 104;

    /* renamed from: u */
    public short f116231u = 105;

    /* renamed from: v */
    public short f116232v = 106;

    /* renamed from: w */
    public short f116233w = 105;

    /* renamed from: I */
    public boolean f116174I = true;

    /* renamed from: J */
    public C30575c f116175J = new C30575c();

    /* renamed from: K */
    public VideoRecordThread f116176K = new VideoRecordThread();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.component.net.UdpService$a */
    public class RunnableC30503a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30503a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            UdpService.this.m123784d0();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.component.net.UdpService$b */
    public class RunnableC30504b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30504b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            UdpService.this.m123784d0();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.component.net.UdpService$c */
    public class RunnableC30505c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f116240a;

        /* renamed from: a */
        final /* synthetic */ String f116242a;

        /* renamed from: a */
        final /* synthetic */ short f116243a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30505c(short s11, int i11, String str) {
            this.f116243a = s11;
            this.f116240a = i11;
            this.f116242a = str;
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                byte[] bArr = new byte[13];
                DatagramPacket datagramPacket = new DatagramPacket(bArr, 13);
                UdpService.this.m123768R(this.f116243a, this.f116240a, bArr);
                bArr[5] = (byte) (UdpService.this.f116230t & 255);
                bArr[6] = (byte) ((UdpService.this.f116230t >> 8) & 255);
                datagramPacket.setData(bArr, 0, 13);
                datagramPacket.setPort(6889);
                datagramPacket.setAddress(InetAddress.getByName(this.f116242a));
                UdpService.this.f116204c.send(datagramPacket);
                Log.e(UdpService.f116152k1, "sendStopNotify() ---发送Stop通知---,cmdId=" + ((int) this.f116243a) + ",data=" + Arrays.toString(bArr));
            } catch (IOException e11) {
                e = e11;
                Log.e(UdpService.f116152k1, "sendStopNotify() call socketSendCmd.send() IOException,e=" + e.getMessage());
                e.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Exception e12) {
                e = e12;
                e.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.UdpService$d */
    public class C30506d extends Thread {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.toofifi.mobile.component.net.UdpService$d$a */
        public class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ int f116245a;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a(C30506d c30506d, int i11) {
                this.f116245a = i11;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C41514a.m167930a().m167931b("CMD_PULLPLAY_DIALOG", Integer.class).setValue(Integer.valueOf(this.f116245a));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C30506d() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException, SecurityException, IOException, IllegalArgumentException {
            C30496d c30496dM123640d;
            Boolean bool;
            int i11;
            Message messageObtain;
            int i12;
            AppStatusManager.EnumAppStatus enumAppStatus;
            Process.setThreadPriority(Process.myTid(), -8);
            while (UdpService.this.f116226p) {
                try {
                    C40132c c40132cTake = UdpService.f116159r1.take();
                    if (c40132cTake != null) {
                        AppStatusManager.EnumAppStatus enumAppStatusM123657a = AppStatusManager.m123657a();
                        boolean zM123668l = AppStatusManager.m123668l();
                        boolean zM123667k = AppStatusManager.m123667k();
                        C40428h.f147610v = C40428h.m164316a();
                        Log.e(UdpService.f116152k1, "DealUnactiveCmdThread received CMD, cmdId=" + ((int) c40132cTake.f146249a) + "; isMoviePlaying=" + zM123668l + "; isMoviePlayed=" + zM123667k + "; tempAppStatusManager=" + enumAppStatusM123657a + "; g_compatibleId=" + ((int) C40428h.f147610v));
                        if (c40132cTake.f146249a == 5 && (AppStatusManager.m123664h() || AppStatusManager.m123665i())) {
                            c40132cTake.f146260l = 100;
                            UdpService.this.m123787e0(100);
                        } else {
                            short s11 = c40132cTake.f146249a;
                            if (s11 == 22) {
                                if (C40428h.f147610v < 4) {
                                    Log.e(UdpService.f116152k1, "DealUnactiveCmdThread received CMD, AppStatusManager.isMoviePlayed()=" + AppStatusManager.m123667k());
                                    if (AppStatusManager.m123667k()) {
                                        if (AppStatusManager.m123676t() && c40132cTake.f146251c == EnumMovieType.video.value) {
                                            enumAppStatus = AppStatusManager.EnumAppStatus.stoping_video;
                                        } else if (AppStatusManager.m123669m() && c40132cTake.f146251c == EnumMovieType.music.value) {
                                            enumAppStatus = AppStatusManager.EnumAppStatus.stoping_music;
                                        } else if (AppStatusManager.m123671o() && c40132cTake.f146251c == EnumMovieType.photo.value) {
                                            enumAppStatus = AppStatusManager.EnumAppStatus.stoping_photo;
                                        }
                                        AppStatusManager.m123659c(enumAppStatus);
                                        Message messageObtain2 = Message.obtain();
                                        messageObtain2.what = InterfaceC40426f.f147467R;
                                        messageObtain2.arg1 = 0;
                                        UdpService.m123737o0(messageObtain2);
                                        C30539l.m123859a().m123861c(UdpService.f116152k1 + " case What.STOP_MOVIE");
                                        AppStatusManager.m123660d(AppStatusManager.EnumAppStatus.free, "0.0.0.0");
                                    }
                                } else if (zM123668l || zM123667k) {
                                    c40132cTake.f146260l = 101;
                                    UdpService.this.m123821w0(101);
                                }
                            } else {
                                String strTrim = null;
                                if (s11 == 241) {
                                    int i13 = 0;
                                    while (true) {
                                        int i14 = c40132cTake.f146257i;
                                        if (i13 >= i14) {
                                            break;
                                        }
                                        byte[] bArr = new byte[i14];
                                        System.arraycopy(c40132cTake.f146259k, c40132cTake.f146256h, bArr, 0, i14);
                                        strTrim = new String(bArr).trim();
                                        i13++;
                                    }
                                    if (strTrim != null && !strTrim.isEmpty()) {
                                        messageObtain = Message.obtain();
                                        i12 = 4106;
                                        messageObtain.what = i12;
                                        messageObtain.obj = strTrim;
                                        C40428h.f147595h0.sendMessage(messageObtain);
                                    }
                                } else if (s11 == 242) {
                                    int i15 = 0;
                                    while (true) {
                                        int i16 = c40132cTake.f146257i;
                                        if (i15 >= i16) {
                                            break;
                                        }
                                        byte[] bArr2 = new byte[i16];
                                        System.arraycopy(c40132cTake.f146259k, c40132cTake.f146256h, bArr2, 0, i16);
                                        strTrim = new String(bArr2).trim();
                                        i15++;
                                    }
                                    if (strTrim != null && !strTrim.isEmpty()) {
                                        messageObtain = Message.obtain();
                                        i12 = 4102;
                                        messageObtain.what = i12;
                                        messageObtain.obj = strTrim;
                                        C40428h.f147595h0.sendMessage(messageObtain);
                                    }
                                } else {
                                    if (s11 == 23) {
                                        c30496dM123640d = C30496d.m123640d();
                                        bool = Boolean.TRUE;
                                        i11 = InterfaceC40426f.f147471T;
                                    } else if (s11 == 24) {
                                        c30496dM123640d = C30496d.m123640d();
                                        bool = Boolean.TRUE;
                                        i11 = InterfaceC40426f.f147469S;
                                    } else if (s11 == 195) {
                                        C30496d.m123640d().m123650k(ServerScreenNewActivity.class.hashCode(), 4222, Boolean.TRUE);
                                        if (UdpService.this.f116175J != null && C40428h.f147558E == 1) {
                                            UdpService.this.f116175J.m124063i();
                                        }
                                    } else if (s11 == 8) {
                                        byte[] bArr3 = c40132cTake.f146259k;
                                        byte b11 = bArr3[26];
                                        byte b12 = bArr3[27];
                                        byte b13 = bArr3[28];
                                        Message messageObtain3 = Message.obtain();
                                        messageObtain3.what = InterfaceC40426f.f147488b0;
                                        Bundle bundle = new Bundle();
                                        bundle.putInt("ui_format", b11);
                                        bundle.putInt("mode_format", b12);
                                        bundle.putInt("status_format", b13);
                                        messageObtain3.setData(bundle);
                                        C30496d.m123640d().m123653n(messageObtain3);
                                    } else if (s11 == 9) {
                                        C30496d.m123640d().m123650k(ServerScreenNewActivity.class.hashCode(), 4224, Boolean.TRUE);
                                    } else if (s11 == 41) {
                                        Log.e(UdpService.f116152k1, "DealUnactiveCmdThread() CMD_MICROPHONE_STATUS_CHANGE");
                                        C30496d.m123640d().m123652m(4224, Boolean.TRUE);
                                    } else if (s11 == 198) {
                                        Log.e(UdpService.f116152k1, "DealUnactiveCmdThread() CMD_CAMERA_STATUS_CHANGE, cmdInfo.result=" + ((int) c40132cTake.f146254f));
                                        byte b14 = c40132cTake.f146254f;
                                        i11 = InterfaceC40426f.f147514o0;
                                        if (b14 == 2) {
                                            c30496dM123640d = C30496d.m123640d();
                                            bool = Boolean.FALSE;
                                        } else {
                                            c30496dM123640d = C30496d.m123640d();
                                            bool = Boolean.TRUE;
                                        }
                                    } else if (s11 == 201) {
                                        Log.e(UdpService.f116152k1, "DealUnactiveCmdThread() CMD_STOP_CAMERA_PHOTO");
                                        c30496dM123640d = C30496d.m123640d();
                                        bool = Boolean.TRUE;
                                        i11 = InterfaceC40426f.f147462O0;
                                    } else if (s11 == 4 && !C40428h.f147613y) {
                                        Log.i(UdpService.f116152k1, "CMD_MIRROR_PLAY from receiver, result=" + ((int) c40132cTake.f146254f));
                                        if (c40132cTake.f146254f == 7 && ((Integer) C30686b.m124455d("spkey_support_accept_pull_play", 0)).intValue() == 1) {
                                            C40428h.f147611w = 1;
                                            UdpService.this.m123822x(1);
                                            C41514a.m167930a().m167931b("CMD_PULLPLAY_DIALOG", Integer.class).postValue(1);
                                            C40428h.f147595h0.removeMessages(InterfaceC40426f.f147474U0);
                                            C40428h.f147595h0.sendEmptyMessageDelayed(InterfaceC40426f.f147474U0, 10000L);
                                        } else {
                                            UdpService.this.m123818v0();
                                        }
                                    } else if (s11 == 12) {
                                        C40428h.f147595h0.post(new a(this, c40132cTake.f146255g));
                                    }
                                    c30496dM123640d.m123652m(i11, bool);
                                }
                            }
                        }
                        C40430j.m164343f(c40132cTake);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.UdpService$e */
    public class C30507e extends Thread {
        public C30507e() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (UdpService.this.f116226p) {
                if (C40428h.m164336u() != 0) {
                    C30496d.m123640d().m123649j(InterfaceC40426f.f147532x0, 0L);
                    if (AppStatusManager.m123673q()) {
                        Log.e(UdpService.f116152k1, "DeviceConnectTimeOutCheckThread call sendStopAllNotify()");
                        UdpService.this.m123792h1(AppStatusManager.m123658b());
                    } else {
                        UdpService.this.m123772T0(C40428h.f147602n);
                    }
                    C30531d c30531d = UdpService.this.f116195Y0;
                    if (c30531d != null) {
                        c30531d.m123851j();
                    }
                    C30529b c30529b = UdpService.this.f116193X0;
                    if (c30529b != null) {
                        c30529b.m123836i();
                    }
                    SystemClock.sleep(80L);
                    Log.e(UdpService.f116152k1, "DeviceConnectTimeOutCheckThread call send MSG_DEV_DISCONNECTED");
                    C30496d.m123640d().m123649j(InterfaceC40426f.f147438C0, 0L);
                    C30496d.m123640d().m123649j(InterfaceC40426f.f147470S0, 200L);
                    C41514a.m167930a().m167931b("MSG_DEV_DISCONNECTED", Integer.class).postValue(1);
                }
                SystemClock.sleep(C23470c.f86893b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.UdpService$f */
    public class C30508f extends Thread {
        public C30508f() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException, SecurityException, IOException, IllegalArgumentException {
            C40132c c40132c;
            Process.setThreadPriority(Process.myTid(), -8);
            C40132c c40132cM123803p = null;
            while (UdpService.this.f116226p) {
                if (c40132cM123803p == null) {
                    c40132c = c40132cM123803p;
                    c40132cM123803p = UdpService.this.m123803p();
                } else {
                    c40132c = null;
                }
                if (c40132cM123803p != null) {
                    if (c40132cM123803p.f146249a == 21 && UdpService.f116155n1.size() > 0) {
                        do {
                            C40132c c40132c2 = c40132cM123803p;
                            c40132cM123803p = UdpService.this.m123803p();
                            if (c40132cM123803p != null && c40132cM123803p.f146249a == 21) {
                                C40430j.m164343f(c40132c2);
                            } else {
                                c40132c = c40132cM123803p;
                                c40132cM123803p = c40132c2;
                            }
                        } while (UdpService.f116155n1.size() > 0);
                        c40132c = null;
                    }
                    short s11 = c40132cM123803p.f146249a;
                    if (s11 != 4) {
                        if (s11 != 5) {
                            if (s11 != 8) {
                                if (s11 != 19) {
                                    if (s11 != 33) {
                                        if (s11 != 39) {
                                            if (s11 != 48) {
                                                if (s11 != 51) {
                                                    if (s11 != 26) {
                                                        if (s11 != 27) {
                                                            if (s11 != 179) {
                                                                if (s11 != 180) {
                                                                    if (s11 != 198) {
                                                                        if (s11 != 199) {
                                                                            switch (s11) {
                                                                                case 21:
                                                                                    UdpService.this.m123798l1(c40132cM123803p);
                                                                                    break;
                                                                                case 22:
                                                                                    UdpService.this.m123802o1(c40132cM123803p);
                                                                                    break;
                                                                                case 23:
                                                                                    C40132c c40132cM123781b0 = UdpService.this.m123781b0(c40132cM123803p, UdpService.f116158q1);
                                                                                    if (c40132cM123781b0 == null) {
                                                                                        C30496d.m123640d().m123652m(InterfaceC40426f.f147471T, Boolean.FALSE);
                                                                                        break;
                                                                                    } else {
                                                                                        C30496d.m123640d().m123652m(InterfaceC40426f.f147471T, Boolean.TRUE);
                                                                                        C40430j.m164343f(c40132cM123781b0);
                                                                                        break;
                                                                                    }
                                                                                case 24:
                                                                                    C40132c c40132cM123781b02 = UdpService.this.m123781b0(c40132cM123803p, UdpService.f116158q1);
                                                                                    if (c40132cM123781b02 == null) {
                                                                                        C30496d.m123640d().m123652m(InterfaceC40426f.f147469S, Boolean.FALSE);
                                                                                        break;
                                                                                    } else {
                                                                                        C30496d.m123640d().m123652m(InterfaceC40426f.f147469S, Boolean.TRUE);
                                                                                        C40430j.m164343f(c40132cM123781b02);
                                                                                        break;
                                                                                    }
                                                                                default:
                                                                                    switch (s11) {
                                                                                        case 35:
                                                                                            UdpService.this.getClass();
                                                                                            try {
                                                                                                UdpService.f116160s1.put(c40132cM123803p);
                                                                                                break;
                                                                                            } catch (InterruptedException e11) {
                                                                                                e11.printStackTrace();
                                                                                                C40430j.m164343f(c40132cM123803p);
                                                                                                break;
                                                                                            }
                                                                                        case 36:
                                                                                            UdpService.this.m123816u1(c40132cM123803p);
                                                                                            break;
                                                                                        case 37:
                                                                                            UdpService.this.m123767Q0(c40132cM123803p);
                                                                                            break;
                                                                                        default:
                                                                                            C30685a.m124438h(UdpService.f116152k1, "DispatchCmdThread() info: sorry, I forget send cmd=" + c40132cM123803p);
                                                                                            C40430j.m164343f(c40132cM123803p);
                                                                                            break;
                                                                                    }
                                                                            }
                                                                        } else {
                                                                            UdpService.this.m123759M(c40132cM123803p);
                                                                        }
                                                                    } else {
                                                                        UdpService.this.m123795j0(c40132cM123803p);
                                                                    }
                                                                } else {
                                                                    UdpService.this.m123811s0(c40132cM123803p);
                                                                }
                                                            } else {
                                                                UdpService.this.m123776V0(c40132cM123803p);
                                                            }
                                                        } else {
                                                            UdpService.this.getClass();
                                                            try {
                                                                UdpService.f116156o1.put(c40132cM123803p);
                                                            } catch (InterruptedException e12) {
                                                                e12.printStackTrace();
                                                                C40430j.m164343f(c40132cM123803p);
                                                            }
                                                        }
                                                    } else {
                                                        UdpService.this.getClass();
                                                        try {
                                                            UdpService.f116156o1.put(c40132cM123803p);
                                                        } catch (InterruptedException e13) {
                                                            e13.printStackTrace();
                                                            C40430j.m164343f(c40132cM123803p);
                                                        }
                                                    }
                                                } else {
                                                    UdpService.this.m123755J0(c40132cM123803p);
                                                }
                                            } else {
                                                UdpService.this.m123794i1(c40132cM123803p);
                                            }
                                        } else {
                                            UdpService.this.m123810r1(c40132cM123803p);
                                        }
                                    } else {
                                        UdpService.this.getClass();
                                        try {
                                            UdpService.f116156o1.put(c40132cM123803p);
                                        } catch (InterruptedException e14) {
                                            e14.printStackTrace();
                                            C40430j.m164343f(c40132cM123803p);
                                        }
                                    }
                                } else {
                                    UdpService.this.m123744B0(c40132cM123803p);
                                }
                            } else {
                                UdpService.this.m123814t1(c40132cM123803p);
                            }
                        } else {
                            UdpService.this.m123788e1(c40132cM123803p);
                        }
                    } else {
                        UdpService.this.m123780a1(c40132cM123803p);
                    }
                }
                c40132cM123803p = c40132c;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.UdpService$g */
    public class C30509g extends Thread {
        public C30509g() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws SecurityException, IllegalArgumentException {
            Process.setThreadPriority(Process.myTid(), -8);
            while (UdpService.this.f116226p) {
                SystemClock.sleep(1000L);
                String str = C40428h.f147602n;
                if (!TextUtils.isEmpty(str) && (AppStatusManager.m123673q() || C40428h.f147573T == 1)) {
                    C40428h.m164334s();
                    long jCurrentTimeMillis = System.currentTimeMillis() - UdpService.m123722f(UdpService.this);
                    if (jCurrentTimeMillis >= 15000) {
                        if (AppStatusManager.m123664h()) {
                            Log.e("timeout_hb", "HeartBeatTimeOutCheckThread() checked mirror timeout, ip=" + str + ", diffTime=" + jCurrentTimeMillis);
                            if (UdpService.this.f116176K != null) {
                                UdpService.this.f116176K.m124005L();
                            }
                            AppStatusManager.m123659c(AppStatusManager.EnumAppStatus.stoping_mirror);
                            Message messageObtain = Message.obtain();
                            messageObtain.what = InterfaceC40426f.f147447H;
                            messageObtain.arg1 = 0;
                            C30496d.m123640d().m123653n(messageObtain);
                            AppStatusManager.m123660d(AppStatusManager.EnumAppStatus.free, "0.0.0.0");
                        } else if (AppStatusManager.m123667k()) {
                            Log.e("timeout_hb", "HeartBeatTimeOutCheckThread() checked movie timeout, ip=" + str + ", diffTime=" + jCurrentTimeMillis);
                            Message messageObtain2 = Message.obtain();
                            messageObtain2.what = InterfaceC40426f.f147467R;
                            messageObtain2.arg1 = 0;
                            C30496d.m123640d().m123653n(messageObtain2);
                            C30539l.m123859a().m123861c("timeout_hb case What.STOP_MOVIE");
                            AppStatusManager.m123660d(AppStatusManager.EnumAppStatus.free, "0.0.0.0");
                        }
                        if (C40428h.f147573T == 1) {
                            Log.e("timeout_hb", "HeartBeatTimeOutCheckThread() checked camera timeout, ip=" + str + ", diffTime=" + jCurrentTimeMillis);
                            Message messageObtain3 = Message.obtain();
                            messageObtain3.what = InterfaceC40426f.f147477W;
                            messageObtain3.arg1 = 0;
                            C30496d.m123640d().m123653n(messageObtain3);
                        } else {
                            Log.w("timeout_hb", "HeartBeatTimeOutCheckThread() checked heartbeat timeout(unused), ip" + str + ", diffTime=" + jCurrentTimeMillis);
                        }
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.UdpService$i */
    public class C30511i extends Thread {
        public C30511i() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException, SecurityException, IOException, IllegalArgumentException {
            int i11;
            byte[] bArr = new byte[141];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 141);
            Process.setThreadPriority(Process.myTid(), -8);
            while (UdpService.this.f116226p) {
                try {
                    UdpService.this.f116225o.receive(datagramPacket);
                    String strM123735n = UdpService.m123735n(UdpService.this, datagramPacket.getAddress().toString());
                    if (strM123735n != null) {
                        byte[] data = datagramPacket.getData();
                        C40132c c40132cM164339b = C40430j.m164339b();
                        c40132cM164339b.f146251c = C30688d.m124465d(new byte[]{data[1], data[2]});
                        c40132cM164339b.f146249a = C30688d.m124465d(new byte[]{data[3], data[4]});
                        c40132cM164339b.f146250b = C30688d.m124465d(new byte[]{data[5], data[6]});
                        c40132cM164339b.f146254f = data[11];
                        try {
                            if (c40132cM164339b.f146249a == 48 && ((i11 = c40132cM164339b.f146251c) == 2 || i11 == 0)) {
                                if (i11 == 0 && UdpService.f116162u1.size() > 50) {
                                    while (UdpService.f116162u1.size() > 0) {
                                        C40430j.m164343f(UdpService.f116162u1.poll());
                                    }
                                }
                                UdpService.f116162u1.put(c40132cM164339b);
                                c40132cM164339b = null;
                            } else {
                                UdpService.this.m123773U(datagramPacket.getData(), datagramPacket.getLength(), strM123735n);
                            }
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                        if (c40132cM164339b != null) {
                            C40430j.m164343f(c40132cM164339b);
                        }
                        for (int i12 = 0; i12 < 141; i12++) {
                            bArr[i12] = 0;
                        }
                    }
                } catch (IOException e12) {
                    Log.e(UdpService.f116152k1, "MobileDevConnectReceiver() call socketReceiveMobileDevConnect.receive() cause Exception,e=" + e12.getMessage());
                    e12.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.UdpService$j */
    public class C30512j extends Thread {
        public C30512j() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws SecurityException, IOException, IllegalArgumentException {
            short sM124465d;
            int iM124462a;
            DatagramPacket datagramPacket = new DatagramPacket(new byte[17], 17);
            Process.setThreadPriority(Process.myTid(), -8);
            while (UdpService.this.f116226p) {
                try {
                    if (UdpService.this.f116219j != null && !UdpService.this.f116219j.isClosed()) {
                        UdpService.this.f116219j.receive(datagramPacket);
                        byte[] data = datagramPacket.getData();
                        if (C40428h.f147610v < 7) {
                            sM124465d = (short) (data[1] & 255);
                            iM124462a = C30688d.m124462a(new byte[]{data[2], data[3], data[4], data[5]});
                        } else {
                            sM124465d = C30688d.m124465d(new byte[]{data[3], data[4]});
                            iM124462a = C30688d.m124462a(new byte[]{data[13], data[14], data[15], data[16]});
                        }
                        if (sM124465d == 33) {
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 4107;
                            messageObtain.obj = Integer.valueOf(iM124462a);
                            C30496d.m123640d().m123653n(messageObtain);
                        }
                    }
                } catch (IOException e11) {
                    Log.e(UdpService.f116152k1, "MoviePosReceiver() call socketRecieveMoviePos.receive() cause Exception,e=" + e11.getMessage());
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.UdpService$k */
    public class C30513k extends Thread {
        public C30513k() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws SecurityException, IOException, IllegalArgumentException {
            DatagramPacket datagramPacket = new DatagramPacket(new byte[28], 28);
            Process.setThreadPriority(Process.myTid(), -8);
            while (UdpService.this.f116226p) {
                try {
                    if (UdpService.this.f116221k != null && !UdpService.this.f116221k.isClosed()) {
                        UdpService.this.f116221k.receive(datagramPacket);
                        byte[] data = datagramPacket.getData();
                        short sM124465d = C30688d.m124465d(new byte[]{data[3], data[4]});
                        int iM124462a = C30688d.m124462a(new byte[]{data[7], data[8], data[9], data[10]});
                        float fIntBitsToFloat = Float.intBitsToFloat(C30688d.m124462a(new byte[]{data[14], data[15], data[16], data[17]}));
                        float fIntBitsToFloat2 = Float.intBitsToFloat(C30688d.m124462a(new byte[]{data[18], data[19], data[20], data[21]}));
                        float fIntBitsToFloat3 = Float.intBitsToFloat(C30688d.m124462a(new byte[]{data[22], data[23], data[24], data[25]}));
                        int i11 = data[13] & 255;
                        Log.i(UdpService.f116152k1, "PhotoScaleReceiver.run() call socketRecievePhotoScale.receive() info: cmdId=" + ((int) sM124465d) + ",data_len=" + iM124462a + ",photo_x=" + fIntBitsToFloat + ",photo_y=" + fIntBitsToFloat2 + "photo_percent=" + fIntBitsToFloat3 + ", preOrNext = " + i11);
                        if (sM124465d == 35) {
                            C30496d.m123640d().m123652m(4108, new float[]{fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, i11});
                        }
                    }
                } catch (IOException e11) {
                    Log.e(UdpService.f116152k1, "PhotoScaleReceiver() call socketRecievePhotoScale.receive() cause Exception,e=" + e11.getMessage());
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.UdpService$l */
    public class C30514l extends Thread {

        /* renamed from: a */
        Socket f116254a = null;

        /* renamed from: a */
        InputStream f116253a = null;

        /* renamed from: a */
        int f116252a = 0;

        /* renamed from: a */
        public void m123827a(byte[] bArr) {
            ArrayList arrayList = new ArrayList();
            int iM124463b = C30688d.m124463b(bArr, 0);
            int i11 = 4;
            while (i11 < iM124463b) {
                AppDataInfo appDataInfo = new AppDataInfo();
                int iM124463b2 = C30688d.m124463b(bArr, i11);
                int i12 = i11 + 4;
                byte[] bArr2 = new byte[iM124463b2];
                System.arraycopy(bArr, i12, bArr2, 0, iM124463b2);
                int i13 = i12 + iM124463b2;
                appDataInfo.appName = new String(bArr2);
                int iM124463b3 = C30688d.m124463b(bArr, i13);
                int i14 = i13 + 4;
                byte[] bArr3 = new byte[iM124463b3];
                System.arraycopy(bArr, i14, bArr3, 0, iM124463b3);
                int i15 = i14 + iM124463b3;
                appDataInfo.pkgName = new String(bArr3);
                int iM124463b4 = C30688d.m124463b(bArr, i15);
                int i16 = i15 + 4;
                byte[] bArr4 = new byte[iM124463b4];
                System.arraycopy(bArr, i16, bArr4, 0, iM124463b4);
                int i17 = i16 + iM124463b4;
                appDataInfo.versionName = new String(bArr4);
                int iM124463b5 = C30688d.m124463b(bArr, i17);
                int i18 = i17 + 4;
                int iM124463b6 = C30688d.m124463b(bArr, i18);
                int i19 = i18 + iM124463b5;
                appDataInfo.versionCode = iM124463b6;
                int iM124463b7 = C30688d.m124463b(bArr, i19);
                int i21 = i19 + 4;
                byte[] bArr5 = new byte[iM124463b7];
                System.arraycopy(bArr, i21, bArr5, 0, iM124463b7);
                i11 = i21 + iM124463b7;
                appDataInfo.iconBytes = bArr5;
                List<String> list = C40428h.f147593g0;
                if (list == null || !list.contains(appDataInfo.pkgName)) {
                    arrayList.add(appDataInfo);
                }
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = InterfaceC40426f.f147480X0;
            messageObtain.arg1 = 2;
            messageObtain.obj = arrayList;
            C30496d.m123640d().m123655p(messageObtain, 0L);
            Thread.interrupted();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IOException {
            try {
                Socket socket = new Socket(C40428h.f147602n, 10013);
                this.f116254a = socket;
                this.f116253a = socket.getInputStream();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            this.f116252a++;
            Log.d(UdpService.f116152k1, "start  get apps ,  count = " + this.f116252a);
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                try {
                    int i11 = this.f116253a.read(bArr);
                    if (i11 == -1) {
                        Log.d(UdpService.f116152k1, "read finish ---- ");
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        Log.d(UdpService.f116152k1, "get apps , length = " + byteArray.length);
                        m123827a(byteArray);
                        this.f116253a.close();
                        return;
                    }
                    byteArrayOutputStream.write(bArr, 0, i11);
                } catch (Exception e12) {
                    e12.printStackTrace();
                    Log.d(UdpService.f116152k1, "get apps , ERROR!!!= ");
                    C30496d.m123640d().m123646g(InterfaceC40426f.f147478W0);
                    return;
                }
            }
        }

        public C30514l(UdpService udpService) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.UdpService$m */
    public class C30515m extends Thread {
        public C30515m() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws SecurityException, IOException, IllegalArgumentException {
            byte[] bArr = new byte[13];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 13);
            Process.setThreadPriority(Process.myTid(), -8);
            while (UdpService.this.f116226p) {
                SystemClock.sleep(3000L);
                if (1 == C40427g.m164311h()) {
                    UdpService.this.m123804p0(C40428h.f147602n);
                }
                UdpService.m123707E(UdpService.this, (short) 161, bArr);
                bArr[5] = (byte) (UdpService.this.f116229s & 255);
                bArr[6] = (byte) ((UdpService.this.f116229s >> 8) & 255);
                datagramPacket.setData(bArr, 0, 13);
                datagramPacket.setPort(6891);
                try {
                    datagramPacket.setAddress(C40427g.m164306c(UdpService.this.getApplicationContext()));
                    UdpService.this.f116209e.send(datagramPacket);
                    if (C40427g.m164310g("192.168.43.1")) {
                        datagramPacket.setAddress(InetAddress.getByName("192.168.43.255"));
                        UdpService.this.f116209e.send(datagramPacket);
                    }
                } catch (Exception e11) {
                    Log.e(UdpService.f116152k1, "SendBroadcastThread() call socketSendBroadcast.send() cause Exception,e=" + e11.getMessage());
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.UdpService$n */
    public class C30516n extends Thread {
        public C30516n() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException, SecurityException, IOException, IllegalArgumentException {
            C40132c c40132cTake;
            String str;
            String str2;
            C30497e c30497e = new C30497e(538);
            DatagramPacket datagramPacket = new DatagramPacket(c30497e.f116083a, c30497e.f116084b);
            Process.setThreadPriority(Process.myTid(), -8);
            while (UdpService.this.f116226p) {
                try {
                    c40132cTake = UdpService.f116156o1.take();
                    c30497e.f116085c = 0;
                    UdpService.m123703C(UdpService.this, c40132cTake, c30497e);
                    datagramPacket.setData(c30497e.f116083a, 0, c30497e.f116085c);
                    datagramPacket.setPort(c40132cTake.f146252d);
                    try {
                        datagramPacket.setAddress(InetAddress.getByName(c40132cTake.f146253e.toString()));
                    } catch (Exception e11) {
                        e = e11;
                        str = UdpService.f116152k1;
                        str2 = "SendCmdThread() call packet.setAddress() cause Exception.";
                    }
                } catch (Exception e12) {
                    Log.e(UdpService.f116152k1, "SendCmdThread() call sendCmd_queue.take() cause Exception.");
                    e12.printStackTrace();
                }
                if (1 == C40428h.m164334s() && 1 == C30529b.m123828a()) {
                    int i11 = c30497e.f116085c;
                    c40132cTake.f146258j = i11;
                    System.arraycopy(c30497e.f116083a, 0, c40132cTake.f146259k, 0, i11);
                    C30529b.m123832h(c40132cTake);
                } else if (UdpService.this.f116204c != null) {
                    try {
                        UdpService.this.f116204c.send(datagramPacket);
                    } catch (Exception e13) {
                        e = e13;
                        str = UdpService.f116152k1;
                        str2 = "SendCmdThread() call socketSendCmd.send() cause Exception,e=" + e.getMessage();
                        Log.e(str, str2);
                        e.printStackTrace();
                        C40430j.m164343f(c40132cTake);
                    }
                    C40430j.m164343f(c40132cTake);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.UdpService$o */
    public class C30517o extends Thread {
        public C30517o() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws SecurityException, IOException, IllegalArgumentException {
            Throwable e11;
            byte[] bArr = new byte[13];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 13);
            Process.setThreadPriority(Process.myTid(), -8);
            Looper.prepare();
            while (UdpService.this.f116226p) {
                UdpService.m123707E(UdpService.this, (short) 177, bArr);
                bArr[5] = (byte) (UdpService.this.f116227q & 255);
                bArr[6] = (byte) ((UdpService.this.f116227q >> 8) & 255);
                datagramPacket.setData(bArr, 0, 13);
                datagramPacket.setPort(6890);
                if (1 == C40428h.m164334s() && 1 == C30531d.m123842a()) {
                    C40132c c40132cM164339b = C40430j.m164339b();
                    c40132cM164339b.f146258j = 13;
                    System.arraycopy(bArr, 0, c40132cM164339b.f146259k, 0, 13);
                    C30531d.m123847h(c40132cM164339b);
                    SystemClock.sleep(1000L);
                } else if (AppStatusManager.m123673q() || AppStatusManager.m123674r()) {
                    AppStatusManager.f116089c.lock();
                    try {
                        datagramPacket.setAddress(InetAddress.getByName(AppStatusManager.f116088b));
                        AppStatusManager.f116089c.unlock();
                        UdpService.m123702B(UdpService.this, 1);
                    } catch (Exception e12) {
                        Log.e(UdpService.f116152k1, "SendHeartbeatThread() call setAddress() cause Exception");
                        e12.printStackTrace();
                        AppStatusManager.f116089c.unlock();
                    }
                    try {
                        UdpService.this.f116207d.send(datagramPacket);
                    } catch (IOException e13) {
                        e11 = e13;
                        Log.e(UdpService.f116152k1, "SendHeartbeatThread() call socketSendHeartbeat.send() cause Exception,e=" + e11.getMessage());
                        e11.printStackTrace();
                        SystemClock.sleep(1000L);
                    }
                    SystemClock.sleep(1000L);
                } else if (1 == C40428h.f147573T) {
                    try {
                        AppStatusManager.f116089c.lock();
                        String str = C40428h.f147575V;
                        AppStatusManager.f116089c.unlock();
                        datagramPacket.setAddress(InetAddress.getByName(str));
                        UdpService.m123702B(UdpService.this, 1);
                        UdpService.this.f116207d.send(datagramPacket);
                    } catch (Exception e14) {
                        e11 = e14;
                        e11.printStackTrace();
                        SystemClock.sleep(1000L);
                    }
                    SystemClock.sleep(1000L);
                } else {
                    UdpService.m123702B(UdpService.this, 0);
                    SystemClock.sleep(1000L);
                }
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null) {
                looperMyLooper.quit();
            }
            Looper.loop();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.UdpService$p */
    public class C30518p extends Thread {
        public C30518p() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException {
            while (UdpService.this.f116226p) {
                SystemClock.sleep(3000L);
                if (1 != C40427g.m164311h()) {
                    UdpService.this.m123749G0(C40428h.f147602n);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.UdpService$q */
    public class C30519q extends Thread {
        public C30519q() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException, SecurityException, IOException, IllegalArgumentException {
            C40132c c40132cTake;
            String string;
            String strM164322g;
            int length;
            String str;
            String str2;
            byte[] bArr = new byte[61];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 61);
            Process.setThreadPriority(Process.myTid(), -8);
            while (UdpService.this.f116226p) {
                try {
                    c40132cTake = UdpService.f116161t1.take();
                    UdpService.m123707E(UdpService.this, c40132cTake.f146249a, bArr);
                    string = c40132cTake.f146253e.toString();
                    strM164322g = C40428h.m164322g();
                } catch (Exception e11) {
                    Log.e(UdpService.f116152k1, "SendMobileDevConnectTakeThread() call sendDevConnectCmd_queue.take() cause Exception.");
                    e11.printStackTrace();
                }
                if ((c40132cTake.f146251c == 2 || (string != null && !string.isEmpty() && !string.equals("0.0.0.0"))) && (length = strM164322g.getBytes().length) >= 1) {
                    bArr[1] = (byte) (c40132cTake.f146251c & 255);
                    short s11 = c40132cTake.f146250b;
                    bArr[5] = (byte) (s11 & 255);
                    bArr[6] = (byte) ((s11 >> 8) & 255);
                    bArr[7] = (byte) (length & 255);
                    bArr[8] = (byte) ((length >> 8) & 255);
                    bArr[9] = (byte) ((length >> 16) & 255);
                    bArr[10] = (byte) ((length >> 24) & 255);
                    System.arraycopy(strM164322g.getBytes(), 0, bArr, 13, length);
                    datagramPacket.setData(bArr, 0, 61);
                    datagramPacket.setPort(6787);
                    try {
                        datagramPacket.setAddress(InetAddress.getByName(string));
                    } catch (Exception e12) {
                        e = e12;
                        str = UdpService.f116152k1;
                        str2 = "SendMobileDevConnectTakeThread() call packet.setAddress() cause Exception.";
                    }
                    if (1 == C40428h.m164334s() && 1 == C30529b.m123828a()) {
                        c40132cTake.f146258j = length + 13;
                        System.arraycopy(bArr, 0, c40132cTake.f146259k, 0, 61);
                        C30529b.m123832h(c40132cTake);
                    } else {
                        try {
                            UdpService.this.f116222l.send(datagramPacket);
                        } catch (Exception e13) {
                            e = e13;
                            str = UdpService.f116152k1;
                            str2 = "SendMobileDevConnectTakeThread() call socketSendMobileDevConnect.send() cause Exception,e=" + e.getMessage();
                            Log.e(str, str2);
                            e.printStackTrace();
                            C40430j.m164343f(c40132cTake);
                        }
                    }
                }
                C40430j.m164343f(c40132cTake);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.UdpService$r */
    public class C30520r extends Thread {

        /* renamed from: a */
        private float f116260a;

        /* renamed from: a */
        private DatagramSocket f116263a;

        /* renamed from: a */
        InetAddress f116264a;

        /* renamed from: b */
        private float f116266b;

        /* renamed from: a */
        private boolean f116265a = false;

        /* renamed from: a */
        private long f116261a = 0;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException, IOException {
            while (true) {
                C40138i c40138iTake = null;
                while (UdpService.this.f116226p) {
                    try {
                        c40138iTake = UdpService.f116163v1.take();
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                    if (UdpService.f116163v1.size() > 0) {
                        break;
                    }
                    if (c40138iTake != null) {
                        int i11 = c40138iTake.f146314c;
                        if (i11 == 0) {
                            this.f116261a = SystemClock.uptimeMillis();
                            this.f116260a = c40138iTake.f146312a;
                            this.f116266b = c40138iTake.f146313b;
                            this.f116265a = false;
                        } else if (i11 == 1 && SystemClock.uptimeMillis() - this.f116261a <= 400 && Math.abs(c40138iTake.f146312a - this.f116260a) < 10.0f && Math.abs(c40138iTake.f146313b - this.f116266b) < 10.0f) {
                            this.f116265a = true;
                        }
                        boolean z11 = this.f116265a;
                        StringBuilder sb2 = new StringBuilder();
                        int i12 = c40138iTake.f146314c;
                        float f11 = ((c40138iTake.f146312a * 1920.0f) * 1.3f) / 1080.0f;
                        float f12 = ((c40138iTake.f146313b * 1080.0f) * 1.6f) / 1080.0f;
                        C40430j.m164344g(c40138iTake);
                        sb2.append("AIRMOUSEEVNET\r\n" + f11 + "\r\n" + f12 + "\r\n" + i12 + "\r\n" + (z11 ? 1 : 0) + "\r\n");
                        try {
                            if (this.f116263a == null) {
                                try {
                                    this.f116264a = InetAddress.getByName(C40428h.f147602n);
                                } catch (UnknownHostException e12) {
                                    e12.printStackTrace();
                                }
                                try {
                                    DatagramSocket datagramSocket = new DatagramSocket();
                                    this.f116263a = datagramSocket;
                                    datagramSocket.setSendBufferSize(1024);
                                } catch (SocketException e13) {
                                    e13.printStackTrace();
                                }
                            }
                            byte[] bytes = sb2.toString().getBytes();
                            this.f116263a.send(new DatagramPacket(bytes, bytes.length, this.f116264a, C39290b.f142882t));
                        } catch (IOException e14) {
                            e14.printStackTrace();
                        }
                    }
                }
                return;
            }
        }

        public C30520r() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.UdpService$s */
    public class C30521s extends Thread {
        public C30521s() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException, SecurityException, IOException, IllegalArgumentException {
            C40132c c40132cTake;
            String str;
            String str2;
            C30497e c30497e = new C30497e(28);
            DatagramPacket datagramPacket = new DatagramPacket(c30497e.f116083a, c30497e.f116084b);
            Process.setThreadPriority(Process.myTid(), -8);
            while (UdpService.this.f116226p) {
                try {
                    c40132cTake = UdpService.f116160s1.take();
                    c40132cTake.f146250b = UdpService.this.f116232v;
                    c30497e.f116085c = 0;
                    UdpService.m123703C(UdpService.this, c40132cTake, c30497e);
                    datagramPacket.setData(c30497e.f116083a, 0, c30497e.f116085c);
                    datagramPacket.setPort(c40132cTake.f146252d);
                    try {
                        datagramPacket.setAddress(InetAddress.getByName(c40132cTake.f146253e.toString()));
                    } catch (Exception e11) {
                        e = e11;
                        str = UdpService.f116152k1;
                        str2 = "SendPhotoScaleThread() call packet.setAddress() cause Exception.";
                    }
                } catch (Exception e12) {
                    Log.e(UdpService.f116152k1, "SendPhotoScaleThread() call sendPhotoScaleCmd_queue.take() cause Exception.");
                    e12.printStackTrace();
                }
                try {
                    UdpService.this.f116211f.send(datagramPacket);
                } catch (IOException e13) {
                    e = e13;
                    str = UdpService.f116152k1;
                    str2 = "SendPhotoScaleThread() call socketSendPhotoScale.send() cause Exception,e=" + e.getMessage();
                    Log.e(str, str2);
                    e.printStackTrace();
                    C40430j.m164343f(c40132cTake);
                }
                C40430j.m164343f(c40132cTake);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.UdpService$t */
    public class C30522t extends Thread {
        public C30522t() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IOException {
            super.run();
            DatagramPacket datagramPacket = new DatagramPacket(new byte[4], 4);
            while (UdpService.this.f116226p) {
                try {
                    UdpService.this.f116224n.receive(datagramPacket);
                    datagramPacket.getData();
                    UdpService.this.m123797k1();
                } catch (IOException e11) {
                    Log.e(UdpService.f116152k1, "UdpHeartbeatReceiver() call socketReceiveHeartbeat.receive() cause Exception,e=" + e11.getMessage());
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.UdpService$u */
    public class C30523u extends Thread {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.toofifi.mobile.component.net.UdpService$u$a */
        public class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ C40132c f116270a;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a(C30523u c30523u, C40132c c40132c) {
                this.f116270a = c40132c;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C41514a.m167930a().m167931b("CMD_SMALLBALLUI_REFRESH", C40132c.class).setValue(this.f116270a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C30523u() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IOException {
            byte[] bArr = new byte[121];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 121);
            while (UdpService.this.f116226p) {
                try {
                    UdpService.this.f116223m.receive(datagramPacket);
                    byte[] data = datagramPacket.getData();
                    short sM124465d = C30688d.m124465d(new byte[]{data[3], data[4]});
                    short sM124465d2 = C30688d.m124465d(new byte[]{data[1], data[2]});
                    Log.w(UdpService.f116152k1, "socketReceiveSmallBallUISyncCmd.receive(), ip =" + datagramPacket.getAddress().getHostAddress() + ", cmdId = " + ((int) sM124465d) + ", userId = " + ((int) sM124465d2));
                    UdpService.this.m123797k1();
                    if (sM124465d == 50) {
                        C40132c c40132c = new C40132c();
                        c40132c.f146249a = sM124465d;
                        System.arraycopy(data, 0, c40132c.f146259k, 0, data.length);
                        C40428h.f147595h0.post(new a(this, c40132c));
                    }
                    for (int i11 = 0; i11 < 121; i11++) {
                        bArr[i11] = 0;
                    }
                } catch (IOException e11) {
                    Log.e(UdpService.f116152k1, "UdpHeartbeatReceiver() call socketReceiveHeartbeat.receive() cause Exception,e=" + e11.getMessage());
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.UdpService$v */
    public class C30524v extends Thread {
        public C30524v() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (UdpService.this.f116226p) {
                long jCurrentTimeMillis = System.currentTimeMillis() - UdpService.m123715Z(UdpService.this);
                if (jCurrentTimeMillis >= 10000 && 1 == C40427g.m164315l()) {
                    Log.e(UdpService.f116152k1, "SmallBallUiTimeOutCheckThread call ClientConfig.clearSenderDevices() by (diffTime >= DEV_TIMEOUT) diffTime=" + jCurrentTimeMillis);
                    C40427g.f147544h.lock();
                    if (ApplicationC0064a.m247b().f217b != null) {
                        ApplicationC0064a.m247b().f217b.m124182l(0);
                    }
                    C40427g.f147543g = 0;
                    C40427g.f147544h.unlock();
                    C30496d.m123640d().m123646g(InterfaceC40426f.f147536z0);
                } else if (jCurrentTimeMillis < 10000 && 1 == C40427g.m164315l() && ApplicationC0064a.m247b().f217b != null) {
                    ApplicationC0064a.m247b().f217b.m124182l(1);
                }
                C41514a.m167930a().m167931b("SMALLBALLUI_TIMEOUT", Long.class).postValue(Long.valueOf(jCurrentTimeMillis));
                SystemClock.sleep(C23470c.f86893b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.UdpService$w */
    public class C30525w extends Thread {
        public C30525w() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws SecurityException, IOException, IllegalArgumentException {
            byte[] bArr = new byte[73];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 73);
            Process.setThreadPriority(Process.myTid(), -8);
            while (UdpService.this.f116226p) {
                try {
                    if (UdpService.this.f116217i != null && !UdpService.this.f116217i.isClosed()) {
                        UdpService.this.f116217i.receive(datagramPacket);
                        String strM123735n = UdpService.m123735n(UdpService.this, datagramPacket.getAddress().toString());
                        if (strM123735n != null) {
                            UdpService udpService = UdpService.this;
                            byte[] data = datagramPacket.getData();
                            datagramPacket.getLength();
                            udpService.m123775V(data, strM123735n);
                            for (int i11 = 0; i11 < 73; i11++) {
                                bArr[i11] = 0;
                            }
                        }
                    }
                } catch (IOException e11) {
                    Log.e(UdpService.f116152k1, "UdpBroadcastReceiver() call socketReceiveBroadcast.receive() cause Exception,e=" + e11.getMessage());
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.UdpService$x */
    public class C30526x extends Thread {
        public C30526x() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException, SecurityException, IOException, IllegalArgumentException {
            byte[] bArr = new byte[538];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 538);
            Process.setThreadPriority(Process.myTid(), -8);
            while (UdpService.this.f116226p) {
                try {
                    if (UdpService.this.f116213g != null && !UdpService.this.f116213g.isClosed()) {
                        UdpService.this.f116213g.receive(datagramPacket);
                        String strM123735n = UdpService.m123735n(UdpService.this, datagramPacket.getAddress().toString());
                        if (strM123735n != null) {
                            UdpService.this.m123773U(datagramPacket.getData(), datagramPacket.getLength(), strM123735n);
                            for (int i11 = 0; i11 < 538; i11++) {
                                bArr[i11] = 0;
                            }
                        }
                    }
                } catch (IOException e11) {
                    Log.e(UdpService.f116152k1, "UdpCmdReceiver() call socketReceiveCmd.receive() cause Exception,e=" + e11.getMessage());
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.UdpService$y */
    public class C30527y extends Thread {
        public C30527y() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws SecurityException, IOException, IllegalArgumentException {
            byte[] bArr = new byte[38];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 38);
            Process.setThreadPriority(Process.myTid(), -8);
            while (UdpService.this.f116226p) {
                try {
                    if (UdpService.this.f116215h != null && !UdpService.this.f116215h.isClosed()) {
                        UdpService.this.f116215h.receive(datagramPacket);
                        if (UdpService.m123735n(UdpService.this, datagramPacket.getAddress().toString()) != null) {
                            UdpService.this.m123771T(datagramPacket.getData());
                            for (int i11 = 0; i11 < 38; i11++) {
                                bArr[i11] = 0;
                            }
                            SystemClock.sleep(1000L);
                        }
                    }
                } catch (IOException e11) {
                    Log.e(UdpService.f116152k1, "UdpHeartbeatReceiver() call socketReceiveHeartbeat.receive() cause Exception,e=" + e11.getMessage());
                    e11.printStackTrace();
                }
            }
        }
    }

    /* renamed from: A */
    public static void m123701A(Message message) {
        String strM124451u = C30685a.m124451u(2);
        synchronized (C40421a.m164298a()) {
            C40421a.m164298a().m164299b(0);
            C30496d.m123640d().m123653n(message);
            try {
                if (C40421a.m164298a().f147373a == 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C40421a.m164298a().wait(3000L);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (C40421a.m164298a().f147373a == 0) {
                        C30685a.m124438h("play-stop", "procPlayWait() call PlayLockObject.getInstance().wait(3000) timeout, who=" + strM124451u);
                    } else {
                        C30685a.m124438h("play-stop", "procPlayWait() real wait time = " + jCurrentTimeMillis2 + ", who = " + strM124451u);
                    }
                }
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m123703C(UdpService udpService, C40132c c40132c, C30497e c30497e) {
        int i11;
        udpService.getClass();
        short s11 = c40132c.f146249a;
        if (s11 == 4) {
            i11 = 86;
        } else if (s11 == 8) {
            i11 = 5;
        } else if (s11 == 19 || s11 == 21) {
            i11 = UIMsg.MsgDefine.MSG_MSG_CENTER;
        } else if (s11 == 27) {
            i11 = 4;
        } else if (s11 != 33) {
            if (s11 == 49) {
                i11 = 17;
            } else if (s11 != 68) {
                if (s11 == 180) {
                    i11 = 21;
                } else if (s11 == 35) {
                    i11 = 15;
                } else if (s11 != 36) {
                    switch (s11) {
                        case 38:
                            i11 = 261;
                            break;
                        case 39:
                        case 40:
                            break;
                        default:
                            switch (s11) {
                                case InterfaceC32369r.f125240s1 /* 195 */:
                                    i11 = 9;
                                    break;
                                case C32362k.f125020i /* 196 */:
                                    i11 = 72;
                                    break;
                                case 197:
                                    break;
                                case 198:
                                    break;
                                case InterfaceC32369r.f125246u1 /* 199 */:
                                    i11 = 341;
                                    break;
                                default:
                                    i11 = 0;
                                    break;
                            }
                        case 41:
                            i11 = 6;
                            break;
                    }
                } else {
                    i11 = 13;
                }
            }
        }
        byte[] bArr = c30497e.f116083a;
        bArr[0] = -1;
        bArr[1] = (byte) (c40132c.f146251c & 255);
        bArr[2] = 0;
        bArr[3] = (byte) (s11 & 255);
        bArr[4] = (byte) ((s11 >> 8) & 255);
        short s12 = c40132c.f146250b;
        bArr[5] = (byte) (s12 & 255);
        bArr[6] = (byte) ((s12 >> 8) & 255);
        bArr[7] = (byte) (i11 & 255);
        bArr[8] = (byte) ((i11 >> 8) & 255);
        bArr[9] = (byte) 0;
        bArr[10] = (byte) 0;
        bArr[11] = c40132c.f146254f;
        bArr[12] = 0;
        c30497e.f116085c = 13;
        if (s11 == 4) {
            byte[] bArrM124469h = C30688d.m124469h(C40428h.f147580a, 64);
            short s13 = (short) C40428h.f147592g;
            short s14 = (short) C40428h.f147594h;
            int i12 = C40428h.f147608t;
            System.arraycopy(bArrM124469h, 0, c30497e.f116083a, 13, 64);
            byte[] bArr2 = c30497e.f116083a;
            bArr2[77] = (byte) (s13 & 255);
            bArr2[78] = (byte) ((s13 >> 8) & 255);
            bArr2[79] = (byte) (s14 & 255);
            bArr2[80] = (byte) ((s14 >> 8) & 255);
            bArr2[81] = 0;
            bArr2[82] = 0;
            bArr2[83] = 0;
            bArr2[84] = 0;
            bArr2[85] = 0;
            bArr2[86] = (byte) (i12 & 255);
            bArr2[87] = (byte) ((i12 >> 8) & 255);
            bArr2[88] = (byte) ((i12 >> 16) & 255);
            bArr2[89] = (byte) ((i12 >> 24) & 255);
            bArr2[90] = 0;
            bArr2[91] = 0;
            bArr2[92] = 0;
            bArr2[93] = 0;
            bArr2[94] = 0;
            bArr2[95] = 0;
            bArr2[96] = 0;
            bArr2[97] = 0;
            bArr2[98] = 1;
        } else if (s11 == 21) {
            byte[] bArrM124469h2 = C30688d.m124469h(udpService.f116234x, 320);
            int length = udpService.f116234x.getBytes().length;
            int i13 = C40428h.f147608t;
            byte[] bArrM124469h3 = C30688d.m124469h(udpService.f116235y, 64);
            byte[] bArrM124469h4 = C30688d.m124469h(udpService.f116236z, 64);
            byte[] bArrM124469h5 = C30688d.m124469h(udpService.f116165A, 64);
            byte[] bArr3 = c30497e.f116083a;
            bArr3[13] = (byte) (!udpService.f116174I ? 1 : 0);
            bArr3[14] = -14;
            bArr3[15] = 26;
            bArr3[16] = 0;
            bArr3[17] = 0;
            System.arraycopy(bArrM124469h2, 0, bArr3, 18, 320);
            byte[] bArr4 = c30497e.f116083a;
            bArr4[338] = (byte) (length & 255);
            bArr4[339] = (byte) ((length >> 8) & 255);
            bArr4[340] = (byte) ((length >> 16) & 255);
            bArr4[341] = (byte) ((length >> 24) & 255);
            bArr4[342] = (byte) (i13 & 255);
            bArr4[343] = (byte) ((i13 >> 8) & 255);
            bArr4[344] = (byte) ((i13 >> 16) & 255);
            bArr4[345] = (byte) ((i13 >> 24) & 255);
            System.arraycopy(bArrM124469h3, 0, bArr4, 346, 64);
            System.arraycopy(bArrM124469h4, 0, c30497e.f116083a, 410, 64);
            System.arraycopy(bArrM124469h5, 0, c30497e.f116083a, 474, 64);
        } else if (s11 == 33) {
            bArr[13] = 0;
            int i14 = udpService.f116166B;
            bArr[14] = (byte) (i14 & 255);
            bArr[15] = (byte) ((i14 >> 8) & 255);
            bArr[16] = (byte) ((i14 >> 16) & 255);
            bArr[17] = (byte) ((i14 >> 24) & 255);
        } else if (s11 == 35) {
            byte[] bArrM124467f = C30688d.m124467f(Float.floatToRawIntBits(udpService.f116167C));
            byte[] bArrM124467f2 = C30688d.m124467f(Float.floatToRawIntBits(udpService.f116169D));
            byte[] bArrM124467f3 = C30688d.m124467f(Float.floatToRawIntBits(udpService.f116170E));
            byte[] bArr5 = c30497e.f116083a;
            bArr5[13] = udpService.f116171F;
            bArr5[14] = bArrM124467f[0];
            bArr5[15] = bArrM124467f[1];
            bArr5[16] = bArrM124467f[2];
            bArr5[17] = bArrM124467f[3];
            bArr5[18] = bArrM124467f2[0];
            bArr5[19] = bArrM124467f2[1];
            bArr5[20] = bArrM124467f2[2];
            bArr5[21] = bArrM124467f2[3];
            bArr5[22] = bArrM124467f3[0];
            bArr5[23] = bArrM124467f3[1];
            bArr5[24] = bArrM124467f3[2];
            bArr5[25] = bArrM124467f3[3];
            bArr5[26] = udpService.f116172G;
            bArr5[27] = udpService.f116173H;
        } else if (s11 == 195) {
            byte[] bArrM124467f4 = C30688d.m124467f(udpService.f116185S);
            byte[] bArrM124467f5 = C30688d.m124467f(udpService.f116186T);
            byte[] bArr6 = c30497e.f116083a;
            bArr6[13] = (byte) udpService.f116184R;
            System.arraycopy(bArrM124467f4, 0, bArr6, 14, bArrM124467f5.length);
            System.arraycopy(bArrM124467f5, 0, c30497e.f116083a, 18, bArrM124467f5.length);
        } else if (s11 == 197) {
            byte[] bArrM124469h6 = C30688d.m124469h(udpService.f116196Z, 480);
            int length2 = udpService.f116196Z.getBytes().length;
            byte[] bArr7 = c30497e.f116083a;
            bArr7[13] = 0;
            bArr7[14] = (byte) (length2 & 255);
            bArr7[15] = (byte) ((length2 >> 8) & 255);
            bArr7[16] = (byte) ((length2 >> 16) & 255);
            bArr7[17] = (byte) ((length2 >> 24) & 255);
            System.arraycopy(bArrM124469h6, 0, bArr7, 18, 480);
        } else if (s11 == 196) {
            bArr[13] = (byte) udpService.f116184R;
            System.arraycopy(udpService.f116187U, 0, bArr, 13, 72);
        } else if (s11 == 8) {
            int i15 = C40428h.f147608t;
            bArr[13] = 1;
            bArr[14] = (byte) (i15 & 255);
            bArr[15] = (byte) ((i15 >> 8) & 255);
            bArr[16] = (byte) ((i15 >> 16) & 255);
            bArr[17] = (byte) ((i15 >> 24) & 255);
        } else if (s11 == 19) {
            byte[] bArrM124469h7 = C30688d.m124469h(udpService.f116188V, 320);
            int length3 = udpService.f116188V.getBytes().length;
            int i16 = C40428h.f147608t;
            byte[] bArr8 = c30497e.f116083a;
            byte b11 = (byte) (i16 & 255);
            bArr8[342] = b11;
            byte b12 = (byte) ((i16 >> 8) & 255);
            bArr8[343] = b12;
            byte b13 = (byte) ((i16 >> 16) & 255);
            bArr8[344] = b13;
            byte b14 = (byte) ((i16 >> 24) & 255);
            bArr8[345] = b14;
            byte[] bArrM124468g = C30688d.m124468g(udpService.f116190W);
            byte[] bArrM124468g2 = C30688d.m124468g(udpService.f116192X);
            byte[] bArr9 = c30497e.f116083a;
            bArr9[13] = 0;
            bArr9[14] = -14;
            bArr9[15] = 26;
            bArr9[16] = 0;
            bArr9[17] = 0;
            System.arraycopy(bArrM124469h7, 0, bArr9, 18, 320);
            byte[] bArr10 = c30497e.f116083a;
            bArr10[338] = (byte) (length3 & 255);
            bArr10[339] = (byte) ((length3 >> 8) & 255);
            bArr10[340] = (byte) ((length3 >> 16) & 255);
            bArr10[341] = (byte) ((length3 >> 24) & 255);
            bArr10[342] = b11;
            bArr10[343] = b12;
            bArr10[344] = b13;
            bArr10[345] = b14;
            System.arraycopy(bArrM124468g, 0, bArr10, 346, 8);
            System.arraycopy(bArrM124468g2, 0, c30497e.f116083a, 354, 8);
        } else if (s11 == 180) {
            byte[] bArrM124469h8 = C30688d.m124469h(udpService.f116189V0, 20);
            int length4 = udpService.f116189V0.getBytes().length;
            byte[] bArr11 = c30497e.f116083a;
            bArr11[13] = (byte) length4;
            System.arraycopy(bArrM124469h8, 0, bArr11, 14, 20);
        } else if (s11 == 199) {
            byte[] bArrM124469h9 = C30688d.m124469h(udpService.f116194Y, 320);
            int length5 = udpService.f116194Y.getBytes().length;
            Log.e(f116152k1, "getPacketData() photoLength=" + length5);
            byte[] bArr12 = c30497e.f116083a;
            bArr12[13] = 0;
            bArr12[14] = -14;
            bArr12[15] = 26;
            bArr12[16] = 0;
            bArr12[17] = 0;
            System.arraycopy(bArrM124469h9, 0, bArr12, 18, 320);
            byte[] bArr13 = c30497e.f116083a;
            bArr13[338] = (byte) (length5 & 255);
            bArr13[339] = (byte) ((length5 >> 8) & 255);
            bArr13[340] = (byte) ((length5 >> 16) & 255);
            bArr13[341] = (byte) ((length5 >> 24) & 255);
        } else if (s11 == 36) {
            byte[] bArrM124467f6 = C30688d.m124467f(udpService.f116182P0);
            byte[] bArr14 = c30497e.f116083a;
            bArr14[13] = 0;
            bArr14[14] = InterfaceC3877j.a.f7822b0;
            bArr14[15] = 26;
            bArr14[16] = 0;
            bArr14[17] = 0;
            System.arraycopy(bArrM124467f6, 0, bArr14, 18, 4);
            int i17 = C40428h.f147608t;
            byte[] bArr15 = c30497e.f116083a;
            bArr15[22] = (byte) (i17 & 255);
            bArr15[23] = (byte) ((i17 >> 8) & 255);
            bArr15[24] = (byte) ((i17 >> 16) & 255);
            bArr15[25] = (byte) ((i17 >> 24) & 255);
        } else if (s11 == 39) {
            bArr[13] = (byte) udpService.f116191W0;
            int i18 = C40428h.f147608t;
            bArr[14] = (byte) (i18 & 255);
            bArr[15] = (byte) ((i18 >> 8) & 255);
            bArr[16] = (byte) ((i18 >> 16) & 255);
            bArr[17] = (byte) ((i18 >> 24) & 255);
        } else if (s11 == 38) {
            byte[] bArrM124469h10 = C30688d.m124469h(udpService.f116199a0, 256);
            byte[] bArrM124467f7 = C30688d.m124467f(udpService.f116199a0.getBytes().length);
            byte[] bArr16 = c30497e.f116083a;
            bArr16[13] = 0;
            System.arraycopy(bArrM124467f7, 0, bArr16, 14, 4);
            System.arraycopy(bArrM124469h10, 0, c30497e.f116083a, 18, 256);
        } else if (s11 == 40) {
            byte[] bArrM124467f8 = C30688d.m124467f(udpService.f116202b0);
            byte[] bArr17 = c30497e.f116083a;
            bArr17[13] = 0;
            System.arraycopy(bArrM124467f8, 0, bArr17, 14, 4);
        } else if (s11 == 41) {
            bArr[13] = 0;
            bArr[14] = (byte) udpService.f116205c0;
        } else if (s11 == 198) {
            bArr[13] = (byte) udpService.f116168C0;
            int i19 = C40428h.f147608t;
            bArr[14] = (byte) (i19 & 255);
            bArr[15] = (byte) ((i19 >> 8) & 255);
            bArr[16] = (byte) ((i19 >> 16) & 255);
            bArr[17] = (byte) ((i19 >> 24) & 255);
        } else if (s11 == 27) {
            int i21 = udpService.f116183Q;
            bArr[13] = (byte) (i21 & 255);
            bArr[14] = (byte) ((i21 >> 8) & 255);
            bArr[15] = (byte) ((i21 >> 16) & 255);
            bArr[16] = (byte) ((i21 >> 24) & 255);
        } else if (s11 == 49) {
            byte[] bArr18 = c40132c.f146259k;
            bArr[13] = bArr18[13];
            bArr[14] = bArr18[14];
            bArr[15] = bArr18[15];
            bArr[16] = bArr18[16];
            bArr[17] = bArr18[17];
            bArr[18] = bArr18[18];
            bArr[19] = bArr18[19];
            bArr[20] = bArr18[20];
            bArr[21] = bArr18[21];
            bArr[22] = bArr18[22];
            bArr[23] = bArr18[23];
            bArr[24] = bArr18[24];
            bArr[25] = bArr18[25];
            bArr[26] = bArr18[26];
        } else {
            if (s11 == 12) {
                bArr[12] = c40132c.f146255g;
                return;
            }
            if (s11 != 68) {
                return;
            }
            byte[] bArrM124469h11 = C30688d.m124469h(C40428h.f147580a, 64);
            short s15 = (short) C40428h.f147592g;
            short s16 = (short) C40428h.f147594h;
            int i22 = C40428h.f147608t;
            System.arraycopy(bArrM124469h11, 0, c30497e.f116083a, 13, 64);
            byte[] bArr19 = c30497e.f116083a;
            bArr19[77] = (byte) (s15 & 255);
            bArr19[78] = (byte) ((s15 >> 8) & 255);
            bArr19[79] = (byte) (s16 & 255);
            bArr19[80] = (byte) ((s16 >> 8) & 255);
            bArr19[81] = 0;
            bArr19[82] = 0;
            bArr19[83] = 0;
            bArr19[84] = 0;
            bArr19[85] = 0;
            bArr19[86] = (byte) (i22 & 255);
            bArr19[87] = (byte) ((i22 >> 8) & 255);
            bArr19[88] = (byte) ((i22 >> 16) & 255);
            bArr19[89] = (byte) ((i22 >> 24) & 255);
            bArr19[90] = 0;
            bArr19[91] = 0;
            bArr19[92] = 0;
            bArr19[93] = 0;
            bArr19[94] = 0;
            bArr19[95] = 0;
            bArr19[96] = 0;
            bArr19[97] = 0;
            bArr19[98] = (byte) (((byte) 1) | 2);
        }
        c30497e.f116085c = i11 + 13;
    }

    /* renamed from: E */
    public static void m123707E(UdpService udpService, short s11, byte[] bArr) {
        udpService.m123768R(s11, 0, bArr);
    }

    /* renamed from: o0 */
    public static void m123737o0(Message message) {
        String strM124451u = C30685a.m124451u(2);
        synchronized (C40423c.m164300a()) {
            C40423c.m164300a().m164301b(0);
            C30496d.m123640d().m123653n(message);
            try {
                if (C40423c.m164300a().f147395a == 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C40423c.m164300a().wait(1000L);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (C40421a.m164298a().f147373a == 0) {
                        C30685a.m124438h("play-stop", "procStopWait() call StopLockObject.getInstance().wait(3000) timeout, who=" + strM124451u);
                    } else {
                        C30685a.m124438h("play-stop", "procStopWait() real wait time = " + jCurrentTimeMillis2 + ", who = " + strM124451u);
                    }
                }
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: x0 */
    public static void m123742x0(Message message) {
        String strM124451u = C30685a.m124451u(2);
        synchronized (C40425e.m164302a()) {
            C40425e.m164302a().m164303b(0);
            C30496d.m123640d().m123653n(message);
            try {
                if (C40425e.m164302a().f147431a == 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C40425e.m164302a().wait(3000L);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (C40421a.m164298a().f147373a == 0) {
                        C30685a.m124438h("play-stop", "procTimeoutWait() call TimeoutLockObject.getInstance().wait(3000) timeout, who=" + strM124451u);
                    } else {
                        C30685a.m124438h("play-stop", "procTimeoutWait() real wait time = " + jCurrentTimeMillis2 + ", who = " + strM124451u);
                    }
                }
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: I */
    public void m123752I(String str, String str2) {
        C40427g.f147537a = 1;
        C40427g.m164308e(0);
        C40428h.m164326k(null);
        C40428h.m164333r(str2);
        C30531d c30531d = this.f116195Y0;
        if (c30531d != null) {
            c30531d.m123849g(str);
        }
        C30529b c30529b = this.f116193X0;
        if (c30529b != null) {
            c30529b.m123835g(str);
        }
        SystemClock.sleep(80L);
    }

    /* renamed from: R */
    public final void m123768R(short s11, int i11, byte[] bArr) {
        bArr[0] = -1;
        bArr[1] = (byte) (i11 & 255);
        bArr[2] = 0;
        bArr[3] = (byte) (s11 & 255);
        bArr[4] = (byte) ((s11 >> 8) & 255);
        bArr[5] = 100;
        bArr[6] = 0;
        bArr[7] = 0;
        bArr[8] = 0;
        bArr[9] = 0;
        bArr[10] = 0;
        bArr[11] = 0;
        bArr[12] = 0;
    }

    /* renamed from: T */
    public void m123771T(byte[] bArr) {
        int iM124462a = C30688d.m124462a(new byte[]{bArr[7], bArr[8], bArr[9], bArr[10]});
        C30688d.m124462a(new byte[]{bArr[13], bArr[14], bArr[15], bArr[16]});
        short sM124465d = C30688d.m124465d(new byte[]{bArr[18], bArr[19]});
        short sM124465d2 = C30688d.m124465d(new byte[]{bArr[20], bArr[21]});
        C40428h.f147568O = (C40428h.f147569P == sM124465d && C40428h.f147570Q == sM124465d2) ? 0 : 1;
        C40428h.f147569P = sM124465d;
        C40428h.f147570Q = sM124465d2;
        if ((bArr.length > 41 ? bArr[41] : (byte) 0) != 2 || C40428h.f147573T == 1) {
            if (AppStatusManager.m123673q() || C40428h.f147573T == 1) {
                if (AppStatusManager.m123673q()) {
                    C40428h.f147560G = bArr[17];
                    if (iM124462a >= 23) {
                        C40428h.f147562I = bArr[35];
                    } else {
                        C40428h.f147562I = (byte) 0;
                    }
                    C40428h.f147563J = sM124465d;
                    C40428h.f147564K = sM124465d2;
                    if (C40428h.f147565L == 0 || C40428h.f147566M == 0) {
                        C40428h.f147565L = sM124465d;
                        C40428h.f147566M = sM124465d2;
                    }
                } else if (C40428h.f147573T != 1) {
                    return;
                }
                f116164w1 = System.currentTimeMillis();
            }
        }
    }

    /* renamed from: a1 */
    public void m123780a1(C40132c c40132c) throws InterruptedException {
        int i11;
        int i12;
        String string;
        boolean z11;
        VideoRecordThread videoRecordThread;
        int i13;
        MediaProjection mediaProjection;
        AppStatusManager.EnumAppStatus enumAppStatusM123657a = AppStatusManager.m123657a();
        AppStatusManager.EnumAppStatus enumAppStatus = AppStatusManager.EnumAppStatus.played_mirror;
        if (enumAppStatus == enumAppStatusM123657a) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 4098;
            messageObtain.arg1 = 0;
            m123742x0(messageObtain);
            Log.e(f116152k1, "dealMirrorPlay check failed,now is played_mirror ,AppStatus=" + enumAppStatusM123657a + "rstCode =1");
            return;
        }
        String str = f116152k1;
        Log.e(str, "dealMirrorPlay enter,before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a());
        AppStatusManager.m123660d(AppStatusManager.EnumAppStatus.playing_mirror, c40132c.f146253e.toString());
        Log.e(str, "dealMirrorPlay enter,after call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a());
        C40132c c40132cM123781b0 = m123781b0(c40132c, f116157p1);
        if (c40132cM123781b0 == null) {
            Log.e(str, "dealMirrorPlay before call setAppStatus(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =2");
            AppStatusManager.m123659c(AppStatusManager.EnumAppStatus.stoping_mirror);
            Log.e(str, "dealMirrorPlay after call setAppStatus(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =2");
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 4098;
            messageObtain2.arg1 = 0;
            m123742x0(messageObtain2);
            Log.e(str, "dealMirrorPlay before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =3");
            AppStatusManager.m123660d(AppStatusManager.EnumAppStatus.free, "0.0.0.0");
            Log.e(str, "dealMirrorPlay after call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =3");
            return;
        }
        byte b11 = c40132cM123781b0.f146254f;
        if (b11 == 3 || b11 == 5 || b11 == 6 || b11 == 10) {
            Log.e(str, "dealMirrorPlay before call setAppStatus(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =4");
            AppStatusManager.m123659c(AppStatusManager.EnumAppStatus.stoping_mirror);
            Log.e(str, "dealMirrorPlay after call setAppStatus(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =4");
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = InterfaceC40426f.f147447H;
            messageObtain3.arg1 = 0;
            m123737o0(messageObtain3);
            Log.e(str, "dealMirrorPlay before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =5");
            AppStatusManager.m123660d(AppStatusManager.EnumAppStatus.free, "0.0.0.0");
            Log.e(str, "dealMirrorPlay after call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =5");
            Message messageObtain4 = Message.obtain();
            messageObtain4.what = 4102;
            byte b12 = c40132cM123781b0.f146254f;
            if (b12 == 3) {
                i11 = C30454R.string.airplay_playing;
            } else if (b12 == 5) {
                i11 = C30454R.string.lockmode_playing;
            } else {
                if (b12 != 6) {
                    if (b12 == 10) {
                        i11 = C30454R.string.is_one_cast_multi_mode;
                    }
                    C40428h.f147595h0.sendMessage(messageObtain4);
                    C40430j.m164343f(c40132cM123781b0);
                    return;
                }
                i11 = C30454R.string.masterpapa_playing;
            }
            messageObtain4.obj = getText(i11);
            C40428h.f147595h0.sendMessage(messageObtain4);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b11 == 4) {
            Log.e(str, "dealMirrorPlay before call setAppStatus(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =6");
            AppStatusManager.m123659c(AppStatusManager.EnumAppStatus.stoping_mirror);
            Log.e(str, "dealMirrorPlay after call setAppStatus(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =6");
            Message messageObtain5 = Message.obtain();
            messageObtain5.what = InterfaceC40426f.f147447H;
            messageObtain5.arg1 = 0;
            m123737o0(messageObtain5);
            Log.e(str, "dealMirrorPlay before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =7");
            AppStatusManager.m123660d(AppStatusManager.EnumAppStatus.free, "0.0.0.0");
            Log.e(str, "dealMirrorPlay after call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =7");
            C30496d.m123640d().m123646g(InterfaceC40426f.f147457M);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        byte[] bArr = c40132cM123781b0.f146259k;
        int iM124462a = C30688d.m124462a(new byte[]{bArr[14], bArr[15], bArr[16], bArr[17]});
        byte[] bArr2 = c40132cM123781b0.f146259k;
        int iM124462a2 = C30688d.m124462a(new byte[]{bArr2[18], bArr2[19], bArr2[20], bArr2[21]});
        byte[] bArr3 = c40132cM123781b0.f146259k;
        int iM124462a3 = C30688d.m124462a(new byte[]{bArr3[45], bArr3[46], bArr3[47], bArr3[48]});
        Log.d(str, "dealMirrorPlay() get , server_port = " + iM124462a + ",udp_audio_port = " + iM124462a2 + ", tcp_audio_port = " + iM124462a3);
        byte[] bArr4 = c40132cM123781b0.f146259k;
        short sM124465d = C30688d.m124465d(new byte[]{bArr4[22], bArr4[23]});
        byte[] bArr5 = c40132cM123781b0.f146259k;
        short sM124465d2 = C30688d.m124465d(new byte[]{bArr5[24], bArr5[25]});
        C40428h.f147569P = sM124465d;
        C40428h.f147570Q = sM124465d2;
        C40428h.f147559F = sM124465d > sM124465d2 ? (byte) 0 : (byte) 1;
        DeviceInfo deviceInfoM164321f = C40428h.m164321f(c40132cM123781b0.f146253e.toString());
        if (deviceInfoM164321f != null && deviceInfoM164321f.isUsePinCode == 1) {
            deviceInfoM164321f.INI_PINCODE = 0;
            deviceInfoM164321f.PINCODE = 0;
            deviceInfoM164321f.isUsePinCode = (byte) 0;
            C40428h.f147608t = 0;
        }
        if (this.f116176K != null) {
            byte[] bArr6 = c40132cM123781b0.f146259k;
            C40428h.f147560G = bArr6[13];
            if (c40132cM123781b0.f146257i >= 27) {
                C40428h.f147562I = bArr6[39];
            } else {
                C40428h.f147562I = (byte) 0;
            }
            C40428h.f147563J = sM124465d;
            C40428h.f147564K = sM124465d2;
            if (C40428h.f147565L == 0 || C40428h.f147566M == 0) {
                C40428h.f147565L = sM124465d;
                C40428h.f147566M = sM124465d2;
            }
            Log.i("screen_count", "dealMirrorPlay() receiver info: cur_receiverScreenCount=" + ((int) C40428h.f147560G) + ",receiver_has_AppointSenderWH=" + ((int) C40428h.f147562I));
            if (C40428h.f147610v > 1) {
                ApplicationC0064a.m247b().m253f();
            }
            if (C40428h.f147610v < 7 || iM124462a3 == 0) {
                i12 = iM124462a;
                VideoRecordThread videoRecordThread2 = this.f116176K;
                MediaProjection mediaProjection2 = this.f116177L;
                string = c40132cM123781b0.f146253e.toString();
                z11 = false;
                videoRecordThread = videoRecordThread2;
                i13 = iM124462a2;
                mediaProjection = mediaProjection2;
            } else {
                VideoRecordThread videoRecordThread3 = this.f116176K;
                MediaProjection mediaProjection3 = this.f116177L;
                string = c40132cM123781b0.f146253e.toString();
                z11 = true;
                i12 = iM124462a;
                videoRecordThread = videoRecordThread3;
                i13 = iM124462a3;
                mediaProjection = mediaProjection3;
            }
            int iM124009c = videoRecordThread.m124009c(mediaProjection, string, i12, i13, z11);
            Log.i(str, "dealMirrorPlay() called videoRecordThread.startPlayMirror(), result=" + iM124009c);
            if (iM124009c != 0) {
                c40132cM123781b0.f146249a = (short) 5;
                m123819v1(c40132cM123781b0);
                Log.e(str, "dealMirrorPlay before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =8");
                AppStatusManager.m123659c(AppStatusManager.EnumAppStatus.stoping_mirror);
                Log.e(str, "dealMirrorPlay after call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =8");
                Message messageObtain6 = Message.obtain();
                messageObtain6.what = InterfaceC40426f.f147447H;
                messageObtain6.arg1 = 0;
                m123737o0(messageObtain6);
                Log.e(str, "dealMirrorPlay before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =9");
                AppStatusManager.m123660d(AppStatusManager.EnumAppStatus.free, "0.0.0.0");
                Log.e(str, "dealMirrorPlay after call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =9");
                C40430j.m164343f(c40132cM123781b0);
                return;
            }
            Message messageObtain7 = Message.obtain();
            messageObtain7.what = InterfaceC40426f.f147445G;
            messageObtain7.arg1 = 0;
            m123701A(messageObtain7);
            C30686b.m124459h("spkey_last_play_ip", c40132cM123781b0.f146253e.toString());
            f116164w1 = System.currentTimeMillis();
            Log.e(str, "dealMirrorPlay exit,before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =0");
            AppStatusManager.m123660d(enumAppStatus, c40132cM123781b0.f146253e.toString());
            Log.e(str, "dealMirrorPlay exit,after call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =0");
        }
        C40430j.m164343f(c40132cM123781b0);
    }

    /* renamed from: e */
    public int m123786e(String str, String str2) {
        int i11;
        if (str == null || str.equals("") || str.equals("0.0.0.0")) {
            return 1;
        }
        String str3 = f116152k1;
        Log.e(str3, "openTcpSocketAndTryConnect() ip=" + str + ", pincode = " + str2 + ", supportTcp = " + ((int) C40428h.m164334s()));
        if (str.equals("") || str.equals("0.0.0.0")) {
            i11 = 1;
        } else if (1 != C40428h.m164334s()) {
            i11 = 0;
        } else if (this.f116193X0 == null || this.f116195Y0 == null) {
            i11 = 2;
        } else {
            Log.i(str3, "mClientCmdTcpThreadMgr.createTcpConnect() ip=" + str);
            if (this.f116193X0.m123833c(str) != 0) {
                i11 = 3;
            } else {
                Log.i(str3, "mClientCmdTcpThreadMgr.createTcpConnect() ip=" + str);
                if (this.f116195Y0.m123848c(str) != 0) {
                    i11 = 4;
                } else {
                    f116164w1 = System.currentTimeMillis();
                    C30685a.m124438h(str3, "openTcpSocketBeforeConnect() ip=" + str);
                    i11 = 0;
                }
            }
        }
        if (i11 != 0) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 4240;
            messageObtain.arg1 = 1;
            messageObtain.obj = str;
            C30496d.m123640d().m123655p(messageObtain, 0L);
            return i11;
        }
        f116164w1 = System.currentTimeMillis();
        if (!TextUtils.isEmpty(str2)) {
            m123809r0(str, str2);
            return 0;
        }
        Log.i(str3, "sendGetPincodeStatusCmd() info:  dst_ip=" + str);
        m123769S((short) 179, str, 6889);
        return 0;
    }

    @Override // android.app.Service
    public void onDestroy() throws IOException {
        C30685a.m124438h("lifecycle", new Object[0]);
        Log.e(f116152k1, "----onDestroy----");
        VideoRecordThread videoRecordThread = this.f116176K;
        if (videoRecordThread != null) {
            videoRecordThread.m124006N();
        }
        C30575c c30575c = this.f116175J;
        if (c30575c != null) {
            c30575c.m124061A();
        }
        VolumeChangeReceiver volumeChangeReceiver = this.f116201b;
        volumeChangeReceiver.getClass();
        unregisterReceiver(volumeChangeReceiver);
        C30691g.m124481a();
        System.exit(0);
        super.onDestroy();
    }

    /* renamed from: u */
    public void m123815u(byte b11, int i11, int i12, int i13, int i14) {
        m123817v(b11, i11, i12, i13, i14, 0, 0);
    }

    /* renamed from: v0 */
    public void m123818v0() {
        C40428h.f147608t = 0;
        if (m123782c() == 0) {
            m123824y0(C40428h.f147602n);
        } else {
            Intent intent = new Intent(this, (Class<?>) ActivityC30644b.class);
            intent.setFlags(268435456);
            startActivity(intent);
        }
        C30496d.m123640d().m123647h(MainActivityNew.class.hashCode(), 4212);
    }

    /* renamed from: w */
    public void m123820w(float f11, float f12, float f13) {
        this.f116171F = (byte) 0;
        this.f116167C = f11;
        this.f116169D = f12;
        this.f116170E = f13;
        this.f116172G = (byte) 0;
        this.f116173H = (byte) 0;
        m123766Q((short) 35, EnumMovieType.photo.value, AppStatusManager.m123658b(), 6889);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EnumMovieType {
        nothing(0),
        video(1),
        music(2),
        photo(3);

        public int value;

        EnumMovieType(int i11) {
            this.value = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.UdpService$h */
    public class BinderC30510h extends Binder {
        public BinderC30510h(UdpService udpService) {
        }
    }

    static {
        System.currentTimeMillis();
        f116164w1 = System.currentTimeMillis();
    }

    /* renamed from: Z */
    public static long m123715Z(UdpService udpService) {
        udpService.f116179N.lock();
        long j11 = udpService.f116178M;
        udpService.f116179N.unlock();
        return j11;
    }

    /* renamed from: A0 */
    public void m123743A0(String str, String str2) {
        Log.i(f116152k1, "sendInputCmd() info:dst_ip=" + str + ",cmdId =197 , content = " + str2);
        C40132c c40132cM164339b = C40430j.m164339b();
        c40132cM164339b.f146249a = (short) 197;
        c40132cM164339b.f146251c = 0;
        c40132cM164339b.f146250b = m123808r();
        StringBuilder sb2 = c40132cM164339b.f146253e;
        sb2.delete(0, sb2.length());
        c40132cM164339b.f146253e.append(str);
        c40132cM164339b.f146252d = 6889;
        this.f116196Z = str2;
        m123819v1(c40132cM164339b);
    }

    /* renamed from: B0 */
    public void m123744B0(C40132c c40132c) throws InterruptedException {
        String str = f116152k1;
        Log.i(str, "dealDocumentPlay()  cmdId = " + ((int) c40132c.f146249a));
        C40132c c40132cM123781b0 = m123781b0(c40132c, f116157p1);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("dealDocumentPlay blockTakeAfterSendCmd  cmdInfo = null is ");
        sb2.append(c40132cM123781b0 == null);
        Log.i(str, sb2.toString());
        if (c40132cM123781b0 == null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 4098;
            messageObtain.arg1 = 0;
            m123742x0(messageObtain);
            return;
        }
        Log.i(str, "dealDocumentPlay blockTakeAfterSendCmd  cmdInfo = " + ((int) c40132cM123781b0.f146249a) + " , cmdInfo.result = " + ((int) c40132cM123781b0.f146254f));
        byte b11 = c40132cM123781b0.f146254f;
        if (b11 == 4) {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147457M);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b11 == 5) {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147518q0);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b11 == 6) {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147520r0);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b11 == 7) {
            C30496d.m123640d().m123646g(4216);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b11 == 8) {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147526u0);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b11 == 9) {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147516p0);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b11 == 10) {
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = InterfaceC40426f.f147472T0;
            messageObtain2.obj = getText(C30454R.string.is_one_cast_multi_mode);
            C30496d.m123640d().m123653n(messageObtain2);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b11 == 16) {
            C30496d.m123640d().m123646g(4232);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        DeviceInfo deviceInfoM164321f = C40428h.m164321f(c40132cM123781b0.f146253e.toString());
        if (deviceInfoM164321f != null && deviceInfoM164321f.isUsePinCode == 1) {
            deviceInfoM164321f.INI_PINCODE = 0;
            deviceInfoM164321f.PINCODE = 0;
            deviceInfoM164321f.isUsePinCode = (byte) 0;
            C40428h.f147608t = 0;
        }
        C30496d.m123640d().m123646g(4215);
        C40430j.m164343f(c40132cM123781b0);
    }

    /* renamed from: E0 */
    public void m123745E0() {
        Log.i(f116152k1, "sendMirrorStop()");
        if (AppStatusManager.m123664h()) {
            m123769S((short) 5, AppStatusManager.m123658b(), 6889);
            return;
        }
        C30685a.m124434d("refuse send stop because AppStatus=" + AppStatusManager.m123657a());
    }

    /* renamed from: F */
    public void m123746F(String str) {
        Log.i(f116152k1, "sendCameraPhotoStop()  cmdId = 201");
        C40132c c40132cM164339b = C40430j.m164339b();
        c40132cM164339b.f146249a = (short) 201;
        c40132cM164339b.f146251c = 0;
        c40132cM164339b.f146250b = m123808r();
        StringBuilder sb2 = c40132cM164339b.f146253e;
        sb2.delete(0, sb2.length());
        c40132cM164339b.f146253e.append(str);
        c40132cM164339b.f146252d = 6889;
        m123819v1(c40132cM164339b);
    }

    /* renamed from: F0 */
    public void m123747F0(int i11) {
        this.f116183Q = i11;
        Log.i(f116152k1, "sendMovieVoladd() AppStatus=" + AppStatusManager.m123657a() + "; vol_progress=" + i11);
        m123760N((short) 27);
    }

    /* renamed from: G */
    public void m123748G(String str, int i11) {
        Log.i(f116152k1, "sendCameraStatusChange() info:dst_ip=" + str + ",cmdId=198 , status = " + i11);
        this.f116168C0 = i11;
        if (i11 == 1 || i11 == 13) {
            m123769S((short) 198, str, 6889);
            return;
        }
        C40132c c40132cM164339b = C40430j.m164339b();
        c40132cM164339b.f146249a = (short) 198;
        c40132cM164339b.f146251c = 0;
        c40132cM164339b.f146250b = m123808r();
        StringBuilder sb2 = c40132cM164339b.f146253e;
        sb2.delete(0, sb2.length());
        c40132cM164339b.f146253e.append(str);
        c40132cM164339b.f146252d = 6889;
        m123819v1(c40132cM164339b);
    }

    /* renamed from: G0 */
    public void m123749G0(String str) throws InterruptedException {
        if (str == null || str.equals("") || str.equals("0.0.0.0")) {
            return;
        }
        if (1 != C40428h.m164334s()) {
            Log.e(f116152k1, "sendMobieDevConnectHeartBeatNeedntReply() get_tag_support_tcp != 1, ip=" + str + ", who=" + C30685a.m124451u(2));
        } else {
            if (this.f116193X0 == null || this.f116195Y0 == null) {
                Log.e(f116152k1, "sendMobieDevConnectHeartBeatNeedntReply() failed, mClientCmdTcpThreadMgr=" + this.f116193X0 + ",mClientHeartBeatTcpThreadMgr=" + this.f116195Y0);
                return;
            }
            int iM123828a = C30529b.m123828a();
            int iM123842a = C30531d.m123842a();
            if (iM123828a == 0) {
                this.f116193X0.m123833c(str);
            }
            if (iM123842a == 0) {
                this.f116195Y0.m123848c(str);
            }
        }
        C40132c c40132cM164339b = C40430j.m164339b();
        c40132cM164339b.f146249a = (short) 48;
        c40132cM164339b.f146251c = 0;
        c40132cM164339b.f146250b = m123808r();
        StringBuilder sb2 = c40132cM164339b.f146253e;
        sb2.delete(0, sb2.length());
        c40132cM164339b.f146253e.append(str);
        try {
            f116161t1.put(c40132cM164339b);
        } catch (InterruptedException e11) {
            e11.printStackTrace();
            C40430j.m164343f(c40132cM164339b);
        }
    }

    /* renamed from: H */
    public void m123750H(String str, int i11, int i12, int i13) {
        Log.i(f116152k1, "sendServerScreenRemoteCmd() info:dst_ip=" + str + ",cmdId =" + InterfaceC32369r.f125240s1 + ",cmd_value =" + i11);
        C40132c c40132cM164339b = C40430j.m164339b();
        c40132cM164339b.f146249a = (short) 195;
        c40132cM164339b.f146251c = 0;
        c40132cM164339b.f146250b = m123808r();
        StringBuilder sb2 = c40132cM164339b.f146253e;
        sb2.delete(0, sb2.length());
        c40132cM164339b.f146253e.append(str);
        c40132cM164339b.f146252d = 6889;
        this.f116184R = i11;
        this.f116185S = i12;
        this.f116186T = i13;
        m123819v1(c40132cM164339b);
    }

    /* renamed from: H0 */
    public void m123751H0(String str, int i11) {
        Log.i(f116152k1, "sendRemoteControlStart() info:dst_ip=" + str + ",cmdId=39");
        this.f116191W0 = i11;
        m123769S((short) 39, str, 6889);
    }

    /* renamed from: I0 */
    public void m123753I0(String str, String str2) {
        this.f116165A = "";
        this.f116236z = "";
        this.f116235y = "";
        C40141l c40141l = C40428h.f147603o;
        String str3 = c40141l.f146336i;
        if (str3 != null) {
            this.f116235y = str3;
        }
        String str4 = c40141l.f146337j;
        if (str4 != null) {
            this.f116236z = str4;
        }
        String str5 = c40141l.f146338k;
        if (str5 != null) {
            this.f116165A = str5;
        }
        m123823y(EnumMovieType.music.value, str, str2);
    }

    /* renamed from: J */
    public void m123754J(String str, String str2, long j11, long j12) {
        Log.i(f116152k1, "sendDocumentPlay() info:  dst_ip=" + str + ", document_name=" + str2 + ", size = " + j11 + " , modifiedDate = " + j12);
        if (str2.getBytes().length >= 256) {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147473U);
            return;
        }
        this.f116188V = str2;
        this.f116190W = j11;
        this.f116192X = j12;
        m123769S((short) 19, str, 6889);
    }

    /* renamed from: J0 */
    public void m123755J0(C40132c c40132c) throws InterruptedException {
        String str = f116152k1;
        Log.i(str, "dealGetAPInfoCmd()  cmdId = " + ((int) c40132c.f146249a));
        c40132c.f146253e.getClass();
        C40427g.f147551o = "";
        C40427g.f147552p = "";
        C40132c c40132cM123805q = m123805q(c40132c, f116157p1);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("dealGetAPInfoCmd block3SecondsAfterSendCmd  cmdInfo = null is ");
        sb2.append(c40132cM123805q == null);
        Log.i(str, sb2.toString());
        if (c40132cM123805q == null || c40132cM123805q.f146254f != 1) {
            Log.i(str, "dealGetAPInfoCmd  is ERROR! ");
        } else {
            int iM124464c = C30688d.m124464c(c40132cM123805q.f146259k, 13, 2);
            byte[] bArr = new byte[iM124464c];
            System.arraycopy(c40132cM123805q.f146259k, 15, bArr, 0, iM124464c);
            String str2 = new String(bArr);
            String[] strArrSplit = str2.split("&&");
            if (strArrSplit.length > 0) {
                C40427g.f147551o = strArrSplit[0];
            }
            if (strArrSplit.length > 1) {
                C40427g.f147552p = strArrSplit[1];
            }
            Log.e(str, "dealGetAPInfoCmd()   apInfo = " + str2 + ", apInfoArr length = " + strArrSplit.length);
        }
        C40430j.m164343f(c40132cM123805q);
    }

    /* renamed from: K */
    public void m123756K(String str, String str2, boolean z11) {
        this.f116174I = z11;
        this.f116165A = "";
        this.f116236z = "";
        this.f116235y = "";
        m123823y(EnumMovieType.photo.value, str, str2);
    }

    /* renamed from: L0 */
    public void m123758L0() {
        Log.i(f116152k1, "sendMoviePause() AppStatus=" + AppStatusManager.m123657a());
        m123760N((short) 23);
    }

    /* renamed from: M */
    public void m123759M(C40132c c40132c) throws InterruptedException {
        String str = f116152k1;
        Log.i(str, "dealCameraPhotoPlay()  cmdId = " + ((int) c40132c.f146249a));
        C40132c c40132cM123781b0 = m123781b0(c40132c, f116157p1);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("dealCameraPhotoPlay blockTakeAfterSendCmd  cmdInfo = null is ");
        sb2.append(c40132cM123781b0 == null);
        Log.i(str, sb2.toString());
        if (c40132cM123781b0 == null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 4098;
            messageObtain.arg1 = 0;
            m123742x0(messageObtain);
            return;
        }
        Log.i(str, "dealCameraPhotoPlay blockTakeAfterSendCmd  cmdInfo = " + ((int) c40132cM123781b0.f146249a) + " , cmdInfo.result = " + ((int) c40132cM123781b0.f146254f));
        if (c40132cM123781b0.f146254f > 1) {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147522s0);
        }
        C40430j.m164343f(c40132cM123781b0);
    }

    /* renamed from: N0 */
    public void m123761N0(String str) throws InterruptedException {
        if (str == null || str.equals("") || str.equals("0.0.0.0")) {
            return;
        }
        C40132c c40132cM164339b = C40430j.m164339b();
        c40132cM164339b.f146249a = (short) 48;
        c40132cM164339b.f146251c = 0;
        c40132cM164339b.f146250b = m123808r();
        StringBuilder sb2 = c40132cM164339b.f146253e;
        sb2.delete(0, sb2.length());
        c40132cM164339b.f146253e.append(str);
        try {
            f116161t1.put(c40132cM164339b);
        } catch (InterruptedException e11) {
            e11.printStackTrace();
            C40430j.m164343f(c40132cM164339b);
        }
    }

    /* renamed from: O0 */
    public void m123763O0(String str, int i11) {
        String str2 = f116152k1;
        Log.i(str2, "sendSnapshotCmd() info:  dst_ip=" + str + ", snapshotId=" + i11);
        this.f116182P0 = i11;
        C40132c c40132cM164339b = C40430j.m164339b();
        c40132cM164339b.f146249a = (short) 36;
        c40132cM164339b.f146251c = 0;
        c40132cM164339b.f146250b = m123808r();
        StringBuilder sb2 = c40132cM164339b.f146253e;
        sb2.delete(0, sb2.length());
        c40132cM164339b.f146253e.append(str);
        c40132cM164339b.f146252d = 6889;
        byte[] bArrM124467f = C30688d.m124467f(this.f116182P0);
        byte[] bArr = c40132cM164339b.f146259k;
        bArr[13] = 0;
        bArr[14] = InterfaceC3877j.a.f7822b0;
        bArr[15] = 26;
        bArr[16] = 0;
        bArr[17] = 0;
        System.arraycopy(bArrM124467f, 0, bArr, 18, 4);
        Log.i(str2, "sendSnapshotCmd() data =   " + Arrays.toString(c40132cM164339b.f146259k));
        m123769S((short) 36, str, 6889);
    }

    /* renamed from: P0 */
    public void m123765P0(String str, String str2) {
        Log.i(f116152k1, "sendStartApp() info:dst_ip=" + str + ",cmdId=38 , pkgName = " + str2);
        this.f116199a0 = str2;
        C40132c c40132cM164339b = C40430j.m164339b();
        c40132cM164339b.f146249a = (short) 38;
        c40132cM164339b.f146251c = 0;
        c40132cM164339b.f146250b = m123808r();
        StringBuilder sb2 = c40132cM164339b.f146253e;
        sb2.delete(0, sb2.length());
        c40132cM164339b.f146253e.append(str);
        c40132cM164339b.f146252d = 6889;
        byte[] bArrM124469h = C30688d.m124469h(this.f116199a0, 256);
        byte[] bArrM124467f = C30688d.m124467f(this.f116199a0.getBytes().length);
        byte[] bArr = c40132cM164339b.f146259k;
        bArr[13] = 0;
        System.arraycopy(bArrM124467f, 0, bArr, 14, 4);
        System.arraycopy(bArrM124469h, 0, c40132cM164339b.f146259k, 18, 256);
        m123819v1(c40132cM164339b);
    }

    /* renamed from: Q0 */
    public void m123767Q0(C40132c c40132c) throws InterruptedException {
        byte b11;
        String str = f116152k1;
        Log.i(str, "dealGetApps()  ");
        C40132c c40132cM123781b0 = m123781b0(c40132c, f116157p1);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("dealGetApps()  cmdInfo = null is ");
        sb2.append(c40132cM123781b0 == null);
        Log.i(str, sb2.toString());
        if (c40132cM123781b0 == null || (b11 = c40132cM123781b0.f146254f) == 3 || b11 == 4) {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147478W0);
            return;
        }
        C30514l c30514l = this.f116220j1;
        if (c30514l == null || !c30514l.isAlive()) {
            C30514l c30514l2 = new C30514l(this);
            this.f116220j1 = c30514l2;
            c30514l2.start();
        }
        C40430j.m164343f(c40132cM123781b0);
    }

    /* renamed from: S */
    public final void m123769S(short s11, String str, int i11) throws InterruptedException {
        m123766Q(s11, EnumMovieType.nothing.value, str, i11);
    }

    /* renamed from: S0 */
    public void m123770S0() {
        Log.i(f116152k1, "sendMovieResume() AppStatus=" + AppStatusManager.m123657a());
        m123760N((short) 24);
    }

    /* renamed from: T0 */
    public void m123772T0(String str) {
        if (str == null || str.equals("") || str.equals("0.0.0.0")) {
            return;
        }
        C40132c c40132cM164339b = C40430j.m164339b();
        c40132cM164339b.f146249a = (short) 48;
        c40132cM164339b.f146251c = 1;
        c40132cM164339b.f146250b = m123808r();
        StringBuilder sb2 = c40132cM164339b.f146253e;
        sb2.delete(0, sb2.length());
        c40132cM164339b.f146253e.append(str);
        Log.e("tcp_disconnect_debug", "step_1 sendMobieDevDisconnectNeedntReply() ip=" + str + ", who=" + C30685a.m124451u(2));
        try {
            f116161t1.put(c40132cM164339b);
        } catch (InterruptedException e11) {
            e11.printStackTrace();
            C40430j.m164343f(c40132cM164339b);
        }
    }

    /* renamed from: U0 */
    public void m123774U0(String str, String str2) {
        this.f116165A = "";
        this.f116236z = "";
        this.f116235y = "";
        m123823y(EnumMovieType.video.value, str, str2);
    }

    /* renamed from: V */
    public void m123775V(byte[] bArr, String str) {
        String strTrim;
        if (C30688d.m124465d(new byte[]{bArr[3], bArr[4]}) == 162) {
            C30688d.m124465d(new byte[]{bArr[5], bArr[6]});
            byte b11 = bArr[17];
            byte b12 = bArr[2];
            int i11 = bArr[18] & 255;
            byte bM164317b = C40428h.m164317b(bArr[1]);
            byte b13 = (byte) (bArr[1] & 63);
            byte b14 = bArr[59];
            int iM124464c = C30688d.m124464c(bArr, 60, 4);
            int iM124464c2 = C30688d.m124464c(bArr, 7, 4);
            byte[] bArr2 = {0, 0, 0, 0, 0, 0, 0, 0};
            if (iM124464c2 >= 59) {
                System.arraycopy(bArr, 64, bArr2, 0, 8);
            }
            byte b15 = iM124464c2 >= 60 ? bArr[72] : (byte) 0;
            if (i11 + 19 > bArr.length) {
                return;
            }
            byte[] bArr3 = new byte[i11];
            try {
                System.arraycopy(bArr, 19, bArr3, 0, i11);
                strTrim = new String(bArr3).trim();
            } catch (Exception e11) {
                e11.printStackTrace();
                strTrim = null;
            }
            if (TextUtils.isEmpty(strTrim)) {
                return;
            }
            C40428h.m164327l(strTrim, str, System.currentTimeMillis(), b11, b12, bM164317b, b13, b14, iM124464c, bArr2, b15);
            C30496d.m123640d().m123645f(4208);
            C30496d.m123640d().m123649j(4208, 100L);
            if (str.equals(C40428h.f147602n)) {
                if (b13 > 7) {
                    C30496d.m123640d().m123652m(4099, 0);
                } else {
                    C30496d.m123640d().m123652m(4099, 1);
                }
            }
        }
    }

    /* renamed from: V0 */
    public void m123776V0(C40132c c40132c) throws InterruptedException {
        String str = f116152k1;
        Log.i(str, "dealGetPincodeStatusCmd()  cmdId = " + ((int) c40132c.f146249a));
        String string = c40132c.f146253e.toString();
        C40132c c40132cM123805q = m123805q(c40132c, f116157p1);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("dealGetPincodeStatusCmd block3SecondsAfterSendCmd  cmdInfo = null is ");
        sb2.append(c40132cM123805q == null);
        Log.i(str, sb2.toString());
        if (c40132cM123805q == null) {
            m123826z0(string, 1);
            C40430j.m164343f(c40132cM123805q);
            return;
        }
        byte b11 = c40132cM123805q.f146254f;
        Log.i(str, "dealGetPincodeStatusCmd blockTakeAfterSendCmd  cmdInfo = " + ((int) c40132cM123805q.f146249a) + " , cmdInfo.result = " + ((int) c40132cM123805q.f146254f) + ", pincodeLength = " + ((int) b11));
        Message messageObtain = Message.obtain();
        if (b11 > 0) {
            messageObtain.what = InterfaceC40426f.f147442E0;
            messageObtain.arg1 = b11;
            messageObtain.obj = string;
            C30496d.m123640d().m123655p(messageObtain, 0L);
        } else {
            m123826z0(string, 0);
        }
        C40430j.m164343f(c40132cM123805q);
    }

    /* renamed from: X0 */
    public void m123777X0() {
        Log.i(f116152k1, "sendMovieStop()");
        m123760N((short) 22);
    }

    /* renamed from: Y0 */
    public void m123778Y0(String str) {
        Log.i(f116152k1, "sendServerScreenPlay() info:dst_ip=" + str + ",cmdId=8");
        m123769S((short) 8, str, 6889);
    }

    /* renamed from: Z0 */
    public void m123779Z0(String str, String str2) {
        RelativeLayout relativeLayout;
        if (this.f116200a1 != null && (relativeLayout = this.f116203b1) != null && relativeLayout.isShown()) {
            TextView textView = this.f116206c1;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getString(C30454R.string.input_connect));
            sb2.append("<br>");
            sb2.append(String.format(getString(C30454R.string.wifi_name).toString(), "<font color='#66ff66'>" + str + "</font>"));
            sb2.append("<br>");
            sb2.append(String.format(getString(C30454R.string.wifi_pwd).toString(), "<font color='#66ff66'>" + str2 + "</font>"));
            textView.setText(Html.fromHtml(sb2.toString()));
            this.f116206c1.postDelayed(new RunnableC30503a(), 60000L);
            return;
        }
        this.f116200a1 = (WindowManager) getSystemService("window");
        RelativeLayout relativeLayout2 = (RelativeLayout) LayoutInflater.from(this).inflate(C30454R.layout.layout_wifi_info, (ViewGroup) null);
        this.f116203b1 = relativeLayout2;
        this.f116206c1 = (TextView) relativeLayout2.findViewById(C30454R.id.tv_wifi_info);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f116208d1 = layoutParams;
        layoutParams.type = Build.VERSION.SDK_INT >= 26 ? 2038 : 2003;
        layoutParams.format = 1;
        layoutParams.flags = 520;
        layoutParams.gravity = 53;
        layoutParams.x = 0;
        layoutParams.y = 0;
        layoutParams.width = -2;
        layoutParams.height = -2;
        this.f116200a1.addView(this.f116203b1, layoutParams);
        this.f116206c1.setOnTouchListener(new ViewOnTouchListenerC30534g(this));
        TextView textView2 = this.f116206c1;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(getString(C30454R.string.input_connect));
        sb3.append("<br>");
        sb3.append(String.format(getString(C30454R.string.wifi_name).toString(), "<font color='#66ff66'>" + str + "</font>"));
        sb3.append("<br>");
        sb3.append(String.format(getString(C30454R.string.wifi_pwd).toString(), "<font color='#66ff66'>" + str2 + "</font>"));
        textView2.setText(Html.fromHtml(sb3.toString()));
        this.f116206c1.postDelayed(new RunnableC30504b(), 60000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x018f  */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C40132c m123781b0(C40132c c40132c, BlockingQueue<C40132c> blockingQueue) throws InterruptedException {
        C40132c c40132c2;
        long jCurrentTimeMillis;
        C40132c c40132cPoll;
        char c11;
        String str;
        StringBuilder sb2;
        C40132c c40132c3 = c40132c;
        short s11 = c40132c3.f146250b;
        int i11 = c40132c3.f146251c;
        try {
            f116156o1.put(c40132c3);
            try {
                Log.w(f116152k1, "blockTakeAfterSendCmd() info: block-start: block until received reply or  deal_cmd_queue.poll timeout ------");
                jCurrentTimeMillis = 15000;
                c40132cPoll = null;
                c11 = 1;
            } catch (InterruptedException e11) {
                e = e11;
                c40132c2 = null;
            }
        } catch (InterruptedException e12) {
            e = e12;
        }
        while (true) {
            if (jCurrentTimeMillis <= 0) {
                c40132c2 = null;
                break;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            c40132cPoll = blockingQueue.poll(jCurrentTimeMillis, TimeUnit.MILLISECONDS);
            if (c40132cPoll == null) {
                try {
                    jCurrentTimeMillis -= System.currentTimeMillis() - jCurrentTimeMillis2;
                } catch (InterruptedException e13) {
                    e = e13;
                    c40132c3 = null;
                    c40132c2 = null;
                    e.printStackTrace();
                    if (c40132c3 != null) {
                    }
                    return c40132c2;
                }
            } else {
                String str2 = f116152k1;
                StringBuilder sb3 = new StringBuilder();
                c40132c2 = null;
                try {
                    sb3.append("blockTakeAfterSendCmd() info: block-stop: cmdInfo.result = ");
                    sb3.append((int) c40132cPoll.f146254f);
                    Log.w(str2, sb3.toString());
                    C41514a.m167930a().m167931b("CmdTake", C40132c.class).postValue(c40132cPoll);
                } catch (InterruptedException e14) {
                    e = e14;
                    c40132c3 = c40132c2;
                    e.printStackTrace();
                    if (c40132c3 != null) {
                    }
                    return c40132c2;
                }
                if (c40132cPoll.f146250b == s11) {
                    byte b11 = c40132cPoll.f146254f;
                    if (b11 == 1) {
                        c11 = c40132cPoll.f146251c == i11 ? (char) 0 : (char) 3;
                    } else if (b11 == 3 || b11 == 4 || b11 == 5 || b11 == 6 || b11 == 7 || b11 == 8 || b11 == 9 || b11 == 10 || b11 == 16 || b11 == 17 || b11 == 18 || b11 == 19 || b11 == 20 || b11 == 21) {
                        c11 = 5;
                    } else if (c40132cPoll.f146249a != 179) {
                        c11 = 2;
                    }
                    if (c40132c3 != null) {
                        C40430j.m164343f(c40132c3);
                    }
                    return c40132c2;
                }
                Log.w(str2, "blockTakeAfterSendCmd() info: block-ing: receive cmdIndex=" + ((int) c40132cPoll.f146250b) + ",send cmdIndex=" + ((int) s11));
                C40430j.m164343f(c40132cPoll);
                jCurrentTimeMillis -= System.currentTimeMillis() - jCurrentTimeMillis2;
                c40132cPoll = null;
                c11 = 4;
            }
        }
        if (c11 != 0) {
            if (1 == c11) {
                Log.w(f116152k1, "blockTakeAfterSendCmd() info: block-stop: tag_cmd_excute=1,deal_cmd_queue.poll()=null is real timeout or Client didn't reply !");
                return c40132c2;
            }
            if (2 == c11) {
                Log.w(f116152k1, "blockTakeAfterSendCmd() info: block-stop: tag_cmd_excute=2,receive cmdInfo=" + c40132cPoll);
                C40430j.m164343f(c40132cPoll);
                return c40132c2;
            }
            if (3 == c11) {
                Log.w(f116152k1, "blockTakeAfterSendCmd() info: block-stop: tag_cmd_excute=3,receive cmdInfo.movieType!=cmd.movieType (movieType is unavailbility ) cmd.movieType=" + i11 + ",cmdInfo.movieType=" + c40132cPoll.f146251c);
                C40430j.m164343f(c40132cPoll);
                return c40132c2;
            }
            if (4 == c11) {
                Log.w(f116152k1, "blockTakeAfterSendCmd() info: block-stop: tag_cmd_excute=4,receive while() timeout end");
            } else if (5 == c11) {
                str = f116152k1;
                sb2 = new StringBuilder();
                sb2.append("blockTakeAfterSendCmd() info: block-stop: tag_cmd_excute=5,receive cmdInfo=");
                sb2.append(c40132cPoll);
            }
            c40132c3 = c40132c2;
            if (c40132c3 != null) {
            }
            return c40132c2;
        }
        str = f116152k1;
        sb2 = new StringBuilder();
        sb2.append("blockTakeAfterSendCmd() info: block-stop: tag_cmd_excute=0,receive cmdInfo=");
        sb2.append(c40132cPoll);
        Log.w(str, sb2.toString());
        return c40132cPoll;
    }

    /* renamed from: c */
    public int m123782c() throws IOException {
        Intent intent = this.f116181P;
        if (intent == null) {
            C30685a.m124438h(f116152k1, "getMediaProjection failed, mProjectionResultData == null");
            return 2;
        }
        try {
            this.f116177L = this.f116180O.getMediaProjection(-1, intent);
            return 0;
        } catch (Exception e11) {
            C30685a.m124438h(f116152k1, "getMediaProjection failed, rstCode=3,e=" + e11.toString());
            e11.printStackTrace();
            return 3;
        }
    }

    /* renamed from: c1 */
    public void m123783c1() {
        Log.i(f116152k1, "sendMovieVolsub() AppStatus=" + AppStatusManager.m123657a());
        m123760N((short) 26);
    }

    /* renamed from: d0 */
    public void m123784d0() {
        try {
            if (this.f116200a1 == null || !this.f116203b1.isShown()) {
                return;
            }
            this.f116200a1.removeView(this.f116203b1);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: d1 */
    public void m123785d1(String str) {
        Log.i(f116152k1, "sendServerScreenStop() info:dst_ip=" + str + ",cmdId=9");
        C40132c c40132cM164339b = C40430j.m164339b();
        c40132cM164339b.f146249a = (short) 9;
        c40132cM164339b.f146251c = 0;
        c40132cM164339b.f146250b = m123808r();
        StringBuilder sb2 = c40132cM164339b.f146253e;
        sb2.delete(0, sb2.length());
        c40132cM164339b.f146253e.append(str);
        c40132cM164339b.f146252d = 6889;
        m123819v1(c40132cM164339b);
    }

    /* renamed from: e0 */
    public void m123787e0(int i11) throws InterruptedException, IOException {
        Log.i(f116152k1, "sendMirrorStop(stop_type)");
        if (AppStatusManager.m123664h()) {
            m123762O((short) 5, EnumMovieType.nothing.value, i11, AppStatusManager.m123658b(), 6889);
        } else {
            C30685a.m124434d("refuse send stop because AppStatus=" + AppStatusManager.m123657a());
        }
    }

    /* renamed from: e1 */
    public void m123788e1(C40132c c40132c) throws InterruptedException {
        StringBuilder sb2;
        int i11 = c40132c.f146260l;
        String str = f116152k1;
        Log.e(str, "dealMirrorStop enter. stop_type=" + i11);
        if (100 == i11) {
            VideoRecordThread videoRecordThread = this.f116176K;
            if (videoRecordThread != null) {
                videoRecordThread.m124005L();
            }
            Log.e(str, "dealMirrorStop accept CMD_MIRROR_STOP,before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a());
            AppStatusManager.m123659c(AppStatusManager.EnumAppStatus.stoping_mirror);
            Log.e(str, "dealMirrorStop accept CMD_MIRROR_STOP,after call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a());
            Message messageObtain = Message.obtain();
            messageObtain.what = InterfaceC40426f.f147447H;
            messageObtain.arg1 = 0;
            m123737o0(messageObtain);
            Log.e(str, "dealMirrorStop accept CMD_MIRROR_STOP,before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a());
            AppStatusManager.m123660d(AppStatusManager.EnumAppStatus.free, "0.0.0.0");
            sb2 = new StringBuilder();
            sb2.append("dealMirrorStop accept CMD_MIRROR_STOP,after call setAppStatusIP(),AppStatus=");
        } else {
            Log.e(str, "dealMirrorStop enter. before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "; stop_type=" + i11);
            AppStatusManager.m123659c(AppStatusManager.EnumAppStatus.stoping_mirror);
            Log.e(str, "dealMirrorStop enter. after call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "; stop_type=" + i11);
            VideoRecordThread videoRecordThread2 = this.f116176K;
            if (videoRecordThread2 != null) {
                videoRecordThread2.m124005L();
            }
            m123819v1(c40132c);
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = InterfaceC40426f.f147447H;
            messageObtain2.arg1 = 0;
            m123737o0(messageObtain2);
            Log.e(str, "dealMirrorStop exit. before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a());
            AppStatusManager.m123660d(AppStatusManager.EnumAppStatus.free, "0.0.0.0");
            sb2 = new StringBuilder();
            sb2.append("dealMirrorStop exit. after call setAppStatusIP(),AppStatus=");
        }
        sb2.append(AppStatusManager.m123657a());
        Log.e(str, sb2.toString());
    }

    /* renamed from: g0 */
    public void m123789g0(String str) {
        Log.i(f116152k1, "sendGetApps() info:dst_ip=" + str + ",cmdId=37");
        m123769S((short) 37, str, 6889);
    }

    /* renamed from: h0 */
    public void m123791h0(String str, int i11) {
        Log.i(f116152k1, "sendStartApp() info:dst_ip=" + str + ",cmdId=38 , rotation = " + i11);
        this.f116202b0 = i11;
        C40132c c40132cM164339b = C40430j.m164339b();
        c40132cM164339b.f146249a = (short) 40;
        c40132cM164339b.f146251c = 0;
        c40132cM164339b.f146250b = m123808r();
        StringBuilder sb2 = c40132cM164339b.f146253e;
        sb2.delete(0, sb2.length());
        c40132cM164339b.f146253e.append(str);
        c40132cM164339b.f146252d = 6889;
        byte[] bArrM124467f = C30688d.m124467f(this.f116202b0);
        byte[] bArr = c40132cM164339b.f146259k;
        bArr[13] = 0;
        System.arraycopy(bArrM124467f, 0, bArr, 14, 4);
        m123819v1(c40132cM164339b);
    }

    /* renamed from: h1 */
    public void m123792h1(String str) {
        Log.e(f116152k1, "sendStopAllNotify() dst_ip=" + str + ", who=" + C30685a.m124451u(2));
        VideoRecordThread videoRecordThread = this.f116176K;
        if (videoRecordThread != null) {
            videoRecordThread.m124005L();
        }
        m123764P((short) 5, EnumMovieType.nothing.value, str);
        m123764P((short) 22, EnumMovieType.video.value, str);
        m123764P((short) 22, EnumMovieType.music.value, str);
        m123764P((short) 22, EnumMovieType.photo.value, str);
        C40428h.f147603o.m163124a();
        AppStatusManager.m123660d(AppStatusManager.EnumAppStatus.free, "0.0.0.0");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0152  */
    /* renamed from: i1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m123794i1(C40132c c40132c) throws InterruptedException, IOException {
        C40132c c40132c2;
        C40132c c40132cPoll;
        char c11;
        C40132c c40132c3 = c40132c;
        int i11 = c40132c3.f146260l;
        String string = c40132c3.f146253e.toString();
        BlockingQueue<C40132c> blockingQueue = f116162u1;
        short s11 = c40132c3.f146250b;
        long j11 = 0;
        try {
            f116161t1.put(c40132c3);
            try {
                C30685a.m124450t(f116152k1, "blockTakeAfterSendConnectCmd() info: block-start: block until received reply or  deal_cmd_queue.poll timeout ------");
                long jCurrentTimeMillis = 1000;
                c40132cPoll = null;
                c11 = 1;
                while (true) {
                    if (jCurrentTimeMillis <= j11) {
                        break;
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    c40132cPoll = blockingQueue.poll(jCurrentTimeMillis, TimeUnit.MILLISECONDS);
                    if (c40132cPoll == null) {
                        jCurrentTimeMillis -= System.currentTimeMillis() - jCurrentTimeMillis2;
                    } else {
                        String str = f116152k1;
                        Log.w(str, "blockTakeAfterSendConnectCmd() info: block-stop: cmdInfo.result = " + ((int) c40132cPoll.f146254f));
                        if (c40132cPoll.f146250b != s11) {
                            C30685a.m124450t(str, "blockTakeAfterSendConnectCmd() info: block-ing: receive cmdIndex=" + ((int) c40132cPoll.f146250b) + ",send cmdIndex=" + ((int) s11));
                            C40430j.m164343f(c40132cPoll);
                            jCurrentTimeMillis -= System.currentTimeMillis() - jCurrentTimeMillis2;
                            c40132cPoll = null;
                            j11 = 0;
                            c11 = 4;
                        } else if (c40132cPoll.f146254f == 1) {
                            c11 = 0;
                        }
                    }
                }
            } catch (InterruptedException e11) {
                e = e11;
                c40132c3 = null;
                e.printStackTrace();
                if (c40132c3 != null) {
                }
                c40132c2 = null;
                Message messageObtain = Message.obtain();
                if (c40132c2 == null) {
                }
            }
        } catch (InterruptedException e12) {
            e = e12;
        }
        if (c11 == 0) {
            C30685a.m124450t(f116152k1, "blockTakeAfterSendConnectCmd() info: block-stop: tag_cmd_excute=0,receive cmdInfo=" + c40132cPoll);
            c40132c2 = c40132cPoll;
            Message messageObtain2 = Message.obtain();
            if (c40132c2 == null) {
                messageObtain2.what = 4240;
                messageObtain2.arg1 = i11;
                C30496d.m123640d().m123655p(messageObtain2, 0L);
                return;
            }
            f116164w1 = System.currentTimeMillis();
            Log.i(f116152k1, "sendClientInfo() to receiver");
            C40132c c40132cM164339b = C40430j.m164339b();
            c40132cM164339b.f146249a = (short) 68;
            c40132cM164339b.f146251c = C40428h.f147611w;
            c40132cM164339b.f146250b = m123808r();
            StringBuilder sb2 = c40132cM164339b.f146253e;
            sb2.delete(0, sb2.length());
            c40132cM164339b.f146253e.append(AppStatusManager.m123658b());
            c40132cM164339b.f146252d = 6889;
            c40132cM164339b.f146255g = (byte) 0;
            m123819v1(c40132cM164339b);
            System.currentTimeMillis();
            messageObtain2.what = InterfaceC40426f.f147434A0;
            messageObtain2.arg1 = 1;
            messageObtain2.obj = string;
            C30496d.m123640d().m123655p(messageObtain2, 0L);
            DeviceInfo deviceInfoM164321f = C40428h.m164321f(string);
            if (deviceInfoM164321f != null) {
                deviceInfoM164321f.INI_PINCODE = 0;
                deviceInfoM164321f.PINCODE = 0;
                deviceInfoM164321f.isUsePinCode = (byte) 0;
                C40428h.f147610v = deviceInfoM164321f.compatibleId;
            }
            C40428h.f147608t = 0;
            C40430j.m164343f(c40132c2);
            return;
        }
        if (1 == c11) {
            C30685a.m124450t(f116152k1, "blockTakeAfterSendConnectCmd() info: block-stop: tag_cmd_excute=1,deal_cmd_queue.poll()=null is real timeout or Client didn't reply !");
        } else if (4 == c11) {
            C30685a.m124450t(f116152k1, "blockTakeAfterSendConnectCmd() info: block-stop: tag_cmd_excute=4,receive while() timeout end");
        } else {
            c40132c3 = null;
            if (c40132c3 != null) {
                C40430j.m164343f(c40132c3);
            }
        }
        c40132c2 = null;
        Message messageObtain22 = Message.obtain();
        if (c40132c2 == null) {
        }
    }

    /* renamed from: j0 */
    public void m123795j0(C40132c c40132c) throws InterruptedException {
        C40132c c40132cM123781b0 = m123781b0(c40132c, f116157p1);
        String str = f116152k1;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("dealCameraStatusChange()  cmdInfo = null is ");
        sb2.append(c40132cM123781b0 == null);
        Log.i(str, sb2.toString());
        if (c40132cM123781b0 == null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 4098;
            messageObtain.arg1 = 0;
            m123742x0(messageObtain);
            return;
        }
        Log.i(str, "dealCameraStatusChange() cmdInfo.result=" + ((int) c40132cM123781b0.f146254f));
        byte b11 = c40132cM123781b0.f146254f;
        if (b11 == 4) {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147457M);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b11 == 18) {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147534y0);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b11 == 19) {
            C30496d.m123640d().m123646g(4224);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b11 == 5) {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147518q0);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b11 == 6) {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147520r0);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b11 == 10) {
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = InterfaceC40426f.f147472T0;
            messageObtain2.obj = getText(C30454R.string.is_one_cast_multi_mode);
            C30496d.m123640d().m123653n(messageObtain2);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        DeviceInfo deviceInfoM164321f = C40428h.m164321f(c40132cM123781b0.f146253e.toString());
        if (deviceInfoM164321f != null && deviceInfoM164321f.isUsePinCode == 1) {
            deviceInfoM164321f.INI_PINCODE = 0;
            deviceInfoM164321f.PINCODE = 0;
            deviceInfoM164321f.isUsePinCode = (byte) 0;
            C40428h.f147608t = 0;
        }
        if (this.f116168C0 == 13) {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147464P0);
        }
        C40430j.m164343f(c40132cM123781b0);
    }

    /* renamed from: k */
    public C30575c m123796k() {
        C30575c c30575c = this.f116175J;
        if (c30575c != null) {
            return c30575c;
        }
        return null;
    }

    /* renamed from: k1 */
    public void m123797k1() {
        this.f116179N.lock();
        this.f116178M = System.currentTimeMillis();
        this.f116179N.unlock();
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0363  */
    /* renamed from: l1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m123798l1(C40132c c40132c) throws InterruptedException {
        AppStatusManager.EnumAppStatus enumAppStatus;
        AppStatusManager.EnumAppStatus enumAppStatus2;
        byte b11;
        int i11;
        int i12;
        AppStatusManager.EnumAppStatus enumAppStatus3;
        AppStatusManager.EnumAppStatus enumAppStatus4;
        AppStatusManager.EnumAppStatus enumAppStatus5 = AppStatusManager.EnumAppStatus.free;
        int i13 = c40132c.f146251c;
        EnumMovieType enumMovieType = EnumMovieType.video;
        int i14 = enumMovieType.value;
        if (i13 == i14) {
            enumAppStatus = AppStatusManager.EnumAppStatus.playing_video;
        } else {
            i14 = EnumMovieType.music.value;
            if (i13 == i14) {
                enumAppStatus = AppStatusManager.EnumAppStatus.playing_music;
            } else {
                i14 = EnumMovieType.photo.value;
                if (i13 == i14) {
                    enumAppStatus = AppStatusManager.EnumAppStatus.playing_photo;
                } else {
                    enumAppStatus = enumAppStatus5;
                    i14 = 0;
                }
            }
        }
        String str = f116152k1;
        Log.e(str, "dealMoviePlay enter,before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a());
        AppStatusManager.m123660d(enumAppStatus, c40132c.f146253e.toString());
        Log.e(str, "dealMoviePlay enter,after call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a());
        C40132c c40132cM123781b0 = m123781b0(c40132c, f116157p1);
        if (c40132cM123781b0 == null) {
            Log.e(str, "dealMoviePlay before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =1");
            if (i14 == EnumMovieType.photo.value) {
                enumAppStatus4 = AppStatusManager.EnumAppStatus.stoping_photo;
            } else {
                if (i14 != enumMovieType.value) {
                    if (i14 == EnumMovieType.music.value) {
                        enumAppStatus4 = AppStatusManager.EnumAppStatus.stoping_music;
                    }
                    Log.e(str, "dealMoviePlay after call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =1");
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 4098;
                    messageObtain.arg1 = 0;
                    m123742x0(messageObtain);
                    C30539l.m123859a().m123861c(str + " case What.STOP_MOVIE");
                    Log.e(str, "dealMoviePlay before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =2");
                    AppStatusManager.m123660d(enumAppStatus5, "0.0.0.0");
                    Log.e(str, "dealMoviePlay after call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =2");
                    return;
                }
                enumAppStatus4 = AppStatusManager.EnumAppStatus.stoping_video;
            }
            AppStatusManager.m123659c(enumAppStatus4);
            Log.e(str, "dealMoviePlay after call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =1");
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 4098;
            messageObtain2.arg1 = 0;
            m123742x0(messageObtain2);
            C30539l.m123859a().m123861c(str + " case What.STOP_MOVIE");
            Log.e(str, "dealMoviePlay before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =2");
            AppStatusManager.m123660d(enumAppStatus5, "0.0.0.0");
            Log.e(str, "dealMoviePlay after call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =2");
            return;
        }
        byte b12 = c40132cM123781b0.f146254f;
        if (b12 == 3 || b12 == 5 || b12 == 6 || b12 == 10) {
            Log.e(str, "dealMoviePlay before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =3");
            if (i14 == EnumMovieType.photo.value) {
                enumAppStatus2 = AppStatusManager.EnumAppStatus.stoping_photo;
            } else {
                if (i14 != enumMovieType.value) {
                    if (i14 == EnumMovieType.music.value) {
                        enumAppStatus2 = AppStatusManager.EnumAppStatus.stoping_music;
                    }
                    Log.e(str, "dealMoviePlay after call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =3");
                    Message messageObtain3 = Message.obtain();
                    messageObtain3.what = InterfaceC40426f.f147467R;
                    messageObtain3.arg1 = 0;
                    m123737o0(messageObtain3);
                    C30539l.m123859a().m123861c(str + " case What.STOP_MOVIE");
                    Log.e(str, "dealMoviePlay before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =4");
                    AppStatusManager.m123660d(enumAppStatus5, "0.0.0.0");
                    Log.e(str, "dealMoviePlay after call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =4");
                    Message messageObtain4 = Message.obtain();
                    messageObtain4.what = 4102;
                    b11 = c40132cM123781b0.f146254f;
                    if (b11 != 3) {
                        i11 = C30454R.string.airplay_playing;
                    } else if (b11 == 5) {
                        i11 = C30454R.string.lockmode_playing;
                    } else {
                        if (b11 != 6) {
                            if (b11 == 10) {
                                i11 = C30454R.string.is_one_cast_multi_mode;
                            }
                            C40428h.f147595h0.sendMessage(messageObtain4);
                            C40430j.m164343f(c40132cM123781b0);
                            return;
                        }
                        i11 = C30454R.string.masterpapa_playing;
                    }
                    messageObtain4.obj = getText(i11);
                    C40428h.f147595h0.sendMessage(messageObtain4);
                    C40430j.m164343f(c40132cM123781b0);
                    return;
                }
                enumAppStatus2 = AppStatusManager.EnumAppStatus.stoping_video;
            }
            AppStatusManager.m123659c(enumAppStatus2);
            Log.e(str, "dealMoviePlay after call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =3");
            Message messageObtain32 = Message.obtain();
            messageObtain32.what = InterfaceC40426f.f147467R;
            messageObtain32.arg1 = 0;
            m123737o0(messageObtain32);
            C30539l.m123859a().m123861c(str + " case What.STOP_MOVIE");
            Log.e(str, "dealMoviePlay before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =4");
            AppStatusManager.m123660d(enumAppStatus5, "0.0.0.0");
            Log.e(str, "dealMoviePlay after call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =4");
            Message messageObtain42 = Message.obtain();
            messageObtain42.what = 4102;
            b11 = c40132cM123781b0.f146254f;
            if (b11 != 3) {
            }
            messageObtain42.obj = getText(i11);
            C40428h.f147595h0.sendMessage(messageObtain42);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b12 != 4) {
            DeviceInfo deviceInfoM164321f = C40428h.m164321f(c40132cM123781b0.f146253e.toString());
            if (deviceInfoM164321f == null || deviceInfoM164321f.isUsePinCode != 1) {
                i12 = 0;
            } else {
                i12 = 0;
                deviceInfoM164321f.INI_PINCODE = 0;
                deviceInfoM164321f.PINCODE = 0;
                deviceInfoM164321f.isUsePinCode = (byte) 0;
                C40428h.f147608t = 0;
            }
            Message messageObtain5 = Message.obtain();
            messageObtain5.what = InterfaceC40426f.f147465Q;
            messageObtain5.arg1 = i12;
            m123701A(messageObtain5);
            C30686b.m124459h("spkey_last_play_ip", c40132cM123781b0.f146253e.toString());
            f116164w1 = System.currentTimeMillis();
            int i15 = c40132cM123781b0.f146251c;
            if (i15 == enumMovieType.value) {
                enumAppStatus = AppStatusManager.EnumAppStatus.played_video;
            } else if (i15 == EnumMovieType.music.value) {
                enumAppStatus = AppStatusManager.EnumAppStatus.played_music;
            } else if (i15 == EnumMovieType.photo.value) {
                enumAppStatus = AppStatusManager.EnumAppStatus.played_photo;
            }
            Log.e(str, "dealMoviePlay exit,before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a());
            AppStatusManager.m123660d(enumAppStatus, c40132cM123781b0.f146253e.toString());
            Log.e(str, "dealMoviePlay exit,after call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a());
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        Log.e(str, "dealMoviePlay before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =5");
        if (i14 == EnumMovieType.photo.value) {
            enumAppStatus3 = AppStatusManager.EnumAppStatus.stoping_photo;
        } else {
            if (i14 != enumMovieType.value) {
                if (i14 == EnumMovieType.music.value) {
                    enumAppStatus3 = AppStatusManager.EnumAppStatus.stoping_music;
                }
                Log.e(str, "dealMoviePlay after call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =5");
                Message messageObtain6 = Message.obtain();
                messageObtain6.what = InterfaceC40426f.f147467R;
                messageObtain6.arg1 = 0;
                m123737o0(messageObtain6);
                C30539l.m123859a().m123861c(str + " case What.STOP_MOVIE");
                Log.e(str, "dealMoviePlay before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =6");
                AppStatusManager.m123660d(enumAppStatus5, "0.0.0.0");
                Log.e(str, "dealMoviePlay before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =6");
                C30496d.m123640d().m123646g(InterfaceC40426f.f147457M);
                C40430j.m164343f(c40132cM123781b0);
            }
            enumAppStatus3 = AppStatusManager.EnumAppStatus.stoping_video;
        }
        AppStatusManager.m123659c(enumAppStatus3);
        Log.e(str, "dealMoviePlay after call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =5");
        Message messageObtain62 = Message.obtain();
        messageObtain62.what = InterfaceC40426f.f147467R;
        messageObtain62.arg1 = 0;
        m123737o0(messageObtain62);
        C30539l.m123859a().m123861c(str + " case What.STOP_MOVIE");
        Log.e(str, "dealMoviePlay before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =6");
        AppStatusManager.m123660d(enumAppStatus5, "0.0.0.0");
        Log.e(str, "dealMoviePlay before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a() + "rstCode =6");
        C30496d.m123640d().m123646g(InterfaceC40426f.f147457M);
        C40430j.m164343f(c40132cM123781b0);
    }

    /* renamed from: n0 */
    public void m123800n0(int i11) {
        this.f116166B = i11;
        Log.i(f116152k1, "sendMoviePos() AppStatus=" + AppStatusManager.m123657a());
        m123760N((short) 33);
    }

    /* renamed from: n1 */
    public void m123801n1() {
        C30685a.m124434d("mediaProjection.stop()");
        MediaProjection mediaProjection = this.f116177L;
        if (mediaProjection != null) {
            mediaProjection.stop();
            this.f116177L = null;
        }
    }

    /* renamed from: o1 */
    public void m123802o1(C40132c c40132c) throws InterruptedException {
        StringBuilder sb2;
        String str;
        AppStatusManager.EnumAppStatus enumAppStatus;
        int i11 = c40132c.f146260l;
        String str2 = f116152k1;
        Log.e(str2, "dealMovieStop enter,stop_type=" + i11 + "; AppStatus=" + AppStatusManager.m123657a());
        if (101 == i11) {
            if (AppStatusManager.m123676t() && c40132c.f146251c == EnumMovieType.video.value) {
                enumAppStatus = AppStatusManager.EnumAppStatus.stoping_video;
            } else if (AppStatusManager.m123669m() && c40132c.f146251c == EnumMovieType.music.value) {
                enumAppStatus = AppStatusManager.EnumAppStatus.stoping_music;
            } else if (!AppStatusManager.m123671o() || c40132c.f146251c != EnumMovieType.photo.value) {
                return;
            } else {
                enumAppStatus = AppStatusManager.EnumAppStatus.stoping_photo;
            }
            AppStatusManager.m123659c(enumAppStatus);
            Message messageObtain = Message.obtain();
            messageObtain.what = InterfaceC40426f.f147467R;
            messageObtain.arg1 = 0;
            m123737o0(messageObtain);
            C30539l.m123859a().m123861c(str2 + " case What.STOP_MOVIE");
            Log.e(str2, "dealMovieStop accept CMD_MOVIE_STOP,before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a());
            AppStatusManager.m123660d(AppStatusManager.EnumAppStatus.free, "0.0.0.0");
            sb2 = new StringBuilder();
            str = "dealMovieStop accept CMD_MOVIE_STOP,after call setAppStatusIP(),AppStatus=";
        } else {
            m123819v1(c40132c);
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = InterfaceC40426f.f147467R;
            messageObtain2.arg1 = 0;
            m123737o0(messageObtain2);
            C30539l.m123859a().m123861c(str2 + " case What.STOP_MOVIE");
            Log.e(str2, "dealMovieStop exit,before call setAppStatusIP(),AppStatus=" + AppStatusManager.m123657a());
            AppStatusManager.m123660d(AppStatusManager.EnumAppStatus.free, "0.0.0.0");
            sb2 = new StringBuilder();
            str = "dealMovieStop exit,after call setAppStatusIP(),AppStatus=";
        }
        sb2.append(str);
        sb2.append(AppStatusManager.m123657a());
        Log.e(str2, sb2.toString());
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return this.f116198a;
    }

    /* renamed from: p */
    public C40132c m123803p() {
        try {
            return f116155n1.take();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: p0 */
    public void m123804p0(String str) {
        if (str == null || str.equals("") || str.equals("0.0.0.0")) {
            return;
        }
        if (1 != C40428h.m164334s()) {
            Log.e(f116152k1, "sendGetDeviceInfoCmd() get_tag_support_tcp != 1, ip=" + str);
        } else {
            if (this.f116193X0 == null || this.f116195Y0 == null) {
                Log.e(f116152k1, "sendGetDeviceInfoCmd() failed, mClientCmdTcpThreadMgr=" + this.f116193X0 + ",mClientHeartBeatTcpThreadMgr=" + this.f116195Y0);
                return;
            }
            int iM123828a = C30529b.m123828a();
            int iM123842a = C30531d.m123842a();
            Log.e(f116152k1, "sendGetDeviceInfoCmd() ip=" + str + ", cmdTcpConnected=" + iM123828a + ", hbTcpConnected=" + iM123842a);
            if (iM123828a == 0) {
                this.f116193X0.m123833c(str);
            }
            if (iM123842a == 0) {
                this.f116195Y0.m123848c(str);
            }
            f116164w1 = System.currentTimeMillis();
        }
        C40132c c40132cM164339b = C40430j.m164339b();
        c40132cM164339b.f146249a = (short) 48;
        c40132cM164339b.f146251c = 3;
        c40132cM164339b.f146250b = m123808r();
        StringBuilder sb2 = c40132cM164339b.f146253e;
        sb2.delete(0, sb2.length());
        c40132cM164339b.f146253e.append(str);
        c40132cM164339b.f146260l = 2;
        try {
            f116161t1.put(c40132cM164339b);
        } catch (InterruptedException e11) {
            e11.printStackTrace();
            C40430j.m164343f(c40132cM164339b);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
    
        r11 = com.toofifi.mobile.component.net.UdpService.f116152k1;
        android.util.Log.w(r11, "block3SecondsAfterSendCmd() info: block-stop: cmdInfo.result = " + ((int) r6.f146254f));
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
    
        if (r6.f146250b != r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0050, code lost:
    
        r11 = 0;
        r4 = r6;
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C40132c m123805q(C40132c c40132c, BlockingQueue<C40132c> blockingQueue) throws InterruptedException {
        C40132c c40132c2;
        InterruptedException e11;
        C40132c c40132c3;
        long jCurrentTimeMillis;
        C40132c c40132cPoll;
        String str;
        short s11 = c40132c.f146250b;
        try {
            f116156o1.put(c40132c);
            try {
                Log.w(f116152k1, "block3SecondsAfterSendCmd() info: block-start: block until received reply or  deal_cmd_queue.poll timeout ------");
                long jCurrentTimeMillis2 = 3000;
                char c11 = 1;
                loop0: while (true) {
                    c40132c3 = null;
                    while (true) {
                        if (jCurrentTimeMillis2 <= 0) {
                            break loop0;
                        }
                        jCurrentTimeMillis = System.currentTimeMillis();
                        c40132cPoll = blockingQueue.poll(jCurrentTimeMillis2, TimeUnit.MILLISECONDS);
                        if (c40132cPoll != null) {
                            break;
                        }
                        jCurrentTimeMillis2 -= System.currentTimeMillis() - jCurrentTimeMillis;
                        c40132c3 = c40132cPoll;
                    }
                    Log.w(str, "block3SecondsAfterSendCmd() info: block-ing: receive cmdIndex=" + ((int) c40132cPoll.f146250b) + ",send cmdIndex=" + ((int) s11));
                    C40430j.m164343f(c40132cPoll);
                    jCurrentTimeMillis2 -= System.currentTimeMillis() - jCurrentTimeMillis;
                    c11 = 4;
                }
                if (c11 != 0) {
                    return null;
                }
                Log.w(f116152k1, "block3SecondsAfterSendCmd() info: block-stop: tag_cmd_excute=0,receive cmdInfo=" + c40132c3);
                return c40132c3;
            } catch (InterruptedException e12) {
                e11 = e12;
                c40132c2 = null;
                e11.printStackTrace();
                if (c40132c2 != null) {
                    C40430j.m164343f(c40132c2);
                }
                return null;
            }
        } catch (InterruptedException e13) {
            c40132c2 = c40132c;
            e11 = e13;
        }
    }

    /* renamed from: q0 */
    public void m123806q0(String str, int i11) {
        Log.i(f116152k1, "sendMicrophoneStatus() info:dst_ip=" + str + ",cmdId=41 , status = " + i11);
        this.f116205c0 = i11;
        C40132c c40132cM164339b = C40430j.m164339b();
        c40132cM164339b.f146249a = (short) 41;
        c40132cM164339b.f146251c = 0;
        c40132cM164339b.f146250b = m123808r();
        StringBuilder sb2 = c40132cM164339b.f146253e;
        sb2.delete(0, sb2.length());
        c40132cM164339b.f146253e.append(str);
        c40132cM164339b.f146252d = 6889;
        m123819v1(c40132cM164339b);
    }

    /* renamed from: q1 */
    public void m123807q1() {
        VideoRecordThread videoRecordThread = this.f116176K;
        if (videoRecordThread != null) {
            videoRecordThread.m124002D();
        }
    }

    /* renamed from: r */
    public final short m123808r() {
        short s11;
        f116154m1.lock();
        short s12 = this.f116233w;
        if (s12 > 30000) {
            s11 = this.f116231u;
        } else {
            s11 = (short) (s12 + 1);
            this.f116233w = s11;
        }
        f116154m1.unlock();
        return s11;
    }

    /* renamed from: r0 */
    public void m123809r0(String str, String str2) {
        Log.i(f116152k1, "sendCheckPincode2ConnectCmd() info:  dst_ip=" + str + ", pincode = " + str2);
        this.f116189V0 = str2;
        m123769S((short) 180, str, 6889);
    }

    /* renamed from: r1 */
    public void m123810r1(C40132c c40132c) throws InterruptedException {
        String str = f116152k1;
        Log.i(str, "dealRemoteControlStart() ");
        C40132c c40132cM123781b0 = m123781b0(c40132c, f116157p1);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("dealRemoteControlStart()  cmdInfo = null is ");
        sb2.append(c40132cM123781b0 == null);
        Log.i(str, sb2.toString());
        if (c40132cM123781b0 == null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 4098;
            messageObtain.arg1 = 0;
            m123742x0(messageObtain);
            return;
        }
        Log.i(str, "dealRemoteControlStart() cmdInfo.result=" + ((int) c40132cM123781b0.f146254f));
        byte b11 = c40132cM123781b0.f146254f;
        if (b11 == 3) {
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 4102;
            messageObtain2.obj = getText(C30454R.string.airplay_playing);
            C40428h.f147595h0.sendMessage(messageObtain2);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b11 == 4) {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147457M);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b11 == 5) {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147518q0);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b11 == 6) {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147520r0);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b11 == 10) {
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = InterfaceC40426f.f147472T0;
            messageObtain3.obj = getText(C30454R.string.is_one_cast_multi_mode);
            C30496d.m123640d().m123653n(messageObtain3);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        DeviceInfo deviceInfoM164321f = C40428h.m164321f(c40132cM123781b0.f146253e.toString());
        if (deviceInfoM164321f != null && deviceInfoM164321f.isUsePinCode == 1) {
            deviceInfoM164321f.INI_PINCODE = 0;
            deviceInfoM164321f.PINCODE = 0;
            deviceInfoM164321f.isUsePinCode = (byte) 0;
            C40428h.f147608t = 0;
        }
        byte[] bArr = c40132cM123781b0.f146259k;
        short sM124465d = C30688d.m124465d(new byte[]{bArr[13], bArr[14]});
        byte[] bArr2 = c40132cM123781b0.f146259k;
        short sM124465d2 = C30688d.m124465d(new byte[]{bArr2[15], bArr2[16]});
        byte[] bArr3 = c40132cM123781b0.f146259k;
        short sM124465d3 = C30688d.m124465d(new byte[]{bArr3[17], bArr3[18]});
        byte[] bArr4 = c40132cM123781b0.f146259k;
        short sM124465d4 = C30688d.m124465d(new byte[]{bArr4[19], bArr4[20]});
        Log.i(str, "dealRemoteControlStart() max_vol_value = " + ((int) sM124465d) + " , cur_vol_value = " + ((int) sM124465d2) + " , screen_width = " + ((int) sM124465d3) + " , screen_height = " + ((int) sM124465d4));
        Message messageObtain4 = Message.obtain();
        messageObtain4.what = InterfaceC40426f.f147498g0;
        Bundle bundle = new Bundle();
        bundle.putInt("max_vol_value", sM124465d);
        bundle.putInt("cur_vol_value", sM124465d2);
        bundle.putInt("screen_width", sM124465d3);
        bundle.putInt("screen_height", sM124465d4);
        messageObtain4.setData(bundle);
        C30496d.m123640d().m123653n(messageObtain4);
        C40430j.m164343f(c40132cM123781b0);
    }

    /* renamed from: s0 */
    public void m123811s0(C40132c c40132c) throws InterruptedException {
        String str = f116152k1;
        Log.i(str, "dealCheckPincode2ConnectCmd()  cmdId = " + ((int) c40132c.f146249a));
        String string = c40132c.f146253e.toString();
        C40132c c40132cM123781b0 = m123781b0(c40132c, f116157p1);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("dealCheckPincode2ConnectCmd blockTakeAfterSendCmd  cmdInfo = null is ");
        sb2.append(c40132cM123781b0 == null);
        Log.i(str, sb2.toString());
        if (c40132cM123781b0 == null || c40132cM123781b0.f146254f != 1) {
            Log.i(str, "dealCheckPincode2ConnectCmd  pincode is ERROR! ");
            Message messageObtain = Message.obtain();
            messageObtain.what = 4240;
            messageObtain.arg1 = 2;
            messageObtain.obj = string;
            C30496d.m123640d().m123655p(messageObtain, 0L);
        } else {
            m123826z0(string, 0);
        }
        C40430j.m164343f(c40132cM123781b0);
    }

    /* renamed from: t1 */
    public void m123814t1(C40132c c40132c) throws InterruptedException {
        byte b11;
        byte b12;
        String str = f116152k1;
        Log.i(str, "dealServerScreenPlay() ");
        C40132c c40132cM123781b0 = m123781b0(c40132c, f116157p1);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("dealServerScreenPlay()  cmdInfo = null is ");
        byte b13 = 0;
        sb2.append(c40132cM123781b0 == null);
        Log.i(str, sb2.toString());
        if (c40132cM123781b0 == null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 4098;
            messageObtain.arg1 = 0;
            m123742x0(messageObtain);
            return;
        }
        Log.i(str, "dealServerScreenPlay() cmdInfo.result=" + ((int) c40132cM123781b0.f146254f));
        byte b14 = c40132cM123781b0.f146254f;
        if (b14 == 3) {
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 4102;
            messageObtain2.obj = getText(C30454R.string.airplay_playing);
            C40428h.f147595h0.sendMessage(messageObtain2);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b14 == 4) {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147457M);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b14 == 5) {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147518q0);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b14 == 6) {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147520r0);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b14 == 8) {
            C30496d.m123640d().m123646g(4226);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b14 == 10) {
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = InterfaceC40426f.f147472T0;
            messageObtain3.obj = getText(C30454R.string.is_one_cast_multi_mode);
            messageObtain3.arg1 = c40132cM123781b0.f146254f;
            C30496d.m123640d().m123653n(messageObtain3);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b14 == 21) {
            Message messageObtain4 = Message.obtain();
            messageObtain4.what = InterfaceC40426f.f147472T0;
            messageObtain4.obj = getText(C30454R.string.is_one_cast_multi_mode);
            messageObtain4.arg1 = c40132cM123781b0.f146254f;
            C30496d.m123640d().m123653n(messageObtain4);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        DeviceInfo deviceInfoM164321f = C40428h.m164321f(c40132cM123781b0.f146253e.toString());
        if (deviceInfoM164321f != null && deviceInfoM164321f.isUsePinCode == 1) {
            deviceInfoM164321f.INI_PINCODE = 0;
            deviceInfoM164321f.PINCODE = 0;
            deviceInfoM164321f.isUsePinCode = (byte) 0;
            C40428h.f147608t = 0;
        }
        byte[] bArr = c40132cM123781b0.f146259k;
        int iM124462a = C30688d.m124462a(new byte[]{bArr[13], bArr[14], bArr[15], bArr[16]});
        byte[] bArr2 = c40132cM123781b0.f146259k;
        short sM124465d = C30688d.m124465d(new byte[]{bArr2[17], bArr2[18]});
        byte[] bArr3 = c40132cM123781b0.f146259k;
        short sM124465d2 = C30688d.m124465d(new byte[]{bArr3[19], bArr3[20]});
        byte[] bArr4 = c40132cM123781b0.f146259k;
        short sM124465d3 = C30688d.m124465d(new byte[]{bArr4[21], bArr4[22]});
        byte[] bArr5 = c40132cM123781b0.f146259k;
        short sM124465d4 = C30688d.m124465d(new byte[]{bArr5[23], bArr5[24]});
        byte[] bArr6 = c40132cM123781b0.f146259k;
        byte b15 = bArr6[25];
        if (c40132cM123781b0.f146257i > 13) {
            b13 = bArr6[26];
            b11 = bArr6[27];
            b12 = bArr6[28];
        } else {
            b11 = 0;
            b12 = 0;
        }
        C40428h.f147554A = iM124462a;
        C40428h.f147555B = sM124465d;
        C40428h.f147556C = sM124465d2;
        Log.i(str, "dealServerScreenPlay() server_port = " + iM124462a + " , screen_width = " + ((int) sM124465d) + " , screen_height = " + ((int) sM124465d2) + " , remote_width = " + ((int) sM124465d3) + ", remote_height = " + ((int) sM124465d4) + ", data_format = " + ((int) b15));
        Message messageObtain5 = Message.obtain();
        messageObtain5.what = InterfaceC40426f.f147488b0;
        Bundle bundle = new Bundle();
        bundle.putInt("server_port", iM124462a);
        bundle.putInt("screen_width", sM124465d);
        bundle.putInt("screen_height", sM124465d2);
        bundle.putInt("remote_width", sM124465d3);
        bundle.putInt("remote_height", sM124465d4);
        bundle.putInt("data_format", b15);
        bundle.putInt("ui_format", b13);
        bundle.putInt("mode_format", b11);
        bundle.putInt("status_format", b12);
        messageObtain5.setData(bundle);
        if (C40428h.f147558E == 1) {
            C30575c c30575c = this.f116175J;
            if (c30575c != null) {
                c30575c.m124071v(b15);
                this.f116175J.m124062e(C40428h.f147602n, iM124462a, C40428h.m164335t());
            } else {
                messageObtain5.what = InterfaceC40426f.f147530w0;
                messageObtain5.arg1 = C40428h.f147581a0;
            }
        }
        C30496d.m123640d().m123653n(messageObtain5);
        f116164w1 = System.currentTimeMillis();
        C40430j.m164343f(c40132cM123781b0);
    }

    /* renamed from: u1 */
    public void m123816u1(C40132c c40132c) throws InterruptedException {
        String str = f116152k1;
        Log.i(str, "dealSnapShot() ");
        C40132c c40132cM123781b0 = m123781b0(c40132c, f116157p1);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("dealSnapShot()  cmdInfo = null is ");
        sb2.append(c40132cM123781b0 == null);
        Log.i(str, sb2.toString());
        if (c40132cM123781b0 == null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 4098;
            messageObtain.arg1 = 0;
            m123742x0(messageObtain);
            return;
        }
        Log.i(str, "dealSnapShot()  cmdInfo.result " + ((int) c40132cM123781b0.f146254f));
        byte b11 = c40132cM123781b0.f146254f;
        if (b11 == 3) {
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 4102;
            messageObtain2.obj = getText(C30454R.string.airplay_playing);
            C40428h.f147595h0.sendMessage(messageObtain2);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b11 == 4) {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147457M);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        if (b11 == 17) {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147510m0);
            C40430j.m164343f(c40132cM123781b0);
            return;
        }
        DeviceInfo deviceInfoM164321f = C40428h.m164321f(c40132cM123781b0.f146253e.toString());
        if (deviceInfoM164321f != null && deviceInfoM164321f.isUsePinCode == 1) {
            deviceInfoM164321f.INI_PINCODE = 0;
            deviceInfoM164321f.PINCODE = 0;
            deviceInfoM164321f.isUsePinCode = (byte) 0;
            C40428h.f147608t = 0;
        }
        C40430j.m164343f(c40132cM123781b0);
    }

    /* renamed from: v */
    public void m123817v(byte b11, int i11, int i12, int i13, int i14, int i15, int i16) {
        String str = C40428h.f147602n;
        if (str == null || str.equals("0.0.0.0")) {
            C30685a.m124438h(f116152k1, "sendSmallBallUiEventCmd() failed, GlobalData.CURRENT_SELECTED_IP=" + C40428h.f147602n);
            return;
        }
        C40132c c40132cM164339b = C40430j.m164339b();
        c40132cM164339b.f146249a = (short) 49;
        c40132cM164339b.f146251c = 0;
        c40132cM164339b.f146250b = m123808r();
        StringBuilder sb2 = c40132cM164339b.f146253e;
        sb2.delete(0, sb2.length());
        c40132cM164339b.f146253e.append(C40428h.f147602n);
        c40132cM164339b.f146252d = 6889;
        byte[] bArr = c40132cM164339b.f146259k;
        bArr[13] = b11;
        bArr[14] = (byte) (i11 & 255);
        bArr[15] = (byte) (i12 & 255);
        bArr[16] = (byte) (i13 & 255);
        bArr[17] = (byte) (i14 & 255);
        bArr[25] = (byte) (i15 & 255);
        bArr[26] = (byte) (i16 & 255);
        m123819v1(c40132cM164339b);
    }

    /* renamed from: v1 */
    public void m123819v1(C40132c c40132c) throws InterruptedException {
        try {
            f116156o1.put(c40132c);
        } catch (InterruptedException e11) {
            e11.printStackTrace();
            C40430j.m164343f(c40132c);
        }
    }

    /* renamed from: w0 */
    public void m123821w0(int i11) throws InterruptedException, IOException {
        Log.i(f116152k1, "sendMovieStop(int stop_type)");
        if (AppStatusManager.m123676t() || AppStatusManager.m123677u()) {
            m123762O((short) 22, EnumMovieType.video.value, i11, AppStatusManager.m123658b(), 6889);
            return;
        }
        if (AppStatusManager.m123669m() || AppStatusManager.m123670n()) {
            m123762O((short) 22, EnumMovieType.music.value, i11, AppStatusManager.m123658b(), 6889);
            return;
        }
        if (AppStatusManager.m123671o() || AppStatusManager.m123672p()) {
            m123762O((short) 22, EnumMovieType.photo.value, i11, AppStatusManager.m123658b(), 6889);
            return;
        }
        C30685a.m124434d("refuse send cmd=22 because AppStatus=" + AppStatusManager.m123657a());
    }

    /* renamed from: x */
    public void m123822x(int i11) {
        Log.i(f116152k1, "sendPullplayDialog() to receiver, reserve=" + i11);
        C40132c c40132cM164339b = C40430j.m164339b();
        c40132cM164339b.f146249a = (short) 12;
        c40132cM164339b.f146251c = C40428h.f147611w;
        c40132cM164339b.f146250b = m123808r();
        StringBuilder sb2 = c40132cM164339b.f146253e;
        sb2.delete(0, sb2.length());
        c40132cM164339b.f146253e.append(AppStatusManager.m123658b());
        c40132cM164339b.f146252d = 6889;
        c40132cM164339b.f146255g = (byte) i11;
        m123819v1(c40132cM164339b);
    }

    /* renamed from: y */
    public void m123823y(int i11, String str, String str2) {
        Log.i(f116152k1, "sendMoviePlay() info: movieType=" + i11 + ", dst_ip=" + str + ", movie_file_name=" + str2);
        this.f116235y = str2;
        this.f116236z = "";
        this.f116165A = "";
        if (str2.getBytes().length >= 256) {
            C30496d.m123640d().m123647h(PlayVideoActivity.class.hashCode(), InterfaceC40426f.f147473U);
        } else {
            this.f116234x = str2;
            m123766Q((short) 21, i11, str, 6889);
        }
    }

    /* renamed from: y0 */
    public void m123824y0(String str) {
        Log.i(f116152k1, "sendMirrorPlay() info:dst_ip=" + str + ",cmdId=4");
        byte bM164316a = C40428h.m164316a();
        C40428h.f147610v = bM164316a;
        if (bM164316a > 1) {
            ApplicationC0064a.m247b().m253f();
        }
        m123769S((short) 4, str, 6889);
    }

    /* renamed from: z */
    public void m123825z(Intent intent) {
        this.f116181P = intent;
        if (intent != null) {
            m123782c();
        }
    }

    /* renamed from: z0 */
    public void m123826z0(String str, int i11) {
        if (str == null || str.equals("") || str.equals("0.0.0.0")) {
            return;
        }
        String str2 = f116152k1;
        Log.e(str2, "sendMobieDevConnectNeedReply()  enter , ip = " + str + ",tag = " + i11 + ",tag_support_tcp = " + ((int) C40428h.m164334s()));
        if (1 == C40428h.m164334s() && i11 == 1) {
            C30529b c30529b = this.f116193X0;
            if (c30529b == null || this.f116195Y0 == null) {
                Log.e(str2, "sendMobieDevConnectNeedntReply() failed, mClientCmdTcpThreadMgr=" + this.f116193X0 + ",mClientHeartBeatTcpThreadMgr=" + this.f116195Y0);
                return;
            }
            if (c30529b.m123833c(str) != 0 || this.f116195Y0.m123848c(str) != 0) {
                return;
            }
            f116164w1 = System.currentTimeMillis();
            Log.e(str2, "sendMobieDevConnectNeedntReply() ip=" + str);
        }
        C40132c c40132cM164339b = C40430j.m164339b();
        c40132cM164339b.f146249a = (short) 48;
        c40132cM164339b.f146251c = 2;
        c40132cM164339b.f146250b = m123808r();
        StringBuilder sb2 = c40132cM164339b.f146253e;
        sb2.delete(0, sb2.length());
        c40132cM164339b.f146253e.append(str);
        c40132cM164339b.f146260l = i11;
        try {
            f116155n1.put(c40132cM164339b);
        } catch (InterruptedException e11) {
            e11.printStackTrace();
            C40430j.m164343f(c40132cM164339b);
        }
    }

    public UdpService() {
        new ReentrantLock();
        this.f116178M = 0L;
        this.f116179N = new ReentrantLock();
        this.f116181P = null;
        this.f116183Q = 0;
        new OemApiBroadcastReceiver();
        this.f116187U = new byte[72];
        this.f116190W = 0L;
        this.f116192X = 0L;
        this.f116202b0 = 0;
        this.f116205c0 = 0;
        this.f116168C0 = 0;
        this.f116189V0 = "";
        this.f116191W0 = 0;
        this.f116193X0 = null;
        this.f116195Y0 = null;
        this.f116210e1 = 0.0f;
        this.f116212f1 = 0.0f;
    }

    /* renamed from: B */
    public static void m123702B(UdpService udpService, int i11) {
        udpService.getClass();
        if (((Integer) C30686b.m124455d("spkey_has_float_permission", 0)).intValue() == 1 && i11 == 1) {
            LinearLayout linearLayout = udpService.f116218i1;
            if (linearLayout != null && udpService.f116214g1 != null && udpService.f116216h1 != null) {
                if (!"show".equals(linearLayout.getTag())) {
                    udpService.f116218i1.setTag("show");
                    udpService.f116218i1.post(new RunnableC30536i(udpService));
                    return;
                }
                return;
            }
            Log.i(f116152k1, "show1pxTransparentWindow(), but no init, ready to init!");
            udpService.m123799m0();
            LinearLayout linearLayout2 = udpService.f116218i1;
            if (linearLayout2 != null && udpService.f116214g1 != null && udpService.f116216h1 != null && !"show".equals(linearLayout2.getTag())) {
                udpService.f116218i1.setTag("show");
                udpService.f116218i1.post(new RunnableC30537j(udpService));
                return;
            }
            return;
        }
        LinearLayout linearLayout3 = udpService.f116218i1;
        if (linearLayout3 != null && udpService.f116214g1 != null && udpService.f116216h1 != null && !"hide".equals(linearLayout3.getTag())) {
            udpService.f116218i1.setTag("hide");
            udpService.f116218i1.post(new RunnableC30538k(udpService));
        }
    }

    /* renamed from: M0 */
    public static void m123709M0(int i11) throws InterruptedException {
        C40132c c40132cM164339b = C40430j.m164339b();
        c40132cM164339b.f146249a = (short) 5;
        c40132cM164339b.f146250b = (short) 10;
        c40132cM164339b.f146260l = i11;
        try {
            f116159r1.put(c40132cM164339b);
            Log.e(f116152k1, "sendStopCurPlay() " + c40132cM164339b.toString());
            c40132cM164339b = null;
        } catch (InterruptedException e11) {
            Log.e(f116152k1, "sendStopCurPlay() failed,e=" + e11.toString());
            e11.printStackTrace();
        }
        if (c40132cM164339b != null) {
            C40430j.m164343f(c40132cM164339b);
        }
    }

    /* renamed from: f */
    public static long m123722f(UdpService udpService) {
        udpService.getClass();
        return f116164w1;
    }

    /* renamed from: f0 */
    public static void m123723f0(Message message) {
        C30496d.m123640d().m123653n(message);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m123735n(UdpService udpService, String str) {
        String strReplace;
        udpService.getClass();
        f116153l1.lock();
        if (str != null) {
            strReplace = str.replace("/", "");
            if (strReplace.equals("::1") || strReplace.equals("0.0.0.0")) {
                strReplace = null;
            }
        }
        f116153l1.unlock();
        return strReplace;
    }

    /* renamed from: L */
    public void m123757L(String str, byte[] bArr) {
        C40132c c40132cM164339b = C40430j.m164339b();
        c40132cM164339b.f146249a = (short) 196;
        c40132cM164339b.f146251c = 0;
        c40132cM164339b.f146250b = m123808r();
        StringBuilder sb2 = c40132cM164339b.f146253e;
        sb2.delete(0, sb2.length());
        c40132cM164339b.f146253e.append(str);
        c40132cM164339b.f146252d = C39290b.f142880r;
        System.arraycopy(bArr, 0, this.f116187U, 0, 72);
        m123819v1(c40132cM164339b);
    }

    /* renamed from: N */
    public final void m123760N(short s11) throws InterruptedException, IOException {
        if (!AppStatusManager.m123676t() && !AppStatusManager.m123677u()) {
            if (!AppStatusManager.m123669m() && !AppStatusManager.m123670n()) {
                if (!AppStatusManager.m123671o() && !AppStatusManager.m123672p()) {
                    C30685a.m124434d("refuse send cmd=" + ((int) s11) + " because AppStatus=" + AppStatusManager.m123657a());
                    return;
                }
                m123766Q(s11, EnumMovieType.photo.value, AppStatusManager.m123658b(), 6889);
                return;
            }
            m123766Q(s11, EnumMovieType.music.value, AppStatusManager.m123658b(), 6889);
            return;
        }
        m123766Q(s11, EnumMovieType.video.value, AppStatusManager.m123658b(), 6889);
    }

    /* renamed from: O */
    public final void m123762O(short s11, int i11, int i12, String str, int i13) throws InterruptedException {
        C40132c c40132cM164339b = C40430j.m164339b();
        c40132cM164339b.f146249a = s11;
        c40132cM164339b.f146251c = i11;
        c40132cM164339b.f146250b = m123808r();
        StringBuilder sb2 = c40132cM164339b.f146253e;
        sb2.delete(0, sb2.length());
        c40132cM164339b.f146253e.append(str);
        c40132cM164339b.f146252d = i13;
        c40132cM164339b.f146260l = i12;
        try {
            f116155n1.put(c40132cM164339b);
        } catch (InterruptedException e11) {
            e11.printStackTrace();
            C40430j.m164343f(c40132cM164339b);
        }
    }

    /* renamed from: P */
    public void m123764P(short s11, int i11, String str) {
        C30695k.m124499a().m124500b(new RunnableC30505c(s11, i11, str));
    }

    /* renamed from: Q */
    public final void m123766Q(short s11, int i11, String str, int i12) throws InterruptedException {
        C40132c c40132cM164339b = C40430j.m164339b();
        c40132cM164339b.f146249a = s11;
        c40132cM164339b.f146251c = i11;
        c40132cM164339b.f146250b = m123808r();
        StringBuilder sb2 = c40132cM164339b.f146253e;
        sb2.delete(0, sb2.length());
        c40132cM164339b.f146253e.append(str);
        c40132cM164339b.f146252d = i12;
        try {
            f116155n1.put(c40132cM164339b);
        } catch (InterruptedException e11) {
            e11.printStackTrace();
            C40430j.m164343f(c40132cM164339b);
        }
    }

    /* renamed from: U */
    public void m123773U(byte[] bArr, int i11, String str) throws InterruptedException {
        BlockingQueue<C40132c> blockingQueue;
        C40132c c40132cM164339b = C40430j.m164339b();
        c40132cM164339b.f146249a = C30688d.m124465d(new byte[]{bArr[3], bArr[4]});
        c40132cM164339b.f146250b = C30688d.m124465d(new byte[]{bArr[5], bArr[6]});
        c40132cM164339b.f146251c = C30688d.m124465d(new byte[]{bArr[1], bArr[2]});
        StringBuilder sb2 = c40132cM164339b.f146253e;
        sb2.delete(0, sb2.length());
        c40132cM164339b.f146253e.append(str);
        c40132cM164339b.f146254f = bArr[11];
        c40132cM164339b.f146255g = bArr[12];
        System.arraycopy(bArr, 0, c40132cM164339b.f146259k, 0, i11);
        c40132cM164339b.f146257i = C30688d.m124462a(new byte[]{bArr[7], bArr[8], bArr[9], bArr[10]});
        try {
            short s11 = c40132cM164339b.f146249a;
            if (s11 != 4 && s11 != 21 && s11 != 8 && s11 != 19 && s11 != 36 && s11 != 39 && s11 != 198 && s11 != 199 && s11 != 179 && s11 != 180 && s11 != 37 && s11 != 195 && s11 != 12 && s11 != 51) {
                if (s11 != 5 && s11 != 22) {
                    if (s11 == 23) {
                        if (c40132cM164339b.f146250b < 100) {
                            blockingQueue = f116159r1;
                        } else {
                            blockingQueue = f116158q1;
                        }
                    } else if (s11 == 24) {
                        if (c40132cM164339b.f146250b < 100) {
                            blockingQueue = f116159r1;
                        }
                        blockingQueue = f116158q1;
                    } else if (s11 == 241) {
                        if (c40132cM164339b.f146250b < 100) {
                            blockingQueue = f116159r1;
                        }
                    } else if (s11 == 242) {
                        if (c40132cM164339b.f146250b < 100) {
                            blockingQueue = f116159r1;
                        }
                    } else {
                        if (s11 == 9) {
                            if (c40132cM164339b.f146250b < 100) {
                            }
                            blockingQueue = f116158q1;
                        } else if (s11 == 41) {
                            if (c40132cM164339b.f146250b < 100) {
                            }
                        } else if (s11 == 198) {
                            if (c40132cM164339b.f146250b < 100) {
                            }
                        } else if (s11 == 201) {
                            if (c40132cM164339b.f146250b < 100) {
                            }
                        } else if (s11 == 48) {
                            Log.e(f116152k1, "CMD_MOBILEDEV_CONNECT,  cmdInfo.movieType = " + c40132cM164339b.f146251c);
                            if (c40132cM164339b.f146250b >= 100) {
                                int i12 = c40132cM164339b.f146251c;
                                if (i12 == 2 || i12 == 0) {
                                    if (i12 == 0 && f116162u1.size() > 50) {
                                        while (f116162u1.size() > 0) {
                                            C40430j.m164343f(f116162u1.poll());
                                        }
                                    }
                                    blockingQueue = f116162u1;
                                }
                            }
                        }
                        blockingQueue = f116159r1;
                    }
                } else if (c40132cM164339b.f146250b < 100) {
                    blockingQueue = f116159r1;
                }
                blockingQueue.put(c40132cM164339b);
                c40132cM164339b = null;
            } else if (c40132cM164339b.f146250b < 100) {
                blockingQueue = f116159r1;
                blockingQueue.put(c40132cM164339b);
                c40132cM164339b = null;
            } else {
                blockingQueue = f116157p1;
                blockingQueue.put(c40132cM164339b);
                c40132cM164339b = null;
            }
        } catch (Exception e11) {
            Log.e(f116152k1, "UdpCmdReceiver() call q.put() cause Exception.");
            e11.printStackTrace();
        }
        if (c40132cM164339b != null) {
            C40430j.m164343f(c40132cM164339b);
        }
    }

    /* renamed from: g1 */
    public void m123790g1() {
        f116164w1 = System.currentTimeMillis();
    }

    /* renamed from: i0 */
    public void m123793i0(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            Log.i(f116152k1, "sendCameraPhotoPlay() falied, photoName is empty");
            return;
        }
        int length = str2.getBytes().length;
        Log.i(f116152k1, "sendCameraPhotoPlay() info:  dst_ip=" + str + ", photoName=" + str2 + "; len=" + length);
        if (length < 256) {
            this.f116194Y = str2;
            m123769S((short) 199, str, 6889);
        } else {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147473U);
        }
    }

    /* renamed from: m0 */
    public void m123799m0() {
        int i11;
        this.f116214g1 = (WindowManager) getApplicationContext().getSystemService("window");
        LinearLayout linearLayout = new LinearLayout(this);
        this.f116218i1 = linearLayout;
        linearLayout.setBackgroundColor(0);
        this.f116218i1.setTag("init");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f116216h1 = layoutParams;
        layoutParams.height = 1;
        layoutParams.width = 1;
        layoutParams.flags = 1688;
        layoutParams.format = -3;
        if (Build.VERSION.SDK_INT >= 26) {
            i11 = 2038;
        } else {
            i11 = 2002;
        }
        layoutParams.type = i11;
        layoutParams.gravity = 51;
        layoutParams.x = 0;
        layoutParams.y = 0;
        this.f116214g1.addView(this.f116218i1, layoutParams);
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) getApplicationContext().getSystemService("window");
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        windowManager.getDefaultDisplay().getRealSize(new Point());
        this.f116197Z0 = displayMetrics.heightPixels;
        if (this.f116208d1 != null && this.f116203b1.isShown()) {
            WindowManager.LayoutParams layoutParams = this.f116208d1;
            layoutParams.y = 0;
            this.f116200a1.updateViewLayout(this.f116203b1, layoutParams);
        }
    }

    @Override // android.app.Service
    public void onCreate() throws IOException {
        C30685a.m124432b();
        super.onCreate();
        Log.d(f116152k1, "----onCreate----");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) getApplicationContext().getSystemService("window");
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        windowManager.getDefaultDisplay().getRealSize(new Point());
        this.f116197Z0 = displayMetrics.heightPixels;
        try {
            DatagramSocket datagramSocket = new DatagramSocket((SocketAddress) null);
            this.f116204c = datagramSocket;
            datagramSocket.setReuseAddress(true);
            this.f116204c.bind(new InetSocketAddress(6889));
            new C30516n().start();
            DatagramSocket datagramSocket2 = new DatagramSocket((SocketAddress) null);
            this.f116213g = datagramSocket2;
            datagramSocket2.setReuseAddress(true);
            this.f116213g.bind(new InetSocketAddress(C40428h.f147589e0, 6889));
            new C30526x().start();
            DatagramSocket datagramSocket3 = new DatagramSocket((SocketAddress) null);
            this.f116207d = datagramSocket3;
            datagramSocket3.setReuseAddress(true);
            this.f116207d.bind(new InetSocketAddress(6890));
            new C30517o().start();
            DatagramSocket datagramSocket4 = new DatagramSocket((SocketAddress) null);
            this.f116215h = datagramSocket4;
            datagramSocket4.setReuseAddress(true);
            this.f116215h.bind(new InetSocketAddress(C40428h.f147589e0, 6890));
            new C30527y().start();
            DatagramSocket datagramSocket5 = new DatagramSocket((SocketAddress) null);
            this.f116209e = datagramSocket5;
            datagramSocket5.setReuseAddress(true);
            this.f116209e.bind(new InetSocketAddress(6891));
            this.f116209e.setBroadcast(true);
            new C30515m().start();
            DatagramSocket datagramSocket6 = new DatagramSocket((SocketAddress) null);
            this.f116217i = datagramSocket6;
            datagramSocket6.setReuseAddress(true);
            this.f116217i.bind(new InetSocketAddress(C40428h.f147589e0, 6891));
            this.f116217i.setBroadcast(true);
            new C30525w().start();
            DatagramSocket datagramSocket7 = new DatagramSocket((SocketAddress) null);
            this.f116219j = datagramSocket7;
            datagramSocket7.setReuseAddress(true);
            this.f116219j.bind(new InetSocketAddress(C40428h.f147589e0, 6789));
            new C30512j().start();
            DatagramSocket datagramSocket8 = new DatagramSocket((SocketAddress) null);
            this.f116211f = datagramSocket8;
            datagramSocket8.setReuseAddress(true);
            this.f116211f.bind(new InetSocketAddress(6788));
            new C30521s().start();
            DatagramSocket datagramSocket9 = new DatagramSocket((SocketAddress) null);
            this.f116221k = datagramSocket9;
            datagramSocket9.setReuseAddress(true);
            this.f116221k.bind(new InetSocketAddress(C40428h.f147589e0, 6788));
            new C30513k().start();
            DatagramSocket datagramSocket10 = new DatagramSocket((SocketAddress) null);
            this.f116222l = datagramSocket10;
            datagramSocket10.setReuseAddress(true);
            this.f116222l.bind(new InetSocketAddress(6787));
            new C30519q().start();
            DatagramSocket datagramSocket11 = new DatagramSocket((SocketAddress) null);
            this.f116223m = datagramSocket11;
            datagramSocket11.setReuseAddress(true);
            this.f116223m.bind(new InetSocketAddress(6786));
            new C30523u().start();
            DatagramSocket datagramSocket12 = new DatagramSocket((SocketAddress) null);
            this.f116224n = datagramSocket12;
            datagramSocket12.setReuseAddress(true);
            this.f116224n.bind(new InetSocketAddress(6785));
            new C30522t().start();
            DatagramSocket datagramSocket13 = new DatagramSocket((SocketAddress) null);
            this.f116225o = datagramSocket13;
            datagramSocket13.setReuseAddress(true);
            this.f116225o.bind(new InetSocketAddress(C40428h.f147589e0, 6787));
            new C30511i().start();
            this.f116176K.m124011q();
            this.f116175J.m124072x();
            new C30508f().start();
            new C30506d().start();
            new C30509g().start();
            new C30507e().start();
            new C30524v().start();
            new C30518p().start();
            new C30520r().start();
        } catch (SocketException e11) {
            e11.printStackTrace();
        }
        String strM124456e = C30686b.m124456e("spkey_last_play_ip");
        if (!strM124456e.isEmpty() && !strM124456e.equals("0.0.0.0")) {
            Log.e(f116152k1, "UdpService.oncreate() call sendStopAllNotify()");
            m123792h1(strM124456e);
            m123772T0(strM124456e);
        }
        this.f116180O = (MediaProjectionManager) getSystemService("media_projection");
        int iM164320e = C40428h.m164320e();
        Log.e(f116152k1, "initIsNeedKeepScreenOn() hasPermission=" + iM164320e);
        if (iM164320e == 0) {
            m123799m0();
        }
        this.f116193X0 = new C30529b();
        C30685a.m124438h("ClientCmdTcpThreadMgr", "init() enter.");
        this.f116195Y0 = new C30531d();
        Log.e("heartbeat_tcp", "init() enter.");
        this.f116201b.m124157a(this);
        C30691g.m124481a();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) throws IOException {
        Context applicationContext;
        int i13;
        C30685a.m124432b();
        ApplicationC0064a.m247b().f216a = this;
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 26) {
            String str = f116152k1;
            Log.e(str, "startForegroundForAndroid8() enter");
            ((NotificationManager) getSystemService("notification")).createNotificationChannel(C6402c.m23248a("channel_id", "channel_name", 3));
            Notification.Builder builderM23257a = C6411l.m23257a(this, "channel_id");
            builderM23257a.setContentTitle(((Object) getText(C30454R.string.app_name)) + "" + ((Object) getText(C30454R.string.app_notification_service_running)));
            builderM23257a.setContentText(null);
            builderM23257a.setContentIntent(null);
            builderM23257a.setSmallIcon(C30454R.drawable.ic_launcher);
            builderM23257a.setLargeIcon(NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C30454R.drawable.ic_launcher));
            builderM23257a.setOngoing(false);
            builderM23257a.setAutoCancel(false);
            startForeground(99999, builderM23257a.build());
            Log.e(str, "startForegroundForAndroid8() exit");
        } else {
            Intent intent2 = new Intent(getApplicationContext(), (Class<?>) MainActivityNew.class);
            if (i14 >= 31) {
                applicationContext = getApplicationContext();
                i13 = 67108864;
            } else {
                applicationContext = getApplicationContext();
                i13 = 1073741824;
            }
            PendingIntent.getActivity(applicationContext, 0, intent2, i13);
            startForeground(99999, new NotificationCompat.Builder(this).setContentText("").setContentIntent(null).build());
        }
        return super.onStartCommand(intent, i11, i12);
    }

    /* renamed from: s1 */
    public void m123812s1() throws IOException {
        C30685a.m124432b();
        this.f116226p = false;
        DatagramSocket datagramSocket = this.f116204c;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f116204c.disconnect();
            this.f116204c = null;
        }
        DatagramSocket datagramSocket2 = this.f116213g;
        if (datagramSocket2 != null) {
            datagramSocket2.close();
            this.f116213g.disconnect();
            this.f116213g = null;
        }
        DatagramSocket datagramSocket3 = this.f116207d;
        if (datagramSocket3 != null) {
            datagramSocket3.close();
            this.f116207d.disconnect();
            this.f116207d = null;
        }
        DatagramSocket datagramSocket4 = this.f116215h;
        if (datagramSocket4 != null) {
            datagramSocket4.close();
            this.f116215h.disconnect();
            this.f116215h = null;
        }
        DatagramSocket datagramSocket5 = this.f116209e;
        if (datagramSocket5 != null) {
            datagramSocket5.close();
            this.f116209e.disconnect();
            this.f116209e = null;
        }
        DatagramSocket datagramSocket6 = this.f116217i;
        if (datagramSocket6 != null) {
            datagramSocket6.close();
            this.f116217i.disconnect();
            this.f116217i = null;
        }
        DatagramSocket datagramSocket7 = this.f116219j;
        if (datagramSocket7 != null) {
            datagramSocket7.close();
            this.f116219j.disconnect();
            this.f116219j = null;
        }
        DatagramSocket datagramSocket8 = this.f116211f;
        if (datagramSocket8 != null) {
            datagramSocket8.close();
            this.f116211f.disconnect();
            this.f116211f = null;
        }
        DatagramSocket datagramSocket9 = this.f116221k;
        if (datagramSocket9 != null) {
            datagramSocket9.close();
            this.f116221k.disconnect();
            this.f116221k = null;
        }
        if (this.f116195Y0 != null) {
            Log.e(f116152k1, " stopReceiver call mClientHeartBeatTcpThreadMgr.exit()");
            this.f116195Y0.m123851j();
        }
        if (this.f116193X0 != null) {
            Log.e(f116152k1, " stopReceiver call mClientCmdTcpThreadMgr.exit()");
            this.f116193X0.m123836i();
        }
    }

    /* renamed from: t */
    public void m123813t() {
        if (C40427g.m164311h() == 0) {
            C40428h.m164336u();
            C30695k.m124499a().m124500b(new RunnableC30535h(this));
            C30496d.m123640d().m123649j(4209, C23470c.f86893b);
        }
    }
}
