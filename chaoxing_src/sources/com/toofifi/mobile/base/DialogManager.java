package com.toofifi.mobile.base;

import a30.ApplicationC0064a;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;
import b30.InterfaceC2862a;
import com.daimajia.numberprogressbar.NumberProgressBar;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.bean.DeviceInfo;
import com.toofifi.mobile.common.AppStatusManager;
import com.toofifi.mobile.component.net.UdpService;
import com.toofifi.mobile.p456ui.activity.MainActivityNew;
import com.toofifi.mobile.smallball.C30610c;
import com.toofifi.mobile.utils.C30685a;
import com.toofifi.mobile.utils.C30686b;
import com.toofifi.mobile.utils.C30688d;
import com.toofifi.mobile.utils.C30693i;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import t20.C40133d;
import u20.C40427g;
import u20.C40428h;
import u20.InterfaceC40426f;
import v20.DialogC40617a;
import v20.ViewOnClickListenerC40618b;
import v20.ViewOnClickListenerC40624h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DialogManager {

    /* renamed from: c */
    public static DialogC40617a f116065c;

    /* renamed from: d */
    public static NumberProgressBar f116066d;

    /* renamed from: e */
    public static EditText f116067e;

    /* renamed from: f */
    public static EditText f116068f;

    /* renamed from: a */
    public static LinkedHashMap<Integer, C40133d> f116063a = new LinkedHashMap<>();

    /* renamed from: b */
    public static BlockingQueue<C40133d> f116064b = new ArrayBlockingQueue(6);

    /* renamed from: g */
    public static C30466a f116069g = null;

    /* renamed from: h */
    public static boolean f116070h = true;

    /* renamed from: i */
    public static Handler f116071i = new HandlerC30478l();

    /* renamed from: j */
    public static DialogInterface.OnDismissListener f116072j = new DialogInterfaceOnDismissListenerC30486t();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.base.DialogManager$a */
    public static class C30466a extends Thread {
        private C30466a() {
        }

        public /* synthetic */ C30466a(HandlerC30478l handlerC30478l) {
            this();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (DialogManager.f116070h) {
                try {
                    C40133d c40133d = (C40133d) DialogManager.f116064b.take();
                    if (c40133d.f146265d != 0) {
                        DialogManager.f116063a.remove(Integer.valueOf(c40133d.f146262a));
                        DialogManager.m123620h();
                    } else {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = c40133d.f146262a;
                        messageObtain.obj = c40133d;
                        DialogManager.f116071i.sendMessage(messageObtain);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            Log.e("DialogManager", "while(true) end ...");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.base.DialogManager$c */
    public static class DialogInterfaceOnCancelListenerC30469c implements DialogInterface.OnCancelListener {
        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            DialogManager.f116067e.setText("");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.base.DialogManager$f */
    public static class ViewOnClickListenerC30472f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f116073a;

        /* renamed from: b */
        public final /* synthetic */ String f116074b;

        public ViewOnClickListenerC30472f(int i11, String str) {
            this.f116073a = i11;
            this.f116074b = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Context applicationContext;
            int i11;
            NBSActionInstrumentation.onClickEventEnter(view);
            String strTrim = DialogManager.f116067e.getText().toString().trim();
            if (strTrim != null && strTrim.length() == this.f116073a) {
                C40428h.f147609u = strTrim;
                ApplicationC0064a.m247b().f216a.m123809r0(this.f116074b, strTrim);
                DialogManager.m123623k();
            } else {
                if ("".equals(strTrim)) {
                    applicationContext = ApplicationC0064a.m247b().getApplicationContext();
                    i11 = C30454R.string.pincode_input_empty;
                } else {
                    applicationContext = ApplicationC0064a.m247b().getApplicationContext();
                    i11 = C30454R.string.pincode_input_length_error;
                }
                Toast.makeText(applicationContext, i11, 0).show();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.base.DialogManager$g */
    public static class DialogInterfaceOnCancelListenerC30473g implements DialogInterface.OnCancelListener {
        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            DialogManager.f116067e.setText("");
            Message messageObtain = Message.obtain();
            messageObtain.what = 4240;
            messageObtain.arg1 = 1;
            C30496d.m123640d().m123655p(messageObtain, 0L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.base.DialogManager$m */
    public static class ViewOnClickListenerC30479m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C30610c f116075a;

        public ViewOnClickListenerC30479m(C30610c c30610c) {
            this.f116075a = c30610c;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            UdpService udpService = ApplicationC0064a.m247b().f216a;
            C30610c c30610c = this.f116075a;
            udpService.m123815u((byte) 3, c30610c.f116862a, c30610c.f116863b, c30610c.f116867f, c30610c.f116868g);
            DialogManager.m123623k();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.base.DialogManager$o */
    public static class ViewOnClickListenerC30481o implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EditText f116076a;

        public ViewOnClickListenerC30481o(EditText editText) {
            this.f116076a = editText;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            Context context;
            String string;
            int i11;
            NBSActionInstrumentation.onClickEventEnter(view);
            String strTrim = this.f116076a.getText().toString().trim();
            if (TextUtils.isEmpty(strTrim)) {
                context = C40428h.f147605q;
                i11 = C30454R.string.ip_empty;
            } else {
                if (strTrim.length() >= 6) {
                    String upperCase = strTrim.toUpperCase();
                    int length = 8;
                    byte[] bArr = {0, 0, 0, 0, 0, 0, 0, 0};
                    byte[] bytes = upperCase.getBytes();
                    if (bytes.length <= 8) {
                        length = bytes.length;
                    }
                    System.arraycopy(bytes, 0, bArr, 0, length);
                    String strM124495d = "";
                    for (DeviceInfo deviceInfo : C40428h.m164324i()) {
                        if (deviceInfo.isUsePinCode == 1 && C30688d.m124466e(deviceInfo.pincodeBytes, bArr)) {
                            C30685a.m124438h("Pincode", "pincodeBytes = " + Arrays.toString(bArr) + ", ip already exist, ip = " + deviceInfo.f116086ip);
                            strM124495d = deviceInfo.f116086ip;
                        }
                    }
                    if (TextUtils.isEmpty(strM124495d)) {
                        strM124495d = C30693i.m124495d(upperCase);
                    }
                    C30685a.m124438h("Pincode", "acrossIpStr = " + upperCase + ", after parsePincodeStr  acrossIp= " + strM124495d);
                    if (!TextUtils.isEmpty(strM124495d)) {
                        C30686b.m124459h("spkey_last_input_acrossip", strTrim);
                        if (!TextUtils.isEmpty(C40428h.f147602n) && strM124495d.equals(C40428h.f147602n)) {
                            DialogManager.m123623k();
                            context = C40428h.f147605q;
                            string = context.getText(C30454R.string.tip_connected_target_device).toString();
                            Toast.makeText(context, string, 0).show();
                            NBSActionInstrumentation.onClickEventExit();
                        }
                        if (ApplicationC0064a.m247b().f216a != null) {
                            if (!AppStatusManager.m123663g()) {
                                ApplicationC0064a.m247b().f216a.m123792h1(AppStatusManager.m123658b());
                            }
                            ApplicationC0064a.m247b().f216a.m123772T0(C40428h.f147602n);
                        }
                        Context context2 = C40428h.f147605q;
                        if (context2 instanceof MainActivityNew) {
                            ((MainActivityNew) context2).m124261a6();
                        }
                        C40427g.f147537a = 0;
                        C40427g.m164308e(0);
                        C30496d.m123640d().m123649j(4242, 0L);
                        C40428h.m164326k(null);
                        C30496d.m123640d().m123649j(InterfaceC40426f.f147536z0, 0L);
                        if (!C40427g.m164314k(upperCase)) {
                            ApplicationC0064a.m247b().f216a.m123786e(strM124495d, upperCase);
                        } else {
                            ApplicationC0064a.m247b().f216a.m123786e(strM124495d, "");
                        }
                        DialogManager.m123623k();
                        NBSActionInstrumentation.onClickEventExit();
                    }
                }
                context = C40428h.f147605q;
                i11 = C30454R.string.ip_illegal;
            }
            string = context.getString(i11);
            Toast.makeText(context, string, 0).show();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.base.DialogManager$r */
    public static class ViewOnClickListenerC30484r implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C40133d f116077a;

        public ViewOnClickListenerC30484r(C40133d c40133d) {
            this.f116077a = c40133d;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            Message messageObtain = Message.obtain();
            messageObtain.what = InterfaceC40426f.f147484Z0;
            messageObtain.arg1 = this.f116077a.f146264c;
            C30496d.m123640d().m123653n(messageObtain);
            DialogManager.m123623k();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.base.DialogManager$w */
    public static class ViewOnClickListenerC30489w implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C40133d f116078a;

        public ViewOnClickListenerC30489w(C40133d c40133d) {
            this.f116078a = c40133d;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int i11 = this.f116078a.f146266e;
            if (i11 == 1) {
                ApplicationC0064a.m247b().f216a.m123745E0();
            } else if (i11 == 2 || i11 == 3 || i11 == 4) {
                ApplicationC0064a.m247b().f216a.m123777X0();
            }
            DialogManager.m123623k();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.base.DialogManager$y */
    public static class ViewOnClickListenerC30491y implements View.OnClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.toofifi.mobile.base.DialogManager$y$a */
        public class a implements InterfaceC2862a {
            public a(ViewOnClickListenerC30491y viewOnClickListenerC30491y) {
            }

            @Override // b30.InterfaceC2862a
            /* renamed from: a */
            public void mo3181a() {
                C30496d.m123640d().m123646g(4101);
            }

            @Override // b30.InterfaceC2862a
            /* renamed from: b */
            public void mo3182b() {
                C30496d.m123640d().m123647h(MainActivityNew.class.hashCode(), InterfaceC40426f.f147486a0);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C30686b.m124459h("spkey_tiped_time", Long.valueOf(System.currentTimeMillis() / 1000));
            DialogManager.m123623k();
            Message messageObtain = Message.obtain();
            messageObtain.what = InterfaceC40426f.f147533y;
            messageObtain.obj = new a(this);
            C30496d.m123640d().m123651l(MainActivityNew.class.hashCode(), messageObtain);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: g */
    public static /* synthetic */ DialogC40617a m123619g(DialogC40617a dialogC40617a) {
        f116065c = null;
        return null;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class LocaleChangeReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.intent.action.LOCALE_CHANGED")) {
                Log.e("DialogManager", "Language changed !!!");
                DialogManager.m123623k();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.base.DialogManager$a0 */
    public static class ViewOnClickListenerC30467a0 implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            DialogManager.m123623k();
            C30496d.m123640d().m123646g(InterfaceC40426f.f147504j0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.base.DialogManager$b */
    public static class ViewOnClickListenerC30468b implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws NumberFormatException {
            Context applicationContext;
            int i11;
            NBSActionInstrumentation.onClickEventEnter(view);
            String strTrim = DialogManager.f116067e.getText().toString().trim();
            if (strTrim != null && (strTrim.length() == 4 || strTrim.length() == 6)) {
                int iM124492a = C30693i.m124492a(strTrim);
                C40428h.f147608t = iM124492a;
                if (iM124492a == 0) {
                    C40428h.f147608t = -1;
                }
                C30496d.m123640d().m123646g(4210);
                DialogManager.m123623k();
            } else {
                if ("".equals(strTrim)) {
                    applicationContext = ApplicationC0064a.m247b().getApplicationContext();
                    i11 = C30454R.string.pincode_input_empty;
                } else {
                    applicationContext = ApplicationC0064a.m247b().getApplicationContext();
                    i11 = C30454R.string.pincode_input_length_error;
                }
                Toast.makeText(applicationContext, i11, 0).show();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.base.DialogManager$d */
    public static class C30470d implements ViewOnClickListenerC40618b.a {
        @Override // v20.ViewOnClickListenerC40618b.a
        /* renamed from: a */
        public void mo123639a() {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147504j0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.base.DialogManager$e */
    public static class ViewOnClickListenerC30471e implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            DialogManager.m123623k();
            Message messageObtain = Message.obtain();
            messageObtain.what = 4240;
            messageObtain.arg1 = 1;
            C30496d.m123640d().m123655p(messageObtain, 0L);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.base.DialogManager$h */
    public static class C30474h implements ViewOnClickListenerC40618b.a {
        @Override // v20.ViewOnClickListenerC40618b.a
        /* renamed from: a */
        public void mo123639a() {
            Message messageObtain = Message.obtain();
            messageObtain.what = 4240;
            messageObtain.arg1 = 1;
            C30496d.m123640d().m123655p(messageObtain, 0L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.base.DialogManager$i */
    public static class ViewOnClickListenerC30475i implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            String strTrim = DialogManager.f116068f.getText().toString().trim();
            if ("".equals(strTrim)) {
                Toast.makeText(ApplicationC0064a.m247b().getApplicationContext(), C30454R.string.devname_input_empty, 0).show();
            } else {
                C40428h.f147597i0.lock();
                C30686b.m124459h("spkey_mobile_devname", strTrim);
                C40428h.f147597i0.unlock();
                DialogManager.m123623k();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.base.DialogManager$k */
    public static class ViewOnClickListenerC30477k implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            DialogManager.m123623k();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.base.DialogManager$l */
    public static class HandlerC30478l extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C40133d c40133d = (C40133d) message.obj;
            switch (message.what) {
                case 0:
                    DialogManager.m123630r(c40133d);
                    break;
                case 1:
                    DialogManager.m123627o(c40133d);
                    break;
                case 2:
                    DialogManager.m123638z(c40133d);
                    break;
                case 3:
                    DialogManager.m123637y(c40133d);
                    break;
                case 4:
                    DialogManager.m123628p(c40133d);
                    break;
                case 5:
                    DialogManager.m123636x(c40133d);
                    break;
                case 6:
                    DialogManager.m123633u(c40133d);
                    break;
                case 7:
                    DialogManager.m123631s(c40133d);
                    break;
                case 8:
                    DialogManager.m123629q(c40133d);
                    break;
                case 9:
                    DialogManager.m123625m(c40133d);
                    break;
                case 10:
                    DialogManager.m123621i(c40133d);
                    break;
                case 11:
                    DialogManager.m123632t(c40133d);
                    break;
                case 12:
                    DialogManager.m123634v(c40133d);
                    break;
                case 14:
                    DialogManager.m123626n(c40133d);
                    break;
                case 15:
                    DialogManager.m123635w(c40133d);
                    break;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.base.DialogManager$n */
    public static class ViewOnClickListenerC30480n implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            DialogManager.m123623k();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.base.DialogManager$p */
    public static class ViewOnClickListenerC30482p implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ApplicationC0064a.m247b().f216a.m123818v0();
            DialogManager.m123623k();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.base.DialogManager$q */
    public static class ViewOnClickListenerC30483q implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ApplicationC0064a.m247b().f216a.m123822x(2);
            DialogManager.m123623k();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.base.DialogManager$s */
    public static class ViewOnClickListenerC30485s implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            DialogManager.m123623k();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.base.DialogManager$t */
    public static class DialogInterfaceOnDismissListenerC30486t implements DialogInterface.OnDismissListener {
        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (DialogManager.f116065c != null && DialogManager.f116063a.containsKey(Integer.valueOf(DialogManager.f116065c.m165258a()))) {
                DialogManager.f116065c.m165258a();
                DialogManager.f116063a.remove(Integer.valueOf(DialogManager.f116065c.m165258a()));
                DialogManager.m123619g(null);
                DialogManager.m123620h();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.base.DialogManager$u */
    public static class ViewOnClickListenerC30487u implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C40428h.f147567N = true;
            DialogManager.m123623k();
            Context context = C40428h.f147605q;
            Activity activity = (Activity) context;
            if (!(activity instanceof MainActivityNew)) {
                context.startActivity(new Intent(C40428h.f147605q, (Class<?>) MainActivityNew.class));
                activity.finish();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.base.DialogManager$v */
    public static class ViewOnClickListenerC30488v implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            DialogManager.m123623k();
            Activity activity = (Activity) C40428h.f147605q;
            if (activity instanceof MainActivityNew) {
                activity.finish();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.base.DialogManager$x */
    public static class ViewOnClickListenerC30490x implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C30686b.m124459h("spkey_tiped_time", Long.valueOf(System.currentTimeMillis() / 1000));
            DialogManager.m123623k();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.base.DialogManager$z */
    public static class DialogInterfaceOnCancelListenerC30492z implements DialogInterface.OnCancelListener {
        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            C30686b.m124459h("spkey_tiped_time", Long.valueOf(System.currentTimeMillis() / 1000));
        }
    }

    /* renamed from: a */
    public static int m123613a() {
        DialogC40617a dialogC40617a = f116065c;
        if (dialogC40617a != null) {
            return dialogC40617a.m165258a();
        }
        return -1;
    }

    /* renamed from: e */
    public static C40133d m123617e(int i11) {
        C40133d c40133d = f116063a.containsKey(Integer.valueOf(i11)) ? f116063a.get(Integer.valueOf(i11)) : null;
        return c40133d == null ? new C40133d(i11) : c40133d;
    }

    /* renamed from: h */
    public static void m123620h() {
        HandlerC30478l handlerC30478l = null;
        if (f116069g == null) {
            C30466a c30466a = new C30466a(handlerC30478l);
            f116069g = c30466a;
            c30466a.start();
        }
        DialogC40617a dialogC40617a = f116065c;
        if (dialogC40617a != null && !dialogC40617a.m165260c()) {
            f116065c = null;
        }
        if (f116065c == null && f116064b.size() == 0) {
            try {
                Iterator<Map.Entry<Integer, C40133d>> it = f116063a.entrySet().iterator();
                if (it.hasNext()) {
                    f116064b.offer(it.next().getValue());
                }
            } catch (Exception e11) {
                e11.getStackTrace();
            }
        }
    }

    /* renamed from: k */
    public static void m123623k() {
        DialogC40617a dialogC40617a = f116065c;
        if (dialogC40617a != null) {
            int iM165258a = dialogC40617a.m165258a();
            if (f116063a.containsKey(Integer.valueOf(iM165258a))) {
                f116063a.remove(Integer.valueOf(iM165258a));
            }
            if (f116065c.isShowing()) {
                f116065c.dismiss();
            }
            f116065c = null;
            m123620h();
        }
    }

    /* renamed from: l */
    public static void m123624l(C40133d c40133d) {
        if (f116069g == null) {
            C30466a c30466a = new C30466a(null);
            f116069g = c30466a;
            c30466a.start();
        }
        f116063a.put(Integer.valueOf(c40133d.f146262a), c40133d);
    }

    /* renamed from: m */
    public static void m123625m(C40133d c40133d) {
        C30610c c30610c = (C30610c) c40133d.f146267f;
        int i11 = c40133d.f146264c;
        String string = i11 == 0 ? ApplicationC0064a.m247b().getText(C30454R.string.giveup_host_permission).toString() : 1 == i11 ? String.format(ApplicationC0064a.m247b().getText(C30454R.string.switch_host_permission).toString(), c30610c.f116864c) : null;
        if (m123613a() != c40133d.f146262a) {
            m123623k();
        }
        if (f116065c == null && C40428h.f147605q != null) {
            ViewOnClickListenerC40618b viewOnClickListenerC40618b = new ViewOnClickListenerC40618b(C40428h.f147605q);
            f116065c = viewOnClickListenerC40618b;
            viewOnClickListenerC40618b.m165259b(c40133d.f146262a);
            f116065c.setOnDismissListener(f116072j);
            ((ViewOnClickListenerC40618b) f116065c).m165263f(string);
            ((ViewOnClickListenerC40618b) f116065c).m165265h(C30454R.string.cancel);
            ((ViewOnClickListenerC40618b) f116065c).m165268k(C30454R.string.confirm);
            ((ViewOnClickListenerC40618b) f116065c).m165266i(new ViewOnClickListenerC30479m(c30610c));
        }
        DialogC40617a dialogC40617a = f116065c;
        if (dialogC40617a == null || dialogC40617a.isShowing()) {
            m123623k();
        } else {
            f116065c.show();
        }
    }

    /* renamed from: o */
    public static void m123627o(C40133d c40133d) {
        int i11 = C30454R.string.change_movie_mode;
        if (m123613a() != c40133d.f146262a) {
            m123623k();
        }
        if (f116065c == null && C40428h.f147605q != null) {
            ViewOnClickListenerC40618b viewOnClickListenerC40618b = new ViewOnClickListenerC40618b(C40428h.f147605q);
            f116065c = viewOnClickListenerC40618b;
            viewOnClickListenerC40618b.m165259b(c40133d.f146262a);
            f116065c.setOnDismissListener(f116072j);
            int i12 = c40133d.f146266e;
            if (i12 == 1) {
                i11 = C30454R.string.change_func_mode1;
            } else if (i12 == 2) {
                i11 = C30454R.string.change_func_mode2;
            } else if (i12 == 3) {
                i11 = C30454R.string.change_func_mode3;
            } else if (i12 == 4) {
                i11 = C30454R.string.change_func_mode4;
            }
            ((ViewOnClickListenerC40618b) f116065c).m165270m(i11);
            ((ViewOnClickListenerC40618b) f116065c).m165265h(C30454R.string.cancel);
            ((ViewOnClickListenerC40618b) f116065c).m165268k(C30454R.string.stop_screen);
            ((ViewOnClickListenerC40618b) f116065c).m165266i(new ViewOnClickListenerC30489w(c40133d));
        }
        DialogC40617a dialogC40617a = f116065c;
        if (dialogC40617a == null || dialogC40617a.isShowing()) {
            m123623k();
        } else {
            f116065c.show();
        }
    }

    /* renamed from: w */
    public static void m123635w(C40133d c40133d) {
        int i11 = c40133d.f146264c;
        if (m123613a() != c40133d.f146262a) {
            m123623k();
        }
        if (f116065c == null && C40428h.f147605q != null) {
            ViewOnClickListenerC40618b viewOnClickListenerC40618b = new ViewOnClickListenerC40618b(C40428h.f147605q);
            f116065c = viewOnClickListenerC40618b;
            viewOnClickListenerC40618b.m165259b(c40133d.f146262a);
            f116065c.setOnDismissListener(f116072j);
            ((ViewOnClickListenerC40618b) f116065c).m165263f(C40428h.f147605q.getText(0).toString());
            ((ViewOnClickListenerC40618b) f116065c).m165265h(C30454R.string.refuse_pull);
            ((ViewOnClickListenerC40618b) f116065c).m165268k(C30454R.string.accept_pull);
            ((ViewOnClickListenerC40618b) f116065c).m165266i(new ViewOnClickListenerC30484r(c40133d));
            ((ViewOnClickListenerC40618b) f116065c).m165261d(new ViewOnClickListenerC30485s());
        }
        DialogC40617a dialogC40617a = f116065c;
        if (dialogC40617a == null || dialogC40617a.isShowing()) {
            m123623k();
        } else {
            f116065c.show();
        }
    }

    /* renamed from: y */
    public static void m123637y(C40133d c40133d) {
        Log.e("DialogManager", "showTipDialogByReceiver() be called, info:getCurrentDialogIndex()=" + m123613a() + ",dlgInfo.index=" + c40133d.f146262a);
        if (m123613a() != c40133d.f146262a) {
            m123623k();
        }
        if (f116065c == null && C40428h.f147605q != null) {
            ViewOnClickListenerC40624h viewOnClickListenerC40624h = new ViewOnClickListenerC40624h(C40428h.f147605q);
            f116065c = viewOnClickListenerC40624h;
            viewOnClickListenerC40624h.m165259b(c40133d.f146262a);
            f116065c.setOnDismissListener(f116072j);
            ((ViewOnClickListenerC40624h) f116065c).m165296f(c40133d.f146263b);
        }
        DialogC40617a dialogC40617a = f116065c;
        if (dialogC40617a == null || dialogC40617a.isShowing()) {
            m123623k();
        } else {
            f116065c.show();
        }
    }

    /* renamed from: i */
    public static void m123621i(C40133d c40133d) {
        Context context;
        String string;
        int i11;
        if (m123613a() != c40133d.f146262a) {
            m123623k();
        }
        if (f116065c == null && (context = C40428h.f147605q) != null) {
            int i12 = c40133d.f146264c;
            if (i12 == 0) {
                i11 = C30454R.string.across_ip_connect;
            } else if (i12 == 1) {
                i11 = C30454R.string.mobile_dev_connect_failed_title;
            } else {
                string = null;
                ViewOnClickListenerC40618b viewOnClickListenerC40618b = new ViewOnClickListenerC40618b(C40428h.f147605q);
                f116065c = viewOnClickListenerC40618b;
                viewOnClickListenerC40618b.m165259b(c40133d.f146262a);
                f116065c.setOnDismissListener(f116072j);
                ((ViewOnClickListenerC40618b) f116065c).m165263f(string);
                View viewInflate = ((Activity) C40428h.f147605q).getLayoutInflater().inflate(C30454R.layout.acrossip_input, (ViewGroup) null);
                EditText editText = (EditText) viewInflate.findViewById(C30454R.id.et_across_ip);
                editText.setText((CharSequence) C30686b.m124455d("spkey_last_input_acrossip", ""));
                ((ViewOnClickListenerC40618b) f116065c).m165267j(viewInflate);
                ((ViewOnClickListenerC40618b) f116065c).m165261d(new ViewOnClickListenerC30480n());
                ((ViewOnClickListenerC40618b) f116065c).m165266i(new ViewOnClickListenerC30481o(editText));
            }
            string = context.getString(i11);
            ViewOnClickListenerC40618b viewOnClickListenerC40618b2 = new ViewOnClickListenerC40618b(C40428h.f147605q);
            f116065c = viewOnClickListenerC40618b2;
            viewOnClickListenerC40618b2.m165259b(c40133d.f146262a);
            f116065c.setOnDismissListener(f116072j);
            ((ViewOnClickListenerC40618b) f116065c).m165263f(string);
            View viewInflate2 = ((Activity) C40428h.f147605q).getLayoutInflater().inflate(C30454R.layout.acrossip_input, (ViewGroup) null);
            EditText editText2 = (EditText) viewInflate2.findViewById(C30454R.id.et_across_ip);
            editText2.setText((CharSequence) C30686b.m124455d("spkey_last_input_acrossip", ""));
            ((ViewOnClickListenerC40618b) f116065c).m165267j(viewInflate2);
            ((ViewOnClickListenerC40618b) f116065c).m165261d(new ViewOnClickListenerC30480n());
            ((ViewOnClickListenerC40618b) f116065c).m165266i(new ViewOnClickListenerC30481o(editText2));
        }
        DialogC40617a dialogC40617a = f116065c;
        if (dialogC40617a != null && !dialogC40617a.isShowing()) {
            f116065c.show();
        } else {
            m123623k();
        }
    }

    /* renamed from: n */
    public static void m123626n(C40133d c40133d) {
        String string = ApplicationC0064a.m247b().getText(C30454R.string.if_accept_pull_play).toString();
        if (m123613a() != c40133d.f146262a) {
            m123623k();
        }
        if (f116065c == null && C40428h.f147605q != null) {
            ViewOnClickListenerC40618b viewOnClickListenerC40618b = new ViewOnClickListenerC40618b(C40428h.f147605q);
            f116065c = viewOnClickListenerC40618b;
            viewOnClickListenerC40618b.m165259b(c40133d.f146262a);
            f116065c.setOnDismissListener(f116072j);
            ((ViewOnClickListenerC40618b) f116065c).m165263f(string);
            ((ViewOnClickListenerC40618b) f116065c).m165265h(C30454R.string.refuse_pull);
            ((ViewOnClickListenerC40618b) f116065c).m165268k(C30454R.string.accept_pull);
            ((ViewOnClickListenerC40618b) f116065c).m165266i(new ViewOnClickListenerC30482p());
            ((ViewOnClickListenerC40618b) f116065c).m165261d(new ViewOnClickListenerC30483q());
        }
        DialogC40617a dialogC40617a = f116065c;
        if (dialogC40617a != null && !dialogC40617a.isShowing()) {
            f116065c.show();
        } else {
            m123623k();
        }
    }

    /* renamed from: p */
    public static void m123628p(C40133d c40133d) {
        if (m123613a() != c40133d.f146262a) {
            m123623k();
        }
        if (f116065c == null && C40428h.f147605q != null) {
            ViewOnClickListenerC40618b viewOnClickListenerC40618b = new ViewOnClickListenerC40618b(C40428h.f147605q);
            f116065c = viewOnClickListenerC40618b;
            viewOnClickListenerC40618b.m165259b(c40133d.f146262a);
            f116065c.setOnDismissListener(f116072j);
            ((ViewOnClickListenerC40618b) f116065c).m165270m(C30454R.string.updtae_find);
            ((ViewOnClickListenerC40618b) f116065c).m165261d(new ViewOnClickListenerC30490x());
            ((ViewOnClickListenerC40618b) f116065c).m165266i(new ViewOnClickListenerC30491y());
            f116065c.setOnCancelListener(new DialogInterfaceOnCancelListenerC30492z());
        }
        DialogC40617a dialogC40617a = f116065c;
        if (dialogC40617a != null && !dialogC40617a.isShowing()) {
            f116065c.show();
        } else {
            m123623k();
        }
    }

    /* renamed from: q */
    public static void m123629q(C40133d c40133d) {
        int i11;
        if (m123613a() != c40133d.f146262a) {
            m123623k();
        }
        Object obj = c40133d.f146267f;
        if (obj != null && 1 == ((Integer) obj).intValue()) {
            i11 = C30454R.string.haveno_float_permission2;
        } else {
            i11 = C30454R.string.haveno_float_permission;
        }
        if (f116065c == null && C40428h.f147605q != null) {
            ViewOnClickListenerC40624h viewOnClickListenerC40624h = new ViewOnClickListenerC40624h(C40428h.f147605q);
            f116065c = viewOnClickListenerC40624h;
            viewOnClickListenerC40624h.m165259b(c40133d.f146262a);
            f116065c.setOnDismissListener(f116072j);
            ((ViewOnClickListenerC40624h) f116065c).m165296f(C40428h.f147605q.getText(i11).toString());
            ((ViewOnClickListenerC40624h) f116065c).m165295d(new ViewOnClickListenerC30477k());
        }
        DialogC40617a dialogC40617a = f116065c;
        if (dialogC40617a != null && !dialogC40617a.isShowing()) {
            f116065c.show();
        } else {
            m123623k();
        }
    }

    /* renamed from: r */
    public static void m123630r(C40133d c40133d) {
        if (m123613a() != c40133d.f146262a) {
            m123623k();
        }
        if (f116065c == null && C40428h.f147605q != null) {
            ViewOnClickListenerC40624h viewOnClickListenerC40624h = new ViewOnClickListenerC40624h(C40428h.f147605q);
            f116065c = viewOnClickListenerC40624h;
            viewOnClickListenerC40624h.m165259b(c40133d.f146262a);
            f116065c.setOnDismissListener(f116072j);
            ((ViewOnClickListenerC40624h) f116065c).m165296f(String.format(C40428h.f147605q.getText(C30454R.string.app_incompatible_version).toString(), C40428h.m164323h(C40428h.f147602n)));
            ((ViewOnClickListenerC40624h) f116065c).m165295d(new ViewOnClickListenerC30487u());
        }
        DialogC40617a dialogC40617a = f116065c;
        if (dialogC40617a != null && !dialogC40617a.isShowing() && !C40428h.f147567N && C40428h.m164328m()) {
            f116065c.show();
        } else {
            C40428h.f147567N = true;
            m123623k();
        }
    }

    /* renamed from: s */
    public static void m123631s(C40133d c40133d) {
        if (m123613a() != c40133d.f146262a) {
            m123623k();
        }
        if (f116065c == null && C40428h.f147605q != null) {
            ViewOnClickListenerC40618b viewOnClickListenerC40618b = new ViewOnClickListenerC40618b(C40428h.f147605q);
            f116065c = viewOnClickListenerC40618b;
            viewOnClickListenerC40618b.m165259b(c40133d.f146262a);
            f116065c.setOnDismissListener(f116072j);
            ((ViewOnClickListenerC40618b) f116065c).m165270m(C30454R.string.devname_input_title);
            View viewInflate = ((Activity) C40428h.f147605q).getLayoutInflater().inflate(C30454R.layout.mobile_devname_input, (ViewGroup) null);
            f116068f = (EditText) viewInflate.findViewById(C30454R.id.et_mobile_devname);
            ((ViewOnClickListenerC40618b) f116065c).m165267j(viewInflate);
            f116068f.setText(C40428h.m164322g());
            ((ViewOnClickListenerC40618b) f116065c).m165266i(new ViewOnClickListenerC30475i());
            f116065c.setOnCancelListener(new DialogInterfaceOnCancelListenerC30476j());
        }
        DialogC40617a dialogC40617a = f116065c;
        if (dialogC40617a != null && !dialogC40617a.isShowing()) {
            f116065c.show();
        } else {
            m123623k();
        }
    }

    /* renamed from: t */
    public static void m123632t(C40133d c40133d) {
        if (m123613a() != c40133d.f146262a) {
            m123623k();
        }
        if (f116065c == null && C40428h.f147605q != null) {
            ViewOnClickListenerC40618b viewOnClickListenerC40618b = new ViewOnClickListenerC40618b(C40428h.f147605q);
            f116065c = viewOnClickListenerC40618b;
            viewOnClickListenerC40618b.m165259b(c40133d.f146262a);
            f116065c.setOnDismissListener(f116072j);
            int i11 = c40133d.f146264c;
            String str = (String) c40133d.f146267f;
            ((ViewOnClickListenerC40618b) f116065c).m165263f(C40428h.m164323h(str));
            View viewInflate = ((Activity) C40428h.f147605q).getLayoutInflater().inflate(C30454R.layout.pincode_input, (ViewGroup) null);
            EditText editText = (EditText) viewInflate.findViewById(C30454R.id.et_pin_code);
            f116067e = editText;
            if (i11 > 0) {
                editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i11)});
            }
            ((ViewOnClickListenerC40618b) f116065c).m165267j(viewInflate);
            f116067e.setText("");
            ((ViewOnClickListenerC40618b) f116065c).m165261d(new ViewOnClickListenerC30471e());
            ((ViewOnClickListenerC40618b) f116065c).m165266i(new ViewOnClickListenerC30472f(i11, str));
            f116065c.setOnCancelListener(new DialogInterfaceOnCancelListenerC30473g());
            ((ViewOnClickListenerC40618b) f116065c).m165264g(new C30474h());
        }
        DialogC40617a dialogC40617a = f116065c;
        if (dialogC40617a != null && !dialogC40617a.isShowing()) {
            f116065c.show();
        } else {
            m123623k();
        }
    }

    /* renamed from: u */
    public static void m123633u(C40133d c40133d) {
        if (m123613a() != c40133d.f146262a) {
            m123623k();
        }
        if (f116065c == null && C40428h.f147605q != null) {
            ViewOnClickListenerC40618b viewOnClickListenerC40618b = new ViewOnClickListenerC40618b(C40428h.f147605q);
            f116065c = viewOnClickListenerC40618b;
            viewOnClickListenerC40618b.m165259b(c40133d.f146262a);
            f116065c.setOnDismissListener(f116072j);
            ((ViewOnClickListenerC40618b) f116065c).m165263f(C40428h.m164323h(C40428h.f147602n));
            View viewInflate = ((Activity) C40428h.f147605q).getLayoutInflater().inflate(C30454R.layout.pincode_input, (ViewGroup) null);
            f116067e = (EditText) viewInflate.findViewById(C30454R.id.et_pin_code);
            ((ViewOnClickListenerC40618b) f116065c).m165267j(viewInflate);
            f116067e.setText("");
            ((ViewOnClickListenerC40618b) f116065c).m165261d(new ViewOnClickListenerC30467a0());
            ((ViewOnClickListenerC40618b) f116065c).m165266i(new ViewOnClickListenerC30468b());
            f116065c.setOnCancelListener(new DialogInterfaceOnCancelListenerC30469c());
            ((ViewOnClickListenerC40618b) f116065c).m165264g(new C30470d());
        }
        DialogC40617a dialogC40617a = f116065c;
        if (dialogC40617a != null && !dialogC40617a.isShowing()) {
            f116065c.show();
        } else {
            m123623k();
        }
    }

    /* renamed from: v */
    public static void m123634v(C40133d c40133d) {
        if (m123613a() != c40133d.f146262a) {
            m123623k();
        }
        if (f116065c == null && C40428h.f147605q != null) {
            ViewOnClickListenerC40624h viewOnClickListenerC40624h = new ViewOnClickListenerC40624h(C40428h.f147605q);
            f116065c = viewOnClickListenerC40624h;
            viewOnClickListenerC40624h.m165259b(c40133d.f146262a);
            f116065c.setOnDismissListener(f116072j);
            ((ViewOnClickListenerC40624h) f116065c).m165296f(String.format(C40428h.f147605q.getText(C30454R.string.nfc_need_permission).toString(), C40428h.m164323h(C40428h.f147602n)));
            ((ViewOnClickListenerC40624h) f116065c).m165295d(new ViewOnClickListenerC30488v());
        }
        DialogC40617a dialogC40617a = f116065c;
        if (dialogC40617a != null && !dialogC40617a.isShowing()) {
            f116065c.show();
        } else {
            m123623k();
        }
    }

    /* renamed from: x */
    public static void m123636x(C40133d c40133d) {
        if (m123613a() != c40133d.f146262a) {
            m123623k();
        }
        if (f116065c == null && C40428h.f147605q != null) {
            ViewOnClickListenerC40624h viewOnClickListenerC40624h = new ViewOnClickListenerC40624h(C40428h.f147605q);
            f116065c = viewOnClickListenerC40624h;
            viewOnClickListenerC40624h.m165259b(c40133d.f146262a);
            f116065c.setOnDismissListener(f116072j);
            ((ViewOnClickListenerC40624h) f116065c).m165298h(C30454R.string.reciever_no_open);
            ((ViewOnClickListenerC40624h) f116065c).m165297g(C30454R.string.confirm);
            f116065c.setCanceledOnTouchOutside(true);
        }
        DialogC40617a dialogC40617a = f116065c;
        if (dialogC40617a != null && !dialogC40617a.isShowing()) {
            f116065c.show();
        } else {
            m123623k();
        }
    }

    /* renamed from: z */
    public static void m123638z(C40133d c40133d) {
        if (m123613a() != c40133d.f146262a) {
            m123623k();
        }
        if (f116065c == null && C40428h.f147605q != null) {
            ViewOnClickListenerC40618b viewOnClickListenerC40618b = new ViewOnClickListenerC40618b(C40428h.f147605q);
            f116065c = viewOnClickListenerC40618b;
            viewOnClickListenerC40618b.m165259b(c40133d.f146262a);
            f116065c.setOnDismissListener(f116072j);
            ((ViewOnClickListenerC40618b) f116065c).m165270m(C30454R.string.app_updating);
            View viewInflate = ((Activity) C40428h.f147605q).getLayoutInflater().inflate(C30454R.layout.progressbar, (ViewGroup) null);
            f116066d = viewInflate.findViewById(C30454R.id.number_progress_bar);
            ((ViewOnClickListenerC40618b) f116065c).m165267j(viewInflate);
            ((ViewOnClickListenerC40618b) f116065c).m165269l(8);
        }
        DialogC40617a dialogC40617a = f116065c;
        if (dialogC40617a != null && !dialogC40617a.isShowing()) {
            f116065c.show();
        } else {
            m123623k();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.base.DialogManager$j */
    public static class DialogInterfaceOnCancelListenerC30476j implements DialogInterface.OnCancelListener {
        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
        }
    }
}
