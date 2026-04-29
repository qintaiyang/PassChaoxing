package cn.fly.verify.login.impl.cmcc;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import cn.fly.tools.utils.ReflectHelper;
import cn.fly.tools.utils.ResHelper;
import cn.fly.verify.AbstractC3570d;
import cn.fly.verify.C3558ab;
import cn.fly.verify.C3563ag;
import cn.fly.verify.C3565ai;
import cn.fly.verify.C3579e;
import cn.fly.verify.C3583i;
import cn.fly.verify.C3585k;
import cn.fly.verify.C3596u;
import cn.fly.verify.C3634v;
import cn.fly.verify.C3636x;
import cn.fly.verify.EnumC3588m;
import cn.fly.verify.InterfaceC3637y;
import cn.fly.verify.OAuthPageEventCallback;
import cn.fly.verify.PageCallback;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.datatype.C3576d;
import cn.fly.verify.datatype.VerifyResult;
import cn.fly.verify.p088ui.component.CommonProgressDialog;
import cn.fly.verify.p088ui.component.OneKeyLoginLayout;
import cn.fly.verify.util.C3623l;
import com.chaoxing.mobile.resource.p246ui.CourseQrCodeActivity;
import com.cmic.gen.sdk.auth.GenTokenListener;
import com.cmic.gen.sdk.view.GenLoginAuthActivity;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CmccOAuthProxyActivity extends GenLoginAuthActivity implements InterfaceC3637y {
    private static final String TAG = "CmccOAuthProxyActivity";
    private static CmccOAuthProxyActivity instance;
    private AbstractC3570d<VerifyResult> callback;
    private ImageButton closeBtn;
    private ViewGroup contentView;
    private String fakeNum;
    private C3596u logRecorder;
    private TextView numberTv;
    private OneKeyLoginLayout oneKeyLoginLayout;
    private RelativeLayout parentLoginRl;
    private CheckBox privacyCb;
    private C3563ag settings;
    private OAuthPageEventCallback.OAuthPageEventWrapper wrapper;
    private boolean restoreCheckboxState = false;
    private final GenTokenListener listener = new GenTokenListener() { // from class: cn.fly.verify.login.impl.cmcc.CmccOAuthProxyActivity.1
        /* JADX WARN: Code restructure failed: missing block: B:10:0x0042, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
        
            r5.f6637a.reduceLoginCount();
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x00ae, code lost:
        
            if (cn.fly.verify.C3583i.m8849a().m8875m() != false) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0039, code lost:
        
            if (cn.fly.verify.C3583i.m8849a().m8876n() != false) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x003b, code lost:
        
            cn.fly.verify.C3558ab.m8390d().mo8396b();
         */
        @Override // com.cmic.gen.sdk.auth.GenTokenListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onGetTokenComplete(int i11, JSONObject jSONObject) {
            try {
                C3634v.m9147a("new listener onGetTokenComplete: " + jSONObject.toString());
                C3576d c3576d = new C3576d(i11, jSONObject);
                if (c3576d.m8813c() == 200020) {
                    return;
                }
                if (c3576d.m8813c() != 200060) {
                    String strM8811b = c3576d.m8811b();
                    C3579e.m8824b(0);
                    String strM8758a = C3565ai.m8758a(C3558ab.m8390d().f6793b, C3558ab.m8390d().f6795d, C3558ab.m8390d().f6796e, C3558ab.m8390d().f6797f);
                    if (!c3576d.m8810a() || TextUtils.isEmpty(strM8758a)) {
                        CmccOAuthProxyActivity.this.callback.mo8402a(new VerifyException(c3576d.m8813c(), jSONObject.toString()));
                    } else {
                        CmccOAuthProxyActivity.this.callback.mo8403a((AbstractC3570d) new VerifyResult(strM8811b, strM8758a, C3558ab.m8390d().f6800i));
                    }
                }
            } catch (Throwable th2) {
                C3634v.m9149a(th2, "CMCC onGetTokenComplete error");
                CmccOAuthProxyActivity.this.callback.mo8402a(new VerifyException(EnumC3588m.INNER_OTHER_EXCEPTION_ERR.m8920a(), C3623l.m9082a(th2)));
            }
        }
    };

    @Override // com.cmic.gen.sdk.view.GenLoginAuthActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        JniLib.m107279cV(CmccOAuthProxyActivity.class, this, bundle, 1);
    }

    @Override // com.cmic.gen.sdk.view.GenLoginAuthActivity, android.app.Activity
    public void onDestroy() {
        OAuthPageEventCallback.PageClosedCallback pageClosedCallback;
        instance = null;
        C3583i.m8849a().m8857a(true);
        C3583i.m8849a().m8860b(false);
        CommonProgressDialog.dismissProgressDialog();
        super.onDestroy();
        OneKeyLoginLayout oneKeyLoginLayout = this.oneKeyLoginLayout;
        if (oneKeyLoginLayout != null && oneKeyLoginLayout.getLoginAdapter() != null) {
            this.oneKeyLoginLayout.getLoginAdapter().onDestroy();
        }
        C3585k.m8878a().m8891g();
        OAuthPageEventCallback.OAuthPageEventWrapper oAuthPageEventWrapper = this.wrapper;
        if (oAuthPageEventWrapper == null || (pageClosedCallback = oAuthPageEventWrapper.pageclosed) == null) {
            return;
        }
        try {
            pageClosedCallback.handle();
        } catch (Throwable th2) {
            C3634v.m9149a(th2, "pageclosed ==> User Code error");
        }
    }

    private void addView() {
        OneKeyLoginLayout oneKeyLoginLayout = new OneKeyLoginLayout(this, C3558ab.m8390d().f6800i, this);
        this.oneKeyLoginLayout = oneKeyLoginLayout;
        setContentView(oneKeyLoginLayout);
        ViewGroup viewGroup = (ViewGroup) ((ViewGroup) getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        this.contentView = viewGroup;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this);
        }
    }

    private static List<View> getChild(View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                View childAt = viewGroup.getChildAt(i11);
                arrayList.add(childAt);
                arrayList.addAll(getChild(childAt));
            }
        }
        return arrayList;
    }

    public static CmccOAuthProxyActivity getInstance() {
        return instance;
    }

    @SuppressLint({"ResourceType"})
    private void initView() {
        ViewGroup viewGroup = this.contentView;
        if (viewGroup != null) {
            for (View view : getChild(viewGroup)) {
                if (view instanceof CheckBox) {
                    this.privacyCb = (CheckBox) view;
                }
            }
            this.parentLoginRl = (RelativeLayout) this.contentView.findViewById(17476);
            this.closeBtn = (ImageButton) this.contentView.findViewById(26214);
            this.numberTv = (TextView) this.contentView.findViewById(CourseQrCodeActivity.f78384B);
            this.contentView.setVisibility(8);
        }
        TextView textView = this.numberTv;
        if (textView != null) {
            this.fakeNum = textView.getText().toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reduceLoginCount() {
        try {
            ReflectHelper.setInstanceField(getInstance(), "v", Integer.valueOf(((Integer) ReflectHelper.getInstanceField(getInstance(), "v")).intValue() - 1));
        } catch (Throwable unused) {
            C3634v.m9147a("reflect cm sdk filed == v == failed,please check CMSDK");
        }
    }

    @Override // cn.fly.verify.InterfaceC3637y
    public void customizeLogin() {
        OAuthPageEventCallback.LoginBtnClickedCallback loginBtnClickedCallback;
        C3596u c3596u = this.logRecorder;
        if (c3596u != null) {
            c3596u.m9009a(C3558ab.m8390d().f6800i, C3558ab.m8390d().f6793b, "login_start");
        }
        CheckBox checkBox = this.privacyCb;
        if (checkBox != null) {
            checkBox.setChecked(true);
        }
        RelativeLayout relativeLayout = this.parentLoginRl;
        if (relativeLayout != null) {
            relativeLayout.performClick();
        }
        OAuthPageEventCallback.OAuthPageEventWrapper oAuthPageEventWrapper = this.wrapper;
        if (oAuthPageEventWrapper == null || (loginBtnClickedCallback = oAuthPageEventWrapper.loginBtnClicked) == null) {
            return;
        }
        try {
            loginBtnClickedCallback.handle();
        } catch (Throwable th2) {
            C3634v.m9149a(th2, "loginBtnClicked ==> User Code error");
        }
    }

    @Override // cn.fly.verify.InterfaceC3637y
    public void doOtherLogin() {
        AbstractC3570d<VerifyResult> abstractC3570d = this.callback;
        if (abstractC3570d != null) {
            abstractC3570d.mo8402a(new VerifyException(EnumC3588m.INNER_OTHER_LOGIN));
        }
        if (C3583i.m8849a().m8876n()) {
            C3558ab.m8390d().mo8396b();
        }
    }

    @Override // cn.fly.verify.InterfaceC3637y
    public String getFakeNumber() {
        return TextUtils.isEmpty(this.fakeNum) ? "" : this.fakeNum;
    }

    public void refresh() {
        OneKeyLoginLayout oneKeyLoginLayout = this.oneKeyLoginLayout;
        if (oneKeyLoginLayout != null) {
            this.restoreCheckboxState = oneKeyLoginLayout.getCheckboxState();
        }
        onCreate(null);
        OneKeyLoginLayout oneKeyLoginLayout2 = this.oneKeyLoginLayout;
        if (oneKeyLoginLayout2 != null) {
            oneKeyLoginLayout2.resetCheckboxState(this.restoreCheckboxState);
        }
    }

    private void getOtherOauthPageCallback() {
        OAuthPageEventCallback.PageOpenedCallback pageOpenedCallback;
        OAuthPageEventCallback.OAuthPageEventWrapper oAuthPageEventWrapperM8892h = C3585k.m8878a().m8892h();
        this.wrapper = oAuthPageEventWrapperM8892h;
        if (oAuthPageEventWrapperM8892h != null && (pageOpenedCallback = oAuthPageEventWrapperM8892h.pageOpened) != null) {
            try {
                pageOpenedCallback.handle();
            } catch (Throwable th2) {
                C3634v.m9149a(th2, "pageOpened ==> User Code error");
            }
        }
        PageCallback pageCallbackM8894j = C3585k.m8878a().m8894j();
        if (pageCallbackM8894j != null) {
            pageCallbackM8894j.pageCallback(6119140, C3623l.m9081a("oauthpage_opened", "oauthpage opened"));
        }
        C3583i.m8849a().m8860b(true);
    }

    @Override // cn.fly.verify.InterfaceC3637y
    public void cancelLogin() {
        C3636x.m9181b().m9191a(true);
        C3583i.m8849a().m8857a(true);
        C3583i.m8849a().m8860b(false);
        ImageButton imageButton = this.closeBtn;
        if (imageButton != null) {
            imageButton.performClick();
            return;
        }
        AbstractC3570d<VerifyResult> abstractC3570d = this.callback;
        if (abstractC3570d != null) {
            abstractC3570d.mo8402a(new VerifyException(EnumC3588m.INNER_CANCEL_LOGIN));
        }
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void finish() {
        int animRes;
        String str;
        int animRes2;
        C3585k.m8878a().m8891g();
        instance = null;
        C3636x.m9181b().m9191a(true);
        C3563ag c3563ag = this.settings;
        if (c3563ag == null) {
            return;
        }
        if (c3563ag.m8590an()) {
            animRes = this.settings.m8594aq();
            animRes2 = this.settings.m8595ar();
        } else {
            if (this.settings.m8578ah()) {
                animRes = ResHelper.getAnimRes(this, "fly_verify_translate_in");
                str = "fly_verify_translate_out";
            } else if (this.settings.m8582aj()) {
                animRes = ResHelper.getAnimRes(this, "fly_verify_translate_right_in");
                str = "fly_verify_translate_left_out";
            } else if (this.settings.m8580ai()) {
                animRes = ResHelper.getAnimRes(this, "fly_verify_translate_bottom_in");
                str = "fly_verify_translate_bottom_out";
            } else if (this.settings.m8584ak()) {
                animRes = ResHelper.getAnimRes(this, "fly_verify_zoom_in");
                str = "fly_verify_zoom_out";
            } else {
                if (this.settings.m8586al()) {
                    animRes = ResHelper.getAnimRes(this, "fly_verify_fade_in");
                    str = "fly_verify_fade_out";
                }
                super.finish();
            }
            animRes2 = ResHelper.getAnimRes(this, str);
        }
        overridePendingTransition(animRes, animRes2);
        super.finish();
    }

    @Override // cn.fly.verify.InterfaceC3637y
    public AbstractC3570d<VerifyResult> getCallback() {
        return C3558ab.m8390d().m8399e();
    }

    @Override // com.cmic.gen.sdk.view.GenLoginAuthActivity, android.view.View.OnClickListener
    @TargetApi(21)
    public void onClick(View view) {
        C3563ag c3563ag;
        NBSActionInstrumentation.onClickEventEnter(view);
        super.onClick(view);
        int id2 = view.getId();
        ViewGroup viewGroup = this.contentView;
        if (viewGroup != null && id2 == viewGroup.getId() && (c3563ag = this.settings) != null && c3563ag.m8556aT()) {
            cancelLogin();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        if (i11 == 4 && keyEvent.getRepeatCount() == 0) {
            super.onKeyDown(i11, keyEvent);
            cancelLogin();
            return false;
        }
        return false;
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.cmic.gen.sdk.view.GenLoginAuthActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        OneKeyLoginLayout oneKeyLoginLayout = this.oneKeyLoginLayout;
        if (oneKeyLoginLayout != null && oneKeyLoginLayout.getLoginAdapter() != null) {
            this.oneKeyLoginLayout.getLoginAdapter().onResume();
        }
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
