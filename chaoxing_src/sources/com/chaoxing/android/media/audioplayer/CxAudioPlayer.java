package com.chaoxing.android.media.audioplayer;

import android.content.Context;
import android.media.AudioAttributes;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.android.media.audioplayer.C6425y;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CxAudioPlayer {

    /* renamed from: A */
    public static final int f19572A = 1;

    /* renamed from: B */
    public static final int f19573B = 2;

    /* renamed from: C */
    public static final int f19574C = 0;

    /* renamed from: y */
    public static final String f19575y = "CxAudioPlayer";

    /* renamed from: z */
    public static final int f19576z = 0;

    /* renamed from: a */
    public final String f19577a;

    /* renamed from: b */
    public final Context f19578b;

    /* renamed from: c */
    public String f19579c;

    /* renamed from: d */
    public final List<Audio> f19580d;

    /* renamed from: e */
    public int f19581e;

    /* renamed from: f */
    public final Map<String, String> f19582f;

    /* renamed from: g */
    public int f19583g;

    /* renamed from: h */
    public int f19584h;

    /* renamed from: i */
    public boolean f19585i;

    /* renamed from: j */
    public final List<InterfaceC6376m> f19586j;

    /* renamed from: k */
    public final List<InterfaceC6374k> f19587k;

    /* renamed from: l */
    public final List<InterfaceC6373j> f19588l;

    /* renamed from: m */
    public final List<InterfaceC6378o> f19589m;

    /* renamed from: n */
    public final List<InterfaceC6375l> f19590n;

    /* renamed from: o */
    public InterfaceC6367d f19591o;

    /* renamed from: p */
    public AudioAttributes f19592p;

    /* renamed from: q */
    public int f19593q;

    /* renamed from: r */
    public final List<InterfaceC6372i> f19594r;

    /* renamed from: s */
    public final List<InterfaceC6377n> f19595s;

    /* renamed from: t */
    public final List<Audio> f19596t;

    /* renamed from: u */
    public final Random f19597u;

    /* renamed from: v */
    public C6425y f19598v;

    /* renamed from: w */
    public boolean f19599w;

    /* renamed from: x */
    public final C6425y.j f19600x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.CxAudioPlayer$a */
    public class C6360a implements C6425y.j {

        /* renamed from: b */
        public static final /* synthetic */ boolean f19604b = false;

        public C6360a() {
        }

        @Override // com.chaoxing.android.media.audioplayer.C6425y.j
        /* renamed from: a */
        public void mo23114a(@NonNull C6425y c6425y) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            int iM23058G = CxAudioPlayer.this.m23058G();
            Audio audioM23057F = CxAudioPlayer.this.m23057F();
            Iterator it = CxAudioPlayer.this.f19587k.iterator();
            while (it.hasNext()) {
                ((InterfaceC6374k) it.next()).mo23171c(CxAudioPlayer.this, iM23058G, audioM23057F);
            }
            if (CxAudioPlayer.this.f19585i) {
                if (CxAudioPlayer.this.f19584h == 1) {
                    CxAudioPlayer.this.m23081d0();
                } else if (CxAudioPlayer.this.m23061J()) {
                    CxAudioPlayer.this.m23100o0();
                } else {
                    CxAudioPlayer.this.m23104q0();
                }
            }
        }

        @Override // com.chaoxing.android.media.audioplayer.C6425y.j
        /* renamed from: b */
        public void mo23115b(@NonNull C6425y c6425y) {
            int iM23058G = CxAudioPlayer.this.m23058G();
            Audio audioM23057F = CxAudioPlayer.this.m23057F();
            Iterator it = CxAudioPlayer.this.f19587k.iterator();
            while (it.hasNext()) {
                ((InterfaceC6374k) it.next()).mo23172d(CxAudioPlayer.this, iM23058G, audioM23057F);
            }
        }

        @Override // com.chaoxing.android.media.audioplayer.C6425y.j
        /* renamed from: c */
        public void mo23116c(@NonNull C6425y c6425y) {
            int iM23058G = CxAudioPlayer.this.m23058G();
            Audio audioM23057F = CxAudioPlayer.this.m23057F();
            Iterator it = CxAudioPlayer.this.f19587k.iterator();
            while (it.hasNext()) {
                ((InterfaceC6374k) it.next()).mo23170b(CxAudioPlayer.this, iM23058G, audioM23057F);
            }
        }

        @Override // com.chaoxing.android.media.audioplayer.C6425y.j
        /* renamed from: d */
        public void mo23117d(@NonNull C6425y c6425y) {
            int iM23058G = CxAudioPlayer.this.m23058G();
            Audio audioM23057F = CxAudioPlayer.this.m23057F();
            Iterator it = CxAudioPlayer.this.f19587k.iterator();
            while (it.hasNext()) {
                ((InterfaceC6374k) it.next()).mo23169a(CxAudioPlayer.this, iM23058G, audioM23057F);
            }
        }

        @Override // com.chaoxing.android.media.audioplayer.C6425y.j
        /* renamed from: e */
        public void mo23118e(@NonNull C6425y c6425y) {
            Iterator it = CxAudioPlayer.this.f19589m.iterator();
            while (it.hasNext()) {
                ((InterfaceC6378o) it.next()).mo23176a(CxAudioPlayer.this);
            }
        }

        @Override // com.chaoxing.android.media.audioplayer.C6425y.j
        /* renamed from: f */
        public void mo23119f(@NonNull C6425y c6425y, String str) {
            Iterator it = CxAudioPlayer.this.f19588l.iterator();
            while (it.hasNext()) {
                ((InterfaceC6373j) it.next()).mo23168a(CxAudioPlayer.this, str);
            }
        }

        @Override // com.chaoxing.android.media.audioplayer.C6425y.j
        /* renamed from: g */
        public void mo23120g(@NonNull C6425y c6425y, int i11, int i12) {
            int iM23058G = CxAudioPlayer.this.m23058G();
            Audio audioM23057F = CxAudioPlayer.this.m23057F();
            Iterator it = CxAudioPlayer.this.f19586j.iterator();
            while (it.hasNext()) {
                ((InterfaceC6376m) it.next()).mo23174a(CxAudioPlayer.this, iM23058G, audioM23057F, i11, i12);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.CxAudioPlayer$b */
    public static class C6361b {

        /* renamed from: a */
        public final Context f19606a;

        /* renamed from: b */
        public String f19607b;

        /* renamed from: d */
        public int f19609d;

        /* renamed from: f */
        public int f19611f;

        /* renamed from: g */
        public int f19612g;

        /* renamed from: h */
        public InterfaceC6367d f19613h;

        /* renamed from: l */
        public boolean f19617l;

        /* renamed from: c */
        public final List<Audio> f19608c = new ArrayList();

        /* renamed from: e */
        public final Map<String, String> f19610e = new HashMap();

        /* renamed from: i */
        public AudioAttributes f19614i = new AudioAttributes.Builder().setContentType(2).setUsage(1).build();

        /* renamed from: j */
        public int f19615j = 1;

        /* renamed from: k */
        public boolean f19616k = true;

        /* renamed from: m */
        public final List<InterfaceC6376m> f19618m = new ArrayList();

        /* renamed from: n */
        public final List<InterfaceC6374k> f19619n = new ArrayList();

        /* renamed from: o */
        public final List<InterfaceC6373j> f19620o = new ArrayList();

        /* renamed from: p */
        public final List<InterfaceC6378o> f19621p = new ArrayList();

        /* renamed from: q */
        public final List<InterfaceC6375l> f19622q = new ArrayList();

        /* renamed from: r */
        public final List<InterfaceC6372i> f19623r = new ArrayList();

        /* renamed from: s */
        public final List<InterfaceC6377n> f19624s = new ArrayList();

        @NonNull
        /* renamed from: A */
        public C6361b m23140A(@NonNull InterfaceC6378o interfaceC6378o) {
            this.f19621p.add(interfaceC6378o);
            return this;
        }

        @NonNull
        /* renamed from: B */
        public C6361b m23141B(@NonNull InterfaceC6375l interfaceC6375l) {
            this.f19622q.add(interfaceC6375l);
            return this;
        }

        @NonNull
        /* renamed from: C */
        public CxAudioPlayer m23142C() {
            return new CxAudioPlayer(this, null);
        }

        @NonNull
        /* renamed from: D */
        public C6361b m23143D(@NonNull AudioAttributes audioAttributes) {
            this.f19614i = audioAttributes;
            return this;
        }

        @NonNull
        /* renamed from: E */
        public C6361b m23144E(int i11) {
            this.f19615j = i11;
            return this;
        }

        @NonNull
        /* renamed from: F */
        public C6361b m23145F(boolean z11) {
            this.f19616k = z11;
            return this;
        }

        @NonNull
        /* renamed from: G */
        public C6361b m23146G(@NonNull InterfaceC6367d interfaceC6367d) {
            this.f19613h = interfaceC6367d;
            return this;
        }

        @NonNull
        /* renamed from: H */
        public C6361b m23147H(@NonNull Map<String, String> map) {
            this.f19610e.clear();
            this.f19610e.putAll(map);
            return this;
        }

        @NonNull
        /* renamed from: I */
        public C6361b m23148I(int i11) {
            this.f19612g = i11;
            return this;
        }

        @NonNull
        /* renamed from: J */
        public C6361b m23149J(int i11) {
            this.f19609d = i11;
            return this;
        }

        @NonNull
        /* renamed from: K */
        public C6361b m23150K(@NonNull List<Audio> list, int i11) {
            this.f19608c.clear();
            this.f19608c.addAll(list);
            this.f19609d = i11;
            return this;
        }

        @NonNull
        /* renamed from: L */
        public C6361b m23151L(boolean z11) {
            this.f19617l = z11;
            return this;
        }

        @NonNull
        /* renamed from: M */
        public C6361b m23152M(int i11) {
            this.f19611f = i11;
            return this;
        }

        @NonNull
        /* renamed from: N */
        public C6361b m23153N(@Nullable String str) {
            this.f19607b = str;
            return this;
        }

        @NonNull
        /* renamed from: t */
        public C6361b m23154t(@NonNull Audio audio) {
            this.f19608c.add(audio);
            return this;
        }

        @NonNull
        /* renamed from: u */
        public C6361b m23155u(@NonNull String str, @NonNull String str2) {
            this.f19610e.put(str, str2);
            return this;
        }

        @NonNull
        /* renamed from: v */
        public C6361b m23156v(@NonNull InterfaceC6372i interfaceC6372i) {
            this.f19623r.add(interfaceC6372i);
            return this;
        }

        @NonNull
        /* renamed from: w */
        public C6361b m23157w(@NonNull InterfaceC6373j interfaceC6373j) {
            this.f19620o.add(interfaceC6373j);
            return this;
        }

        @NonNull
        /* renamed from: x */
        public C6361b m23158x(@NonNull InterfaceC6374k interfaceC6374k) {
            this.f19619n.add(interfaceC6374k);
            return this;
        }

        @NonNull
        /* renamed from: y */
        public C6361b m23159y(@NonNull InterfaceC6376m interfaceC6376m) {
            this.f19618m.add(interfaceC6376m);
            return this;
        }

        @NonNull
        /* renamed from: z */
        public C6361b m23160z(@NonNull InterfaceC6377n interfaceC6377n) {
            this.f19624s.add(interfaceC6377n);
            return this;
        }

        public C6361b(@NonNull Context context) {
            this.f19606a = context.getApplicationContext();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.chaoxing.android.media.audioplayer.CxAudioPlayer$c */
    public @interface InterfaceC6362c {
    }

    public /* synthetic */ CxAudioPlayer(C6361b c6361b, C6360a c6360a) {
        this(c6361b);
    }

    /* renamed from: R */
    public void m23069R(@NonNull List<Audio> list) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        m23072U(list, false);
    }

    /* renamed from: S */
    public void m23070S(@NonNull List<Audio> list, int i11) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        m23071T(list, i11, false);
    }

    /* renamed from: n0 */
    public void m23098n0(@NonNull Audio audio) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        int i11 = 0;
        while (true) {
            if (i11 >= this.f19596t.size()) {
                i11 = -1;
                break;
            } else if (Objects.equals(audio.getId(), this.f19596t.get(i11).getId())) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 != -1) {
            m23068Q(i11);
        }
    }

    public CxAudioPlayer(C6361b c6361b) {
        this.f19577a = UUID.randomUUID().toString();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f19580d = copyOnWriteArrayList;
        HashMap map = new HashMap();
        this.f19582f = map;
        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        this.f19586j = copyOnWriteArrayList2;
        CopyOnWriteArrayList copyOnWriteArrayList3 = new CopyOnWriteArrayList();
        this.f19587k = copyOnWriteArrayList3;
        CopyOnWriteArrayList copyOnWriteArrayList4 = new CopyOnWriteArrayList();
        this.f19588l = copyOnWriteArrayList4;
        CopyOnWriteArrayList copyOnWriteArrayList5 = new CopyOnWriteArrayList();
        this.f19589m = copyOnWriteArrayList5;
        CopyOnWriteArrayList copyOnWriteArrayList6 = new CopyOnWriteArrayList();
        this.f19590n = copyOnWriteArrayList6;
        CopyOnWriteArrayList copyOnWriteArrayList7 = new CopyOnWriteArrayList();
        this.f19594r = copyOnWriteArrayList7;
        CopyOnWriteArrayList copyOnWriteArrayList8 = new CopyOnWriteArrayList();
        this.f19595s = copyOnWriteArrayList8;
        this.f19596t = new CopyOnWriteArrayList();
        this.f19597u = new Random();
        this.f19600x = new C6360a();
        this.f19578b = c6361b.f19606a;
        this.f19579c = c6361b.f19607b;
        copyOnWriteArrayList.clear();
        copyOnWriteArrayList.addAll(c6361b.f19608c);
        this.f19581e = c6361b.f19609d;
        map.clear();
        map.putAll(c6361b.f19610e);
        this.f19583g = c6361b.f19611f;
        this.f19584h = c6361b.f19612g;
        this.f19585i = c6361b.f19616k;
        this.f19599w = c6361b.f19617l;
        copyOnWriteArrayList2.addAll(c6361b.f19618m);
        copyOnWriteArrayList3.addAll(c6361b.f19619n);
        copyOnWriteArrayList4.addAll(c6361b.f19620o);
        copyOnWriteArrayList5.addAll(c6361b.f19621p);
        copyOnWriteArrayList6.addAll(c6361b.f19622q);
        this.f19591o = c6361b.f19613h;
        this.f19592p = c6361b.f19614i;
        this.f19593q = c6361b.f19615j;
        copyOnWriteArrayList7.addAll(c6361b.f19623r);
        copyOnWriteArrayList8.addAll(c6361b.f19624s);
        m23111x();
    }

    /* renamed from: r0 */
    public static C6361b m23051r0(Context context) {
        return new C6361b(context);
    }

    /* renamed from: A */
    public int m23052A() {
        C6425y c6425y = this.f19598v;
        if (c6425y != null) {
            return c6425y.m23365y();
        }
        return 0;
    }

    @Nullable
    /* renamed from: B */
    public InterfaceC6367d m23053B() {
        return this.f19591o;
    }

    /* renamed from: C */
    public int m23054C() {
        C6425y c6425y = this.f19598v;
        if (c6425y != null) {
            return c6425y.m23366z();
        }
        return 0;
    }

    /* renamed from: D */
    public int m23055D() {
        return this.f19584h;
    }

    @NonNull
    /* renamed from: E */
    public String m23056E() {
        return this.f19577a;
    }

    @Nullable
    /* renamed from: F */
    public Audio m23057F() {
        int i11 = this.f19581e;
        if (i11 < 0 || i11 >= this.f19596t.size()) {
            return null;
        }
        return this.f19596t.get(this.f19581e);
    }

    /* renamed from: G */
    public int m23058G() {
        if (this.f19596t.isEmpty()) {
            return -1;
        }
        Audio audio = this.f19596t.get(this.f19581e);
        for (int i11 = 0; i11 < this.f19580d.size(); i11++) {
            if (Objects.equals(audio.getId(), this.f19580d.get(i11).getId())) {
                return i11;
            }
        }
        return -1;
    }

    @NonNull
    /* renamed from: H */
    public List<Audio> m23059H() {
        return this.f19580d;
    }

    @Nullable
    /* renamed from: I */
    public String m23060I() {
        return this.f19579c;
    }

    /* renamed from: J */
    public boolean m23061J() {
        if (this.f19599w) {
            int i11 = this.f19584h;
            if (i11 == 0 || i11 == 1) {
                int i12 = this.f19581e;
                return i12 + (-1) >= 0 && i12 - 1 < this.f19596t.size();
            }
            int i13 = this.f19581e;
            return i13 >= 0 && i13 < this.f19596t.size();
        }
        int i14 = this.f19584h;
        if (i14 == 0 || i14 == 1) {
            int i15 = this.f19581e;
            return i15 + 1 >= 0 && i15 + 1 < this.f19596t.size();
        }
        int i16 = this.f19581e;
        return i16 >= 0 && i16 < this.f19596t.size();
    }

    /* renamed from: K */
    public boolean m23062K() {
        if (this.f19599w) {
            int i11 = this.f19584h;
            if (i11 == 0 || i11 == 1) {
                int i12 = this.f19581e;
                return i12 + 1 >= 0 && i12 + 1 < this.f19596t.size();
            }
            int i13 = this.f19581e;
            return i13 >= 0 && i13 < this.f19596t.size();
        }
        int i14 = this.f19584h;
        if (i14 == 0 || i14 == 1) {
            int i15 = this.f19581e;
            return i15 + (-1) >= 0 && i15 - 1 < this.f19596t.size();
        }
        int i16 = this.f19581e;
        return i16 >= 0 && i16 < this.f19596t.size();
    }

    /* renamed from: L */
    public boolean m23063L() {
        return this.f19585i;
    }

    /* renamed from: M */
    public boolean m23064M() {
        C6425y c6425y = this.f19598v;
        return c6425y != null && c6425y.m23342D();
    }

    /* renamed from: N */
    public boolean m23065N() {
        return this.f19599w;
    }

    /* renamed from: O */
    public void m23066O() throws IllegalStateException {
        C6425y c6425y = this.f19598v;
        if (c6425y != null) {
            c6425y.m23347I();
            return;
        }
        int iM23058G = m23058G();
        Audio audioM23057F = m23057F();
        if (audioM23057F != null) {
            Iterator<InterfaceC6374k> it = this.f19587k.iterator();
            while (it.hasNext()) {
                it.next().mo23170b(this, iM23058G, audioM23057F);
            }
        }
    }

    /* renamed from: P */
    public void m23067P() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        C6425y c6425y = this.f19598v;
        if (c6425y != null) {
            c6425y.m23355Q();
        } else {
            m23068Q(this.f19581e);
        }
    }

    /* renamed from: Q */
    public final void m23068Q(int i11) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (i11 < 0 || i11 >= this.f19596t.size()) {
            Iterator<InterfaceC6373j> it = this.f19588l.iterator();
            while (it.hasNext()) {
                it.next().mo23168a(this, "播放错误");
            }
            return;
        }
        C6425y c6425y = this.f19598v;
        if (c6425y != null) {
            c6425y.m23360V(null);
            this.f19598v.m23352N();
            this.f19598v = null;
        }
        this.f19581e = i11;
        int i12 = this.f19583g;
        this.f19583g = 0;
        final Audio audio = this.f19596t.get(i11);
        Uri data = audio.getData();
        if (data == null && this.f19591o == null) {
            m23066O();
            Iterator<InterfaceC6373j> it2 = this.f19588l.iterator();
            while (it2.hasNext()) {
                it2.next().mo23168a(this, "播放失败");
            }
            return;
        }
        C6425y c6425y2 = new C6425y(this.f19578b, this.f19592p, this.f19593q);
        this.f19598v = c6425y2;
        c6425y2.m23359U(this.f19582f);
        this.f19598v.m23360V(this.f19600x);
        if (data != null) {
            this.f19598v.m23348J(data);
        } else {
            final InterfaceC6366c interfaceC6366cMo23161a = this.f19591o.mo23161a(audio);
            this.f19598v.m23349K(new InterfaceC6366c() { // from class: com.chaoxing.android.media.audioplayer.b
                @Override // com.chaoxing.android.media.audioplayer.InterfaceC6366c
                public final Uri execute() {
                    return CxAudioPlayer.m23044a(interfaceC6366cMo23161a, audio);
                }
            });
        }
        if (i12 > 0) {
            this.f19598v.m23356R(i12);
        }
    }

    /* renamed from: V */
    public void m23073V() {
        this.f19586j.clear();
        this.f19587k.clear();
        this.f19588l.clear();
        this.f19589m.clear();
        this.f19581e = 0;
        this.f19596t.clear();
        this.f19580d.clear();
    }

    /* renamed from: W */
    public void m23074W(@NonNull InterfaceC6372i interfaceC6372i) {
        this.f19594r.remove(interfaceC6372i);
    }

    /* renamed from: X */
    public void m23075X(@NonNull InterfaceC6373j interfaceC6373j) {
        this.f19588l.remove(interfaceC6373j);
    }

    /* renamed from: Y */
    public void m23076Y(@NonNull InterfaceC6374k interfaceC6374k) {
        this.f19587k.remove(interfaceC6374k);
    }

    /* renamed from: Z */
    public void m23077Z(@NonNull InterfaceC6375l interfaceC6375l) {
        this.f19590n.remove(interfaceC6375l);
    }

    /* renamed from: a0 */
    public void m23078a0(@NonNull InterfaceC6376m interfaceC6376m) {
        this.f19586j.remove(interfaceC6376m);
    }

    /* renamed from: b0 */
    public void m23079b0(@NonNull InterfaceC6377n interfaceC6377n) {
        this.f19595s.remove(interfaceC6377n);
    }

    /* renamed from: c0 */
    public void m23080c0(@NonNull InterfaceC6378o interfaceC6378o) {
        this.f19589m.remove(interfaceC6378o);
    }

    /* renamed from: d0 */
    public void m23081d0() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        C6425y c6425y = this.f19598v;
        if (c6425y == null) {
            m23067P();
            return;
        }
        c6425y.m23356R(0);
        if (this.f19598v.m23342D()) {
            return;
        }
        this.f19598v.m23355Q();
    }

    /* renamed from: e0 */
    public void m23082e0(int i11) throws IllegalStateException {
        C6425y c6425y = this.f19598v;
        if (c6425y != null) {
            c6425y.m23356R(i11);
        }
    }

    /* renamed from: f0 */
    public void m23083f0(@NonNull AudioAttributes audioAttributes) throws IllegalArgumentException {
        this.f19592p = audioAttributes;
        C6425y c6425y = this.f19598v;
        if (c6425y != null) {
            c6425y.m23357S(audioAttributes);
        }
    }

    /* renamed from: g0 */
    public void m23084g0(int i11) {
        this.f19593q = i11;
        C6425y c6425y = this.f19598v;
        if (c6425y != null) {
            c6425y.m23358T(i11);
        }
    }

    /* renamed from: h */
    public void m23085h(@NonNull List<Audio> list) {
        this.f19580d.addAll(list);
        m23111x();
        Iterator<InterfaceC6375l> it = this.f19590n.iterator();
        while (it.hasNext()) {
            it.next().mo23173a(this);
        }
    }

    /* renamed from: h0 */
    public void m23086h0(boolean z11) {
        this.f19585i = z11;
    }

    /* renamed from: i0 */
    public void m23088i0(@NonNull InterfaceC6367d interfaceC6367d) {
        this.f19591o = interfaceC6367d;
    }

    /* renamed from: j */
    public void m23089j(@NonNull LifecycleOwner lifecycleOwner, @NonNull InterfaceC6372i interfaceC6372i) {
        if (this.f19594r.contains(interfaceC6372i)) {
            return;
        }
        m23087i(lifecycleOwner, this.f19594r, interfaceC6372i);
    }

    /* renamed from: j0 */
    public void m23090j0(int i11) {
        if (this.f19584h != i11) {
            this.f19584h = i11;
            m23111x();
            Iterator<InterfaceC6372i> it = this.f19594r.iterator();
            while (it.hasNext()) {
                it.next().mo23167a(this, i11);
            }
        }
    }

    /* renamed from: k */
    public void m23091k(@NonNull InterfaceC6372i interfaceC6372i) {
        if (this.f19594r.contains(interfaceC6372i)) {
            return;
        }
        this.f19594r.add(interfaceC6372i);
    }

    /* renamed from: k0 */
    public void m23092k0(boolean z11) {
        if (this.f19599w != z11) {
            this.f19599w = z11;
            Iterator<InterfaceC6377n> it = this.f19595s.iterator();
            while (it.hasNext()) {
                it.next().mo23175a(this, z11);
            }
        }
    }

    /* renamed from: l */
    public void m23093l(@NonNull LifecycleOwner lifecycleOwner, @NonNull InterfaceC6373j interfaceC6373j) {
        if (this.f19588l.contains(interfaceC6373j)) {
            return;
        }
        m23087i(lifecycleOwner, this.f19588l, interfaceC6373j);
    }

    /* renamed from: l0 */
    public void m23094l0(@Nullable String str) {
        this.f19579c = str;
    }

    /* renamed from: m */
    public void m23095m(@NonNull InterfaceC6373j interfaceC6373j) {
        if (this.f19588l.contains(interfaceC6373j)) {
            return;
        }
        this.f19588l.add(interfaceC6373j);
    }

    /* renamed from: m0 */
    public void m23096m0(int i11) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (i11 < 0 || i11 >= this.f19580d.size()) {
            return;
        }
        m23098n0(this.f19580d.get(i11));
    }

    /* renamed from: n */
    public void m23097n(@NonNull LifecycleOwner lifecycleOwner, @NonNull InterfaceC6374k interfaceC6374k) {
        if (this.f19587k.contains(interfaceC6374k)) {
            return;
        }
        m23087i(lifecycleOwner, this.f19587k, interfaceC6374k);
    }

    /* renamed from: o */
    public void m23099o(@NonNull InterfaceC6374k interfaceC6374k) {
        if (this.f19587k.contains(interfaceC6374k)) {
            return;
        }
        this.f19587k.add(interfaceC6374k);
    }

    /* renamed from: p */
    public void m23101p(@NonNull LifecycleOwner lifecycleOwner, @NonNull InterfaceC6375l interfaceC6375l) {
        if (this.f19590n.contains(interfaceC6375l)) {
            return;
        }
        m23087i(lifecycleOwner, this.f19590n, interfaceC6375l);
    }

    /* renamed from: q */
    public void m23103q(@NonNull InterfaceC6375l interfaceC6375l) {
        if (this.f19590n.contains(interfaceC6375l)) {
            return;
        }
        this.f19590n.add(interfaceC6375l);
    }

    /* renamed from: q0 */
    public void m23104q0() throws IllegalStateException {
        C6425y c6425y = this.f19598v;
        if (c6425y != null) {
            c6425y.m23352N();
            this.f19598v = null;
        } else {
            Iterator<InterfaceC6378o> it = this.f19589m.iterator();
            while (it.hasNext()) {
                it.next().mo23176a(this);
            }
        }
    }

    /* renamed from: r */
    public void m23105r(@NonNull LifecycleOwner lifecycleOwner, @NonNull InterfaceC6376m interfaceC6376m) {
        if (this.f19586j.contains(interfaceC6376m)) {
            return;
        }
        m23087i(lifecycleOwner, this.f19586j, interfaceC6376m);
    }

    /* renamed from: s */
    public void m23106s(@NonNull InterfaceC6376m interfaceC6376m) {
        if (this.f19586j.contains(interfaceC6376m)) {
            return;
        }
        this.f19586j.add(interfaceC6376m);
    }

    /* renamed from: t */
    public void m23107t(@NonNull LifecycleOwner lifecycleOwner, @NonNull InterfaceC6377n interfaceC6377n) {
        if (this.f19595s.contains(interfaceC6377n)) {
            return;
        }
        m23087i(lifecycleOwner, this.f19595s, interfaceC6377n);
    }

    /* renamed from: u */
    public void m23108u(@NonNull InterfaceC6377n interfaceC6377n) {
        if (this.f19595s.contains(interfaceC6377n)) {
            return;
        }
        this.f19595s.add(interfaceC6377n);
    }

    /* renamed from: v */
    public void m23109v(@NonNull LifecycleOwner lifecycleOwner, @NonNull InterfaceC6378o interfaceC6378o) {
        if (this.f19589m.contains(interfaceC6378o)) {
            return;
        }
        m23087i(lifecycleOwner, this.f19589m, interfaceC6378o);
    }

    /* renamed from: w */
    public void m23110w(@NonNull InterfaceC6378o interfaceC6378o) {
        if (this.f19589m.contains(interfaceC6378o)) {
            return;
        }
        this.f19589m.add(interfaceC6378o);
    }

    /* renamed from: x */
    public final void m23111x() {
        if (this.f19584h != 2) {
            this.f19596t.clear();
            this.f19596t.addAll(this.f19580d);
            return;
        }
        ArrayList arrayList = new ArrayList(this.f19580d);
        int size = arrayList.size();
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            int iNextInt = this.f19597u.nextInt(size);
            Audio audio = (Audio) arrayList.get(iNextInt);
            arrayList.set(iNextInt, (Audio) arrayList.get(i11));
            arrayList.set(i11, audio);
        }
        this.f19596t.clear();
        this.f19596t.addAll(arrayList);
    }

    @NonNull
    /* renamed from: y */
    public AudioAttributes m23112y() {
        return this.f19592p;
    }

    /* renamed from: z */
    public int m23113z() {
        return this.f19593q;
    }

    /* renamed from: a */
    public static /* synthetic */ Uri m23044a(InterfaceC6366c interfaceC6366c, Audio audio) throws Exception {
        Uri uriExecute = interfaceC6366c.execute();
        audio.setData(uriExecute);
        return uriExecute;
    }

    /* renamed from: T */
    public void m23071T(@NonNull List<Audio> list, int i11, boolean z11) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        Audio audioM23057F = m23057F();
        this.f19580d.clear();
        this.f19580d.addAll(list);
        this.f19581e = i11;
        m23111x();
        if (!z11 && audioM23057F != null && this.f19598v != null) {
            if (Objects.equals(audioM23057F.getId(), list.get(i11).getId())) {
                if (!m23064M()) {
                    m23067P();
                }
            } else {
                m23068Q(i11);
            }
        } else {
            m23068Q(i11);
        }
        Iterator<InterfaceC6375l> it = this.f19590n.iterator();
        while (it.hasNext()) {
            it.next().mo23173a(this);
        }
    }

    /* renamed from: U */
    public void m23072U(@NonNull List<Audio> list, boolean z11) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        Audio audioM23057F = m23057F();
        this.f19580d.clear();
        this.f19580d.addAll(list);
        int i11 = 0;
        this.f19581e = 0;
        if (audioM23057F != null) {
            while (true) {
                if (i11 >= list.size()) {
                    break;
                }
                if (Objects.equals(list.get(i11).getId(), audioM23057F.getId())) {
                    this.f19581e = i11;
                    break;
                }
                i11++;
            }
        }
        m23111x();
        if (!z11 && audioM23057F != null && this.f19598v != null) {
            if (Objects.equals(audioM23057F.getId(), list.get(this.f19581e).getId())) {
                if (!m23064M()) {
                    m23067P();
                }
            } else {
                m23068Q(this.f19581e);
            }
        } else {
            m23068Q(this.f19581e);
        }
        Iterator<InterfaceC6375l> it = this.f19590n.iterator();
        while (it.hasNext()) {
            it.next().mo23173a(this);
        }
    }

    /* renamed from: i */
    public final <T> void m23087i(LifecycleOwner lifecycleOwner, final List<T> list, final T t11) {
        if (lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.INITIALIZED)) {
            list.add(t11);
            lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.chaoxing.android.media.audioplayer.CxAudioPlayer.2
                @Override // androidx.lifecycle.LifecycleEventObserver
                public void onStateChanged(@NonNull LifecycleOwner lifecycleOwner2, @NonNull Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        list.remove(t11);
                    }
                }
            });
        }
    }

    /* renamed from: o0 */
    public void m23100o0() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        int size;
        if (m23061J()) {
            int i11 = this.f19581e;
            if (this.f19599w) {
                if (i11 - 1 < 0) {
                    size = this.f19596t.size() - 1;
                } else {
                    size = i11 - 1;
                }
            } else {
                size = i11 + 1;
                if (size >= this.f19596t.size()) {
                    size = 0;
                }
            }
            m23068Q(size);
        }
    }

    /* renamed from: p0 */
    public void m23102p0() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        int size;
        if (m23062K()) {
            int i11 = this.f19581e;
            if (this.f19599w) {
                size = i11 + 1;
                if (size >= this.f19596t.size()) {
                    size = 0;
                }
            } else if (i11 - 1 < 0) {
                size = this.f19596t.size() - 1;
            } else {
                size = i11 - 1;
            }
            m23068Q(size);
        }
    }
}
