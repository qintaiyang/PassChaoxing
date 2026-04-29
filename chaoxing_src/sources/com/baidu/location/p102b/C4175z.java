package com.baidu.location.p102b;

import android.annotation.TargetApi;
import android.location.GnssNavigationMessage;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.baidu.location.p103c.C4178c;
import com.baidu.location.p103c.C4181f;
import com.baidu.location.p105e.C4186d;
import com.baidu.location.p106f.C4242f;
import com.baidu.location.p106f.C4250k;
import com.baidu.location.p110h.C4280i;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* renamed from: com.baidu.location.b.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4175z {

    /* renamed from: a */
    private static Object f9413a = new Object();

    /* renamed from: b */
    private static C4175z f9414b;

    /* renamed from: c */
    private HandlerThread f9415c;

    /* renamed from: d */
    private Handler f9416d;

    /* renamed from: e */
    private boolean f9417e = false;

    /* renamed from: a */
    public static C4175z m9921a() {
        C4175z c4175z;
        synchronized (f9413a) {
            try {
                if (f9414b == null) {
                    f9414b = new C4175z();
                }
                c4175z = f9414b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4175z;
    }

    /* renamed from: b */
    public void m9924b() {
        if (this.f9417e) {
            try {
                Handler handler = this.f9416d;
                if (handler != null) {
                    handler.obtainMessage(3).sendToTarget();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public void m9925c() {
        if (this.f9417e) {
            try {
                Handler handler = this.f9416d;
                if (handler != null) {
                    handler.obtainMessage(2).sendToTarget();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* renamed from: d */
    public void m9926d() {
        if (this.f9417e) {
            try {
                Handler handler = this.f9416d;
                if (handler != null) {
                    handler.obtainMessage(7).sendToTarget();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* renamed from: e */
    public void m9927e() {
        if (this.f9417e) {
            return;
        }
        this.f9417e = true;
        if (this.f9415c == null) {
            HandlerThread handlerThread = new HandlerThread("LocUploadThreadManager");
            this.f9415c = handlerThread;
            handlerThread.start();
            if (this.f9415c != null) {
                this.f9416d = new Handler(this.f9415c.getLooper()) { // from class: com.baidu.location.b.z.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // android.os.Handler
                    public void handleMessage(Message message) {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        switch (message.what) {
                            case 1:
                                Bundle data = message.getData();
                                try {
                                    Location location = (Location) data.getParcelable("loc");
                                    data.getInt("satnum");
                                    if (location != null) {
                                        C4158i.m9695a().m9722a(location);
                                        break;
                                    }
                                } catch (Exception e10) {
                                    e10.printStackTrace();
                                    break;
                                }
                                break;
                            case 2:
                                C4174y.m9903a(C4170u.m9884c(), C4242f.m10413a().m10468u(), C4170u.m9885d(), C4170u.m9877a(), C4170u.m9886e());
                                break;
                            case 3:
                                C4174y.m9903a(C4170u.m9884c(), (C4250k) null, C4170u.m9885d(), C4147b.m9579a().m9597d(), C4170u.m9886e());
                                break;
                            case 4:
                                boolean zM10460m = C4242f.m10413a().m10460m();
                                boolean z9 = false;
                                if (C4280i.m10604b()) {
                                    zM10460m = false;
                                }
                                if (zM10460m) {
                                    if (C4160k.m9730a().m9741d() != 1) {
                                        z9 = true;
                                    }
                                } else {
                                    z9 = zM10460m;
                                }
                                if (z9) {
                                    if (C4178c.m9954a().m9961e()) {
                                        C4186d.m10135a().m10156m();
                                        C4186d.m10135a().m10152i();
                                    }
                                    C4181f.m9989a().m9996c();
                                    if (C4178c.m9954a().m9961e()) {
                                        C4174y.m9900a().m9918c();
                                    }
                                }
                                try {
                                    if (C4175z.this.f9416d != null) {
                                        C4175z.this.f9416d.sendEmptyMessageDelayed(4, C4280i.f10088Q);
                                    }
                                } catch (Exception e11) {
                                    e11.printStackTrace();
                                }
                                C4173x.m9893a().m9895b();
                                break;
                            case 5:
                                C4181f.m9989a().m9995b();
                                break;
                            case 7:
                                C4174y.m9900a().m9918c();
                                C4181f.m9989a().m9996c();
                                break;
                            case 8:
                            case 9:
                                message.getData();
                                break;
                            case 11:
                                Bundle data2 = message.getData();
                                try {
                                    C4173x.m9893a().m9894a(C4154e0.m9650a(data2.getParcelable("gnss_navigation_message")), data2.getLong("gps_time"));
                                    break;
                                } catch (Exception unused) {
                                    break;
                                }
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                };
            }
        }
        try {
            Handler handler = this.f9416d;
            if (handler != null) {
                handler.obtainMessage(5).sendToTarget();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        try {
            Handler handler2 = this.f9416d;
            if (handler2 != null) {
                handler2.sendEmptyMessageDelayed(4, C4280i.f10088Q);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: f */
    public void m9928f() {
        if (this.f9417e) {
            C4158i.m9695a().m9723b();
            try {
                Handler handler = this.f9416d;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            this.f9416d = null;
            try {
                HandlerThread handlerThread = this.f9415c;
                if (handlerThread != null) {
                    handlerThread.quit();
                    this.f9415c.interrupt();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            this.f9415c = null;
            this.f9417e = false;
        }
    }

    @TargetApi(24)
    /* renamed from: a */
    public void m9922a(GnssNavigationMessage gnssNavigationMessage, long j9) {
        if (!this.f9417e || gnssNavigationMessage == null) {
            return;
        }
        try {
            Handler handler = this.f9416d;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage(11);
                Bundle bundle = new Bundle();
                bundle.putParcelable("gnss_navigation_message", gnssNavigationMessage);
                bundle.putLong("gps_time", j9);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.sendToTarget();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m9923a(Location location, int i9) {
        if (!this.f9417e || location == null) {
            return;
        }
        try {
            Handler handler = this.f9416d;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage(1);
                Bundle bundle = new Bundle();
                bundle.putParcelable("loc", new Location(location));
                bundle.putInt("satnum", i9);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.sendToTarget();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
