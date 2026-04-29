package com.chaoxing.mobile.fragment;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.scholarship.p293ui.MyPagerAdapter;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ImagesViewPagerFragment extends Fragment {

    /* renamed from: i */
    public static final int f46254i = 4;

    /* renamed from: j */
    public static final String f46255j = "imageposition";

    /* renamed from: k */
    public static final String f46256k = "imageuris";

    /* renamed from: l */
    public static final String f46257l = "imageres";

    /* renamed from: m */
    public static final String f46258m = "ImagesViewPagerFragment";

    /* renamed from: d */
    public ViewPager f46259d;

    /* renamed from: e */
    public ArrayList<View> f46260e;

    /* renamed from: f */
    public int f46261f;

    /* renamed from: g */
    public MyPagerAdapter f46262g;

    /* renamed from: h */
    public C25836a f46263h = C25836a.m105597h();

    /* renamed from: k9 */
    public final int m51887k9(String imagePath, int imgNumber, int i11) {
        Bitmap bitmapM105612q = this.f46263h.m105612q(imagePath);
        if (bitmapM105612q != null) {
            this.f46260e.add(m51886j9());
            this.f46262g.notifyDataSetChanged();
            m51885i9(bitmapM105612q, imgNumber, false).setImageBitmap(bitmapM105612q);
            return imgNumber + 1;
        }
        int i12 = this.f46261f;
        if (i12 > i11) {
            this.f46261f = i12 - 1;
        }
        return imgNumber;
    }

    /* renamed from: i9 */
    public final ImageView m51885i9(Bitmap bitmap, int imagePosition, boolean isFitXY) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i11 = displayMetrics.widthPixels;
        int i12 = displayMetrics.heightPixels;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        ImageView imageView = (ImageView) this.f46260e.get(imagePosition).getTag();
        if (width < i11 / 4) {
            imageView.setMinimumHeight(height * 4);
            imageView.setMinimumWidth(width * 4);
            return imageView;
        }
        if (isFitXY) {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            return imageView;
        }
        imageView.setMinimumHeight(i12);
        imageView.setMinimumWidth(i11);
        return imageView;
    }

    /* renamed from: j9 */
    public View m51886j9() {
        View viewInflate = getActivity().getLayoutInflater().inflate(C8207R.layout.rss_channel_content_image, (ViewGroup) null);
        viewInflate.setTag((ImageView) viewInflate.findViewById(C8207R.id.image));
        return viewInflate;
    }

    /* renamed from: l9 */
    public void m51888l9() {
        String[] stringArray = getArguments().getStringArray(f46256k);
        if (stringArray != null) {
            int iM51887k9 = 0;
            for (int i11 = 0; i11 < stringArray.length; i11++) {
                iM51887k9 = m51887k9(stringArray[i11], iM51887k9, i11);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onActivityCreated(savedInstanceState);
        ArrayList<View> arrayList = new ArrayList<>();
        this.f46260e = arrayList;
        MyPagerAdapter myPagerAdapter = new MyPagerAdapter(arrayList);
        this.f46262g = myPagerAdapter;
        this.f46259d.setAdapter(myPagerAdapter);
        m51888l9();
        int i11 = getArguments().getInt(f46255j, 0);
        this.f46261f = i11;
        this.f46259d.setCurrentItem(i11);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.rss_channel_content_viewpager, (ViewGroup) null);
        this.f46259d = (ViewPager) viewInflate.findViewById(C8207R.id.vpReadContent);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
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
