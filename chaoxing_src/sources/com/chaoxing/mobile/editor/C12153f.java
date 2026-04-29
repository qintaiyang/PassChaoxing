package com.chaoxing.mobile.editor;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.location.BDLocation;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.utils.DistanceUtil;
import com.chaoxing.core.C6759c;
import com.chaoxing.libhtmleditor.manager.C7690g;
import com.chaoxing.libhtmleditor.manager.InterfaceC7689f;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.sign.util.LocationUtils;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26099e;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33967m;
import java.io.File;
import java.util.Objects;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.editor.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12153f implements InterfaceC7689f {

    /* renamed from: e */
    public static C12153f f41847e = new C12153f();

    /* renamed from: a */
    public LatLng f41848a = new LatLng(30.503178d, 114.405636d);

    /* renamed from: b */
    public double f41849b = 80.0d;

    /* renamed from: c */
    public String[] f41850c = {"22184457", "21025259", "53260486"};

    /* renamed from: d */
    public DialogC8106g f41851d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.f$a */
    public class a implements LocationUtils.InterfaceC22023a {

        /* renamed from: a */
        public final /* synthetic */ Context f41852a;

        @Override // com.chaoxing.mobile.sign.util.LocationUtils.InterfaceC22023a
        /* renamed from: c */
        public boolean mo37168c() {
            return true;
        }

        public a(final Context val$context) {
            this.f41852a = val$context;
        }

        @Override // com.chaoxing.mobile.sign.util.LocationUtils.InterfaceC22023a
        /* renamed from: b */
        public void mo37167b(BDLocation location) {
            if (!C26119y.m106919e0(this.f41852a) && DistanceUtil.getDistance(new LatLng(location.getLatitude(), location.getLongitude()), C12153f.this.f41848a) < C12153f.this.f41849b) {
                C12153f.this.m46855n(this.f41852a);
            }
        }

        @Override // com.chaoxing.mobile.sign.util.LocationUtils.InterfaceC22023a
        /* renamed from: a */
        public void mo37166a(BDLocation location) {
        }
    }

    /* renamed from: k */
    public static C12153f m46850k() {
        return f41847e;
    }

    /* renamed from: i */
    public final void m46851i(Context context) {
        C26099e.m106604b(new File(C39258a.m159707i(context, C7690g.f24999o, new String[0]).getDirectory(), "test"));
    }

    /* renamed from: n */
    public final void m46855n(final Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        Button button = new Button(context);
        button.setText("开启本地脚本");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        linearLayout.addView(button, layoutParams);
        Button button2 = new Button(context);
        button2.setText("关闭本地脚本");
        linearLayout.addView(button2, layoutParams);
        Button button3 = new Button(context);
        button3.setText("清理本地脚本");
        linearLayout.addView(button3, layoutParams);
        DialogC8106g dialogC8106g = new DialogC8106g(context);
        this.f41851d = dialogC8106g;
        dialogC8106g.m31029j(linearLayout);
        this.f41851d.m31021F(C8207R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.editor.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                dialogInterface.dismiss();
            }
        });
        this.f41851d.show();
        button.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.editor.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C12153f.m46844c(this.f41843a, view);
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.editor.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C12153f.m46845d(this.f41844a, view);
            }
        });
        button3.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.editor.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C12153f.m46846e(this.f41845a, context, view);
            }
        });
    }

    public C12153f() {
        if (m46853l()) {
            C7690g.m29186T(C6759c.m24570a()).m29245m0(this);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m46844c(C12153f c12153f, View view) {
        c12153f.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        c12153f.m46856o();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: d */
    public static /* synthetic */ void m46845d(C12153f c12153f, View view) {
        c12153f.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        c12153f.m46852j();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: e */
    public static /* synthetic */ void m46846e(C12153f c12153f, Context context, View view) {
        c12153f.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        c12153f.m46851i(context);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.libhtmleditor.manager.InterfaceC7689f
    /* renamed from: a */
    public boolean mo29180a() {
        if (C33967m.m137203j(C6759c.m24570a(), "editor_test_mode", 0) != 1) {
            return false;
        }
        return true;
    }

    /* renamed from: j */
    public final void m46852j() {
        C33967m.m137215v(C6759c.m24570a(), "editor_test_mode", 0);
        this.f41851d.dismiss();
    }

    /* renamed from: l */
    public final boolean m46853l() {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        int i11 = 0;
        while (true) {
            String[] strArr = this.f41850c;
            if (i11 >= strArr.length) {
                return false;
            }
            if (Objects.equals(puid, strArr[i11])) {
                return true;
            }
            i11++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public void m46854m(Context context) {
        if (m46853l()) {
            LocationUtils.m87849g(context.getApplicationContext()).m87855k((LifecycleOwner) context, new a(context));
            LocationUtils.m87849g(context.getApplicationContext()).m87856l();
        }
    }

    /* renamed from: o */
    public final void m46856o() {
        C33967m.m137215v(C6759c.m24570a(), "editor_test_mode", 1);
        this.f41851d.dismiss();
    }
}
