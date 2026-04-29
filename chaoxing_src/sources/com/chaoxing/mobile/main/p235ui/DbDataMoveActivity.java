package com.chaoxing.mobile.main.p235ui;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.activity.C0264s;
import bf.C2964q;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.core.dao.AbstractC6770j;
import com.chaoxing.core.dao.C6761a;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.group.dao.C14158t;
import com.chaoxing.mobile.group.dao.C14159u;
import com.chaoxing.mobile.group.dao.C14162x;
import com.chaoxing.mobile.util.C22775j0;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;
import p693js.C35193g;
import p693js.C35195i;
import tg.C40283b;
import tg.C40284c;
import tg.C40285d;
import tg.C40290i;
import tg.C40291j;
import tg.C40303v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DbDataMoveActivity extends DefaultFragmentActivity {

    /* renamed from: g */
    public static Executor f60701g = C10881c.f36807b;

    /* renamed from: h */
    public static final String f60702h = "SP_DB_DATA_MOVE_SUCCESS";

    /* renamed from: a */
    public TextView f60703a;

    /* renamed from: b */
    public C40283b f60704b;

    /* renamed from: c */
    public C40284c f60705c;

    /* renamed from: d */
    public C40290i f60706d;

    /* renamed from: e */
    public C40285d f60707e;

    /* renamed from: f */
    public C40291j f60708f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.DbDataMoveActivity$a */
    public class AsyncTaskC17029a extends AsyncTask<Void, String, String> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ String doInBackground(Void[] params) throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strDoInBackground2 = doInBackground2(params);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strDoInBackground2;
        }

        public AsyncTaskC17029a() {
        }

        /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public String doInBackground2(Void... params) throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            SQLiteDatabase sQLiteDatabaseM163640h = DbDataMoveActivity.this.f60704b.m163640h();
            SQLiteDatabase sQLiteDatabaseM163641i = DbDataMoveActivity.this.f60706d.m163641i();
            moveDbData(sQLiteDatabaseM163640h, sQLiteDatabaseM163641i, new C40303v(), "正在优化笔记图片数据...");
            sQLiteDatabaseM163641i.close();
            SQLiteDatabase sQLiteDatabaseM163641i2 = DbDataMoveActivity.this.f60707e.m163641i();
            moveDbData(sQLiteDatabaseM163640h, sQLiteDatabaseM163641i2, new C35193g(), "正在优化通讯录部门数据...");
            moveDbData(sQLiteDatabaseM163640h, sQLiteDatabaseM163641i2, new C35195i(), "正在优化通讯录人员数据...");
            sQLiteDatabaseM163641i2.close();
            moveDbData(sQLiteDatabaseM163640h, DbDataMoveActivity.this.f60705c.m163641i(), new C2964q(), "正在聊天群人员数据...");
            sQLiteDatabaseM163641i.close();
            SQLiteDatabase sQLiteDatabaseM163641i3 = DbDataMoveActivity.this.f60708f.m163641i();
            moveDbData(sQLiteDatabaseM163640h, sQLiteDatabaseM163641i3, new C14158t(), "正在优化小组数据...");
            moveDbData(sQLiteDatabaseM163640h, sQLiteDatabaseM163641i3, new C14159u(), "正在优化话题列表置顶数据...");
            moveDbData(sQLiteDatabaseM163640h, sQLiteDatabaseM163641i3, new C14162x(), "正在优化话题列表数据...");
            sQLiteDatabaseM163641i3.close();
            sQLiteDatabaseM163640h.close();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(String s11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            DbDataMoveActivity.this.f60703a.setText("所有数据优化完成!");
            C22775j0.m91370i(DbDataMoveActivity.this, DbDataMoveActivity.f60702h, Boolean.TRUE);
            DbDataMoveActivity.this.startActivity(new Intent(DbDataMoveActivity.this, (Class<?>) MainTabActivity.class));
            DbDataMoveActivity.this.finish();
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(String... values) {
            DbDataMoveActivity.this.f60703a.setText(values[0]);
        }

        private void moveDbData(final SQLiteDatabase oldDb, final SQLiteDatabase newDb, final AbstractC6770j t_base, final String tip) {
            Cursor cursorQuery;
            String strMo4381c = t_base.mo4381c();
            String[] strArrM24581j = C6761a.m24581j(oldDb, strMo4381c);
            if (!C0264s.m968a(oldDb)) {
                cursorQuery = oldDb.query(strMo4381c, null, null, null, null, null, null);
            } else {
                cursorQuery = NBSSQLiteInstrumentation.query(oldDb, strMo4381c, null, null, null, null, null, null);
            }
            int count = cursorQuery.getCount();
            newDb.beginTransaction();
            NBSSQLiteInstrumentation.delete(newDb, strMo4381c, null, null);
            int i11 = 0;
            while (cursorQuery.moveToNext()) {
                ContentValues contentValues = new ContentValues();
                for (String str : strArrM24581j) {
                    contentValues.put(str, cursorQuery.getString(cursorQuery.getColumnIndex(str)));
                }
                NBSSQLiteInstrumentation.insert(newDb, strMo4381c, null, contentValues);
                i11++;
                if (i11 % 10 == 0) {
                    publishProgress(tip + " " + i11 + "/" + count);
                }
            }
            cursorQuery.close();
            newDb.setTransactionSuccessful();
            newDb.endTransaction();
        }
    }

    /* renamed from: b5 */
    public final void m65997b5() {
        new AsyncTaskC17029a().executeOnExecutor(f60701g, new Void[0]);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_db_data_move);
        this.f60703a = (TextView) C6783l.m24760j(this, C8207R.id.tvProgress);
        this.f60704b = C40283b.m163634g(this);
        this.f60705c = C40284c.m163644l(this);
        this.f60707e = C40285d.m163645l(this);
        this.f60706d = C40290i.m163650l(this);
        this.f60708f = C40291j.m163651l(this);
        m65997b5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
