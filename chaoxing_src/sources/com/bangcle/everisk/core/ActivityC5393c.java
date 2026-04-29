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
import com.chaoxing.lib_calculator.C7649b;
import com.coralline.sea01.C25291a;
import com.coralline.sea01.C25318h;
import com.coralline.sea01.C25348r;
import com.coralline.sea01.C25354t;
import com.coralline.sea01.DialogInterfaceOnClickListenerC25295b;
import com.coralline.sea01.DialogInterfaceOnDismissListenerC25299c;
import com.coralline.sea01.RunnableC25303d;
import com.coralline.sea01.RunnableC25311f;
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
public class ActivityC5393c extends Activity implements DialogInterface.OnClickListener, DialogInterface.OnKeyListener {

    /* renamed from: l */
    public static final ConcurrentHashMap<String, Intent> f15523l = new ConcurrentHashMap<>();

    /* renamed from: m */
    public static final ConcurrentHashMap<String, JSONObject> f15524m = new ConcurrentHashMap<>();

    /* renamed from: a */
    public AlertDialog f15525a = null;

    /* renamed from: b */
    public String f15526b = null;

    /* renamed from: c */
    public String f15527c = null;

    /* renamed from: d */
    public String f15528d = null;

    /* renamed from: e */
    public String f15529e = null;

    /* renamed from: f */
    public int f15530f = 0;

    /* renamed from: g */
    public ExecutorService f15531g = Executors.newSingleThreadExecutor();

    /* renamed from: h */
    public boolean f15532h = false;

    /* renamed from: i */
    public boolean f15533i = false;

    /* renamed from: j */
    public CountDownTimer f15534j;

    /* renamed from: k */
    public TextView f15535k;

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
            AlertDialog alertDialog = ActivityC5393c.this.f15525a;
            if (alertDialog != null && alertDialog.isShowing()) {
                ActivityC5393c.this.f15525a.dismiss();
            }
            ActivityC5393c activityC5393c = ActivityC5393c.this;
            activityC5393c.m17188a(activityC5393c.getApplicationContext());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public final JSONObject m17186a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(getIntent().getExtras().getString(str, "{}"));
            this.f15526b = jSONObject.has("title") ? jSONObject.getString("title") : "default";
            this.f15527c = jSONObject.has("body") ? jSONObject.getString("body") : "default body";
            this.f15528d = jSONObject.has("type") ? jSONObject.getString("type") : "";
            this.f15529e = jSONObject.optString("userScenario", "");
            this.f15532h = "1".equals(jSONObject.optString("isOnDemand", "0"));
            String string = jSONObject.has("action") ? jSONObject.getString("action") : "";
            int iHashCode = string.hashCode();
            if (iHashCode != -625596190) {
                if (iHashCode != 0) {
                    if (iHashCode != 108417) {
                        if (iHashCode != 3482191) {
                            if (iHashCode != 1344544130) {
                                if (iHashCode == 1344610640 && string.equals("msgquit")) {
                                    this.f15530f = 1;
                                    return jSONObject;
                                }
                            } else if (string.equals("msgonce")) {
                                this.f15530f = 4;
                                return jSONObject;
                            }
                        } else if (string.equals("quit")) {
                            this.f15530f = 2;
                            return jSONObject;
                        }
                    } else if (string.equals("msg")) {
                        this.f15530f = 3;
                        return jSONObject;
                    }
                } else if (string.equals("")) {
                    this.f15530f = 0;
                    return jSONObject;
                }
            } else if (string.equals("uninstall")) {
                this.f15530f = 2;
                new Thread(new RunnableC25311f()).start();
            }
            return jSONObject;
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        return i11 == 4 && keyEvent.getRepeatCount() == 0;
    }

    /* renamed from: b */
    public static void m17184b() {
        Application application;
        Context context = C25348r.f96470g.f96472a;
        if (context == null || (application = (Application) context.getApplicationContext()) == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new C25318h());
    }

    @Override // android.app.Activity
    public void onDestroy() {
        m17187a(50L);
        super.onDestroy();
        AlertDialog alertDialog = this.f15525a;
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
    public void onClick(DialogInterface dialogInterface, int i11) {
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
            ConcurrentHashMap<String, JSONObject> concurrentHashMap = f15524m;
            synchronized (concurrentHashMap) {
                try {
                    try {
                        Bundle extras = getIntent().getExtras();
                        if (extras != null && (string2 = extras.getString("alertDialogId")) != null && concurrentHashMap.containsKey(string2) && (jSONObjectRemove = concurrentHashMap.remove(string2)) != null) {
                            C25354t.m103639a(getApplicationContext(), jSONObjectRemove);
                            jSONObjectRemove.toString();
                        }
                    } catch (Exception e11) {
                        e11.getMessage();
                    }
                    finish();
                } finally {
                    NBSAppInstrumentation.activityCreateEndIns();
                }
            }
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        ConcurrentHashMap<String, Intent> concurrentHashMap2 = f15523l;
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
                m17186a("alertActionKey");
                this.f15525a = m17185a();
                NBSAppInstrumentation.activityCreateEndIns();
            } catch (Throwable th2) {
                NBSAppInstrumentation.activityCreateEndIns();
                throw th2;
            }
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        if (i11 == 4 || i11 == 3 || i11 == 82) {
            return true;
        }
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        m17187a(110000L);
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
        AlertDialog alertDialog = this.f15525a;
        if (alertDialog == null || !alertDialog.isShowing()) {
            m17187a(100L);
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
        m17187a(50L);
    }

    /* renamed from: a */
    public final void m17187a(long j11) {
        try {
            int i11 = this.f15530f;
            if ((i11 == 1 || i11 == 2) && !this.f15533i) {
                new Handler().postDelayed(new a(), j11);
            }
        } catch (Exception e11) {
            C25291a.m103473a("Error in checkAndExecuteExitIfNeeded: ").append(e11.getMessage());
            m17188a(getApplicationContext());
        }
    }

    /* renamed from: a */
    public void m17188a(Context context) {
        C25354t.m103636a(context);
        this.f15533i = true;
        CountDownTimer countDownTimer = this.f15534j;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f15534j = null;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m17182a(Activity activity) {
        if (activity == null) {
            return;
        }
        if (activity instanceof ActivityC5393c) {
            activity.toString();
            return;
        }
        ConcurrentHashMap<String, Intent> concurrentHashMap = f15523l;
        if (concurrentHashMap.isEmpty()) {
            activity.toString();
            return;
        }
        StringBuilder sbM103473a = C25291a.m103473a("checkAlertDialogIdBuffer, ALERT_DIALOG_ID_BUFFER size: ");
        sbM103473a.append(concurrentHashMap.size());
        sbM103473a.append(" ,triggerActivity: ");
        sbM103473a.append(activity);
        for (Map.Entry entry : new HashMap(concurrentHashMap).entrySet()) {
            Intent intent = (Intent) entry.getValue();
            activity.toString();
            C25354t.m103640a(C25348r.f96470g.f96472a, null, intent);
        }
    }

    /* renamed from: a */
    public final AlertDialog m17185a() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this, android.R.style.Theme.Material.Dialog.Alert);
        TextView textView = new TextView(this);
        textView.setText(this.f15526b);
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
        textView2.setText(this.f15527c);
        textView2.setGravity(17);
        textView2.setTextSize(15.0f);
        textView2.setTextColor(-16777216);
        textView2.setPadding(10, 10, 10, 20);
        linearLayout.addView(textView2);
        TextView textView3 = new TextView(this);
        this.f15535k = textView3;
        textView3.setGravity(17);
        this.f15535k.setTextSize(14.0f);
        this.f15535k.setTextColor(SupportMenu.CATEGORY_MASK);
        int i11 = this.f15530f;
        if (i11 == 1 || i11 == 2) {
            this.f15535k.setText("准备倒计时...");
        }
        this.f15535k.setPadding(10, 0, 10, 0);
        linearLayout.addView(this.f15535k);
        builder.setCustomTitle(textView).setView(linearLayout).setOnKeyListener(this).setCancelable(false);
        builder.setPositiveButton(android.R.string.ok, new DialogInterfaceOnClickListenerC25295b(this));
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
            button.setText(C7649b.f24733I);
            ((ViewGroup) alertDialogCreate.findViewById(alertDialogCreate.getContext().getResources().getIdentifier("android:id/buttonPanel", null, null))).setBackgroundColor(-1);
        } catch (Exception e11) {
            C25291a.m103473a("Error styling dialog: ").append(e11.getMessage());
        }
        alertDialogCreate.setOnDismissListener(new DialogInterfaceOnDismissListenerC25299c(this));
        int i12 = this.f15530f;
        if (i12 == 1 || i12 == 2) {
            new Handler().postDelayed(new RunnableC25303d(this), 1000L);
        }
        return alertDialogCreate;
    }
}
