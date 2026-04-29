package com.yancy.imageselector;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.CursorLoader;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.reminder.C23932R;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import j30.C35036a;
import j30.C35037b;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import k30.C35247a;
import k30.C35248b;
import l30.C37317b;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ImageSelectorFragment extends Fragment {

    /* renamed from: v */
    public static final int f124287v = 0;

    /* renamed from: w */
    public static final int f124288w = 1;

    /* renamed from: x */
    public static final int f124289x = 100;

    /* renamed from: g */
    public InterfaceC32232h f124293g;

    /* renamed from: h */
    public C35037b f124294h;

    /* renamed from: i */
    public C35036a f124295i;

    /* renamed from: j */
    public ListPopupWindow f124296j;

    /* renamed from: k */
    public TextView f124297k;

    /* renamed from: l */
    public TextView f124298l;

    /* renamed from: m */
    public View f124299m;

    /* renamed from: n */
    public GridView f124300n;

    /* renamed from: o */
    public int f124301o;

    /* renamed from: p */
    public int f124302p;

    /* renamed from: r */
    public File f124304r;

    /* renamed from: s */
    public Context f124305s;

    /* renamed from: t */
    public ImageConfig f124306t;

    /* renamed from: d */
    public ArrayList<String> f124290d = new ArrayList<>();

    /* renamed from: e */
    public List<C35247a> f124291e = new ArrayList();

    /* renamed from: f */
    public List<C35248b> f124292f = new ArrayList();

    /* renamed from: q */
    public boolean f124303q = false;

    /* renamed from: u */
    public LoaderManager.LoaderCallbacks<Cursor> f124307u = new C32231g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.yancy.imageselector.ImageSelectorFragment$a */
    public class ViewOnClickListenerC32225a implements View.OnClickListener {
        public ViewOnClickListenerC32225a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (ImageSelectorFragment.this.f124296j == null) {
                ImageSelectorFragment imageSelectorFragment = ImageSelectorFragment.this;
                imageSelectorFragment.m131310C9(imageSelectorFragment.f124301o, ImageSelectorFragment.this.f124302p);
            }
            if (ImageSelectorFragment.this.f124296j.isShowing()) {
                ImageSelectorFragment.this.f124296j.dismiss();
            } else {
                ImageSelectorFragment.this.f124296j.show();
                int iM139051c = ImageSelectorFragment.this.f124295i.m139051c();
                if (iM139051c != 0) {
                    iM139051c--;
                }
                ImageSelectorFragment.this.f124296j.getListView().setSelection(iM139051c);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yancy.imageselector.ImageSelectorFragment$b */
    public class C32226b implements AbsListView.OnScrollListener {
        public C32226b() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i11, int i12, int i13) {
            if (ImageSelectorFragment.this.f124297k.getVisibility() == 0) {
                int count = i11 + 1;
                if (count == ((ListAdapter) absListView.getAdapter()).getCount()) {
                    count = ((ListAdapter) absListView.getAdapter()).getCount() - 1;
                }
                C35248b c35248b = (C35248b) ((ListAdapter) absListView.getAdapter()).getItem(count);
                if (c35248b != null) {
                    ImageSelectorFragment.this.f124297k.setText(C37317b.m153567b(c35248b.f133149a));
                }
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i11) {
            if (i11 == 0) {
                ImageSelectorFragment.this.f124297k.setVisibility(8);
            } else if (i11 == 2) {
                ImageSelectorFragment.this.f124297k.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yancy.imageselector.ImageSelectorFragment$c */
    public class ViewTreeObserverOnGlobalLayoutListenerC32227c implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC32227c() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        @TargetApi(16)
        public void onGlobalLayout() {
            int width = ImageSelectorFragment.this.f124300n.getWidth();
            int height = ImageSelectorFragment.this.f124300n.getHeight();
            ImageSelectorFragment.this.f124301o = width;
            ImageSelectorFragment.this.f124302p = height;
            int dimensionPixelOffset = width / ImageSelectorFragment.this.getResources().getDimensionPixelOffset(C23932R.dimen.image_size);
            ImageSelectorFragment.this.f124294h.m139060f((width - (ImageSelectorFragment.this.getResources().getDimensionPixelOffset(C23932R.dimen.space_size) * (dimensionPixelOffset - 1))) / dimensionPixelOffset);
            ImageSelectorFragment.this.f124300n.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.yancy.imageselector.ImageSelectorFragment$d */
    public class C32228d implements AdapterView.OnItemClickListener {
        public C32228d() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            if (ImageSelectorFragment.this.f124294h.m139057c()) {
                if (i11 == 0) {
                    ImageSelectorFragment.this.m131312F9();
                } else {
                    C35248b c35248b = (C35248b) adapterView.getAdapter().getItem(i11);
                    ImageSelectorFragment imageSelectorFragment = ImageSelectorFragment.this;
                    imageSelectorFragment.m131311E9(c35248b, imageSelectorFragment.f124306t.m131277n());
                }
            } else {
                C35248b c35248b2 = (C35248b) adapterView.getAdapter().getItem(i11);
                ImageSelectorFragment imageSelectorFragment2 = ImageSelectorFragment.this;
                imageSelectorFragment2.m131311E9(c35248b2, imageSelectorFragment2.f124306t.m131277n());
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.yancy.imageselector.ImageSelectorFragment$e */
    public class C32229e implements AdapterView.OnItemClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.yancy.imageselector.ImageSelectorFragment$e$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$index;
            final /* synthetic */ AdapterView val$v;

            public a(int i11, AdapterView adapterView) {
                this.val$index = i11;
                this.val$v = adapterView;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ImageSelectorFragment.this.f124296j.dismiss();
                if (this.val$index == 0) {
                    ImageSelectorFragment.this.getActivity().getSupportLoaderManager().restartLoader(0, null, ImageSelectorFragment.this.f124307u);
                    ImageSelectorFragment.this.f124298l.setText(C23932R.string.all_folder);
                    if (ImageSelectorFragment.this.f124306t.m131278o()) {
                        ImageSelectorFragment.this.f124294h.m139061g(true);
                    } else {
                        ImageSelectorFragment.this.f124294h.m139061g(false);
                    }
                } else {
                    C35247a c35247a = (C35247a) this.val$v.getAdapter().getItem(this.val$index);
                    if (c35247a != null) {
                        ImageSelectorFragment.this.f124292f.clear();
                        ImageSelectorFragment.this.f124292f.addAll(c35247a.f133148d);
                        ImageSelectorFragment.this.f124294h.notifyDataSetChanged();
                        ImageSelectorFragment.this.f124298l.setText(c35247a.f133145a);
                        if (ImageSelectorFragment.this.f124290d != null && ImageSelectorFragment.this.f124290d.size() > 0) {
                            ImageSelectorFragment.this.f124294h.m139059e(ImageSelectorFragment.this.f124290d);
                        }
                    }
                    ImageSelectorFragment.this.f124294h.m139061g(false);
                }
                ImageSelectorFragment.this.f124300n.smoothScrollToPosition(0);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C32229e() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            ImageSelectorFragment.this.f124295i.m139054f(i11);
            new Handler().postDelayed(new a(i11, adapterView), 100L);
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yancy.imageselector.ImageSelectorFragment$f */
    public class ViewTreeObserverOnGlobalLayoutListenerC32230f implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC32230f() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        @TargetApi(16)
        public void onGlobalLayout() throws Resources.NotFoundException {
            int height = ImageSelectorFragment.this.f124300n.getHeight();
            int width = ImageSelectorFragment.this.f124300n.getWidth() / ImageSelectorFragment.this.getResources().getDimensionPixelOffset(C23932R.dimen.image_size);
            ImageSelectorFragment.this.f124294h.m139060f((ImageSelectorFragment.this.f124300n.getWidth() - (ImageSelectorFragment.this.getResources().getDimensionPixelOffset(C23932R.dimen.space_size) * (width - 1))) / width);
            if (ImageSelectorFragment.this.f124296j != null) {
                ImageSelectorFragment.this.f124296j.setHeight((height * 5) / 8);
            }
            ImageSelectorFragment.this.f124300n.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yancy.imageselector.ImageSelectorFragment$g */
    public class C32231g implements LoaderManager.LoaderCallbacks<Cursor> {

        /* renamed from: a */
        public final String[] f124314a = {"_data", "_display_name", "date_added", "_id"};

        public C32231g() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Cursor> loader, Cursor cursor) {
            if (cursor == null || cursor.getCount() <= 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            cursor.moveToFirst();
            do {
                String string = cursor.getString(cursor.getColumnIndexOrThrow(this.f124314a[0]));
                C35248b c35248b = new C35248b(string, cursor.getString(cursor.getColumnIndexOrThrow(this.f124314a[1])), cursor.getLong(cursor.getColumnIndexOrThrow(this.f124314a[2])));
                arrayList.add(c35248b);
                if (!ImageSelectorFragment.this.f124303q) {
                    File parentFile = new File(string).getParentFile();
                    C35247a c35247a = new C35247a();
                    c35247a.f133145a = parentFile.getName();
                    c35247a.f133146b = parentFile.getAbsolutePath();
                    c35247a.f133147c = c35248b;
                    if (ImageSelectorFragment.this.f124291e.contains(c35247a)) {
                        ((C35247a) ImageSelectorFragment.this.f124291e.get(ImageSelectorFragment.this.f124291e.indexOf(c35247a))).f133148d.add(c35248b);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(c35248b);
                        c35247a.f133148d = arrayList2;
                        ImageSelectorFragment.this.f124291e.add(c35247a);
                    }
                }
            } while (cursor.moveToNext());
            ImageSelectorFragment.this.f124292f.clear();
            ImageSelectorFragment.this.f124292f.addAll(arrayList);
            ImageSelectorFragment.this.f124294h.notifyDataSetChanged();
            if (ImageSelectorFragment.this.f124290d != null && ImageSelectorFragment.this.f124290d.size() > 0) {
                ImageSelectorFragment.this.f124294h.m139059e(ImageSelectorFragment.this.f124290d);
            }
            ImageSelectorFragment.this.f124295i.m139053e(ImageSelectorFragment.this.f124291e);
            ImageSelectorFragment.this.f124303q = true;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Cursor> onCreateLoader(int i11, Bundle bundle) {
            if (i11 == 0) {
                return new CursorLoader(ImageSelectorFragment.this.getActivity(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, this.f124314a, null, null, this.f124314a[2] + " DESC");
            }
            if (i11 != 1) {
                return null;
            }
            return new CursorLoader(ImageSelectorFragment.this.getActivity(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, this.f124314a, this.f124314a[0] + " like '%" + bundle.getString("path") + "%'", null, this.f124314a[2] + " DESC");
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Cursor> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yancy.imageselector.ImageSelectorFragment$h */
    public interface InterfaceC32232h {
        /* renamed from: K0 */
        void mo131283K0(String str);

        /* renamed from: f1 */
        void mo131285f1(File file);

        /* renamed from: m4 */
        void mo131286m4(String str);

        /* renamed from: o4 */
        void mo131287o4(String str);
    }

    /* renamed from: C9 */
    public final void m131310C9(int i11, int i12) {
        ListPopupWindow listPopupWindow = new ListPopupWindow(getActivity());
        this.f124296j = listPopupWindow;
        listPopupWindow.setBackgroundDrawable(new ColorDrawable(0));
        this.f124296j.setAdapter(this.f124295i);
        this.f124296j.setContentWidth(i11);
        this.f124296j.setWidth(i11);
        this.f124296j.setHeight((i12 * 5) / 8);
        this.f124296j.setAnchorView(this.f124299m);
        this.f124296j.setModal(true);
        this.f124296j.setOnItemClickListener(new C32229e());
    }

    /* renamed from: E9 */
    public final void m131311E9(C35248b c35248b, boolean z11) {
        if (c35248b != null) {
            if (!z11) {
                InterfaceC32232h interfaceC32232h = this.f124293g;
                if (interfaceC32232h != null) {
                    interfaceC32232h.mo131286m4(c35248b.f133149a);
                    return;
                }
                return;
            }
            if (this.f124290d.contains(c35248b.f133149a)) {
                this.f124290d.remove(c35248b.f133149a);
                InterfaceC32232h interfaceC32232h2 = this.f124293g;
                if (interfaceC32232h2 != null) {
                    interfaceC32232h2.mo131287o4(c35248b.f133149a);
                }
            } else {
                if (this.f124306t.m131268e() == this.f124290d.size()) {
                    C6518a.m23605j(this.f124305s, C23932R.string.msg_amount_limit).m23623s();
                    return;
                }
                this.f124290d.add(c35248b.f133149a);
                InterfaceC32232h interfaceC32232h3 = this.f124293g;
                if (interfaceC32232h3 != null) {
                    interfaceC32232h3.mo131283K0(c35248b.f133149a);
                }
            }
            this.f124294h.m139058d(c35248b);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        InterfaceC32232h interfaceC32232h;
        if (i11 == 100) {
            if (i12 == -1) {
                File file = this.f124304r;
                if (file != null && (interfaceC32232h = this.f124293g) != null) {
                    interfaceC32232h.mo131285f1(file);
                }
            } else {
                File file2 = this.f124304r;
                if (file2 != null && file2.exists()) {
                    this.f124304r.delete();
                }
            }
        }
        super.onActivityResult(i11, i12, intent);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        ListPopupWindow listPopupWindow = this.f124296j;
        if (listPopupWindow != null && listPopupWindow.isShowing()) {
            this.f124296j.dismiss();
        }
        this.f124300n.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC32230f());
        super.onConfigurationChanged(configuration);
    }

    /* renamed from: D9 */
    private void m131291D9() {
        this.f124306t = C32233a.m131314a();
        this.f124295i = new C35036a(this.f124305s, this.f124306t);
        C35037b c35037b = new C35037b(this.f124305s, this.f124292f, this.f124306t);
        this.f124294h = c35037b;
        c35037b.m139061g(this.f124306t.m131278o());
        this.f124294h.m139062h(this.f124306t.m131277n());
        this.f124300n.setAdapter((ListAdapter) this.f124294h);
        this.f124290d = this.f124306t.m131271h();
        this.f124298l.setText(C23932R.string.all_folder);
        this.f124298l.setOnClickListener(new ViewOnClickListenerC32225a());
        this.f124300n.setOnScrollListener(new C32226b());
        this.f124300n.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC32227c());
        this.f124300n.setOnItemClickListener(new C32228d());
    }

    /* renamed from: F9 */
    public final void m131312F9() {
        if (ContextCompat.checkSelfPermission(getContext(), "android.permission.READ_EXTERNAL_STORAGE") == 0 && ContextCompat.checkSelfPermission(getContext(), "android.permission.CAMERA") == 0) {
            if (new Intent("android.media.action.IMAGE_CAPTURE").resolveActivity(getActivity().getPackageManager()) != null) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd HHmmss");
                this.f124304r = new File(C39258a.m159705g(getActivity(), "image", new String[0]).getDirectory(), simpleDateFormat.format(new Date()) + C19747o.f72588d);
                Uri uriForFile = FileProvider.getUriForFile(getContext(), requireContext().getPackageName() + ".appFileProvider", this.f124304r);
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                intent.putExtra("orientation", 0);
                intent.putExtra("output", uriForFile);
                startActivityForResult(intent, 100);
                return;
            }
            C6518a.m23605j(this.f124305s, C23932R.string.msg_no_camera).m23623s();
            return;
        }
        ActivityCompat.requestPermissions(getActivity(), new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"}, 0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        getActivity().getSupportLoaderManager().initLoader(0, null, this.f124307u);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            this.f124293g = (InterfaceC32232h) activity;
        } catch (ClassCastException unused) {
            throw new ClassCastException("The Activity must implement ImageSelectorFragment.Callback interface...");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C23932R.layout.imageselector_main_fragment, viewGroup, false);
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
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f124305s = getActivity();
        this.f124297k = (TextView) view.findViewById(C23932R.id.time_text);
        this.f124298l = (TextView) view.findViewById(C23932R.id.category_button);
        this.f124300n = (GridView) view.findViewById(C23932R.id.grid_image);
        this.f124299m = view.findViewById(C23932R.id.footer_layout);
        this.f124297k.setVisibility(8);
        m131291D9();
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
