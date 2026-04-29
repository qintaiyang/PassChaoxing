package cn.fly.tools;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import cn.fly.commons.p076a.C3313l;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.ReflectHelper;
import com.alibaba.android.arouter.utils.C3734b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FlyUIShell extends Activity {

    /* renamed from: a */
    private static HashMap<String, FakeActivity> f5485a = new HashMap<>();

    /* renamed from: b */
    private FakeActivity f5486b;

    /* renamed from: a */
    public static String m7272a(Object obj) {
        return m7273a(String.valueOf(System.currentTimeMillis()), obj);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i11, KeyEvent keyEvent) {
        try {
            FakeActivity fakeActivity = this.f5486b;
            if (fakeActivity != null ? fakeActivity.onKeyEvent(i11, keyEvent) : false) {
                return true;
            }
            return super.onKeyUp(i11, keyEvent);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return false;
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i11) {
        setContentView(LayoutInflater.from(this).inflate(i11, (ViewGroup) null));
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i11) {
        FakeActivity fakeActivity = this.f5486b;
        if (fakeActivity != null) {
            fakeActivity.beforeStartActivityForResult(intent, i11, null);
        }
        super.startActivityForResult(intent, i11);
    }

    static {
        FlyLog.getInstance().m7919d("===============================", new Object[0]);
        FlyLog.getInstance().m7919d(C3313l.m6341a("009'idelgggdelel<hXgjjg") + "2025-10-16".replace("-0", Constants.ACCEPT_TIME_SEPARATOR_SERVER).replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, C3734b.f7400h), new Object[0]);
        FlyLog.getInstance().m7919d("===============================", new Object[0]);
    }

    /* renamed from: b */
    private boolean m7274b() {
        if (this.f5486b == null) {
            Intent intent = getIntent();
            Uri data = intent.getData();
            if (data != null && C3313l.m6341a("005Megelggehej").equals(data.getScheme())) {
                FakeActivity fakeActivityM7271a = m7271a(data.getHost());
                this.f5486b = fakeActivityM7271a;
                if (fakeActivityM7271a != null) {
                    FlyLog.getInstance().m7928i("MUIShell found executor: " + this.f5486b.getClass());
                    this.f5486b.setActivity(this);
                    return true;
                }
            }
            try {
                String stringExtra = intent.getStringExtra(C3313l.m6341a("011he^ehKfdiPei5j7ejeg2g"));
                String stringExtra2 = intent.getStringExtra(C3313l.m6341a("013g[fj.gd@ehLj+elekeiKfe:egJg"));
                FakeActivity fakeActivityRemove = f5485a.remove(stringExtra);
                this.f5486b = fakeActivityRemove;
                if (fakeActivityRemove == null) {
                    FakeActivity fakeActivityRemove2 = f5485a.remove(intent.getScheme());
                    this.f5486b = fakeActivityRemove2;
                    if (fakeActivityRemove2 == null) {
                        FakeActivity fakeActivityM7277a = m7277a();
                        this.f5486b = fakeActivityM7277a;
                        if (fakeActivityM7277a == null) {
                            FlyLog.getInstance().m7936w(new RuntimeException("Executor lost! launchTime = " + stringExtra + ", executorName: " + stringExtra2));
                            return false;
                        }
                    }
                }
                FlyLog.getInstance().m7928i("MUIShell found executor: " + this.f5486b.getClass());
                this.f5486b.setActivity(this);
            } catch (Throwable th2) {
                FlyLog.getInstance().m7936w(th2);
                return false;
            }
        }
        return true;
    }

    @Override // android.app.Activity
    public void finish() {
        FakeActivity fakeActivity = this.f5486b;
        if (fakeActivity == null || !fakeActivity.onFinish()) {
            super.finish();
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        FakeActivity fakeActivity = this.f5486b;
        if (fakeActivity != null) {
            fakeActivity.onActivityResult(i11, i12, intent);
        }
        super.onActivityResult(i11, i12, intent);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        FakeActivity fakeActivity = this.f5486b;
        if (fakeActivity != null) {
            fakeActivity.sendResult();
            FlyLog.getInstance().m7919d(this.f5486b.getClass().getSimpleName() + " onDestroy", new Object[0]);
            this.f5486b.onDestroy();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        FakeActivity fakeActivity = this.f5486b;
        if (fakeActivity == null) {
            super.onNewIntent(intent);
        } else {
            fakeActivity.onNewIntent(intent);
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        if (this.f5486b != null) {
            FlyLog.getInstance().m7919d(this.f5486b.getClass().getSimpleName() + " onPause", new Object[0]);
            this.f5486b.onPause();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        FakeActivity fakeActivity = this.f5486b;
        if (fakeActivity != null) {
            fakeActivity.onRequestPermissionsResult(i11, strArr, iArr);
        }
    }

    /* renamed from: a */
    public static String m7273a(String str, Object obj) {
        f5485a.put(str, (FakeActivity) obj);
        return str;
    }

    /* renamed from: c */
    private boolean m7275c() throws NoSuchFieldException, SecurityException {
        if (C3479DH.SyncMtd.getOSVersionIntForFly() > 27) {
            return false;
        }
        try {
            Field declaredField = Activity.class.getDeclaredField(C3313l.m6341a("013%eggeNdjAejeeej=jHfdffTf>fgel"));
            declaredField.setAccessible(true);
            ((ActivityInfo) declaredField.get(this)).screenOrientation = -1;
            declaredField.setAccessible(false);
            return true;
        } catch (Exception e11) {
            FlyLog.getInstance().m7937w(e11, "Fix orientation for 8.0 encountered exception", new Object[0]);
            return false;
        }
    }

    /* renamed from: d */
    private boolean m7276d() throws NoSuchMethodException, SecurityException {
        boolean z11 = false;
        if (C3479DH.SyncMtd.getOSVersionIntForFly() > 27) {
            return false;
        }
        try {
            TypedArray typedArrayObtainStyledAttributes = this.f5486b.activity.obtainStyledAttributes((int[]) Class.forName("com.android.internal.R$styleable").getField("Window").get(null));
            try {
                Method method = ActivityInfo.class.getMethod(C3313l.m6341a("023)ejgjgdek,ef7gj^h)ehVdgfjOhiekhd)h?elJej8ejYf'fk"), TypedArray.class);
                method.setAccessible(true);
                boolean zBooleanValue = ((Boolean) method.invoke(null, typedArrayObtainStyledAttributes)).booleanValue();
                try {
                    method.setAccessible(false);
                    return zBooleanValue;
                } catch (Exception e11) {
                    e = e11;
                    z11 = zBooleanValue;
                    FlyLog.getInstance().m7936w(e);
                    return z11;
                }
            } catch (Exception e12) {
                e = e12;
            }
        } catch (Exception e13) {
            e = e13;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        FakeActivity fakeActivity = this.f5486b;
        if (fakeActivity != null) {
            fakeActivity.onConfigurationChanged(configuration);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchFieldException, SecurityException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        if (m7274b()) {
            FlyLog.getInstance().m7919d(this.f5486b.getClass().getSimpleName() + " onCreate", new Object[0]);
            if (C3479DH.SyncMtd.getOSVersionIntForFly() == 26 && m7276d()) {
                m7275c();
            }
            if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 21) {
                this.f5486b.activity.getWindow().addFlags(Integer.MIN_VALUE);
                if (C3479DH.SyncMtd.getOSVersionIntForFly() < 35) {
                    try {
                        ReflectHelper.invokeInstanceMethod(this.f5486b.activity.getWindow(), "setStatusBarColor", new Object[]{0}, new Class[]{Integer.TYPE});
                    } catch (Throwable unused) {
                    }
                }
            }
            super.onCreate(bundle);
            this.f5486b.onCreate();
        } else {
            super.onCreate(bundle);
            finish();
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        boolean zOnCreateOptionsMenu = super.onCreateOptionsMenu(menu);
        FakeActivity fakeActivity = this.f5486b;
        if (fakeActivity != null) {
            return fakeActivity.onCreateOptionsMenu(menu);
        }
        return zOnCreateOptionsMenu;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        boolean zOnKeyEvent;
        NBSActionInstrumentation.onKeyDownAction(i11);
        try {
            FakeActivity fakeActivity = this.f5486b;
            if (fakeActivity != null) {
                zOnKeyEvent = fakeActivity.onKeyEvent(i11, keyEvent);
            } else {
                zOnKeyEvent = false;
            }
            if (zOnKeyEvent) {
                return true;
            }
            return super.onKeyDown(i11, keyEvent);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return false;
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        NBSActionInstrumentation.onOptionsItemSelectedEnter(menuItem);
        boolean zOnOptionsItemSelected = super.onOptionsItemSelected(menuItem);
        FakeActivity fakeActivity = this.f5486b;
        if (fakeActivity != null) {
            boolean zOnOptionsItemSelected2 = fakeActivity.onOptionsItemSelected(menuItem);
            NBSActionInstrumentation.onOptionsItemSelectedExit();
            return zOnOptionsItemSelected2;
        }
        NBSActionInstrumentation.onOptionsItemSelectedExit();
        return zOnOptionsItemSelected;
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        if (this.f5486b != null) {
            FlyLog.getInstance().m7919d(this.f5486b.getClass().getSimpleName() + " onRestart", new Object[0]);
            this.f5486b.onRestart();
        }
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        if (this.f5486b != null) {
            FlyLog.getInstance().m7919d(this.f5486b.getClass().getSimpleName() + " onResume", new Object[0]);
            this.f5486b.onResume();
        }
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        if (this.f5486b != null) {
            FlyLog.getInstance().m7919d(this.f5486b.getClass().getSimpleName() + " onStart", new Object[0]);
            this.f5486b.onStart();
        }
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        if (this.f5486b != null) {
            FlyLog.getInstance().m7919d(this.f5486b.getClass().getSimpleName() + " onStop", new Object[0]);
            this.f5486b.onStop();
        }
        super.onStop();
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        if (view == null) {
            return;
        }
        super.setContentView(view);
        FakeActivity fakeActivity = this.f5486b;
        if (fakeActivity != null) {
            fakeActivity.setContentView(view);
        }
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i11) {
        if (C3479DH.SyncMtd.getOSVersionIntForFly() == 26 && m7276d()) {
            return;
        }
        super.setRequestedOrientation(i11);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i11) {
        if (m7274b()) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            int i12 = 0;
            while (i12 < stackTrace.length) {
                if (stackTrace[i12].toString().startsWith(C3313l.m6341a("030Uih=e=eeOe%emFhefRfkemgdDi)ekRge_edemfk2gjVfmGjed@figdek9edg")) && (i12 = i12 + 2) < stackTrace.length) {
                    int iOnSetTheme = this.f5486b.onSetTheme(i11, stackTrace[i12].toString().startsWith(C3313l.m6341a("048efEedekelejedem%ekk@emgeWdj9ejeeejYjPfdgd$i9ek1ge!edem_kg!ekfgelekeggf%eCehVfdi8geQdjUejeeejUjOfd")));
                    if (iOnSetTheme > 0) {
                        super.setTheme(iOnSetTheme);
                        return;
                    }
                    return;
                }
                i12++;
            }
        }
        super.setTheme(i11);
    }

    /* renamed from: a */
    private FakeActivity m7271a(String str) {
        Object objNewInstance;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (str.startsWith(C3734b.f7400h)) {
                str = getPackageName() + str;
            }
            String strImportClass = ReflectHelper.importClass(str);
            if (TextUtils.isEmpty(strImportClass) || (objNewInstance = ReflectHelper.newInstance(strImportClass, new Object[0])) == null || !(objNewInstance instanceof FakeActivity)) {
                return null;
            }
            return (FakeActivity) objNewInstance;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return null;
        }
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i11, Bundle bundle) {
        FakeActivity fakeActivity = this.f5486b;
        if (fakeActivity != null) {
            fakeActivity.beforeStartActivityForResult(intent, i11, bundle);
        }
        if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 16) {
            super.startActivityForResult(intent, i11, bundle);
        } else {
            super.startActivityForResult(intent, i11);
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        if (view == null) {
            return;
        }
        if (layoutParams == null) {
            super.setContentView(view);
        } else {
            super.setContentView(view, layoutParams);
        }
        FakeActivity fakeActivity = this.f5486b;
        if (fakeActivity != null) {
            fakeActivity.setContentView(view);
        }
    }

    /* renamed from: a */
    public FakeActivity m7277a() {
        String string;
        try {
            string = getPackageManager().getActivityInfo(getComponentName(), 128).metaData.getString(C3313l.m6341a("015^edLg5fgSe4ehWhjAgeLdj0ejeeejKjDfd"));
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            string = null;
        }
        return m7271a(string);
    }
}
