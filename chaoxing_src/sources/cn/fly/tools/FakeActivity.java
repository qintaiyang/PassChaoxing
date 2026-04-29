package cn.fly.tools;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import cn.fly.commons.C3388o;
import cn.fly.tools.proguard.EverythingKeeper;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.ReflectHelper;
import cn.fly.tools.utils.ResHelper;
import cn.fly.tools.utils.UIHandler;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.lang.reflect.Method;
import java.util.HashMap;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FakeActivity implements EverythingKeeper {
    private static Class<? extends Activity> shellClass;
    protected Activity activity;
    private View contentView;
    private HashMap<String, Object> result;
    private FakeActivity resultReceiver;

    public <T extends View> T findViewByResName(View view, String str) {
        int idRes;
        Activity activity = this.activity;
        if (activity != null && (idRes = ResHelper.getIdRes(activity, str)) > 0) {
            return (T) view.findViewById(idRes);
        }
        return null;
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        return true;
    }

    public boolean onFinish() {
        return false;
    }

    public boolean onKeyEvent(int i11, KeyEvent keyEvent) {
        return false;
    }

    public void requestLandscapeOrientation() {
        setRequestedOrientation(0);
    }

    public void requestPortraitOrientation() {
        setRequestedOrientation(1);
    }

    public void requestSensorLandscapeOrientation() {
        setRequestedOrientation(6);
    }

    public void requestSensorPortraitOrientation() {
        setRequestedOrientation(7);
    }

    public void runOnUIThread(final Runnable runnable) {
        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.tools.FakeActivity.3
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                runnable.run();
                return false;
            }
        });
    }

    public void show(Context context, Intent intent) {
        showForResult(context, intent, null);
    }

    public void startActivity(Intent intent) {
        startActivityForResult(intent, -1);
    }

    public static void registerExecutor(String str, Object obj) {
        Class<? extends Activity> cls = shellClass;
        if (cls == null) {
            FlyUIShell.m7273a(str, obj);
            return;
        }
        try {
            Method method = cls.getMethod(C3388o.m6899a("016-dj(fLejdifiZif+djgiei6fc.dgRi-dkdj"), String.class, Object.class);
            method.setAccessible(true);
            method.invoke(null, str, obj);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
        }
    }

    public static void setShell(Class<? extends Activity> cls) {
        shellClass = cls;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showActivity(final Context context, final Intent intent) {
        if (context instanceof Activity) {
            context.startActivity(intent);
        } else {
            C3479DH.requester(context).getTopActivity().request(new C3479DH.DHResponder() { // from class: cn.fly.tools.FakeActivity.2
                @Override // cn.fly.tools.utils.C3479DH.DHResponder
                public void onResponse(C3479DH.DHResponse dHResponse) {
                    Activity topActivity = dHResponse.getTopActivity();
                    if (topActivity == null) {
                        intent.addFlags(268435456);
                        context.startActivity(intent);
                    } else {
                        topActivity.startActivity(intent);
                    }
                }
            });
        }
    }

    public boolean disableScreenCapture() {
        Activity activity = this.activity;
        if (activity == null) {
            return false;
        }
        activity.getWindow().setFlags(8192, 8192);
        return true;
    }

    public <T extends View> T findViewById(int i11) {
        Activity activity = this.activity;
        if (activity == null) {
            return null;
        }
        return (T) activity.findViewById(i11);
    }

    public final void finish() {
        Activity activity = this.activity;
        if (activity != null) {
            activity.finish();
        }
    }

    public View getContentView() {
        return this.contentView;
    }

    public Context getContext() {
        return this.activity;
    }

    public int getOrientation() {
        return this.activity.getResources().getConfiguration().orientation;
    }

    public FakeActivity getParent() {
        return this.resultReceiver;
    }

    public void requestFullScreen(boolean z11) {
        Activity activity = this.activity;
        if (activity == null) {
            return;
        }
        if (z11) {
            activity.getWindow().addFlags(1024);
            this.activity.getWindow().clearFlags(2048);
        } else {
            activity.getWindow().addFlags(2048);
            this.activity.getWindow().clearFlags(1024);
        }
        this.activity.getWindow().getDecorView().requestLayout();
    }

    public void requestPermissions(String[] strArr, int i11) {
        if (this.activity != null && C3479DH.SyncMtd.getOSVersionIntForFly() >= 23) {
            ReflectHelper.invokeInstanceMethod(this.activity, C3388o.m6899a("018:djWf8dedgZfQfiViWglCf)djdfdififididkHe0fi"), new Object[]{strArr, Integer.valueOf(i11)}, new Class[]{String.class, Integer.TYPE}, null);
        }
    }

    public void runOnUIThread(final Runnable runnable, long j11) {
        UIHandler.sendEmptyMessageDelayed(0, j11, new Handler.Callback() { // from class: cn.fly.tools.FakeActivity.4
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                runnable.run();
                return false;
            }
        });
    }

    public void sendResult() {
        FakeActivity fakeActivity = this.resultReceiver;
        if (fakeActivity != null) {
            fakeActivity.onResult(this.result);
        }
    }

    public void setActivity(Activity activity) {
        this.activity = activity;
    }

    public void setContentView(View view) {
        this.contentView = view;
    }

    public void setContentViewLayoutResName(String str) {
        int layoutRes;
        Activity activity = this.activity;
        if (activity != null && (layoutRes = ResHelper.getLayoutRes(activity, str)) > 0) {
            this.activity.setContentView(layoutRes);
        }
    }

    public void setRequestedOrientation(int i11) {
        if (this.activity == null) {
            return;
        }
        if (C3479DH.SyncMtd.getOSVersionIntForFly() < 26 || getContext().getApplicationInfo().targetSdkVersion < 27) {
            this.activity.setRequestedOrientation(i11);
        }
    }

    public final void setResult(HashMap<String, Object> map) {
        this.result = map;
    }

    public void showForResult(final Context context, Intent intent, FakeActivity fakeActivity) {
        final Intent intent2;
        String strM7272a;
        this.resultReceiver = fakeActivity;
        if (shellClass != null) {
            intent2 = new Intent(context, shellClass);
            strM7272a = null;
            try {
                Method method = shellClass.getMethod(C3388o.m6899a("016KdjYf-ejdifiVif5djgiei]fc>dgLi>dkdj"), Object.class);
                method.setAccessible(true);
                strM7272a = (String) method.invoke(null, this);
            } catch (Throwable th2) {
                FlyLog.getInstance().m7936w(th2);
            }
        } else {
            intent2 = new Intent(context, (Class<?>) FlyUIShell.class);
            strM7272a = FlyUIShell.m7272a(this);
        }
        intent2.putExtra(C3388o.m6899a("011gd%dg3echYdh4iCdidf4f"), strM7272a);
        intent2.putExtra(C3388o.m6899a("013fIei6fc_dg[iJdkdjdhXedPdf8f"), getClass().getName());
        if (intent != null) {
            intent2.putExtras(intent);
        }
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            showActivity(context, intent2);
        } else {
            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.tools.FakeActivity.1
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    FakeActivity.this.showActivity(context, intent2);
                    return false;
                }
            });
        }
    }

    public void startActivityForResult(Intent intent, int i11) {
        Activity activity = this.activity;
        if (activity == null) {
            return;
        }
        activity.startActivityForResult(intent, i11);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        NBSActionInstrumentation.onOptionsItemSelectedEnter(menuItem);
        NBSActionInstrumentation.onOptionsItemSelectedExit();
        return false;
    }

    public <T extends View> T findViewByResName(String str) {
        int idRes;
        Activity activity = this.activity;
        if (activity != null && (idRes = ResHelper.getIdRes(activity, str)) > 0) {
            return (T) findViewById(idRes);
        }
        return null;
    }

    public void onCreate() {
    }

    public void onDestroy() {
    }

    public void onPause() {
    }

    public void onRestart() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onNewIntent(Intent intent) {
    }

    public void onResult(HashMap<String, Object> map) {
    }

    public int onSetTheme(int i11, boolean z11) {
        return i11;
    }

    public void beforeStartActivityForResult(Intent intent, int i11, Bundle bundle) {
    }

    public void onActivityResult(int i11, int i12, Intent intent) {
    }

    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
    }
}
