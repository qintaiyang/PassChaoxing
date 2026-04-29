package com.chaoxing.mobile.settings;

import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.DialogC16266c;
import com.chaoxing.mobile.settings.BackupActivity;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.util.C22803x0;
import com.google.android.material.appbar.MaterialToolbar;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class BackupActivity extends AppCompatActivity {

    /* renamed from: j */
    public static final int f80896j = 100;

    /* renamed from: k */
    public static final String f80897k = "BackupActivity";

    /* renamed from: l */
    public static final int f80898l = 1;

    /* renamed from: m */
    public static final int f80899m = 2;

    /* renamed from: n */
    public static final int f80900n = 3;

    /* renamed from: o */
    public static final int f80901o = 4;

    /* renamed from: p */
    public static final int f80902p = 5;

    /* renamed from: a */
    public TextView f80903a;

    /* renamed from: b */
    public Button f80904b;

    /* renamed from: c */
    public Button f80905c;

    /* renamed from: d */
    public TextView f80906d;

    /* renamed from: f */
    public TextView f80908f;

    /* renamed from: i */
    public DialogC16266c f80911i;

    /* renamed from: e */
    public List<C21909b> f80907e = new ArrayList();

    /* renamed from: g */
    public long f80909g = 0;

    /* renamed from: h */
    public long f80910h = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.BackupActivity$a */
    public class C21908a extends Thread {
        public C21908a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            BackupActivity.this.f80909g = 0L;
            BackupActivity.this.f80910h = 0L;
            Iterator<C21909b> it = BackupActivity.this.f80907e.iterator();
            while (it.hasNext()) {
                File file = new File(it.next().f80912a);
                if (file.exists()) {
                    BackupActivity.this.m87489j5(file);
                }
            }
            C6335d.m22919d().m23008u().mo22905d(BackupActivity.f80897k, "总文件个数：" + BackupActivity.this.f80909g);
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("总文件大小：");
            BackupActivity backupActivity = BackupActivity.this;
            sb2.append(backupActivity.m87493s5(backupActivity.f80910h));
            abstractC6346oM23008u.mo22905d(BackupActivity.f80897k, sb2.toString());
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            final long blockSizeLong = statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
            if (blockSizeLong < BackupActivity.this.f80910h) {
                BackupActivity.this.runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.settings.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        Toast.makeText(BackupActivity.this, "存储空间不足，无法备份", 0).show();
                    }
                });
            } else {
                BackupActivity.this.runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.settings.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        BackupActivity.C21908a.m87496a(this.f81239a, blockSizeLong);
                    }
                });
            }
        }

        /* renamed from: a */
        public static /* synthetic */ void m87496a(C21908a c21908a, long j11) {
            c21908a.getClass();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("需要备份的文件个数:");
            sb2.append(BackupActivity.this.f80909g);
            sb2.append("\n");
            sb2.append("预估需要的存储空间大小:");
            BackupActivity backupActivity = BackupActivity.this;
            sb2.append(backupActivity.m87493s5(backupActivity.f80910h));
            sb2.append("\n");
            sb2.append("手机可用的存储空间:");
            sb2.append(BackupActivity.this.m87493s5(j11));
            BackupActivity.this.f80908f.setText(sb2);
            BackupActivity.this.f80904b.setEnabled(true);
            BackupActivity.this.f80905c.setText("计算文件大小");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.BackupActivity$b */
    public static class C21909b {

        /* renamed from: a */
        public String f80912a;

        /* renamed from: b */
        public boolean f80913b;

        /* renamed from: c */
        public int f80914c;

        /* renamed from: d */
        public boolean f80915d;

        @NonNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f80912a);
            sb2.append(" 可以访问: ");
            sb2.append(this.f80913b ? "是" : "否");
            return sb2.toString();
        }

        public C21909b(String path, boolean access, int location, boolean isdir) {
            this.f80912a = path;
            this.f80913b = access;
            this.f80914c = location;
            this.f80915d = isdir;
        }
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m87479a5(final BackupActivity backupActivity) {
        for (C21909b c21909b : backupActivity.f80907e) {
            c21909b.f80913b = new File(c21909b.f80912a).exists();
        }
        backupActivity.runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.settings.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f81230a.m87488w5();
            }
        });
    }

    /* renamed from: t5 */
    private void m87487t5() {
        ActivityCompat.requestPermissions(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 100);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w5 */
    public void m87488w5() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<C21909b> it = this.f80907e.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().toString());
            sb2.append("\n");
        }
        this.f80903a.setText(sb2.toString());
    }

    /* renamed from: l5 */
    public void m87490l5() {
        DialogC16266c dialogC16266c = this.f80911i;
        if (dialogC16266c == null || !dialogC16266c.isShowing()) {
            return;
        }
        this.f80911i.m62934d(null);
        this.f80911i.dismiss();
    }

    /* renamed from: n5 */
    public final boolean m87491n5() {
        return ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    /* renamed from: s5 */
    public final String m87493s5(long sizeInBytes) {
        if (sizeInBytes >= 1024) {
            return sizeInBytes < 1048576 ? String.format("%.2f KB", Double.valueOf(sizeInBytes / 1024.0d)) : sizeInBytes < 1073741824 ? String.format("%.2f MB", Double.valueOf(sizeInBytes / 1048576.0d)) : String.format("%.2f GB", Double.valueOf(sizeInBytes / 1.073741824E9d));
        }
        return sizeInBytes + " 字节";
    }

    /* renamed from: u5 */
    public void m87494u5() throws Resources.NotFoundException {
        if (this.f80911i == null) {
            this.f80911i = new DialogC16266c(this);
        }
        this.f80911i.m62934d("备份中,请不要退出页面");
        this.f80911i.setCancelable(false);
        this.f80911i.setCanceledOnTouchOutside(false);
        this.f80911i.show();
    }

    /* renamed from: O4 */
    public static /* synthetic */ void m87473O4(BackupActivity backupActivity, View view) throws Resources.NotFoundException {
        backupActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (backupActivity.m87491n5()) {
            backupActivity.m87495v5();
        } else {
            backupActivity.m87487t5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m87475T4(BackupActivity backupActivity, String str) {
        backupActivity.getClass();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("备份成功:");
        sb2.append(str);
        sb2.append("\n");
        File file = new File(str);
        if (file.exists()) {
            String strM87493s5 = backupActivity.m87493s5(file.length());
            sb2.append("文件大小: ");
            sb2.append(strM87493s5);
            sb2.append("\n");
        } else {
            sb2.setLength(0);
            sb2.append("备份失败，请重试,没有生成zip文件");
        }
        backupActivity.f80906d.setText(sb2);
        backupActivity.m87490l5();
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m87476U4(BackupActivity backupActivity, View view) {
        backupActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        backupActivity.getOnBackPressedDispatcher().onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m87477W4(BackupActivity backupActivity, Exception exc) {
        backupActivity.getClass();
        StringBuilder sb2 = new StringBuilder();
        sb2.setLength(0);
        sb2.append("备份失败,err->");
        sb2.append(exc.getMessage());
        backupActivity.f80906d.setText(sb2);
        backupActivity.m87490l5();
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m87478X4(final BackupActivity backupActivity) {
        File file;
        String packageName = backupActivity.getPackageName();
        File file2 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), packageName);
        if (!file2.exists()) {
            file2.mkdirs();
        } else {
            C22784o.m91409i(file2);
            C6335d.m22919d().m23008u().mo22905d(f80897k, "删除旧文件");
            if (!file2.exists()) {
                file2.mkdirs();
            }
        }
        File file3 = new File(file2, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        File file4 = new File(file3, "data");
        if (!file4.exists()) {
            file4.mkdirs();
        }
        File file5 = new File(file3, "obb");
        if (!file5.exists()) {
            file5.mkdirs();
        }
        File file6 = new File(file2, "ce");
        if (!file6.exists()) {
            file6.mkdirs();
        }
        File file7 = new File(file6, "files");
        if (!file7.exists()) {
            file7.mkdirs();
        }
        File file8 = new File(file2, SocializeProtocolConstants.PROTOCOL_KEY_DE);
        if (!file8.exists()) {
            file8.mkdirs();
        }
        for (C21909b c21909b : backupActivity.f80907e) {
            File file9 = new File(c21909b.f80912a);
            boolean zExists = file9.exists();
            c21909b.f80913b = zExists;
            if (zExists) {
                String name = file9.getName();
                int i11 = c21909b.f80914c;
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 != 4) {
                                if (i11 != 5) {
                                    file = null;
                                } else {
                                    file = new File(file7, name);
                                }
                            } else {
                                file = new File(file5, name);
                            }
                        } else {
                            file = new File(file4, name);
                        }
                    } else {
                        file = new File(file8, name);
                    }
                } else {
                    file = new File(file6, name);
                }
                if (file != null) {
                    try {
                        backupActivity.m87492q5(file9, file);
                    } catch (Exception e11) {
                        C6335d.m22919d().m23008u().mo22955z(f80897k, e11);
                    }
                }
            }
        }
        String absolutePath = file2.getAbsolutePath();
        final String str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/chaoxing/" + packageName + ".zip";
        try {
            File file10 = new File(str);
            if (file10.exists()) {
                C6335d.m22919d().m23008u().mo22905d(f80897k, "存在旧的备份文件，删除->" + file10.delete());
            }
            C6335d.m22919d().m23008u().mo22905d(f80897k, "备份源:" + absolutePath);
            C6335d.m22919d().m23008u().mo22905d(f80897k, "备份目标:" + str);
            String strM91566l = C22803x0.m91566l(absolutePath, str, "");
            C6335d.m22919d().m23008u().mo22905d(f80897k, "备份成功->" + strM91566l);
            C22784o.m91409i(new File(absolutePath));
            backupActivity.runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.settings.l
                @Override // java.lang.Runnable
                public final void run() {
                    BackupActivity.m87475T4(this.f81236a, str);
                }
            });
        } catch (Exception e12) {
            C6335d.m22919d().m23008u().mo22955z(f80897k, e12);
            backupActivity.runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.settings.e
                @Override // java.lang.Runnable
                public final void run() {
                    BackupActivity.m87477W4(this.f81226a, e12);
                }
            });
        }
    }

    /* renamed from: b5 */
    public static /* synthetic */ void m87480b5(BackupActivity backupActivity, View view) {
        backupActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        backupActivity.f80905c.setText("正在计算文件大小...");
        backupActivity.new C21908a().start();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: j5 */
    public final void m87489j5(File src) {
        if (src.isDirectory()) {
            File[] fileArrListFiles = src.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    m87489j5(file);
                }
                return;
            }
            return;
        }
        this.f80909g++;
        this.f80910h += src.length();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_backup);
        this.f80903a = (TextView) findViewById(C8207R.id.text_todo_list);
        this.f80904b = (Button) findViewById(C8207R.id.btn_backup);
        this.f80905c = (Button) findViewById(C8207R.id.btn_backup_wait);
        this.f80906d = (TextView) findViewById(C8207R.id.text_backup_result);
        this.f80908f = (TextView) findViewById(C8207R.id.text_backup_size);
        String packageName = getPackageName();
        ((MaterialToolbar) findViewById(C8207R.id.toolbar)).setNavigationOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.settings.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BackupActivity.m87476U4(this.f81232a, view);
            }
        });
        this.f80907e.add(new C21909b("data/data/" + packageName + "/databases/", false, 1, true));
        this.f80907e.add(new C21909b("data/data/" + packageName + "/files/easemobDB/", false, 5, true));
        this.f80907e.add(new C21909b("data/data/" + packageName + "/files/easemobDBPW/", false, 5, true));
        this.f80907e.add(new C21909b("data/data/" + packageName + "/files/em_ap_config.json", false, 5, true));
        this.f80907e.add(new C21909b("data/data/" + packageName + "/files/em_config.json", false, 5, false));
        this.f80907e.add(new C21909b("data/data/" + packageName + "/files/server.json", false, 5, false));
        this.f80907e.add(new C21909b(Environment.getExternalStorageDirectory() + "/Android/data/" + packageName + "/cache/", false, 3, true));
        this.f80907e.add(new C21909b(Environment.getExternalStorageDirectory() + "/Android/data/" + packageName + "/cx-dev#cxstudy/", false, 3, true));
        this.f80907e.add(new C21909b(Environment.getExternalStorageDirectory() + "/Android/data/" + packageName + "/files/", false, 3, true));
        new Thread(new Runnable() { // from class: com.chaoxing.mobile.settings.i
            @Override // java.lang.Runnable
            public final void run() {
                BackupActivity.m87479a5(this.f81233a);
            }
        }).start();
        this.f80905c.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.settings.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BackupActivity.m87480b5(this.f81234a, view);
            }
        });
        this.f80904b.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.settings.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                BackupActivity.m87473O4(this.f81235a, view);
            }
        });
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) throws Resources.NotFoundException {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 100) {
            if (grantResults.length > 0 && grantResults[0] == 0) {
                Toast.makeText(this, "权限已授予，开始备份", 0).show();
                m87495v5();
            } else {
                Toast.makeText(this, "存储权限被拒绝，无法进行备份", 0).show();
            }
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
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

    /* renamed from: q5 */
    public final void m87492q5(File src, File dest) throws IOException {
        if (src.isDirectory()) {
            if (!dest.exists()) {
                dest.mkdirs();
            }
            String[] list = src.list();
            if (list != null) {
                for (String str : list) {
                    m87492q5(new File(src, str), new File(dest, str));
                }
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            if (!dest.exists() || !dest.isDirectory()) {
                Path parent = dest.toPath().getParent();
                if (parent != null && !Files.exists(parent, new LinkOption[0])) {
                    Files.createDirectories(parent, new FileAttribute[0]);
                }
                C6335d.m22919d().mo22905d(f80897k, "srcFile->" + src.toPath());
                C6335d.m22919d().mo22905d(f80897k, "destFile->" + dest.toPath());
                C22784o.m91408h(src, dest);
                return;
            }
            C6335d.m22919d().m23008u().mo22905d(f80897k, "目标路径是一个目录而非文件: " + dest.getAbsolutePath());
        }
    }

    /* renamed from: v5 */
    public final void m87495v5() throws Resources.NotFoundException {
        m87494u5();
        new Thread(new Runnable() { // from class: com.chaoxing.mobile.settings.g
            @Override // java.lang.Runnable
            public final void run() {
                BackupActivity.m87478X4(this.f81231a);
            }
        }).start();
    }
}
