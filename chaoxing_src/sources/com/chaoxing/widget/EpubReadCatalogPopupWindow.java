package com.chaoxing.widget;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.chaoxing.widget.EpubSelectBar;
import com.chaoxing.widget.GestureViewFlipper;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EpubReadCatalogPopupWindow extends PopupWindow {
    private View dividerLineView;
    private GestureViewFlipper gvfCatalogs;
    private ImageButton ibtnBack;
    private LinearLayout llContainer;
    private C23512e mBookReaderInfo;
    private Context mContext;
    private GestureViewFlipper.OnViewFlipperPageChangeListener pageChangedListener;
    private InterfaceC23517j readerListener;
    private View root;
    private EpubSelectBar selectBar;
    private EpubSelectBar.SelectedViewOnClickListener selectedViewOnClickListener;

    public EpubReadCatalogPopupWindow(Context context, int layoutId) {
        this(context, layoutId, -1, -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"WrongViewCast"})
    public EpubReadCatalogPopupWindow(Context context, int layoutId, int width, int height) {
        super(context);
        this.selectedViewOnClickListener = new EpubSelectBar.SelectedViewOnClickListener() { // from class: com.chaoxing.widget.EpubReadCatalogPopupWindow.3
            @Override // com.chaoxing.widget.EpubSelectBar.SelectedViewOnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                EpubReadCatalogPopupWindow.this.gvfCatalogs.setCurrentItem(((Integer) view.getTag()).intValue(), true);
                NBSActionInstrumentation.onClickEventExit();
            }

            @Override // com.chaoxing.widget.EpubSelectBar.SelectedViewOnClickListener
            public void moveAnimationOver() {
            }
        };
        this.pageChangedListener = new GestureViewFlipper.OnViewFlipperPageChangeListener() { // from class: com.chaoxing.widget.EpubReadCatalogPopupWindow.4
            @Override // com.chaoxing.widget.GestureViewFlipper.OnViewFlipperPageChangeListener
            public void onPageSelected(int position) {
                EpubReadCatalogPopupWindow.this.selectBar.changeSelectedView(position);
            }
        };
        this.mContext = context;
        InterfaceC23517j interfaceC23517j = (InterfaceC23517j) context;
        this.readerListener = interfaceC23517j;
        this.mBookReaderInfo = interfaceC23517j.m94802b();
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(layoutId, (ViewGroup) null);
        this.root = viewInflate;
        setContentView(viewInflate);
        setFocusable(true);
        setClippingEnabled(true);
        setBackgroundDrawable(new ColorDrawable(0));
        setOutsideTouchable(true);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.gvfCatalogs = (GestureViewFlipper) this.root.findViewById(C25727R.id.gvf_read_catalog_lists);
        this.llContainer = (LinearLayout) this.root.findViewById(C25727R.id.llContainer);
        this.ibtnBack = (ImageButton) this.root.findViewById(C25727R.id.ibtn_read_catalog_back);
        this.selectBar = (EpubSelectBar) this.root.findViewById(C25727R.id.read_catalog_select_bar);
        this.dividerLineView = this.root.findViewById(C25727R.id.dividerLineView);
        this.selectBar.setSelectedViewOnClickListener(this.selectedViewOnClickListener);
        this.selectBar.setSelectedDrawable(new ColorDrawable(this.mContext.getResources().getColor(C25727R.color.epub_seekbar_blue)));
        this.gvfCatalogs.setPageChangeListener(this.pageChangedListener);
        this.ibtnBack.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.widget.EpubReadCatalogPopupWindow.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                EpubReadCatalogPopupWindow.this.dismiss();
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        this.llContainer.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.widget.EpubReadCatalogPopupWindow.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                EpubReadCatalogPopupWindow.this.dismiss();
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        setWidth((displayMetrics.widthPixels * 5) / 6);
        setHeight(displayMetrics.heightPixels);
        changeTheme();
    }

    public void addCatalogView(View v11, String title) {
        this.gvfCatalogs.addView(v11);
    }

    public void changeTheme() {
        if (this.mContext.getResources().getColor(C25727R.color.color_f5f6f8) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.root.setBackgroundResource(C25727R.drawable.reader_toolbar_bottom_bg);
            this.dividerLineView.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.divider_line_color));
            return;
        }
        if (this.mContext.getResources().getColor(C25727R.color.epub_black_bg_color) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.root.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.epub_black_bg_color));
            this.dividerLineView.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.listView_night_divider_color));
        } else if (this.mContext.getResources().getColor(C25727R.color.color_faf3e3) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.root.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.yellow_f8f4ec));
            this.dividerLineView.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.divider_line_color));
        } else if (this.mContext.getResources().getColor(C25727R.color.color_add0b2) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.root.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.green_cbe9cf));
            this.dividerLineView.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.divider_line_color));
        }
    }

    public void hiddenBtnBack() {
        this.ibtnBack.setVisibility(8);
    }

    public void removeAllViews() {
        this.gvfCatalogs.removeAllViews();
    }

    public void showBtnBack() {
        this.ibtnBack.setVisibility(0);
    }

    public void changeStyle() {
        changeTheme();
        WindowManager.LayoutParams attributes = ((Activity) this.mContext).getWindow().getAttributes();
        attributes.alpha = 0.5f;
        attributes.height = -1;
        ((Activity) this.mContext).getWindow().setAttributes(attributes);
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        super.dismiss();
        WindowManager.LayoutParams attributes = ((Activity) this.mContext).getWindow().getAttributes();
        attributes.alpha = 1.0f;
        attributes.height = -1;
        ((Activity) this.mContext).getWindow().setAttributes(attributes);
    }
}
