package com.umeng.socialize.view;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.socialize.bean.PlatformName;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.common.ResContainer;
import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.SocializeUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class BaseDialog extends Dialog {

    /* renamed from: R */
    public final ResContainer f120890R;
    public Activity mActivity;
    public View mContent;
    public Context mContext;
    public int mFlag;
    public Handler mHandler;
    public SHARE_MEDIA mPlatform;
    public View mProgressbar;
    public Bundle mValues;
    public String mWaitUrl;
    public WebView mWebView;
    public TextView titleMidTv;

    public abstract void setClient(WebView webView);

    public void initViews() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setOwnerActivity(this.mActivity);
        LayoutInflater layoutInflater = (LayoutInflater) this.mActivity.getSystemService("layout_inflater");
        int iLayout = this.f120890R.layout("umeng_socialize_oauth_dialog");
        int iM127108id = this.f120890R.m127108id("umeng_socialize_follow");
        String str = null;
        View viewInflate = layoutInflater.inflate(iLayout, (ViewGroup) null);
        this.mContent = viewInflate;
        final View viewFindViewById = viewInflate.findViewById(iM127108id);
        viewFindViewById.setVisibility(8);
        int iM127108id2 = this.f120890R.m127108id("progress_bar_parent");
        int iM127108id3 = this.f120890R.m127108id("umeng_back");
        int iM127108id4 = this.f120890R.m127108id("umeng_share_btn");
        int iM127108id5 = this.f120890R.m127108id("umeng_title");
        int iM127108id6 = this.f120890R.m127108id("umeng_socialize_titlebar");
        View viewFindViewById2 = this.mContent.findViewById(iM127108id2);
        this.mProgressbar = viewFindViewById2;
        viewFindViewById2.setVisibility(0);
        ((RelativeLayout) this.mContent.findViewById(iM127108id3)).setOnClickListener(new View.OnClickListener() { // from class: com.umeng.socialize.view.BaseDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                BaseDialog.this.dismiss();
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        this.mContent.findViewById(iM127108id4).setVisibility(8);
        this.titleMidTv = (TextView) this.mContent.findViewById(iM127108id5);
        if (this.mPlatform.toString().equals("SINA")) {
            str = PlatformName.SINA;
        } else if (this.mPlatform.toString().equals("DOUBAN")) {
            str = PlatformName.DOUBAN;
        }
        this.titleMidTv.setText("授权" + str);
        setUpWebView();
        final View viewFindViewById3 = this.mContent.findViewById(iM127108id6);
        final int iDip2Px = SocializeUtils.dip2Px(this.mContext, 200.0f);
        FrameLayout frameLayout = new FrameLayout(this.mContext) { // from class: com.umeng.socialize.view.BaseDialog.3
            /* renamed from: a */
            private void m127192a(final View view, final View view2, int i11, int i12) {
                if (view2.getVisibility() == 0 && i12 < i11) {
                    BaseDialog.this.mHandler.post(new Runnable() { // from class: com.umeng.socialize.view.BaseDialog.3.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            view2.setVisibility(8);
                            if (view.getVisibility() == 0) {
                                view.setVisibility(8);
                            }
                            requestLayout();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                } else if (view2.getVisibility() != 0 && i12 >= i11) {
                    BaseDialog.this.mHandler.post(new Runnable() { // from class: com.umeng.socialize.view.BaseDialog.3.2
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            view2.setVisibility(0);
                            requestLayout();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                }
            }

            @Override // android.view.View
            public void onSizeChanged(int i11, int i12, int i13, int i14) {
                super.onSizeChanged(i11, i12, i13, i14);
                if (!SocializeUtils.isFloatWindowStyle(BaseDialog.this.mContext)) {
                    m127192a(viewFindViewById, viewFindViewById3, iDip2Px, i12);
                }
            }
        };
        frameLayout.addView(this.mContent, -1, -1);
        setContentView(frameLayout);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        if (SocializeUtils.isFloatWindowStyle(this.mContext)) {
            int[] floatWindowSize = SocializeUtils.getFloatWindowSize(this.mContext);
            attributes.width = floatWindowSize[0];
            attributes.height = floatWindowSize[1];
        } else {
            attributes.height = -1;
            attributes.width = -1;
        }
        attributes.gravity = 17;
    }

    public void releaseWebView() {
        try {
            ((ViewGroup) this.mWebView.getParent()).removeView(this.mWebView);
        } catch (Exception unused) {
        }
        try {
            this.mWebView.removeAllViews();
        } catch (Exception unused2) {
        }
        this.mWebView = null;
    }

    public boolean setUpWebView() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        WebView webView = (WebView) this.mContent.findViewById(this.f120890R.m127108id("webView"));
        this.mWebView = webView;
        setClient(webView);
        this.mWebView.requestFocusFromTouch();
        this.mWebView.setVerticalScrollBarEnabled(false);
        this.mWebView.setHorizontalScrollBarEnabled(false);
        this.mWebView.setScrollBarStyle(0);
        this.mWebView.getSettings().setCacheMode(2);
        this.mWebView.setBackgroundColor(-1);
        WebSettings settings = this.mWebView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setAllowFileAccess(false);
        settings.setSavePassword(false);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setDatabaseEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setGeolocationEnabled(true);
        try {
            Method declaredMethod = WebSettings.class.getDeclaredMethod("setDisplayZoomControls", Boolean.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(settings, Boolean.FALSE);
        } catch (Exception e11) {
            SLog.error(e11);
        }
        try {
            this.mWebView.removeJavascriptInterface("searchBoxJavaBridge_");
            this.mWebView.removeJavascriptInterface("accessibility");
            this.mWebView.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable unused) {
        }
        return true;
    }

    public void setWaitUrl(String str) {
        this.mWaitUrl = str;
    }

    public BaseDialog(Activity activity, SHARE_MEDIA share_media) {
        super(activity, ResContainer.get(activity).style("umeng_socialize_popup_dialog"));
        this.mFlag = 0;
        this.mWaitUrl = "error";
        this.mHandler = new Handler() { // from class: com.umeng.socialize.view.BaseDialog.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                View view;
                NBSRunnableInstrumentation.preRunMethod(this);
                super.handleMessage(message);
                if (message.what == 1 && (view = BaseDialog.this.mProgressbar) != null) {
                    view.setVisibility(8);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        Context applicationContext = activity.getApplicationContext();
        this.mContext = applicationContext;
        this.f120890R = ResContainer.get(applicationContext);
        this.mActivity = activity;
        this.mPlatform = share_media;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        return super.onKeyDown(i11, keyEvent);
    }

    public void removeJavascriptInterface(WebView webView) {
    }
}
