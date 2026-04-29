package com.chaoxing.mobile.note.p238ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.p238ui.NoteBookEditFragment;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteBookEditActivity extends BaseActivity {
    /* renamed from: T4 */
    public static void m69960T4(Fragment fragment, Activity activity, NoteBook parentNotebook, int requestCode) {
        NoteBookEditFragment.Params params = new NoteBookEditFragment.Params();
        if (parentNotebook != null) {
            params.pNoteBook = parentNotebook;
        }
        m69965b5(fragment, activity, params, requestCode);
    }

    /* renamed from: U4 */
    public static void m69961U4(Fragment fragment, Activity activity, NoteBook parentNotebook, int openedState, int from, int requestCode) {
        NoteBookEditFragment.Params params = new NoteBookEditFragment.Params();
        params.pNoteBook = parentNotebook;
        params.openedState = openedState;
        params.from = from;
        m69965b5(fragment, activity, params, requestCode);
    }

    /* renamed from: W4 */
    public static void m69962W4(Fragment fragment, Activity activity, NoteBook parentNotebook, NoteBook hejiNoteBook, double sort, int requestCode) {
        NoteBookEditFragment.Params params = new NoteBookEditFragment.Params();
        if (parentNotebook != null) {
            params.pNoteBook = parentNotebook;
        }
        params.hejiNoteBook = hejiNoteBook;
        params.sort = sort;
        m69965b5(fragment, activity, params, requestCode);
    }

    /* renamed from: X4 */
    public static void m69963X4(Fragment fragment, Activity activity, NoteBook noteBook, NoteBook parentNotebook, int requestCode) {
        NoteBookEditFragment.Params params = new NoteBookEditFragment.Params();
        params.pNoteBook = parentNotebook;
        params.noteBook = noteBook;
        m69965b5(fragment, activity, params, requestCode);
    }

    /* renamed from: a5 */
    public static void m69964a5(Fragment fragment, Activity activity, NoteBook noteBook, NoteBook parentNotebook, NoteBook hejiNoteBook, int requestCode) {
        NoteBookEditFragment.Params params = new NoteBookEditFragment.Params();
        params.pNoteBook = parentNotebook;
        params.hejiNoteBook = hejiNoteBook;
        params.noteBook = noteBook;
        m69965b5(fragment, activity, params, requestCode);
    }

    /* renamed from: b5 */
    public static void m69965b5(Fragment fragment, Activity activity, NoteBookEditFragment.Params params, int requestCode) {
        if (fragment == null && activity == null) {
            return;
        }
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        Intent intent = new Intent(activity, (Class<?>) NoteBookEditActivity.class);
        if (params != null) {
            intent.putExtra("params", params);
        }
        if (fragment != null) {
            fragment.startActivityForResult(intent, requestCode);
        } else {
            activity.startActivityForResult(intent, requestCode);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.activity_fragment_container);
        Bundle extras = getIntent().getExtras();
        NoteBookEditFragment noteBookEditFragment = new NoteBookEditFragment();
        noteBookEditFragment.setArguments(extras);
        getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_container, noteBookEditFragment).commitAllowingStateLoss();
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
