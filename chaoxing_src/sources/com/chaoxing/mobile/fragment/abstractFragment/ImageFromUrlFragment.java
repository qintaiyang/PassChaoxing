package com.chaoxing.mobile.fragment.abstractFragment;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import bw.C3030c;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class ImageFromUrlFragment extends Fragment implements View.OnClickListener {

    /* renamed from: f */
    public static final String f46349f = "image_download_url";

    /* renamed from: d */
    public ImageView f46350d;

    /* renamed from: e */
    public C25836a f46351e = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fragment.abstractFragment.ImageFromUrlFragment$a */
    public class C13474a extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f46352a;

        public C13474a(final String val$path) {
            this.f46352a = val$path;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            ImageFromUrlFragment.this.m51958n9(loadedImage);
            C26119y.m106935m0(loadedImage, this.f46352a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fragment.abstractFragment.ImageFromUrlFragment$b */
    public interface InterfaceC13475b {
        void onClick();
    }

    /* renamed from: k9 */
    public abstract int mo51956k9();

    /* renamed from: l9 */
    public static ImageFromUrlFragment m51954l9(ImageFromUrlFragment imageFragment, String imageDownloadUrl) {
        Bundle bundle = new Bundle();
        bundle.putString(f46349f, imageDownloadUrl);
        imageFragment.setArguments(bundle);
        return imageFragment;
    }

    /* renamed from: m9 */
    public void m51957m9() {
        this.f46350d.setScaleType(ImageView.ScaleType.FIT_XY);
    }

    /* renamed from: n9 */
    public final void m51958n9(Bitmap bitmap) {
        this.f46350d.setImageBitmap(bitmap);
        m51957m9();
    }

    /* renamed from: j9 */
    public final void m51955j9(String url) {
        String strM4697f = C3030c.m4697f(url);
        if (!C26117w.m106865q(strM4697f) && !new File(strM4697f).exists()) {
            this.f46351e.m105607l(url, new C13474a(strM4697f));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        String string = getArguments().getString(f46349f);
        Bitmap bitmapM105612q = this.f46351e.m105612q(C3030c.m4697f(string));
        if (bitmapM105612q != null) {
            m51958n9(bitmapM105612q);
        } else {
            m51955j9(string);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(mo51956k9(), container, false);
        ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.imageView);
        this.f46350d = imageView;
        imageView.setOnClickListener(this);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
