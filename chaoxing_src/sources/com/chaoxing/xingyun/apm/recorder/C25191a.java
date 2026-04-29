package com.chaoxing.xingyun.apm.recorder;

import ae.C0133a;
import android.annotation.SuppressLint;
import android.content.Context;
import com.chaoxing.xingyun.apm.bean.NetData;
import com.chaoxing.xingyun.apm.storage.NetDataBase;
import com.chaoxing.xingyun.apm.storage.model.NetModel;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import lu.C37563a;
import p695ju.C35204b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.xingyun.apm.recorder.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25191a {

    /* renamed from: a */
    @SuppressLint({"SimpleDateFormat"})
    public static final SimpleDateFormat f95645a = new SimpleDateFormat("yyyyMMdd");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.xingyun.apm.recorder.a$a */
    public class a extends C37563a.b {
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ NetData val$netData;

        public a(final NetData val$netData, final Context val$appContext) {
            this.val$netData = val$netData;
            this.val$appContext = val$appContext;
        }

        @Override // lu.C37563a.b
        public void safeRun() {
            String strM642g = C0133a.m642g(this.val$netData);
            NetModel netModel = new NetModel(C25191a.m102882g());
            netModel.setData(strM642g);
            netModel.setState(0);
            netModel.setCreateTime(System.currentTimeMillis());
            NetDataBase.m102886h(this.val$appContext).mo102887i().mo165043c(netModel);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.xingyun.apm.recorder.a$b */
    public class b extends C37563a.b {
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ List val$netRecordIds;

        public b(final Context val$appContext, final List val$netRecordIds) {
            this.val$appContext = val$appContext;
            this.val$netRecordIds = val$netRecordIds;
        }

        @Override // lu.C37563a.b
        public void safeRun() {
            C25191a.m102881f(this.val$appContext, this.val$netRecordIds);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.xingyun.apm.recorder.a$c */
    public class c extends C37563a.b {
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ List val$netRecordIds;
        final /* synthetic */ int val$state;

        public c(final Context val$appContext, final List val$netRecordIds, final int val$state) {
            this.val$appContext = val$appContext;
            this.val$netRecordIds = val$netRecordIds;
            this.val$state = val$state;
        }

        @Override // lu.C37563a.b
        public void safeRun() {
            C25191a.m102884i(this.val$appContext, this.val$netRecordIds, this.val$state);
        }
    }

    /* renamed from: b */
    public static void m102877b(NetData netData) {
        C37563a.m154464b().m154465a(new a(netData, C35204b.m140027d()));
    }

    /* renamed from: c */
    public static void m102878c(Context appContext, List<String> netRecordIds) {
        C37563a.m154464b().m154465a(new b(appContext, netRecordIds));
    }

    /* renamed from: d */
    public static void m102879d(Context appContext, List<String> netRecordIds, int state) {
        C37563a.m154464b().m154465a(new c(appContext, netRecordIds, state));
    }

    /* renamed from: e */
    public static void m102880e(Context appContext) {
        try {
            NetDataBase.m102886h(appContext).mo102887i().mo165045e(System.currentTimeMillis() - 86400000);
            NetDataBase.m102886h(appContext).mo102887i().mo165042b();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: f */
    public static void m102881f(Context appContext, List<String> netRecordIds) {
        NetDataBase.m102886h(appContext).mo102887i().mo165044d((String[]) netRecordIds.toArray(new String[0]));
    }

    /* renamed from: g */
    public static String m102882g() {
        return f95645a.format(new Date()) + "_" + UUID.randomUUID().toString().replaceAll(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
    }

    /* renamed from: h */
    public static List<NetModel> m102883h(Context appContext, int count) {
        return NetDataBase.m102886h(appContext).mo102887i().mo165046f(count);
    }

    /* renamed from: i */
    public static void m102884i(Context appContext, List<String> netRecordIds, int state) {
        NetDataBase.m102886h(appContext).mo102887i().mo165041a(state, (String[]) netRecordIds.toArray(new String[0]));
    }
}
