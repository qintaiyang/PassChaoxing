package com.chaoxing.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.widget.GestureViewFlipper;
import com.chaoxing.widget.SelectBar;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ReadCatalogPopupWindow extends PopupWindow {
    private GestureViewFlipper gvfCatalogs;
    private ImageButton ibtnBack;
    private Context mContext;
    private Handler mHandler;
    private RelativeLayout mRlContainer;
    private RelativeLayout mRlContent;
    private GestureViewFlipper.OnViewFlipperPageChangeListener pageChangedListener;
    private SelectBar selectBar;
    private SelectBar.SelectedViewOnClickListener selectedViewOnClickListener;

    public ReadCatalogPopupWindow(Context context, int layoutId) {
        this(context, layoutId, -1, -1);
    }

    public ReadCatalogPopupWindow(Context context, int layoutId, int width, int height) {
        super(context);
        this.selectedViewOnClickListener = new SelectBar.SelectedViewOnClickListener() { // from class: com.chaoxing.widget.ReadCatalogPopupWindow.4
            @Override // com.chaoxing.widget.SelectBar.SelectedViewOnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                ReadCatalogPopupWindow.this.gvfCatalogs.setCurrentItem(((Integer) view.getTag()).intValue(), true);
                NBSActionInstrumentation.onClickEventExit();
            }

            @Override // com.chaoxing.widget.SelectBar.SelectedViewOnClickListener
            public void moveAnimationOver() {
            }
        };
        this.pageChangedListener = new GestureViewFlipper.OnViewFlipperPageChangeListener() { // from class: com.chaoxing.widget.ReadCatalogPopupWindow.5
            @Override // com.chaoxing.widget.GestureViewFlipper.OnViewFlipperPageChangeListener
            public void onPageSelected(int position) {
                ReadCatalogPopupWindow.this.selectBar.changeSelectedView(position);
            }
        };
        this.mContext = context;
        this.mHandler = new Handler();
        ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(layoutId, (ViewGroup) null);
        setContentView(viewGroup);
        setWidth(width);
        setHeight(height);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(0));
        setOutsideTouchable(true);
        this.mRlContent = (RelativeLayout) viewGroup.findViewById(C25727R.id.rlContent);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int iM23592a = ((int) (((double) (((float) displayMetrics.widthPixels) / displayMetrics.density)) + 0.5d)) > 480 ? (int) C6514d.m23592a(context, 480.0f) : -1;
        ViewGroup.LayoutParams layoutParams = this.mRlContent.getLayoutParams();
        layoutParams.width = iM23592a;
        layoutParams.height = -1;
        this.mRlContent.setLayoutParams(layoutParams);
        if (iM23592a != -1) {
            this.mRlContent.setPadding(0, 0, (int) C6514d.m23592a(context, 20.0f), 0);
        }
        RelativeLayout relativeLayout = (RelativeLayout) viewGroup.findViewById(C25727R.id.rlContainer);
        this.mRlContainer = relativeLayout;
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.widget.ReadCatalogPopupWindow.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) throws Resources.NotFoundException {
                NBSActionInstrumentation.onClickEventEnter(v11);
                ReadCatalogPopupWindow.this.dismissInAnimation();
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        this.gvfCatalogs = (GestureViewFlipper) viewGroup.findViewById(C25727R.id.gvf_read_catalog_lists);
        this.ibtnBack = (ImageButton) viewGroup.findViewById(C25727R.id.ibtn_read_catalog_back);
        SelectBar selectBar = (SelectBar) viewGroup.findViewById(C25727R.id.read_catalog_select_bar);
        this.selectBar = selectBar;
        selectBar.setSelectedViewOnClickListener(this.selectedViewOnClickListener);
        this.selectBar.setSelectedDrawable(new ColorDrawable(Color.rgb(14, 111, 231)));
        this.gvfCatalogs.setPageChangeListener(this.pageChangedListener);
        this.ibtnBack.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.widget.ReadCatalogPopupWindow.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) throws Resources.NotFoundException {
                NBSActionInstrumentation.onClickEventEnter(v11);
                ReadCatalogPopupWindow.this.dismissInAnimation();
                NBSActionInstrumentation.onClickEventExit();
            }
        });
    }

    public void addCatalogView(View v11, String title) {
        this.gvfCatalogs.addView(v11);
    }

    public void dismissInAnimation() throws Resources.NotFoundException {
        if (this.mRlContainer == null || this.mRlContent == null) {
            return;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.mContext, R.anim.fade_out);
        animationLoadAnimation.setFillEnabled(true);
        animationLoadAnimation.setFillAfter(true);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this.mContext, C25727R.anim.slide_out_left);
        animationLoadAnimation2.setFillEnabled(true);
        animationLoadAnimation2.setFillAfter(true);
        animationLoadAnimation2.setAnimationListener(new Animation.AnimationListener() { // from class: com.chaoxing.widget.ReadCatalogPopupWindow.3
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                ReadCatalogPopupWindow.this.mHandler.postDelayed(new Runnable() { // from class: com.chaoxing.widget.ReadCatalogPopupWindow.3.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        ReadCatalogPopupWindow.this.dismiss();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }, 50L);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
        this.mRlContent.startAnimation(animationLoadAnimation2);
        this.mRlContainer.startAnimation(animationLoadAnimation);
    }

    public void hiddenBtnBack() {
        this.ibtnBack.setVisibility(8);
    }

    public void showBtnBack() {
        this.ibtnBack.setVisibility(0);
    }

    public void startInAnimation() {
        RelativeLayout relativeLayout = this.mRlContainer;
        if (relativeLayout == null || this.mRlContent == null) {
            return;
        }
        relativeLayout.startAnimation(AnimationUtils.loadAnimation(this.mContext, R.anim.fade_in));
        this.mRlContent.startAnimation(AnimationUtils.loadAnimation(this.mContext, C25727R.anim.slide_in_left));
    }
}
