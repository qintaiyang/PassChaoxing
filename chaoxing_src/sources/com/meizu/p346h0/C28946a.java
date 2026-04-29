package com.meizu.p346h0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import com.meizu.p350j0.AbstractC28957a;
import com.meizu.p350j0.EnumC28958b;
import com.meizu.p350j0.InterfaceC28962f;
import com.meizu.p352k0.C28966a;
import com.meizu.p358n0.AbstractC28990a;
import com.meizu.p358n0.C28992c;
import com.meizu.p360o0.C28999a;
import com.meizu.p362p0.C29005c;
import com.meizu.p362p0.C29007e;
import com.meizu.p362p0.EnumC29004b;
import com.meizu.p367t.InterfaceC29019a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.h0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28946a {

    /* renamed from: a */
    private static AbstractC28990a f108909a;

    /* renamed from: b */
    private static BroadcastReceiver f108910b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.h0.a$a */
    public class a extends BroadcastReceiver {

        /* renamed from: a */
        final /* synthetic */ AbstractC28990a f108911a;

        public a(AbstractC28990a abstractC28990a) {
            this.f108911a = abstractC28990a;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (C29007e.m116099d(context)) {
                C29005c.m116085b("QuickTracker", "restart track event: %s", "online true");
                this.f108911a.m116035b();
            }
        }
    }

    /* renamed from: a */
    public static AbstractC28990a m115753a(Context context, InterfaceC29019a interfaceC29019a, InterfaceC28962f interfaceC28962f) {
        if (f108909a == null) {
            synchronized (C28946a.class) {
                try {
                    if (f108909a == null) {
                        AbstractC28990a abstractC28990aM115755a = m115755a(m115759b(context, interfaceC29019a, interfaceC28962f), (C28992c) null, context);
                        f108909a = abstractC28990aM115755a;
                        m115758a(context, abstractC28990aM115755a);
                    }
                } finally {
                }
            }
        }
        return f108909a;
    }

    /* renamed from: a */
    public static AbstractC28990a m115754a(Context context, boolean z11) {
        if (f108909a == null) {
            synchronized (C28946a.class) {
                try {
                    if (f108909a == null) {
                        f108909a = m115755a(m115759b(context, null, null), (C28992c) null, context);
                    }
                } finally {
                }
            }
        }
        DebugLogger.m115485i("PushAndroidTracker", "can upload subject " + z11);
        if (z11) {
            f108909a.m116034a(m115756a(context));
        }
        return f108909a;
    }

    /* renamed from: b */
    private static AbstractC28957a m115759b(Context context, InterfaceC29019a interfaceC29019a, InterfaceC28962f interfaceC28962f) {
        AbstractC28957a.a aVarM115835c = new AbstractC28957a.a(m115757a(), context, C28966a.class).m115832a(interfaceC28962f).m115833a(interfaceC29019a).m115835c(1);
        EnumC28958b enumC28958b = EnumC28958b.DefaultGroup;
        return new C28966a(aVarM115835c.m115831a(enumC28958b).m115834b(enumC28958b.m115836a()).m115830a(2));
    }

    /* renamed from: a */
    private static AbstractC28990a m115755a(AbstractC28957a abstractC28957a, C28992c c28992c, Context context) {
        return new C28999a(new AbstractC28990a.a(abstractC28957a, "PushAndroidTracker", context.getPackageCodePath(), context, C28999a.class).m116038a(EnumC29004b.VERBOSE).m116039a(Boolean.FALSE).m116037a(c28992c).m116036a(4));
    }

    /* renamed from: a */
    private static C28992c m115756a(Context context) {
        return new C28992c.b().m116058a(context).m116059a();
    }

    /* renamed from: a */
    private static String m115757a() {
        String str = MzSystemUtils.isOverseas() ? PushConstants.URL_ABROAD_STATICS_DOMAIN : PushConstants.URL_STATICS_DOMAIN;
        DebugLogger.m115483e("QuickTracker", "current statics domain is " + str);
        return str;
    }

    /* renamed from: a */
    private static void m115758a(Context context, AbstractC28990a abstractC28990a) {
        if (f108910b != null) {
            return;
        }
        f108910b = new a(abstractC28990a);
        context.registerReceiver(f108910b, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }
}
