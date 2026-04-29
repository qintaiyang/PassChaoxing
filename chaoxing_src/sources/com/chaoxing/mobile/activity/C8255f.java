package com.chaoxing.mobile.activity;

import ae.C0133a;
import android.content.Context;
import ax.C2815a;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.voice.C22820i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32535s;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import p1154ze.C41929d;
import p899qv.C39327a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.activity.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8255f {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.activity.f$a */
    public class a implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ Context f26969a;

        /* renamed from: b */
        public final /* synthetic */ c f26970b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.activity.f$a$a, reason: collision with other inner class name */
        public class C42067a extends C2815a<DataModel<PromotionData>> {
            public C42067a() {
            }
        }

        public a(final Context val$appContext, final c val$callback) {
            this.f26969a = val$appContext;
            this.f26970b = val$callback;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            DataModel dataModel;
            try {
                if (response.m160417g()) {
                    String strM160413a = response.m160413a();
                    C8251b.m31638b(this.f26969a, strM160413a);
                    c cVar = this.f26970b;
                    if (cVar != null) {
                        cVar.mo31633a(strM160413a);
                    }
                    if (C33960f.m137137m(strM160413a) && (dataModel = (DataModel) C0133a.m638c(strM160413a, new C42067a().m2969g())) != null) {
                        C8255f.m31650b(this.f26969a, (PromotionData) dataModel.getData());
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.activity.f$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$applicationContext;
        final /* synthetic */ PromotionData val$data;

        public b(final PromotionData val$data, final Context val$applicationContext) {
            this.val$data = val$data;
            this.val$applicationContext = val$applicationContext;
        }

        @Override // java.lang.Runnable
        public void run() throws ExecutionException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            PromotionData promotionData = this.val$data;
            if (promotionData != null && promotionData.getAd() != null) {
                for (C8214Ad c8214Ad : this.val$data.getAd()) {
                    ArrayList arrayList = new ArrayList();
                    if (c8214Ad.getImgs() != null) {
                        arrayList.addAll(c8214Ad.getImgs());
                    }
                    if (c8214Ad.getImgsHd() != null) {
                        arrayList.addAll(c8214Ad.getImgsHd());
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        try {
                            ComponentCallbacks2C5403c.m17354E(this.val$applicationContext).mo17562A().load((String) it.next()).m17520C1().get();
                        } catch (InterruptedException e11) {
                            e11.printStackTrace();
                        } catch (ExecutionException e12) {
                            e12.printStackTrace();
                        } catch (Exception e13) {
                            e13.printStackTrace();
                        }
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.activity.f$c */
    public interface c {
        /* renamed from: a */
        void mo31633a(String promotionData);
    }

    /* renamed from: b */
    public static void m31650b(Context context, final PromotionData data) {
        boolean z11;
        boolean z12;
        boolean z13;
        String graySer;
        boolean z14 = false;
        if (data.getForbidShare() == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        C39327a.f143009O = z11;
        C22820i.f84288b = data.getAiVoicePercent();
        C22820i.f84289c = data.getAiAsrPercent();
        C41929d.m169659d(data.getCxAsrPercent());
        if (data.getRealnameForAlbumAndCamera() == 1) {
            z12 = true;
        } else {
            z12 = false;
        }
        C39327a.f143011Q = z12;
        if (data.getRealnameForYunpan() == 1) {
            z13 = true;
        } else {
            z13 = false;
        }
        C39327a.f143010P = z13;
        if (data.getRealnameForGroup() == 1) {
            z14 = true;
        }
        C39327a.f143012R = z14;
        String grayVer = "";
        if (data.getGrayConfig() == null) {
            graySer = "";
        } else {
            graySer = data.getGrayConfig().getGraySer();
        }
        C39327a.f143014T = graySer;
        if (data.getGrayConfig() != null) {
            grayVer = data.getGrayConfig().getGrayVer();
        }
        C39327a.f143013S = grayVer;
        new Thread(new b(data, context.getApplicationContext())).start();
    }

    /* renamed from: c */
    public static void m31651c(Context context, c callback) {
        ((InterfaceC8250a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC8250a.class)).m31636a().mo160392i(new a(context.getApplicationContext(), callback));
    }
}
