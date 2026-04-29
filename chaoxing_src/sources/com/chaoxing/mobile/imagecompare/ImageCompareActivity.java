package com.chaoxing.mobile.imagecompare;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.imagecompare.ImageSelectedAdapter;
import com.chaoxing.mobile.imagecompare.model.ImageItem;
import com.chaoxing.mobile.imagecompare.viewmodel.ImageCompareViewModel;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.view.ScreenCastImageController;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import gi.C33359a;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import p968ts.C40349c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ImageCompareActivity extends BaseActivity {

    /* renamed from: p */
    public static final int f57526p = 65328;

    /* renamed from: q */
    public static final int f57527q = 65329;

    /* renamed from: a */
    public CToolbar f57528a;

    /* renamed from: b */
    public ImageView f57529b;

    /* renamed from: c */
    public TextView f57530c;

    /* renamed from: d */
    public ImageView f57531d;

    /* renamed from: e */
    public TextView f57532e;

    /* renamed from: f */
    public RecyclerView f57533f;

    /* renamed from: g */
    public ImageSelectedAdapter f57534g;

    /* renamed from: h */
    public ScreenCastImageController f57535h;

    /* renamed from: i */
    public ImageCompareViewModel f57536i;

    /* renamed from: j */
    public C33359a f57537j;

    /* renamed from: k */
    public boolean f57538k = false;

    /* renamed from: l */
    public ScreenCastImageController.InterfaceC24796b f57539l = new C16073a();

    /* renamed from: m */
    public View.OnClickListener f57540m = new ViewOnClickListenerC16074b();

    /* renamed from: n */
    public CToolbar.InterfaceC8173c f57541n = new C16075c();

    /* renamed from: o */
    public Observer<List<Object>> f57542o = new C16077e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.imagecompare.ImageCompareActivity$a */
    public class C16073a implements ScreenCastImageController.InterfaceC24796b {
        @Override // com.chaoxing.study.screencast.view.ScreenCastImageController.InterfaceC24796b
        /* renamed from: a */
        public void mo60177a(int clickMode) {
            if (clickMode == 2) {
                C40349c.m163836b().m163841g(1);
            } else {
                C40349c.m163836b().m163841g(0);
            }
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastImageController.InterfaceC24796b
        /* renamed from: c */
        public void mo60179c(int clickMode) {
            if (clickMode == 2) {
                C40349c.m163836b().m163841g(2);
            } else {
                C40349c.m163836b().m163841g(0);
            }
        }

        public C16073a() {
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastImageController.InterfaceC24796b
        /* renamed from: t */
        public void mo60183t() {
            C40349c.m163836b().m163841g(0);
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastImageController.InterfaceC24796b
        /* renamed from: b */
        public void mo60178b() {
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastImageController.InterfaceC24796b
        /* renamed from: d */
        public void mo60180d() {
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastImageController.InterfaceC24796b
        /* renamed from: e */
        public void mo60181e() {
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastImageController.InterfaceC24796b
        /* renamed from: f */
        public void mo60182f() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.imagecompare.ImageCompareActivity$b */
    public class ViewOnClickListenerC16074b implements View.OnClickListener {
        public ViewOnClickListenerC16074b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            v11.getId();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.imagecompare.ImageCompareActivity$c */
    public class C16075c implements CToolbar.InterfaceC8173c {
        public C16075c() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                ImageCompareActivity.this.onBackPressed();
            } else if (view == cToolbar.getRightAction2()) {
                ImageCompareActivity.this.m62261v5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.imagecompare.ImageCompareActivity$d */
    public class C16076d implements ImageSelectedAdapter.InterfaceC16081c {
        public C16076d() {
        }

        @Override // com.chaoxing.mobile.imagecompare.ImageSelectedAdapter.InterfaceC16081c
        /* renamed from: a */
        public int mo62263a() {
            return ImageCompareActivity.this.f57536i.m62277d();
        }

        @Override // com.chaoxing.mobile.imagecompare.ImageSelectedAdapter.InterfaceC16081c
        /* renamed from: b */
        public void mo62264b(int position, ImageItem item) {
            item.setPosition(position);
            if (item.isSelected()) {
                if (item == ImageCompareActivity.this.f57536i.m62275b()) {
                    ImageCompareActivity.this.f57536i.m62278e(null);
                    ImageCompareActivity imageCompareActivity = ImageCompareActivity.this;
                    imageCompareActivity.m62259t5(imageCompareActivity.m62255l5(1));
                    ImageCompareActivity imageCompareActivity2 = ImageCompareActivity.this;
                    imageCompareActivity2.m62254j5(imageCompareActivity2.f57529b, ImageCompareActivity.this.f57530c);
                    return;
                }
                if (item == ImageCompareActivity.this.f57536i.m62276c()) {
                    ImageCompareActivity.this.f57536i.m62279f(null);
                    ImageCompareActivity imageCompareActivity3 = ImageCompareActivity.this;
                    imageCompareActivity3.m62259t5(imageCompareActivity3.m62255l5(2));
                    ImageCompareActivity imageCompareActivity4 = ImageCompareActivity.this;
                    imageCompareActivity4.m62254j5(imageCompareActivity4.f57531d, ImageCompareActivity.this.f57532e);
                    return;
                }
                return;
            }
            if (ImageCompareActivity.this.f57536i.m62275b() == null) {
                ImageCompareActivity.this.f57536i.m62278e(item);
                ImageCompareActivity imageCompareActivity5 = ImageCompareActivity.this;
                imageCompareActivity5.m62259t5(imageCompareActivity5.m62257q5(item, 1));
                ImageCompareActivity imageCompareActivity6 = ImageCompareActivity.this;
                imageCompareActivity6.m62262x5(item, imageCompareActivity6.f57529b, ImageCompareActivity.this.f57530c);
                return;
            }
            if (ImageCompareActivity.this.f57536i.m62276c() == null) {
                ImageCompareActivity.this.f57536i.m62279f(item);
                ImageCompareActivity imageCompareActivity7 = ImageCompareActivity.this;
                imageCompareActivity7.m62259t5(imageCompareActivity7.m62257q5(item, 2));
                ImageCompareActivity imageCompareActivity8 = ImageCompareActivity.this;
                imageCompareActivity8.m62262x5(item, imageCompareActivity8.f57531d, ImageCompareActivity.this.f57532e);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.imagecompare.ImageCompareActivity$e */
    public class C16077e implements Observer<List<Object>> {
        public C16077e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> objects) {
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = objects.iterator();
            while (it.hasNext()) {
                String previewUrl = ((CloudDiskFile1) it.next()).getPreviewUrl();
                ImageItem imageItem = new ImageItem();
                imageItem.setImageUrl(previewUrl);
                arrayList.add(imageItem);
            }
            ImageCompareActivity.this.m62253w5(arrayList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.imagecompare.ImageCompareActivity$f */
    public class C16078f implements Observer<List<ImageItem>> {
        public C16078f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ImageItem> images) {
            ImageCompareActivity.this.m62253w5(images);
        }
    }

    /* renamed from: j5 */
    public final void m62254j5(ImageView ivItem, TextView tvItem) {
        ivItem.setImageResource(0);
        ivItem.setVisibility(8);
        tvItem.setVisibility(0);
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.top_bar);
        this.f57528a = cToolbar;
        cToolbar.getLeftAction().setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.media_img_back, 0, 0, 0);
        this.f57528a.getRightAction2().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_image_add, 0);
        this.f57528a.getBottomLine().setVisibility(8);
        this.f57528a.getRightAction2().setVisibility(0);
        this.f57528a.setOnActionClickListener(this.f57541n);
        this.f57529b = (ImageView) findViewById(C8207R.id.iv_item1);
        this.f57530c = (TextView) findViewById(C8207R.id.tv_item1);
        this.f57531d = (ImageView) findViewById(C8207R.id.iv_item2);
        this.f57532e = (TextView) findViewById(C8207R.id.tv_item2);
        this.f57529b.setOnClickListener(this.f57540m);
        this.f57531d.setOnClickListener(this.f57540m);
        RecyclerView recyclerView = (RecyclerView) findViewById(C8207R.id.rv_images);
        this.f57533f = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
        ScreenCastImageController screenCastImageController = (ScreenCastImageController) findViewById(C8207R.id.screen_control);
        this.f57535h = screenCastImageController;
        screenCastImageController.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w5 */
    public void m62253w5(List<ImageItem> selectedList) {
        if (selectedList == null || selectedList.isEmpty()) {
            return;
        }
        this.f57536i.m62274a().addAll(selectedList);
        this.f57534g.notifyDataSetChanged();
    }

    /* renamed from: l5 */
    public final HashMap<String, Object> m62255l5(int position) {
        HashMap<String, Object> map = new HashMap<>();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("position", position);
            jSONObject2.put("cmd", "cancleOneImageCompare");
            jSONObject2.put("content", jSONObject);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        map.put("data", jSONObject2.toString());
        return map;
    }

    /* renamed from: n5 */
    public final HashMap<String, Object> m62256n5(ImageItem imageItem, int position) {
        HashMap<String, Object> map = new HashMap<>();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("position", position);
            if (imageItem != null) {
                jSONObject.put("imageSrcUrl", imageItem.getImageUrl());
            }
            jSONObject2.put("cmd", "closeImageCompareScreen");
            jSONObject2.put("content", jSONObject);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        map.put("data", jSONObject2.toString());
        return map;
    }

    /* renamed from: q5 */
    public final HashMap<String, Object> m62257q5(ImageItem imageItem, int position) {
        HashMap<String, Object> map = new HashMap<>();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("position", position);
            jSONObject.put("imageSrcUrl", imageItem.getImageUrl());
            jSONObject2.put("cmd", "openImageCompareScreen");
            jSONObject2.put("content", jSONObject);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        map.put("data", jSONObject2.toString());
        return map;
    }

    /* renamed from: s5 */
    public final void m62258s5(int position) {
        if (this.f57536i.m62276c() == null && this.f57536i.m62275b() == null) {
            return;
        }
        ImageItem imageItemM62275b = position == 0 ? this.f57536i.m62275b() : this.f57536i.m62276c();
        if (C33960f.m137127c(imageItemM62275b.getImageUrl())) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ImageItem> it = this.f57536i.m62274a().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getImageUrl());
        }
        TopicImageViewerActivity.m60134F5(this, arrayList, imageItemM62275b.getPosition(), true, false);
    }

    /* renamed from: v5 */
    public final void m62261v5() {
        if (this.f57537j == null) {
            this.f57537j = C33359a.m135194c().m135197d(this, 65328, 65329, this.f57542o);
        }
        this.f57537j.m135200g(this.f57528a);
    }

    private void initData() {
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("imageList");
        ArrayList<ImageItem> arrayListM62274a = this.f57536i.m62274a();
        if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
            arrayListM62274a.addAll(parcelableArrayListExtra);
            for (int i11 = 0; i11 < arrayListM62274a.size(); i11++) {
                arrayListM62274a.get(i11).setPosition(i11);
            }
            arrayListM62274a.get(0).setSelected(true);
            this.f57536i.m62278e(arrayListM62274a.get(0));
            m62259t5(m62257q5(arrayListM62274a.get(0), 1));
            m62262x5(arrayListM62274a.get(0), this.f57529b, this.f57530c);
            if (arrayListM62274a.size() > 1) {
                arrayListM62274a.get(1).setSelected(true);
                this.f57536i.m62279f(arrayListM62274a.get(1));
                m62262x5(arrayListM62274a.get(1), this.f57531d, this.f57532e);
                m62259t5(m62257q5(arrayListM62274a.get(1), 2));
            }
        }
        ImageSelectedAdapter imageSelectedAdapter = new ImageSelectedAdapter(this, arrayListM62274a);
        this.f57534g = imageSelectedAdapter;
        imageSelectedAdapter.m62268o(new C16076d());
        this.f57533f.setAdapter(this.f57534g);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        C33359a c33359a = this.f57537j;
        if (c33359a != null) {
            c33359a.m135198e(this, requestCode, resultCode, data).observe(this, new C16078f());
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        m62259t5(m62256n5(null, 1));
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        C8163b.m31317j(getWindow(), -16777216, false);
        setContentView(C8207R.layout.layout_image_compare);
        this.f57536i = (ImageCompareViewModel) new ViewModelProvider(this).get(ImageCompareViewModel.class);
        this.f57538k = true;
        initView();
        initData();
        m62260u5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus && this.f57538k) {
            m62261v5();
            this.f57538k = false;
        }
    }

    /* renamed from: t5 */
    public final void m62259t5(HashMap<String, Object> imageCmd) {
        ClassCastScreenManager.m101093h().m101120Y(imageCmd);
    }

    /* renamed from: u5 */
    public final void m62260u5() {
        if (ClassCastScreenManager.m101093h().m101129m() == 1) {
            this.f57535h.setCompare(true);
            this.f57535h.m101389h();
            this.f57535h.setOnOptionListener(this.f57539l);
            this.f57535h.setVisibility(0);
        }
    }

    /* renamed from: x5 */
    public final void m62262x5(ImageItem item, ImageView imageView, TextView tvItem) {
        String imageUrl;
        String imageUrl2 = item.getImageUrl();
        if (!imageUrl2.startsWith("http://") && !imageUrl2.startsWith("https://")) {
            if (item.getImageUrl().startsWith("file://")) {
                imageUrl = item.getImageUrl();
            } else {
                imageUrl = "file://" + item.getImageUrl();
            }
            imageUrl2 = imageUrl;
        }
        C26119y.m106942q(this, imageUrl2, imageView, C8207R.drawable.bg_img_default);
        imageView.setVisibility(0);
        tvItem.setVisibility(8);
    }
}
