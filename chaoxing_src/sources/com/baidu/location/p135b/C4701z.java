package com.baidu.location.p135b;

import android.annotation.TargetApi;
import android.location.GnssNavigationMessage;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.baidu.location.p136c.C4704c;
import com.baidu.location.p136c.C4707f;
import com.baidu.location.p138e.C4712d;
import com.baidu.location.p139f.C4768f;
import com.baidu.location.p139f.C4776k;
import com.baidu.location.p143h.C4806i;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* renamed from: com.baidu.location.b.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4701z {

    /* renamed from: a */
    private static Object f11140a = new Object();

    /* renamed from: b */
    private static C4701z f11141b;

    /* renamed from: c */
    private HandlerThread f11142c;

    /* renamed from: d */
    private Handler f11143d;

    /* renamed from: e */
    private boolean f11144e = false;

    /* renamed from: a */
    public static C4701z m13202a() {
        C4701z c4701z;
        synchronized (f11140a) {
            try {
                if (f11141b == null) {
                    f11141b = new C4701z();
                }
                c4701z = f11141b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c4701z;
    }

    /* renamed from: b */
    public void m13205b() {
        if (this.f11144e) {
            try {
                Handler handler = this.f11143d;
                if (handler != null) {
                    handler.obtainMessage(3).sendToTarget();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public void m13206c() {
        if (this.f11144e) {
            try {
                Handler handler = this.f11143d;
                if (handler != null) {
                    handler.obtainMessage(2).sendToTarget();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: d */
    public void m13207d() {
        if (this.f11144e) {
            try {
                Handler handler = this.f11143d;
                if (handler != null) {
                    handler.obtainMessage(7).sendToTarget();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: e */
    public void m13208e() {
        if (this.f11144e) {
            return;
        }
        this.f11144e = true;
        if (this.f11142c == null) {
            HandlerThread handlerThread = new HandlerThread("LocUploadThreadManager");
            this.f11142c = handlerThread;
            handlerThread.start();
            if (this.f11142c != null) {
                this.f11143d = new Handler(this.f11142c.getLooper()) { // from class: com.baidu.location.b.z.1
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
                                        C4684i.m12976a().m13003a(location);
                                        break;
                                    }
                                } catch (Exception e11) {
                                    e11.printStackTrace();
                                    break;
                                }
                                break;
                            case 2:
                                C4700y.m13184a(C4696u.m13165c(), C4768f.m13694a().m13749u(), C4696u.m13166d(), C4696u.m13158a(), C4696u.m13167e());
                                break;
                            case 3:
                                C4700y.m13184a(C4696u.m13165c(), (C4776k) null, C4696u.m13166d(), C4673b.m12860a().m12878d(), C4696u.m13167e());
                                break;
                            case 4:
                                boolean zM13741m = C4768f.m13694a().m13741m();
                                boolean z11 = false;
                                if (C4806i.m13885b()) {
                                    zM13741m = false;
                                }
                                if (zM13741m) {
                                    if (C4686k.m13011a().m13022d() != 1) {
                                        z11 = true;
                                    }
                                } else {
                                    z11 = zM13741m;
                                }
                                if (z11) {
                                    if (C4704c.m13235a().m13242e()) {
                                        C4712d.m13416a().m13437m();
                                        C4712d.m13416a().m13433i();
                                    }
                                    C4707f.m13270a().m13277c();
                                    if (C4704c.m13235a().m13242e()) {
                                        C4700y.m13181a().m13199c();
                                    }
                                }
                                try {
                                    if (C4701z.this.f11143d != null) {
                                        C4701z.this.f11143d.sendEmptyMessageDelayed(4, C4806i.f11815Q);
                                    }
                                } catch (Exception e12) {
                                    e12.printStackTrace();
                                }
                                C4699x.m13174a().m13176b();
                                break;
                            case 5:
                                C4707f.m13270a().m13276b();
                                break;
                            case 7:
                                C4700y.m13181a().m13199c();
                                C4707f.m13270a().m13277c();
                                break;
                            case 8:
                            case 9:
                                message.getData();
                                break;
                            case 11:
                                Bundle data2 = message.getData();
                                try {
                                    C4699x.m13174a().m13175a(C4680e0.m12931a(data2.getParcelable("gnss_navigation_message")), data2.getLong("gps_time"));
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
            Handler handler = this.f11143d;
            if (handler != null) {
                handler.obtainMessage(5).sendToTarget();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        try {
            Handler handler2 = this.f11143d;
            if (handler2 != null) {
                handler2.sendEmptyMessageDelayed(4, C4806i.f11815Q);
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: f */
    public void m13209f() {
        if (this.f11144e) {
            C4684i.m12976a().m13004b();
            try {
                Handler handler = this.f11143d;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            this.f11143d = null;
            try {
                HandlerThread handlerThread = this.f11142c;
                if (handlerThread != null) {
                    handlerThread.quit();
                    this.f11142c.interrupt();
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            this.f11142c = null;
            this.f11144e = false;
        }
    }

    @TargetApi(24)
    /* renamed from: a */
    public void m13203a(GnssNavigationMessage gnssNavigationMessage, long j11) {
        if (!this.f11144e || gnssNavigationMessage == null) {
            return;
        }
        try {
            Handler handler = this.f11143d;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage(11);
                Bundle bundle = new Bundle();
                bundle.putParcelable("gnss_navigation_message", gnssNavigationMessage);
                bundle.putLong("gps_time", j11);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.sendToTarget();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m13204a(Location location, int i11) {
        if (!this.f11144e || location == null) {
            return;
        }
        try {
            Handler handler = this.f11143d;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage(1);
                Bundle bundle = new Bundle();
                bundle.putParcelable("loc", new Location(location));
                bundle.putInt("satnum", i11);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.sendToTarget();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
