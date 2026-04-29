package com.chaoxing.mobile.note.p238ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.Note;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import jm.C35167g;
import p509d9.InterfaceC32467c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CreateNoteActivity extends BaseActivity {

    /* renamed from: a */
    public CreateNoteFragment f63066a;

    /* renamed from: b */
    public CreateNoteEditorFragment f63067b;

    /* renamed from: c */
    public CreateCooperateNoteEditorFragment f63068c;

    /* renamed from: d */
    public Note f63069d;

    /* renamed from: e */
    public String f63070e = "";

    /* renamed from: f */
    public boolean f63071f = false;

    /* renamed from: g */
    public boolean f63072g = true;

    /* renamed from: h */
    public boolean f63073h = false;

    /* renamed from: T4 */
    private void m68497T4() {
        DataHolder dataHolderM31229e;
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f63070e = extras.getString("noteId");
            this.f63072g = extras.getBoolean("isEditDraft", true);
            this.f63071f = extras.getBoolean("useNewEditor", false);
            this.f63073h = extras.getBoolean(NewCommonHtmlEditorFragment.f25548R1, false);
            C6335d.m22919d().m23008u().mo22909i("console", "-----doCreate----isCooperateNoteNew===" + this.f63073h + "-----isEditDraft===" + this.f63072g + "-----mNoteId===" + this.f63070e + "--useNewEditor==" + this.f63071f);
            String string = extras.getString("_note_holder_id");
            if (!TextUtils.isEmpty(string) && (dataHolderM31229e = DataHolder.m31229e(string, Note.class)) != null) {
                this.f63069d = (Note) dataHolderM31229e.m31236f();
            }
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("-----doCreate----cid===");
            Note note = this.f63069d;
            sb2.append(note == null ? this.f63070e : note.getCid());
            abstractC6346oM23008u.mo22909i("console", sb2.toString());
        }
        Note note2 = this.f63069d;
        if (note2 != null) {
            if (this.f63073h) {
                this.f63068c = new CreateCooperateNoteEditorFragment();
                Bundle extras2 = getIntent().getExtras();
                if (this.f63069d != null && extras2 != null) {
                    extras2.putString("_note_holder_id", DataHolder.m31235r(this, Note.class).m31239k(this.f63069d).m31238j(true).m31237g());
                }
                this.f63068c.setArguments(extras2);
                getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_container, this.f63068c).commitAllowingStateLoss();
                return;
            }
            if (!TextUtils.isEmpty(note2.getEditorId())) {
                this.f63067b = new CreateNoteEditorFragment();
                Bundle extras3 = getIntent().getExtras();
                if (this.f63069d != null && extras3 != null) {
                    extras3.putString("_note_holder_id", DataHolder.m31235r(this, Note.class).m31239k(this.f63069d).m31238j(true).m31237g());
                }
                this.f63067b.setArguments(extras3);
                getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_container, this.f63067b).commitAllowingStateLoss();
                return;
            }
            if (this.f63071f) {
                this.f63067b = new CreateNoteEditorFragment();
                Bundle extras4 = getIntent().getExtras();
                if (this.f63069d != null && extras4 != null) {
                    extras4.putString("_note_holder_id", DataHolder.m31235r(this, Note.class).m31239k(this.f63069d).m31238j(true).m31237g());
                }
                this.f63067b.setArguments(extras4);
                getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_container, this.f63067b).commitAllowingStateLoss();
                return;
            }
            this.f63066a = new CreateNoteFragment();
            Bundle extras5 = getIntent().getExtras();
            if (this.f63069d != null && extras5 != null) {
                extras5.putString("_note_holder_id", DataHolder.m31235r(this, Note.class).m31239k(this.f63069d).m31238j(true).m31237g());
            }
            this.f63066a.setArguments(extras5);
            getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_container, this.f63066a).commitAllowingStateLoss();
            return;
        }
        if (TextUtils.isEmpty(this.f63070e)) {
            C35167g.m139737c();
            if (this.f63073h) {
                this.f63068c = new CreateCooperateNoteEditorFragment();
                this.f63068c.setArguments(getIntent().getExtras());
                getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_container, this.f63068c).commitAllowingStateLoss();
                return;
            } else if (this.f63071f) {
                this.f63067b = new CreateNoteEditorFragment();
                this.f63067b.setArguments(getIntent().getExtras());
                getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_container, this.f63067b).commitAllowingStateLoss();
                return;
            } else {
                CreateNoteFragment createNoteFragment = new CreateNoteFragment();
                this.f63066a = createNoteFragment;
                createNoteFragment.setArguments(getIntent().getExtras());
                getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_container, this.f63066a).commitAllowingStateLoss();
                return;
            }
        }
        if (this.f63073h) {
            this.f63068c = new CreateCooperateNoteEditorFragment();
            Bundle extras6 = getIntent().getExtras();
            if (this.f63069d != null && extras6 != null) {
                extras6.putString("_note_holder_id", DataHolder.m31235r(this, Note.class).m31239k(this.f63069d).m31238j(true).m31237g());
            }
            this.f63068c.setArguments(extras6);
            getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_container, this.f63068c).commitAllowingStateLoss();
            return;
        }
        Note note3 = this.f63069d;
        if (note3 != null && !TextUtils.isEmpty(note3.getEditorId())) {
            C35167g.m139740f();
            this.f63067b = new CreateNoteEditorFragment();
            Bundle extras7 = getIntent().getExtras();
            if (this.f63069d != null && extras7 != null) {
                extras7.putString("_note_holder_id", DataHolder.m31235r(this, Note.class).m31239k(this.f63069d).m31238j(true).m31237g());
            }
            this.f63067b.setArguments(extras7);
            getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_container, this.f63067b).commitAllowingStateLoss();
            return;
        }
        if (this.f63071f) {
            C35167g.m139737c();
            this.f63067b = new CreateNoteEditorFragment();
            Bundle extras8 = getIntent().getExtras();
            if (this.f63069d != null) {
                extras8.putString("_note_holder_id", DataHolder.m31235r(this, Note.class).m31239k(this.f63069d).m31238j(true).m31237g());
            }
            this.f63067b.setArguments(extras8);
            getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_container, this.f63067b).commitAllowingStateLoss();
            return;
        }
        C35167g.m139737c();
        this.f63066a = new CreateNoteFragment();
        Bundle extras9 = getIntent().getExtras();
        if (this.f63069d != null && extras9 != null) {
            extras9.putString("_note_holder_id", DataHolder.m31235r(this, Note.class).m31239k(this.f63069d).m31238j(true).m31237g());
        }
        this.f63066a.setArguments(extras9);
        getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_container, this.f63066a).commitAllowingStateLoss();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        CreateNoteEditorFragment createNoteEditorFragment = this.f63067b;
        if (createNoteEditorFragment != null) {
            this.f63072g = createNoteEditorFragment.m68685lc();
        }
        CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = this.f63068c;
        if (createCooperateNoteEditorFragment != null) {
            this.f63072g = createCooperateNoteEditorFragment.m68426oc();
        }
        outState.putBoolean("isEditDraft", this.f63072g);
        C6335d.m22919d().m23008u().mo22909i("console", "-----onSaveInstanceState----isEditDraft===" + this.f63072g);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        if (fragments != null) {
            for (Fragment fragment : fragments) {
                if (fragment != 0 && fragment.isAdded() && (fragment instanceof InterfaceC32467c)) {
                    InterfaceC32467c interfaceC32467c = (InterfaceC32467c) fragment;
                    if (interfaceC32467c.hasPrevious()) {
                        interfaceC32467c.onBackPressed();
                    }
                }
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        supportRequestWindowFeature(10);
        setContentView(C25727R.layout.activity_fragment_container);
        C8121c.m31110c(this).m31129n(false);
        if (savedInstanceState != null && savedInstanceState.containsKey("isEditDraft")) {
            getIntent().putExtra("isEditDraft", savedInstanceState.getBoolean("isEditDraft"));
        }
        m68497T4();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        CreateNoteEditorFragment createNoteEditorFragment = this.f63067b;
        if (createNoteEditorFragment != null && intent != null) {
            createNoteEditorFragment.m68687rc(intent);
        }
        CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = this.f63068c;
        if (createCooperateNoteEditorFragment != null && intent != null) {
            createCooperateNoteEditorFragment.m68430uc(intent);
        }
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

    @Override // android.app.Activity
    public void onSaveInstanceState(@NonNull Bundle outState, @NonNull PersistableBundle outPersistentState) {
        super.onSaveInstanceState(outState, outPersistentState);
        CreateNoteEditorFragment createNoteEditorFragment = this.f63067b;
        if (createNoteEditorFragment != null) {
            this.f63072g = createNoteEditorFragment.m68685lc();
        }
        CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = this.f63068c;
        if (createCooperateNoteEditorFragment != null) {
            this.f63072g = createCooperateNoteEditorFragment.m68426oc();
        }
        outState.putBoolean("isEditDraft", this.f63072g);
        C6335d.m22919d().m23008u().mo22909i("console", "-----onSaveInstanceState----isEditDraft===" + this.f63072g);
    }
}
