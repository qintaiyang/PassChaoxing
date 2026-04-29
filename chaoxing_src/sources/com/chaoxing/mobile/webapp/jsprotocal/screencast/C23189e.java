package com.chaoxing.mobile.webapp.jsprotocal.screencast;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.view.ScreenCastController;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONObject;
import p968ts.C40349c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SCREEN_CAST_CONTROL")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.screencast.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23189e extends AbstractC22898a {

    /* renamed from: k */
    public ScreenCastController f85587k;

    /* renamed from: l */
    public C8162a.d f85588l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.screencast.e$a */
    public class a implements ScreenCastController.InterfaceC24791e {

        /* renamed from: a */
        public final /* synthetic */ ClassCastScreenManager f85589a;

        /* renamed from: b */
        public final /* synthetic */ String f85590b;

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: a */
        public void mo25892a(int clickMode) {
            if (clickMode == 2) {
                C40349c.m163836b().m163841g(1);
            } else {
                C40349c.m163836b().m163841g(0);
            }
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: c */
        public void mo25893c(int clickMode) {
            if (clickMode == 2) {
                C40349c.m163836b().m163841g(2);
            } else {
                C40349c.m163836b().m163841g(0);
            }
        }

        public a(final ClassCastScreenManager val$manager, final String val$value) {
            this.f85589a = val$manager;
            this.f85590b = val$value;
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: d */
        public void mo25894d(int clickMode) {
            C40349c.m163836b().m163841g(0);
            this.f85589a.m101117V(this.f85590b, 0, clickMode);
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: e */
        public void mo25895e(int clickMode) {
            C40349c.m163836b().m163841g(0);
            this.f85589a.m101117V(this.f85590b, 1, clickMode);
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: t */
        public void mo25896t() {
            C40349c.m163836b().m163841g(0);
            this.f85589a.m101117V(this.f85590b, -1, 2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.screencast.e$b */
    public class b implements C8162a.d {
        @Override // com.chaoxing.library.helper.C8162a.d
        /* renamed from: Y0 */
        public boolean mo31060Y0(Activity activity, boolean visible, int i11) {
            if (visible) {
                C23189e.this.f85587k.setVisibility(8);
            } else {
                C23189e.this.f85587k.setVisibility(0);
            }
            return false;
        }

        public b() {
        }
    }

    /* renamed from: H */
    public void m92994H(String value) {
        try {
            int iOptInt = new JSONObject(value).optInt("enabled");
            if (this.f85587k != null) {
                ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
                if (iOptInt != 1 || classCastScreenManagerM101093h.m101129m() != 1) {
                    this.f85587k.setVisibility(8);
                    return;
                }
                C8162a.m31304d(this.f84530a, this.f85588l);
                this.f85587k.setVisibility(0);
                this.f85587k.setOnOptionListener(new a(classCastScreenManagerM101093h, value));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23189e(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85588l = new b();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            m92994H(value);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: y */
    public void mo91920y(View rootView) {
        super.mo91920y(rootView);
        ViewGroup viewGroup = (ViewGroup) rootView;
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if (childAt.getClass() == ScreenCastController.class) {
                this.f85587k = (ScreenCastController) childAt;
            }
        }
        if (this.f85587k == null) {
            ScreenCastController screenCastController = new ScreenCastController(viewGroup.getContext());
            viewGroup.addView(screenCastController, -1, -1);
            screenCastController.setVisibility(8);
            this.f85587k = screenCastController;
        }
    }
}
