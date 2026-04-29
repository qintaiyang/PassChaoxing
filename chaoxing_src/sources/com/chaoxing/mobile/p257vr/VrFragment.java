package com.chaoxing.mobile.p257vr;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import bw.C3030c;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.p257vr.VrActivity;
import com.chaoxing.mobile.p257vr.model.AreaData;
import com.chaoxing.mobile.p257vr.model.Config;
import com.chaoxing.mobile.p257vr.model.VrPicData;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.ListData;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.panoramagl.PLIView;
import com.panoramagl.PLImage;
import com.panoramagl.PLManager;
import com.panoramagl.PLSphericalPanorama;
import com.panoramagl.PLViewListener;
import com.panoramagl.hotspots.PLHotspot;
import com.panoramagl.hotspots.PLIHotspot;
import com.panoramagl.ios.structs.CGPoint;
import com.panoramagl.structs.PLPosition;
import com.panoramagl.utils.PLUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p005a4.InterfaceC0070f;
import p1144z3.AbstractC41861n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VrFragment extends BaseFragment {

    /* renamed from: h */
    public Activity f84320h;

    /* renamed from: i */
    public PLManager f84321i;

    /* renamed from: j */
    public PLSphericalPanorama f84322j;

    /* renamed from: k */
    public View f84323k;

    /* renamed from: m */
    public LoaderManager f84325m;

    /* renamed from: n */
    public VrPicData f84326n;

    /* renamed from: e */
    public final int f84317e = 2048;

    /* renamed from: f */
    public final int f84318f = 1024;

    /* renamed from: g */
    public final int f84319g = 43521;

    /* renamed from: l */
    public List<VrPicData> f84324l = new ArrayList();

    /* renamed from: o */
    public Handler f84327o = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.vr.VrFragment$a */
    public class C22828a implements MainTabActivity.InterfaceC17033a0 {
        public C22828a() {
        }

        @Override // com.chaoxing.mobile.main.p235ui.MainTabActivity.InterfaceC17033a0
        public boolean onTouch(MotionEvent event) {
            return VrFragment.this.f84321i.onTouchEvent(event);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.vr.VrFragment$b */
    public class C22829b implements VrActivity.InterfaceC22827b {
        public C22829b() {
        }

        @Override // com.chaoxing.mobile.p257vr.VrActivity.InterfaceC22827b
        public boolean onTouch(MotionEvent event) {
            return VrFragment.this.f84321i.onTouchEvent(event);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.vr.VrFragment$c */
    public class C22830c extends PLViewListener {
        public C22830c() {
        }

        @Override // com.panoramagl.PLViewListener
        public void onDidClickHotspot(PLIView view, PLIHotspot hotspot, CGPoint screenPoint, PLPosition scene3DPoint) {
            Config config;
            AreaData areaDataM91708G9 = VrFragment.this.m91708G9((int) hotspot.getIdentifier());
            if (areaDataM91708G9 == null) {
                return;
            }
            if (!areaDataM91708G9.getAction().equals("1")) {
                if (!areaDataM91708G9.getAction().equals("2") || (config = areaDataM91708G9.getConfig()) == null) {
                    return;
                }
                VrFragment.this.m91712K9(VrFragment.this.m91709H9(config.getId()));
                return;
            }
            Config config2 = areaDataM91708G9.getConfig();
            if (config2 == null || C26117w.m106865q(config2.getUrl())) {
                return;
            }
            VrFragment.this.m91713L9(config2.getUrl());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.vr.VrFragment$d */
    public class C22831d extends Thread {
        final /* synthetic */ String val$vrParam;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.vr.VrFragment$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Result val$result;

            public a(final Result val$result) {
                this.val$result = val$result;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                VrFragment.this.m91703B9(this.val$result);
                VrFragment.this.f84323k.setVisibility(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C22831d(final String val$vrParam) {
            this.val$vrParam = val$vrParam;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Result result = new Result();
            result.setRawData(this.val$vrParam);
            VrFragment.this.m91704C9(result);
            VrFragment.this.f84327o.post(new a(result));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.vr.VrFragment$e */
    public class C22832e extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ String f84331d;

        /* renamed from: e */
        public final /* synthetic */ VrPicData f84332e;

        public C22832e(final String val$imgPath, final VrPicData val$data) {
            this.f84331d = val$imgPath;
            this.f84332e = val$data;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap resource, InterfaceC0070f<? super Bitmap> transition) throws Throwable {
            VrFragment.this.m91705D9(resource, this.f84331d);
            VrFragment.this.f84322j.setImage(new PLImage(VrFragment.this.m91707F9(resource, 2048, 1024), false));
            VrFragment.this.f84323k.setVisibility(8);
            VrFragment.this.m91711J9(this.f84332e, resource.getWidth(), resource.getHeight());
            VrFragment.this.f84326n = this.f84332e;
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: i */
        public void mo17502i(Drawable placeholder) {
            VrFragment.this.f84323k.setVisibility(0);
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable errorDrawable) {
            VrFragment.this.f84323k.setVisibility(8);
            VrFragment vrFragment = VrFragment.this;
            vrFragment.m91712K9(vrFragment.f84326n);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.vr.VrFragment$f */
    public class C22833f extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ AreaData f84334d;

        /* renamed from: e */
        public final /* synthetic */ float[] f84335e;

        /* renamed from: f */
        public final /* synthetic */ String f84336f;

        public C22833f(final AreaData val$areaData, final float[] val$position, final String val$iconPath) {
            this.f84334d = val$areaData;
            this.f84335e = val$position;
            this.f84336f = val$iconPath;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap resource, InterfaceC0070f<? super Bitmap> transition) throws Throwable {
            long id2 = this.f84334d.getId();
            PLImage pLImage = new PLImage(resource, false);
            float[] fArr = this.f84335e;
            VrFragment.this.f84322j.addHotspot(new PLHotspot(id2, pLImage, fArr[1], fArr[0], 0.04f, 0.04f));
            VrFragment.this.m91706E9(resource, this.f84336f);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.vr.VrFragment$g */
    public class C22834g implements LoaderManager.LoaderCallbacks<Result> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.vr.VrFragment$g$a */
        public class a implements DataLoader.OnCompleteListener {
            public a() {
            }

            @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
            public void onCompleteInBackground(Context context, int loaderId, Result result) {
                VrFragment.this.m91704C9(result);
            }
        }

        public C22834g() {
        }

        public /* synthetic */ C22834g(VrFragment vrFragment, C22828a c22828a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            VrFragment.this.f84325m.destroyLoader(43521);
            VrFragment.this.m91703B9(data);
            VrFragment.this.f84323k.setVisibility(8);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(VrFragment.this.f84320h, args);
            dataLoader.setOnCompleteListener(new a());
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: A9 */
    private void m91688A9(String url) {
        this.f84325m.destroyLoader(43521);
        this.f84323k.setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", url);
        this.f84325m.initLoader(43521, bundle, new C22834g(this, null));
    }

    /* renamed from: y9 */
    private void m91702y9() {
        this.f84321i.setListener(new C22830c());
    }

    /* renamed from: C9 */
    public final void m91704C9(Result result) {
        DataParser.parseList(this.f84320h, result, VrPicData.class);
        if (result.getStatus() == 1) {
            m91710I9(((ListData) result.getData()).getList());
        }
    }

    /* renamed from: D9 */
    public void m91705D9(Bitmap bitmap, String savePath) throws Throwable {
        FileOutputStream fileOutputStream;
        if (bitmap == null) {
            return;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    File file = new File(savePath);
                    if (file.exists()) {
                        file.delete();
                    }
                    file.createNewFile();
                    fileOutputStream = new FileOutputStream(file);
                } catch (IOException e11) {
                    e11.printStackTrace();
                    return;
                }
            } catch (Exception e12) {
                e = e12;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 60, fileOutputStream);
            fileOutputStream.close();
        } catch (Exception e13) {
            e = e13;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e14) {
                    e14.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* renamed from: E9 */
    public void m91706E9(Bitmap bitmap, String savePath) throws Throwable {
        FileOutputStream fileOutputStream;
        if (bitmap == null) {
            return;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    File file = new File(savePath);
                    if (file.exists()) {
                        file.delete();
                    }
                    file.createNewFile();
                    fileOutputStream = new FileOutputStream(file);
                } catch (IOException e11) {
                    e11.printStackTrace();
                    return;
                }
            } catch (Exception e12) {
                e = e12;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 60, fileOutputStream);
            fileOutputStream.close();
        } catch (Exception e13) {
            e = e13;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e14) {
                    e14.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* renamed from: F9 */
    public Bitmap m91707F9(Bitmap bitmap, int newWidth, int newHeight) {
        if (bitmap == null) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(newWidth / width, newHeight / height);
        try {
            return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: G9 */
    public AreaData m91708G9(int id2) {
        for (VrPicData vrPicData : this.f84324l) {
            if (vrPicData.getAreas() != null && !vrPicData.getAreas().isEmpty()) {
                for (AreaData areaData : vrPicData.getAreas()) {
                    if (id2 == areaData.getId()) {
                        return areaData;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: H9 */
    public VrPicData m91709H9(int id2) {
        for (VrPicData vrPicData : this.f84324l) {
            if (vrPicData.getId() == id2) {
                return vrPicData;
            }
        }
        return null;
    }

    /* renamed from: I9 */
    public final void m91710I9(List<VrPicData> picDatas) {
        if (picDatas == null || picDatas.isEmpty()) {
            return;
        }
        int i11 = 1;
        for (VrPicData vrPicData : picDatas) {
            if (vrPicData.getAreas() != null && !vrPicData.getAreas().isEmpty()) {
                Iterator<AreaData> it = vrPicData.getAreas().iterator();
                while (it.hasNext()) {
                    it.next().setId(i11);
                    i11++;
                }
            }
        }
    }

    /* renamed from: J9 */
    public final void m91711J9(VrPicData data, int width, int height) {
        List<AreaData> areas = data.getAreas();
        if (areas == null || areas.isEmpty()) {
            return;
        }
        for (AreaData areaData : areas) {
            float[] fArrM91714w9 = m91714w9(areaData.getCoord(), width, height);
            String icon = areaData.getIcon();
            String strM4705n = C3030c.m4705n(icon);
            if (new File(strM4705n).exists()) {
                this.f84322j.addHotspot(new PLHotspot(areaData.getId(), new PLImage(strM4705n, Bitmap.Config.ARGB_8888), fArrM91714w9[1], fArrM91714w9[0], 0.04f, 0.04f));
            } else {
                ComponentCallbacks2C5403c.m17356G(this).mo17592t().load(icon).m17544j1(new C22833f(areaData, fArrM91714w9, strM4705n));
            }
        }
    }

    /* renamed from: K9 */
    public final void m91712K9(final VrPicData data) {
        if (data == null) {
            return;
        }
        String imgUrl = data.getImgUrl();
        String strM4705n = C3030c.m4705n(imgUrl);
        this.f84322j.removeAllHotspots();
        if (!new File(strM4705n).exists()) {
            ComponentCallbacks2C5403c.m17356G(this).mo17592t().load(imgUrl).m17544j1(new C22832e(strM4705n, data));
            return;
        }
        Bitmap bitmap = PLUtils.getBitmap(this.f84320h, "file://" + strM4705n);
        this.f84322j.setImage(new PLImage(m91707F9(bitmap, 2048, 1024), false));
        m91711J9(data, bitmap.getWidth(), bitmap.getHeight());
        this.f84326n = data;
    }

    /* renamed from: L9 */
    public final void m91713L9(String url) {
        Intent intent = new Intent(this.f84320h, (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        webViewerParams.setUseClientTool(1);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f84320h.startActivity(intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        Activity activity = this.f84320h;
        if (activity instanceof MainTabActivity) {
            ((MainTabActivity) activity).m66092x6(null);
        } else if (activity instanceof VrActivity) {
            ((VrActivity) activity).m91687Q4(null);
        }
        this.f84321i.onDestroy();
        super.onDestroyView();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        this.f84321i.onPause();
        super.onPause();
    }

    /* renamed from: w9 */
    public final float[] m91714w9(String position, float oriW, float oriH) {
        String[] strArrSplit = position.split(",");
        return m91715x9(oriW, oriH, Float.parseFloat(strArrSplit[0]), Float.parseFloat(strArrSplit[1]));
    }

    /* renamed from: x9 */
    public final float[] m91715x9(float oriW, float oriH, float hotX, float hotY) {
        return new float[]{((hotX - (oriW / 2.0f)) * 360.0f) / oriW, ((hotY - (oriH / 2.0f)) * 180.0f) / oriH};
    }

    /* renamed from: z9 */
    public final void m91716z9(final String vrParam) {
        this.f84323k.setVisibility(0);
        new C22831d(vrParam).start();
    }

    /* renamed from: B9 */
    public final void m91703B9(Result data) {
        List list;
        if (data.getStatus() == 1 && (list = ((ListData) data.getData()).getList()) != null && !list.isEmpty()) {
            this.f84324l.clear();
            this.f84324l.addAll(list);
            m91712K9((VrPicData) list.get(0));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        String string;
        String string2;
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("vrUrl");
            string2 = arguments.getString("vrParam");
        } else {
            string = null;
            string2 = null;
        }
        if (!C26117w.m106865q(string)) {
            m91688A9(string);
        } else if (!C26117w.m106865q(string2)) {
            m91716z9(string2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f84320h = activity;
        this.f84325m = getLoaderManager();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        PLManager pLManager = new PLManager(this.f84320h);
        this.f84321i = pLManager;
        pLManager.setContentView(C8207R.layout.fragment_vr_view);
        this.f84321i.onCreate();
        PLSphericalPanorama pLSphericalPanorama = new PLSphericalPanorama();
        this.f84322j = pLSphericalPanorama;
        pLSphericalPanorama.getCamera().lookAt(10.0f, -30.0f);
        this.f84321i.setPanorama(this.f84322j);
        m91702y9();
        View contentView = this.f84321i.getContentView();
        this.f84323k = contentView.findViewById(C8207R.id.rlLoading);
        Activity activity = this.f84320h;
        if (activity instanceof MainTabActivity) {
            ((MainTabActivity) activity).m66092x6(new C22828a());
        } else if (activity instanceof VrActivity) {
            ((VrActivity) activity).m91687Q4(new C22829b());
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return contentView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f84321i.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
