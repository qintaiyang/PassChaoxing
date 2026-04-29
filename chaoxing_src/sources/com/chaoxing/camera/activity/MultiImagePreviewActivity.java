package com.chaoxing.camera.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.camera.C6738R;
import com.chaoxing.camera.activity.ImageSelectedAdapter;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MultiImagePreviewActivity extends BaseActivity {
    private CToolbar cToolbar;
    private ImageSelectedAdapter imageAdapter;
    private ImageView mIvImage;
    private TextView mTvConfirm;
    private TextView mTvTips;
    private RecyclerView rvImages;
    private ArrayList<Uri> mImageList = new ArrayList<>();
    private int mCurrentItem = -1;
    private View.OnClickListener mOnClickListener = new View.OnClickListener() { // from class: com.chaoxing.camera.activity.MultiImagePreviewActivity.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (view.getId() == C6738R.id.tv_confirm) {
                Intent intent = new Intent();
                intent.putParcelableArrayListExtra("images", MultiImagePreviewActivity.this.mImageList);
                MultiImagePreviewActivity.this.setResult(-1, intent);
                MultiImagePreviewActivity.this.finish();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    };
    private CToolbar.InterfaceC8173c mActionClickListener = new CToolbar.InterfaceC8173c() { // from class: com.chaoxing.camera.activity.MultiImagePreviewActivity.2
        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                MultiImagePreviewActivity.this.onBackPressed();
            } else if (view == cToolbar.getRightAction()) {
                MultiImagePreviewActivity.this.deleteImages();
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteImages() {
        if (this.mImageList.isEmpty()) {
            return;
        }
        int i11 = this.mCurrentItem;
        if (i11 != -1) {
            this.mImageList.remove(i11);
        }
        if (this.mImageList.isEmpty()) {
            this.mIvImage.setVisibility(8);
            this.mTvTips.setVisibility(0);
            this.cToolbar.getRightAction().setVisibility(8);
            this.cToolbar.getTitleView().setVisibility(8);
            Intent intent = new Intent();
            intent.putParcelableArrayListExtra("images", this.mImageList);
            setResult(-1, intent);
            finish();
            return;
        }
        if (this.mCurrentItem == this.mImageList.size()) {
            this.mCurrentItem--;
        }
        this.imageAdapter.setItemSelect(this.mCurrentItem);
        this.cToolbar.setTitle((this.mCurrentItem + 1) + "/" + this.mImageList.size());
        ComponentCallbacks2C5403c.m17357H(this).mo17509k(this.mImageList.get(0)).m17547m1(this.mIvImage);
        this.mIvImage.setVisibility(0);
        this.mTvTips.setVisibility(8);
        this.cToolbar.getRightAction().setVisibility(0);
        this.cToolbar.getTitleView().setVisibility(0);
        this.imageAdapter.notifyDataSetChanged();
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C6738R.id.top_bar);
        this.cToolbar = cToolbar;
        cToolbar.getLeftAction().setActionIcon(this.cToolbar.getIconDarkArrowLeft());
        this.cToolbar.getBottomLine().setVisibility(8);
        this.cToolbar.getRightAction().setActionIcon(C6738R.drawable.study_jcamera_icon_delete);
        this.cToolbar.setOnActionClickListener(this.mActionClickListener);
        this.cToolbar.getTitleView().setTextColor(ContextCompat.getColor(this, C6738R.color.study_jcamera_white));
        this.mIvImage = (ImageView) findViewById(C6738R.id.iv_image);
        TextView textView = (TextView) findViewById(C6738R.id.tv_tips);
        this.mTvTips = textView;
        textView.setVisibility(8);
        TextView textView2 = (TextView) findViewById(C6738R.id.tv_confirm);
        this.mTvConfirm = textView2;
        textView2.setOnClickListener(this.mOnClickListener);
        RecyclerView recyclerView = (RecyclerView) findViewById(C6738R.id.rv_images);
        this.rvImages = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("images", this.mImageList);
        setResult(0, intent);
        super.onBackPressed();
    }

    private void initData() {
        ArrayList parcelableArrayList;
        Bundle extras = getIntent().getExtras();
        if (extras != null && (parcelableArrayList = extras.getParcelableArrayList("images")) != null) {
            this.mImageList.clear();
            this.mImageList.addAll(parcelableArrayList);
        }
        ImageSelectedAdapter imageSelectedAdapter = new ImageSelectedAdapter(this, this.mImageList);
        this.imageAdapter = imageSelectedAdapter;
        this.rvImages.setAdapter(imageSelectedAdapter);
        this.imageAdapter.setItemSelect(0);
        this.mCurrentItem = 0;
        this.cToolbar.setTitle("1/" + this.mImageList.size());
        ComponentCallbacks2C5403c.m17357H(this).mo17509k(this.mImageList.get(0)).m17547m1(this.mIvImage);
        this.imageAdapter.setItemListener(new ImageSelectedAdapter.ItemListener() { // from class: com.chaoxing.camera.activity.MultiImagePreviewActivity.3
            @Override // com.chaoxing.camera.activity.ImageSelectedAdapter.ItemListener
            public void onItemClick(int i11, Uri uri) {
                MultiImagePreviewActivity.this.mCurrentItem = i11;
                MultiImagePreviewActivity.this.imageAdapter.setItemSelect(i11);
                MultiImagePreviewActivity.this.cToolbar.setTitle((i11 + 1) + "/" + MultiImagePreviewActivity.this.mImageList.size());
                ComponentCallbacks2C5403c.m17357H(MultiImagePreviewActivity.this).mo17509k(uri).m17547m1(MultiImagePreviewActivity.this.mIvImage);
            }
        });
    }

    private void setSystemUI() {
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(67108864);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(520093696);
        window.getDecorView().setSystemUiVisibility(1792);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C6738R.layout.study_jcamera_layout_image_prview);
        setSystemUI();
        initView();
        initData();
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
}
