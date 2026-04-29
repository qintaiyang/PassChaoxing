package com.chaoxing.mobile.clouddisk.p219ui;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.schedulers.C34864b;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import o40.C38092b;
import okio.C38239s0;
import okio.InterfaceC38198g1;
import okio.InterfaceC38226m;
import p878q9.C39258a;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudJumpActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f35942a = "file";

    /* renamed from: b */
    public static final String f35943b = "content";

    /* renamed from: c */
    public static final String f35944c = "message_to_write_note";

    /* renamed from: d */
    public static final String f35945d = "firefly_share_title";

    /* renamed from: e */
    public static final int f35946e = 26240;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudJumpActivity$a */
    public class C10666a implements InterfaceC24110v {
        public C10666a() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            if (CloudJumpActivity.this.m40664b5()) {
                CloudJumpActivity.this.m40667l5();
            } else {
                CloudJumpActivity.this.m40662g5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudJumpActivity$b */
    public class C10667b implements InterfaceC39432g<File> {

        /* renamed from: a */
        public final /* synthetic */ String f35948a;

        /* renamed from: b */
        public final /* synthetic */ String f35949b;

        public C10667b(final String val$action, final String val$firefly_share_title) {
            this.f35948a = val$action;
            this.f35949b = val$firefly_share_title;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(File downloadedCloudFile) throws Exception {
            try {
                if (CloudJumpActivity.this.isFinishing() || downloadedCloudFile == null || C26117w.m106867s(downloadedCloudFile.getAbsolutePath())) {
                    return;
                }
                Uri uriFromFile = Uri.fromFile(downloadedCloudFile);
                ArrayList arrayList = new ArrayList();
                if (CloudJumpActivity.f35944c.equals(this.f35948a)) {
                    arrayList.add(CloudJumpActivity.this.m40666i5(uriFromFile, this.f35949b));
                } else {
                    Intent intent = new Intent(CloudJumpActivity.this, (Class<?>) OtherCloudSaveActivity.class);
                    intent.putExtra("uri", uriFromFile);
                    intent.addFlags(268435456);
                    arrayList.add(intent);
                }
                CloudJumpActivity.this.m40665h5(arrayList);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudJumpActivity$c */
    public class C10668c implements InterfaceC34336c0<File> {

        /* renamed from: a */
        public final /* synthetic */ Uri f35951a;

        public C10668c(final Uri val$finalUri) {
            this.f35951a = val$finalUri;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<File> emitter) throws Exception {
            try {
                Cursor cursorQuery = CloudJumpActivity.this.getContentResolver().query(this.f35951a, null, null, null, null);
                try {
                    C6335d.m22917b().m22960c("Cloud_Jump_third_content_uri_");
                    int columnIndex = cursorQuery.getColumnIndex("_display_name");
                    cursorQuery.getColumnIndex("_size");
                    cursorQuery.moveToFirst();
                    String string = cursorQuery.getString(columnIndex);
                    C6335d.m22917b().m22960c("Cloud_Jump_third_content_name_" + string);
                    InputStream inputStreamOpenInputStream = CloudJumpActivity.this.getContentResolver().openInputStream(this.f35951a);
                    File directory = C39258a.m159705g(CloudJumpActivity.this, C39258a.f142641e, new String[0]).getDirectory();
                    if (!directory.exists()) {
                        directory.mkdirs();
                    }
                    File file = new File(directory, string);
                    if (file.exists()) {
                        file.delete();
                    }
                    InterfaceC38226m interfaceC38226mM157769d = C38239s0.m157769d(C38239s0.m157779n(file));
                    try {
                        InterfaceC38198g1 interfaceC38198g1M157786u = C38239s0.m157786u(inputStreamOpenInputStream);
                        try {
                            interfaceC38226mM157769d.mo157239X(interfaceC38198g1M157786u);
                            interfaceC38226mM157769d.flush();
                            if (interfaceC38198g1M157786u != null) {
                                interfaceC38198g1M157786u.close();
                            }
                            interfaceC38226mM157769d.close();
                            emitter.onNext(file);
                            emitter.onComplete();
                            cursorQuery.close();
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: f5 */
    private Intent m40661f5() {
        Intent intent = new Intent(this, (Class<?>) MainTabActivity.class);
        intent.addFlags(272629760);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g5 */
    public void m40662g5() {
        m40665h5(new ArrayList());
    }

    /* renamed from: j5 */
    private Intent m40663j5(Uri uri) {
        if (uri == null) {
            return null;
        }
        Intent intent = new Intent(this, (Class<?>) OtherCloudSaveActivity.class);
        intent.setFlags(getIntent().getFlags());
        intent.putExtra("uri", uri);
        return intent;
    }

    /* renamed from: c5 */
    private void m40659c5() {
        try {
            if (AccountManager.m97946E().m98012c0()) {
                AccountManager.m97946E().m98008Y0(this, new C10666a());
            } else if (m40664b5()) {
                m40667l5();
            } else {
                m40662g5();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            finish();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: e5 */
    private Intent m40660e5() {
        return AccountManager.m97946E().m97995S();
    }

    /* renamed from: b5 */
    public final boolean m40664b5() {
        if (getIntent() == null) {
            return false;
        }
        Uri data = getIntent().getData();
        if (data == null) {
            data = (Uri) getIntent().getParcelableExtra("android.intent.extra.STREAM");
        }
        if (data == null) {
            return false;
        }
        String string = data.toString();
        String scheme = data.getScheme();
        if (C26117w.m106865q(string) || C26117w.m106865q(scheme)) {
            return false;
        }
        if (!C26117w.m106852d(scheme, "file") && !C26117w.m106852d(scheme, "content")) {
            return false;
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    /* renamed from: h5 */
    public final void m40665h5(List<Intent> intentList) {
        if (!MainTabActivity.m66035j6()) {
            intentList.add(0, m40661f5());
        }
        if (!intentList.isEmpty()) {
            startActivities((Intent[]) intentList.toArray(new Intent[intentList.size()]));
        } else {
            Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
            if (launchIntentForPackage != null) {
                startActivity(launchIntentForPackage);
            }
        }
        finish();
    }

    /* renamed from: i5 */
    public final Intent m40666i5(Uri fileUri, String firefly_share_title) {
        return C18599q.m73230q(this, fileUri, firefly_share_title);
    }

    /* renamed from: l5 */
    public final void m40667l5() {
        if (getIntent() != null) {
            Uri data = getIntent().getData();
            if (data == null) {
                data = (Uri) getIntent().getParcelableExtra("android.intent.extra.STREAM");
            }
            if (data == null) {
                finish();
                return;
            }
            String stringExtra = getIntent().getStringExtra("firefly_share");
            String stringExtra2 = getIntent().getStringExtra(f35945d);
            String string = data.toString();
            C6335d.m22917b().m22960c("Cloud_Jump_third_uri_" + string);
            String scheme = data.getScheme();
            if (!C26117w.m106865q(string) && !C26117w.m106865q(scheme)) {
                if (C26117w.m106852d(scheme, "file")) {
                    String path = data.getPath();
                    C6335d.m22917b().m22960c("Cloud_Jump_third_file_path_" + path);
                    File directory = C39258a.m159705g(this, C39258a.f142641e, new String[0]).getDirectory();
                    if (!directory.exists()) {
                        directory.mkdirs();
                    }
                    File file = new File(path);
                    if (!C26117w.m106867s(file.getAbsolutePath())) {
                        Intent intent = new Intent(this, (Class<?>) OtherCloudSaveActivity.class);
                        intent.putExtra("uri", Uri.fromFile(file));
                        intent.addFlags(268435456);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(intent);
                        m40665h5(arrayList);
                        return;
                    }
                    return;
                }
                if (C26117w.m106852d(scheme, "content")) {
                    AbstractC34882z.create(new C10668c(data)).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new C10667b(stringExtra, stringExtra2));
                    return;
                }
                return;
            }
            finish();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_jump);
        m40659c5();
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

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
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
