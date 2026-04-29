package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.util.HttpConstant;
import ax.C2815a;
import bf.C2960m;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.chat.bean.DomainCheck;
import com.chaoxing.mobile.chat.bean.LimiteDataList;
import com.chaoxing.mobile.chat.bean.LimiteLinkData;
import com.chaoxing.mobile.chat.bean.LimiteSendTypeData;
import com.chaoxing.mobile.chat.bean.LimiteSendTypeDataList;
import com.chaoxing.mobile.chat.bean.MessageLimiteEntity;
import com.chaoxing.mobile.chat.bean.QRcodeToChatLimiteEntity;
import com.chaoxing.mobile.chat.bean.SenType;
import com.chaoxing.mobile.chat.bean.UnitLimit;
import com.chaoxing.mobile.chat.dao.LimiteSendTypeDatabase;
import com.chaoxing.mobile.chat.dao.MessageLimiteDatabase;
import com.chaoxing.mobile.chat.dao.QRcodeToChatLimiteDatabase;
import com.chaoxing.mobile.course.bean.TData;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.webkit.WebLink;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import ie.C33967m;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p1063wv.C41243d;
import p624he.C33627c;
import p899qv.C39327a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import sd.C40045b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.m3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8750m3 {

    /* renamed from: c */
    public static String f28996c = "m3";

    /* renamed from: d */
    public static C8750m3 f28997d = null;

    /* renamed from: e */
    public static String f28998e = "sensitive_data";

    /* renamed from: f */
    public static String f28999f = "sensitive_data_New_lastValue";

    /* renamed from: g */
    public static String f29000g = "https://specie.chaoxing.com/apis/sensitive/getSensitivesWithPoff?fid=%s&pageSize=%d&lastValue=%s";

    /* renamed from: a */
    public Context f29001a;

    /* renamed from: b */
    public LimiteDataList f29002b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.m3$a */
    public class a implements InterfaceC40498c<List<String>> {

        /* renamed from: a */
        public final /* synthetic */ int f29003a;

        public a(final int val$msgPersonTime) {
            this.f29003a = val$msgPersonTime;
        }

        /* renamed from: a */
        public List<String> m33598a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<String> listMo4237h = MessageLimiteDatabase.m32512h(C8750m3.this.f29001a).mo32513i().mo4237h(System.currentTimeMillis(), AccountManager.m97946E().m97969F().getUid(), this.f29003a * 60000);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listMo4237h;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<String> listM33598a = m33598a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM33598a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.m3$b */
    public class b implements InterfaceC40499d<List<MessageLimiteEntity>> {

        /* renamed from: a */
        public final /* synthetic */ int f29005a;

        /* renamed from: b */
        public final /* synthetic */ n f29006b;

        /* renamed from: c */
        public final /* synthetic */ String f29007c;

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<MessageLimiteEntity> messageLimiteEntities) {
            boolean z11 = false;
            if (messageLimiteEntities != null && messageLimiteEntities.size() >= this.f29005a) {
                z11 = true;
            }
            n nVar = this.f29006b;
            if (nVar != null) {
                nVar.mo32715c(z11, this.f29005a - messageLimiteEntities.size(), this.f29007c);
            }
            if (z11) {
                C8750m3.this.m33593u();
            }
        }

        public b(final int val$msgNum, final n val$onCheckLimiteListener, final String val$msgNumMsg) {
            this.f29005a = val$msgNum;
            this.f29006b = val$onCheckLimiteListener;
            this.f29007c = val$msgNumMsg;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.m3$c */
    public class c implements InterfaceC40498c<List<MessageLimiteEntity>> {

        /* renamed from: a */
        public final /* synthetic */ int f29009a;

        public c(final int val$msgNumTime) {
            this.f29009a = val$msgNumTime;
        }

        /* renamed from: a */
        public List<MessageLimiteEntity> m33600a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<MessageLimiteEntity> listMo4233d = MessageLimiteDatabase.m32512h(C8750m3.this.f29001a).mo32513i().mo4233d(AccountManager.m97946E().m97969F().getUid(), System.currentTimeMillis(), this.f29009a * 60000);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listMo4233d;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<MessageLimiteEntity> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<MessageLimiteEntity> listM33600a = m33600a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM33600a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.m3$d */
    public class d implements p {

        /* renamed from: a */
        public final /* synthetic */ o f29011a;

        public d(final o val$onCheckUrlTypeListener) {
            this.f29011a = val$onCheckUrlTypeListener;
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.p
        /* renamed from: a */
        public void mo33601a(int result) {
            C6335d.m22917b().m22960c("---checkUrlType----domainCheck----result=" + result);
            if (result == 0) {
                o oVar = this.f29011a;
                if (oVar != null) {
                    oVar.onCheckResultType(0, true);
                    return;
                }
                return;
            }
            if (result == 1) {
                o oVar2 = this.f29011a;
                if (oVar2 != null) {
                    oVar2.onCheckResultType(1, true);
                    return;
                }
                return;
            }
            o oVar3 = this.f29011a;
            if (oVar3 != null) {
                oVar3.onCheckResultType(2, true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.m3$e */
    public class e implements InterfaceC40499d<TData<LimiteDataList>> {
        public e() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<LimiteDataList> data) {
            if (data == null || data.getResult() != 1) {
                return;
            }
            C8750m3.this.f29002b = data.getData();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.m3$f */
    public class f implements InterfaceC40498c<TData<LimiteDataList>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.m3$f$a */
        public class a extends C2815a<TData<LimiteDataList>> {
            public a() {
            }
        }

        public f() {
        }

        /* renamed from: a */
        public TData<LimiteDataList> m33603a() {
            TData<LimiteDataList> tData;
            LimiteSendTypeDataList limiteSendTypeDataList;
            LimiteDataList limiteDataList;
            NBSRunnableInstrumentation.preRunMethod(this);
            String fid = AccountManager.m97946E().m97969F().getFid();
            C6335d.m22919d().mo22909i("limiteDataList", "fid===" + fid);
            C33967m.m137192F(C8750m3.this.f29001a, C8750m3.f28998e, C8750m3.f28998e + "_" + fid);
            try {
                String strM137208o = C33967m.m137208o(C8750m3.this.f29001a, C8750m3.f28998e, C8750m3.f28999f + "_" + fid, "");
                int lastPage = 0;
                while (lastPage != 1) {
                    String str = String.format(C8750m3.f29000g, fid, 1000, strM137208o);
                    C6335d.m22919d().mo22909i("limiteDataList", "url===" + str);
                    String strM135962j = C33627c.m135962j(str, new C40045b().mo132436a());
                    C6335d.m22919d().mo22909i("limiteDataList", "result===" + strM135962j);
                    TData tData2 = (TData) C41243d.m166798a().m107936s(strM135962j, new a().m2969g());
                    if (tData2 == null || tData2.getResult() != 1 || (limiteDataList = (LimiteDataList) tData2.getData()) == null) {
                        lastPage = 1;
                    } else {
                        List<LimiteLinkData> list = limiteDataList.getList();
                        C8750m3.this.m33582H(limiteDataList, fid);
                        if (list != null && !list.isEmpty()) {
                            StringBuilder sb2 = new StringBuilder();
                            for (LimiteLinkData limiteLinkData : list) {
                                if (limiteLinkData.getDeleted() != 1) {
                                    C8750m3.this.m33584J(fid, limiteLinkData);
                                } else {
                                    sb2.append("'");
                                    sb2.append(limiteLinkData.getId());
                                    sb2.append("'");
                                    sb2.append(",");
                                }
                            }
                            if (sb2.length() > 0) {
                                C8750m3.this.m33591s(fid, sb2.toString());
                            }
                        }
                        if (limiteDataList.getLastValue() != 0) {
                            strM137208o = limiteDataList.getLastValue() + "";
                            C33967m.m137187A(C8750m3.this.f29001a, C8750m3.f28998e, C8750m3.f28999f + "_" + fid, strM137208o);
                        }
                        lastPage = limiteDataList.getLastPage();
                        C6335d.m22919d().mo22909i("limiteDataList", "lastPage===" + lastPage + "-----lastValue===" + strM137208o);
                    }
                }
            } catch (Exception e11) {
                C6335d.m22919d().mo22909i(C8750m3.f28996c, e11.toString());
                e11.printStackTrace();
            }
            LimiteSendTypeData limiteSendTypeDataMo4227b = LimiteSendTypeDatabase.m32504h(C8750m3.this.f29001a).mo32505i().mo4227b(fid);
            if (limiteSendTypeDataMo4227b == null || TextUtils.isEmpty(limiteSendTypeDataMo4227b.getJson()) || (limiteSendTypeDataList = (LimiteSendTypeDataList) C41243d.m166798a().m107935r(limiteSendTypeDataMo4227b.getJson(), LimiteSendTypeDataList.class)) == null) {
                tData = null;
            } else {
                tData = new TData<>();
                if (tData.getData() == null) {
                    tData.setData(new LimiteDataList());
                }
                tData.setResult(1);
                tData.getData().setWarningUrl(limiteSendTypeDataList.getWarningUrl());
                tData.getData().setUnitLimit(limiteSendTypeDataList.getUnitLimit());
                tData.getData().setSenTypeList(limiteSendTypeDataList.getSenTypeList());
            }
            List<LimiteLinkData> listM33583I = C8750m3.this.m33583I(fid);
            if (listM33583I != null && !listM33583I.isEmpty()) {
                if (tData == null) {
                    tData = new TData<>();
                }
                if (tData.getData() == null) {
                    tData.setData(new LimiteDataList());
                }
                List<LimiteLinkData> listM33596x = C8750m3.this.m33596x(listM33583I);
                List<LimiteLinkData> listM33595w = C8750m3.this.m33595w(listM33583I);
                tData.getData().setFid_list(listM33596x);
                tData.getData().setCommon_list(listM33595w);
                tData.setResult(1);
                tData.getData().setList(listM33583I);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tData;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<LimiteDataList> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<LimiteDataList> tDataM33603a = m33603a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM33603a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.m3$g */
    public class g implements InterfaceC40499d<TData<DomainCheck>> {

        /* renamed from: a */
        public final /* synthetic */ p f29016a;

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<DomainCheck> data) {
            if (data == null) {
                p pVar = this.f29016a;
                if (pVar != null) {
                    pVar.mo33601a(-1);
                    return;
                }
                return;
            }
            if (data.getResult() != 1) {
                p pVar2 = this.f29016a;
                if (pVar2 != null) {
                    pVar2.mo33601a(-1);
                    return;
                }
                return;
            }
            DomainCheck data2 = data.getData();
            if (this.f29016a != null) {
                this.f29016a.mo33601a(data2.getCheckResult());
            }
        }

        public g(final p val$pOnDomainCheckListener) {
            this.f29016a = val$pOnDomainCheckListener;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            p pVar = this.f29016a;
            if (pVar != null) {
                pVar.mo33601a(-1);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.m3$h */
    public class h implements InterfaceC40498c<TData<DomainCheck>> {

        /* renamed from: a */
        public final /* synthetic */ String f29018a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.m3$h$a */
        public class a extends C2815a<TData<DomainCheck>> {
            public a() {
            }
        }

        public h(final String val$domain) {
            this.f29018a = val$domain;
        }

        /* renamed from: a */
        public TData<DomainCheck> m33605a() {
            TData<DomainCheck> tData;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                tData = (TData) C41243d.m166798a().m107936s(C33627c.m135962j(String.format("https://specie.chaoxing.com/apis/sensitive/domainCheck?puid=%s&domain=%s", AccountManager.m97946E().m97969F().getPuid(), this.f29018a), new C40045b().mo132436a()), new a().m2969g());
            } catch (Exception e11) {
                e11.printStackTrace();
                tData = null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tData;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<DomainCheck> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<DomainCheck> tDataM33605a = m33605a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM33605a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.m3$i */
    public class i implements InterfaceC40498c<Void> {
        public i() {
        }

        /* renamed from: a */
        public Void m33606a() {
            long jMax;
            NBSRunnableInstrumentation.preRunMethod(this);
            UnitLimit unitLimitM33579E = C8750m3.this.m33579E();
            if (unitLimitM33579E != null) {
                jMax = Math.max(unitLimitM33579E.getMsgNumTime(), unitLimitM33579E.getMsgPersonTime());
            } else {
                jMax = 0;
            }
            MessageLimiteDatabase.m32512h(C8750m3.this.f29001a).mo32513i().mo4231b(System.currentTimeMillis(), AccountManager.m97946E().m97969F().getUid(), 60000 * jMax);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM33606a = m33606a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM33606a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.m3$j */
    public class j implements InterfaceC40498c<Void> {
        public j() {
        }

        /* renamed from: a */
        public Void m33607a() {
            long msgQRTime;
            NBSRunnableInstrumentation.preRunMethod(this);
            UnitLimit unitLimitM33579E = C8750m3.this.m33579E();
            if (unitLimitM33579E != null) {
                msgQRTime = unitLimitM33579E.getMsgQRTime();
            } else {
                msgQRTime = 0;
            }
            QRcodeToChatLimiteDatabase.m32520h(C8750m3.this.f29001a).mo32521i().mo4242b(System.currentTimeMillis(), AccountManager.m97946E().m97969F().getUid(), 60000 * msgQRTime);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM33607a = m33607a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM33607a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.m3$k */
    public class k implements InterfaceC40499d<List<String>> {

        /* renamed from: a */
        public final /* synthetic */ int f29023a;

        /* renamed from: b */
        public final /* synthetic */ n f29024b;

        /* renamed from: c */
        public final /* synthetic */ String f29025c;

        /* renamed from: d */
        public final /* synthetic */ String f29026d;

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<String> list) {
            boolean z11 = false;
            if (list != null && list.size() >= this.f29023a) {
                z11 = true;
            }
            n nVar = this.f29024b;
            if (nVar != null) {
                nVar.mo32714b(z11, this.f29025c);
            }
            if (z11) {
                C8750m3.this.m33592t();
                return;
            }
            QRcodeToChatLimiteEntity qRcodeToChatLimiteEntity = new QRcodeToChatLimiteEntity();
            qRcodeToChatLimiteEntity.setUid(AccountManager.m97946E().m97969F().getUid());
            qRcodeToChatLimiteEntity.setToUid(this.f29026d);
            qRcodeToChatLimiteEntity.setSendTime(System.currentTimeMillis());
            QRcodeToChatLimiteDatabase.m32520h(C8750m3.this.f29001a).mo32521i().mo4241a(qRcodeToChatLimiteEntity);
        }

        public k(final int val$msgQR, final n val$onCheckLimiteListener, final String val$msgQRMsg, final String val$toUid) {
            this.f29023a = val$msgQR;
            this.f29024b = val$onCheckLimiteListener;
            this.f29025c = val$msgQRMsg;
            this.f29026d = val$toUid;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.m3$l */
    public class l implements InterfaceC40498c<List<String>> {

        /* renamed from: a */
        public final /* synthetic */ int f29028a;

        public l(final int val$msgQRTime) {
            this.f29028a = val$msgQRTime;
        }

        /* renamed from: a */
        public List<String> m33609a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<String> listMo4248h = QRcodeToChatLimiteDatabase.m32520h(C8750m3.this.f29001a).mo32521i().mo4248h(System.currentTimeMillis(), AccountManager.m97946E().m97969F().getUid(), this.f29028a * 60000);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listMo4248h;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<String> listM33609a = m33609a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM33609a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.m3$m */
    public class m implements InterfaceC40499d<List<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f29030a;

        /* renamed from: b */
        public final /* synthetic */ int f29031b;

        /* renamed from: c */
        public final /* synthetic */ n f29032c;

        /* renamed from: d */
        public final /* synthetic */ String f29033d;

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<String> list) {
            boolean z11 = false;
            if (list != null && !list.contains(this.f29030a) && list.size() >= this.f29031b) {
                z11 = true;
            }
            n nVar = this.f29032c;
            if (nVar != null) {
                nVar.mo32713a(z11, this.f29033d);
            }
            if (z11) {
                C8750m3.this.m33593u();
            } else {
                C8750m3.this.m33585m(this.f29032c);
            }
        }

        public m(final String val$conversation, final int val$msgPerson, final n val$onCheckLimiteListener, final String val$msgPersonMsg) {
            this.f29030a = val$conversation;
            this.f29031b = val$msgPerson;
            this.f29032c = val$onCheckLimiteListener;
            this.f29033d = val$msgPersonMsg;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.m3$n */
    public interface n {
        /* renamed from: a */
        void mo32713a(boolean isLimite, String msg);

        /* renamed from: b */
        void mo32714b(boolean isLimite, String msg);

        /* renamed from: c */
        void mo32715c(boolean isLimite, int canSendCount, String msg);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.m3$o */
    public interface o {
        void onCheckResultType(int type, boolean isServerCheck);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.m3$p */
    public interface p {
        /* renamed from: a */
        void mo33601a(int result);
    }

    /* renamed from: r */
    public void m33590r() {
        this.f29002b = null;
    }

    /* renamed from: y */
    public static synchronized C8750m3 m33574y(Context context) {
        try {
            if (f28997d == null) {
                f28997d = new C8750m3(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f28997d;
    }

    /* renamed from: A */
    public int m33575A(String url) {
        if (!Objects.equals(url, WebLink.URL_ABOUT_BLANK)) {
            LimiteDataList limiteDataList = this.f29002b;
            if (limiteDataList == null) {
                return 2;
            }
            if (limiteDataList.getCommon_list() == null && this.f29002b.getFid_list() == null) {
                return 2;
            }
            if (!TextUtils.isEmpty(url)) {
                try {
                    String host = new URL(url).getHost();
                    if (!C33960f.m137127c(host)) {
                        String lowerCase = host.trim().toLowerCase();
                        LimiteDataList limiteDataList2 = this.f29002b;
                        if (limiteDataList2 != null) {
                            int iM33580F = m33580F(lowerCase, limiteDataList2.getFid_list());
                            return iM33580F != -1 ? iM33580F : m33580F(lowerCase, this.f29002b.getCommon_list());
                        }
                    }
                } catch (MalformedURLException unused) {
                    return m33576B(url, -1);
                }
            }
        }
        return -1;
    }

    /* renamed from: B */
    public final int m33576B(String url, int type) {
        if (url.contains(HttpConstant.SCHEME_SPLIT)) {
            String[] strArrSplit = url.split(HttpConstant.SCHEME_SPLIT);
            if (!C33960f.m137127c(strArrSplit[0])) {
                String lowerCase = (strArrSplit[0] + HttpConstant.SCHEME_SPLIT).trim().toLowerCase();
                LimiteDataList limiteDataList = this.f29002b;
                if (limiteDataList != null) {
                    int iM33580F = m33580F(lowerCase, limiteDataList.getFid_list());
                    return iM33580F != -1 ? iM33580F : m33580F(lowerCase, this.f29002b.getCommon_list());
                }
            }
        }
        return type;
    }

    /* renamed from: C */
    public SenType m33577C(String uuid) {
        LimiteDataList limiteDataList;
        LimiteDataList limiteDataList2 = this.f29002b;
        if (limiteDataList2 != null && limiteDataList2.getSenTypeList() != null && (limiteDataList = this.f29002b) != null) {
            List<SenType> senTypeList = limiteDataList.getSenTypeList();
            for (int i11 = 0; i11 < senTypeList.size(); i11++) {
                SenType senType = senTypeList.get(i11);
                if (TextUtils.equals(senType.getUuid(), uuid)) {
                    return senType;
                }
            }
        }
        return null;
    }

    /* renamed from: E */
    public UnitLimit m33579E() {
        LimiteDataList limiteDataList = this.f29002b;
        if (limiteDataList != null) {
            return limiteDataList.getUnitLimit();
        }
        return null;
    }

    /* renamed from: H */
    public final void m33582H(LimiteDataList limiteDataList, String fid) {
        if (limiteDataList == null) {
            return;
        }
        LimiteSendTypeDataList limiteSendTypeDataList = new LimiteSendTypeDataList();
        limiteSendTypeDataList.setUnitLimit(limiteDataList.getUnitLimit());
        limiteSendTypeDataList.setSenTypeList(limiteDataList.getSenTypeList());
        limiteSendTypeDataList.setWarningUrl(limiteDataList.getWarningUrl());
        LimiteSendTypeData limiteSendTypeData = new LimiteSendTypeData();
        limiteSendTypeData.setJson(C41243d.m166798a().m107913D(limiteSendTypeDataList));
        limiteSendTypeData.setFid(fid);
        LimiteSendTypeDatabase.m32504h(this.f29001a).mo32505i().mo4226a(limiteSendTypeData);
    }

    /* renamed from: I */
    public final List<LimiteLinkData> m33583I(String fid) {
        return C2960m.m4334m(this.f29001a, fid).m4338k();
    }

    /* renamed from: J */
    public final boolean m33584J(String fid, LimiteLinkData limiteLinkData) {
        return C2960m.m4334m(this.f29001a, fid).m4341p(limiteLinkData);
    }

    /* renamed from: p */
    public boolean m33588p(String fid) {
        LimiteDataList limiteDataList;
        LimiteDataList limiteDataList2 = this.f29002b;
        if (limiteDataList2 != null && limiteDataList2.getList() != null && (limiteDataList = this.f29002b) != null) {
            List<LimiteLinkData> list = limiteDataList.getList();
            for (int i11 = 0; i11 < list.size(); i11++) {
                LimiteLinkData limiteLinkData = list.get(i11);
                if (limiteLinkData.getType() == 4 && TextUtils.equals(limiteLinkData.getValue(), fid)) {
                    C6335d.m22919d().m23008u().mo22909i(f28996c, "checkUnverified t...");
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: w */
    public final List<LimiteLinkData> m33595w(List<LimiteLinkData> linkDataList) {
        if (linkDataList == null || linkDataList.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < linkDataList.size()) {
            LimiteLinkData limiteLinkData = linkDataList.get(i11);
            if ((limiteLinkData.getType() == 1 || limiteLinkData.getType() == 2 || limiteLinkData.getType() == 5) && (TextUtils.isEmpty(limiteLinkData.getFid()) || TextUtils.equals(limiteLinkData.getFid(), "0"))) {
                arrayList.add(limiteLinkData);
                linkDataList.remove(i11);
                i11--;
            }
            i11++;
        }
        return arrayList;
    }

    /* renamed from: x */
    public final List<LimiteLinkData> m33596x(List<LimiteLinkData> linkDataList) {
        if (linkDataList == null || linkDataList.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < linkDataList.size()) {
            LimiteLinkData limiteLinkData = linkDataList.get(i11);
            if ((limiteLinkData.getType() == 1 || limiteLinkData.getType() == 2 || limiteLinkData.getType() == 5) && TextUtils.equals(limiteLinkData.getFid(), AccountManager.m97946E().m97969F().getFid())) {
                arrayList.add(limiteLinkData);
                linkDataList.remove(i11);
                i11--;
            }
            i11++;
        }
        return arrayList;
    }

    /* renamed from: z */
    public LimiteDataList m33597z() {
        return this.f29002b;
    }

    public C8750m3(Context context) {
        this.f29001a = context;
    }

    /* renamed from: D */
    public SenType m33578D(String message) {
        LimiteDataList limiteDataList;
        LimiteDataList limiteDataList2;
        if (!TextUtils.isEmpty(message) && (limiteDataList = this.f29002b) != null && limiteDataList.getList() != null && (limiteDataList2 = this.f29002b) != null) {
            List<LimiteLinkData> list = limiteDataList2.getList();
            for (int i11 = 0; i11 < list.size(); i11++) {
                LimiteLinkData limiteLinkData = list.get(i11);
                if (limiteLinkData.getType() == 3 && !TextUtils.isEmpty(limiteLinkData.getValue()) && message.contains(limiteLinkData.getValue())) {
                    return m33577C(limiteLinkData.getSenTypeUuid());
                }
            }
        }
        return null;
    }

    /* renamed from: F */
    public int m33580F(String host, List<LimiteLinkData> listList) {
        int iIndexOf;
        if (!C33960f.m137127c(host) && listList != null && !listList.isEmpty()) {
            for (int i11 = 0; i11 < listList.size(); i11++) {
                LimiteLinkData limiteLinkData = listList.get(i11);
                String value = limiteLinkData.getValue();
                if (!TextUtils.isEmpty(value) && (iIndexOf = host.indexOf(value)) >= 0 && (iIndexOf == 0 || host.charAt(iIndexOf - 1) == '.')) {
                    return limiteLinkData.getType();
                }
            }
            return -1;
        }
        return -1;
    }

    /* renamed from: G */
    public void m33581G() {
        if (!AccountManager.m97946E().m98013d0()) {
            return;
        }
        this.f29002b = null;
        C40496a.m164886b().mo31222a(new f()).mo31205b(new e());
    }

    /* renamed from: m */
    public void m33585m(n onCheckLimiteListener) {
        UnitLimit unitLimitM33579E = m33579E();
        if (unitLimitM33579E == null) {
            if (onCheckLimiteListener != null) {
                onCheckLimiteListener.mo32715c(false, Integer.MAX_VALUE, "");
                return;
            }
            return;
        }
        int msgNum = unitLimitM33579E.getMsgNum();
        if (msgNum <= 0) {
            if (onCheckLimiteListener != null) {
                onCheckLimiteListener.mo32715c(false, Integer.MAX_VALUE, "");
            }
        } else {
            C40496a.m164886b().mo31222a(new c(unitLimitM33579E.getMsgNumTime())).mo31205b(new b(msgNum, onCheckLimiteListener, unitLimitM33579E.getMsgNumMsg()));
        }
    }

    /* renamed from: n */
    public void m33586n(String conversation, n onCheckLimiteListener) {
        UnitLimit unitLimitM33579E = m33579E();
        if (unitLimitM33579E == null) {
            if (onCheckLimiteListener != null) {
                onCheckLimiteListener.mo32713a(false, "");
            }
            m33585m(onCheckLimiteListener);
            return;
        }
        int msgPerson = unitLimitM33579E.getMsgPerson();
        if (msgPerson <= 0) {
            if (onCheckLimiteListener != null) {
                onCheckLimiteListener.mo32713a(false, "");
            }
            m33585m(onCheckLimiteListener);
        } else {
            C40496a.m164886b().mo31222a(new a(unitLimitM33579E.getMsgPersonTime())).mo31205b(new m(conversation, msgPerson, onCheckLimiteListener, unitLimitM33579E.getMsgPersonMsg()));
        }
    }

    /* renamed from: o */
    public void m33587o(String toUid, n onCheckLimiteListener) {
        UnitLimit unitLimitM33579E = m33579E();
        if (unitLimitM33579E == null) {
            if (onCheckLimiteListener != null) {
                onCheckLimiteListener.mo32714b(false, "");
                return;
            }
            return;
        }
        int msgQR = unitLimitM33579E.getMsgQR();
        if (msgQR <= 0) {
            if (onCheckLimiteListener != null) {
                onCheckLimiteListener.mo32714b(false, "");
            }
        } else {
            C40496a.m164886b().mo31222a(new l(unitLimitM33579E.getMsgQRTime())).mo31205b(new k(msgQR, onCheckLimiteListener, unitLimitM33579E.getMsgQRMsg(), toUid));
        }
    }

    /* renamed from: q */
    public void m33589q(String link, o onCheckUrlTypeListener) {
        URL url;
        C6335d.m22917b().m22960c("---checkUrlType----link=" + link);
        if (TextUtils.isEmpty(link)) {
            if (onCheckUrlTypeListener != null) {
                onCheckUrlTypeListener.onCheckResultType(2, false);
                return;
            }
            return;
        }
        int iM33575A = m33574y(this.f29001a).m33575A(link);
        C6335d.m22917b().m22960c("---checkUrlType----link=" + link + "---type=" + iM33575A);
        if (!C39327a.f143005K) {
            C6335d.m22917b().m22960c("---checkUrlType----ApplicationConfig.isShowThirdUrl=" + C39327a.f143005K);
            if (onCheckUrlTypeListener != null) {
                onCheckUrlTypeListener.onCheckResultType(iM33575A, false);
                return;
            }
            return;
        }
        if (iM33575A != 1 && iM33575A != 2) {
            String host = null;
            try {
                url = new URL(link);
            } catch (MalformedURLException e11) {
                e11.printStackTrace();
                url = null;
            }
            if (url != null) {
                host = url.getHost();
            }
            if (AccountManager.m97946E().m98013d0() && !TextUtils.isEmpty(host)) {
                C6335d.m22917b().m22960c("---checkUrlType----domainCheck----host=" + host);
                m33594v(host, new d(onCheckUrlTypeListener));
                return;
            }
            if (onCheckUrlTypeListener != null) {
                onCheckUrlTypeListener.onCheckResultType(2, false);
                return;
            }
            return;
        }
        if (onCheckUrlTypeListener != null) {
            onCheckUrlTypeListener.onCheckResultType(iM33575A, false);
        }
    }

    /* renamed from: s */
    public final boolean m33591s(String fid, String deletedIds) {
        if (TextUtils.isEmpty(deletedIds)) {
            return true;
        }
        if (deletedIds.endsWith(",")) {
            deletedIds = deletedIds.substring(0, deletedIds.length() - 1);
        }
        return C2960m.m4334m(this.f29001a, fid).delete(deletedIds);
    }

    /* renamed from: t */
    public void m33592t() {
        C40496a.m164886b().mo31222a(new j()).execute();
    }

    /* renamed from: u */
    public void m33593u() {
        C40496a.m164886b().mo31222a(new i()).execute();
    }

    /* renamed from: v */
    public void m33594v(String domain, p pOnDomainCheckListener) {
        C40496a.m164886b().mo31222a(new h(domain)).mo31205b(new g(pOnDomainCheckListener));
    }
}
