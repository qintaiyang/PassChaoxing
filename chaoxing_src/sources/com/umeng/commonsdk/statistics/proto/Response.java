package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.AbstractC30818dg;
import com.umeng.analytics.pro.AbstractC30828dq;
import com.umeng.analytics.pro.AbstractC30829dr;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.analytics.pro.C30789ce;
import com.umeng.analytics.pro.C30798cn;
import com.umeng.analytics.pro.C30804ct;
import com.umeng.analytics.pro.C30805cu;
import com.umeng.analytics.pro.C30809cy;
import com.umeng.analytics.pro.C30812da;
import com.umeng.analytics.pro.C30813db;
import com.umeng.analytics.pro.C30819dh;
import com.umeng.analytics.pro.C30821dj;
import com.umeng.analytics.pro.C30823dl;
import com.umeng.analytics.pro.C30824dm;
import com.umeng.analytics.pro.C30830ds;
import com.umeng.analytics.pro.InterfaceC30792ch;
import com.umeng.analytics.pro.InterfaceC30799co;
import com.umeng.analytics.pro.InterfaceC30826do;
import com.umeng.analytics.pro.InterfaceC30827dp;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Response implements InterfaceC30792ch<Response, EnumC30956e>, Serializable, Cloneable {
    private static final int __RESP_CODE_ISSET_ID = 0;
    public static final Map<EnumC30956e, C30804ct> metaDataMap;
    private static final Map<Class<? extends InterfaceC30826do>, InterfaceC30827dp> schemes;
    private static final long serialVersionUID = -4549277923241195391L;
    private byte __isset_bitfield;
    public C30960d imprint;
    public String msg;
    private EnumC30956e[] optionals;
    public int resp_code;
    private static final C30823dl STRUCT_DESC = new C30823dl("Response");
    private static final C30813db RESP_CODE_FIELD_DESC = new C30813db("resp_code", (byte) 8, 1);
    private static final C30813db MSG_FIELD_DESC = new C30813db("msg", (byte) 11, 2);
    private static final C30813db IMPRINT_FIELD_DESC = new C30813db(C30777bt.f117947X, (byte) 12, 3);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$a */
    public static class C30952a extends AbstractC30828dq<Response> {
        private C30952a() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo125357b(AbstractC30818dg abstractC30818dg, Response response) throws C30798cn {
            abstractC30818dg.mo125544j();
            while (true) {
                C30813db c30813dbMo125546l = abstractC30818dg.mo125546l();
                byte b11 = c30813dbMo125546l.f118254b;
                if (b11 == 0) {
                    break;
                }
                short s11 = c30813dbMo125546l.f118255c;
                if (s11 != 1) {
                    if (s11 != 2) {
                        if (s11 != 3) {
                            C30821dj.m125597a(abstractC30818dg, b11);
                        } else if (b11 == 12) {
                            C30960d c30960d = new C30960d();
                            response.imprint = c30960d;
                            c30960d.read(abstractC30818dg);
                            response.setImprintIsSet(true);
                        } else {
                            C30821dj.m125597a(abstractC30818dg, b11);
                        }
                    } else if (b11 == 11) {
                        response.msg = abstractC30818dg.mo125560z();
                        response.setMsgIsSet(true);
                    } else {
                        C30821dj.m125597a(abstractC30818dg, b11);
                    }
                } else if (b11 == 8) {
                    response.resp_code = abstractC30818dg.mo125557w();
                    response.setResp_codeIsSet(true);
                } else {
                    C30821dj.m125597a(abstractC30818dg, b11);
                }
                abstractC30818dg.mo125547m();
            }
            abstractC30818dg.mo125545k();
            if (response.isSetResp_code()) {
                response.validate();
                return;
            }
            throw new C30819dh("Required field 'resp_code' was not found in serialized data! Struct: " + toString());
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo125355a(AbstractC30818dg abstractC30818dg, Response response) throws C30798cn {
            response.validate();
            abstractC30818dg.mo125528a(Response.STRUCT_DESC);
            abstractC30818dg.mo125523a(Response.RESP_CODE_FIELD_DESC);
            abstractC30818dg.mo125521a(response.resp_code);
            abstractC30818dg.mo125535c();
            if (response.msg != null && response.isSetMsg()) {
                abstractC30818dg.mo125523a(Response.MSG_FIELD_DESC);
                abstractC30818dg.mo125529a(response.msg);
                abstractC30818dg.mo125535c();
            }
            if (response.imprint != null && response.isSetImprint()) {
                abstractC30818dg.mo125523a(Response.IMPRINT_FIELD_DESC);
                response.imprint.write(abstractC30818dg);
                abstractC30818dg.mo125535c();
            }
            abstractC30818dg.mo125537d();
            abstractC30818dg.mo125534b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$b */
    public static class C30953b implements InterfaceC30827dp {
        private C30953b() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30827dp
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C30952a mo125359b() {
            return new C30952a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$c */
    public static class C30954c extends AbstractC30829dr<Response> {
        private C30954c() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo125355a(AbstractC30818dg abstractC30818dg, Response response) throws C30798cn {
            C30824dm c30824dm = (C30824dm) abstractC30818dg;
            c30824dm.mo125521a(response.resp_code);
            BitSet bitSet = new BitSet();
            if (response.isSetMsg()) {
                bitSet.set(0);
            }
            if (response.isSetImprint()) {
                bitSet.set(1);
            }
            c30824dm.m125601a(bitSet, 2);
            if (response.isSetMsg()) {
                c30824dm.mo125529a(response.msg);
            }
            if (response.isSetImprint()) {
                response.imprint.write(c30824dm);
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo125357b(AbstractC30818dg abstractC30818dg, Response response) throws C30798cn {
            C30824dm c30824dm = (C30824dm) abstractC30818dg;
            response.resp_code = c30824dm.mo125557w();
            response.setResp_codeIsSet(true);
            BitSet bitSetM125602b = c30824dm.m125602b(2);
            if (bitSetM125602b.get(0)) {
                response.msg = c30824dm.mo125560z();
                response.setMsgIsSet(true);
            }
            if (bitSetM125602b.get(1)) {
                C30960d c30960d = new C30960d();
                response.imprint = c30960d;
                c30960d.read(c30824dm);
                response.setImprintIsSet(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$d */
    public static class C30955d implements InterfaceC30827dp {
        private C30955d() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30827dp
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C30954c mo125359b() {
            return new C30954c();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$e */
    public enum EnumC30956e implements InterfaceC30799co {
        RESP_CODE(1, "resp_code"),
        MSG(2, "msg"),
        IMPRINT(3, C30777bt.f117947X);


        /* renamed from: d */
        private static final Map<String, EnumC30956e> f119274d = new HashMap();

        /* renamed from: e */
        private final short f119276e;

        /* renamed from: f */
        private final String f119277f;

        /* renamed from: a */
        public static EnumC30956e m126302a(int i11) {
            if (i11 == 1) {
                return RESP_CODE;
            }
            if (i11 == 2) {
                return MSG;
            }
            if (i11 != 3) {
                return null;
            }
            return IMPRINT;
        }

        /* renamed from: b */
        public static EnumC30956e m126304b(int i11) {
            EnumC30956e enumC30956eM126302a = m126302a(i11);
            if (enumC30956eM126302a != null) {
                return enumC30956eM126302a;
            }
            throw new IllegalArgumentException("Field " + i11 + " doesn't exist!");
        }

        static {
            Iterator it = EnumSet.allOf(EnumC30956e.class).iterator();
            while (it.hasNext()) {
                EnumC30956e enumC30956e = (EnumC30956e) it.next();
                f119274d.put(enumC30956e.mo125367b(), enumC30956e);
            }
        }

        EnumC30956e(short s11, String str) {
            this.f119276e = s11;
            this.f119277f = str;
        }

        @Override // com.umeng.analytics.pro.InterfaceC30799co
        /* renamed from: b */
        public String mo125367b() {
            return this.f119277f;
        }

        /* renamed from: a */
        public static EnumC30956e m126303a(String str) {
            return f119274d.get(str);
        }

        @Override // com.umeng.analytics.pro.InterfaceC30799co
        /* renamed from: a */
        public short mo125366a() {
            return this.f119276e;
        }
    }

    public Response() {
        this.__isset_bitfield = (byte) 0;
        this.optionals = new EnumC30956e[]{EnumC30956e.MSG, EnumC30956e.IMPRINT};
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.__isset_bitfield = (byte) 0;
            read(new C30812da(new C30830ds(objectInputStream)));
        } catch (C30798cn e11) {
            throw new IOException(e11.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void clear() {
        setResp_codeIsSet(false);
        this.resp_code = 0;
        this.msg = null;
        this.imprint = null;
    }

    public void unsetImprint() {
        this.imprint = null;
    }

    public void unsetMsg() {
        this.msg = null;
    }

    static {
        HashMap map = new HashMap();
        schemes = map;
        map.put(AbstractC30828dq.class, new C30953b());
        map.put(AbstractC30829dr.class, new C30955d());
        EnumMap enumMap = new EnumMap(EnumC30956e.class);
        enumMap.put((EnumMap) EnumC30956e.RESP_CODE, (EnumC30956e) new C30804ct("resp_code", (byte) 1, new C30805cu((byte) 8)));
        enumMap.put((EnumMap) EnumC30956e.MSG, (EnumC30956e) new C30804ct("msg", (byte) 2, new C30805cu((byte) 11)));
        enumMap.put((EnumMap) EnumC30956e.IMPRINT, (EnumC30956e) new C30804ct(C30777bt.f117947X, (byte) 2, new C30809cy((byte) 12, C30960d.class)));
        Map<EnumC30956e, C30804ct> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        metaDataMap = mapUnmodifiableMap;
        C30804ct.m125510a(Response.class, mapUnmodifiableMap);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new C30812da(new C30830ds(objectOutputStream)));
        } catch (C30798cn e11) {
            throw new IOException(e11.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public Response deepCopy() {
        return new Response(this);
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public EnumC30956e fieldForId(int i11) {
        return EnumC30956e.m126302a(i11);
    }

    public C30960d getImprint() {
        return this.imprint;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResp_code() {
        return this.resp_code;
    }

    public boolean isSetImprint() {
        return this.imprint != null;
    }

    public boolean isSetMsg() {
        return this.msg != null;
    }

    public boolean isSetResp_code() {
        return C30789ce.m125424a(this.__isset_bitfield, 0);
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void read(AbstractC30818dg abstractC30818dg) throws C30798cn {
        schemes.get(abstractC30818dg.mo125593D()).mo125359b().mo125357b(abstractC30818dg, this);
    }

    public Response setImprint(C30960d c30960d) {
        this.imprint = c30960d;
        return this;
    }

    public void setImprintIsSet(boolean z11) {
        if (z11) {
            return;
        }
        this.imprint = null;
    }

    public Response setMsg(String str) {
        this.msg = str;
        return this;
    }

    public void setMsgIsSet(boolean z11) {
        if (z11) {
            return;
        }
        this.msg = null;
    }

    public Response setResp_code(int i11) {
        this.resp_code = i11;
        setResp_codeIsSet(true);
        return this;
    }

    public void setResp_codeIsSet(boolean z11) {
        this.__isset_bitfield = C30789ce.m125416a(this.__isset_bitfield, 0, z11);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Response(");
        sb2.append("resp_code:");
        sb2.append(this.resp_code);
        if (isSetMsg()) {
            sb2.append(", ");
            sb2.append("msg:");
            String str = this.msg;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
        }
        if (isSetImprint()) {
            sb2.append(", ");
            sb2.append("imprint:");
            C30960d c30960d = this.imprint;
            if (c30960d == null) {
                sb2.append("null");
            } else {
                sb2.append(c30960d);
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    public void unsetResp_code() {
        this.__isset_bitfield = C30789ce.m125428b(this.__isset_bitfield, 0);
    }

    public void validate() throws C30798cn {
        C30960d c30960d = this.imprint;
        if (c30960d != null) {
            c30960d.m126440l();
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void write(AbstractC30818dg abstractC30818dg) throws C30798cn {
        schemes.get(abstractC30818dg.mo125593D()).mo125359b().mo125355a(abstractC30818dg, this);
    }

    public Response(int i11) {
        this();
        this.resp_code = i11;
        setResp_codeIsSet(true);
    }

    public Response(Response response) {
        this.__isset_bitfield = (byte) 0;
        this.optionals = new EnumC30956e[]{EnumC30956e.MSG, EnumC30956e.IMPRINT};
        this.__isset_bitfield = response.__isset_bitfield;
        this.resp_code = response.resp_code;
        if (response.isSetMsg()) {
            this.msg = response.msg;
        }
        if (response.isSetImprint()) {
            this.imprint = new C30960d(response.imprint);
        }
    }
}
