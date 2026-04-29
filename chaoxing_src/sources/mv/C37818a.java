package mv;

import android.view.View;
import com.daimajia.swipe.C25449a;
import com.daimajia.swipe.SwipeLayout;
import com.daimajia.swipe.util.Attributes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p792nv.InterfaceC38020a;
import p792nv.InterfaceC38021b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: mv.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37818a implements InterfaceC38021b {

    /* renamed from: a */
    public Attributes.Mode f139621a = Attributes.Mode.Single;

    /* renamed from: b */
    public final int f139622b = -1;

    /* renamed from: c */
    public int f139623c = -1;

    /* renamed from: d */
    public Set<Integer> f139624d = new HashSet();

    /* renamed from: e */
    public Set<SwipeLayout> f139625e = new HashSet();

    /* renamed from: f */
    public InterfaceC38020a f139626f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: mv.a$a */
    public class a implements SwipeLayout.InterfaceC25444f {

        /* renamed from: a */
        public int f139627a;

        public a(int i11) {
            this.f139627a = i11;
        }

        @Override // com.daimajia.swipe.SwipeLayout.InterfaceC25444f
        /* renamed from: a */
        public void mo104088a(SwipeLayout swipeLayout) {
            if (C37818a.this.mo104101f(this.f139627a)) {
                swipeLayout.m104053X(false, false);
            } else {
                swipeLayout.m104085y(false, false);
            }
        }

        /* renamed from: b */
        public void m155580b(int i11) {
            this.f139627a = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: mv.a$b */
    public class b extends C25449a {

        /* renamed from: a */
        public int f139629a;

        public b(int i11) {
            this.f139629a = i11;
        }

        @Override // com.daimajia.swipe.C25449a, com.daimajia.swipe.SwipeLayout.InterfaceC25448j
        /* renamed from: a */
        public void mo104091a(SwipeLayout swipeLayout) {
            if (C37818a.this.f139621a == Attributes.Mode.Multiple) {
                C37818a.this.f139624d.add(Integer.valueOf(this.f139629a));
                return;
            }
            C37818a.this.mo104104k(swipeLayout);
            C37818a.this.f139623c = this.f139629a;
        }

        @Override // com.daimajia.swipe.C25449a, com.daimajia.swipe.SwipeLayout.InterfaceC25448j
        /* renamed from: e */
        public void mo104095e(SwipeLayout swipeLayout) {
            if (C37818a.this.f139621a == Attributes.Mode.Multiple) {
                C37818a.this.f139624d.remove(Integer.valueOf(this.f139629a));
            } else {
                C37818a.this.f139623c = -1;
            }
        }

        @Override // com.daimajia.swipe.C25449a, com.daimajia.swipe.SwipeLayout.InterfaceC25448j
        /* renamed from: f */
        public void mo104096f(SwipeLayout swipeLayout) {
            if (C37818a.this.f139621a == Attributes.Mode.Single) {
                C37818a.this.mo104104k(swipeLayout);
            }
        }

        /* renamed from: g */
        public void m155581g(int i11) {
            this.f139629a = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: mv.a$c */
    public class c {

        /* renamed from: a */
        public a f139631a;

        /* renamed from: b */
        public b f139632b;

        /* renamed from: c */
        public int f139633c;

        public c(int i11, b bVar, a aVar) {
            this.f139632b = bVar;
            this.f139631a = aVar;
            this.f139633c = i11;
        }
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: a */
    public void mo104097a(Attributes.Mode mode) {
        this.f139621a = mode;
        this.f139624d.clear();
        this.f139625e.clear();
        this.f139623c = -1;
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: b */
    public void mo104098b(int i11) {
        if (this.f139621a != Attributes.Mode.Multiple) {
            this.f139623c = i11;
        } else if (!this.f139624d.contains(Integer.valueOf(i11))) {
            this.f139624d.add(Integer.valueOf(i11));
        }
        this.f139626f.mo104106l();
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: d */
    public void mo104099d(SwipeLayout swipeLayout) {
        this.f139625e.remove(swipeLayout);
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: e */
    public void mo104100e(int i11) {
        if (this.f139621a == Attributes.Mode.Multiple) {
            this.f139624d.remove(Integer.valueOf(i11));
        } else if (this.f139623c == i11) {
            this.f139623c = -1;
        }
        this.f139626f.mo104106l();
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: f */
    public boolean mo104101f(int i11) {
        return this.f139621a == Attributes.Mode.Multiple ? this.f139624d.contains(Integer.valueOf(i11)) : this.f139623c == i11;
    }

    /* renamed from: g */
    public void m155579g(View view, int i11) {
        int iMo66760h = this.f139626f.mo66760h(i11);
        SwipeLayout swipeLayout = (SwipeLayout) view.findViewById(iMo66760h);
        if (swipeLayout == null) {
            throw new IllegalStateException("can not find SwipeLayout in target view");
        }
        if (swipeLayout.getTag(iMo66760h) != null) {
            c cVar = (c) swipeLayout.getTag(iMo66760h);
            cVar.f139632b.m155581g(i11);
            cVar.f139631a.m155580b(i11);
            cVar.f139633c = i11;
            return;
        }
        a aVar = new a(i11);
        b bVar = new b(i11);
        swipeLayout.m104079s(bVar);
        swipeLayout.m104073o(aVar);
        swipeLayout.setTag(iMo66760h, new c(i11, bVar, aVar));
        this.f139625e.add(swipeLayout);
    }

    @Override // p792nv.InterfaceC38021b
    public Attributes.Mode getMode() {
        return this.f139621a;
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: i */
    public List<SwipeLayout> mo104102i() {
        return new ArrayList(this.f139625e);
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: j */
    public void mo104103j() {
        if (this.f139621a == Attributes.Mode.Multiple) {
            this.f139624d.clear();
        } else {
            this.f139623c = -1;
        }
        Iterator<SwipeLayout> it = this.f139625e.iterator();
        while (it.hasNext()) {
            it.next().m104083w();
        }
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: k */
    public void mo104104k(SwipeLayout swipeLayout) {
        for (SwipeLayout swipeLayout2 : this.f139625e) {
            if (swipeLayout2 != swipeLayout) {
                swipeLayout2.m104083w();
            }
        }
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: m */
    public List<Integer> mo104105m() {
        return this.f139621a == Attributes.Mode.Multiple ? new ArrayList(this.f139624d) : Collections.singletonList(Integer.valueOf(this.f139623c));
    }

    public C37818a(InterfaceC38020a interfaceC38020a) {
        if (interfaceC38020a != null) {
            this.f139626f = interfaceC38020a;
            return;
        }
        throw new IllegalArgumentException("SwipeAdapterInterface can not be null");
    }
}
