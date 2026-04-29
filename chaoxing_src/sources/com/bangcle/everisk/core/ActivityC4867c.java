package com.bangcle.everisk.core;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.util.TypedValue;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import com.alipay.sdk.widget.C3978d;
import com.baidu.platform.comapi.map.MapController;
import com.coralline.sea01.b;
import com.coralline.sea01.d;
import com.coralline.sea01.f;
import com.coralline.sea01.h;
import com.coralline.sea01.r;
import com.coralline.sea01.t;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.bangcle.everisk.core.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ActivityC4867c extends Activity implements DialogInterface.OnClickListener, DialogInterface.OnKeyListener {

    /* renamed from: l */
    public static final ConcurrentHashMap<String, Intent> f13796l = new ConcurrentHashMap<>();

    /* renamed from: m */
    public static final ConcurrentHashMap<String, JSONObject> f13797m = new ConcurrentHashMap<>();

    /* renamed from: a */
    public AlertDialog f13798a = null;

    /* renamed from: b */
    public String f13799b = null;

    /* renamed from: c */
    public String f13800c = null;

    /* renamed from: d */
    public String f13801d = null;

    /* renamed from: e */
    public String f13802e = null;

    /* renamed from: f */
    public int f13803f = 0;

    /* renamed from: g */
    public ExecutorService f13804g = Executors.newSingleThreadExecutor();

    /* renamed from: h */
    public boolean f13805h = false;

    /* renamed from: i */
    public boolean f13806i = false;

    /* renamed from: j */
    public CountDownTimer f13807j;

    /* renamed from: k */
    public TextView f13808k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.bangcle.everisk.core.c$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AlertDialog alertDialog = ActivityC4867c.this.f13798a;
            if (alertDialog != null && alertDialog.isShowing()) {
                ActivityC4867c.this.f13798a.dismiss();
            }
            ActivityC4867c activityC4867c = ActivityC4867c.this;
            activityC4867c.m13907a(activityC4867c.getApplicationContext());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public final JSONObject m13905a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(getIntent().getExtras().getString(str, "{}"));
            this.f13799b = jSONObject.has(C3978d.f8041v) ? jSONObject.getString(C3978d.f8041v) : MapController.DEFAULT_LAYER_TAG;
            this.f13800c = jSONObject.has("body") ? jSONObject.getString("body") : "default body";
            this.f13801d = jSONObject.has("type") ? jSONObject.getString("type") : "";
            this.f13802e = jSONObject.optString("userScenario", "");
            this.f13805h = "1".equals(jSONObject.optString("isOnDemand", "0"));
            String string = jSONObject.has("action") ? jSONObject.getString("action") : "";
            int iHashCode = string.hashCode();
            if (iHashCode != -625596190) {
                if (iHashCode != 0) {
                    if (iHashCode != 108417) {
                        if (iHashCode != 3482191) {
                            if (iHashCode != 1344544130) {
                                if (iHashCode == 1344610640 && string.equals("msgquit")) {
                                    this.f13803f = 1;
                                    return jSONObject;
                                }
                            } else if (string.equals("msgonce")) {
                                this.f13803f = 4;
                                return jSONObject;
                            }
                        } else if (string.equals("quit")) {
                            this.f13803f = 2;
                            return jSONObject;
                        }
                    } else if (string.equals("msg")) {
                        this.f13803f = 3;
                        return jSONObject;
                    }
                } else if (string.equals("")) {
                    this.f13803f = 0;
                    return jSONObject;
                }
            } else if (string.equals("uninstall")) {
                this.f13803f = 2;
                new Thread((Runnable) new f()).start();
            }
            return jSONObject;
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i9, KeyEvent keyEvent) {
        return i9 == 4 && keyEvent.getRepeatCount() == 0;
    }

    /* renamed from: b */
    public static void m13903b() {
        Application application;
        Context context = r.g.a;
        if (context == null || (application = (Application) context.getApplicationContext()) == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new h());
    }

    @Override // android.app.Activity
    public void onDestroy() {
        m13906a(50L);
        super.onDestroy();
        AlertDialog alertDialog = this.f13798a;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i9) {
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        String string;
        String string2;
        JSONObject jSONObjectRemove;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        requestWindowFeature(1);
        super.onCreate(bundle);
        if (bundle != null) {
            ConcurrentHashMap<String, JSONObject> concurrentHashMap = f13797m;
            synchronized (concurrentHashMap) {
                try {
                    try {
                        Bundle extras = getIntent().getExtras();
                        if (extras != null && (string2 = extras.getString("alertDialogId")) != null && concurrentHashMap.containsKey(string2) && (jSONObjectRemove = concurrentHashMap.remove(string2)) != null) {
                            t.a(getApplicationContext(), jSONObjectRemove);
                            jSONObjectRemove.toString();
                        }
                    } catch (Exception e10) {
                        e10.getMessage();
                    }
                    finish();
                } finally {
                    NBSAppInstrumentation.activityCreateEndIns();
                }
            }
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        ConcurrentHashMap<String, Intent> concurrentHashMap2 = f13796l;
        synchronized (concurrentHashMap2) {
            try {
                Bundle extras2 = getIntent().getExtras();
                if (extras2 != null && (string = extras2.getString("alertDialogId")) != null) {
                    extras2.getString("alertActionKey", "null");
                    if (concurrentHashMap2.containsKey(string)) {
                        concurrentHashMap2.remove(string);
                    } else {
                        finish();
                        return;
                    }
                }
                getTheme().applyStyle(android.R.style.Theme.Translucent.NoTitleBar.Fullscreen, true);
                new RelativeLayout(this).setGravity(17);
                m13905a("alertActionKey");
                this.f13798a = m13904a();
                NBSAppInstrumentation.activityCreateEndIns();
            } catch (Throwable th) {
                NBSAppInstrumentation.activityCreateEndIns();
                throw th;
            }
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i9, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i9);
        if (i9 == 4 || i9 == 3 || i9 == 82) {
            return true;
        }
        return super.onKeyDown(i9, keyEvent);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        m13906a(110000L);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        AlertDialog alertDialog = this.f13798a;
        if (alertDialog == null || !alertDialog.isShowing()) {
            m13906a(100L);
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
        m13906a(50L);
    }

    /* renamed from: a */
    public final void m13906a(long j9) {
        try {
            int i9 = this.f13803f;
            if ((i9 == 1 || i9 == 2) && !this.f13806i) {
                new Handler().postDelayed(new a(), j9);
            }
        } catch (Exception e10) {
            com.coralline.sea01.a.a("Error in checkAndExecuteExitIfNeeded: ").append(e10.getMessage());
            m13907a(getApplicationContext());
        }
    }

    /* renamed from: a */
    public void m13907a(Context context) {
        t.a(context);
        this.f13806i = true;
        CountDownTimer countDownTimer = this.f13807j;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f13807j = null;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m13901a(Activity activity) {
        if (activity == null) {
            return;
        }
        if (activity instanceof ActivityC4867c) {
            activity.toString();
            return;
        }
        ConcurrentHashMap<String, Intent> concurrentHashMap = f13796l;
        if (concurrentHashMap.isEmpty()) {
            activity.toString();
            return;
        }
        StringBuilder sbA = com.coralline.sea01.a.a("checkAlertDialogIdBuffer, ALERT_DIALOG_ID_BUFFER size: ");
        sbA.append(concurrentHashMap.size());
        sbA.append(" ,triggerActivity: ");
        sbA.append(activity);
        for (Map.Entry entry : new HashMap(concurrentHashMap).entrySet()) {
            Intent intent = (Intent) entry.getValue();
            activity.toString();
            t.a(r.g.a, (JSONObject) null, intent);
        }
    }

    /* renamed from: a */
    public final AlertDialog m13904a() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this, android.R.style.Theme.Material.Dialog.Alert);
        TextView textView = new TextView(this);
        textView.setText(this.f13799b);
        textView.setPadding(10, 50, 10, 50);
        textView.setGravity(17);
        textView.setTextSize(16.0f);
        textView.setTypeface(Typeface.defaultFromStyle(1));
        textView.setTextColor(-16777216);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setPadding(20, 20, 20, 20);
        TextView textView2 = new TextView(this);
        textView2.setText(this.f13800c);
        textView2.setGravity(17);
        textView2.setTextSize(15.0f);
        textView2.setTextColor(-16777216);
        textView2.setPadding(10, 10, 10, 20);
        linearLayout.addView(textView2);
        TextView textView3 = new TextView(this);
        this.f13808k = textView3;
        textView3.setGravity(17);
        this.f13808k.setTextSize(14.0f);
        this.f13808k.setTextColor(SupportMenu.CATEGORY_MASK);
        int i9 = this.f13803f;
        if (i9 == 1 || i9 == 2) {
            this.f13808k.setText("准备倒计时...");
        }
        this.f13808k.setPadding(10, 0, 10, 0);
        linearLayout.addView(this.f13808k);
        builder.setCustomTitle(textView).setView(linearLayout).setOnKeyListener(this).setCancelable(false);
        builder.setPositiveButton(android.R.string.ok, new b(this));
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.getWindow().setGravity(17);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.show();
        try {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(30);
            gradientDrawable.setColor(-1);
            alertDialogCreate.getWindow().setBackgroundDrawable(gradientDrawable);
            Display defaultDisplay = getWindowManager().getDefaultDisplay();
            WindowManager.LayoutParams attributes = alertDialogCreate.getWindow().getAttributes();
            attributes.width = (int) (defaultDisplay.getWidth() * 0.75d);
            alertDialogCreate.getWindow().setAttributes(attributes);
            if (defaultDisplay.getWidth() > 800) {
                attributes.width = (int) (defaultDisplay.getWidth() * 0.75d);
                alertDialogCreate.getWindow().setAttributes(attributes);
            }
            ((ViewGroup) alertDialogCreate.findViewById(alertDialogCreate.getContext().getResources().getIdentifier("android:id/topPanel", null, null))).setBackgroundColor(-1);
            ((ViewGroup) alertDialogCreate.findViewById(alertDialogCreate.getContext().getResources().getIdentifier("android:id/contentPanel", null, null))).setBackgroundColor(-1);
            Button button = alertDialogCreate.getButton(-1);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
            layoutParams.height = -2;
            layoutParams.width = -1;
            layoutParams.gravity = 17;
            int iApplyDimension = (attributes.width - (((int) TypedValue.applyDimension(2, 32, getResources().getDisplayMetrics())) + 200)) / 2;
            if (iApplyDimension <= 0) {
                iApplyDimension = 1;
            }
            if (iApplyDimension > 100) {
                iApplyDimension -= 50;
            }
            layoutParams.setMargins(iApplyDimension, 10, iApplyDimension, 20);
            button.setLayoutParams(layoutParams);
            button.setBackgroundColor(-1);
            button.setTextColor(Color.rgb(59, 137, 255));
            button.setTextSize(16);
            button.setText("确定");
            ((ViewGroup) alertDialogCreate.findViewById(alertDialogCreate.getContext().getResources().getIdentifier("android:id/buttonPanel", null, null))).setBackgroundColor(-1);
        } catch (Exception e10) {
            com.coralline.sea01.a.a("Error styling dialog: ").append(e10.getMessage());
        }
        alertDialogCreate.setOnDismissListener(new com.coralline.sea01.c(this));
        int i10 = this.f13803f;
        if (i10 == 1 || i10 == 2) {
            new Handler().postDelayed(new d(this), 1000L);
        }
        return alertDialogCreate;
    }
}
