package kotlin.reflect.jvm.internal.impl.metadata;

import com.chaoxing.mobile.group.p230ui.OneKeyOperationActivity;
import i60.InterfaceC33843a;
import i60.InterfaceC33844b;
import i60.InterfaceC33845c;
import i60.InterfaceC33846d;
import i60.InterfaceC33847e;
import i60.InterfaceC33848f;
import i60.InterfaceC33849g;
import i60.InterfaceC33850h;
import i60.InterfaceC33851i;
import i60.InterfaceC33852j;
import i60.InterfaceC33853k;
import i60.InterfaceC33854l;
import i60.InterfaceC33855m;
import i60.InterfaceC33856n;
import i60.InterfaceC33857o;
import i60.InterfaceC33858p;
import i60.InterfaceC33859q;
import i60.InterfaceC33860r;
import i60.InterfaceC33861s;
import i60.InterfaceC33862t;
import i60.InterfaceC33863u;
import i60.InterfaceC33864v;
import i60.InterfaceC33865w;
import i60.InterfaceC33866x;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36224b;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d;
import kotlin.reflect.jvm.internal.impl.protobuf.C36227e;
import kotlin.reflect.jvm.internal.impl.protobuf.C36228f;
import kotlin.reflect.jvm.internal.impl.protobuf.C36230h;
import kotlin.reflect.jvm.internal.impl.protobuf.C36233k;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36234l;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36239q;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import org.joda.time.DateTimeConstants;
import p501d1.C32365n;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ProtoBuf {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Annotation extends GeneratedMessageLite implements InterfaceC33845c {
        public static InterfaceC36238p<Annotation> PARSER = new C36132a();
        private static final Annotation defaultInstance;
        private List<Argument> argument_;
        private int bitField0_;
        private int id_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private final AbstractC36226d unknownFields;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Argument extends GeneratedMessageLite implements InterfaceC33844b {
            public static InterfaceC36238p<Argument> PARSER = new C36130a();
            private static final Argument defaultInstance;
            private int bitField0_;
            private byte memoizedIsInitialized;
            private int memoizedSerializedSize;
            private int nameId_;
            private final AbstractC36226d unknownFields;
            private Value value_;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            public static final class Value extends GeneratedMessageLite implements InterfaceC33843a {
                public static InterfaceC36238p<Value> PARSER = new C36128a();
                private static final Value defaultInstance;
                private Annotation annotation_;
                private int arrayDimensionCount_;
                private List<Value> arrayElement_;
                private int bitField0_;
                private int classId_;
                private double doubleValue_;
                private int enumValueId_;
                private int flags_;
                private float floatValue_;
                private long intValue_;
                private byte memoizedIsInitialized;
                private int memoizedSerializedSize;
                private int stringValue_;
                private Type type_;
                private final AbstractC36226d unknownFields;

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                public enum Type implements C36230h.a {
                    BYTE(0, 0),
                    CHAR(1, 1),
                    SHORT(2, 2),
                    INT(3, 3),
                    LONG(4, 4),
                    FLOAT(5, 5),
                    DOUBLE(6, 6),
                    BOOLEAN(7, 7),
                    STRING(8, 8),
                    CLASS(9, 9),
                    ENUM(10, 10),
                    ANNOTATION(11, 11),
                    ARRAY(12, 12);

                    private static C36230h.b<Type> internalValueMap = new C36127a();
                    private final int value;

                    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                    /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation$Argument$Value$Type$a */
                    public static class C36127a implements C36230h.b<Type> {
                        @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.b
                        /* renamed from: b, reason: merged with bridge method [inline-methods] */
                        public Type mo146694a(int i11) {
                            return Type.valueOf(i11);
                        }
                    }

                    public static Type valueOf(int i11) {
                        switch (i11) {
                            case 0:
                                return BYTE;
                            case 1:
                                return CHAR;
                            case 2:
                                return SHORT;
                            case 3:
                                return INT;
                            case 4:
                                return LONG;
                            case 5:
                                return FLOAT;
                            case 6:
                                return DOUBLE;
                            case 7:
                                return BOOLEAN;
                            case 8:
                                return STRING;
                            case 9:
                                return CLASS;
                            case 10:
                                return ENUM;
                            case 11:
                                return ANNOTATION;
                            case 12:
                                return ARRAY;
                            default:
                                return null;
                        }
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.a
                    public final int getNumber() {
                        return this.value;
                    }

                    Type(int i11, int i12) {
                        this.value = i12;
                    }
                }

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation$Argument$Value$a */
                public static class C36128a extends AbstractC36224b<Value> {
                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
                    /* renamed from: m, reason: merged with bridge method [inline-methods] */
                    public Value mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                        return new Value(c36227e, c36228f);
                    }
                }

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation$Argument$Value$b */
                public static final class C36129b extends GeneratedMessageLite.AbstractC36213b<Value, C36129b> implements InterfaceC33843a {

                    /* renamed from: b */
                    public int f135074b;

                    /* renamed from: d */
                    public long f135076d;

                    /* renamed from: e */
                    public float f135077e;

                    /* renamed from: f */
                    public double f135078f;

                    /* renamed from: g */
                    public int f135079g;

                    /* renamed from: h */
                    public int f135080h;

                    /* renamed from: i */
                    public int f135081i;

                    /* renamed from: l */
                    public int f135084l;

                    /* renamed from: m */
                    public int f135085m;

                    /* renamed from: c */
                    public Type f135075c = Type.BYTE;

                    /* renamed from: j */
                    public Annotation f135082j = Annotation.getDefaultInstance();

                    /* renamed from: k */
                    public List<Value> f135083k = Collections.EMPTY_LIST;

                    /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
                    /* renamed from: y, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public C36129b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                        Value value = null;
                        try {
                            try {
                                Value valueMo146696d = Value.PARSER.mo146696d(c36227e, c36228f);
                                if (valueMo146696d != null) {
                                    mo146712g(valueMo146696d);
                                }
                                return this;
                            } catch (InvalidProtocolBufferException e11) {
                                Value value2 = (Value) e11.getUnfinishedMessage();
                                try {
                                    throw e11;
                                } catch (Throwable th2) {
                                    th = th2;
                                    value = value2;
                                    if (value != null) {
                                        mo146712g(value);
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            if (value != null) {
                            }
                            throw th;
                        }
                    }

                    /* renamed from: o */
                    public static C36129b m146699o() {
                        return new C36129b();
                    }

                    /* renamed from: A */
                    public C36129b m146700A(int i11) {
                        this.f135074b |= 32;
                        this.f135080h = i11;
                        return this;
                    }

                    /* renamed from: B */
                    public C36129b m146701B(double d11) {
                        this.f135074b |= 8;
                        this.f135078f = d11;
                        return this;
                    }

                    /* renamed from: C */
                    public C36129b m146702C(int i11) {
                        this.f135074b |= 64;
                        this.f135081i = i11;
                        return this;
                    }

                    /* renamed from: D */
                    public C36129b m146703D(int i11) {
                        this.f135074b |= 1024;
                        this.f135085m = i11;
                        return this;
                    }

                    /* renamed from: E */
                    public C36129b m146704E(float f11) {
                        this.f135074b |= 4;
                        this.f135077e = f11;
                        return this;
                    }

                    /* renamed from: F */
                    public C36129b m146705F(long j11) {
                        this.f135074b |= 2;
                        this.f135076d = j11;
                        return this;
                    }

                    /* renamed from: G */
                    public C36129b m146706G(int i11) {
                        this.f135074b |= 16;
                        this.f135079g = i11;
                        return this;
                    }

                    /* renamed from: m */
                    public Value m146715m() {
                        Value value = new Value(this);
                        int i11 = this.f135074b;
                        int i12 = (i11 & 1) != 1 ? 0 : 1;
                        value.type_ = this.f135075c;
                        if ((i11 & 2) == 2) {
                            i12 |= 2;
                        }
                        value.intValue_ = this.f135076d;
                        if ((i11 & 4) == 4) {
                            i12 |= 4;
                        }
                        value.floatValue_ = this.f135077e;
                        if ((i11 & 8) == 8) {
                            i12 |= 8;
                        }
                        value.doubleValue_ = this.f135078f;
                        if ((i11 & 16) == 16) {
                            i12 |= 16;
                        }
                        value.stringValue_ = this.f135079g;
                        if ((i11 & 32) == 32) {
                            i12 |= 32;
                        }
                        value.classId_ = this.f135080h;
                        if ((i11 & 64) == 64) {
                            i12 |= 64;
                        }
                        value.enumValueId_ = this.f135081i;
                        if ((i11 & 128) == 128) {
                            i12 |= 128;
                        }
                        value.annotation_ = this.f135082j;
                        if ((this.f135074b & 256) == 256) {
                            this.f135083k = Collections.unmodifiableList(this.f135083k);
                            this.f135074b &= -257;
                        }
                        value.arrayElement_ = this.f135083k;
                        if ((i11 & 512) == 512) {
                            i12 |= 256;
                        }
                        value.arrayDimensionCount_ = this.f135084l;
                        if ((i11 & 1024) == 1024) {
                            i12 |= 512;
                        }
                        value.flags_ = this.f135085m;
                        value.bitField0_ = i12;
                        return value;
                    }

                    /* renamed from: p */
                    public final void m146717p() {
                        if ((this.f135074b & 256) != 256) {
                            this.f135083k = new ArrayList(this.f135083k);
                            this.f135074b |= 256;
                        }
                    }

                    /* renamed from: q */
                    public Annotation m146718q() {
                        return this.f135082j;
                    }

                    /* renamed from: r */
                    public Value m146719r(int i11) {
                        return this.f135083k.get(i11);
                    }

                    /* renamed from: s */
                    public int m146720s() {
                        return this.f135083k.size();
                    }

                    /* renamed from: u */
                    public boolean m146722u() {
                        return (this.f135074b & 128) == 128;
                    }

                    /* renamed from: w */
                    public C36129b m146724w(Annotation annotation) {
                        if ((this.f135074b & 128) != 128 || this.f135082j == Annotation.getDefaultInstance()) {
                            this.f135082j = annotation;
                        } else {
                            this.f135082j = Annotation.newBuilder(this.f135082j).mo146712g(annotation).m146748m();
                        }
                        this.f135074b |= 128;
                        return this;
                    }

                    /* renamed from: z */
                    public C36129b m146727z(int i11) {
                        this.f135074b |= 512;
                        this.f135084l = i11;
                        return this;
                    }

                    public C36129b() {
                        m146723v();
                    }

                    /* renamed from: H */
                    public C36129b m146707H(Type type) {
                        type.getClass();
                        this.f135074b |= 1;
                        this.f135075c = type;
                        return this;
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
                    public final boolean isInitialized() {
                        if (m146722u() && !m146718q().isInitialized()) {
                            return false;
                        }
                        for (int i11 = 0; i11 < m146720s(); i11++) {
                            if (!m146719r(i11).isInitialized()) {
                                return false;
                            }
                        }
                        return true;
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
                    /* renamed from: l, reason: merged with bridge method [inline-methods] */
                    public Value build() {
                        Value valueM146715m = m146715m();
                        if (valueM146715m.isInitialized()) {
                            return valueM146715m;
                        }
                        throw AbstractC36223a.a.m147482c(valueM146715m);
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
                    /* renamed from: n, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public C36129b mo146800m() {
                        return m146699o().mo146712g(m146715m());
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
                    /* renamed from: t, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Value getDefaultInstanceForType() {
                        return Value.getDefaultInstance();
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
                    /* renamed from: x, reason: merged with bridge method [inline-methods] */
                    public C36129b mo146712g(Value value) {
                        if (value == Value.getDefaultInstance()) {
                            return this;
                        }
                        if (value.hasType()) {
                            m146707H(value.getType());
                        }
                        if (value.hasIntValue()) {
                            m146705F(value.getIntValue());
                        }
                        if (value.hasFloatValue()) {
                            m146704E(value.getFloatValue());
                        }
                        if (value.hasDoubleValue()) {
                            m146701B(value.getDoubleValue());
                        }
                        if (value.hasStringValue()) {
                            m146706G(value.getStringValue());
                        }
                        if (value.hasClassId()) {
                            m146700A(value.getClassId());
                        }
                        if (value.hasEnumValueId()) {
                            m146702C(value.getEnumValueId());
                        }
                        if (value.hasAnnotation()) {
                            m146724w(value.getAnnotation());
                        }
                        if (!value.arrayElement_.isEmpty()) {
                            if (this.f135083k.isEmpty()) {
                                this.f135083k = value.arrayElement_;
                                this.f135074b &= -257;
                            } else {
                                m146717p();
                                this.f135083k.addAll(value.arrayElement_);
                            }
                        }
                        if (value.hasArrayDimensionCount()) {
                            m146727z(value.getArrayDimensionCount());
                        }
                        if (value.hasFlags()) {
                            m146703D(value.getFlags());
                        }
                        m147460j(m147459f().m147508c(value.unknownFields));
                        return this;
                    }

                    /* renamed from: v */
                    public final void m146723v() {
                    }
                }

                public static C36129b newBuilder() {
                    return C36129b.m146699o();
                }

                static {
                    Value value = new Value(true);
                    defaultInstance = value;
                    value.initFields();
                }

                public static Value getDefaultInstance() {
                    return defaultInstance;
                }

                private void initFields() {
                    this.type_ = Type.BYTE;
                    this.intValue_ = 0L;
                    this.floatValue_ = 0.0f;
                    this.doubleValue_ = 0.0d;
                    this.stringValue_ = 0;
                    this.classId_ = 0;
                    this.enumValueId_ = 0;
                    this.annotation_ = Annotation.getDefaultInstance();
                    this.arrayElement_ = Collections.EMPTY_LIST;
                    this.arrayDimensionCount_ = 0;
                    this.flags_ = 0;
                }

                public static C36129b newBuilder(Value value) {
                    return newBuilder().mo146712g(value);
                }

                public Annotation getAnnotation() {
                    return this.annotation_;
                }

                public int getArrayDimensionCount() {
                    return this.arrayDimensionCount_;
                }

                public Value getArrayElement(int i11) {
                    return this.arrayElement_.get(i11);
                }

                public int getArrayElementCount() {
                    return this.arrayElement_.size();
                }

                public List<Value> getArrayElementList() {
                    return this.arrayElement_;
                }

                public int getClassId() {
                    return this.classId_;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
                public Value getDefaultInstanceForType() {
                    return defaultInstance;
                }

                public double getDoubleValue() {
                    return this.doubleValue_;
                }

                public int getEnumValueId() {
                    return this.enumValueId_;
                }

                public int getFlags() {
                    return this.flags_;
                }

                public float getFloatValue() {
                    return this.floatValue_;
                }

                public long getIntValue() {
                    return this.intValue_;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
                public InterfaceC36238p<Value> getParserForType() {
                    return PARSER;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
                public int getSerializedSize() {
                    int i11 = this.memoizedSerializedSize;
                    if (i11 != -1) {
                        return i11;
                    }
                    int iM147396h = (this.bitField0_ & 1) == 1 ? CodedOutputStream.m147396h(1, this.type_.getNumber()) : 0;
                    if ((this.bitField0_ & 2) == 2) {
                        iM147396h += CodedOutputStream.m147380A(2, this.intValue_);
                    }
                    if ((this.bitField0_ & 4) == 4) {
                        iM147396h += CodedOutputStream.m147400l(3, this.floatValue_);
                    }
                    if ((this.bitField0_ & 8) == 8) {
                        iM147396h += CodedOutputStream.m147394f(4, this.doubleValue_);
                    }
                    if ((this.bitField0_ & 16) == 16) {
                        iM147396h += CodedOutputStream.m147403o(5, this.stringValue_);
                    }
                    if ((this.bitField0_ & 32) == 32) {
                        iM147396h += CodedOutputStream.m147403o(6, this.classId_);
                    }
                    if ((this.bitField0_ & 64) == 64) {
                        iM147396h += CodedOutputStream.m147403o(7, this.enumValueId_);
                    }
                    if ((this.bitField0_ & 128) == 128) {
                        iM147396h += CodedOutputStream.m147407s(8, this.annotation_);
                    }
                    for (int i12 = 0; i12 < this.arrayElement_.size(); i12++) {
                        iM147396h += CodedOutputStream.m147407s(9, this.arrayElement_.get(i12));
                    }
                    if ((this.bitField0_ & 512) == 512) {
                        iM147396h += CodedOutputStream.m147403o(10, this.flags_);
                    }
                    if ((this.bitField0_ & 256) == 256) {
                        iM147396h += CodedOutputStream.m147403o(11, this.arrayDimensionCount_);
                    }
                    int size = iM147396h + this.unknownFields.size();
                    this.memoizedSerializedSize = size;
                    return size;
                }

                public int getStringValue() {
                    return this.stringValue_;
                }

                public Type getType() {
                    return this.type_;
                }

                public boolean hasAnnotation() {
                    return (this.bitField0_ & 128) == 128;
                }

                public boolean hasArrayDimensionCount() {
                    return (this.bitField0_ & 256) == 256;
                }

                public boolean hasClassId() {
                    return (this.bitField0_ & 32) == 32;
                }

                public boolean hasDoubleValue() {
                    return (this.bitField0_ & 8) == 8;
                }

                public boolean hasEnumValueId() {
                    return (this.bitField0_ & 64) == 64;
                }

                public boolean hasFlags() {
                    return (this.bitField0_ & 512) == 512;
                }

                public boolean hasFloatValue() {
                    return (this.bitField0_ & 4) == 4;
                }

                public boolean hasIntValue() {
                    return (this.bitField0_ & 2) == 2;
                }

                public boolean hasStringValue() {
                    return (this.bitField0_ & 16) == 16;
                }

                public boolean hasType() {
                    return (this.bitField0_ & 1) == 1;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
                public final boolean isInitialized() {
                    byte b11 = this.memoizedIsInitialized;
                    if (b11 == 1) {
                        return true;
                    }
                    if (b11 == 0) {
                        return false;
                    }
                    if (hasAnnotation() && !getAnnotation().isInitialized()) {
                        this.memoizedIsInitialized = (byte) 0;
                        return false;
                    }
                    for (int i11 = 0; i11 < getArrayElementCount(); i11++) {
                        if (!getArrayElement(i11).isInitialized()) {
                            this.memoizedIsInitialized = (byte) 0;
                            return false;
                        }
                    }
                    this.memoizedIsInitialized = (byte) 1;
                    return true;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
                public C36129b newBuilderForType() {
                    return newBuilder();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
                public C36129b toBuilder() {
                    return newBuilder(this);
                }

                private Value(GeneratedMessageLite.AbstractC36213b abstractC36213b) {
                    super(abstractC36213b);
                    this.memoizedIsInitialized = (byte) -1;
                    this.memoizedSerializedSize = -1;
                    this.unknownFields = abstractC36213b.m147459f();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
                public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                    getSerializedSize();
                    if ((this.bitField0_ & 1) == 1) {
                        codedOutputStream.m147424S(1, this.type_.getNumber());
                    }
                    if ((this.bitField0_ & 2) == 2) {
                        codedOutputStream.m147451t0(2, this.intValue_);
                    }
                    if ((this.bitField0_ & 4) == 4) {
                        codedOutputStream.m147428W(3, this.floatValue_);
                    }
                    if ((this.bitField0_ & 8) == 8) {
                        codedOutputStream.m147422Q(4, this.doubleValue_);
                    }
                    if ((this.bitField0_ & 16) == 16) {
                        codedOutputStream.m147432a0(5, this.stringValue_);
                    }
                    if ((this.bitField0_ & 32) == 32) {
                        codedOutputStream.m147432a0(6, this.classId_);
                    }
                    if ((this.bitField0_ & 64) == 64) {
                        codedOutputStream.m147432a0(7, this.enumValueId_);
                    }
                    if ((this.bitField0_ & 128) == 128) {
                        codedOutputStream.m147435d0(8, this.annotation_);
                    }
                    for (int i11 = 0; i11 < this.arrayElement_.size(); i11++) {
                        codedOutputStream.m147435d0(9, this.arrayElement_.get(i11));
                    }
                    if ((this.bitField0_ & 512) == 512) {
                        codedOutputStream.m147432a0(10, this.flags_);
                    }
                    if ((this.bitField0_ & 256) == 256) {
                        codedOutputStream.m147432a0(11, this.arrayDimensionCount_);
                    }
                    codedOutputStream.m147440i0(this.unknownFields);
                }

                private Value(boolean z11) {
                    this.memoizedIsInitialized = (byte) -1;
                    this.memoizedSerializedSize = -1;
                    this.unknownFields = AbstractC36226d.f135442a;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r5v0 */
                /* JADX WARN: Type inference failed for: r5v1 */
                /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
                private Value(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                    this.memoizedIsInitialized = (byte) -1;
                    this.memoizedSerializedSize = -1;
                    initFields();
                    AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
                    CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
                    boolean z11 = false;
                    char c11 = 0;
                    while (true) {
                        ?? unknownField = 256;
                        if (!z11) {
                            try {
                                try {
                                    int iM147539K = c36227e.m147539K();
                                    switch (iM147539K) {
                                        case 0:
                                            z11 = true;
                                        case 8:
                                            int iM147558n = c36227e.m147558n();
                                            Type typeValueOf = Type.valueOf(iM147558n);
                                            if (typeValueOf == null) {
                                                codedOutputStreamM147388J.m147446o0(iM147539K);
                                                codedOutputStreamM147388J.m147446o0(iM147558n);
                                            } else {
                                                this.bitField0_ |= 1;
                                                this.type_ = typeValueOf;
                                            }
                                        case 16:
                                            this.bitField0_ |= 2;
                                            this.intValue_ = c36227e.m147536H();
                                        case 29:
                                            this.bitField0_ |= 4;
                                            this.floatValue_ = c36227e.m147561q();
                                        case 33:
                                            this.bitField0_ |= 8;
                                            this.doubleValue_ = c36227e.m147557m();
                                        case 40:
                                            this.bitField0_ |= 16;
                                            this.stringValue_ = c36227e.m147563s();
                                        case 48:
                                            this.bitField0_ |= 32;
                                            this.classId_ = c36227e.m147563s();
                                        case 56:
                                            this.bitField0_ |= 64;
                                            this.enumValueId_ = c36227e.m147563s();
                                        case 66:
                                            C36133b builder = (this.bitField0_ & 128) == 128 ? this.annotation_.toBuilder() : null;
                                            Annotation annotation = (Annotation) c36227e.m147565u(Annotation.PARSER, c36228f);
                                            this.annotation_ = annotation;
                                            if (builder != null) {
                                                builder.mo146712g(annotation);
                                                this.annotation_ = builder.m146748m();
                                            }
                                            this.bitField0_ |= 128;
                                        case 74:
                                            if ((c11 & 256) != 256) {
                                                this.arrayElement_ = new ArrayList();
                                                c11 = 256;
                                            }
                                            this.arrayElement_.add(c36227e.m147565u(PARSER, c36228f));
                                        case 80:
                                            this.bitField0_ |= 512;
                                            this.flags_ = c36227e.m147563s();
                                        case 88:
                                            this.bitField0_ |= 256;
                                            this.arrayDimensionCount_ = c36227e.m147563s();
                                        default:
                                            unknownField = parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K);
                                            if (unknownField == 0) {
                                                z11 = true;
                                            }
                                    }
                                } catch (Throwable th2) {
                                    if ((c11 & 256) == unknownField) {
                                        this.arrayElement_ = Collections.unmodifiableList(this.arrayElement_);
                                    }
                                    try {
                                        codedOutputStreamM147388J.m147415I();
                                    } catch (IOException unused) {
                                    } catch (Throwable th3) {
                                        this.unknownFields = bVarM147505s.m147524i();
                                        throw th3;
                                    }
                                    this.unknownFields = bVarM147505s.m147524i();
                                    makeExtensionsImmutable();
                                    throw th2;
                                }
                            } catch (InvalidProtocolBufferException e11) {
                                throw e11.setUnfinishedMessage(this);
                            } catch (IOException e12) {
                                throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                            }
                        } else {
                            if ((c11 & 256) == 256) {
                                this.arrayElement_ = Collections.unmodifiableList(this.arrayElement_);
                            }
                            try {
                                codedOutputStreamM147388J.m147415I();
                            } catch (IOException unused2) {
                            } catch (Throwable th4) {
                                this.unknownFields = bVarM147505s.m147524i();
                                throw th4;
                            }
                            this.unknownFields = bVarM147505s.m147524i();
                            makeExtensionsImmutable();
                            return;
                        }
                    }
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation$Argument$a */
            public static class C36130a extends AbstractC36224b<Argument> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
                /* renamed from: m, reason: merged with bridge method [inline-methods] */
                public Argument mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                    return new Argument(c36227e, c36228f);
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation$Argument$b */
            public static final class C36131b extends GeneratedMessageLite.AbstractC36213b<Argument, C36131b> implements InterfaceC33844b {

                /* renamed from: b */
                public int f135086b;

                /* renamed from: c */
                public int f135087c;

                /* renamed from: d */
                public Value f135088d = Value.getDefaultInstance();

                /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
                /* renamed from: v, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public C36131b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                    Argument argument = null;
                    try {
                        try {
                            Argument argumentMo146696d = Argument.PARSER.mo146696d(c36227e, c36228f);
                            if (argumentMo146696d != null) {
                                mo146712g(argumentMo146696d);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e11) {
                            Argument argument2 = (Argument) e11.getUnfinishedMessage();
                            try {
                                throw e11;
                            } catch (Throwable th2) {
                                th = th2;
                                argument = argument2;
                                if (argument != null) {
                                    mo146712g(argument);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (argument != null) {
                        }
                        throw th;
                    }
                }

                /* renamed from: o */
                public static C36131b m146730o() {
                    return new C36131b();
                }

                /* renamed from: m */
                public Argument m146733m() {
                    Argument argument = new Argument(this);
                    int i11 = this.f135086b;
                    int i12 = (i11 & 1) != 1 ? 0 : 1;
                    argument.nameId_ = this.f135087c;
                    if ((i11 & 2) == 2) {
                        i12 |= 2;
                    }
                    argument.value_ = this.f135088d;
                    argument.bitField0_ = i12;
                    return argument;
                }

                /* renamed from: q */
                public Value m146736q() {
                    return this.f135088d;
                }

                /* renamed from: r */
                public boolean m146737r() {
                    return (this.f135086b & 1) == 1;
                }

                /* renamed from: s */
                public boolean m146738s() {
                    return (this.f135086b & 2) == 2;
                }

                /* renamed from: w */
                public C36131b m146741w(Value value) {
                    if ((this.f135086b & 2) != 2 || this.f135088d == Value.getDefaultInstance()) {
                        this.f135088d = value;
                    } else {
                        this.f135088d = Value.newBuilder(this.f135088d).mo146712g(value).m146715m();
                    }
                    this.f135086b |= 2;
                    return this;
                }

                /* renamed from: x */
                public C36131b m146742x(int i11) {
                    this.f135086b |= 1;
                    this.f135087c = i11;
                    return this;
                }

                public C36131b() {
                    m146731t();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
                public final boolean isInitialized() {
                    if (!m146737r() || !m146738s() || !m146736q().isInitialized()) {
                        return false;
                    }
                    return true;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
                /* renamed from: l, reason: merged with bridge method [inline-methods] */
                public Argument build() {
                    Argument argumentM146733m = m146733m();
                    if (argumentM146733m.isInitialized()) {
                        return argumentM146733m;
                    }
                    throw AbstractC36223a.a.m147482c(argumentM146733m);
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
                /* renamed from: n, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public C36131b mo146800m() {
                    return m146730o().mo146712g(m146733m());
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
                /* renamed from: p, reason: merged with bridge method [inline-methods] */
                public Argument getDefaultInstanceForType() {
                    return Argument.getDefaultInstance();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
                /* renamed from: u, reason: merged with bridge method [inline-methods] */
                public C36131b mo146712g(Argument argument) {
                    if (argument == Argument.getDefaultInstance()) {
                        return this;
                    }
                    if (argument.hasNameId()) {
                        m146742x(argument.getNameId());
                    }
                    if (argument.hasValue()) {
                        m146741w(argument.getValue());
                    }
                    m147460j(m147459f().m147508c(argument.unknownFields));
                    return this;
                }

                /* renamed from: t */
                private void m146731t() {
                }
            }

            private void initFields() {
                this.nameId_ = 0;
                this.value_ = Value.getDefaultInstance();
            }

            public static C36131b newBuilder() {
                return C36131b.m146730o();
            }

            static {
                Argument argument = new Argument(true);
                defaultInstance = argument;
                argument.initFields();
            }

            public static Argument getDefaultInstance() {
                return defaultInstance;
            }

            public static C36131b newBuilder(Argument argument) {
                return newBuilder().mo146712g(argument);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public Argument getDefaultInstanceForType() {
                return defaultInstance;
            }

            public int getNameId() {
                return this.nameId_;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
            public InterfaceC36238p<Argument> getParserForType() {
                return PARSER;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
            public int getSerializedSize() {
                int i11 = this.memoizedSerializedSize;
                if (i11 != -1) {
                    return i11;
                }
                int iM147403o = (this.bitField0_ & 1) == 1 ? CodedOutputStream.m147403o(1, this.nameId_) : 0;
                if ((this.bitField0_ & 2) == 2) {
                    iM147403o += CodedOutputStream.m147407s(2, this.value_);
                }
                int size = iM147403o + this.unknownFields.size();
                this.memoizedSerializedSize = size;
                return size;
            }

            public Value getValue() {
                return this.value_;
            }

            public boolean hasNameId() {
                return (this.bitField0_ & 1) == 1;
            }

            public boolean hasValue() {
                return (this.bitField0_ & 2) == 2;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                byte b11 = this.memoizedIsInitialized;
                if (b11 == 1) {
                    return true;
                }
                if (b11 == 0) {
                    return false;
                }
                if (!hasNameId()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
                if (!hasValue()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
                if (getValue().isInitialized()) {
                    this.memoizedIsInitialized = (byte) 1;
                    return true;
                }
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
            public C36131b newBuilderForType() {
                return newBuilder();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
            public C36131b toBuilder() {
                return newBuilder(this);
            }

            private Argument(GeneratedMessageLite.AbstractC36213b abstractC36213b) {
                super(abstractC36213b);
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = abstractC36213b.m147459f();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                getSerializedSize();
                if ((this.bitField0_ & 1) == 1) {
                    codedOutputStream.m147432a0(1, this.nameId_);
                }
                if ((this.bitField0_ & 2) == 2) {
                    codedOutputStream.m147435d0(2, this.value_);
                }
                codedOutputStream.m147440i0(this.unknownFields);
            }

            private Argument(boolean z11) {
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = AbstractC36226d.f135442a;
            }

            private Argument(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                initFields();
                AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
                CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
                boolean z11 = false;
                while (!z11) {
                    try {
                        try {
                            int iM147539K = c36227e.m147539K();
                            if (iM147539K != 0) {
                                if (iM147539K == 8) {
                                    this.bitField0_ |= 1;
                                    this.nameId_ = c36227e.m147563s();
                                } else if (iM147539K != 18) {
                                    if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                    }
                                } else {
                                    Value.C36129b builder = (this.bitField0_ & 2) == 2 ? this.value_.toBuilder() : null;
                                    Value value = (Value) c36227e.m147565u(Value.PARSER, c36228f);
                                    this.value_ = value;
                                    if (builder != null) {
                                        builder.mo146712g(value);
                                        this.value_ = builder.m146715m();
                                    }
                                    this.bitField0_ |= 2;
                                }
                            }
                            z11 = true;
                        } catch (Throwable th2) {
                            try {
                                codedOutputStreamM147388J.m147415I();
                            } catch (IOException unused) {
                            } catch (Throwable th3) {
                                this.unknownFields = bVarM147505s.m147524i();
                                throw th3;
                            }
                            this.unknownFields = bVarM147505s.m147524i();
                            makeExtensionsImmutable();
                            throw th2;
                        }
                    } catch (InvalidProtocolBufferException e11) {
                        throw e11.setUnfinishedMessage(this);
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                    }
                }
                try {
                    codedOutputStreamM147388J.m147415I();
                } catch (IOException unused2) {
                } catch (Throwable th4) {
                    this.unknownFields = bVarM147505s.m147524i();
                    throw th4;
                }
                this.unknownFields = bVarM147505s.m147524i();
                makeExtensionsImmutable();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation$a */
        public static class C36132a extends AbstractC36224b<Annotation> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Annotation mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new Annotation(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation$b */
        public static final class C36133b extends GeneratedMessageLite.AbstractC36213b<Annotation, C36133b> implements InterfaceC33845c {

            /* renamed from: b */
            public int f135089b;

            /* renamed from: c */
            public int f135090c;

            /* renamed from: d */
            public List<Argument> f135091d = Collections.EMPTY_LIST;

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: w, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36133b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                Annotation annotation = null;
                try {
                    try {
                        Annotation annotationMo146696d = Annotation.PARSER.mo146696d(c36227e, c36228f);
                        if (annotationMo146696d != null) {
                            mo146712g(annotationMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        Annotation annotation2 = (Annotation) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            annotation = annotation2;
                            if (annotation != null) {
                                mo146712g(annotation);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (annotation != null) {
                    }
                    throw th;
                }
            }

            /* renamed from: o */
            public static C36133b m146745o() {
                return new C36133b();
            }

            /* renamed from: m */
            public Annotation m146748m() {
                Annotation annotation = new Annotation(this);
                int i11 = (this.f135089b & 1) != 1 ? 0 : 1;
                annotation.id_ = this.f135090c;
                if ((this.f135089b & 2) == 2) {
                    this.f135091d = Collections.unmodifiableList(this.f135091d);
                    this.f135089b &= -3;
                }
                annotation.argument_ = this.f135091d;
                annotation.bitField0_ = i11;
                return annotation;
            }

            /* renamed from: p */
            public final void m146750p() {
                if ((this.f135089b & 2) != 2) {
                    this.f135091d = new ArrayList(this.f135091d);
                    this.f135089b |= 2;
                }
            }

            /* renamed from: q */
            public Argument m146751q(int i11) {
                return this.f135091d.get(i11);
            }

            /* renamed from: r */
            public int m146752r() {
                return this.f135091d.size();
            }

            /* renamed from: t */
            public boolean m146754t() {
                return (this.f135089b & 1) == 1;
            }

            /* renamed from: x */
            public C36133b m146757x(int i11) {
                this.f135089b |= 1;
                this.f135090c = i11;
                return this;
            }

            public C36133b() {
                m146746u();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                if (!m146754t()) {
                    return false;
                }
                for (int i11 = 0; i11 < m146752r(); i11++) {
                    if (!m146751q(i11).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: l, reason: merged with bridge method [inline-methods] */
            public Annotation build() {
                Annotation annotationM146748m = m146748m();
                if (annotationM146748m.isInitialized()) {
                    return annotationM146748m;
                }
                throw AbstractC36223a.a.m147482c(annotationM146748m);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: n, reason: merged with bridge method [inline-methods] */
            public C36133b mo146800m() {
                return m146745o().mo146712g(m146748m());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: s, reason: merged with bridge method [inline-methods] */
            public Annotation getDefaultInstanceForType() {
                return Annotation.getDefaultInstance();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: v, reason: merged with bridge method [inline-methods] */
            public C36133b mo146712g(Annotation annotation) {
                if (annotation == Annotation.getDefaultInstance()) {
                    return this;
                }
                if (annotation.hasId()) {
                    m146757x(annotation.getId());
                }
                if (!annotation.argument_.isEmpty()) {
                    if (this.f135091d.isEmpty()) {
                        this.f135091d = annotation.argument_;
                        this.f135089b &= -3;
                    } else {
                        m146750p();
                        this.f135091d.addAll(annotation.argument_);
                    }
                }
                m147460j(m147459f().m147508c(annotation.unknownFields));
                return this;
            }

            /* renamed from: u */
            private void m146746u() {
            }
        }

        private void initFields() {
            this.id_ = 0;
            this.argument_ = Collections.EMPTY_LIST;
        }

        public static C36133b newBuilder() {
            return C36133b.m146745o();
        }

        static {
            Annotation annotation = new Annotation(true);
            defaultInstance = annotation;
            annotation.initFields();
        }

        public static Annotation getDefaultInstance() {
            return defaultInstance;
        }

        public static C36133b newBuilder(Annotation annotation) {
            return newBuilder().mo146712g(annotation);
        }

        public Argument getArgument(int i11) {
            return this.argument_.get(i11);
        }

        public int getArgumentCount() {
            return this.argument_.size();
        }

        public List<Argument> getArgumentList() {
            return this.argument_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public Annotation getDefaultInstanceForType() {
            return defaultInstance;
        }

        public int getId() {
            return this.id_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<Annotation> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147403o = (this.bitField0_ & 1) == 1 ? CodedOutputStream.m147403o(1, this.id_) : 0;
            for (int i12 = 0; i12 < this.argument_.size(); i12++) {
                iM147403o += CodedOutputStream.m147407s(2, this.argument_.get(i12));
            }
            int size = iM147403o + this.unknownFields.size();
            this.memoizedSerializedSize = size;
            return size;
        }

        public boolean hasId() {
            return (this.bitField0_ & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            if (!hasId()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            for (int i11 = 0; i11 < getArgumentCount(); i11++) {
                if (!getArgument(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36133b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36133b toBuilder() {
            return newBuilder(this);
        }

        private Annotation(GeneratedMessageLite.AbstractC36213b abstractC36213b) {
            super(abstractC36213b);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36213b.m147459f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.m147432a0(1, this.id_);
            }
            for (int i11 = 0; i11 < this.argument_.size(); i11++) {
                codedOutputStream.m147435d0(2, this.argument_.get(i11));
            }
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private Annotation(boolean z11) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Annotation(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            char c11 = 0;
            while (!z11) {
                try {
                    try {
                        int iM147539K = c36227e.m147539K();
                        if (iM147539K != 0) {
                            if (iM147539K == 8) {
                                this.bitField0_ |= 1;
                                this.id_ = c36227e.m147563s();
                            } else if (iM147539K != 18) {
                                if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                }
                            } else {
                                if ((c11 & 2) != 2) {
                                    this.argument_ = new ArrayList();
                                    c11 = 2;
                                }
                                this.argument_.add(c36227e.m147565u(Argument.PARSER, c36228f));
                            }
                        }
                        z11 = true;
                    } catch (Throwable th2) {
                        if ((c11 & 2) == 2) {
                            this.argument_ = Collections.unmodifiableList(this.argument_);
                        }
                        try {
                            codedOutputStreamM147388J.m147415I();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.unknownFields = bVarM147505s.m147524i();
                            throw th3;
                        }
                        this.unknownFields = bVarM147505s.m147524i();
                        makeExtensionsImmutable();
                        throw th2;
                    }
                } catch (InvalidProtocolBufferException e11) {
                    throw e11.setUnfinishedMessage(this);
                } catch (IOException e12) {
                    throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                }
            }
            if ((c11 & 2) == 2) {
                this.argument_ = Collections.unmodifiableList(this.argument_);
            }
            try {
                codedOutputStreamM147388J.m147415I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.unknownFields = bVarM147505s.m147524i();
                throw th4;
            }
            this.unknownFields = bVarM147505s.m147524i();
            makeExtensionsImmutable();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Class extends GeneratedMessageLite.ExtendableMessage<Class> implements InterfaceC33846d {
        public static InterfaceC36238p<Class> PARSER = new C36135a();
        private static final Class defaultInstance;
        private int bitField0_;
        private int companionObjectName_;
        private List<Constructor> constructor_;
        private int contextReceiverTypeIdMemoizedSerializedSize;
        private List<Integer> contextReceiverTypeId_;
        private List<Type> contextReceiverType_;
        private List<EnumEntry> enumEntry_;
        private int flags_;
        private int fqName_;
        private List<Function> function_;
        private int inlineClassUnderlyingPropertyName_;
        private int inlineClassUnderlyingTypeId_;
        private Type inlineClassUnderlyingType_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private int multiFieldValueClassUnderlyingNameMemoizedSerializedSize;
        private List<Integer> multiFieldValueClassUnderlyingName_;
        private int multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize;
        private List<Integer> multiFieldValueClassUnderlyingTypeId_;
        private List<Type> multiFieldValueClassUnderlyingType_;
        private int nestedClassNameMemoizedSerializedSize;
        private List<Integer> nestedClassName_;
        private List<Property> property_;
        private int sealedSubclassFqNameMemoizedSerializedSize;
        private List<Integer> sealedSubclassFqName_;
        private int supertypeIdMemoizedSerializedSize;
        private List<Integer> supertypeId_;
        private List<Type> supertype_;
        private List<TypeAlias> typeAlias_;
        private List<TypeParameter> typeParameter_;
        private TypeTable typeTable_;
        private final AbstractC36226d unknownFields;
        private VersionRequirementTable versionRequirementTable_;
        private List<Integer> versionRequirement_;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum Kind implements C36230h.a {
            CLASS(0, 0),
            INTERFACE(1, 1),
            ENUM_CLASS(2, 2),
            ENUM_ENTRY(3, 3),
            ANNOTATION_CLASS(4, 4),
            OBJECT(5, 5),
            COMPANION_OBJECT(6, 6);

            private static C36230h.b<Kind> internalValueMap = new C36134a();
            private final int value;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class$Kind$a */
            public static class C36134a implements C36230h.b<Kind> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.b
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public Kind mo146694a(int i11) {
                    return Kind.valueOf(i11);
                }
            }

            public static Kind valueOf(int i11) {
                switch (i11) {
                    case 0:
                        return CLASS;
                    case 1:
                        return INTERFACE;
                    case 2:
                        return ENUM_CLASS;
                    case 3:
                        return ENUM_ENTRY;
                    case 4:
                        return ANNOTATION_CLASS;
                    case 5:
                        return OBJECT;
                    case 6:
                        return COMPANION_OBJECT;
                    default:
                        return null;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.a
            public final int getNumber() {
                return this.value;
            }

            Kind(int i11, int i12) {
                this.value = i12;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class$a */
        public static class C36135a extends AbstractC36224b<Class> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Class mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new Class(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class$b */
        public static final class C36136b extends GeneratedMessageLite.AbstractC36214c<Class, C36136b> implements InterfaceC33846d {

            /* renamed from: A */
            public List<Integer> f135092A;

            /* renamed from: B */
            public VersionRequirementTable f135093B;

            /* renamed from: d */
            public int f135094d;

            /* renamed from: e */
            public int f135095e = 6;

            /* renamed from: f */
            public int f135096f;

            /* renamed from: g */
            public int f135097g;

            /* renamed from: h */
            public List<TypeParameter> f135098h;

            /* renamed from: i */
            public List<Type> f135099i;

            /* renamed from: j */
            public List<Integer> f135100j;

            /* renamed from: k */
            public List<Integer> f135101k;

            /* renamed from: l */
            public List<Type> f135102l;

            /* renamed from: m */
            public List<Integer> f135103m;

            /* renamed from: n */
            public List<Constructor> f135104n;

            /* renamed from: o */
            public List<Function> f135105o;

            /* renamed from: p */
            public List<Property> f135106p;

            /* renamed from: q */
            public List<TypeAlias> f135107q;

            /* renamed from: r */
            public List<EnumEntry> f135108r;

            /* renamed from: s */
            public List<Integer> f135109s;

            /* renamed from: t */
            public int f135110t;

            /* renamed from: u */
            public Type f135111u;

            /* renamed from: v */
            public int f135112v;

            /* renamed from: w */
            public List<Integer> f135113w;

            /* renamed from: x */
            public List<Type> f135114x;

            /* renamed from: y */
            public List<Integer> f135115y;

            /* renamed from: z */
            public TypeTable f135116z;

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: l0, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36136b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                Class r02 = null;
                try {
                    try {
                        Class classMo146696d = Class.PARSER.mo146696d(c36227e, c36228f);
                        if (classMo146696d != null) {
                            mo146712g(classMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        Class r42 = (Class) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            r02 = r42;
                            if (r02 != null) {
                                mo146712g(r02);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (r02 != null) {
                    }
                    throw th;
                }
            }

            /* renamed from: u */
            public static C36136b m146762u() {
                return new C36136b();
            }

            /* renamed from: A */
            public final void m146763A() {
                if ((this.f135094d & 262144) != 262144) {
                    this.f135113w = new ArrayList(this.f135113w);
                    this.f135094d |= 262144;
                }
            }

            /* renamed from: B */
            public final void m146764B() {
                if ((this.f135094d & 1048576) != 1048576) {
                    this.f135115y = new ArrayList(this.f135115y);
                    this.f135094d |= 1048576;
                }
            }

            /* renamed from: C */
            public final void m146765C() {
                if ((this.f135094d & 524288) != 524288) {
                    this.f135114x = new ArrayList(this.f135114x);
                    this.f135094d |= 524288;
                }
            }

            /* renamed from: D */
            public final void m146766D() {
                if ((this.f135094d & 64) != 64) {
                    this.f135101k = new ArrayList(this.f135101k);
                    this.f135094d |= 64;
                }
            }

            /* renamed from: E */
            public final void m146767E() {
                if ((this.f135094d & 2048) != 2048) {
                    this.f135106p = new ArrayList(this.f135106p);
                    this.f135094d |= 2048;
                }
            }

            /* renamed from: F */
            public final void m146768F() {
                if ((this.f135094d & 16384) != 16384) {
                    this.f135109s = new ArrayList(this.f135109s);
                    this.f135094d |= 16384;
                }
            }

            /* renamed from: G */
            public final void m146769G() {
                if ((this.f135094d & 32) != 32) {
                    this.f135100j = new ArrayList(this.f135100j);
                    this.f135094d |= 32;
                }
            }

            /* renamed from: H */
            public final void m146770H() {
                if ((this.f135094d & 16) != 16) {
                    this.f135099i = new ArrayList(this.f135099i);
                    this.f135094d |= 16;
                }
            }

            /* renamed from: I */
            public final void m146771I() {
                if ((this.f135094d & 4096) != 4096) {
                    this.f135107q = new ArrayList(this.f135107q);
                    this.f135094d |= 4096;
                }
            }

            /* renamed from: J */
            public final void m146772J() {
                if ((this.f135094d & 8) != 8) {
                    this.f135098h = new ArrayList(this.f135098h);
                    this.f135094d |= 8;
                }
            }

            /* renamed from: K */
            public final void m146773K() {
                if ((this.f135094d & 4194304) != 4194304) {
                    this.f135092A = new ArrayList(this.f135092A);
                    this.f135094d |= 4194304;
                }
            }

            /* renamed from: L */
            public Constructor m146774L(int i11) {
                return this.f135104n.get(i11);
            }

            /* renamed from: M */
            public int m146775M() {
                return this.f135104n.size();
            }

            /* renamed from: N */
            public Type m146776N(int i11) {
                return this.f135102l.get(i11);
            }

            /* renamed from: O */
            public int m146777O() {
                return this.f135102l.size();
            }

            /* renamed from: Q */
            public EnumEntry m146779Q(int i11) {
                return this.f135108r.get(i11);
            }

            /* renamed from: R */
            public int m146780R() {
                return this.f135108r.size();
            }

            /* renamed from: S */
            public Function m146781S(int i11) {
                return this.f135105o.get(i11);
            }

            /* renamed from: T */
            public int m146782T() {
                return this.f135105o.size();
            }

            /* renamed from: U */
            public Type m146783U() {
                return this.f135111u;
            }

            /* renamed from: V */
            public Type m146784V(int i11) {
                return this.f135114x.get(i11);
            }

            /* renamed from: W */
            public int m146785W() {
                return this.f135114x.size();
            }

            /* renamed from: X */
            public Property m146786X(int i11) {
                return this.f135106p.get(i11);
            }

            /* renamed from: Y */
            public int m146787Y() {
                return this.f135106p.size();
            }

            /* renamed from: Z */
            public Type m146788Z(int i11) {
                return this.f135099i.get(i11);
            }

            /* renamed from: a0 */
            public int m146789a0() {
                return this.f135099i.size();
            }

            /* renamed from: b0 */
            public TypeAlias m146790b0(int i11) {
                return this.f135107q.get(i11);
            }

            /* renamed from: c0 */
            public int m146791c0() {
                return this.f135107q.size();
            }

            /* renamed from: d0 */
            public TypeParameter m146792d0(int i11) {
                return this.f135098h.get(i11);
            }

            /* renamed from: e0 */
            public int m146793e0() {
                return this.f135098h.size();
            }

            /* renamed from: f0 */
            public TypeTable m146794f0() {
                return this.f135116z;
            }

            /* renamed from: g0 */
            public boolean m146795g0() {
                return (this.f135094d & 2) == 2;
            }

            /* renamed from: h0 */
            public boolean m146796h0() {
                return (this.f135094d & 65536) == 65536;
            }

            /* renamed from: i0 */
            public boolean m146797i0() {
                return (this.f135094d & 2097152) == 2097152;
            }

            /* renamed from: m0 */
            public C36136b m146801m0(Type type) {
                if ((this.f135094d & 65536) != 65536 || this.f135111u == Type.getDefaultInstance()) {
                    this.f135111u = type;
                } else {
                    this.f135111u = Type.newBuilder(this.f135111u).mo146712g(type).m147100s();
                }
                this.f135094d |= 65536;
                return this;
            }

            /* renamed from: n0 */
            public C36136b m146802n0(TypeTable typeTable) {
                if ((this.f135094d & 2097152) != 2097152 || this.f135116z == TypeTable.getDefaultInstance()) {
                    this.f135116z = typeTable;
                } else {
                    this.f135116z = TypeTable.newBuilder(this.f135116z).mo146712g(typeTable).m147160m();
                }
                this.f135094d |= 2097152;
                return this;
            }

            /* renamed from: o0 */
            public C36136b m146803o0(VersionRequirementTable versionRequirementTable) {
                if ((this.f135094d & 8388608) != 8388608 || this.f135093B == VersionRequirementTable.getDefaultInstance()) {
                    this.f135093B = versionRequirementTable;
                } else {
                    this.f135093B = VersionRequirementTable.newBuilder(this.f135093B).mo146712g(versionRequirementTable).m147213m();
                }
                this.f135094d |= 8388608;
                return this;
            }

            /* renamed from: p0 */
            public C36136b m146804p0(int i11) {
                this.f135094d |= 4;
                this.f135097g = i11;
                return this;
            }

            /* renamed from: q0 */
            public C36136b m146805q0(int i11) {
                this.f135094d |= 1;
                this.f135095e = i11;
                return this;
            }

            /* renamed from: r0 */
            public C36136b m146807r0(int i11) {
                this.f135094d |= 2;
                this.f135096f = i11;
                return this;
            }

            /* renamed from: s */
            public Class m146808s() {
                Class r02 = new Class(this);
                int i11 = this.f135094d;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                r02.flags_ = this.f135095e;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                r02.fqName_ = this.f135096f;
                if ((i11 & 4) == 4) {
                    i12 |= 4;
                }
                r02.companionObjectName_ = this.f135097g;
                if ((this.f135094d & 8) == 8) {
                    this.f135098h = Collections.unmodifiableList(this.f135098h);
                    this.f135094d &= -9;
                }
                r02.typeParameter_ = this.f135098h;
                if ((this.f135094d & 16) == 16) {
                    this.f135099i = Collections.unmodifiableList(this.f135099i);
                    this.f135094d &= -17;
                }
                r02.supertype_ = this.f135099i;
                if ((this.f135094d & 32) == 32) {
                    this.f135100j = Collections.unmodifiableList(this.f135100j);
                    this.f135094d &= -33;
                }
                r02.supertypeId_ = this.f135100j;
                if ((this.f135094d & 64) == 64) {
                    this.f135101k = Collections.unmodifiableList(this.f135101k);
                    this.f135094d &= -65;
                }
                r02.nestedClassName_ = this.f135101k;
                if ((this.f135094d & 128) == 128) {
                    this.f135102l = Collections.unmodifiableList(this.f135102l);
                    this.f135094d &= -129;
                }
                r02.contextReceiverType_ = this.f135102l;
                if ((this.f135094d & 256) == 256) {
                    this.f135103m = Collections.unmodifiableList(this.f135103m);
                    this.f135094d &= -257;
                }
                r02.contextReceiverTypeId_ = this.f135103m;
                if ((this.f135094d & 512) == 512) {
                    this.f135104n = Collections.unmodifiableList(this.f135104n);
                    this.f135094d &= -513;
                }
                r02.constructor_ = this.f135104n;
                if ((this.f135094d & 1024) == 1024) {
                    this.f135105o = Collections.unmodifiableList(this.f135105o);
                    this.f135094d &= -1025;
                }
                r02.function_ = this.f135105o;
                if ((this.f135094d & 2048) == 2048) {
                    this.f135106p = Collections.unmodifiableList(this.f135106p);
                    this.f135094d &= -2049;
                }
                r02.property_ = this.f135106p;
                if ((this.f135094d & 4096) == 4096) {
                    this.f135107q = Collections.unmodifiableList(this.f135107q);
                    this.f135094d &= -4097;
                }
                r02.typeAlias_ = this.f135107q;
                if ((this.f135094d & 8192) == 8192) {
                    this.f135108r = Collections.unmodifiableList(this.f135108r);
                    this.f135094d &= -8193;
                }
                r02.enumEntry_ = this.f135108r;
                if ((this.f135094d & 16384) == 16384) {
                    this.f135109s = Collections.unmodifiableList(this.f135109s);
                    this.f135094d &= -16385;
                }
                r02.sealedSubclassFqName_ = this.f135109s;
                if ((i11 & 32768) == 32768) {
                    i12 |= 8;
                }
                r02.inlineClassUnderlyingPropertyName_ = this.f135110t;
                if ((i11 & 65536) == 65536) {
                    i12 |= 16;
                }
                r02.inlineClassUnderlyingType_ = this.f135111u;
                if ((i11 & 131072) == 131072) {
                    i12 |= 32;
                }
                r02.inlineClassUnderlyingTypeId_ = this.f135112v;
                if ((this.f135094d & 262144) == 262144) {
                    this.f135113w = Collections.unmodifiableList(this.f135113w);
                    this.f135094d &= -262145;
                }
                r02.multiFieldValueClassUnderlyingName_ = this.f135113w;
                if ((this.f135094d & 524288) == 524288) {
                    this.f135114x = Collections.unmodifiableList(this.f135114x);
                    this.f135094d &= -524289;
                }
                r02.multiFieldValueClassUnderlyingType_ = this.f135114x;
                if ((this.f135094d & 1048576) == 1048576) {
                    this.f135115y = Collections.unmodifiableList(this.f135115y);
                    this.f135094d &= -1048577;
                }
                r02.multiFieldValueClassUnderlyingTypeId_ = this.f135115y;
                if ((i11 & 2097152) == 2097152) {
                    i12 |= 64;
                }
                r02.typeTable_ = this.f135116z;
                if ((this.f135094d & 4194304) == 4194304) {
                    this.f135092A = Collections.unmodifiableList(this.f135092A);
                    this.f135094d &= -4194305;
                }
                r02.versionRequirement_ = this.f135092A;
                if ((i11 & 8388608) == 8388608) {
                    i12 |= 128;
                }
                r02.versionRequirementTable_ = this.f135093B;
                r02.bitField0_ = i12;
                return r02;
            }

            /* renamed from: s0 */
            public C36136b m146809s0(int i11) {
                this.f135094d |= 32768;
                this.f135110t = i11;
                return this;
            }

            /* renamed from: t0 */
            public C36136b m146811t0(int i11) {
                this.f135094d |= 131072;
                this.f135112v = i11;
                return this;
            }

            /* renamed from: v */
            public final void m146812v() {
                if ((this.f135094d & 512) != 512) {
                    this.f135104n = new ArrayList(this.f135104n);
                    this.f135094d |= 512;
                }
            }

            /* renamed from: w */
            public final void m146813w() {
                if ((this.f135094d & 256) != 256) {
                    this.f135103m = new ArrayList(this.f135103m);
                    this.f135094d |= 256;
                }
            }

            /* renamed from: x */
            public final void m146814x() {
                if ((this.f135094d & 128) != 128) {
                    this.f135102l = new ArrayList(this.f135102l);
                    this.f135094d |= 128;
                }
            }

            /* renamed from: y */
            public final void m146815y() {
                if ((this.f135094d & 8192) != 8192) {
                    this.f135108r = new ArrayList(this.f135108r);
                    this.f135094d |= 8192;
                }
            }

            /* renamed from: z */
            public final void m146816z() {
                if ((this.f135094d & 1024) != 1024) {
                    this.f135105o = new ArrayList(this.f135105o);
                    this.f135094d |= 1024;
                }
            }

            public C36136b() {
                List list = Collections.EMPTY_LIST;
                this.f135098h = list;
                this.f135099i = list;
                this.f135100j = list;
                this.f135101k = list;
                this.f135102l = list;
                this.f135103m = list;
                this.f135104n = list;
                this.f135105o = list;
                this.f135106p = list;
                this.f135107q = list;
                this.f135108r = list;
                this.f135109s = list;
                this.f135111u = Type.getDefaultInstance();
                this.f135113w = list;
                this.f135114x = list;
                this.f135115y = list;
                this.f135116z = TypeTable.getDefaultInstance();
                this.f135092A = list;
                this.f135093B = VersionRequirementTable.getDefaultInstance();
                m146760j0();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: P, reason: merged with bridge method [inline-methods] */
            public Class getDefaultInstanceForType() {
                return Class.getDefaultInstance();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                if (!m146795g0()) {
                    return false;
                }
                for (int i11 = 0; i11 < m146793e0(); i11++) {
                    if (!m146792d0(i11).isInitialized()) {
                        return false;
                    }
                }
                for (int i12 = 0; i12 < m146789a0(); i12++) {
                    if (!m146788Z(i12).isInitialized()) {
                        return false;
                    }
                }
                for (int i13 = 0; i13 < m146777O(); i13++) {
                    if (!m146776N(i13).isInitialized()) {
                        return false;
                    }
                }
                for (int i14 = 0; i14 < m146775M(); i14++) {
                    if (!m146774L(i14).isInitialized()) {
                        return false;
                    }
                }
                for (int i15 = 0; i15 < m146782T(); i15++) {
                    if (!m146781S(i15).isInitialized()) {
                        return false;
                    }
                }
                for (int i16 = 0; i16 < m146787Y(); i16++) {
                    if (!m146786X(i16).isInitialized()) {
                        return false;
                    }
                }
                for (int i17 = 0; i17 < m146791c0(); i17++) {
                    if (!m146790b0(i17).isInitialized()) {
                        return false;
                    }
                }
                for (int i18 = 0; i18 < m146780R(); i18++) {
                    if (!m146779Q(i18).isInitialized()) {
                        return false;
                    }
                }
                if (m146796h0() && !m146783U().isInitialized()) {
                    return false;
                }
                for (int i19 = 0; i19 < m146785W(); i19++) {
                    if (!m146784V(i19).isInitialized()) {
                        return false;
                    }
                }
                if ((m146797i0() && !m146794f0().isInitialized()) || !m147464o()) {
                    return false;
                }
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: k0, reason: merged with bridge method [inline-methods] */
            public C36136b mo146712g(Class r32) {
                if (r32 == Class.getDefaultInstance()) {
                    return this;
                }
                if (r32.hasFlags()) {
                    m146805q0(r32.getFlags());
                }
                if (r32.hasFqName()) {
                    m146807r0(r32.getFqName());
                }
                if (r32.hasCompanionObjectName()) {
                    m146804p0(r32.getCompanionObjectName());
                }
                if (!r32.typeParameter_.isEmpty()) {
                    if (this.f135098h.isEmpty()) {
                        this.f135098h = r32.typeParameter_;
                        this.f135094d &= -9;
                    } else {
                        m146772J();
                        this.f135098h.addAll(r32.typeParameter_);
                    }
                }
                if (!r32.supertype_.isEmpty()) {
                    if (this.f135099i.isEmpty()) {
                        this.f135099i = r32.supertype_;
                        this.f135094d &= -17;
                    } else {
                        m146770H();
                        this.f135099i.addAll(r32.supertype_);
                    }
                }
                if (!r32.supertypeId_.isEmpty()) {
                    if (this.f135100j.isEmpty()) {
                        this.f135100j = r32.supertypeId_;
                        this.f135094d &= -33;
                    } else {
                        m146769G();
                        this.f135100j.addAll(r32.supertypeId_);
                    }
                }
                if (!r32.nestedClassName_.isEmpty()) {
                    if (this.f135101k.isEmpty()) {
                        this.f135101k = r32.nestedClassName_;
                        this.f135094d &= -65;
                    } else {
                        m146766D();
                        this.f135101k.addAll(r32.nestedClassName_);
                    }
                }
                if (!r32.contextReceiverType_.isEmpty()) {
                    if (this.f135102l.isEmpty()) {
                        this.f135102l = r32.contextReceiverType_;
                        this.f135094d &= -129;
                    } else {
                        m146814x();
                        this.f135102l.addAll(r32.contextReceiverType_);
                    }
                }
                if (!r32.contextReceiverTypeId_.isEmpty()) {
                    if (this.f135103m.isEmpty()) {
                        this.f135103m = r32.contextReceiverTypeId_;
                        this.f135094d &= -257;
                    } else {
                        m146813w();
                        this.f135103m.addAll(r32.contextReceiverTypeId_);
                    }
                }
                if (!r32.constructor_.isEmpty()) {
                    if (this.f135104n.isEmpty()) {
                        this.f135104n = r32.constructor_;
                        this.f135094d &= -513;
                    } else {
                        m146812v();
                        this.f135104n.addAll(r32.constructor_);
                    }
                }
                if (!r32.function_.isEmpty()) {
                    if (this.f135105o.isEmpty()) {
                        this.f135105o = r32.function_;
                        this.f135094d &= -1025;
                    } else {
                        m146816z();
                        this.f135105o.addAll(r32.function_);
                    }
                }
                if (!r32.property_.isEmpty()) {
                    if (this.f135106p.isEmpty()) {
                        this.f135106p = r32.property_;
                        this.f135094d &= -2049;
                    } else {
                        m146767E();
                        this.f135106p.addAll(r32.property_);
                    }
                }
                if (!r32.typeAlias_.isEmpty()) {
                    if (this.f135107q.isEmpty()) {
                        this.f135107q = r32.typeAlias_;
                        this.f135094d &= -4097;
                    } else {
                        m146771I();
                        this.f135107q.addAll(r32.typeAlias_);
                    }
                }
                if (!r32.enumEntry_.isEmpty()) {
                    if (this.f135108r.isEmpty()) {
                        this.f135108r = r32.enumEntry_;
                        this.f135094d &= -8193;
                    } else {
                        m146815y();
                        this.f135108r.addAll(r32.enumEntry_);
                    }
                }
                if (!r32.sealedSubclassFqName_.isEmpty()) {
                    if (this.f135109s.isEmpty()) {
                        this.f135109s = r32.sealedSubclassFqName_;
                        this.f135094d &= -16385;
                    } else {
                        m146768F();
                        this.f135109s.addAll(r32.sealedSubclassFqName_);
                    }
                }
                if (r32.hasInlineClassUnderlyingPropertyName()) {
                    m146809s0(r32.getInlineClassUnderlyingPropertyName());
                }
                if (r32.hasInlineClassUnderlyingType()) {
                    m146801m0(r32.getInlineClassUnderlyingType());
                }
                if (r32.hasInlineClassUnderlyingTypeId()) {
                    m146811t0(r32.getInlineClassUnderlyingTypeId());
                }
                if (!r32.multiFieldValueClassUnderlyingName_.isEmpty()) {
                    if (this.f135113w.isEmpty()) {
                        this.f135113w = r32.multiFieldValueClassUnderlyingName_;
                        this.f135094d &= -262145;
                    } else {
                        m146763A();
                        this.f135113w.addAll(r32.multiFieldValueClassUnderlyingName_);
                    }
                }
                if (!r32.multiFieldValueClassUnderlyingType_.isEmpty()) {
                    if (this.f135114x.isEmpty()) {
                        this.f135114x = r32.multiFieldValueClassUnderlyingType_;
                        this.f135094d &= -524289;
                    } else {
                        m146765C();
                        this.f135114x.addAll(r32.multiFieldValueClassUnderlyingType_);
                    }
                }
                if (!r32.multiFieldValueClassUnderlyingTypeId_.isEmpty()) {
                    if (this.f135115y.isEmpty()) {
                        this.f135115y = r32.multiFieldValueClassUnderlyingTypeId_;
                        this.f135094d &= -1048577;
                    } else {
                        m146764B();
                        this.f135115y.addAll(r32.multiFieldValueClassUnderlyingTypeId_);
                    }
                }
                if (r32.hasTypeTable()) {
                    m146802n0(r32.getTypeTable());
                }
                if (!r32.versionRequirement_.isEmpty()) {
                    if (this.f135092A.isEmpty()) {
                        this.f135092A = r32.versionRequirement_;
                        this.f135094d &= -4194305;
                    } else {
                        m146773K();
                        this.f135092A.addAll(r32.versionRequirement_);
                    }
                }
                if (r32.hasVersionRequirementTable()) {
                    m146803o0(r32.getVersionRequirementTable());
                }
                m147465p(r32);
                m147460j(m147459f().m147508c(r32.unknownFields));
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public Class build() {
                Class classM146808s = m146808s();
                if (classM146808s.isInitialized()) {
                    return classM146808s;
                }
                throw AbstractC36223a.a.m147482c(classM146808s);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36214c
            /* renamed from: t, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public C36136b mo146800m() {
                return m146762u().mo146712g(m146808s());
            }

            /* renamed from: j0 */
            private void m146760j0() {
            }
        }

        private void initFields() {
            this.flags_ = 6;
            this.fqName_ = 0;
            this.companionObjectName_ = 0;
            List list = Collections.EMPTY_LIST;
            this.typeParameter_ = list;
            this.supertype_ = list;
            this.supertypeId_ = list;
            this.nestedClassName_ = list;
            this.contextReceiverType_ = list;
            this.contextReceiverTypeId_ = list;
            this.constructor_ = list;
            this.function_ = list;
            this.property_ = list;
            this.typeAlias_ = list;
            this.enumEntry_ = list;
            this.sealedSubclassFqName_ = list;
            this.inlineClassUnderlyingPropertyName_ = 0;
            this.inlineClassUnderlyingType_ = Type.getDefaultInstance();
            this.inlineClassUnderlyingTypeId_ = 0;
            this.multiFieldValueClassUnderlyingName_ = list;
            this.multiFieldValueClassUnderlyingType_ = list;
            this.multiFieldValueClassUnderlyingTypeId_ = list;
            this.typeTable_ = TypeTable.getDefaultInstance();
            this.versionRequirement_ = list;
            this.versionRequirementTable_ = VersionRequirementTable.getDefaultInstance();
        }

        public static C36136b newBuilder() {
            return C36136b.m146762u();
        }

        static {
            Class r02 = new Class(true);
            defaultInstance = r02;
            r02.initFields();
        }

        public static Class getDefaultInstance() {
            return defaultInstance;
        }

        public static C36136b newBuilder(Class r12) {
            return newBuilder().mo146712g(r12);
        }

        public static Class parseFrom(InputStream inputStream, C36228f c36228f) throws IOException {
            return PARSER.mo147484b(inputStream, c36228f);
        }

        public int getCompanionObjectName() {
            return this.companionObjectName_;
        }

        public Constructor getConstructor(int i11) {
            return this.constructor_.get(i11);
        }

        public int getConstructorCount() {
            return this.constructor_.size();
        }

        public List<Constructor> getConstructorList() {
            return this.constructor_;
        }

        public Type getContextReceiverType(int i11) {
            return this.contextReceiverType_.get(i11);
        }

        public int getContextReceiverTypeCount() {
            return this.contextReceiverType_.size();
        }

        public List<Integer> getContextReceiverTypeIdList() {
            return this.contextReceiverTypeId_;
        }

        public List<Type> getContextReceiverTypeList() {
            return this.contextReceiverType_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public Class getDefaultInstanceForType() {
            return defaultInstance;
        }

        public EnumEntry getEnumEntry(int i11) {
            return this.enumEntry_.get(i11);
        }

        public int getEnumEntryCount() {
            return this.enumEntry_.size();
        }

        public List<EnumEntry> getEnumEntryList() {
            return this.enumEntry_;
        }

        public int getFlags() {
            return this.flags_;
        }

        public int getFqName() {
            return this.fqName_;
        }

        public Function getFunction(int i11) {
            return this.function_.get(i11);
        }

        public int getFunctionCount() {
            return this.function_.size();
        }

        public List<Function> getFunctionList() {
            return this.function_;
        }

        public int getInlineClassUnderlyingPropertyName() {
            return this.inlineClassUnderlyingPropertyName_;
        }

        public Type getInlineClassUnderlyingType() {
            return this.inlineClassUnderlyingType_;
        }

        public int getInlineClassUnderlyingTypeId() {
            return this.inlineClassUnderlyingTypeId_;
        }

        public int getMultiFieldValueClassUnderlyingNameCount() {
            return this.multiFieldValueClassUnderlyingName_.size();
        }

        public List<Integer> getMultiFieldValueClassUnderlyingNameList() {
            return this.multiFieldValueClassUnderlyingName_;
        }

        public Type getMultiFieldValueClassUnderlyingType(int i11) {
            return this.multiFieldValueClassUnderlyingType_.get(i11);
        }

        public int getMultiFieldValueClassUnderlyingTypeCount() {
            return this.multiFieldValueClassUnderlyingType_.size();
        }

        public int getMultiFieldValueClassUnderlyingTypeIdCount() {
            return this.multiFieldValueClassUnderlyingTypeId_.size();
        }

        public List<Integer> getMultiFieldValueClassUnderlyingTypeIdList() {
            return this.multiFieldValueClassUnderlyingTypeId_;
        }

        public List<Type> getMultiFieldValueClassUnderlyingTypeList() {
            return this.multiFieldValueClassUnderlyingType_;
        }

        public List<Integer> getNestedClassNameList() {
            return this.nestedClassName_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<Class> getParserForType() {
            return PARSER;
        }

        public Property getProperty(int i11) {
            return this.property_.get(i11);
        }

        public int getPropertyCount() {
            return this.property_.size();
        }

        public List<Property> getPropertyList() {
            return this.property_;
        }

        public List<Integer> getSealedSubclassFqNameList() {
            return this.sealedSubclassFqName_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147403o = (this.bitField0_ & 1) == 1 ? CodedOutputStream.m147403o(1, this.flags_) : 0;
            int iM147404p = 0;
            for (int i12 = 0; i12 < this.supertypeId_.size(); i12++) {
                iM147404p += CodedOutputStream.m147404p(this.supertypeId_.get(i12).intValue());
            }
            int iM147407s = iM147403o + iM147404p;
            if (!getSupertypeIdList().isEmpty()) {
                iM147407s = iM147407s + 1 + CodedOutputStream.m147404p(iM147404p);
            }
            this.supertypeIdMemoizedSerializedSize = iM147404p;
            if ((this.bitField0_ & 2) == 2) {
                iM147407s += CodedOutputStream.m147403o(3, this.fqName_);
            }
            if ((this.bitField0_ & 4) == 4) {
                iM147407s += CodedOutputStream.m147403o(4, this.companionObjectName_);
            }
            for (int i13 = 0; i13 < this.typeParameter_.size(); i13++) {
                iM147407s += CodedOutputStream.m147407s(5, this.typeParameter_.get(i13));
            }
            for (int i14 = 0; i14 < this.supertype_.size(); i14++) {
                iM147407s += CodedOutputStream.m147407s(6, this.supertype_.get(i14));
            }
            int iM147404p2 = 0;
            for (int i15 = 0; i15 < this.nestedClassName_.size(); i15++) {
                iM147404p2 += CodedOutputStream.m147404p(this.nestedClassName_.get(i15).intValue());
            }
            int iM147407s2 = iM147407s + iM147404p2;
            if (!getNestedClassNameList().isEmpty()) {
                iM147407s2 = iM147407s2 + 1 + CodedOutputStream.m147404p(iM147404p2);
            }
            this.nestedClassNameMemoizedSerializedSize = iM147404p2;
            for (int i16 = 0; i16 < this.constructor_.size(); i16++) {
                iM147407s2 += CodedOutputStream.m147407s(8, this.constructor_.get(i16));
            }
            for (int i17 = 0; i17 < this.function_.size(); i17++) {
                iM147407s2 += CodedOutputStream.m147407s(9, this.function_.get(i17));
            }
            for (int i18 = 0; i18 < this.property_.size(); i18++) {
                iM147407s2 += CodedOutputStream.m147407s(10, this.property_.get(i18));
            }
            for (int i19 = 0; i19 < this.typeAlias_.size(); i19++) {
                iM147407s2 += CodedOutputStream.m147407s(11, this.typeAlias_.get(i19));
            }
            for (int i21 = 0; i21 < this.enumEntry_.size(); i21++) {
                iM147407s2 += CodedOutputStream.m147407s(13, this.enumEntry_.get(i21));
            }
            int iM147404p3 = 0;
            for (int i22 = 0; i22 < this.sealedSubclassFqName_.size(); i22++) {
                iM147404p3 += CodedOutputStream.m147404p(this.sealedSubclassFqName_.get(i22).intValue());
            }
            int iM147407s3 = iM147407s2 + iM147404p3;
            if (!getSealedSubclassFqNameList().isEmpty()) {
                iM147407s3 = iM147407s3 + 2 + CodedOutputStream.m147404p(iM147404p3);
            }
            this.sealedSubclassFqNameMemoizedSerializedSize = iM147404p3;
            if ((this.bitField0_ & 8) == 8) {
                iM147407s3 += CodedOutputStream.m147403o(17, this.inlineClassUnderlyingPropertyName_);
            }
            if ((this.bitField0_ & 16) == 16) {
                iM147407s3 += CodedOutputStream.m147407s(18, this.inlineClassUnderlyingType_);
            }
            if ((this.bitField0_ & 32) == 32) {
                iM147407s3 += CodedOutputStream.m147403o(19, this.inlineClassUnderlyingTypeId_);
            }
            for (int i23 = 0; i23 < this.contextReceiverType_.size(); i23++) {
                iM147407s3 += CodedOutputStream.m147407s(20, this.contextReceiverType_.get(i23));
            }
            int iM147404p4 = 0;
            for (int i24 = 0; i24 < this.contextReceiverTypeId_.size(); i24++) {
                iM147404p4 += CodedOutputStream.m147404p(this.contextReceiverTypeId_.get(i24).intValue());
            }
            int iM147404p5 = iM147407s3 + iM147404p4;
            if (!getContextReceiverTypeIdList().isEmpty()) {
                iM147404p5 = iM147404p5 + 2 + CodedOutputStream.m147404p(iM147404p4);
            }
            this.contextReceiverTypeIdMemoizedSerializedSize = iM147404p4;
            int iM147404p6 = 0;
            for (int i25 = 0; i25 < this.multiFieldValueClassUnderlyingName_.size(); i25++) {
                iM147404p6 += CodedOutputStream.m147404p(this.multiFieldValueClassUnderlyingName_.get(i25).intValue());
            }
            int iM147407s4 = iM147404p5 + iM147404p6;
            if (!getMultiFieldValueClassUnderlyingNameList().isEmpty()) {
                iM147407s4 = iM147407s4 + 2 + CodedOutputStream.m147404p(iM147404p6);
            }
            this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize = iM147404p6;
            for (int i26 = 0; i26 < this.multiFieldValueClassUnderlyingType_.size(); i26++) {
                iM147407s4 += CodedOutputStream.m147407s(23, this.multiFieldValueClassUnderlyingType_.get(i26));
            }
            int iM147404p7 = 0;
            for (int i27 = 0; i27 < this.multiFieldValueClassUnderlyingTypeId_.size(); i27++) {
                iM147404p7 += CodedOutputStream.m147404p(this.multiFieldValueClassUnderlyingTypeId_.get(i27).intValue());
            }
            int iM147407s5 = iM147407s4 + iM147404p7;
            if (!getMultiFieldValueClassUnderlyingTypeIdList().isEmpty()) {
                iM147407s5 = iM147407s5 + 2 + CodedOutputStream.m147404p(iM147404p7);
            }
            this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize = iM147404p7;
            if ((this.bitField0_ & 64) == 64) {
                iM147407s5 += CodedOutputStream.m147407s(30, this.typeTable_);
            }
            int iM147404p8 = 0;
            for (int i28 = 0; i28 < this.versionRequirement_.size(); i28++) {
                iM147404p8 += CodedOutputStream.m147404p(this.versionRequirement_.get(i28).intValue());
            }
            int size = iM147407s5 + iM147404p8 + (getVersionRequirementList().size() * 2);
            if ((this.bitField0_ & 128) == 128) {
                size += CodedOutputStream.m147407s(32, this.versionRequirementTable_);
            }
            int iExtensionsSerializedSize = size + extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = iExtensionsSerializedSize;
            return iExtensionsSerializedSize;
        }

        public Type getSupertype(int i11) {
            return this.supertype_.get(i11);
        }

        public int getSupertypeCount() {
            return this.supertype_.size();
        }

        public List<Integer> getSupertypeIdList() {
            return this.supertypeId_;
        }

        public List<Type> getSupertypeList() {
            return this.supertype_;
        }

        public TypeAlias getTypeAlias(int i11) {
            return this.typeAlias_.get(i11);
        }

        public int getTypeAliasCount() {
            return this.typeAlias_.size();
        }

        public List<TypeAlias> getTypeAliasList() {
            return this.typeAlias_;
        }

        public TypeParameter getTypeParameter(int i11) {
            return this.typeParameter_.get(i11);
        }

        public int getTypeParameterCount() {
            return this.typeParameter_.size();
        }

        public List<TypeParameter> getTypeParameterList() {
            return this.typeParameter_;
        }

        public TypeTable getTypeTable() {
            return this.typeTable_;
        }

        public List<Integer> getVersionRequirementList() {
            return this.versionRequirement_;
        }

        public VersionRequirementTable getVersionRequirementTable() {
            return this.versionRequirementTable_;
        }

        public boolean hasCompanionObjectName() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasFlags() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasFqName() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasInlineClassUnderlyingPropertyName() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasInlineClassUnderlyingType() {
            return (this.bitField0_ & 16) == 16;
        }

        public boolean hasInlineClassUnderlyingTypeId() {
            return (this.bitField0_ & 32) == 32;
        }

        public boolean hasTypeTable() {
            return (this.bitField0_ & 64) == 64;
        }

        public boolean hasVersionRequirementTable() {
            return (this.bitField0_ & 128) == 128;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            if (!hasFqName()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            for (int i11 = 0; i11 < getTypeParameterCount(); i11++) {
                if (!getTypeParameter(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            for (int i12 = 0; i12 < getSupertypeCount(); i12++) {
                if (!getSupertype(i12).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            for (int i13 = 0; i13 < getContextReceiverTypeCount(); i13++) {
                if (!getContextReceiverType(i13).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            for (int i14 = 0; i14 < getConstructorCount(); i14++) {
                if (!getConstructor(i14).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            for (int i15 = 0; i15 < getFunctionCount(); i15++) {
                if (!getFunction(i15).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            for (int i16 = 0; i16 < getPropertyCount(); i16++) {
                if (!getProperty(i16).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            for (int i17 = 0; i17 < getTypeAliasCount(); i17++) {
                if (!getTypeAlias(i17).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            for (int i18 = 0; i18 < getEnumEntryCount(); i18++) {
                if (!getEnumEntry(i18).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (hasInlineClassUnderlyingType() && !getInlineClassUnderlyingType().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            for (int i19 = 0; i19 < getMultiFieldValueClassUnderlyingTypeCount(); i19++) {
                if (!getMultiFieldValueClassUnderlyingType(i19).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (hasTypeTable() && !getTypeTable().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (extensionsAreInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36136b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36136b toBuilder() {
            return newBuilder(this);
        }

        private Class(GeneratedMessageLite.AbstractC36214c<Class, ?> abstractC36214c) {
            super(abstractC36214c);
            this.supertypeIdMemoizedSerializedSize = -1;
            this.nestedClassNameMemoizedSerializedSize = -1;
            this.contextReceiverTypeIdMemoizedSerializedSize = -1;
            this.sealedSubclassFqNameMemoizedSerializedSize = -1;
            this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize = -1;
            this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36214c.m147459f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.C36211a c36211aNewExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.m147432a0(1, this.flags_);
            }
            if (getSupertypeIdList().size() > 0) {
                codedOutputStream.m147446o0(18);
                codedOutputStream.m147446o0(this.supertypeIdMemoizedSerializedSize);
            }
            for (int i11 = 0; i11 < this.supertypeId_.size(); i11++) {
                codedOutputStream.m147433b0(this.supertypeId_.get(i11).intValue());
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.m147432a0(3, this.fqName_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.m147432a0(4, this.companionObjectName_);
            }
            for (int i12 = 0; i12 < this.typeParameter_.size(); i12++) {
                codedOutputStream.m147435d0(5, this.typeParameter_.get(i12));
            }
            for (int i13 = 0; i13 < this.supertype_.size(); i13++) {
                codedOutputStream.m147435d0(6, this.supertype_.get(i13));
            }
            if (getNestedClassNameList().size() > 0) {
                codedOutputStream.m147446o0(58);
                codedOutputStream.m147446o0(this.nestedClassNameMemoizedSerializedSize);
            }
            for (int i14 = 0; i14 < this.nestedClassName_.size(); i14++) {
                codedOutputStream.m147433b0(this.nestedClassName_.get(i14).intValue());
            }
            for (int i15 = 0; i15 < this.constructor_.size(); i15++) {
                codedOutputStream.m147435d0(8, this.constructor_.get(i15));
            }
            for (int i16 = 0; i16 < this.function_.size(); i16++) {
                codedOutputStream.m147435d0(9, this.function_.get(i16));
            }
            for (int i17 = 0; i17 < this.property_.size(); i17++) {
                codedOutputStream.m147435d0(10, this.property_.get(i17));
            }
            for (int i18 = 0; i18 < this.typeAlias_.size(); i18++) {
                codedOutputStream.m147435d0(11, this.typeAlias_.get(i18));
            }
            for (int i19 = 0; i19 < this.enumEntry_.size(); i19++) {
                codedOutputStream.m147435d0(13, this.enumEntry_.get(i19));
            }
            if (getSealedSubclassFqNameList().size() > 0) {
                codedOutputStream.m147446o0(130);
                codedOutputStream.m147446o0(this.sealedSubclassFqNameMemoizedSerializedSize);
            }
            for (int i21 = 0; i21 < this.sealedSubclassFqName_.size(); i21++) {
                codedOutputStream.m147433b0(this.sealedSubclassFqName_.get(i21).intValue());
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.m147432a0(17, this.inlineClassUnderlyingPropertyName_);
            }
            if ((this.bitField0_ & 16) == 16) {
                codedOutputStream.m147435d0(18, this.inlineClassUnderlyingType_);
            }
            if ((this.bitField0_ & 32) == 32) {
                codedOutputStream.m147432a0(19, this.inlineClassUnderlyingTypeId_);
            }
            for (int i22 = 0; i22 < this.contextReceiverType_.size(); i22++) {
                codedOutputStream.m147435d0(20, this.contextReceiverType_.get(i22));
            }
            if (getContextReceiverTypeIdList().size() > 0) {
                codedOutputStream.m147446o0(InterfaceC32369r.f125177W0);
                codedOutputStream.m147446o0(this.contextReceiverTypeIdMemoizedSerializedSize);
            }
            for (int i23 = 0; i23 < this.contextReceiverTypeId_.size(); i23++) {
                codedOutputStream.m147433b0(this.contextReceiverTypeId_.get(i23).intValue());
            }
            if (getMultiFieldValueClassUnderlyingNameList().size() > 0) {
                codedOutputStream.m147446o0(InterfaceC32369r.f125198e1);
                codedOutputStream.m147446o0(this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize);
            }
            for (int i24 = 0; i24 < this.multiFieldValueClassUnderlyingName_.size(); i24++) {
                codedOutputStream.m147433b0(this.multiFieldValueClassUnderlyingName_.get(i24).intValue());
            }
            for (int i25 = 0; i25 < this.multiFieldValueClassUnderlyingType_.size(); i25++) {
                codedOutputStream.m147435d0(23, this.multiFieldValueClassUnderlyingType_.get(i25));
            }
            if (getMultiFieldValueClassUnderlyingTypeIdList().size() > 0) {
                codedOutputStream.m147446o0(InterfaceC32369r.f125237r1);
                codedOutputStream.m147446o0(this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize);
            }
            for (int i26 = 0; i26 < this.multiFieldValueClassUnderlyingTypeId_.size(); i26++) {
                codedOutputStream.m147433b0(this.multiFieldValueClassUnderlyingTypeId_.get(i26).intValue());
            }
            if ((this.bitField0_ & 64) == 64) {
                codedOutputStream.m147435d0(30, this.typeTable_);
            }
            for (int i27 = 0; i27 < this.versionRequirement_.size(); i27++) {
                codedOutputStream.m147432a0(31, this.versionRequirement_.get(i27).intValue());
            }
            if ((this.bitField0_ & 128) == 128) {
                codedOutputStream.m147435d0(32, this.versionRequirementTable_);
            }
            c36211aNewExtensionWriter.m147458a(19000, codedOutputStream);
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private Class(boolean z11) {
            this.supertypeIdMemoizedSerializedSize = -1;
            this.nestedClassNameMemoizedSerializedSize = -1;
            this.contextReceiverTypeIdMemoizedSerializedSize = -1;
            this.sealedSubclassFqNameMemoizedSerializedSize = -1;
            this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize = -1;
            this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:9:0x004d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private Class(C36227e c36227e, C36228f c36228f) throws Throwable {
            this.supertypeIdMemoizedSerializedSize = -1;
            this.nestedClassNameMemoizedSerializedSize = -1;
            this.contextReceiverTypeIdMemoizedSerializedSize = -1;
            this.sealedSubclassFqNameMemoizedSerializedSize = -1;
            this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize = -1;
            this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            int i11 = 0;
            while (!z11) {
                try {
                    try {
                        int iM147539K = c36227e.m147539K();
                        switch (iM147539K) {
                            case 0:
                                z11 = true;
                            case 8:
                                this.bitField0_ |= 1;
                                this.flags_ = c36227e.m147563s();
                            case 16:
                                if ((i11 & 32) != 32) {
                                    this.supertypeId_ = new ArrayList();
                                    i11 |= 32;
                                }
                                this.supertypeId_.add(Integer.valueOf(c36227e.m147563s()));
                            case 18:
                                int iM147554j = c36227e.m147554j(c36227e.m147530A());
                                if ((i11 & 32) != 32 && c36227e.m147551e() > 0) {
                                    this.supertypeId_ = new ArrayList();
                                    i11 |= 32;
                                }
                                while (c36227e.m147551e() > 0) {
                                    this.supertypeId_.add(Integer.valueOf(c36227e.m147563s()));
                                }
                                c36227e.m147553i(iM147554j);
                                break;
                            case 24:
                                this.bitField0_ |= 2;
                                this.fqName_ = c36227e.m147563s();
                            case 32:
                                this.bitField0_ |= 4;
                                this.companionObjectName_ = c36227e.m147563s();
                            case 42:
                                if ((i11 & 8) != 8) {
                                    this.typeParameter_ = new ArrayList();
                                    i11 |= 8;
                                }
                                this.typeParameter_.add(c36227e.m147565u(TypeParameter.PARSER, c36228f));
                            case 50:
                                if ((i11 & 16) != 16) {
                                    this.supertype_ = new ArrayList();
                                    i11 |= 16;
                                }
                                this.supertype_.add(c36227e.m147565u(Type.PARSER, c36228f));
                            case 56:
                                if ((i11 & 64) != 64) {
                                    this.nestedClassName_ = new ArrayList();
                                    i11 |= 64;
                                }
                                this.nestedClassName_.add(Integer.valueOf(c36227e.m147563s()));
                            case 58:
                                int iM147554j2 = c36227e.m147554j(c36227e.m147530A());
                                if ((i11 & 64) != 64 && c36227e.m147551e() > 0) {
                                    this.nestedClassName_ = new ArrayList();
                                    i11 |= 64;
                                }
                                while (c36227e.m147551e() > 0) {
                                    this.nestedClassName_.add(Integer.valueOf(c36227e.m147563s()));
                                }
                                c36227e.m147553i(iM147554j2);
                                break;
                            case 66:
                                if ((i11 & 512) != 512) {
                                    this.constructor_ = new ArrayList();
                                    i11 |= 512;
                                }
                                this.constructor_.add(c36227e.m147565u(Constructor.PARSER, c36228f));
                            case 74:
                                if ((i11 & 1024) != 1024) {
                                    this.function_ = new ArrayList();
                                    i11 |= 1024;
                                }
                                this.function_.add(c36227e.m147565u(Function.PARSER, c36228f));
                            case 82:
                                if ((i11 & 2048) != 2048) {
                                    this.property_ = new ArrayList();
                                    i11 |= 2048;
                                }
                                this.property_.add(c36227e.m147565u(Property.PARSER, c36228f));
                            case 90:
                                if ((i11 & 4096) != 4096) {
                                    this.typeAlias_ = new ArrayList();
                                    i11 |= 4096;
                                }
                                this.typeAlias_.add(c36227e.m147565u(TypeAlias.PARSER, c36228f));
                            case 106:
                                if ((i11 & 8192) != 8192) {
                                    this.enumEntry_ = new ArrayList();
                                    i11 |= 8192;
                                }
                                this.enumEntry_.add(c36227e.m147565u(EnumEntry.PARSER, c36228f));
                            case 128:
                                if ((i11 & 16384) != 16384) {
                                    this.sealedSubclassFqName_ = new ArrayList();
                                    i11 |= 16384;
                                }
                                this.sealedSubclassFqName_.add(Integer.valueOf(c36227e.m147563s()));
                            case 130:
                                int iM147554j3 = c36227e.m147554j(c36227e.m147530A());
                                if ((i11 & 16384) != 16384 && c36227e.m147551e() > 0) {
                                    this.sealedSubclassFqName_ = new ArrayList();
                                    i11 |= 16384;
                                }
                                while (c36227e.m147551e() > 0) {
                                    this.sealedSubclassFqName_.add(Integer.valueOf(c36227e.m147563s()));
                                }
                                c36227e.m147553i(iM147554j3);
                                break;
                            case InterfaceC32369r.f125245u0 /* 136 */:
                                this.bitField0_ |= 8;
                                this.inlineClassUnderlyingPropertyName_ = c36227e.m147563s();
                            case 146:
                                Type.C36171b builder = (this.bitField0_ & 16) == 16 ? this.inlineClassUnderlyingType_.toBuilder() : null;
                                Type type = (Type) c36227e.m147565u(Type.PARSER, c36228f);
                                this.inlineClassUnderlyingType_ = type;
                                if (builder != null) {
                                    builder.mo146712g(type);
                                    this.inlineClassUnderlyingType_ = builder.m147100s();
                                }
                                this.bitField0_ |= 16;
                            case 152:
                                this.bitField0_ |= 32;
                                this.inlineClassUnderlyingTypeId_ = c36227e.m147563s();
                            case 162:
                                if ((i11 & 128) != 128) {
                                    this.contextReceiverType_ = new ArrayList();
                                    i11 |= 128;
                                }
                                this.contextReceiverType_.add(c36227e.m147565u(Type.PARSER, c36228f));
                            case DateTimeConstants.HOURS_PER_WEEK /* 168 */:
                                if ((i11 & 256) != 256) {
                                    this.contextReceiverTypeId_ = new ArrayList();
                                    i11 |= 256;
                                }
                                this.contextReceiverTypeId_.add(Integer.valueOf(c36227e.m147563s()));
                            case InterfaceC32369r.f125177W0 /* 170 */:
                                int iM147554j4 = c36227e.m147554j(c36227e.m147530A());
                                if ((i11 & 256) != 256 && c36227e.m147551e() > 0) {
                                    this.contextReceiverTypeId_ = new ArrayList();
                                    i11 |= 256;
                                }
                                while (c36227e.m147551e() > 0) {
                                    this.contextReceiverTypeId_.add(Integer.valueOf(c36227e.m147563s()));
                                }
                                c36227e.m147553i(iM147554j4);
                                break;
                            case InterfaceC32369r.f125192c1 /* 176 */:
                                if ((i11 & 262144) != 262144) {
                                    this.multiFieldValueClassUnderlyingName_ = new ArrayList();
                                    i11 |= 262144;
                                }
                                this.multiFieldValueClassUnderlyingName_.add(Integer.valueOf(c36227e.m147563s()));
                            case InterfaceC32369r.f125198e1 /* 178 */:
                                int iM147554j5 = c36227e.m147554j(c36227e.m147530A());
                                if ((i11 & 262144) != 262144 && c36227e.m147551e() > 0) {
                                    this.multiFieldValueClassUnderlyingName_ = new ArrayList();
                                    i11 |= 262144;
                                }
                                while (c36227e.m147551e() > 0) {
                                    this.multiFieldValueClassUnderlyingName_.add(Integer.valueOf(c36227e.m147563s()));
                                }
                                c36227e.m147553i(iM147554j5);
                                break;
                            case 186:
                                if ((i11 & 524288) != 524288) {
                                    this.multiFieldValueClassUnderlyingType_ = new ArrayList();
                                    i11 |= 524288;
                                }
                                this.multiFieldValueClassUnderlyingType_.add(c36227e.m147565u(Type.PARSER, c36228f));
                            case 192:
                                if ((i11 & 1048576) != 1048576) {
                                    this.multiFieldValueClassUnderlyingTypeId_ = new ArrayList();
                                    i11 |= 1048576;
                                }
                                this.multiFieldValueClassUnderlyingTypeId_.add(Integer.valueOf(c36227e.m147563s()));
                            case InterfaceC32369r.f125237r1 /* 194 */:
                                int iM147554j6 = c36227e.m147554j(c36227e.m147530A());
                                if ((i11 & 1048576) != 1048576 && c36227e.m147551e() > 0) {
                                    this.multiFieldValueClassUnderlyingTypeId_ = new ArrayList();
                                    i11 |= 1048576;
                                }
                                while (c36227e.m147551e() > 0) {
                                    this.multiFieldValueClassUnderlyingTypeId_.add(Integer.valueOf(c36227e.m147563s()));
                                }
                                c36227e.m147553i(iM147554j6);
                                break;
                            case OneKeyOperationActivity.f53343q /* 242 */:
                                TypeTable.C36178b builder2 = (this.bitField0_ & 64) == 64 ? this.typeTable_.toBuilder() : null;
                                TypeTable typeTable = (TypeTable) c36227e.m147565u(TypeTable.PARSER, c36228f);
                                this.typeTable_ = typeTable;
                                if (builder2 != null) {
                                    builder2.mo146712g(typeTable);
                                    this.typeTable_ = builder2.m147160m();
                                }
                                this.bitField0_ |= 64;
                            case C32365n.f125066m /* 248 */:
                                if ((i11 & 4194304) != 4194304) {
                                    this.versionRequirement_ = new ArrayList();
                                    i11 |= 4194304;
                                }
                                this.versionRequirement_.add(Integer.valueOf(c36227e.m147563s()));
                            case 250:
                                int iM147554j7 = c36227e.m147554j(c36227e.m147530A());
                                if ((i11 & 4194304) != 4194304 && c36227e.m147551e() > 0) {
                                    this.versionRequirement_ = new ArrayList();
                                    i11 |= 4194304;
                                }
                                while (c36227e.m147551e() > 0) {
                                    this.versionRequirement_.add(Integer.valueOf(c36227e.m147563s()));
                                }
                                c36227e.m147553i(iM147554j7);
                                break;
                            case 258:
                                try {
                                    VersionRequirementTable.C36186b builder3 = (this.bitField0_ & 128) == 128 ? this.versionRequirementTable_.toBuilder() : null;
                                    VersionRequirementTable versionRequirementTable = (VersionRequirementTable) c36227e.m147565u(VersionRequirementTable.PARSER, c36228f);
                                    this.versionRequirementTable_ = versionRequirementTable;
                                    if (builder3 != null) {
                                        builder3.mo146712g(versionRequirementTable);
                                        this.versionRequirementTable_ = builder3.m147213m();
                                    }
                                    this.bitField0_ |= 128;
                                } catch (InvalidProtocolBufferException e11) {
                                    e = e11;
                                    throw e.setUnfinishedMessage(this);
                                } catch (IOException e12) {
                                    e = e12;
                                    throw new InvalidProtocolBufferException(e.getMessage()).setUnfinishedMessage(this);
                                } catch (Throwable th2) {
                                    th = th2;
                                    if ((i11 & 32) == 32) {
                                        this.supertypeId_ = Collections.unmodifiableList(this.supertypeId_);
                                    }
                                    if ((i11 & 8) == 8) {
                                        this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                                    }
                                    if ((i11 & 16) == 16) {
                                        this.supertype_ = Collections.unmodifiableList(this.supertype_);
                                    }
                                    if ((i11 & 64) == 64) {
                                        this.nestedClassName_ = Collections.unmodifiableList(this.nestedClassName_);
                                    }
                                    if ((i11 & 512) == 512) {
                                        this.constructor_ = Collections.unmodifiableList(this.constructor_);
                                    }
                                    if ((i11 & 1024) == 1024) {
                                        this.function_ = Collections.unmodifiableList(this.function_);
                                    }
                                    if ((i11 & 2048) == 2048) {
                                        this.property_ = Collections.unmodifiableList(this.property_);
                                    }
                                    if ((i11 & 4096) == 4096) {
                                        this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
                                    }
                                    if ((i11 & 8192) == 8192) {
                                        this.enumEntry_ = Collections.unmodifiableList(this.enumEntry_);
                                    }
                                    if ((i11 & 16384) == 16384) {
                                        this.sealedSubclassFqName_ = Collections.unmodifiableList(this.sealedSubclassFqName_);
                                    }
                                    if ((i11 & 128) == 128) {
                                        this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
                                    }
                                    if ((i11 & 256) == 256) {
                                        this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
                                    }
                                    if ((i11 & 262144) == 262144) {
                                        this.multiFieldValueClassUnderlyingName_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingName_);
                                    }
                                    if ((i11 & 524288) == 524288) {
                                        this.multiFieldValueClassUnderlyingType_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingType_);
                                    }
                                    if ((i11 & 1048576) == 1048576) {
                                        this.multiFieldValueClassUnderlyingTypeId_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingTypeId_);
                                    }
                                    if ((i11 & 4194304) == 4194304) {
                                        this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                                    }
                                    try {
                                        codedOutputStreamM147388J.m147415I();
                                    } catch (IOException unused) {
                                    } catch (Throwable th3) {
                                        this.unknownFields = bVarM147505s.m147524i();
                                        throw th3;
                                    }
                                    this.unknownFields = bVarM147505s.m147524i();
                                    makeExtensionsImmutable();
                                    throw th;
                                }
                            default:
                                if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                }
                                break;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (InvalidProtocolBufferException e13) {
                    e = e13;
                } catch (IOException e14) {
                    e = e14;
                }
            }
            if ((i11 & 32) == 32) {
                this.supertypeId_ = Collections.unmodifiableList(this.supertypeId_);
            }
            if ((i11 & 8) == 8) {
                this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
            }
            if ((i11 & 16) == 16) {
                this.supertype_ = Collections.unmodifiableList(this.supertype_);
            }
            if ((i11 & 64) == 64) {
                this.nestedClassName_ = Collections.unmodifiableList(this.nestedClassName_);
            }
            if ((i11 & 512) == 512) {
                this.constructor_ = Collections.unmodifiableList(this.constructor_);
            }
            if ((i11 & 1024) == 1024) {
                this.function_ = Collections.unmodifiableList(this.function_);
            }
            if ((i11 & 2048) == 2048) {
                this.property_ = Collections.unmodifiableList(this.property_);
            }
            if ((i11 & 4096) == 4096) {
                this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
            }
            if ((i11 & 8192) == 8192) {
                this.enumEntry_ = Collections.unmodifiableList(this.enumEntry_);
            }
            if ((i11 & 16384) == 16384) {
                this.sealedSubclassFqName_ = Collections.unmodifiableList(this.sealedSubclassFqName_);
            }
            if ((i11 & 128) == 128) {
                this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
            }
            if ((i11 & 256) == 256) {
                this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
            }
            if ((i11 & 262144) == 262144) {
                this.multiFieldValueClassUnderlyingName_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingName_);
            }
            if ((i11 & 524288) == 524288) {
                this.multiFieldValueClassUnderlyingType_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingType_);
            }
            if ((i11 & 1048576) == 1048576) {
                this.multiFieldValueClassUnderlyingTypeId_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingTypeId_);
            }
            if ((i11 & 4194304) == 4194304) {
                this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
            }
            try {
                codedOutputStreamM147388J.m147415I();
            } catch (IOException unused2) {
            } catch (Throwable th5) {
                this.unknownFields = bVarM147505s.m147524i();
                throw th5;
            }
            this.unknownFields = bVarM147505s.m147524i();
            makeExtensionsImmutable();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Constructor extends GeneratedMessageLite.ExtendableMessage<Constructor> implements InterfaceC33847e {
        public static InterfaceC36238p<Constructor> PARSER = new C36137a();
        private static final Constructor defaultInstance;
        private int bitField0_;
        private int flags_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private final AbstractC36226d unknownFields;
        private List<ValueParameter> valueParameter_;
        private List<Integer> versionRequirement_;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor$a */
        public static class C36137a extends AbstractC36224b<Constructor> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Constructor mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new Constructor(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor$b */
        public static final class C36138b extends GeneratedMessageLite.AbstractC36214c<Constructor, C36138b> implements InterfaceC33847e {

            /* renamed from: d */
            public int f135117d;

            /* renamed from: e */
            public int f135118e = 6;

            /* renamed from: f */
            public List<ValueParameter> f135119f;

            /* renamed from: g */
            public List<Integer> f135120g;

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: C, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36138b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                Constructor constructor = null;
                try {
                    try {
                        Constructor constructorMo146696d = Constructor.PARSER.mo146696d(c36227e, c36228f);
                        if (constructorMo146696d != null) {
                            mo146712g(constructorMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        Constructor constructor2 = (Constructor) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            constructor = constructor2;
                            if (constructor != null) {
                                mo146712g(constructor);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (constructor != null) {
                    }
                    throw th;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                for (int i11 = 0; i11 < m146831z(); i11++) {
                    if (!m146830y(i11).isInitialized()) {
                        return false;
                    }
                }
                return m147464o();
            }

            /* renamed from: u */
            public static C36138b m146820u() {
                return new C36138b();
            }

            /* renamed from: w */
            private void m146821w() {
                if ((this.f135117d & 4) != 4) {
                    this.f135120g = new ArrayList(this.f135120g);
                    this.f135117d |= 4;
                }
            }

            /* renamed from: D */
            public C36138b m146824D(int i11) {
                this.f135117d |= 1;
                this.f135118e = i11;
                return this;
            }

            /* renamed from: s */
            public Constructor m146826s() {
                Constructor constructor = new Constructor(this);
                int i11 = (this.f135117d & 1) != 1 ? 0 : 1;
                constructor.flags_ = this.f135118e;
                if ((this.f135117d & 2) == 2) {
                    this.f135119f = Collections.unmodifiableList(this.f135119f);
                    this.f135117d &= -3;
                }
                constructor.valueParameter_ = this.f135119f;
                if ((this.f135117d & 4) == 4) {
                    this.f135120g = Collections.unmodifiableList(this.f135120g);
                    this.f135117d &= -5;
                }
                constructor.versionRequirement_ = this.f135120g;
                constructor.bitField0_ = i11;
                return constructor;
            }

            /* renamed from: v */
            public final void m146828v() {
                if ((this.f135117d & 2) != 2) {
                    this.f135119f = new ArrayList(this.f135119f);
                    this.f135117d |= 2;
                }
            }

            /* renamed from: y */
            public ValueParameter m146830y(int i11) {
                return this.f135119f.get(i11);
            }

            /* renamed from: z */
            public int m146831z() {
                return this.f135119f.size();
            }

            public C36138b() {
                List list = Collections.EMPTY_LIST;
                this.f135119f = list;
                this.f135120g = list;
                m146818A();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public C36138b mo146712g(Constructor constructor) {
                if (constructor == Constructor.getDefaultInstance()) {
                    return this;
                }
                if (constructor.hasFlags()) {
                    m146824D(constructor.getFlags());
                }
                if (!constructor.valueParameter_.isEmpty()) {
                    if (this.f135119f.isEmpty()) {
                        this.f135119f = constructor.valueParameter_;
                        this.f135117d &= -3;
                    } else {
                        m146828v();
                        this.f135119f.addAll(constructor.valueParameter_);
                    }
                }
                if (!constructor.versionRequirement_.isEmpty()) {
                    if (this.f135120g.isEmpty()) {
                        this.f135120g = constructor.versionRequirement_;
                        this.f135117d &= -5;
                    } else {
                        m146821w();
                        this.f135120g.addAll(constructor.versionRequirement_);
                    }
                }
                m147465p(constructor);
                m147460j(m147459f().m147508c(constructor.unknownFields));
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public Constructor build() {
                Constructor constructorM146826s = m146826s();
                if (constructorM146826s.isInitialized()) {
                    return constructorM146826s;
                }
                throw AbstractC36223a.a.m147482c(constructorM146826s);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36214c
            /* renamed from: t, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public C36138b mo146800m() {
                return m146820u().mo146712g(m146826s());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: x, reason: merged with bridge method [inline-methods] */
            public Constructor getDefaultInstanceForType() {
                return Constructor.getDefaultInstance();
            }

            /* renamed from: A */
            private void m146818A() {
            }
        }

        private void initFields() {
            this.flags_ = 6;
            List list = Collections.EMPTY_LIST;
            this.valueParameter_ = list;
            this.versionRequirement_ = list;
        }

        public static C36138b newBuilder() {
            return C36138b.m146820u();
        }

        static {
            Constructor constructor = new Constructor(true);
            defaultInstance = constructor;
            constructor.initFields();
        }

        public static Constructor getDefaultInstance() {
            return defaultInstance;
        }

        public static C36138b newBuilder(Constructor constructor) {
            return newBuilder().mo146712g(constructor);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public Constructor getDefaultInstanceForType() {
            return defaultInstance;
        }

        public int getFlags() {
            return this.flags_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<Constructor> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147403o = (this.bitField0_ & 1) == 1 ? CodedOutputStream.m147403o(1, this.flags_) : 0;
            for (int i12 = 0; i12 < this.valueParameter_.size(); i12++) {
                iM147403o += CodedOutputStream.m147407s(2, this.valueParameter_.get(i12));
            }
            int iM147404p = 0;
            for (int i13 = 0; i13 < this.versionRequirement_.size(); i13++) {
                iM147404p += CodedOutputStream.m147404p(this.versionRequirement_.get(i13).intValue());
            }
            int size = iM147403o + iM147404p + (getVersionRequirementList().size() * 2) + extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = size;
            return size;
        }

        public ValueParameter getValueParameter(int i11) {
            return this.valueParameter_.get(i11);
        }

        public int getValueParameterCount() {
            return this.valueParameter_.size();
        }

        public List<ValueParameter> getValueParameterList() {
            return this.valueParameter_;
        }

        public List<Integer> getVersionRequirementList() {
            return this.versionRequirement_;
        }

        public boolean hasFlags() {
            return (this.bitField0_ & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            for (int i11 = 0; i11 < getValueParameterCount(); i11++) {
                if (!getValueParameter(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (extensionsAreInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36138b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36138b toBuilder() {
            return newBuilder(this);
        }

        private Constructor(GeneratedMessageLite.AbstractC36214c<Constructor, ?> abstractC36214c) {
            super(abstractC36214c);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36214c.m147459f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.C36211a c36211aNewExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.m147432a0(1, this.flags_);
            }
            for (int i11 = 0; i11 < this.valueParameter_.size(); i11++) {
                codedOutputStream.m147435d0(2, this.valueParameter_.get(i11));
            }
            for (int i12 = 0; i12 < this.versionRequirement_.size(); i12++) {
                codedOutputStream.m147432a0(31, this.versionRequirement_.get(i12).intValue());
            }
            c36211aNewExtensionWriter.m147458a(19000, codedOutputStream);
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private Constructor(boolean z11) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Constructor(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            int i11 = 0;
            while (!z11) {
                try {
                    try {
                        try {
                            int iM147539K = c36227e.m147539K();
                            if (iM147539K != 0) {
                                if (iM147539K == 8) {
                                    this.bitField0_ |= 1;
                                    this.flags_ = c36227e.m147563s();
                                } else if (iM147539K == 18) {
                                    if ((i11 & 2) != 2) {
                                        this.valueParameter_ = new ArrayList();
                                        i11 |= 2;
                                    }
                                    this.valueParameter_.add(c36227e.m147565u(ValueParameter.PARSER, c36228f));
                                } else if (iM147539K == 248) {
                                    if ((i11 & 4) != 4) {
                                        this.versionRequirement_ = new ArrayList();
                                        i11 |= 4;
                                    }
                                    this.versionRequirement_.add(Integer.valueOf(c36227e.m147563s()));
                                } else if (iM147539K != 250) {
                                    if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                    }
                                } else {
                                    int iM147554j = c36227e.m147554j(c36227e.m147530A());
                                    if ((i11 & 4) != 4 && c36227e.m147551e() > 0) {
                                        this.versionRequirement_ = new ArrayList();
                                        i11 |= 4;
                                    }
                                    while (c36227e.m147551e() > 0) {
                                        this.versionRequirement_.add(Integer.valueOf(c36227e.m147563s()));
                                    }
                                    c36227e.m147553i(iM147554j);
                                }
                            }
                            z11 = true;
                        } catch (InvalidProtocolBufferException e11) {
                            throw e11.setUnfinishedMessage(this);
                        }
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    if ((i11 & 2) == 2) {
                        this.valueParameter_ = Collections.unmodifiableList(this.valueParameter_);
                    }
                    if ((i11 & 4) == 4) {
                        this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                    }
                    try {
                        codedOutputStreamM147388J.m147415I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.unknownFields = bVarM147505s.m147524i();
                        throw th3;
                    }
                    this.unknownFields = bVarM147505s.m147524i();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            if ((i11 & 2) == 2) {
                this.valueParameter_ = Collections.unmodifiableList(this.valueParameter_);
            }
            if ((i11 & 4) == 4) {
                this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
            }
            try {
                codedOutputStreamM147388J.m147415I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.unknownFields = bVarM147505s.m147524i();
                throw th4;
            }
            this.unknownFields = bVarM147505s.m147524i();
            makeExtensionsImmutable();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Contract extends GeneratedMessageLite implements InterfaceC33848f {
        public static InterfaceC36238p<Contract> PARSER = new C36139a();
        private static final Contract defaultInstance;
        private List<Effect> effect_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private final AbstractC36226d unknownFields;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Contract$a */
        public static class C36139a extends AbstractC36224b<Contract> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Contract mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new Contract(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Contract$b */
        public static final class C36140b extends GeneratedMessageLite.AbstractC36213b<Contract, C36140b> implements InterfaceC33848f {

            /* renamed from: b */
            public int f135121b;

            /* renamed from: c */
            public List<Effect> f135122c = Collections.EMPTY_LIST;

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                for (int i11 = 0; i11 < m146842s(); i11++) {
                    if (!m146841r(i11).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: v, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36140b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                Contract contract = null;
                try {
                    try {
                        Contract contractMo146696d = Contract.PARSER.mo146696d(c36227e, c36228f);
                        if (contractMo146696d != null) {
                            mo146712g(contractMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        Contract contract2 = (Contract) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            contract = contract2;
                            if (contract != null) {
                                mo146712g(contract);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (contract != null) {
                    }
                    throw th;
                }
            }

            /* renamed from: o */
            public static C36140b m146834o() {
                return new C36140b();
            }

            /* renamed from: m */
            public Contract m146837m() {
                Contract contract = new Contract(this);
                if ((this.f135121b & 1) == 1) {
                    this.f135122c = Collections.unmodifiableList(this.f135122c);
                    this.f135121b &= -2;
                }
                contract.effect_ = this.f135122c;
                return contract;
            }

            /* renamed from: p */
            public final void m146839p() {
                if ((this.f135121b & 1) != 1) {
                    this.f135122c = new ArrayList(this.f135122c);
                    this.f135121b |= 1;
                }
            }

            /* renamed from: r */
            public Effect m146841r(int i11) {
                return this.f135122c.get(i11);
            }

            /* renamed from: s */
            public int m146842s() {
                return this.f135122c.size();
            }

            public C36140b() {
                m146835t();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: l, reason: merged with bridge method [inline-methods] */
            public Contract build() {
                Contract contractM146837m = m146837m();
                if (contractM146837m.isInitialized()) {
                    return contractM146837m;
                }
                throw AbstractC36223a.a.m147482c(contractM146837m);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: n, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public C36140b mo146800m() {
                return m146834o().mo146712g(m146837m());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: q, reason: merged with bridge method [inline-methods] */
            public Contract getDefaultInstanceForType() {
                return Contract.getDefaultInstance();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: u, reason: merged with bridge method [inline-methods] */
            public C36140b mo146712g(Contract contract) {
                if (contract == Contract.getDefaultInstance()) {
                    return this;
                }
                if (!contract.effect_.isEmpty()) {
                    if (this.f135122c.isEmpty()) {
                        this.f135122c = contract.effect_;
                        this.f135121b &= -2;
                    } else {
                        m146839p();
                        this.f135122c.addAll(contract.effect_);
                    }
                }
                m147460j(m147459f().m147508c(contract.unknownFields));
                return this;
            }

            /* renamed from: t */
            private void m146835t() {
            }
        }

        public static C36140b newBuilder() {
            return C36140b.m146834o();
        }

        static {
            Contract contract = new Contract(true);
            defaultInstance = contract;
            contract.initFields();
        }

        public static Contract getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.effect_ = Collections.EMPTY_LIST;
        }

        public static C36140b newBuilder(Contract contract) {
            return newBuilder().mo146712g(contract);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public Contract getDefaultInstanceForType() {
            return defaultInstance;
        }

        public Effect getEffect(int i11) {
            return this.effect_.get(i11);
        }

        public int getEffectCount() {
            return this.effect_.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<Contract> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147407s = 0;
            for (int i12 = 0; i12 < this.effect_.size(); i12++) {
                iM147407s += CodedOutputStream.m147407s(1, this.effect_.get(i12));
            }
            int size = iM147407s + this.unknownFields.size();
            this.memoizedSerializedSize = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            for (int i11 = 0; i11 < getEffectCount(); i11++) {
                if (!getEffect(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36140b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36140b toBuilder() {
            return newBuilder(this);
        }

        private Contract(GeneratedMessageLite.AbstractC36213b abstractC36213b) {
            super(abstractC36213b);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36213b.m147459f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            for (int i11 = 0; i11 < this.effect_.size(); i11++) {
                codedOutputStream.m147435d0(1, this.effect_.get(i11));
            }
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private Contract(boolean z11) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Contract(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            boolean z12 = false;
            while (!z11) {
                try {
                    try {
                        try {
                            int iM147539K = c36227e.m147539K();
                            if (iM147539K != 0) {
                                if (iM147539K != 10) {
                                    if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                    }
                                } else {
                                    if (!z12) {
                                        this.effect_ = new ArrayList();
                                        z12 = true;
                                    }
                                    this.effect_.add(c36227e.m147565u(Effect.PARSER, c36228f));
                                }
                            }
                            z11 = true;
                        } catch (InvalidProtocolBufferException e11) {
                            throw e11.setUnfinishedMessage(this);
                        }
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    if (z12) {
                        this.effect_ = Collections.unmodifiableList(this.effect_);
                    }
                    try {
                        codedOutputStreamM147388J.m147415I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.unknownFields = bVarM147505s.m147524i();
                        throw th3;
                    }
                    this.unknownFields = bVarM147505s.m147524i();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            if (z12) {
                this.effect_ = Collections.unmodifiableList(this.effect_);
            }
            try {
                codedOutputStreamM147388J.m147415I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.unknownFields = bVarM147505s.m147524i();
                throw th4;
            }
            this.unknownFields = bVarM147505s.m147524i();
            makeExtensionsImmutable();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Effect extends GeneratedMessageLite implements InterfaceC33849g {
        public static InterfaceC36238p<Effect> PARSER = new C36143a();
        private static final Effect defaultInstance;
        private int bitField0_;
        private Expression conclusionOfConditionalEffect_;
        private List<Expression> effectConstructorArgument_;
        private EffectType effectType_;
        private InvocationKind kind_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private final AbstractC36226d unknownFields;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum EffectType implements C36230h.a {
            RETURNS_CONSTANT(0, 0),
            CALLS(1, 1),
            RETURNS_NOT_NULL(2, 2);

            private static C36230h.b<EffectType> internalValueMap = new C36141a();
            private final int value;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Effect$EffectType$a */
            public static class C36141a implements C36230h.b<EffectType> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.b
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public EffectType mo146694a(int i11) {
                    return EffectType.valueOf(i11);
                }
            }

            public static EffectType valueOf(int i11) {
                if (i11 == 0) {
                    return RETURNS_CONSTANT;
                }
                if (i11 == 1) {
                    return CALLS;
                }
                if (i11 != 2) {
                    return null;
                }
                return RETURNS_NOT_NULL;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.a
            public final int getNumber() {
                return this.value;
            }

            EffectType(int i11, int i12) {
                this.value = i12;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum InvocationKind implements C36230h.a {
            AT_MOST_ONCE(0, 0),
            EXACTLY_ONCE(1, 1),
            AT_LEAST_ONCE(2, 2);

            private static C36230h.b<InvocationKind> internalValueMap = new C36142a();
            private final int value;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Effect$InvocationKind$a */
            public static class C36142a implements C36230h.b<InvocationKind> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.b
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public InvocationKind mo146694a(int i11) {
                    return InvocationKind.valueOf(i11);
                }
            }

            public static InvocationKind valueOf(int i11) {
                if (i11 == 0) {
                    return AT_MOST_ONCE;
                }
                if (i11 == 1) {
                    return EXACTLY_ONCE;
                }
                if (i11 != 2) {
                    return null;
                }
                return AT_LEAST_ONCE;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.a
            public final int getNumber() {
                return this.value;
            }

            InvocationKind(int i11, int i12) {
                this.value = i12;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Effect$a */
        public static class C36143a extends AbstractC36224b<Effect> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Effect mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new Effect(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Effect$b */
        public static final class C36144b extends GeneratedMessageLite.AbstractC36213b<Effect, C36144b> implements InterfaceC33849g {

            /* renamed from: b */
            public int f135123b;

            /* renamed from: c */
            public EffectType f135124c = EffectType.RETURNS_CONSTANT;

            /* renamed from: d */
            public List<Expression> f135125d = Collections.EMPTY_LIST;

            /* renamed from: e */
            public Expression f135126e = Expression.getDefaultInstance();

            /* renamed from: f */
            public InvocationKind f135127f = InvocationKind.AT_MOST_ONCE;

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                for (int i11 = 0; i11 < m146859t(); i11++) {
                    if (!m146858s(i11).isInitialized()) {
                        return false;
                    }
                }
                return !m146860u() || m146856q().isInitialized();
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: y, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36144b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                Effect effect = null;
                try {
                    try {
                        Effect effectMo146696d = Effect.PARSER.mo146696d(c36227e, c36228f);
                        if (effectMo146696d != null) {
                            mo146712g(effectMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        Effect effect2 = (Effect) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            effect = effect2;
                            if (effect != null) {
                                mo146712g(effect);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (effect != null) {
                    }
                    throw th;
                }
            }

            /* renamed from: o */
            public static C36144b m146849o() {
                return new C36144b();
            }

            /* renamed from: m */
            public Effect m146853m() {
                Effect effect = new Effect(this);
                int i11 = this.f135123b;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                effect.effectType_ = this.f135124c;
                if ((this.f135123b & 2) == 2) {
                    this.f135125d = Collections.unmodifiableList(this.f135125d);
                    this.f135123b &= -3;
                }
                effect.effectConstructorArgument_ = this.f135125d;
                if ((i11 & 4) == 4) {
                    i12 |= 2;
                }
                effect.conclusionOfConditionalEffect_ = this.f135126e;
                if ((i11 & 8) == 8) {
                    i12 |= 4;
                }
                effect.kind_ = this.f135127f;
                effect.bitField0_ = i12;
                return effect;
            }

            /* renamed from: p */
            public final void m146855p() {
                if ((this.f135123b & 2) != 2) {
                    this.f135125d = new ArrayList(this.f135125d);
                    this.f135123b |= 2;
                }
            }

            /* renamed from: q */
            public Expression m146856q() {
                return this.f135126e;
            }

            /* renamed from: s */
            public Expression m146858s(int i11) {
                return this.f135125d.get(i11);
            }

            /* renamed from: t */
            public int m146859t() {
                return this.f135125d.size();
            }

            /* renamed from: u */
            public boolean m146860u() {
                return (this.f135123b & 4) == 4;
            }

            /* renamed from: w */
            public C36144b m146861w(Expression expression) {
                if ((this.f135123b & 4) != 4 || this.f135126e == Expression.getDefaultInstance()) {
                    this.f135126e = expression;
                } else {
                    this.f135126e = Expression.newBuilder(this.f135126e).mo146712g(expression).m146888m();
                }
                this.f135123b |= 4;
                return this;
            }

            public C36144b() {
                m146850v();
            }

            /* renamed from: A */
            public C36144b m146851A(InvocationKind invocationKind) {
                invocationKind.getClass();
                this.f135123b |= 8;
                this.f135127f = invocationKind;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: l, reason: merged with bridge method [inline-methods] */
            public Effect build() {
                Effect effectM146853m = m146853m();
                if (effectM146853m.isInitialized()) {
                    return effectM146853m;
                }
                throw AbstractC36223a.a.m147482c(effectM146853m);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: n, reason: merged with bridge method [inline-methods] */
            public C36144b mo146800m() {
                return m146849o().mo146712g(m146853m());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public Effect getDefaultInstanceForType() {
                return Effect.getDefaultInstance();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: x, reason: merged with bridge method [inline-methods] */
            public C36144b mo146712g(Effect effect) {
                if (effect == Effect.getDefaultInstance()) {
                    return this;
                }
                if (effect.hasEffectType()) {
                    m146864z(effect.getEffectType());
                }
                if (!effect.effectConstructorArgument_.isEmpty()) {
                    if (this.f135125d.isEmpty()) {
                        this.f135125d = effect.effectConstructorArgument_;
                        this.f135123b &= -3;
                    } else {
                        m146855p();
                        this.f135125d.addAll(effect.effectConstructorArgument_);
                    }
                }
                if (effect.hasConclusionOfConditionalEffect()) {
                    m146861w(effect.getConclusionOfConditionalEffect());
                }
                if (effect.hasKind()) {
                    m146851A(effect.getKind());
                }
                m147460j(m147459f().m147508c(effect.unknownFields));
                return this;
            }

            /* renamed from: z */
            public C36144b m146864z(EffectType effectType) {
                effectType.getClass();
                this.f135123b |= 1;
                this.f135124c = effectType;
                return this;
            }

            /* renamed from: v */
            private void m146850v() {
            }
        }

        public static C36144b newBuilder() {
            return C36144b.m146849o();
        }

        static {
            Effect effect = new Effect(true);
            defaultInstance = effect;
            effect.initFields();
        }

        public static Effect getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.effectType_ = EffectType.RETURNS_CONSTANT;
            this.effectConstructorArgument_ = Collections.EMPTY_LIST;
            this.conclusionOfConditionalEffect_ = Expression.getDefaultInstance();
            this.kind_ = InvocationKind.AT_MOST_ONCE;
        }

        public static C36144b newBuilder(Effect effect) {
            return newBuilder().mo146712g(effect);
        }

        public Expression getConclusionOfConditionalEffect() {
            return this.conclusionOfConditionalEffect_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public Effect getDefaultInstanceForType() {
            return defaultInstance;
        }

        public Expression getEffectConstructorArgument(int i11) {
            return this.effectConstructorArgument_.get(i11);
        }

        public int getEffectConstructorArgumentCount() {
            return this.effectConstructorArgument_.size();
        }

        public EffectType getEffectType() {
            return this.effectType_;
        }

        public InvocationKind getKind() {
            return this.kind_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<Effect> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147396h = (this.bitField0_ & 1) == 1 ? CodedOutputStream.m147396h(1, this.effectType_.getNumber()) : 0;
            for (int i12 = 0; i12 < this.effectConstructorArgument_.size(); i12++) {
                iM147396h += CodedOutputStream.m147407s(2, this.effectConstructorArgument_.get(i12));
            }
            if ((this.bitField0_ & 2) == 2) {
                iM147396h += CodedOutputStream.m147407s(3, this.conclusionOfConditionalEffect_);
            }
            if ((this.bitField0_ & 4) == 4) {
                iM147396h += CodedOutputStream.m147396h(4, this.kind_.getNumber());
            }
            int size = iM147396h + this.unknownFields.size();
            this.memoizedSerializedSize = size;
            return size;
        }

        public boolean hasConclusionOfConditionalEffect() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasEffectType() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasKind() {
            return (this.bitField0_ & 4) == 4;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            for (int i11 = 0; i11 < getEffectConstructorArgumentCount(); i11++) {
                if (!getEffectConstructorArgument(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (!hasConclusionOfConditionalEffect() || getConclusionOfConditionalEffect().isInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36144b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36144b toBuilder() {
            return newBuilder(this);
        }

        private Effect(GeneratedMessageLite.AbstractC36213b abstractC36213b) {
            super(abstractC36213b);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36213b.m147459f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.m147424S(1, this.effectType_.getNumber());
            }
            for (int i11 = 0; i11 < this.effectConstructorArgument_.size(); i11++) {
                codedOutputStream.m147435d0(2, this.effectConstructorArgument_.get(i11));
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.m147435d0(3, this.conclusionOfConditionalEffect_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.m147424S(4, this.kind_.getNumber());
            }
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private Effect(boolean z11) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Effect(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            char c11 = 0;
            while (!z11) {
                try {
                    try {
                        int iM147539K = c36227e.m147539K();
                        if (iM147539K != 0) {
                            if (iM147539K == 8) {
                                int iM147558n = c36227e.m147558n();
                                EffectType effectTypeValueOf = EffectType.valueOf(iM147558n);
                                if (effectTypeValueOf == null) {
                                    codedOutputStreamM147388J.m147446o0(iM147539K);
                                    codedOutputStreamM147388J.m147446o0(iM147558n);
                                } else {
                                    this.bitField0_ |= 1;
                                    this.effectType_ = effectTypeValueOf;
                                }
                            } else if (iM147539K == 18) {
                                if ((c11 & 2) != 2) {
                                    this.effectConstructorArgument_ = new ArrayList();
                                    c11 = 2;
                                }
                                this.effectConstructorArgument_.add(c36227e.m147565u(Expression.PARSER, c36228f));
                            } else if (iM147539K == 26) {
                                Expression.C36149b builder = (this.bitField0_ & 2) == 2 ? this.conclusionOfConditionalEffect_.toBuilder() : null;
                                Expression expression = (Expression) c36227e.m147565u(Expression.PARSER, c36228f);
                                this.conclusionOfConditionalEffect_ = expression;
                                if (builder != null) {
                                    builder.mo146712g(expression);
                                    this.conclusionOfConditionalEffect_ = builder.m146888m();
                                }
                                this.bitField0_ |= 2;
                            } else if (iM147539K != 32) {
                                if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                }
                            } else {
                                int iM147558n2 = c36227e.m147558n();
                                InvocationKind invocationKindValueOf = InvocationKind.valueOf(iM147558n2);
                                if (invocationKindValueOf == null) {
                                    codedOutputStreamM147388J.m147446o0(iM147539K);
                                    codedOutputStreamM147388J.m147446o0(iM147558n2);
                                } else {
                                    this.bitField0_ |= 4;
                                    this.kind_ = invocationKindValueOf;
                                }
                            }
                        }
                        z11 = true;
                    } catch (Throwable th2) {
                        if ((c11 & 2) == 2) {
                            this.effectConstructorArgument_ = Collections.unmodifiableList(this.effectConstructorArgument_);
                        }
                        try {
                            codedOutputStreamM147388J.m147415I();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.unknownFields = bVarM147505s.m147524i();
                            throw th3;
                        }
                        this.unknownFields = bVarM147505s.m147524i();
                        makeExtensionsImmutable();
                        throw th2;
                    }
                } catch (InvalidProtocolBufferException e11) {
                    throw e11.setUnfinishedMessage(this);
                } catch (IOException e12) {
                    throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                }
            }
            if ((c11 & 2) == 2) {
                this.effectConstructorArgument_ = Collections.unmodifiableList(this.effectConstructorArgument_);
            }
            try {
                codedOutputStreamM147388J.m147415I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.unknownFields = bVarM147505s.m147524i();
                throw th4;
            }
            this.unknownFields = bVarM147505s.m147524i();
            makeExtensionsImmutable();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class EnumEntry extends GeneratedMessageLite.ExtendableMessage<EnumEntry> implements InterfaceC33850h {
        public static InterfaceC36238p<EnumEntry> PARSER = new C36145a();
        private static final EnumEntry defaultInstance;
        private int bitField0_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private int name_;
        private final AbstractC36226d unknownFields;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry$a */
        public static class C36145a extends AbstractC36224b<EnumEntry> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public EnumEntry mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new EnumEntry(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry$b */
        public static final class C36146b extends GeneratedMessageLite.AbstractC36214c<EnumEntry, C36146b> implements InterfaceC33850h {

            /* renamed from: d */
            public int f135128d;

            /* renamed from: e */
            public int f135129e;

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: y, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36146b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                EnumEntry enumEntry = null;
                try {
                    try {
                        EnumEntry enumEntryMo146696d = EnumEntry.PARSER.mo146696d(c36227e, c36228f);
                        if (enumEntryMo146696d != null) {
                            mo146712g(enumEntryMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        EnumEntry enumEntry2 = (EnumEntry) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            enumEntry = enumEntry2;
                            if (enumEntry != null) {
                                mo146712g(enumEntry);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (enumEntry != null) {
                    }
                    throw th;
                }
            }

            /* renamed from: u */
            public static C36146b m146867u() {
                return new C36146b();
            }

            /* renamed from: s */
            public EnumEntry m146870s() {
                EnumEntry enumEntry = new EnumEntry(this);
                int i11 = (this.f135128d & 1) != 1 ? 0 : 1;
                enumEntry.name_ = this.f135129e;
                enumEntry.bitField0_ = i11;
                return enumEntry;
            }

            /* renamed from: z */
            public C36146b m146875z(int i11) {
                this.f135128d |= 1;
                this.f135129e = i11;
                return this;
            }

            public C36146b() {
                m146868w();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                if (!m147464o()) {
                    return false;
                }
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public EnumEntry build() {
                EnumEntry enumEntryM146870s = m146870s();
                if (enumEntryM146870s.isInitialized()) {
                    return enumEntryM146870s;
                }
                throw AbstractC36223a.a.m147482c(enumEntryM146870s);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36214c
            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            public C36146b mo146800m() {
                return m146867u().mo146712g(m146870s());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: v, reason: merged with bridge method [inline-methods] */
            public EnumEntry getDefaultInstanceForType() {
                return EnumEntry.getDefaultInstance();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: x, reason: merged with bridge method [inline-methods] */
            public C36146b mo146712g(EnumEntry enumEntry) {
                if (enumEntry == EnumEntry.getDefaultInstance()) {
                    return this;
                }
                if (enumEntry.hasName()) {
                    m146875z(enumEntry.getName());
                }
                m147465p(enumEntry);
                m147460j(m147459f().m147508c(enumEntry.unknownFields));
                return this;
            }

            /* renamed from: w */
            private void m146868w() {
            }
        }

        private void initFields() {
            this.name_ = 0;
        }

        public static C36146b newBuilder() {
            return C36146b.m146867u();
        }

        static {
            EnumEntry enumEntry = new EnumEntry(true);
            defaultInstance = enumEntry;
            enumEntry.initFields();
        }

        public static EnumEntry getDefaultInstance() {
            return defaultInstance;
        }

        public static C36146b newBuilder(EnumEntry enumEntry) {
            return newBuilder().mo146712g(enumEntry);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public EnumEntry getDefaultInstanceForType() {
            return defaultInstance;
        }

        public int getName() {
            return this.name_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<EnumEntry> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147403o = ((this.bitField0_ & 1) == 1 ? CodedOutputStream.m147403o(1, this.name_) : 0) + extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = iM147403o;
            return iM147403o;
        }

        public boolean hasName() {
            return (this.bitField0_ & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            if (extensionsAreInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36146b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36146b toBuilder() {
            return newBuilder(this);
        }

        private EnumEntry(GeneratedMessageLite.AbstractC36214c<EnumEntry, ?> abstractC36214c) {
            super(abstractC36214c);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36214c.m147459f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.C36211a c36211aNewExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.m147432a0(1, this.name_);
            }
            c36211aNewExtensionWriter.m147458a(200, codedOutputStream);
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private EnumEntry(boolean z11) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        private EnumEntry(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            while (!z11) {
                try {
                    try {
                        try {
                            int iM147539K = c36227e.m147539K();
                            if (iM147539K != 0) {
                                if (iM147539K != 8) {
                                    if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                    }
                                } else {
                                    this.bitField0_ |= 1;
                                    this.name_ = c36227e.m147563s();
                                }
                            }
                            z11 = true;
                        } catch (InvalidProtocolBufferException e11) {
                            throw e11.setUnfinishedMessage(this);
                        }
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    try {
                        codedOutputStreamM147388J.m147415I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.unknownFields = bVarM147505s.m147524i();
                        throw th3;
                    }
                    this.unknownFields = bVarM147505s.m147524i();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            try {
                codedOutputStreamM147388J.m147415I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.unknownFields = bVarM147505s.m147524i();
                throw th4;
            }
            this.unknownFields = bVarM147505s.m147524i();
            makeExtensionsImmutable();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Expression extends GeneratedMessageLite implements InterfaceC33851i {
        public static InterfaceC36238p<Expression> PARSER = new C36148a();
        private static final Expression defaultInstance;
        private List<Expression> andArgument_;
        private int bitField0_;
        private ConstantValue constantValue_;
        private int flags_;
        private int isInstanceTypeId_;
        private Type isInstanceType_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private List<Expression> orArgument_;
        private final AbstractC36226d unknownFields;
        private int valueParameterReference_;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum ConstantValue implements C36230h.a {
            TRUE(0, 0),
            FALSE(1, 1),
            NULL(2, 2);

            private static C36230h.b<ConstantValue> internalValueMap = new C36147a();
            private final int value;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Expression$ConstantValue$a */
            public static class C36147a implements C36230h.b<ConstantValue> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.b
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public ConstantValue mo146694a(int i11) {
                    return ConstantValue.valueOf(i11);
                }
            }

            public static ConstantValue valueOf(int i11) {
                if (i11 == 0) {
                    return TRUE;
                }
                if (i11 == 1) {
                    return FALSE;
                }
                if (i11 != 2) {
                    return null;
                }
                return NULL;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.a
            public final int getNumber() {
                return this.value;
            }

            ConstantValue(int i11, int i12) {
                this.value = i12;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Expression$a */
        public static class C36148a extends AbstractC36224b<Expression> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Expression mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new Expression(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Expression$b */
        public static final class C36149b extends GeneratedMessageLite.AbstractC36213b<Expression, C36149b> implements InterfaceC33851i {

            /* renamed from: b */
            public int f135130b;

            /* renamed from: c */
            public int f135131c;

            /* renamed from: d */
            public int f135132d;

            /* renamed from: e */
            public ConstantValue f135133e = ConstantValue.TRUE;

            /* renamed from: f */
            public Type f135134f = Type.getDefaultInstance();

            /* renamed from: g */
            public int f135135g;

            /* renamed from: h */
            public List<Expression> f135136h;

            /* renamed from: i */
            public List<Expression> f135137i;

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: A, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36149b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                Expression expression = null;
                try {
                    try {
                        Expression expressionMo146696d = Expression.PARSER.mo146696d(c36227e, c36228f);
                        if (expressionMo146696d != null) {
                            mo146712g(expressionMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        Expression expression2 = (Expression) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            expression = expression2;
                            if (expression != null) {
                                mo146712g(expression);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (expression != null) {
                    }
                    throw th;
                }
            }

            /* renamed from: o */
            public static C36149b m146879o() {
                return new C36149b();
            }

            /* renamed from: B */
            public C36149b m146882B(Type type) {
                if ((this.f135130b & 8) != 8 || this.f135134f == Type.getDefaultInstance()) {
                    this.f135134f = type;
                } else {
                    this.f135134f = Type.newBuilder(this.f135134f).mo146712g(type).m147100s();
                }
                this.f135130b |= 8;
                return this;
            }

            /* renamed from: D */
            public C36149b m146884D(int i11) {
                this.f135130b |= 1;
                this.f135131c = i11;
                return this;
            }

            /* renamed from: E */
            public C36149b m146885E(int i11) {
                this.f135130b |= 16;
                this.f135135g = i11;
                return this;
            }

            /* renamed from: F */
            public C36149b m146886F(int i11) {
                this.f135130b |= 2;
                this.f135132d = i11;
                return this;
            }

            /* renamed from: m */
            public Expression m146888m() {
                Expression expression = new Expression(this);
                int i11 = this.f135130b;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                expression.flags_ = this.f135131c;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                expression.valueParameterReference_ = this.f135132d;
                if ((i11 & 4) == 4) {
                    i12 |= 4;
                }
                expression.constantValue_ = this.f135133e;
                if ((i11 & 8) == 8) {
                    i12 |= 8;
                }
                expression.isInstanceType_ = this.f135134f;
                if ((i11 & 16) == 16) {
                    i12 |= 16;
                }
                expression.isInstanceTypeId_ = this.f135135g;
                if ((this.f135130b & 32) == 32) {
                    this.f135136h = Collections.unmodifiableList(this.f135136h);
                    this.f135130b &= -33;
                }
                expression.andArgument_ = this.f135136h;
                if ((this.f135130b & 64) == 64) {
                    this.f135137i = Collections.unmodifiableList(this.f135137i);
                    this.f135130b &= -65;
                }
                expression.orArgument_ = this.f135137i;
                expression.bitField0_ = i12;
                return expression;
            }

            /* renamed from: p */
            public final void m146890p() {
                if ((this.f135130b & 32) != 32) {
                    this.f135136h = new ArrayList(this.f135136h);
                    this.f135130b |= 32;
                }
            }

            /* renamed from: q */
            public final void m146891q() {
                if ((this.f135130b & 64) != 64) {
                    this.f135137i = new ArrayList(this.f135137i);
                    this.f135130b |= 64;
                }
            }

            /* renamed from: r */
            public Expression m146892r(int i11) {
                return this.f135136h.get(i11);
            }

            /* renamed from: s */
            public int m146893s() {
                return this.f135136h.size();
            }

            /* renamed from: u */
            public Type m146895u() {
                return this.f135134f;
            }

            /* renamed from: v */
            public Expression m146896v(int i11) {
                return this.f135137i.get(i11);
            }

            /* renamed from: w */
            public int m146897w() {
                return this.f135137i.size();
            }

            /* renamed from: x */
            public boolean m146898x() {
                return (this.f135130b & 8) == 8;
            }

            public C36149b() {
                List<Expression> list = Collections.EMPTY_LIST;
                this.f135136h = list;
                this.f135137i = list;
                m146880y();
            }

            /* renamed from: C */
            public C36149b m146883C(ConstantValue constantValue) {
                constantValue.getClass();
                this.f135130b |= 4;
                this.f135133e = constantValue;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                if (m146898x() && !m146895u().isInitialized()) {
                    return false;
                }
                for (int i11 = 0; i11 < m146893s(); i11++) {
                    if (!m146892r(i11).isInitialized()) {
                        return false;
                    }
                }
                for (int i12 = 0; i12 < m146897w(); i12++) {
                    if (!m146896v(i12).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: l, reason: merged with bridge method [inline-methods] */
            public Expression build() {
                Expression expressionM146888m = m146888m();
                if (expressionM146888m.isInitialized()) {
                    return expressionM146888m;
                }
                throw AbstractC36223a.a.m147482c(expressionM146888m);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: n, reason: merged with bridge method [inline-methods] */
            public C36149b mo146800m() {
                return m146879o().mo146712g(m146888m());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            public Expression getDefaultInstanceForType() {
                return Expression.getDefaultInstance();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: z, reason: merged with bridge method [inline-methods] */
            public C36149b mo146712g(Expression expression) {
                if (expression == Expression.getDefaultInstance()) {
                    return this;
                }
                if (expression.hasFlags()) {
                    m146884D(expression.getFlags());
                }
                if (expression.hasValueParameterReference()) {
                    m146886F(expression.getValueParameterReference());
                }
                if (expression.hasConstantValue()) {
                    m146883C(expression.getConstantValue());
                }
                if (expression.hasIsInstanceType()) {
                    m146882B(expression.getIsInstanceType());
                }
                if (expression.hasIsInstanceTypeId()) {
                    m146885E(expression.getIsInstanceTypeId());
                }
                if (!expression.andArgument_.isEmpty()) {
                    if (this.f135136h.isEmpty()) {
                        this.f135136h = expression.andArgument_;
                        this.f135130b &= -33;
                    } else {
                        m146890p();
                        this.f135136h.addAll(expression.andArgument_);
                    }
                }
                if (!expression.orArgument_.isEmpty()) {
                    if (this.f135137i.isEmpty()) {
                        this.f135137i = expression.orArgument_;
                        this.f135130b &= -65;
                    } else {
                        m146891q();
                        this.f135137i.addAll(expression.orArgument_);
                    }
                }
                m147460j(m147459f().m147508c(expression.unknownFields));
                return this;
            }

            /* renamed from: y */
            private void m146880y() {
            }
        }

        private void initFields() {
            this.flags_ = 0;
            this.valueParameterReference_ = 0;
            this.constantValue_ = ConstantValue.TRUE;
            this.isInstanceType_ = Type.getDefaultInstance();
            this.isInstanceTypeId_ = 0;
            List<Expression> list = Collections.EMPTY_LIST;
            this.andArgument_ = list;
            this.orArgument_ = list;
        }

        public static C36149b newBuilder() {
            return C36149b.m146879o();
        }

        static {
            Expression expression = new Expression(true);
            defaultInstance = expression;
            expression.initFields();
        }

        public static Expression getDefaultInstance() {
            return defaultInstance;
        }

        public static C36149b newBuilder(Expression expression) {
            return newBuilder().mo146712g(expression);
        }

        public Expression getAndArgument(int i11) {
            return this.andArgument_.get(i11);
        }

        public int getAndArgumentCount() {
            return this.andArgument_.size();
        }

        public ConstantValue getConstantValue() {
            return this.constantValue_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public Expression getDefaultInstanceForType() {
            return defaultInstance;
        }

        public int getFlags() {
            return this.flags_;
        }

        public Type getIsInstanceType() {
            return this.isInstanceType_;
        }

        public int getIsInstanceTypeId() {
            return this.isInstanceTypeId_;
        }

        public Expression getOrArgument(int i11) {
            return this.orArgument_.get(i11);
        }

        public int getOrArgumentCount() {
            return this.orArgument_.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<Expression> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147403o = (this.bitField0_ & 1) == 1 ? CodedOutputStream.m147403o(1, this.flags_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                iM147403o += CodedOutputStream.m147403o(2, this.valueParameterReference_);
            }
            if ((this.bitField0_ & 4) == 4) {
                iM147403o += CodedOutputStream.m147396h(3, this.constantValue_.getNumber());
            }
            if ((this.bitField0_ & 8) == 8) {
                iM147403o += CodedOutputStream.m147407s(4, this.isInstanceType_);
            }
            if ((this.bitField0_ & 16) == 16) {
                iM147403o += CodedOutputStream.m147403o(5, this.isInstanceTypeId_);
            }
            for (int i12 = 0; i12 < this.andArgument_.size(); i12++) {
                iM147403o += CodedOutputStream.m147407s(6, this.andArgument_.get(i12));
            }
            for (int i13 = 0; i13 < this.orArgument_.size(); i13++) {
                iM147403o += CodedOutputStream.m147407s(7, this.orArgument_.get(i13));
            }
            int size = iM147403o + this.unknownFields.size();
            this.memoizedSerializedSize = size;
            return size;
        }

        public int getValueParameterReference() {
            return this.valueParameterReference_;
        }

        public boolean hasConstantValue() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasFlags() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasIsInstanceType() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasIsInstanceTypeId() {
            return (this.bitField0_ & 16) == 16;
        }

        public boolean hasValueParameterReference() {
            return (this.bitField0_ & 2) == 2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            if (hasIsInstanceType() && !getIsInstanceType().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            for (int i11 = 0; i11 < getAndArgumentCount(); i11++) {
                if (!getAndArgument(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            for (int i12 = 0; i12 < getOrArgumentCount(); i12++) {
                if (!getOrArgument(i12).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36149b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36149b toBuilder() {
            return newBuilder(this);
        }

        private Expression(GeneratedMessageLite.AbstractC36213b abstractC36213b) {
            super(abstractC36213b);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36213b.m147459f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.m147432a0(1, this.flags_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.m147432a0(2, this.valueParameterReference_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.m147424S(3, this.constantValue_.getNumber());
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.m147435d0(4, this.isInstanceType_);
            }
            if ((this.bitField0_ & 16) == 16) {
                codedOutputStream.m147432a0(5, this.isInstanceTypeId_);
            }
            for (int i11 = 0; i11 < this.andArgument_.size(); i11++) {
                codedOutputStream.m147435d0(6, this.andArgument_.get(i11));
            }
            for (int i12 = 0; i12 < this.orArgument_.size(); i12++) {
                codedOutputStream.m147435d0(7, this.orArgument_.get(i12));
            }
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private Expression(boolean z11) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Expression(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            int i11 = 0;
            while (!z11) {
                try {
                    try {
                        int iM147539K = c36227e.m147539K();
                        if (iM147539K != 0) {
                            if (iM147539K == 8) {
                                this.bitField0_ |= 1;
                                this.flags_ = c36227e.m147563s();
                            } else if (iM147539K == 16) {
                                this.bitField0_ |= 2;
                                this.valueParameterReference_ = c36227e.m147563s();
                            } else if (iM147539K == 24) {
                                int iM147558n = c36227e.m147558n();
                                ConstantValue constantValueValueOf = ConstantValue.valueOf(iM147558n);
                                if (constantValueValueOf == null) {
                                    codedOutputStreamM147388J.m147446o0(iM147539K);
                                    codedOutputStreamM147388J.m147446o0(iM147558n);
                                } else {
                                    this.bitField0_ |= 4;
                                    this.constantValue_ = constantValueValueOf;
                                }
                            } else if (iM147539K == 34) {
                                Type.C36171b builder = (this.bitField0_ & 8) == 8 ? this.isInstanceType_.toBuilder() : null;
                                Type type = (Type) c36227e.m147565u(Type.PARSER, c36228f);
                                this.isInstanceType_ = type;
                                if (builder != null) {
                                    builder.mo146712g(type);
                                    this.isInstanceType_ = builder.m147100s();
                                }
                                this.bitField0_ |= 8;
                            } else if (iM147539K == 40) {
                                this.bitField0_ |= 16;
                                this.isInstanceTypeId_ = c36227e.m147563s();
                            } else if (iM147539K == 50) {
                                if ((i11 & 32) != 32) {
                                    this.andArgument_ = new ArrayList();
                                    i11 |= 32;
                                }
                                this.andArgument_.add(c36227e.m147565u(PARSER, c36228f));
                            } else if (iM147539K != 58) {
                                if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                }
                            } else {
                                if ((i11 & 64) != 64) {
                                    this.orArgument_ = new ArrayList();
                                    i11 |= 64;
                                }
                                this.orArgument_.add(c36227e.m147565u(PARSER, c36228f));
                            }
                        }
                        z11 = true;
                    } catch (Throwable th2) {
                        if ((i11 & 32) == 32) {
                            this.andArgument_ = Collections.unmodifiableList(this.andArgument_);
                        }
                        if ((i11 & 64) == 64) {
                            this.orArgument_ = Collections.unmodifiableList(this.orArgument_);
                        }
                        try {
                            codedOutputStreamM147388J.m147415I();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.unknownFields = bVarM147505s.m147524i();
                            throw th3;
                        }
                        this.unknownFields = bVarM147505s.m147524i();
                        makeExtensionsImmutable();
                        throw th2;
                    }
                } catch (InvalidProtocolBufferException e11) {
                    throw e11.setUnfinishedMessage(this);
                } catch (IOException e12) {
                    throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                }
            }
            if ((i11 & 32) == 32) {
                this.andArgument_ = Collections.unmodifiableList(this.andArgument_);
            }
            if ((i11 & 64) == 64) {
                this.orArgument_ = Collections.unmodifiableList(this.orArgument_);
            }
            try {
                codedOutputStreamM147388J.m147415I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.unknownFields = bVarM147505s.m147524i();
                throw th4;
            }
            this.unknownFields = bVarM147505s.m147524i();
            makeExtensionsImmutable();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Function extends GeneratedMessageLite.ExtendableMessage<Function> implements InterfaceC33852j {
        public static InterfaceC36238p<Function> PARSER = new C36150a();
        private static final Function defaultInstance;
        private int bitField0_;
        private int contextReceiverTypeIdMemoizedSerializedSize;
        private List<Integer> contextReceiverTypeId_;
        private List<Type> contextReceiverType_;
        private Contract contract_;
        private int flags_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private int name_;
        private int oldFlags_;
        private int receiverTypeId_;
        private Type receiverType_;
        private int returnTypeId_;
        private Type returnType_;
        private List<TypeParameter> typeParameter_;
        private TypeTable typeTable_;
        private final AbstractC36226d unknownFields;
        private List<ValueParameter> valueParameter_;
        private List<Integer> versionRequirement_;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function$a */
        public static class C36150a extends AbstractC36224b<Function> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Function mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new Function(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function$b */
        public static final class C36151b extends GeneratedMessageLite.AbstractC36214c<Function, C36151b> implements InterfaceC33852j {

            /* renamed from: d */
            public int f135138d;

            /* renamed from: g */
            public int f135141g;

            /* renamed from: i */
            public int f135143i;

            /* renamed from: j */
            public List<TypeParameter> f135144j;

            /* renamed from: k */
            public Type f135145k;

            /* renamed from: l */
            public int f135146l;

            /* renamed from: m */
            public List<Type> f135147m;

            /* renamed from: n */
            public List<Integer> f135148n;

            /* renamed from: o */
            public List<ValueParameter> f135149o;

            /* renamed from: p */
            public TypeTable f135150p;

            /* renamed from: q */
            public List<Integer> f135151q;

            /* renamed from: r */
            public Contract f135152r;

            /* renamed from: e */
            public int f135139e = 6;

            /* renamed from: f */
            public int f135140f = 6;

            /* renamed from: h */
            public Type f135142h = Type.getDefaultInstance();

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: T, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36151b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                Function function = null;
                try {
                    try {
                        Function functionMo146696d = Function.PARSER.mo146696d(c36227e, c36228f);
                        if (functionMo146696d != null) {
                            mo146712g(functionMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        Function function2 = (Function) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            function = function2;
                            if (function != null) {
                                mo146712g(function);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (function != null) {
                    }
                    throw th;
                }
            }

            /* renamed from: u */
            public static C36151b m146903u() {
                return new C36151b();
            }

            /* renamed from: v */
            private void m146904v() {
                if ((this.f135138d & 512) != 512) {
                    this.f135148n = new ArrayList(this.f135148n);
                    this.f135138d |= 512;
                }
            }

            /* renamed from: w */
            private void m146905w() {
                if ((this.f135138d & 256) != 256) {
                    this.f135147m = new ArrayList(this.f135147m);
                    this.f135138d |= 256;
                }
            }

            /* renamed from: x */
            private void m146906x() {
                if ((this.f135138d & 32) != 32) {
                    this.f135144j = new ArrayList(this.f135144j);
                    this.f135138d |= 32;
                }
            }

            /* renamed from: y */
            private void m146907y() {
                if ((this.f135138d & 1024) != 1024) {
                    this.f135149o = new ArrayList(this.f135149o);
                    this.f135138d |= 1024;
                }
            }

            /* renamed from: z */
            private void m146908z() {
                if ((this.f135138d & 4096) != 4096) {
                    this.f135151q = new ArrayList(this.f135151q);
                    this.f135138d |= 4096;
                }
            }

            /* renamed from: A */
            public Type m146909A(int i11) {
                return this.f135147m.get(i11);
            }

            /* renamed from: B */
            public int m146910B() {
                return this.f135147m.size();
            }

            /* renamed from: C */
            public Contract m146911C() {
                return this.f135152r;
            }

            /* renamed from: E */
            public Type m146913E() {
                return this.f135145k;
            }

            /* renamed from: F */
            public Type m146914F() {
                return this.f135142h;
            }

            /* renamed from: G */
            public TypeParameter m146915G(int i11) {
                return this.f135144j.get(i11);
            }

            /* renamed from: H */
            public int m146916H() {
                return this.f135144j.size();
            }

            /* renamed from: I */
            public TypeTable m146917I() {
                return this.f135150p;
            }

            /* renamed from: J */
            public ValueParameter m146918J(int i11) {
                return this.f135149o.get(i11);
            }

            /* renamed from: K */
            public int m146919K() {
                return this.f135149o.size();
            }

            /* renamed from: L */
            public boolean m146920L() {
                return (this.f135138d & 8192) == 8192;
            }

            /* renamed from: M */
            public boolean m146921M() {
                return (this.f135138d & 4) == 4;
            }

            /* renamed from: N */
            public boolean m146922N() {
                return (this.f135138d & 64) == 64;
            }

            /* renamed from: O */
            public boolean m146923O() {
                return (this.f135138d & 8) == 8;
            }

            /* renamed from: P */
            public boolean m146924P() {
                return (this.f135138d & 2048) == 2048;
            }

            /* renamed from: R */
            public C36151b m146925R(Contract contract) {
                if ((this.f135138d & 8192) != 8192 || this.f135152r == Contract.getDefaultInstance()) {
                    this.f135152r = contract;
                } else {
                    this.f135152r = Contract.newBuilder(this.f135152r).mo146712g(contract).m146837m();
                }
                this.f135138d |= 8192;
                return this;
            }

            /* renamed from: U */
            public C36151b m146928U(Type type) {
                if ((this.f135138d & 64) != 64 || this.f135145k == Type.getDefaultInstance()) {
                    this.f135145k = type;
                } else {
                    this.f135145k = Type.newBuilder(this.f135145k).mo146712g(type).m147100s();
                }
                this.f135138d |= 64;
                return this;
            }

            /* renamed from: V */
            public C36151b m146929V(Type type) {
                if ((this.f135138d & 8) != 8 || this.f135142h == Type.getDefaultInstance()) {
                    this.f135142h = type;
                } else {
                    this.f135142h = Type.newBuilder(this.f135142h).mo146712g(type).m147100s();
                }
                this.f135138d |= 8;
                return this;
            }

            /* renamed from: W */
            public C36151b m146930W(TypeTable typeTable) {
                if ((this.f135138d & 2048) != 2048 || this.f135150p == TypeTable.getDefaultInstance()) {
                    this.f135150p = typeTable;
                } else {
                    this.f135150p = TypeTable.newBuilder(this.f135150p).mo146712g(typeTable).m147160m();
                }
                this.f135138d |= 2048;
                return this;
            }

            /* renamed from: X */
            public C36151b m146931X(int i11) {
                this.f135138d |= 1;
                this.f135139e = i11;
                return this;
            }

            /* renamed from: Y */
            public C36151b m146932Y(int i11) {
                this.f135138d |= 4;
                this.f135141g = i11;
                return this;
            }

            /* renamed from: Z */
            public C36151b m146933Z(int i11) {
                this.f135138d |= 2;
                this.f135140f = i11;
                return this;
            }

            /* renamed from: a0 */
            public C36151b m146934a0(int i11) {
                this.f135138d |= 128;
                this.f135146l = i11;
                return this;
            }

            /* renamed from: b0 */
            public C36151b m146935b0(int i11) {
                this.f135138d |= 16;
                this.f135143i = i11;
                return this;
            }

            /* renamed from: s */
            public Function m146937s() {
                Function function = new Function(this);
                int i11 = this.f135138d;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                function.flags_ = this.f135139e;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                function.oldFlags_ = this.f135140f;
                if ((i11 & 4) == 4) {
                    i12 |= 4;
                }
                function.name_ = this.f135141g;
                if ((i11 & 8) == 8) {
                    i12 |= 8;
                }
                function.returnType_ = this.f135142h;
                if ((i11 & 16) == 16) {
                    i12 |= 16;
                }
                function.returnTypeId_ = this.f135143i;
                if ((this.f135138d & 32) == 32) {
                    this.f135144j = Collections.unmodifiableList(this.f135144j);
                    this.f135138d &= -33;
                }
                function.typeParameter_ = this.f135144j;
                if ((i11 & 64) == 64) {
                    i12 |= 32;
                }
                function.receiverType_ = this.f135145k;
                if ((i11 & 128) == 128) {
                    i12 |= 64;
                }
                function.receiverTypeId_ = this.f135146l;
                if ((this.f135138d & 256) == 256) {
                    this.f135147m = Collections.unmodifiableList(this.f135147m);
                    this.f135138d &= -257;
                }
                function.contextReceiverType_ = this.f135147m;
                if ((this.f135138d & 512) == 512) {
                    this.f135148n = Collections.unmodifiableList(this.f135148n);
                    this.f135138d &= -513;
                }
                function.contextReceiverTypeId_ = this.f135148n;
                if ((this.f135138d & 1024) == 1024) {
                    this.f135149o = Collections.unmodifiableList(this.f135149o);
                    this.f135138d &= -1025;
                }
                function.valueParameter_ = this.f135149o;
                if ((i11 & 2048) == 2048) {
                    i12 |= 128;
                }
                function.typeTable_ = this.f135150p;
                if ((this.f135138d & 4096) == 4096) {
                    this.f135151q = Collections.unmodifiableList(this.f135151q);
                    this.f135138d &= -4097;
                }
                function.versionRequirement_ = this.f135151q;
                if ((i11 & 8192) == 8192) {
                    i12 |= 256;
                }
                function.contract_ = this.f135152r;
                function.bitField0_ = i12;
                return function;
            }

            public C36151b() {
                List list = Collections.EMPTY_LIST;
                this.f135144j = list;
                this.f135145k = Type.getDefaultInstance();
                this.f135147m = list;
                this.f135148n = list;
                this.f135149o = list;
                this.f135150p = TypeTable.getDefaultInstance();
                this.f135151q = list;
                this.f135152r = Contract.getDefaultInstance();
                m146901Q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: D, reason: merged with bridge method [inline-methods] */
            public Function getDefaultInstanceForType() {
                return Function.getDefaultInstance();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: S, reason: merged with bridge method [inline-methods] */
            public C36151b mo146712g(Function function) {
                if (function == Function.getDefaultInstance()) {
                    return this;
                }
                if (function.hasFlags()) {
                    m146931X(function.getFlags());
                }
                if (function.hasOldFlags()) {
                    m146933Z(function.getOldFlags());
                }
                if (function.hasName()) {
                    m146932Y(function.getName());
                }
                if (function.hasReturnType()) {
                    m146929V(function.getReturnType());
                }
                if (function.hasReturnTypeId()) {
                    m146935b0(function.getReturnTypeId());
                }
                if (!function.typeParameter_.isEmpty()) {
                    if (this.f135144j.isEmpty()) {
                        this.f135144j = function.typeParameter_;
                        this.f135138d &= -33;
                    } else {
                        m146906x();
                        this.f135144j.addAll(function.typeParameter_);
                    }
                }
                if (function.hasReceiverType()) {
                    m146928U(function.getReceiverType());
                }
                if (function.hasReceiverTypeId()) {
                    m146934a0(function.getReceiverTypeId());
                }
                if (!function.contextReceiverType_.isEmpty()) {
                    if (this.f135147m.isEmpty()) {
                        this.f135147m = function.contextReceiverType_;
                        this.f135138d &= -257;
                    } else {
                        m146905w();
                        this.f135147m.addAll(function.contextReceiverType_);
                    }
                }
                if (!function.contextReceiverTypeId_.isEmpty()) {
                    if (this.f135148n.isEmpty()) {
                        this.f135148n = function.contextReceiverTypeId_;
                        this.f135138d &= -513;
                    } else {
                        m146904v();
                        this.f135148n.addAll(function.contextReceiverTypeId_);
                    }
                }
                if (!function.valueParameter_.isEmpty()) {
                    if (this.f135149o.isEmpty()) {
                        this.f135149o = function.valueParameter_;
                        this.f135138d &= -1025;
                    } else {
                        m146907y();
                        this.f135149o.addAll(function.valueParameter_);
                    }
                }
                if (function.hasTypeTable()) {
                    m146930W(function.getTypeTable());
                }
                if (!function.versionRequirement_.isEmpty()) {
                    if (this.f135151q.isEmpty()) {
                        this.f135151q = function.versionRequirement_;
                        this.f135138d &= -4097;
                    } else {
                        m146908z();
                        this.f135151q.addAll(function.versionRequirement_);
                    }
                }
                if (function.hasContract()) {
                    m146925R(function.getContract());
                }
                m147465p(function);
                m147460j(m147459f().m147508c(function.unknownFields));
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                if (!m146921M()) {
                    return false;
                }
                if (m146923O() && !m146914F().isInitialized()) {
                    return false;
                }
                for (int i11 = 0; i11 < m146916H(); i11++) {
                    if (!m146915G(i11).isInitialized()) {
                        return false;
                    }
                }
                if (m146922N() && !m146913E().isInitialized()) {
                    return false;
                }
                for (int i12 = 0; i12 < m146910B(); i12++) {
                    if (!m146909A(i12).isInitialized()) {
                        return false;
                    }
                }
                for (int i13 = 0; i13 < m146919K(); i13++) {
                    if (!m146918J(i13).isInitialized()) {
                        return false;
                    }
                }
                if (m146924P() && !m146917I().isInitialized()) {
                    return false;
                }
                if ((m146920L() && !m146911C().isInitialized()) || !m147464o()) {
                    return false;
                }
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public Function build() {
                Function functionM146937s = m146937s();
                if (functionM146937s.isInitialized()) {
                    return functionM146937s;
                }
                throw AbstractC36223a.a.m147482c(functionM146937s);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36214c
            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            public C36151b mo146800m() {
                return m146903u().mo146712g(m146937s());
            }

            /* renamed from: Q */
            private void m146901Q() {
            }
        }

        private void initFields() {
            this.flags_ = 6;
            this.oldFlags_ = 6;
            this.name_ = 0;
            this.returnType_ = Type.getDefaultInstance();
            this.returnTypeId_ = 0;
            List list = Collections.EMPTY_LIST;
            this.typeParameter_ = list;
            this.receiverType_ = Type.getDefaultInstance();
            this.receiverTypeId_ = 0;
            this.contextReceiverType_ = list;
            this.contextReceiverTypeId_ = list;
            this.valueParameter_ = list;
            this.typeTable_ = TypeTable.getDefaultInstance();
            this.versionRequirement_ = list;
            this.contract_ = Contract.getDefaultInstance();
        }

        public static C36151b newBuilder() {
            return C36151b.m146903u();
        }

        static {
            Function function = new Function(true);
            defaultInstance = function;
            function.initFields();
        }

        public static Function getDefaultInstance() {
            return defaultInstance;
        }

        public static C36151b newBuilder(Function function) {
            return newBuilder().mo146712g(function);
        }

        public static Function parseFrom(InputStream inputStream, C36228f c36228f) throws IOException {
            return PARSER.mo147484b(inputStream, c36228f);
        }

        public Type getContextReceiverType(int i11) {
            return this.contextReceiverType_.get(i11);
        }

        public int getContextReceiverTypeCount() {
            return this.contextReceiverType_.size();
        }

        public List<Integer> getContextReceiverTypeIdList() {
            return this.contextReceiverTypeId_;
        }

        public List<Type> getContextReceiverTypeList() {
            return this.contextReceiverType_;
        }

        public Contract getContract() {
            return this.contract_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public Function getDefaultInstanceForType() {
            return defaultInstance;
        }

        public int getFlags() {
            return this.flags_;
        }

        public int getName() {
            return this.name_;
        }

        public int getOldFlags() {
            return this.oldFlags_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<Function> getParserForType() {
            return PARSER;
        }

        public Type getReceiverType() {
            return this.receiverType_;
        }

        public int getReceiverTypeId() {
            return this.receiverTypeId_;
        }

        public Type getReturnType() {
            return this.returnType_;
        }

        public int getReturnTypeId() {
            return this.returnTypeId_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147403o = (this.bitField0_ & 2) == 2 ? CodedOutputStream.m147403o(1, this.oldFlags_) : 0;
            if ((this.bitField0_ & 4) == 4) {
                iM147403o += CodedOutputStream.m147403o(2, this.name_);
            }
            if ((this.bitField0_ & 8) == 8) {
                iM147403o += CodedOutputStream.m147407s(3, this.returnType_);
            }
            for (int i12 = 0; i12 < this.typeParameter_.size(); i12++) {
                iM147403o += CodedOutputStream.m147407s(4, this.typeParameter_.get(i12));
            }
            if ((this.bitField0_ & 32) == 32) {
                iM147403o += CodedOutputStream.m147407s(5, this.receiverType_);
            }
            for (int i13 = 0; i13 < this.valueParameter_.size(); i13++) {
                iM147403o += CodedOutputStream.m147407s(6, this.valueParameter_.get(i13));
            }
            if ((this.bitField0_ & 16) == 16) {
                iM147403o += CodedOutputStream.m147403o(7, this.returnTypeId_);
            }
            if ((this.bitField0_ & 64) == 64) {
                iM147403o += CodedOutputStream.m147403o(8, this.receiverTypeId_);
            }
            if ((this.bitField0_ & 1) == 1) {
                iM147403o += CodedOutputStream.m147403o(9, this.flags_);
            }
            for (int i14 = 0; i14 < this.contextReceiverType_.size(); i14++) {
                iM147403o += CodedOutputStream.m147407s(10, this.contextReceiverType_.get(i14));
            }
            int iM147404p = 0;
            for (int i15 = 0; i15 < this.contextReceiverTypeId_.size(); i15++) {
                iM147404p += CodedOutputStream.m147404p(this.contextReceiverTypeId_.get(i15).intValue());
            }
            int iM147407s = iM147403o + iM147404p;
            if (!getContextReceiverTypeIdList().isEmpty()) {
                iM147407s = iM147407s + 1 + CodedOutputStream.m147404p(iM147404p);
            }
            this.contextReceiverTypeIdMemoizedSerializedSize = iM147404p;
            if ((this.bitField0_ & 128) == 128) {
                iM147407s += CodedOutputStream.m147407s(30, this.typeTable_);
            }
            int iM147404p2 = 0;
            for (int i16 = 0; i16 < this.versionRequirement_.size(); i16++) {
                iM147404p2 += CodedOutputStream.m147404p(this.versionRequirement_.get(i16).intValue());
            }
            int size = iM147407s + iM147404p2 + (getVersionRequirementList().size() * 2);
            if ((this.bitField0_ & 256) == 256) {
                size += CodedOutputStream.m147407s(32, this.contract_);
            }
            int iExtensionsSerializedSize = size + extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = iExtensionsSerializedSize;
            return iExtensionsSerializedSize;
        }

        public TypeParameter getTypeParameter(int i11) {
            return this.typeParameter_.get(i11);
        }

        public int getTypeParameterCount() {
            return this.typeParameter_.size();
        }

        public List<TypeParameter> getTypeParameterList() {
            return this.typeParameter_;
        }

        public TypeTable getTypeTable() {
            return this.typeTable_;
        }

        public ValueParameter getValueParameter(int i11) {
            return this.valueParameter_.get(i11);
        }

        public int getValueParameterCount() {
            return this.valueParameter_.size();
        }

        public List<ValueParameter> getValueParameterList() {
            return this.valueParameter_;
        }

        public List<Integer> getVersionRequirementList() {
            return this.versionRequirement_;
        }

        public boolean hasContract() {
            return (this.bitField0_ & 256) == 256;
        }

        public boolean hasFlags() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasName() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasOldFlags() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasReceiverType() {
            return (this.bitField0_ & 32) == 32;
        }

        public boolean hasReceiverTypeId() {
            return (this.bitField0_ & 64) == 64;
        }

        public boolean hasReturnType() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasReturnTypeId() {
            return (this.bitField0_ & 16) == 16;
        }

        public boolean hasTypeTable() {
            return (this.bitField0_ & 128) == 128;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            if (!hasName()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (hasReturnType() && !getReturnType().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            for (int i11 = 0; i11 < getTypeParameterCount(); i11++) {
                if (!getTypeParameter(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (hasReceiverType() && !getReceiverType().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            for (int i12 = 0; i12 < getContextReceiverTypeCount(); i12++) {
                if (!getContextReceiverType(i12).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            for (int i13 = 0; i13 < getValueParameterCount(); i13++) {
                if (!getValueParameter(i13).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (hasTypeTable() && !getTypeTable().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (hasContract() && !getContract().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (extensionsAreInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36151b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36151b toBuilder() {
            return newBuilder(this);
        }

        private Function(GeneratedMessageLite.AbstractC36214c<Function, ?> abstractC36214c) {
            super(abstractC36214c);
            this.contextReceiverTypeIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36214c.m147459f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.C36211a c36211aNewExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.m147432a0(1, this.oldFlags_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.m147432a0(2, this.name_);
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.m147435d0(3, this.returnType_);
            }
            for (int i11 = 0; i11 < this.typeParameter_.size(); i11++) {
                codedOutputStream.m147435d0(4, this.typeParameter_.get(i11));
            }
            if ((this.bitField0_ & 32) == 32) {
                codedOutputStream.m147435d0(5, this.receiverType_);
            }
            for (int i12 = 0; i12 < this.valueParameter_.size(); i12++) {
                codedOutputStream.m147435d0(6, this.valueParameter_.get(i12));
            }
            if ((this.bitField0_ & 16) == 16) {
                codedOutputStream.m147432a0(7, this.returnTypeId_);
            }
            if ((this.bitField0_ & 64) == 64) {
                codedOutputStream.m147432a0(8, this.receiverTypeId_);
            }
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.m147432a0(9, this.flags_);
            }
            for (int i13 = 0; i13 < this.contextReceiverType_.size(); i13++) {
                codedOutputStream.m147435d0(10, this.contextReceiverType_.get(i13));
            }
            if (getContextReceiverTypeIdList().size() > 0) {
                codedOutputStream.m147446o0(90);
                codedOutputStream.m147446o0(this.contextReceiverTypeIdMemoizedSerializedSize);
            }
            for (int i14 = 0; i14 < this.contextReceiverTypeId_.size(); i14++) {
                codedOutputStream.m147433b0(this.contextReceiverTypeId_.get(i14).intValue());
            }
            if ((this.bitField0_ & 128) == 128) {
                codedOutputStream.m147435d0(30, this.typeTable_);
            }
            for (int i15 = 0; i15 < this.versionRequirement_.size(); i15++) {
                codedOutputStream.m147432a0(31, this.versionRequirement_.get(i15).intValue());
            }
            if ((this.bitField0_ & 256) == 256) {
                codedOutputStream.m147435d0(32, this.contract_);
            }
            c36211aNewExtensionWriter.m147458a(19000, codedOutputStream);
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private Function(boolean z11) {
            this.contextReceiverTypeIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
        private Function(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            this.contextReceiverTypeIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            int i11 = 0;
            while (true) {
                ?? unknownField = 1024;
                if (!z11) {
                    try {
                        try {
                            int iM147539K = c36227e.m147539K();
                            switch (iM147539K) {
                                case 0:
                                    z11 = true;
                                case 8:
                                    this.bitField0_ |= 2;
                                    this.oldFlags_ = c36227e.m147563s();
                                case 16:
                                    this.bitField0_ |= 4;
                                    this.name_ = c36227e.m147563s();
                                case 26:
                                    Type.C36171b builder = (this.bitField0_ & 8) == 8 ? this.returnType_.toBuilder() : null;
                                    Type type = (Type) c36227e.m147565u(Type.PARSER, c36228f);
                                    this.returnType_ = type;
                                    if (builder != null) {
                                        builder.mo146712g(type);
                                        this.returnType_ = builder.m147100s();
                                    }
                                    this.bitField0_ |= 8;
                                case 34:
                                    if ((i11 & 32) != 32) {
                                        this.typeParameter_ = new ArrayList();
                                        i11 |= 32;
                                    }
                                    this.typeParameter_.add(c36227e.m147565u(TypeParameter.PARSER, c36228f));
                                case 42:
                                    Type.C36171b builder2 = (this.bitField0_ & 32) == 32 ? this.receiverType_.toBuilder() : null;
                                    Type type2 = (Type) c36227e.m147565u(Type.PARSER, c36228f);
                                    this.receiverType_ = type2;
                                    if (builder2 != null) {
                                        builder2.mo146712g(type2);
                                        this.receiverType_ = builder2.m147100s();
                                    }
                                    this.bitField0_ |= 32;
                                case 50:
                                    if ((i11 & 1024) != 1024) {
                                        this.valueParameter_ = new ArrayList();
                                        i11 |= 1024;
                                    }
                                    this.valueParameter_.add(c36227e.m147565u(ValueParameter.PARSER, c36228f));
                                case 56:
                                    this.bitField0_ |= 16;
                                    this.returnTypeId_ = c36227e.m147563s();
                                case 64:
                                    this.bitField0_ |= 64;
                                    this.receiverTypeId_ = c36227e.m147563s();
                                case 72:
                                    this.bitField0_ |= 1;
                                    this.flags_ = c36227e.m147563s();
                                case 82:
                                    if ((i11 & 256) != 256) {
                                        this.contextReceiverType_ = new ArrayList();
                                        i11 |= 256;
                                    }
                                    this.contextReceiverType_.add(c36227e.m147565u(Type.PARSER, c36228f));
                                case 88:
                                    if ((i11 & 512) != 512) {
                                        this.contextReceiverTypeId_ = new ArrayList();
                                        i11 |= 512;
                                    }
                                    this.contextReceiverTypeId_.add(Integer.valueOf(c36227e.m147563s()));
                                case 90:
                                    int iM147554j = c36227e.m147554j(c36227e.m147530A());
                                    if ((i11 & 512) != 512 && c36227e.m147551e() > 0) {
                                        this.contextReceiverTypeId_ = new ArrayList();
                                        i11 |= 512;
                                    }
                                    while (c36227e.m147551e() > 0) {
                                        this.contextReceiverTypeId_.add(Integer.valueOf(c36227e.m147563s()));
                                    }
                                    c36227e.m147553i(iM147554j);
                                    break;
                                case OneKeyOperationActivity.f53343q /* 242 */:
                                    TypeTable.C36178b builder3 = (this.bitField0_ & 128) == 128 ? this.typeTable_.toBuilder() : null;
                                    TypeTable typeTable = (TypeTable) c36227e.m147565u(TypeTable.PARSER, c36228f);
                                    this.typeTable_ = typeTable;
                                    if (builder3 != null) {
                                        builder3.mo146712g(typeTable);
                                        this.typeTable_ = builder3.m147160m();
                                    }
                                    this.bitField0_ |= 128;
                                case C32365n.f125066m /* 248 */:
                                    if ((i11 & 4096) != 4096) {
                                        this.versionRequirement_ = new ArrayList();
                                        i11 |= 4096;
                                    }
                                    this.versionRequirement_.add(Integer.valueOf(c36227e.m147563s()));
                                case 250:
                                    int iM147554j2 = c36227e.m147554j(c36227e.m147530A());
                                    if ((i11 & 4096) != 4096 && c36227e.m147551e() > 0) {
                                        this.versionRequirement_ = new ArrayList();
                                        i11 |= 4096;
                                    }
                                    while (c36227e.m147551e() > 0) {
                                        this.versionRequirement_.add(Integer.valueOf(c36227e.m147563s()));
                                    }
                                    c36227e.m147553i(iM147554j2);
                                    break;
                                case 258:
                                    Contract.C36140b builder4 = (this.bitField0_ & 256) == 256 ? this.contract_.toBuilder() : null;
                                    Contract contract = (Contract) c36227e.m147565u(Contract.PARSER, c36228f);
                                    this.contract_ = contract;
                                    if (builder4 != null) {
                                        builder4.mo146712g(contract);
                                        this.contract_ = builder4.m146837m();
                                    }
                                    this.bitField0_ |= 256;
                                default:
                                    unknownField = parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K);
                                    if (unknownField == 0) {
                                        z11 = true;
                                    }
                            }
                        } catch (InvalidProtocolBufferException e11) {
                            throw e11.setUnfinishedMessage(this);
                        } catch (IOException e12) {
                            throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                        }
                    } catch (Throwable th2) {
                        if ((i11 & 32) == 32) {
                            this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                        }
                        if ((i11 & 1024) == unknownField) {
                            this.valueParameter_ = Collections.unmodifiableList(this.valueParameter_);
                        }
                        if ((i11 & 256) == 256) {
                            this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
                        }
                        if ((i11 & 512) == 512) {
                            this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
                        }
                        if ((i11 & 4096) == 4096) {
                            this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                        }
                        try {
                            codedOutputStreamM147388J.m147415I();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.unknownFields = bVarM147505s.m147524i();
                            throw th3;
                        }
                        this.unknownFields = bVarM147505s.m147524i();
                        makeExtensionsImmutable();
                        throw th2;
                    }
                } else {
                    if ((i11 & 32) == 32) {
                        this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                    }
                    if ((i11 & 1024) == 1024) {
                        this.valueParameter_ = Collections.unmodifiableList(this.valueParameter_);
                    }
                    if ((i11 & 256) == 256) {
                        this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
                    }
                    if ((i11 & 512) == 512) {
                        this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
                    }
                    if ((i11 & 4096) == 4096) {
                        this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                    }
                    try {
                        codedOutputStreamM147388J.m147415I();
                    } catch (IOException unused2) {
                    } catch (Throwable th4) {
                        this.unknownFields = bVarM147505s.m147524i();
                        throw th4;
                    }
                    this.unknownFields = bVarM147505s.m147524i();
                    makeExtensionsImmutable();
                    return;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum MemberKind implements C36230h.a {
        DECLARATION(0, 0),
        FAKE_OVERRIDE(1, 1),
        DELEGATION(2, 2),
        SYNTHESIZED(3, 3);

        private static C36230h.b<MemberKind> internalValueMap = new C36152a();
        private final int value;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$MemberKind$a */
        public static class C36152a implements C36230h.b<MemberKind> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.b
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public MemberKind mo146694a(int i11) {
                return MemberKind.valueOf(i11);
            }
        }

        public static MemberKind valueOf(int i11) {
            if (i11 == 0) {
                return DECLARATION;
            }
            if (i11 == 1) {
                return FAKE_OVERRIDE;
            }
            if (i11 == 2) {
                return DELEGATION;
            }
            if (i11 != 3) {
                return null;
            }
            return SYNTHESIZED;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.a
        public final int getNumber() {
            return this.value;
        }

        MemberKind(int i11, int i12) {
            this.value = i12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Modality implements C36230h.a {
        FINAL(0, 0),
        OPEN(1, 1),
        ABSTRACT(2, 2),
        SEALED(3, 3);

        private static C36230h.b<Modality> internalValueMap = new C36153a();
        private final int value;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Modality$a */
        public static class C36153a implements C36230h.b<Modality> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.b
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Modality mo146694a(int i11) {
                return Modality.valueOf(i11);
            }
        }

        public static Modality valueOf(int i11) {
            if (i11 == 0) {
                return FINAL;
            }
            if (i11 == 1) {
                return OPEN;
            }
            if (i11 == 2) {
                return ABSTRACT;
            }
            if (i11 != 3) {
                return null;
            }
            return SEALED;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.a
        public final int getNumber() {
            return this.value;
        }

        Modality(int i11, int i12) {
            this.value = i12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Package extends GeneratedMessageLite.ExtendableMessage<Package> implements InterfaceC33854l {
        public static InterfaceC36238p<Package> PARSER = new C36154a();
        private static final Package defaultInstance;
        private int bitField0_;
        private List<Function> function_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private List<Property> property_;
        private List<TypeAlias> typeAlias_;
        private TypeTable typeTable_;
        private final AbstractC36226d unknownFields;
        private VersionRequirementTable versionRequirementTable_;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package$a */
        public static class C36154a extends AbstractC36224b<Package> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Package mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new Package(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package$b */
        public static final class C36155b extends GeneratedMessageLite.AbstractC36214c<Package, C36155b> implements InterfaceC33854l {

            /* renamed from: d */
            public int f135153d;

            /* renamed from: e */
            public List<Function> f135154e;

            /* renamed from: f */
            public List<Property> f135155f;

            /* renamed from: g */
            public List<TypeAlias> f135156g;

            /* renamed from: h */
            public TypeTable f135157h;

            /* renamed from: i */
            public VersionRequirementTable f135158i;

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: J, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36155b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                Package r02 = null;
                try {
                    try {
                        Package packageMo146696d = Package.PARSER.mo146696d(c36227e, c36228f);
                        if (packageMo146696d != null) {
                            mo146712g(packageMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        Package r42 = (Package) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            r02 = r42;
                            if (r02 != null) {
                                mo146712g(r02);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (r02 != null) {
                    }
                    throw th;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                for (int i11 = 0; i11 < m146948A(); i11++) {
                    if (!m146963z(i11).isInitialized()) {
                        return false;
                    }
                }
                for (int i12 = 0; i12 < m146950C(); i12++) {
                    if (!m146949B(i12).isInitialized()) {
                        return false;
                    }
                }
                for (int i13 = 0; i13 < m146952E(); i13++) {
                    if (!m146951D(i13).isInitialized()) {
                        return false;
                    }
                }
                return (!m146954G() || m146953F().isInitialized()) && m147464o();
            }

            /* renamed from: u */
            public static C36155b m146944u() {
                return new C36155b();
            }

            /* renamed from: v */
            private void m146945v() {
                if ((this.f135153d & 1) != 1) {
                    this.f135154e = new ArrayList(this.f135154e);
                    this.f135153d |= 1;
                }
            }

            /* renamed from: w */
            private void m146946w() {
                if ((this.f135153d & 2) != 2) {
                    this.f135155f = new ArrayList(this.f135155f);
                    this.f135153d |= 2;
                }
            }

            /* renamed from: x */
            private void m146947x() {
                if ((this.f135153d & 4) != 4) {
                    this.f135156g = new ArrayList(this.f135156g);
                    this.f135153d |= 4;
                }
            }

            /* renamed from: A */
            public int m146948A() {
                return this.f135154e.size();
            }

            /* renamed from: B */
            public Property m146949B(int i11) {
                return this.f135155f.get(i11);
            }

            /* renamed from: C */
            public int m146950C() {
                return this.f135155f.size();
            }

            /* renamed from: D */
            public TypeAlias m146951D(int i11) {
                return this.f135156g.get(i11);
            }

            /* renamed from: E */
            public int m146952E() {
                return this.f135156g.size();
            }

            /* renamed from: F */
            public TypeTable m146953F() {
                return this.f135157h;
            }

            /* renamed from: G */
            public boolean m146954G() {
                return (this.f135153d & 8) == 8;
            }

            /* renamed from: K */
            public C36155b m146957K(TypeTable typeTable) {
                if ((this.f135153d & 8) != 8 || this.f135157h == TypeTable.getDefaultInstance()) {
                    this.f135157h = typeTable;
                } else {
                    this.f135157h = TypeTable.newBuilder(this.f135157h).mo146712g(typeTable).m147160m();
                }
                this.f135153d |= 8;
                return this;
            }

            /* renamed from: L */
            public C36155b m146958L(VersionRequirementTable versionRequirementTable) {
                if ((this.f135153d & 16) != 16 || this.f135158i == VersionRequirementTable.getDefaultInstance()) {
                    this.f135158i = versionRequirementTable;
                } else {
                    this.f135158i = VersionRequirementTable.newBuilder(this.f135158i).mo146712g(versionRequirementTable).m147213m();
                }
                this.f135153d |= 16;
                return this;
            }

            /* renamed from: s */
            public Package m146960s() {
                Package r02 = new Package(this);
                int i11 = this.f135153d;
                if ((i11 & 1) == 1) {
                    this.f135154e = Collections.unmodifiableList(this.f135154e);
                    this.f135153d &= -2;
                }
                r02.function_ = this.f135154e;
                if ((this.f135153d & 2) == 2) {
                    this.f135155f = Collections.unmodifiableList(this.f135155f);
                    this.f135153d &= -3;
                }
                r02.property_ = this.f135155f;
                if ((this.f135153d & 4) == 4) {
                    this.f135156g = Collections.unmodifiableList(this.f135156g);
                    this.f135153d &= -5;
                }
                r02.typeAlias_ = this.f135156g;
                int i12 = (i11 & 8) != 8 ? 0 : 1;
                r02.typeTable_ = this.f135157h;
                if ((i11 & 16) == 16) {
                    i12 |= 2;
                }
                r02.versionRequirementTable_ = this.f135158i;
                r02.bitField0_ = i12;
                return r02;
            }

            /* renamed from: z */
            public Function m146963z(int i11) {
                return this.f135154e.get(i11);
            }

            public C36155b() {
                List list = Collections.EMPTY_LIST;
                this.f135154e = list;
                this.f135155f = list;
                this.f135156g = list;
                this.f135157h = TypeTable.getDefaultInstance();
                this.f135158i = VersionRequirementTable.getDefaultInstance();
                m146942H();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: I, reason: merged with bridge method [inline-methods] */
            public C36155b mo146712g(Package r32) {
                if (r32 == Package.getDefaultInstance()) {
                    return this;
                }
                if (!r32.function_.isEmpty()) {
                    if (this.f135154e.isEmpty()) {
                        this.f135154e = r32.function_;
                        this.f135153d &= -2;
                    } else {
                        m146945v();
                        this.f135154e.addAll(r32.function_);
                    }
                }
                if (!r32.property_.isEmpty()) {
                    if (this.f135155f.isEmpty()) {
                        this.f135155f = r32.property_;
                        this.f135153d &= -3;
                    } else {
                        m146946w();
                        this.f135155f.addAll(r32.property_);
                    }
                }
                if (!r32.typeAlias_.isEmpty()) {
                    if (this.f135156g.isEmpty()) {
                        this.f135156g = r32.typeAlias_;
                        this.f135153d &= -5;
                    } else {
                        m146947x();
                        this.f135156g.addAll(r32.typeAlias_);
                    }
                }
                if (r32.hasTypeTable()) {
                    m146957K(r32.getTypeTable());
                }
                if (r32.hasVersionRequirementTable()) {
                    m146958L(r32.getVersionRequirementTable());
                }
                m147465p(r32);
                m147460j(m147459f().m147508c(r32.unknownFields));
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public Package build() {
                Package packageM146960s = m146960s();
                if (packageM146960s.isInitialized()) {
                    return packageM146960s;
                }
                throw AbstractC36223a.a.m147482c(packageM146960s);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36214c
            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            public C36155b mo146800m() {
                return m146944u().mo146712g(m146960s());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: y, reason: merged with bridge method [inline-methods] */
            public Package getDefaultInstanceForType() {
                return Package.getDefaultInstance();
            }

            /* renamed from: H */
            private void m146942H() {
            }
        }

        public static C36155b newBuilder() {
            return C36155b.m146944u();
        }

        static {
            Package r02 = new Package(true);
            defaultInstance = r02;
            r02.initFields();
        }

        public static Package getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            List list = Collections.EMPTY_LIST;
            this.function_ = list;
            this.property_ = list;
            this.typeAlias_ = list;
            this.typeTable_ = TypeTable.getDefaultInstance();
            this.versionRequirementTable_ = VersionRequirementTable.getDefaultInstance();
        }

        public static C36155b newBuilder(Package r12) {
            return newBuilder().mo146712g(r12);
        }

        public static Package parseFrom(InputStream inputStream, C36228f c36228f) throws IOException {
            return PARSER.mo147484b(inputStream, c36228f);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public Package getDefaultInstanceForType() {
            return defaultInstance;
        }

        public Function getFunction(int i11) {
            return this.function_.get(i11);
        }

        public int getFunctionCount() {
            return this.function_.size();
        }

        public List<Function> getFunctionList() {
            return this.function_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<Package> getParserForType() {
            return PARSER;
        }

        public Property getProperty(int i11) {
            return this.property_.get(i11);
        }

        public int getPropertyCount() {
            return this.property_.size();
        }

        public List<Property> getPropertyList() {
            return this.property_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147407s = 0;
            for (int i12 = 0; i12 < this.function_.size(); i12++) {
                iM147407s += CodedOutputStream.m147407s(3, this.function_.get(i12));
            }
            for (int i13 = 0; i13 < this.property_.size(); i13++) {
                iM147407s += CodedOutputStream.m147407s(4, this.property_.get(i13));
            }
            for (int i14 = 0; i14 < this.typeAlias_.size(); i14++) {
                iM147407s += CodedOutputStream.m147407s(5, this.typeAlias_.get(i14));
            }
            if ((this.bitField0_ & 1) == 1) {
                iM147407s += CodedOutputStream.m147407s(30, this.typeTable_);
            }
            if ((this.bitField0_ & 2) == 2) {
                iM147407s += CodedOutputStream.m147407s(32, this.versionRequirementTable_);
            }
            int iExtensionsSerializedSize = iM147407s + extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = iExtensionsSerializedSize;
            return iExtensionsSerializedSize;
        }

        public TypeAlias getTypeAlias(int i11) {
            return this.typeAlias_.get(i11);
        }

        public int getTypeAliasCount() {
            return this.typeAlias_.size();
        }

        public List<TypeAlias> getTypeAliasList() {
            return this.typeAlias_;
        }

        public TypeTable getTypeTable() {
            return this.typeTable_;
        }

        public VersionRequirementTable getVersionRequirementTable() {
            return this.versionRequirementTable_;
        }

        public boolean hasTypeTable() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasVersionRequirementTable() {
            return (this.bitField0_ & 2) == 2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            for (int i11 = 0; i11 < getFunctionCount(); i11++) {
                if (!getFunction(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            for (int i12 = 0; i12 < getPropertyCount(); i12++) {
                if (!getProperty(i12).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            for (int i13 = 0; i13 < getTypeAliasCount(); i13++) {
                if (!getTypeAlias(i13).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (hasTypeTable() && !getTypeTable().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (extensionsAreInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36155b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36155b toBuilder() {
            return newBuilder(this);
        }

        private Package(GeneratedMessageLite.AbstractC36214c<Package, ?> abstractC36214c) {
            super(abstractC36214c);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36214c.m147459f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.C36211a c36211aNewExtensionWriter = newExtensionWriter();
            for (int i11 = 0; i11 < this.function_.size(); i11++) {
                codedOutputStream.m147435d0(3, this.function_.get(i11));
            }
            for (int i12 = 0; i12 < this.property_.size(); i12++) {
                codedOutputStream.m147435d0(4, this.property_.get(i12));
            }
            for (int i13 = 0; i13 < this.typeAlias_.size(); i13++) {
                codedOutputStream.m147435d0(5, this.typeAlias_.get(i13));
            }
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.m147435d0(30, this.typeTable_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.m147435d0(32, this.versionRequirementTable_);
            }
            c36211aNewExtensionWriter.m147458a(200, codedOutputStream);
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private Package(boolean z11) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Package(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            int i11 = 0;
            while (!z11) {
                try {
                    try {
                        int iM147539K = c36227e.m147539K();
                        if (iM147539K != 0) {
                            if (iM147539K == 26) {
                                if ((i11 & 1) != 1) {
                                    this.function_ = new ArrayList();
                                    i11 |= 1;
                                }
                                this.function_.add(c36227e.m147565u(Function.PARSER, c36228f));
                            } else if (iM147539K == 34) {
                                if ((i11 & 2) != 2) {
                                    this.property_ = new ArrayList();
                                    i11 |= 2;
                                }
                                this.property_.add(c36227e.m147565u(Property.PARSER, c36228f));
                            } else if (iM147539K != 42) {
                                if (iM147539K == 242) {
                                    TypeTable.C36178b builder = (this.bitField0_ & 1) == 1 ? this.typeTable_.toBuilder() : null;
                                    TypeTable typeTable = (TypeTable) c36227e.m147565u(TypeTable.PARSER, c36228f);
                                    this.typeTable_ = typeTable;
                                    if (builder != null) {
                                        builder.mo146712g(typeTable);
                                        this.typeTable_ = builder.m147160m();
                                    }
                                    this.bitField0_ |= 1;
                                } else if (iM147539K != 258) {
                                    if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                    }
                                } else {
                                    VersionRequirementTable.C36186b builder2 = (this.bitField0_ & 2) == 2 ? this.versionRequirementTable_.toBuilder() : null;
                                    VersionRequirementTable versionRequirementTable = (VersionRequirementTable) c36227e.m147565u(VersionRequirementTable.PARSER, c36228f);
                                    this.versionRequirementTable_ = versionRequirementTable;
                                    if (builder2 != null) {
                                        builder2.mo146712g(versionRequirementTable);
                                        this.versionRequirementTable_ = builder2.m147213m();
                                    }
                                    this.bitField0_ |= 2;
                                }
                            } else {
                                if ((i11 & 4) != 4) {
                                    this.typeAlias_ = new ArrayList();
                                    i11 |= 4;
                                }
                                this.typeAlias_.add(c36227e.m147565u(TypeAlias.PARSER, c36228f));
                            }
                        }
                        z11 = true;
                    } catch (Throwable th2) {
                        if ((i11 & 1) == 1) {
                            this.function_ = Collections.unmodifiableList(this.function_);
                        }
                        if ((i11 & 2) == 2) {
                            this.property_ = Collections.unmodifiableList(this.property_);
                        }
                        if ((i11 & 4) == 4) {
                            this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
                        }
                        try {
                            codedOutputStreamM147388J.m147415I();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.unknownFields = bVarM147505s.m147524i();
                            throw th3;
                        }
                        this.unknownFields = bVarM147505s.m147524i();
                        makeExtensionsImmutable();
                        throw th2;
                    }
                } catch (InvalidProtocolBufferException e11) {
                    throw e11.setUnfinishedMessage(this);
                } catch (IOException e12) {
                    throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                }
            }
            if ((i11 & 1) == 1) {
                this.function_ = Collections.unmodifiableList(this.function_);
            }
            if ((i11 & 2) == 2) {
                this.property_ = Collections.unmodifiableList(this.property_);
            }
            if ((i11 & 4) == 4) {
                this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
            }
            try {
                codedOutputStreamM147388J.m147415I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.unknownFields = bVarM147505s.m147524i();
                throw th4;
            }
            this.unknownFields = bVarM147505s.m147524i();
            makeExtensionsImmutable();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class PackageFragment extends GeneratedMessageLite.ExtendableMessage<PackageFragment> implements InterfaceC33853k {
        public static InterfaceC36238p<PackageFragment> PARSER = new C36156a();
        private static final PackageFragment defaultInstance;
        private int bitField0_;
        private List<Class> class__;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private Package package_;
        private QualifiedNameTable qualifiedNames_;
        private StringTable strings_;
        private final AbstractC36226d unknownFields;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$PackageFragment$a */
        public static class C36156a extends AbstractC36224b<PackageFragment> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public PackageFragment mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new PackageFragment(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$PackageFragment$b */
        public static final class C36157b extends GeneratedMessageLite.AbstractC36214c<PackageFragment, C36157b> implements InterfaceC33853k {

            /* renamed from: d */
            public int f135159d;

            /* renamed from: e */
            public StringTable f135160e = StringTable.getDefaultInstance();

            /* renamed from: f */
            public QualifiedNameTable f135161f = QualifiedNameTable.getDefaultInstance();

            /* renamed from: g */
            public Package f135162g = Package.getDefaultInstance();

            /* renamed from: h */
            public List<Class> f135163h = Collections.EMPTY_LIST;

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: F, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36157b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                PackageFragment packageFragment = null;
                try {
                    try {
                        PackageFragment packageFragmentMo146696d = PackageFragment.PARSER.mo146696d(c36227e, c36228f);
                        if (packageFragmentMo146696d != null) {
                            mo146712g(packageFragmentMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        PackageFragment packageFragment2 = (PackageFragment) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            packageFragment = packageFragment2;
                            if (packageFragment != null) {
                                mo146712g(packageFragment);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (packageFragment != null) {
                    }
                    throw th;
                }
            }

            /* renamed from: u */
            public static C36157b m146967u() {
                return new C36157b();
            }

            /* renamed from: A */
            public QualifiedNameTable m146968A() {
                return this.f135161f;
            }

            /* renamed from: B */
            public boolean m146969B() {
                return (this.f135159d & 4) == 4;
            }

            /* renamed from: C */
            public boolean m146970C() {
                return (this.f135159d & 2) == 2;
            }

            /* renamed from: G */
            public C36157b m146973G(Package r42) {
                if ((this.f135159d & 4) != 4 || this.f135162g == Package.getDefaultInstance()) {
                    this.f135162g = r42;
                } else {
                    this.f135162g = Package.newBuilder(this.f135162g).mo146712g(r42).m146960s();
                }
                this.f135159d |= 4;
                return this;
            }

            /* renamed from: H */
            public C36157b m146974H(QualifiedNameTable qualifiedNameTable) {
                if ((this.f135159d & 2) != 2 || this.f135161f == QualifiedNameTable.getDefaultInstance()) {
                    this.f135161f = qualifiedNameTable;
                } else {
                    this.f135161f = QualifiedNameTable.newBuilder(this.f135161f).mo146712g(qualifiedNameTable).m147039m();
                }
                this.f135159d |= 2;
                return this;
            }

            /* renamed from: I */
            public C36157b m146975I(StringTable stringTable) {
                if ((this.f135159d & 1) != 1 || this.f135160e == StringTable.getDefaultInstance()) {
                    this.f135160e = stringTable;
                } else {
                    this.f135160e = StringTable.newBuilder(this.f135160e).mo146712g(stringTable).m147052m();
                }
                this.f135159d |= 1;
                return this;
            }

            /* renamed from: s */
            public PackageFragment m146977s() {
                PackageFragment packageFragment = new PackageFragment(this);
                int i11 = this.f135159d;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                packageFragment.strings_ = this.f135160e;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                packageFragment.qualifiedNames_ = this.f135161f;
                if ((i11 & 4) == 4) {
                    i12 |= 4;
                }
                packageFragment.package_ = this.f135162g;
                if ((this.f135159d & 8) == 8) {
                    this.f135163h = Collections.unmodifiableList(this.f135163h);
                    this.f135159d &= -9;
                }
                packageFragment.class__ = this.f135163h;
                packageFragment.bitField0_ = i12;
                return packageFragment;
            }

            /* renamed from: v */
            public final void m146979v() {
                if ((this.f135159d & 8) != 8) {
                    this.f135163h = new ArrayList(this.f135163h);
                    this.f135159d |= 8;
                }
            }

            /* renamed from: w */
            public Class m146980w(int i11) {
                return this.f135163h.get(i11);
            }

            /* renamed from: x */
            public int m146981x() {
                return this.f135163h.size();
            }

            /* renamed from: z */
            public Package m146983z() {
                return this.f135162g;
            }

            public C36157b() {
                m146965D();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: E, reason: merged with bridge method [inline-methods] */
            public C36157b mo146712g(PackageFragment packageFragment) {
                if (packageFragment == PackageFragment.getDefaultInstance()) {
                    return this;
                }
                if (packageFragment.hasStrings()) {
                    m146975I(packageFragment.getStrings());
                }
                if (packageFragment.hasQualifiedNames()) {
                    m146974H(packageFragment.getQualifiedNames());
                }
                if (packageFragment.hasPackage()) {
                    m146973G(packageFragment.getPackage());
                }
                if (!packageFragment.class__.isEmpty()) {
                    if (this.f135163h.isEmpty()) {
                        this.f135163h = packageFragment.class__;
                        this.f135159d &= -9;
                    } else {
                        m146979v();
                        this.f135163h.addAll(packageFragment.class__);
                    }
                }
                m147465p(packageFragment);
                m147460j(m147459f().m147508c(packageFragment.unknownFields));
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                if (m146970C() && !m146968A().isInitialized()) {
                    return false;
                }
                if (m146969B() && !m146983z().isInitialized()) {
                    return false;
                }
                for (int i11 = 0; i11 < m146981x(); i11++) {
                    if (!m146980w(i11).isInitialized()) {
                        return false;
                    }
                }
                if (!m147464o()) {
                    return false;
                }
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public PackageFragment build() {
                PackageFragment packageFragmentM146977s = m146977s();
                if (packageFragmentM146977s.isInitialized()) {
                    return packageFragmentM146977s;
                }
                throw AbstractC36223a.a.m147482c(packageFragmentM146977s);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36214c
            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            public C36157b mo146800m() {
                return m146967u().mo146712g(m146977s());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: y, reason: merged with bridge method [inline-methods] */
            public PackageFragment getDefaultInstanceForType() {
                return PackageFragment.getDefaultInstance();
            }

            /* renamed from: D */
            private void m146965D() {
            }
        }

        public static C36157b newBuilder() {
            return C36157b.m146967u();
        }

        static {
            PackageFragment packageFragment = new PackageFragment(true);
            defaultInstance = packageFragment;
            packageFragment.initFields();
        }

        public static PackageFragment getDefaultInstance() {
            return defaultInstance;
        }

        public static C36157b newBuilder(PackageFragment packageFragment) {
            return newBuilder().mo146712g(packageFragment);
        }

        public static PackageFragment parseFrom(InputStream inputStream, C36228f c36228f) throws IOException {
            return PARSER.mo147484b(inputStream, c36228f);
        }

        public Class getClass_(int i11) {
            return this.class__.get(i11);
        }

        public int getClass_Count() {
            return this.class__.size();
        }

        public List<Class> getClass_List() {
            return this.class__;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public PackageFragment getDefaultInstanceForType() {
            return defaultInstance;
        }

        public Package getPackage() {
            return this.package_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<PackageFragment> getParserForType() {
            return PARSER;
        }

        public QualifiedNameTable getQualifiedNames() {
            return this.qualifiedNames_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147407s = (this.bitField0_ & 1) == 1 ? CodedOutputStream.m147407s(1, this.strings_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                iM147407s += CodedOutputStream.m147407s(2, this.qualifiedNames_);
            }
            if ((this.bitField0_ & 4) == 4) {
                iM147407s += CodedOutputStream.m147407s(3, this.package_);
            }
            for (int i12 = 0; i12 < this.class__.size(); i12++) {
                iM147407s += CodedOutputStream.m147407s(4, this.class__.get(i12));
            }
            int iExtensionsSerializedSize = iM147407s + extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = iExtensionsSerializedSize;
            return iExtensionsSerializedSize;
        }

        public StringTable getStrings() {
            return this.strings_;
        }

        public boolean hasPackage() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasQualifiedNames() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasStrings() {
            return (this.bitField0_ & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            if (hasQualifiedNames() && !getQualifiedNames().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (hasPackage() && !getPackage().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            for (int i11 = 0; i11 < getClass_Count(); i11++) {
                if (!getClass_(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (extensionsAreInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36157b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36157b toBuilder() {
            return newBuilder(this);
        }

        private PackageFragment(GeneratedMessageLite.AbstractC36214c<PackageFragment, ?> abstractC36214c) {
            super(abstractC36214c);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36214c.m147459f();
        }

        private void initFields() {
            this.strings_ = StringTable.getDefaultInstance();
            this.qualifiedNames_ = QualifiedNameTable.getDefaultInstance();
            this.package_ = Package.getDefaultInstance();
            this.class__ = Collections.EMPTY_LIST;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.C36211a c36211aNewExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.m147435d0(1, this.strings_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.m147435d0(2, this.qualifiedNames_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.m147435d0(3, this.package_);
            }
            for (int i11 = 0; i11 < this.class__.size(); i11++) {
                codedOutputStream.m147435d0(4, this.class__.get(i11));
            }
            c36211aNewExtensionWriter.m147458a(200, codedOutputStream);
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private PackageFragment(boolean z11) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private PackageFragment(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            char c11 = 0;
            while (!z11) {
                try {
                    try {
                        int iM147539K = c36227e.m147539K();
                        if (iM147539K != 0) {
                            if (iM147539K == 10) {
                                StringTable.C36166b builder = (this.bitField0_ & 1) == 1 ? this.strings_.toBuilder() : null;
                                StringTable stringTable = (StringTable) c36227e.m147565u(StringTable.PARSER, c36228f);
                                this.strings_ = stringTable;
                                if (builder != null) {
                                    builder.mo146712g(stringTable);
                                    this.strings_ = builder.m147052m();
                                }
                                this.bitField0_ |= 1;
                            } else if (iM147539K == 18) {
                                QualifiedNameTable.C36164b builder2 = (this.bitField0_ & 2) == 2 ? this.qualifiedNames_.toBuilder() : null;
                                QualifiedNameTable qualifiedNameTable = (QualifiedNameTable) c36227e.m147565u(QualifiedNameTable.PARSER, c36228f);
                                this.qualifiedNames_ = qualifiedNameTable;
                                if (builder2 != null) {
                                    builder2.mo146712g(qualifiedNameTable);
                                    this.qualifiedNames_ = builder2.m147039m();
                                }
                                this.bitField0_ |= 2;
                            } else if (iM147539K == 26) {
                                Package.C36155b builder3 = (this.bitField0_ & 4) == 4 ? this.package_.toBuilder() : null;
                                Package r62 = (Package) c36227e.m147565u(Package.PARSER, c36228f);
                                this.package_ = r62;
                                if (builder3 != null) {
                                    builder3.mo146712g(r62);
                                    this.package_ = builder3.m146960s();
                                }
                                this.bitField0_ |= 4;
                            } else if (iM147539K != 34) {
                                if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                }
                            } else {
                                if ((c11 & '\b') != 8) {
                                    this.class__ = new ArrayList();
                                    c11 = '\b';
                                }
                                this.class__.add(c36227e.m147565u(Class.PARSER, c36228f));
                            }
                        }
                        z11 = true;
                    } catch (Throwable th2) {
                        if ((c11 & '\b') == 8) {
                            this.class__ = Collections.unmodifiableList(this.class__);
                        }
                        try {
                            codedOutputStreamM147388J.m147415I();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.unknownFields = bVarM147505s.m147524i();
                            throw th3;
                        }
                        this.unknownFields = bVarM147505s.m147524i();
                        makeExtensionsImmutable();
                        throw th2;
                    }
                } catch (InvalidProtocolBufferException e11) {
                    throw e11.setUnfinishedMessage(this);
                } catch (IOException e12) {
                    throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                }
            }
            if ((c11 & '\b') == 8) {
                this.class__ = Collections.unmodifiableList(this.class__);
            }
            try {
                codedOutputStreamM147388J.m147415I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.unknownFields = bVarM147505s.m147524i();
                throw th4;
            }
            this.unknownFields = bVarM147505s.m147524i();
            makeExtensionsImmutable();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Property extends GeneratedMessageLite.ExtendableMessage<Property> implements InterfaceC33855m {
        public static InterfaceC36238p<Property> PARSER = new C36158a();
        private static final Property defaultInstance;
        private int bitField0_;
        private int contextReceiverTypeIdMemoizedSerializedSize;
        private List<Integer> contextReceiverTypeId_;
        private List<Type> contextReceiverType_;
        private int flags_;
        private int getterFlags_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private int name_;
        private int oldFlags_;
        private int receiverTypeId_;
        private Type receiverType_;
        private int returnTypeId_;
        private Type returnType_;
        private int setterFlags_;
        private ValueParameter setterValueParameter_;
        private List<TypeParameter> typeParameter_;
        private final AbstractC36226d unknownFields;
        private List<Integer> versionRequirement_;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property$a */
        public static class C36158a extends AbstractC36224b<Property> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Property mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new Property(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property$b */
        public static final class C36159b extends GeneratedMessageLite.AbstractC36214c<Property, C36159b> implements InterfaceC33855m {

            /* renamed from: d */
            public int f135164d;

            /* renamed from: g */
            public int f135167g;

            /* renamed from: i */
            public int f135169i;

            /* renamed from: j */
            public List<TypeParameter> f135170j;

            /* renamed from: k */
            public Type f135171k;

            /* renamed from: l */
            public int f135172l;

            /* renamed from: m */
            public List<Type> f135173m;

            /* renamed from: n */
            public List<Integer> f135174n;

            /* renamed from: o */
            public ValueParameter f135175o;

            /* renamed from: p */
            public int f135176p;

            /* renamed from: q */
            public int f135177q;

            /* renamed from: r */
            public List<Integer> f135178r;

            /* renamed from: e */
            public int f135165e = 518;

            /* renamed from: f */
            public int f135166f = 2054;

            /* renamed from: h */
            public Type f135168h = Type.getDefaultInstance();

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: N, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36159b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                Property property = null;
                try {
                    try {
                        Property propertyMo146696d = Property.PARSER.mo146696d(c36227e, c36228f);
                        if (propertyMo146696d != null) {
                            mo146712g(propertyMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        Property property2 = (Property) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            property = property2;
                            if (property != null) {
                                mo146712g(property);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (property != null) {
                    }
                    throw th;
                }
            }

            /* renamed from: u */
            public static C36159b m146987u() {
                return new C36159b();
            }

            /* renamed from: v */
            private void m146988v() {
                if ((this.f135164d & 512) != 512) {
                    this.f135174n = new ArrayList(this.f135174n);
                    this.f135164d |= 512;
                }
            }

            /* renamed from: w */
            private void m146989w() {
                if ((this.f135164d & 256) != 256) {
                    this.f135173m = new ArrayList(this.f135173m);
                    this.f135164d |= 256;
                }
            }

            /* renamed from: x */
            private void m146990x() {
                if ((this.f135164d & 32) != 32) {
                    this.f135170j = new ArrayList(this.f135170j);
                    this.f135164d |= 32;
                }
            }

            /* renamed from: y */
            private void m146991y() {
                if ((this.f135164d & 8192) != 8192) {
                    this.f135178r = new ArrayList(this.f135178r);
                    this.f135164d |= 8192;
                }
            }

            /* renamed from: A */
            public int m146992A() {
                return this.f135173m.size();
            }

            /* renamed from: C */
            public Type m146994C() {
                return this.f135171k;
            }

            /* renamed from: D */
            public Type m146995D() {
                return this.f135168h;
            }

            /* renamed from: E */
            public ValueParameter m146996E() {
                return this.f135175o;
            }

            /* renamed from: F */
            public TypeParameter m146997F(int i11) {
                return this.f135170j.get(i11);
            }

            /* renamed from: G */
            public int m146998G() {
                return this.f135170j.size();
            }

            /* renamed from: H */
            public boolean m146999H() {
                return (this.f135164d & 4) == 4;
            }

            /* renamed from: I */
            public boolean m147000I() {
                return (this.f135164d & 64) == 64;
            }

            /* renamed from: J */
            public boolean m147001J() {
                return (this.f135164d & 8) == 8;
            }

            /* renamed from: K */
            public boolean m147002K() {
                return (this.f135164d & 1024) == 1024;
            }

            /* renamed from: O */
            public C36159b m147005O(Type type) {
                if ((this.f135164d & 64) != 64 || this.f135171k == Type.getDefaultInstance()) {
                    this.f135171k = type;
                } else {
                    this.f135171k = Type.newBuilder(this.f135171k).mo146712g(type).m147100s();
                }
                this.f135164d |= 64;
                return this;
            }

            /* renamed from: P */
            public C36159b m147006P(Type type) {
                if ((this.f135164d & 8) != 8 || this.f135168h == Type.getDefaultInstance()) {
                    this.f135168h = type;
                } else {
                    this.f135168h = Type.newBuilder(this.f135168h).mo146712g(type).m147100s();
                }
                this.f135164d |= 8;
                return this;
            }

            /* renamed from: Q */
            public C36159b m147007Q(ValueParameter valueParameter) {
                if ((this.f135164d & 1024) != 1024 || this.f135175o == ValueParameter.getDefaultInstance()) {
                    this.f135175o = valueParameter;
                } else {
                    this.f135175o = ValueParameter.newBuilder(this.f135175o).mo146712g(valueParameter).m147183s();
                }
                this.f135164d |= 1024;
                return this;
            }

            /* renamed from: R */
            public C36159b m147008R(int i11) {
                this.f135164d |= 1;
                this.f135165e = i11;
                return this;
            }

            /* renamed from: S */
            public C36159b m147009S(int i11) {
                this.f135164d |= 2048;
                this.f135176p = i11;
                return this;
            }

            /* renamed from: T */
            public C36159b m147010T(int i11) {
                this.f135164d |= 4;
                this.f135167g = i11;
                return this;
            }

            /* renamed from: U */
            public C36159b m147011U(int i11) {
                this.f135164d |= 2;
                this.f135166f = i11;
                return this;
            }

            /* renamed from: V */
            public C36159b m147012V(int i11) {
                this.f135164d |= 128;
                this.f135172l = i11;
                return this;
            }

            /* renamed from: W */
            public C36159b m147013W(int i11) {
                this.f135164d |= 16;
                this.f135169i = i11;
                return this;
            }

            /* renamed from: X */
            public C36159b m147014X(int i11) {
                this.f135164d |= 4096;
                this.f135177q = i11;
                return this;
            }

            /* renamed from: s */
            public Property m147016s() {
                Property property = new Property(this);
                int i11 = this.f135164d;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                property.flags_ = this.f135165e;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                property.oldFlags_ = this.f135166f;
                if ((i11 & 4) == 4) {
                    i12 |= 4;
                }
                property.name_ = this.f135167g;
                if ((i11 & 8) == 8) {
                    i12 |= 8;
                }
                property.returnType_ = this.f135168h;
                if ((i11 & 16) == 16) {
                    i12 |= 16;
                }
                property.returnTypeId_ = this.f135169i;
                if ((this.f135164d & 32) == 32) {
                    this.f135170j = Collections.unmodifiableList(this.f135170j);
                    this.f135164d &= -33;
                }
                property.typeParameter_ = this.f135170j;
                if ((i11 & 64) == 64) {
                    i12 |= 32;
                }
                property.receiverType_ = this.f135171k;
                if ((i11 & 128) == 128) {
                    i12 |= 64;
                }
                property.receiverTypeId_ = this.f135172l;
                if ((this.f135164d & 256) == 256) {
                    this.f135173m = Collections.unmodifiableList(this.f135173m);
                    this.f135164d &= -257;
                }
                property.contextReceiverType_ = this.f135173m;
                if ((this.f135164d & 512) == 512) {
                    this.f135174n = Collections.unmodifiableList(this.f135174n);
                    this.f135164d &= -513;
                }
                property.contextReceiverTypeId_ = this.f135174n;
                if ((i11 & 1024) == 1024) {
                    i12 |= 128;
                }
                property.setterValueParameter_ = this.f135175o;
                if ((i11 & 2048) == 2048) {
                    i12 |= 256;
                }
                property.getterFlags_ = this.f135176p;
                if ((i11 & 4096) == 4096) {
                    i12 |= 512;
                }
                property.setterFlags_ = this.f135177q;
                if ((this.f135164d & 8192) == 8192) {
                    this.f135178r = Collections.unmodifiableList(this.f135178r);
                    this.f135164d &= -8193;
                }
                property.versionRequirement_ = this.f135178r;
                property.bitField0_ = i12;
                return property;
            }

            /* renamed from: z */
            public Type m147018z(int i11) {
                return this.f135173m.get(i11);
            }

            public C36159b() {
                List list = Collections.EMPTY_LIST;
                this.f135170j = list;
                this.f135171k = Type.getDefaultInstance();
                this.f135173m = list;
                this.f135174n = list;
                this.f135175o = ValueParameter.getDefaultInstance();
                this.f135178r = list;
                m146985L();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public Property getDefaultInstanceForType() {
                return Property.getDefaultInstance();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: M, reason: merged with bridge method [inline-methods] */
            public C36159b mo146712g(Property property) {
                if (property == Property.getDefaultInstance()) {
                    return this;
                }
                if (property.hasFlags()) {
                    m147008R(property.getFlags());
                }
                if (property.hasOldFlags()) {
                    m147011U(property.getOldFlags());
                }
                if (property.hasName()) {
                    m147010T(property.getName());
                }
                if (property.hasReturnType()) {
                    m147006P(property.getReturnType());
                }
                if (property.hasReturnTypeId()) {
                    m147013W(property.getReturnTypeId());
                }
                if (!property.typeParameter_.isEmpty()) {
                    if (this.f135170j.isEmpty()) {
                        this.f135170j = property.typeParameter_;
                        this.f135164d &= -33;
                    } else {
                        m146990x();
                        this.f135170j.addAll(property.typeParameter_);
                    }
                }
                if (property.hasReceiverType()) {
                    m147005O(property.getReceiverType());
                }
                if (property.hasReceiverTypeId()) {
                    m147012V(property.getReceiverTypeId());
                }
                if (!property.contextReceiverType_.isEmpty()) {
                    if (this.f135173m.isEmpty()) {
                        this.f135173m = property.contextReceiverType_;
                        this.f135164d &= -257;
                    } else {
                        m146989w();
                        this.f135173m.addAll(property.contextReceiverType_);
                    }
                }
                if (!property.contextReceiverTypeId_.isEmpty()) {
                    if (this.f135174n.isEmpty()) {
                        this.f135174n = property.contextReceiverTypeId_;
                        this.f135164d &= -513;
                    } else {
                        m146988v();
                        this.f135174n.addAll(property.contextReceiverTypeId_);
                    }
                }
                if (property.hasSetterValueParameter()) {
                    m147007Q(property.getSetterValueParameter());
                }
                if (property.hasGetterFlags()) {
                    m147009S(property.getGetterFlags());
                }
                if (property.hasSetterFlags()) {
                    m147014X(property.getSetterFlags());
                }
                if (!property.versionRequirement_.isEmpty()) {
                    if (this.f135178r.isEmpty()) {
                        this.f135178r = property.versionRequirement_;
                        this.f135164d &= -8193;
                    } else {
                        m146991y();
                        this.f135178r.addAll(property.versionRequirement_);
                    }
                }
                m147465p(property);
                m147460j(m147459f().m147508c(property.unknownFields));
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                if (!m146999H()) {
                    return false;
                }
                if (m147001J() && !m146995D().isInitialized()) {
                    return false;
                }
                for (int i11 = 0; i11 < m146998G(); i11++) {
                    if (!m146997F(i11).isInitialized()) {
                        return false;
                    }
                }
                if (m147000I() && !m146994C().isInitialized()) {
                    return false;
                }
                for (int i12 = 0; i12 < m146992A(); i12++) {
                    if (!m147018z(i12).isInitialized()) {
                        return false;
                    }
                }
                if ((m147002K() && !m146996E().isInitialized()) || !m147464o()) {
                    return false;
                }
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public Property build() {
                Property propertyM147016s = m147016s();
                if (propertyM147016s.isInitialized()) {
                    return propertyM147016s;
                }
                throw AbstractC36223a.a.m147482c(propertyM147016s);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36214c
            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            public C36159b mo146800m() {
                return m146987u().mo146712g(m147016s());
            }

            /* renamed from: L */
            private void m146985L() {
            }
        }

        public static C36159b newBuilder() {
            return C36159b.m146987u();
        }

        static {
            Property property = new Property(true);
            defaultInstance = property;
            property.initFields();
        }

        public static Property getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.flags_ = 518;
            this.oldFlags_ = 2054;
            this.name_ = 0;
            this.returnType_ = Type.getDefaultInstance();
            this.returnTypeId_ = 0;
            List list = Collections.EMPTY_LIST;
            this.typeParameter_ = list;
            this.receiverType_ = Type.getDefaultInstance();
            this.receiverTypeId_ = 0;
            this.contextReceiverType_ = list;
            this.contextReceiverTypeId_ = list;
            this.setterValueParameter_ = ValueParameter.getDefaultInstance();
            this.getterFlags_ = 0;
            this.setterFlags_ = 0;
            this.versionRequirement_ = list;
        }

        public static C36159b newBuilder(Property property) {
            return newBuilder().mo146712g(property);
        }

        public Type getContextReceiverType(int i11) {
            return this.contextReceiverType_.get(i11);
        }

        public int getContextReceiverTypeCount() {
            return this.contextReceiverType_.size();
        }

        public List<Integer> getContextReceiverTypeIdList() {
            return this.contextReceiverTypeId_;
        }

        public List<Type> getContextReceiverTypeList() {
            return this.contextReceiverType_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public Property getDefaultInstanceForType() {
            return defaultInstance;
        }

        public int getFlags() {
            return this.flags_;
        }

        public int getGetterFlags() {
            return this.getterFlags_;
        }

        public int getName() {
            return this.name_;
        }

        public int getOldFlags() {
            return this.oldFlags_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<Property> getParserForType() {
            return PARSER;
        }

        public Type getReceiverType() {
            return this.receiverType_;
        }

        public int getReceiverTypeId() {
            return this.receiverTypeId_;
        }

        public Type getReturnType() {
            return this.returnType_;
        }

        public int getReturnTypeId() {
            return this.returnTypeId_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147403o = (this.bitField0_ & 2) == 2 ? CodedOutputStream.m147403o(1, this.oldFlags_) : 0;
            if ((this.bitField0_ & 4) == 4) {
                iM147403o += CodedOutputStream.m147403o(2, this.name_);
            }
            if ((this.bitField0_ & 8) == 8) {
                iM147403o += CodedOutputStream.m147407s(3, this.returnType_);
            }
            for (int i12 = 0; i12 < this.typeParameter_.size(); i12++) {
                iM147403o += CodedOutputStream.m147407s(4, this.typeParameter_.get(i12));
            }
            if ((this.bitField0_ & 32) == 32) {
                iM147403o += CodedOutputStream.m147407s(5, this.receiverType_);
            }
            if ((this.bitField0_ & 128) == 128) {
                iM147403o += CodedOutputStream.m147407s(6, this.setterValueParameter_);
            }
            if ((this.bitField0_ & 256) == 256) {
                iM147403o += CodedOutputStream.m147403o(7, this.getterFlags_);
            }
            if ((this.bitField0_ & 512) == 512) {
                iM147403o += CodedOutputStream.m147403o(8, this.setterFlags_);
            }
            if ((this.bitField0_ & 16) == 16) {
                iM147403o += CodedOutputStream.m147403o(9, this.returnTypeId_);
            }
            if ((this.bitField0_ & 64) == 64) {
                iM147403o += CodedOutputStream.m147403o(10, this.receiverTypeId_);
            }
            if ((this.bitField0_ & 1) == 1) {
                iM147403o += CodedOutputStream.m147403o(11, this.flags_);
            }
            for (int i13 = 0; i13 < this.contextReceiverType_.size(); i13++) {
                iM147403o += CodedOutputStream.m147407s(12, this.contextReceiverType_.get(i13));
            }
            int iM147404p = 0;
            for (int i14 = 0; i14 < this.contextReceiverTypeId_.size(); i14++) {
                iM147404p += CodedOutputStream.m147404p(this.contextReceiverTypeId_.get(i14).intValue());
            }
            int iM147404p2 = iM147403o + iM147404p;
            if (!getContextReceiverTypeIdList().isEmpty()) {
                iM147404p2 = iM147404p2 + 1 + CodedOutputStream.m147404p(iM147404p);
            }
            this.contextReceiverTypeIdMemoizedSerializedSize = iM147404p;
            int iM147404p3 = 0;
            for (int i15 = 0; i15 < this.versionRequirement_.size(); i15++) {
                iM147404p3 += CodedOutputStream.m147404p(this.versionRequirement_.get(i15).intValue());
            }
            int size = iM147404p2 + iM147404p3 + (getVersionRequirementList().size() * 2) + extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = size;
            return size;
        }

        public int getSetterFlags() {
            return this.setterFlags_;
        }

        public ValueParameter getSetterValueParameter() {
            return this.setterValueParameter_;
        }

        public TypeParameter getTypeParameter(int i11) {
            return this.typeParameter_.get(i11);
        }

        public int getTypeParameterCount() {
            return this.typeParameter_.size();
        }

        public List<TypeParameter> getTypeParameterList() {
            return this.typeParameter_;
        }

        public List<Integer> getVersionRequirementList() {
            return this.versionRequirement_;
        }

        public boolean hasFlags() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasGetterFlags() {
            return (this.bitField0_ & 256) == 256;
        }

        public boolean hasName() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasOldFlags() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasReceiverType() {
            return (this.bitField0_ & 32) == 32;
        }

        public boolean hasReceiverTypeId() {
            return (this.bitField0_ & 64) == 64;
        }

        public boolean hasReturnType() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasReturnTypeId() {
            return (this.bitField0_ & 16) == 16;
        }

        public boolean hasSetterFlags() {
            return (this.bitField0_ & 512) == 512;
        }

        public boolean hasSetterValueParameter() {
            return (this.bitField0_ & 128) == 128;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            if (!hasName()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (hasReturnType() && !getReturnType().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            for (int i11 = 0; i11 < getTypeParameterCount(); i11++) {
                if (!getTypeParameter(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (hasReceiverType() && !getReceiverType().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            for (int i12 = 0; i12 < getContextReceiverTypeCount(); i12++) {
                if (!getContextReceiverType(i12).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (hasSetterValueParameter() && !getSetterValueParameter().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (extensionsAreInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36159b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36159b toBuilder() {
            return newBuilder(this);
        }

        private Property(GeneratedMessageLite.AbstractC36214c<Property, ?> abstractC36214c) {
            super(abstractC36214c);
            this.contextReceiverTypeIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36214c.m147459f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.C36211a c36211aNewExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.m147432a0(1, this.oldFlags_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.m147432a0(2, this.name_);
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.m147435d0(3, this.returnType_);
            }
            for (int i11 = 0; i11 < this.typeParameter_.size(); i11++) {
                codedOutputStream.m147435d0(4, this.typeParameter_.get(i11));
            }
            if ((this.bitField0_ & 32) == 32) {
                codedOutputStream.m147435d0(5, this.receiverType_);
            }
            if ((this.bitField0_ & 128) == 128) {
                codedOutputStream.m147435d0(6, this.setterValueParameter_);
            }
            if ((this.bitField0_ & 256) == 256) {
                codedOutputStream.m147432a0(7, this.getterFlags_);
            }
            if ((this.bitField0_ & 512) == 512) {
                codedOutputStream.m147432a0(8, this.setterFlags_);
            }
            if ((this.bitField0_ & 16) == 16) {
                codedOutputStream.m147432a0(9, this.returnTypeId_);
            }
            if ((this.bitField0_ & 64) == 64) {
                codedOutputStream.m147432a0(10, this.receiverTypeId_);
            }
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.m147432a0(11, this.flags_);
            }
            for (int i12 = 0; i12 < this.contextReceiverType_.size(); i12++) {
                codedOutputStream.m147435d0(12, this.contextReceiverType_.get(i12));
            }
            if (getContextReceiverTypeIdList().size() > 0) {
                codedOutputStream.m147446o0(106);
                codedOutputStream.m147446o0(this.contextReceiverTypeIdMemoizedSerializedSize);
            }
            for (int i13 = 0; i13 < this.contextReceiverTypeId_.size(); i13++) {
                codedOutputStream.m147433b0(this.contextReceiverTypeId_.get(i13).intValue());
            }
            for (int i14 = 0; i14 < this.versionRequirement_.size(); i14++) {
                codedOutputStream.m147432a0(31, this.versionRequirement_.get(i14).intValue());
            }
            c36211aNewExtensionWriter.m147458a(19000, codedOutputStream);
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private Property(boolean z11) {
            this.contextReceiverTypeIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
        private Property(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            this.contextReceiverTypeIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            int i11 = 0;
            while (true) {
                ?? unknownField = 256;
                if (!z11) {
                    try {
                        try {
                            int iM147539K = c36227e.m147539K();
                            switch (iM147539K) {
                                case 0:
                                    z11 = true;
                                case 8:
                                    this.bitField0_ |= 2;
                                    this.oldFlags_ = c36227e.m147563s();
                                case 16:
                                    this.bitField0_ |= 4;
                                    this.name_ = c36227e.m147563s();
                                case 26:
                                    Type.C36171b builder = (this.bitField0_ & 8) == 8 ? this.returnType_.toBuilder() : null;
                                    Type type = (Type) c36227e.m147565u(Type.PARSER, c36228f);
                                    this.returnType_ = type;
                                    if (builder != null) {
                                        builder.mo146712g(type);
                                        this.returnType_ = builder.m147100s();
                                    }
                                    this.bitField0_ |= 8;
                                case 34:
                                    if ((i11 & 32) != 32) {
                                        this.typeParameter_ = new ArrayList();
                                        i11 |= 32;
                                    }
                                    this.typeParameter_.add(c36227e.m147565u(TypeParameter.PARSER, c36228f));
                                case 42:
                                    Type.C36171b builder2 = (this.bitField0_ & 32) == 32 ? this.receiverType_.toBuilder() : null;
                                    Type type2 = (Type) c36227e.m147565u(Type.PARSER, c36228f);
                                    this.receiverType_ = type2;
                                    if (builder2 != null) {
                                        builder2.mo146712g(type2);
                                        this.receiverType_ = builder2.m147100s();
                                    }
                                    this.bitField0_ |= 32;
                                case 50:
                                    ValueParameter.C36180b builder3 = (this.bitField0_ & 128) == 128 ? this.setterValueParameter_.toBuilder() : null;
                                    ValueParameter valueParameter = (ValueParameter) c36227e.m147565u(ValueParameter.PARSER, c36228f);
                                    this.setterValueParameter_ = valueParameter;
                                    if (builder3 != null) {
                                        builder3.mo146712g(valueParameter);
                                        this.setterValueParameter_ = builder3.m147183s();
                                    }
                                    this.bitField0_ |= 128;
                                case 56:
                                    this.bitField0_ |= 256;
                                    this.getterFlags_ = c36227e.m147563s();
                                case 64:
                                    this.bitField0_ |= 512;
                                    this.setterFlags_ = c36227e.m147563s();
                                case 72:
                                    this.bitField0_ |= 16;
                                    this.returnTypeId_ = c36227e.m147563s();
                                case 80:
                                    this.bitField0_ |= 64;
                                    this.receiverTypeId_ = c36227e.m147563s();
                                case 88:
                                    this.bitField0_ |= 1;
                                    this.flags_ = c36227e.m147563s();
                                case 98:
                                    if ((i11 & 256) != 256) {
                                        this.contextReceiverType_ = new ArrayList();
                                        i11 |= 256;
                                    }
                                    this.contextReceiverType_.add(c36227e.m147565u(Type.PARSER, c36228f));
                                case 104:
                                    if ((i11 & 512) != 512) {
                                        this.contextReceiverTypeId_ = new ArrayList();
                                        i11 |= 512;
                                    }
                                    this.contextReceiverTypeId_.add(Integer.valueOf(c36227e.m147563s()));
                                case 106:
                                    int iM147554j = c36227e.m147554j(c36227e.m147530A());
                                    if ((i11 & 512) != 512 && c36227e.m147551e() > 0) {
                                        this.contextReceiverTypeId_ = new ArrayList();
                                        i11 |= 512;
                                    }
                                    while (c36227e.m147551e() > 0) {
                                        this.contextReceiverTypeId_.add(Integer.valueOf(c36227e.m147563s()));
                                    }
                                    c36227e.m147553i(iM147554j);
                                    break;
                                case C32365n.f125066m /* 248 */:
                                    if ((i11 & 8192) != 8192) {
                                        this.versionRequirement_ = new ArrayList();
                                        i11 |= 8192;
                                    }
                                    this.versionRequirement_.add(Integer.valueOf(c36227e.m147563s()));
                                case 250:
                                    int iM147554j2 = c36227e.m147554j(c36227e.m147530A());
                                    if ((i11 & 8192) != 8192 && c36227e.m147551e() > 0) {
                                        this.versionRequirement_ = new ArrayList();
                                        i11 |= 8192;
                                    }
                                    while (c36227e.m147551e() > 0) {
                                        this.versionRequirement_.add(Integer.valueOf(c36227e.m147563s()));
                                    }
                                    c36227e.m147553i(iM147554j2);
                                    break;
                                default:
                                    unknownField = parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K);
                                    if (unknownField == 0) {
                                        z11 = true;
                                    }
                            }
                        } catch (InvalidProtocolBufferException e11) {
                            throw e11.setUnfinishedMessage(this);
                        } catch (IOException e12) {
                            throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                        }
                    } catch (Throwable th2) {
                        if ((i11 & 32) == 32) {
                            this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                        }
                        if ((i11 & 256) == unknownField) {
                            this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
                        }
                        if ((i11 & 512) == 512) {
                            this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
                        }
                        if ((i11 & 8192) == 8192) {
                            this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                        }
                        try {
                            codedOutputStreamM147388J.m147415I();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.unknownFields = bVarM147505s.m147524i();
                            throw th3;
                        }
                        this.unknownFields = bVarM147505s.m147524i();
                        makeExtensionsImmutable();
                        throw th2;
                    }
                } else {
                    if ((i11 & 32) == 32) {
                        this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                    }
                    if ((i11 & 256) == 256) {
                        this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
                    }
                    if ((i11 & 512) == 512) {
                        this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
                    }
                    if ((i11 & 8192) == 8192) {
                        this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                    }
                    try {
                        codedOutputStreamM147388J.m147415I();
                    } catch (IOException unused2) {
                    } catch (Throwable th4) {
                        this.unknownFields = bVarM147505s.m147524i();
                        throw th4;
                    }
                    this.unknownFields = bVarM147505s.m147524i();
                    makeExtensionsImmutable();
                    return;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class QualifiedNameTable extends GeneratedMessageLite implements InterfaceC33857o {
        public static InterfaceC36238p<QualifiedNameTable> PARSER = new C36163a();
        private static final QualifiedNameTable defaultInstance;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private List<QualifiedName> qualifiedName_;
        private final AbstractC36226d unknownFields;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class QualifiedName extends GeneratedMessageLite implements InterfaceC33856n {
            public static InterfaceC36238p<QualifiedName> PARSER = new C36161a();
            private static final QualifiedName defaultInstance;
            private int bitField0_;
            private Kind kind_;
            private byte memoizedIsInitialized;
            private int memoizedSerializedSize;
            private int parentQualifiedName_;
            private int shortName_;
            private final AbstractC36226d unknownFields;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            public enum Kind implements C36230h.a {
                CLASS(0, 0),
                PACKAGE(1, 1),
                LOCAL(2, 2);

                private static C36230h.b<Kind> internalValueMap = new C36160a();
                private final int value;

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable$QualifiedName$Kind$a */
                public static class C36160a implements C36230h.b<Kind> {
                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.b
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public Kind mo146694a(int i11) {
                        return Kind.valueOf(i11);
                    }
                }

                public static Kind valueOf(int i11) {
                    if (i11 == 0) {
                        return CLASS;
                    }
                    if (i11 == 1) {
                        return PACKAGE;
                    }
                    if (i11 != 2) {
                        return null;
                    }
                    return LOCAL;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.a
                public final int getNumber() {
                    return this.value;
                }

                Kind(int i11, int i12) {
                    this.value = i12;
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable$QualifiedName$a */
            public static class C36161a extends AbstractC36224b<QualifiedName> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
                /* renamed from: m, reason: merged with bridge method [inline-methods] */
                public QualifiedName mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                    return new QualifiedName(c36227e, c36228f);
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable$QualifiedName$b */
            public static final class C36162b extends GeneratedMessageLite.AbstractC36213b<QualifiedName, C36162b> implements InterfaceC33856n {

                /* renamed from: b */
                public int f135179b;

                /* renamed from: d */
                public int f135181d;

                /* renamed from: c */
                public int f135180c = -1;

                /* renamed from: e */
                public Kind f135182e = Kind.PACKAGE;

                /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
                /* renamed from: t, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public C36162b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                    QualifiedName qualifiedName = null;
                    try {
                        try {
                            QualifiedName qualifiedNameMo146696d = QualifiedName.PARSER.mo146696d(c36227e, c36228f);
                            if (qualifiedNameMo146696d != null) {
                                mo146712g(qualifiedNameMo146696d);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e11) {
                            QualifiedName qualifiedName2 = (QualifiedName) e11.getUnfinishedMessage();
                            try {
                                throw e11;
                            } catch (Throwable th2) {
                                th = th2;
                                qualifiedName = qualifiedName2;
                                if (qualifiedName != null) {
                                    mo146712g(qualifiedName);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (qualifiedName != null) {
                        }
                        throw th;
                    }
                }

                /* renamed from: o */
                public static C36162b m147022o() {
                    return new C36162b();
                }

                /* renamed from: m */
                public QualifiedName m147025m() {
                    QualifiedName qualifiedName = new QualifiedName(this);
                    int i11 = this.f135179b;
                    int i12 = (i11 & 1) != 1 ? 0 : 1;
                    qualifiedName.parentQualifiedName_ = this.f135180c;
                    if ((i11 & 2) == 2) {
                        i12 |= 2;
                    }
                    qualifiedName.shortName_ = this.f135181d;
                    if ((i11 & 4) == 4) {
                        i12 |= 4;
                    }
                    qualifiedName.kind_ = this.f135182e;
                    qualifiedName.bitField0_ = i12;
                    return qualifiedName;
                }

                /* renamed from: q */
                public boolean m147028q() {
                    return (this.f135179b & 2) == 2;
                }

                /* renamed from: v */
                public C36162b m147032v(int i11) {
                    this.f135179b |= 1;
                    this.f135180c = i11;
                    return this;
                }

                /* renamed from: w */
                public C36162b m147033w(int i11) {
                    this.f135179b |= 2;
                    this.f135181d = i11;
                    return this;
                }

                public C36162b() {
                    m147023r();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
                public final boolean isInitialized() {
                    if (!m147028q()) {
                        return false;
                    }
                    return true;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
                /* renamed from: l, reason: merged with bridge method [inline-methods] */
                public QualifiedName build() {
                    QualifiedName qualifiedNameM147025m = m147025m();
                    if (qualifiedNameM147025m.isInitialized()) {
                        return qualifiedNameM147025m;
                    }
                    throw AbstractC36223a.a.m147482c(qualifiedNameM147025m);
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
                /* renamed from: n, reason: merged with bridge method [inline-methods] */
                public C36162b mo146800m() {
                    return m147022o().mo146712g(m147025m());
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
                /* renamed from: p, reason: merged with bridge method [inline-methods] */
                public QualifiedName getDefaultInstanceForType() {
                    return QualifiedName.getDefaultInstance();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
                /* renamed from: s, reason: merged with bridge method [inline-methods] */
                public C36162b mo146712g(QualifiedName qualifiedName) {
                    if (qualifiedName == QualifiedName.getDefaultInstance()) {
                        return this;
                    }
                    if (qualifiedName.hasParentQualifiedName()) {
                        m147032v(qualifiedName.getParentQualifiedName());
                    }
                    if (qualifiedName.hasShortName()) {
                        m147033w(qualifiedName.getShortName());
                    }
                    if (qualifiedName.hasKind()) {
                        m147031u(qualifiedName.getKind());
                    }
                    m147460j(m147459f().m147508c(qualifiedName.unknownFields));
                    return this;
                }

                /* renamed from: u */
                public C36162b m147031u(Kind kind) {
                    kind.getClass();
                    this.f135179b |= 4;
                    this.f135182e = kind;
                    return this;
                }

                /* renamed from: r */
                private void m147023r() {
                }
            }

            private void initFields() {
                this.parentQualifiedName_ = -1;
                this.shortName_ = 0;
                this.kind_ = Kind.PACKAGE;
            }

            public static C36162b newBuilder() {
                return C36162b.m147022o();
            }

            static {
                QualifiedName qualifiedName = new QualifiedName(true);
                defaultInstance = qualifiedName;
                qualifiedName.initFields();
            }

            public static QualifiedName getDefaultInstance() {
                return defaultInstance;
            }

            public static C36162b newBuilder(QualifiedName qualifiedName) {
                return newBuilder().mo146712g(qualifiedName);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public QualifiedName getDefaultInstanceForType() {
                return defaultInstance;
            }

            public Kind getKind() {
                return this.kind_;
            }

            public int getParentQualifiedName() {
                return this.parentQualifiedName_;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
            public InterfaceC36238p<QualifiedName> getParserForType() {
                return PARSER;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
            public int getSerializedSize() {
                int i11 = this.memoizedSerializedSize;
                if (i11 != -1) {
                    return i11;
                }
                int iM147403o = (this.bitField0_ & 1) == 1 ? CodedOutputStream.m147403o(1, this.parentQualifiedName_) : 0;
                if ((this.bitField0_ & 2) == 2) {
                    iM147403o += CodedOutputStream.m147403o(2, this.shortName_);
                }
                if ((this.bitField0_ & 4) == 4) {
                    iM147403o += CodedOutputStream.m147396h(3, this.kind_.getNumber());
                }
                int size = iM147403o + this.unknownFields.size();
                this.memoizedSerializedSize = size;
                return size;
            }

            public int getShortName() {
                return this.shortName_;
            }

            public boolean hasKind() {
                return (this.bitField0_ & 4) == 4;
            }

            public boolean hasParentQualifiedName() {
                return (this.bitField0_ & 1) == 1;
            }

            public boolean hasShortName() {
                return (this.bitField0_ & 2) == 2;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                byte b11 = this.memoizedIsInitialized;
                if (b11 == 1) {
                    return true;
                }
                if (b11 == 0) {
                    return false;
                }
                if (hasShortName()) {
                    this.memoizedIsInitialized = (byte) 1;
                    return true;
                }
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
            public C36162b newBuilderForType() {
                return newBuilder();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
            public C36162b toBuilder() {
                return newBuilder(this);
            }

            private QualifiedName(GeneratedMessageLite.AbstractC36213b abstractC36213b) {
                super(abstractC36213b);
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = abstractC36213b.m147459f();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                getSerializedSize();
                if ((this.bitField0_ & 1) == 1) {
                    codedOutputStream.m147432a0(1, this.parentQualifiedName_);
                }
                if ((this.bitField0_ & 2) == 2) {
                    codedOutputStream.m147432a0(2, this.shortName_);
                }
                if ((this.bitField0_ & 4) == 4) {
                    codedOutputStream.m147424S(3, this.kind_.getNumber());
                }
                codedOutputStream.m147440i0(this.unknownFields);
            }

            private QualifiedName(boolean z11) {
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = AbstractC36226d.f135442a;
            }

            private QualifiedName(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                initFields();
                AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
                CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
                boolean z11 = false;
                while (!z11) {
                    try {
                        try {
                            try {
                                int iM147539K = c36227e.m147539K();
                                if (iM147539K != 0) {
                                    if (iM147539K == 8) {
                                        this.bitField0_ |= 1;
                                        this.parentQualifiedName_ = c36227e.m147563s();
                                    } else if (iM147539K == 16) {
                                        this.bitField0_ |= 2;
                                        this.shortName_ = c36227e.m147563s();
                                    } else if (iM147539K != 24) {
                                        if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                        }
                                    } else {
                                        int iM147558n = c36227e.m147558n();
                                        Kind kindValueOf = Kind.valueOf(iM147558n);
                                        if (kindValueOf == null) {
                                            codedOutputStreamM147388J.m147446o0(iM147539K);
                                            codedOutputStreamM147388J.m147446o0(iM147558n);
                                        } else {
                                            this.bitField0_ |= 4;
                                            this.kind_ = kindValueOf;
                                        }
                                    }
                                }
                                z11 = true;
                            } catch (InvalidProtocolBufferException e11) {
                                throw e11.setUnfinishedMessage(this);
                            }
                        } catch (IOException e12) {
                            throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                        }
                    } catch (Throwable th2) {
                        try {
                            codedOutputStreamM147388J.m147415I();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.unknownFields = bVarM147505s.m147524i();
                            throw th3;
                        }
                        this.unknownFields = bVarM147505s.m147524i();
                        makeExtensionsImmutable();
                        throw th2;
                    }
                }
                try {
                    codedOutputStreamM147388J.m147415I();
                } catch (IOException unused2) {
                } catch (Throwable th4) {
                    this.unknownFields = bVarM147505s.m147524i();
                    throw th4;
                }
                this.unknownFields = bVarM147505s.m147524i();
                makeExtensionsImmutable();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable$a */
        public static class C36163a extends AbstractC36224b<QualifiedNameTable> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public QualifiedNameTable mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new QualifiedNameTable(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable$b */
        public static final class C36164b extends GeneratedMessageLite.AbstractC36213b<QualifiedNameTable, C36164b> implements InterfaceC33857o {

            /* renamed from: b */
            public int f135183b;

            /* renamed from: c */
            public List<QualifiedName> f135184c = Collections.EMPTY_LIST;

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                for (int i11 = 0; i11 < m147044s(); i11++) {
                    if (!m147043r(i11).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: v, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36164b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                QualifiedNameTable qualifiedNameTable = null;
                try {
                    try {
                        QualifiedNameTable qualifiedNameTableMo146696d = QualifiedNameTable.PARSER.mo146696d(c36227e, c36228f);
                        if (qualifiedNameTableMo146696d != null) {
                            mo146712g(qualifiedNameTableMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        QualifiedNameTable qualifiedNameTable2 = (QualifiedNameTable) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            qualifiedNameTable = qualifiedNameTable2;
                            if (qualifiedNameTable != null) {
                                mo146712g(qualifiedNameTable);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (qualifiedNameTable != null) {
                    }
                    throw th;
                }
            }

            /* renamed from: o */
            public static C36164b m147036o() {
                return new C36164b();
            }

            /* renamed from: m */
            public QualifiedNameTable m147039m() {
                QualifiedNameTable qualifiedNameTable = new QualifiedNameTable(this);
                if ((this.f135183b & 1) == 1) {
                    this.f135184c = Collections.unmodifiableList(this.f135184c);
                    this.f135183b &= -2;
                }
                qualifiedNameTable.qualifiedName_ = this.f135184c;
                return qualifiedNameTable;
            }

            /* renamed from: p */
            public final void m147041p() {
                if ((this.f135183b & 1) != 1) {
                    this.f135184c = new ArrayList(this.f135184c);
                    this.f135183b |= 1;
                }
            }

            /* renamed from: r */
            public QualifiedName m147043r(int i11) {
                return this.f135184c.get(i11);
            }

            /* renamed from: s */
            public int m147044s() {
                return this.f135184c.size();
            }

            public C36164b() {
                m147037t();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: l, reason: merged with bridge method [inline-methods] */
            public QualifiedNameTable build() {
                QualifiedNameTable qualifiedNameTableM147039m = m147039m();
                if (qualifiedNameTableM147039m.isInitialized()) {
                    return qualifiedNameTableM147039m;
                }
                throw AbstractC36223a.a.m147482c(qualifiedNameTableM147039m);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: n, reason: merged with bridge method [inline-methods] */
            public C36164b mo146800m() {
                return m147036o().mo146712g(m147039m());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: q, reason: merged with bridge method [inline-methods] */
            public QualifiedNameTable getDefaultInstanceForType() {
                return QualifiedNameTable.getDefaultInstance();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: u, reason: merged with bridge method [inline-methods] */
            public C36164b mo146712g(QualifiedNameTable qualifiedNameTable) {
                if (qualifiedNameTable == QualifiedNameTable.getDefaultInstance()) {
                    return this;
                }
                if (!qualifiedNameTable.qualifiedName_.isEmpty()) {
                    if (this.f135184c.isEmpty()) {
                        this.f135184c = qualifiedNameTable.qualifiedName_;
                        this.f135183b &= -2;
                    } else {
                        m147041p();
                        this.f135184c.addAll(qualifiedNameTable.qualifiedName_);
                    }
                }
                m147460j(m147459f().m147508c(qualifiedNameTable.unknownFields));
                return this;
            }

            /* renamed from: t */
            private void m147037t() {
            }
        }

        public static C36164b newBuilder() {
            return C36164b.m147036o();
        }

        static {
            QualifiedNameTable qualifiedNameTable = new QualifiedNameTable(true);
            defaultInstance = qualifiedNameTable;
            qualifiedNameTable.initFields();
        }

        public static QualifiedNameTable getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.qualifiedName_ = Collections.EMPTY_LIST;
        }

        public static C36164b newBuilder(QualifiedNameTable qualifiedNameTable) {
            return newBuilder().mo146712g(qualifiedNameTable);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public QualifiedNameTable getDefaultInstanceForType() {
            return defaultInstance;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<QualifiedNameTable> getParserForType() {
            return PARSER;
        }

        public QualifiedName getQualifiedName(int i11) {
            return this.qualifiedName_.get(i11);
        }

        public int getQualifiedNameCount() {
            return this.qualifiedName_.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147407s = 0;
            for (int i12 = 0; i12 < this.qualifiedName_.size(); i12++) {
                iM147407s += CodedOutputStream.m147407s(1, this.qualifiedName_.get(i12));
            }
            int size = iM147407s + this.unknownFields.size();
            this.memoizedSerializedSize = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            for (int i11 = 0; i11 < getQualifiedNameCount(); i11++) {
                if (!getQualifiedName(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36164b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36164b toBuilder() {
            return newBuilder(this);
        }

        private QualifiedNameTable(GeneratedMessageLite.AbstractC36213b abstractC36213b) {
            super(abstractC36213b);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36213b.m147459f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            for (int i11 = 0; i11 < this.qualifiedName_.size(); i11++) {
                codedOutputStream.m147435d0(1, this.qualifiedName_.get(i11));
            }
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private QualifiedNameTable(boolean z11) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private QualifiedNameTable(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            boolean z12 = false;
            while (!z11) {
                try {
                    try {
                        try {
                            int iM147539K = c36227e.m147539K();
                            if (iM147539K != 0) {
                                if (iM147539K != 10) {
                                    if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                    }
                                } else {
                                    if (!z12) {
                                        this.qualifiedName_ = new ArrayList();
                                        z12 = true;
                                    }
                                    this.qualifiedName_.add(c36227e.m147565u(QualifiedName.PARSER, c36228f));
                                }
                            }
                            z11 = true;
                        } catch (InvalidProtocolBufferException e11) {
                            throw e11.setUnfinishedMessage(this);
                        }
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    if (z12) {
                        this.qualifiedName_ = Collections.unmodifiableList(this.qualifiedName_);
                    }
                    try {
                        codedOutputStreamM147388J.m147415I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.unknownFields = bVarM147505s.m147524i();
                        throw th3;
                    }
                    this.unknownFields = bVarM147505s.m147524i();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            if (z12) {
                this.qualifiedName_ = Collections.unmodifiableList(this.qualifiedName_);
            }
            try {
                codedOutputStreamM147388J.m147415I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.unknownFields = bVarM147505s.m147524i();
                throw th4;
            }
            this.unknownFields = bVarM147505s.m147524i();
            makeExtensionsImmutable();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class StringTable extends GeneratedMessageLite implements InterfaceC33858p {
        public static InterfaceC36238p<StringTable> PARSER = new C36165a();
        private static final StringTable defaultInstance;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private InterfaceC36234l string_;
        private final AbstractC36226d unknownFields;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$StringTable$a */
        public static class C36165a extends AbstractC36224b<StringTable> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public StringTable mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new StringTable(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$StringTable$b */
        public static final class C36166b extends GeneratedMessageLite.AbstractC36213b<StringTable, C36166b> implements InterfaceC33858p {

            /* renamed from: b */
            public int f135185b;

            /* renamed from: c */
            public InterfaceC36234l f135186c = C36233k.f135484b;

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36166b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                StringTable stringTable = null;
                try {
                    try {
                        StringTable stringTableMo146696d = StringTable.PARSER.mo146696d(c36227e, c36228f);
                        if (stringTableMo146696d != null) {
                            mo146712g(stringTableMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        StringTable stringTable2 = (StringTable) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            stringTable = stringTable2;
                            if (stringTable != null) {
                                mo146712g(stringTable);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (stringTable != null) {
                    }
                    throw th;
                }
            }

            /* renamed from: o */
            public static C36166b m147049o() {
                return new C36166b();
            }

            /* renamed from: m */
            public StringTable m147052m() {
                StringTable stringTable = new StringTable(this);
                if ((this.f135185b & 1) == 1) {
                    this.f135186c = this.f135186c.mo147618p();
                    this.f135185b &= -2;
                }
                stringTable.string_ = this.f135186c;
                return stringTable;
            }

            /* renamed from: p */
            public final void m147054p() {
                if ((this.f135185b & 1) != 1) {
                    this.f135186c = new C36233k(this.f135186c);
                    this.f135185b |= 1;
                }
            }

            public C36166b() {
                m147050r();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: l, reason: merged with bridge method [inline-methods] */
            public StringTable build() {
                StringTable stringTableM147052m = m147052m();
                if (stringTableM147052m.isInitialized()) {
                    return stringTableM147052m;
                }
                throw AbstractC36223a.a.m147482c(stringTableM147052m);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: n, reason: merged with bridge method [inline-methods] */
            public C36166b mo146800m() {
                return m147049o().mo146712g(m147052m());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: q, reason: merged with bridge method [inline-methods] */
            public StringTable getDefaultInstanceForType() {
                return StringTable.getDefaultInstance();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: s, reason: merged with bridge method [inline-methods] */
            public C36166b mo146712g(StringTable stringTable) {
                if (stringTable == StringTable.getDefaultInstance()) {
                    return this;
                }
                if (!stringTable.string_.isEmpty()) {
                    if (this.f135186c.isEmpty()) {
                        this.f135186c = stringTable.string_;
                        this.f135185b &= -2;
                    } else {
                        m147054p();
                        this.f135186c.addAll(stringTable.string_);
                    }
                }
                m147460j(m147459f().m147508c(stringTable.unknownFields));
                return this;
            }

            /* renamed from: r */
            private void m147050r() {
            }
        }

        public static C36166b newBuilder() {
            return C36166b.m147049o();
        }

        static {
            StringTable stringTable = new StringTable(true);
            defaultInstance = stringTable;
            stringTable.initFields();
        }

        public static StringTable getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.string_ = C36233k.f135484b;
        }

        public static C36166b newBuilder(StringTable stringTable) {
            return newBuilder().mo146712g(stringTable);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public StringTable getDefaultInstanceForType() {
            return defaultInstance;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<StringTable> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147393e = 0;
            for (int i12 = 0; i12 < this.string_.size(); i12++) {
                iM147393e += CodedOutputStream.m147393e(this.string_.mo147612D(i12));
            }
            int size = iM147393e + getStringList().size() + this.unknownFields.size();
            this.memoizedSerializedSize = size;
            return size;
        }

        public String getString(int i11) {
            return this.string_.get(i11);
        }

        public InterfaceC36239q getStringList() {
            return this.string_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36166b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36166b toBuilder() {
            return newBuilder(this);
        }

        private StringTable(GeneratedMessageLite.AbstractC36213b abstractC36213b) {
            super(abstractC36213b);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36213b.m147459f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            for (int i11 = 0; i11 < this.string_.size(); i11++) {
                codedOutputStream.m147420O(1, this.string_.mo147612D(i11));
            }
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private StringTable(boolean z11) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        private StringTable(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            boolean z12 = false;
            while (!z11) {
                try {
                    try {
                        try {
                            int iM147539K = c36227e.m147539K();
                            if (iM147539K != 0) {
                                if (iM147539K != 10) {
                                    if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                    }
                                } else {
                                    AbstractC36226d abstractC36226dM147556l = c36227e.m147556l();
                                    if (!z12) {
                                        this.string_ = new C36233k();
                                        z12 = true;
                                    }
                                    this.string_.mo147614c0(abstractC36226dM147556l);
                                }
                            }
                            z11 = true;
                        } catch (InvalidProtocolBufferException e11) {
                            throw e11.setUnfinishedMessage(this);
                        }
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    if (z12) {
                        this.string_ = this.string_.mo147618p();
                    }
                    try {
                        codedOutputStreamM147388J.m147415I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.unknownFields = bVarM147505s.m147524i();
                        throw th3;
                    }
                    this.unknownFields = bVarM147505s.m147524i();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            if (z12) {
                this.string_ = this.string_.mo147618p();
            }
            try {
                codedOutputStreamM147388J.m147415I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.unknownFields = bVarM147505s.m147524i();
                throw th4;
            }
            this.unknownFields = bVarM147505s.m147524i();
            makeExtensionsImmutable();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Type extends GeneratedMessageLite.ExtendableMessage<Type> implements InterfaceC33861s {
        public static InterfaceC36238p<Type> PARSER = new C36170a();
        private static final Type defaultInstance;
        private int abbreviatedTypeId_;
        private Type abbreviatedType_;
        private List<Argument> argument_;
        private int bitField0_;
        private int className_;
        private int flags_;
        private int flexibleTypeCapabilitiesId_;
        private int flexibleUpperBoundId_;
        private Type flexibleUpperBound_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private boolean nullable_;
        private int outerTypeId_;
        private Type outerType_;
        private int typeAliasName_;
        private int typeParameterName_;
        private int typeParameter_;
        private final AbstractC36226d unknownFields;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Argument extends GeneratedMessageLite implements InterfaceC33859q {
            public static InterfaceC36238p<Argument> PARSER = new C36168a();
            private static final Argument defaultInstance;
            private int bitField0_;
            private byte memoizedIsInitialized;
            private int memoizedSerializedSize;
            private Projection projection_;
            private int typeId_;
            private Type type_;
            private final AbstractC36226d unknownFields;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            public enum Projection implements C36230h.a {
                IN(0, 0),
                OUT(1, 1),
                INV(2, 2),
                STAR(3, 3);

                private static C36230h.b<Projection> internalValueMap = new C36167a();
                private final int value;

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type$Argument$Projection$a */
                public static class C36167a implements C36230h.b<Projection> {
                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.b
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public Projection mo146694a(int i11) {
                        return Projection.valueOf(i11);
                    }
                }

                public static Projection valueOf(int i11) {
                    if (i11 == 0) {
                        return IN;
                    }
                    if (i11 == 1) {
                        return OUT;
                    }
                    if (i11 == 2) {
                        return INV;
                    }
                    if (i11 != 3) {
                        return null;
                    }
                    return STAR;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.a
                public final int getNumber() {
                    return this.value;
                }

                Projection(int i11, int i12) {
                    this.value = i12;
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type$Argument$a */
            public static class C36168a extends AbstractC36224b<Argument> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
                /* renamed from: m, reason: merged with bridge method [inline-methods] */
                public Argument mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                    return new Argument(c36227e, c36228f);
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type$Argument$b */
            public static final class C36169b extends GeneratedMessageLite.AbstractC36213b<Argument, C36169b> implements InterfaceC33859q {

                /* renamed from: b */
                public int f135188b;

                /* renamed from: c */
                public Projection f135189c = Projection.INV;

                /* renamed from: d */
                public Type f135190d = Type.getDefaultInstance();

                /* renamed from: e */
                public int f135191e;

                /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
                /* renamed from: u, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public C36169b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                    Argument argument = null;
                    try {
                        try {
                            Argument argumentMo146696d = Argument.PARSER.mo146696d(c36227e, c36228f);
                            if (argumentMo146696d != null) {
                                mo146712g(argumentMo146696d);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e11) {
                            Argument argument2 = (Argument) e11.getUnfinishedMessage();
                            try {
                                throw e11;
                            } catch (Throwable th2) {
                                th = th2;
                                argument = argument2;
                                if (argument != null) {
                                    mo146712g(argument);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (argument != null) {
                        }
                        throw th;
                    }
                }

                /* renamed from: o */
                public static C36169b m147061o() {
                    return new C36169b();
                }

                /* renamed from: m */
                public Argument m147064m() {
                    Argument argument = new Argument(this);
                    int i11 = this.f135188b;
                    int i12 = (i11 & 1) != 1 ? 0 : 1;
                    argument.projection_ = this.f135189c;
                    if ((i11 & 2) == 2) {
                        i12 |= 2;
                    }
                    argument.type_ = this.f135190d;
                    if ((i11 & 4) == 4) {
                        i12 |= 4;
                    }
                    argument.typeId_ = this.f135191e;
                    argument.bitField0_ = i12;
                    return argument;
                }

                /* renamed from: q */
                public Type m147067q() {
                    return this.f135190d;
                }

                /* renamed from: r */
                public boolean m147068r() {
                    return (this.f135188b & 2) == 2;
                }

                /* renamed from: v */
                public C36169b m147071v(Type type) {
                    if ((this.f135188b & 2) != 2 || this.f135190d == Type.getDefaultInstance()) {
                        this.f135190d = type;
                    } else {
                        this.f135190d = Type.newBuilder(this.f135190d).mo146712g(type).m147100s();
                    }
                    this.f135188b |= 2;
                    return this;
                }

                /* renamed from: x */
                public C36169b m147073x(int i11) {
                    this.f135188b |= 4;
                    this.f135191e = i11;
                    return this;
                }

                public C36169b() {
                    m147062s();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
                public final boolean isInitialized() {
                    if (m147068r() && !m147067q().isInitialized()) {
                        return false;
                    }
                    return true;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
                /* renamed from: l, reason: merged with bridge method [inline-methods] */
                public Argument build() {
                    Argument argumentM147064m = m147064m();
                    if (argumentM147064m.isInitialized()) {
                        return argumentM147064m;
                    }
                    throw AbstractC36223a.a.m147482c(argumentM147064m);
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
                /* renamed from: n, reason: merged with bridge method [inline-methods] */
                public C36169b mo146800m() {
                    return m147061o().mo146712g(m147064m());
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
                /* renamed from: p, reason: merged with bridge method [inline-methods] */
                public Argument getDefaultInstanceForType() {
                    return Argument.getDefaultInstance();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
                /* renamed from: t, reason: merged with bridge method [inline-methods] */
                public C36169b mo146712g(Argument argument) {
                    if (argument == Argument.getDefaultInstance()) {
                        return this;
                    }
                    if (argument.hasProjection()) {
                        m147072w(argument.getProjection());
                    }
                    if (argument.hasType()) {
                        m147071v(argument.getType());
                    }
                    if (argument.hasTypeId()) {
                        m147073x(argument.getTypeId());
                    }
                    m147460j(m147459f().m147508c(argument.unknownFields));
                    return this;
                }

                /* renamed from: w */
                public C36169b m147072w(Projection projection) {
                    projection.getClass();
                    this.f135188b |= 1;
                    this.f135189c = projection;
                    return this;
                }

                /* renamed from: s */
                private void m147062s() {
                }
            }

            public static C36169b newBuilder() {
                return C36169b.m147061o();
            }

            static {
                Argument argument = new Argument(true);
                defaultInstance = argument;
                argument.initFields();
            }

            public static Argument getDefaultInstance() {
                return defaultInstance;
            }

            private void initFields() {
                this.projection_ = Projection.INV;
                this.type_ = Type.getDefaultInstance();
                this.typeId_ = 0;
            }

            public static C36169b newBuilder(Argument argument) {
                return newBuilder().mo146712g(argument);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public Argument getDefaultInstanceForType() {
                return defaultInstance;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
            public InterfaceC36238p<Argument> getParserForType() {
                return PARSER;
            }

            public Projection getProjection() {
                return this.projection_;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
            public int getSerializedSize() {
                int i11 = this.memoizedSerializedSize;
                if (i11 != -1) {
                    return i11;
                }
                int iM147396h = (this.bitField0_ & 1) == 1 ? CodedOutputStream.m147396h(1, this.projection_.getNumber()) : 0;
                if ((this.bitField0_ & 2) == 2) {
                    iM147396h += CodedOutputStream.m147407s(2, this.type_);
                }
                if ((this.bitField0_ & 4) == 4) {
                    iM147396h += CodedOutputStream.m147403o(3, this.typeId_);
                }
                int size = iM147396h + this.unknownFields.size();
                this.memoizedSerializedSize = size;
                return size;
            }

            public Type getType() {
                return this.type_;
            }

            public int getTypeId() {
                return this.typeId_;
            }

            public boolean hasProjection() {
                return (this.bitField0_ & 1) == 1;
            }

            public boolean hasType() {
                return (this.bitField0_ & 2) == 2;
            }

            public boolean hasTypeId() {
                return (this.bitField0_ & 4) == 4;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                byte b11 = this.memoizedIsInitialized;
                if (b11 == 1) {
                    return true;
                }
                if (b11 == 0) {
                    return false;
                }
                if (!hasType() || getType().isInitialized()) {
                    this.memoizedIsInitialized = (byte) 1;
                    return true;
                }
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
            public C36169b newBuilderForType() {
                return newBuilder();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
            public C36169b toBuilder() {
                return newBuilder(this);
            }

            private Argument(GeneratedMessageLite.AbstractC36213b abstractC36213b) {
                super(abstractC36213b);
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = abstractC36213b.m147459f();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                getSerializedSize();
                if ((this.bitField0_ & 1) == 1) {
                    codedOutputStream.m147424S(1, this.projection_.getNumber());
                }
                if ((this.bitField0_ & 2) == 2) {
                    codedOutputStream.m147435d0(2, this.type_);
                }
                if ((this.bitField0_ & 4) == 4) {
                    codedOutputStream.m147432a0(3, this.typeId_);
                }
                codedOutputStream.m147440i0(this.unknownFields);
            }

            private Argument(boolean z11) {
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = AbstractC36226d.f135442a;
            }

            private Argument(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                initFields();
                AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
                CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
                boolean z11 = false;
                while (!z11) {
                    try {
                        try {
                            try {
                                int iM147539K = c36227e.m147539K();
                                if (iM147539K != 0) {
                                    if (iM147539K == 8) {
                                        int iM147558n = c36227e.m147558n();
                                        Projection projectionValueOf = Projection.valueOf(iM147558n);
                                        if (projectionValueOf == null) {
                                            codedOutputStreamM147388J.m147446o0(iM147539K);
                                            codedOutputStreamM147388J.m147446o0(iM147558n);
                                        } else {
                                            this.bitField0_ |= 1;
                                            this.projection_ = projectionValueOf;
                                        }
                                    } else if (iM147539K == 18) {
                                        C36171b builder = (this.bitField0_ & 2) == 2 ? this.type_.toBuilder() : null;
                                        Type type = (Type) c36227e.m147565u(Type.PARSER, c36228f);
                                        this.type_ = type;
                                        if (builder != null) {
                                            builder.mo146712g(type);
                                            this.type_ = builder.m147100s();
                                        }
                                        this.bitField0_ |= 2;
                                    } else if (iM147539K != 24) {
                                        if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                        }
                                    } else {
                                        this.bitField0_ |= 4;
                                        this.typeId_ = c36227e.m147563s();
                                    }
                                }
                                z11 = true;
                            } catch (InvalidProtocolBufferException e11) {
                                throw e11.setUnfinishedMessage(this);
                            }
                        } catch (IOException e12) {
                            throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                        }
                    } catch (Throwable th2) {
                        try {
                            codedOutputStreamM147388J.m147415I();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.unknownFields = bVarM147505s.m147524i();
                            throw th3;
                        }
                        this.unknownFields = bVarM147505s.m147524i();
                        makeExtensionsImmutable();
                        throw th2;
                    }
                }
                try {
                    codedOutputStreamM147388J.m147415I();
                } catch (IOException unused2) {
                } catch (Throwable th4) {
                    this.unknownFields = bVarM147505s.m147524i();
                    throw th4;
                }
                this.unknownFields = bVarM147505s.m147524i();
                makeExtensionsImmutable();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type$a */
        public static class C36170a extends AbstractC36224b<Type> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Type mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new Type(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type$b */
        public static final class C36171b extends GeneratedMessageLite.AbstractC36214c<Type, C36171b> implements InterfaceC33861s {

            /* renamed from: d */
            public int f135192d;

            /* renamed from: f */
            public boolean f135194f;

            /* renamed from: g */
            public int f135195g;

            /* renamed from: i */
            public int f135197i;

            /* renamed from: j */
            public int f135198j;

            /* renamed from: k */
            public int f135199k;

            /* renamed from: l */
            public int f135200l;

            /* renamed from: m */
            public int f135201m;

            /* renamed from: o */
            public int f135203o;

            /* renamed from: q */
            public int f135205q;

            /* renamed from: r */
            public int f135206r;

            /* renamed from: e */
            public List<Argument> f135193e = Collections.EMPTY_LIST;

            /* renamed from: h */
            public Type f135196h = Type.getDefaultInstance();

            /* renamed from: n */
            public Type f135202n = Type.getDefaultInstance();

            /* renamed from: p */
            public Type f135204p = Type.getDefaultInstance();

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: J, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36171b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                Type type = null;
                try {
                    try {
                        Type typeMo146696d = Type.PARSER.mo146696d(c36227e, c36228f);
                        if (typeMo146696d != null) {
                            mo146712g(typeMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        Type type2 = (Type) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            type = type2;
                            if (type != null) {
                                mo146712g(type);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (type != null) {
                    }
                    throw th;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                for (int i11 = 0; i11 < m147104y(); i11++) {
                    if (!m147103x(i11).isInitialized()) {
                        return false;
                    }
                }
                if (m147082D() && !m147079A().isInitialized()) {
                    return false;
                }
                if (!m147083E() || m147080B().isInitialized()) {
                    return (!m147081C() || m147102w().isInitialized()) && m147464o();
                }
                return false;
            }

            /* renamed from: u */
            public static C36171b m147077u() {
                return new C36171b();
            }

            /* renamed from: v */
            private void m147078v() {
                if ((this.f135192d & 1) != 1) {
                    this.f135193e = new ArrayList(this.f135193e);
                    this.f135192d |= 1;
                }
            }

            /* renamed from: A */
            public Type m147079A() {
                return this.f135196h;
            }

            /* renamed from: B */
            public Type m147080B() {
                return this.f135202n;
            }

            /* renamed from: C */
            public boolean m147081C() {
                return (this.f135192d & 2048) == 2048;
            }

            /* renamed from: D */
            public boolean m147082D() {
                return (this.f135192d & 8) == 8;
            }

            /* renamed from: E */
            public boolean m147083E() {
                return (this.f135192d & 512) == 512;
            }

            /* renamed from: G */
            public C36171b m147084G(Type type) {
                if ((this.f135192d & 2048) != 2048 || this.f135204p == Type.getDefaultInstance()) {
                    this.f135204p = type;
                } else {
                    this.f135204p = Type.newBuilder(this.f135204p).mo146712g(type).m147100s();
                }
                this.f135192d |= 2048;
                return this;
            }

            /* renamed from: H */
            public C36171b m147085H(Type type) {
                if ((this.f135192d & 8) != 8 || this.f135196h == Type.getDefaultInstance()) {
                    this.f135196h = type;
                } else {
                    this.f135196h = Type.newBuilder(this.f135196h).mo146712g(type).m147100s();
                }
                this.f135192d |= 8;
                return this;
            }

            /* renamed from: K */
            public C36171b m147088K(Type type) {
                if ((this.f135192d & 512) != 512 || this.f135202n == Type.getDefaultInstance()) {
                    this.f135202n = type;
                } else {
                    this.f135202n = Type.newBuilder(this.f135202n).mo146712g(type).m147100s();
                }
                this.f135192d |= 512;
                return this;
            }

            /* renamed from: L */
            public C36171b m147089L(int i11) {
                this.f135192d |= 4096;
                this.f135205q = i11;
                return this;
            }

            /* renamed from: M */
            public C36171b m147090M(int i11) {
                this.f135192d |= 32;
                this.f135198j = i11;
                return this;
            }

            /* renamed from: N */
            public C36171b m147091N(int i11) {
                this.f135192d |= 8192;
                this.f135206r = i11;
                return this;
            }

            /* renamed from: O */
            public C36171b m147092O(int i11) {
                this.f135192d |= 4;
                this.f135195g = i11;
                return this;
            }

            /* renamed from: P */
            public C36171b m147093P(int i11) {
                this.f135192d |= 16;
                this.f135197i = i11;
                return this;
            }

            /* renamed from: Q */
            public C36171b m147094Q(boolean z11) {
                this.f135192d |= 2;
                this.f135194f = z11;
                return this;
            }

            /* renamed from: R */
            public C36171b m147095R(int i11) {
                this.f135192d |= 1024;
                this.f135203o = i11;
                return this;
            }

            /* renamed from: S */
            public C36171b m147096S(int i11) {
                this.f135192d |= 256;
                this.f135201m = i11;
                return this;
            }

            /* renamed from: T */
            public C36171b m147097T(int i11) {
                this.f135192d |= 64;
                this.f135199k = i11;
                return this;
            }

            /* renamed from: U */
            public C36171b m147098U(int i11) {
                this.f135192d |= 128;
                this.f135200l = i11;
                return this;
            }

            /* renamed from: s */
            public Type m147100s() {
                Type type = new Type(this);
                int i11 = this.f135192d;
                if ((i11 & 1) == 1) {
                    this.f135193e = Collections.unmodifiableList(this.f135193e);
                    this.f135192d &= -2;
                }
                type.argument_ = this.f135193e;
                int i12 = (i11 & 2) != 2 ? 0 : 1;
                type.nullable_ = this.f135194f;
                if ((i11 & 4) == 4) {
                    i12 |= 2;
                }
                type.flexibleTypeCapabilitiesId_ = this.f135195g;
                if ((i11 & 8) == 8) {
                    i12 |= 4;
                }
                type.flexibleUpperBound_ = this.f135196h;
                if ((i11 & 16) == 16) {
                    i12 |= 8;
                }
                type.flexibleUpperBoundId_ = this.f135197i;
                if ((i11 & 32) == 32) {
                    i12 |= 16;
                }
                type.className_ = this.f135198j;
                if ((i11 & 64) == 64) {
                    i12 |= 32;
                }
                type.typeParameter_ = this.f135199k;
                if ((i11 & 128) == 128) {
                    i12 |= 64;
                }
                type.typeParameterName_ = this.f135200l;
                if ((i11 & 256) == 256) {
                    i12 |= 128;
                }
                type.typeAliasName_ = this.f135201m;
                if ((i11 & 512) == 512) {
                    i12 |= 256;
                }
                type.outerType_ = this.f135202n;
                if ((i11 & 1024) == 1024) {
                    i12 |= 512;
                }
                type.outerTypeId_ = this.f135203o;
                if ((i11 & 2048) == 2048) {
                    i12 |= 1024;
                }
                type.abbreviatedType_ = this.f135204p;
                if ((i11 & 4096) == 4096) {
                    i12 |= 2048;
                }
                type.abbreviatedTypeId_ = this.f135205q;
                if ((i11 & 8192) == 8192) {
                    i12 |= 4096;
                }
                type.flags_ = this.f135206r;
                type.bitField0_ = i12;
                return type;
            }

            /* renamed from: w */
            public Type m147102w() {
                return this.f135204p;
            }

            /* renamed from: x */
            public Argument m147103x(int i11) {
                return this.f135193e.get(i11);
            }

            /* renamed from: y */
            public int m147104y() {
                return this.f135193e.size();
            }

            public C36171b() {
                m147075F();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: I, reason: merged with bridge method [inline-methods] */
            public C36171b mo146712g(Type type) {
                if (type == Type.getDefaultInstance()) {
                    return this;
                }
                if (!type.argument_.isEmpty()) {
                    if (this.f135193e.isEmpty()) {
                        this.f135193e = type.argument_;
                        this.f135192d &= -2;
                    } else {
                        m147078v();
                        this.f135193e.addAll(type.argument_);
                    }
                }
                if (type.hasNullable()) {
                    m147094Q(type.getNullable());
                }
                if (type.hasFlexibleTypeCapabilitiesId()) {
                    m147092O(type.getFlexibleTypeCapabilitiesId());
                }
                if (type.hasFlexibleUpperBound()) {
                    m147085H(type.getFlexibleUpperBound());
                }
                if (type.hasFlexibleUpperBoundId()) {
                    m147093P(type.getFlexibleUpperBoundId());
                }
                if (type.hasClassName()) {
                    m147090M(type.getClassName());
                }
                if (type.hasTypeParameter()) {
                    m147097T(type.getTypeParameter());
                }
                if (type.hasTypeParameterName()) {
                    m147098U(type.getTypeParameterName());
                }
                if (type.hasTypeAliasName()) {
                    m147096S(type.getTypeAliasName());
                }
                if (type.hasOuterType()) {
                    m147088K(type.getOuterType());
                }
                if (type.hasOuterTypeId()) {
                    m147095R(type.getOuterTypeId());
                }
                if (type.hasAbbreviatedType()) {
                    m147084G(type.getAbbreviatedType());
                }
                if (type.hasAbbreviatedTypeId()) {
                    m147089L(type.getAbbreviatedTypeId());
                }
                if (type.hasFlags()) {
                    m147091N(type.getFlags());
                }
                m147465p(type);
                m147460j(m147459f().m147508c(type.unknownFields));
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public Type build() {
                Type typeM147100s = m147100s();
                if (typeM147100s.isInitialized()) {
                    return typeM147100s;
                }
                throw AbstractC36223a.a.m147482c(typeM147100s);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36214c
            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            public C36171b mo146800m() {
                return m147077u().mo146712g(m147100s());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: z, reason: merged with bridge method [inline-methods] */
            public Type getDefaultInstanceForType() {
                return Type.getDefaultInstance();
            }

            /* renamed from: F */
            private void m147075F() {
            }
        }

        public static C36171b newBuilder() {
            return C36171b.m147077u();
        }

        static {
            Type type = new Type(true);
            defaultInstance = type;
            type.initFields();
        }

        public static Type getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.argument_ = Collections.EMPTY_LIST;
            this.nullable_ = false;
            this.flexibleTypeCapabilitiesId_ = 0;
            this.flexibleUpperBound_ = getDefaultInstance();
            this.flexibleUpperBoundId_ = 0;
            this.className_ = 0;
            this.typeParameter_ = 0;
            this.typeParameterName_ = 0;
            this.typeAliasName_ = 0;
            this.outerType_ = getDefaultInstance();
            this.outerTypeId_ = 0;
            this.abbreviatedType_ = getDefaultInstance();
            this.abbreviatedTypeId_ = 0;
            this.flags_ = 0;
        }

        public static C36171b newBuilder(Type type) {
            return newBuilder().mo146712g(type);
        }

        public Type getAbbreviatedType() {
            return this.abbreviatedType_;
        }

        public int getAbbreviatedTypeId() {
            return this.abbreviatedTypeId_;
        }

        public Argument getArgument(int i11) {
            return this.argument_.get(i11);
        }

        public int getArgumentCount() {
            return this.argument_.size();
        }

        public List<Argument> getArgumentList() {
            return this.argument_;
        }

        public int getClassName() {
            return this.className_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public Type getDefaultInstanceForType() {
            return defaultInstance;
        }

        public int getFlags() {
            return this.flags_;
        }

        public int getFlexibleTypeCapabilitiesId() {
            return this.flexibleTypeCapabilitiesId_;
        }

        public Type getFlexibleUpperBound() {
            return this.flexibleUpperBound_;
        }

        public int getFlexibleUpperBoundId() {
            return this.flexibleUpperBoundId_;
        }

        public boolean getNullable() {
            return this.nullable_;
        }

        public Type getOuterType() {
            return this.outerType_;
        }

        public int getOuterTypeId() {
            return this.outerTypeId_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<Type> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147403o = (this.bitField0_ & 4096) == 4096 ? CodedOutputStream.m147403o(1, this.flags_) : 0;
            for (int i12 = 0; i12 < this.argument_.size(); i12++) {
                iM147403o += CodedOutputStream.m147407s(2, this.argument_.get(i12));
            }
            if ((this.bitField0_ & 1) == 1) {
                iM147403o += CodedOutputStream.m147389a(3, this.nullable_);
            }
            if ((this.bitField0_ & 2) == 2) {
                iM147403o += CodedOutputStream.m147403o(4, this.flexibleTypeCapabilitiesId_);
            }
            if ((this.bitField0_ & 4) == 4) {
                iM147403o += CodedOutputStream.m147407s(5, this.flexibleUpperBound_);
            }
            if ((this.bitField0_ & 16) == 16) {
                iM147403o += CodedOutputStream.m147403o(6, this.className_);
            }
            if ((this.bitField0_ & 32) == 32) {
                iM147403o += CodedOutputStream.m147403o(7, this.typeParameter_);
            }
            if ((this.bitField0_ & 8) == 8) {
                iM147403o += CodedOutputStream.m147403o(8, this.flexibleUpperBoundId_);
            }
            if ((this.bitField0_ & 64) == 64) {
                iM147403o += CodedOutputStream.m147403o(9, this.typeParameterName_);
            }
            if ((this.bitField0_ & 256) == 256) {
                iM147403o += CodedOutputStream.m147407s(10, this.outerType_);
            }
            if ((this.bitField0_ & 512) == 512) {
                iM147403o += CodedOutputStream.m147403o(11, this.outerTypeId_);
            }
            if ((this.bitField0_ & 128) == 128) {
                iM147403o += CodedOutputStream.m147403o(12, this.typeAliasName_);
            }
            if ((this.bitField0_ & 1024) == 1024) {
                iM147403o += CodedOutputStream.m147407s(13, this.abbreviatedType_);
            }
            if ((this.bitField0_ & 2048) == 2048) {
                iM147403o += CodedOutputStream.m147403o(14, this.abbreviatedTypeId_);
            }
            int iExtensionsSerializedSize = iM147403o + extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = iExtensionsSerializedSize;
            return iExtensionsSerializedSize;
        }

        public int getTypeAliasName() {
            return this.typeAliasName_;
        }

        public int getTypeParameter() {
            return this.typeParameter_;
        }

        public int getTypeParameterName() {
            return this.typeParameterName_;
        }

        public boolean hasAbbreviatedType() {
            return (this.bitField0_ & 1024) == 1024;
        }

        public boolean hasAbbreviatedTypeId() {
            return (this.bitField0_ & 2048) == 2048;
        }

        public boolean hasClassName() {
            return (this.bitField0_ & 16) == 16;
        }

        public boolean hasFlags() {
            return (this.bitField0_ & 4096) == 4096;
        }

        public boolean hasFlexibleTypeCapabilitiesId() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasFlexibleUpperBound() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasFlexibleUpperBoundId() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasNullable() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasOuterType() {
            return (this.bitField0_ & 256) == 256;
        }

        public boolean hasOuterTypeId() {
            return (this.bitField0_ & 512) == 512;
        }

        public boolean hasTypeAliasName() {
            return (this.bitField0_ & 128) == 128;
        }

        public boolean hasTypeParameter() {
            return (this.bitField0_ & 32) == 32;
        }

        public boolean hasTypeParameterName() {
            return (this.bitField0_ & 64) == 64;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            for (int i11 = 0; i11 < getArgumentCount(); i11++) {
                if (!getArgument(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (hasFlexibleUpperBound() && !getFlexibleUpperBound().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (hasOuterType() && !getOuterType().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (hasAbbreviatedType() && !getAbbreviatedType().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (extensionsAreInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36171b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36171b toBuilder() {
            return newBuilder(this);
        }

        private Type(GeneratedMessageLite.AbstractC36214c<Type, ?> abstractC36214c) {
            super(abstractC36214c);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36214c.m147459f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.C36211a c36211aNewExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 4096) == 4096) {
                codedOutputStream.m147432a0(1, this.flags_);
            }
            for (int i11 = 0; i11 < this.argument_.size(); i11++) {
                codedOutputStream.m147435d0(2, this.argument_.get(i11));
            }
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.m147417L(3, this.nullable_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.m147432a0(4, this.flexibleTypeCapabilitiesId_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.m147435d0(5, this.flexibleUpperBound_);
            }
            if ((this.bitField0_ & 16) == 16) {
                codedOutputStream.m147432a0(6, this.className_);
            }
            if ((this.bitField0_ & 32) == 32) {
                codedOutputStream.m147432a0(7, this.typeParameter_);
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.m147432a0(8, this.flexibleUpperBoundId_);
            }
            if ((this.bitField0_ & 64) == 64) {
                codedOutputStream.m147432a0(9, this.typeParameterName_);
            }
            if ((this.bitField0_ & 256) == 256) {
                codedOutputStream.m147435d0(10, this.outerType_);
            }
            if ((this.bitField0_ & 512) == 512) {
                codedOutputStream.m147432a0(11, this.outerTypeId_);
            }
            if ((this.bitField0_ & 128) == 128) {
                codedOutputStream.m147432a0(12, this.typeAliasName_);
            }
            if ((this.bitField0_ & 1024) == 1024) {
                codedOutputStream.m147435d0(13, this.abbreviatedType_);
            }
            if ((this.bitField0_ & 2048) == 2048) {
                codedOutputStream.m147432a0(14, this.abbreviatedTypeId_);
            }
            c36211aNewExtensionWriter.m147458a(200, codedOutputStream);
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private Type(boolean z11) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Type(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            C36171b builder;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            boolean z12 = false;
            while (!z11) {
                try {
                    try {
                        try {
                            int iM147539K = c36227e.m147539K();
                            switch (iM147539K) {
                                case 0:
                                    z11 = true;
                                case 8:
                                    this.bitField0_ |= 4096;
                                    this.flags_ = c36227e.m147563s();
                                case 18:
                                    if (!z12) {
                                        this.argument_ = new ArrayList();
                                        z12 = true;
                                    }
                                    this.argument_.add(c36227e.m147565u(Argument.PARSER, c36228f));
                                case 24:
                                    this.bitField0_ |= 1;
                                    this.nullable_ = c36227e.m147555k();
                                case 32:
                                    this.bitField0_ |= 2;
                                    this.flexibleTypeCapabilitiesId_ = c36227e.m147563s();
                                case 42:
                                    builder = (this.bitField0_ & 4) == 4 ? this.flexibleUpperBound_.toBuilder() : null;
                                    Type type = (Type) c36227e.m147565u(PARSER, c36228f);
                                    this.flexibleUpperBound_ = type;
                                    if (builder != null) {
                                        builder.mo146712g(type);
                                        this.flexibleUpperBound_ = builder.m147100s();
                                    }
                                    this.bitField0_ |= 4;
                                case 48:
                                    this.bitField0_ |= 16;
                                    this.className_ = c36227e.m147563s();
                                case 56:
                                    this.bitField0_ |= 32;
                                    this.typeParameter_ = c36227e.m147563s();
                                case 64:
                                    this.bitField0_ |= 8;
                                    this.flexibleUpperBoundId_ = c36227e.m147563s();
                                case 72:
                                    this.bitField0_ |= 64;
                                    this.typeParameterName_ = c36227e.m147563s();
                                case 82:
                                    builder = (this.bitField0_ & 256) == 256 ? this.outerType_.toBuilder() : null;
                                    Type type2 = (Type) c36227e.m147565u(PARSER, c36228f);
                                    this.outerType_ = type2;
                                    if (builder != null) {
                                        builder.mo146712g(type2);
                                        this.outerType_ = builder.m147100s();
                                    }
                                    this.bitField0_ |= 256;
                                case 88:
                                    this.bitField0_ |= 512;
                                    this.outerTypeId_ = c36227e.m147563s();
                                case 96:
                                    this.bitField0_ |= 128;
                                    this.typeAliasName_ = c36227e.m147563s();
                                case 106:
                                    builder = (this.bitField0_ & 1024) == 1024 ? this.abbreviatedType_.toBuilder() : null;
                                    Type type3 = (Type) c36227e.m147565u(PARSER, c36228f);
                                    this.abbreviatedType_ = type3;
                                    if (builder != null) {
                                        builder.mo146712g(type3);
                                        this.abbreviatedType_ = builder.m147100s();
                                    }
                                    this.bitField0_ |= 1024;
                                case 112:
                                    this.bitField0_ |= 2048;
                                    this.abbreviatedTypeId_ = c36227e.m147563s();
                                default:
                                    if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                        z11 = true;
                                    }
                            }
                        } catch (InvalidProtocolBufferException e11) {
                            throw e11.setUnfinishedMessage(this);
                        }
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    if (z12) {
                        this.argument_ = Collections.unmodifiableList(this.argument_);
                    }
                    try {
                        codedOutputStreamM147388J.m147415I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.unknownFields = bVarM147505s.m147524i();
                        throw th3;
                    }
                    this.unknownFields = bVarM147505s.m147524i();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            if (z12) {
                this.argument_ = Collections.unmodifiableList(this.argument_);
            }
            try {
                codedOutputStreamM147388J.m147415I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.unknownFields = bVarM147505s.m147524i();
                throw th4;
            }
            this.unknownFields = bVarM147505s.m147524i();
            makeExtensionsImmutable();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TypeAlias extends GeneratedMessageLite.ExtendableMessage<TypeAlias> implements InterfaceC33860r {
        public static InterfaceC36238p<TypeAlias> PARSER = new C36172a();
        private static final TypeAlias defaultInstance;
        private List<Annotation> annotation_;
        private int bitField0_;
        private int expandedTypeId_;
        private Type expandedType_;
        private int flags_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private int name_;
        private List<TypeParameter> typeParameter_;
        private int underlyingTypeId_;
        private Type underlyingType_;
        private final AbstractC36226d unknownFields;
        private List<Integer> versionRequirement_;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias$a */
        public static class C36172a extends AbstractC36224b<TypeAlias> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public TypeAlias mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new TypeAlias(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias$b */
        public static final class C36173b extends GeneratedMessageLite.AbstractC36214c<TypeAlias, C36173b> implements InterfaceC33860r {

            /* renamed from: d */
            public int f135207d;

            /* renamed from: e */
            public int f135208e = 6;

            /* renamed from: f */
            public int f135209f;

            /* renamed from: g */
            public List<TypeParameter> f135210g;

            /* renamed from: h */
            public Type f135211h;

            /* renamed from: i */
            public int f135212i;

            /* renamed from: j */
            public Type f135213j;

            /* renamed from: k */
            public int f135214k;

            /* renamed from: l */
            public List<Annotation> f135215l;

            /* renamed from: m */
            public List<Integer> f135216m;

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: L, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36173b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                TypeAlias typeAlias = null;
                try {
                    try {
                        TypeAlias typeAliasMo146696d = TypeAlias.PARSER.mo146696d(c36227e, c36228f);
                        if (typeAliasMo146696d != null) {
                            mo146712g(typeAliasMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        TypeAlias typeAlias2 = (TypeAlias) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            typeAlias = typeAlias2;
                            if (typeAlias != null) {
                                mo146712g(typeAlias);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (typeAlias != null) {
                    }
                    throw th;
                }
            }

            /* renamed from: u */
            public static C36173b m147109u() {
                return new C36173b();
            }

            /* renamed from: w */
            private void m147110w() {
                if ((this.f135207d & 4) != 4) {
                    this.f135210g = new ArrayList(this.f135210g);
                    this.f135207d |= 4;
                }
            }

            /* renamed from: x */
            private void m147111x() {
                if ((this.f135207d & 256) != 256) {
                    this.f135216m = new ArrayList(this.f135216m);
                    this.f135207d |= 256;
                }
            }

            /* renamed from: B */
            public Type m147113B() {
                return this.f135213j;
            }

            /* renamed from: C */
            public TypeParameter m147114C(int i11) {
                return this.f135210g.get(i11);
            }

            /* renamed from: D */
            public int m147115D() {
                return this.f135210g.size();
            }

            /* renamed from: E */
            public Type m147116E() {
                return this.f135211h;
            }

            /* renamed from: F */
            public boolean m147117F() {
                return (this.f135207d & 32) == 32;
            }

            /* renamed from: G */
            public boolean m147118G() {
                return (this.f135207d & 2) == 2;
            }

            /* renamed from: H */
            public boolean m147119H() {
                return (this.f135207d & 8) == 8;
            }

            /* renamed from: J */
            public C36173b m147120J(Type type) {
                if ((this.f135207d & 32) != 32 || this.f135213j == Type.getDefaultInstance()) {
                    this.f135213j = type;
                } else {
                    this.f135213j = Type.newBuilder(this.f135213j).mo146712g(type).m147100s();
                }
                this.f135207d |= 32;
                return this;
            }

            /* renamed from: M */
            public C36173b m147123M(Type type) {
                if ((this.f135207d & 8) != 8 || this.f135211h == Type.getDefaultInstance()) {
                    this.f135211h = type;
                } else {
                    this.f135211h = Type.newBuilder(this.f135211h).mo146712g(type).m147100s();
                }
                this.f135207d |= 8;
                return this;
            }

            /* renamed from: N */
            public C36173b m147124N(int i11) {
                this.f135207d |= 64;
                this.f135214k = i11;
                return this;
            }

            /* renamed from: O */
            public C36173b m147125O(int i11) {
                this.f135207d |= 1;
                this.f135208e = i11;
                return this;
            }

            /* renamed from: P */
            public C36173b m147126P(int i11) {
                this.f135207d |= 2;
                this.f135209f = i11;
                return this;
            }

            /* renamed from: Q */
            public C36173b m147127Q(int i11) {
                this.f135207d |= 16;
                this.f135212i = i11;
                return this;
            }

            /* renamed from: s */
            public TypeAlias m147129s() {
                TypeAlias typeAlias = new TypeAlias(this);
                int i11 = this.f135207d;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                typeAlias.flags_ = this.f135208e;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                typeAlias.name_ = this.f135209f;
                if ((this.f135207d & 4) == 4) {
                    this.f135210g = Collections.unmodifiableList(this.f135210g);
                    this.f135207d &= -5;
                }
                typeAlias.typeParameter_ = this.f135210g;
                if ((i11 & 8) == 8) {
                    i12 |= 4;
                }
                typeAlias.underlyingType_ = this.f135211h;
                if ((i11 & 16) == 16) {
                    i12 |= 8;
                }
                typeAlias.underlyingTypeId_ = this.f135212i;
                if ((i11 & 32) == 32) {
                    i12 |= 16;
                }
                typeAlias.expandedType_ = this.f135213j;
                if ((i11 & 64) == 64) {
                    i12 |= 32;
                }
                typeAlias.expandedTypeId_ = this.f135214k;
                if ((this.f135207d & 128) == 128) {
                    this.f135215l = Collections.unmodifiableList(this.f135215l);
                    this.f135207d &= -129;
                }
                typeAlias.annotation_ = this.f135215l;
                if ((this.f135207d & 256) == 256) {
                    this.f135216m = Collections.unmodifiableList(this.f135216m);
                    this.f135207d &= -257;
                }
                typeAlias.versionRequirement_ = this.f135216m;
                typeAlias.bitField0_ = i12;
                return typeAlias;
            }

            /* renamed from: v */
            public final void m147131v() {
                if ((this.f135207d & 128) != 128) {
                    this.f135215l = new ArrayList(this.f135215l);
                    this.f135207d |= 128;
                }
            }

            /* renamed from: y */
            public Annotation m147132y(int i11) {
                return this.f135215l.get(i11);
            }

            /* renamed from: z */
            public int m147133z() {
                return this.f135215l.size();
            }

            public C36173b() {
                List list = Collections.EMPTY_LIST;
                this.f135210g = list;
                this.f135211h = Type.getDefaultInstance();
                this.f135213j = Type.getDefaultInstance();
                this.f135215l = list;
                this.f135216m = list;
                m147107I();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: A, reason: merged with bridge method [inline-methods] */
            public TypeAlias getDefaultInstanceForType() {
                return TypeAlias.getDefaultInstance();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: K, reason: merged with bridge method [inline-methods] */
            public C36173b mo146712g(TypeAlias typeAlias) {
                if (typeAlias == TypeAlias.getDefaultInstance()) {
                    return this;
                }
                if (typeAlias.hasFlags()) {
                    m147125O(typeAlias.getFlags());
                }
                if (typeAlias.hasName()) {
                    m147126P(typeAlias.getName());
                }
                if (!typeAlias.typeParameter_.isEmpty()) {
                    if (this.f135210g.isEmpty()) {
                        this.f135210g = typeAlias.typeParameter_;
                        this.f135207d &= -5;
                    } else {
                        m147110w();
                        this.f135210g.addAll(typeAlias.typeParameter_);
                    }
                }
                if (typeAlias.hasUnderlyingType()) {
                    m147123M(typeAlias.getUnderlyingType());
                }
                if (typeAlias.hasUnderlyingTypeId()) {
                    m147127Q(typeAlias.getUnderlyingTypeId());
                }
                if (typeAlias.hasExpandedType()) {
                    m147120J(typeAlias.getExpandedType());
                }
                if (typeAlias.hasExpandedTypeId()) {
                    m147124N(typeAlias.getExpandedTypeId());
                }
                if (!typeAlias.annotation_.isEmpty()) {
                    if (this.f135215l.isEmpty()) {
                        this.f135215l = typeAlias.annotation_;
                        this.f135207d &= -129;
                    } else {
                        m147131v();
                        this.f135215l.addAll(typeAlias.annotation_);
                    }
                }
                if (!typeAlias.versionRequirement_.isEmpty()) {
                    if (this.f135216m.isEmpty()) {
                        this.f135216m = typeAlias.versionRequirement_;
                        this.f135207d &= -257;
                    } else {
                        m147111x();
                        this.f135216m.addAll(typeAlias.versionRequirement_);
                    }
                }
                m147465p(typeAlias);
                m147460j(m147459f().m147508c(typeAlias.unknownFields));
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                if (!m147118G()) {
                    return false;
                }
                for (int i11 = 0; i11 < m147115D(); i11++) {
                    if (!m147114C(i11).isInitialized()) {
                        return false;
                    }
                }
                if (m147119H() && !m147116E().isInitialized()) {
                    return false;
                }
                if (m147117F() && !m147113B().isInitialized()) {
                    return false;
                }
                for (int i12 = 0; i12 < m147133z(); i12++) {
                    if (!m147132y(i12).isInitialized()) {
                        return false;
                    }
                }
                if (!m147464o()) {
                    return false;
                }
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public TypeAlias build() {
                TypeAlias typeAliasM147129s = m147129s();
                if (typeAliasM147129s.isInitialized()) {
                    return typeAliasM147129s;
                }
                throw AbstractC36223a.a.m147482c(typeAliasM147129s);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36214c
            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            public C36173b mo146800m() {
                return m147109u().mo146712g(m147129s());
            }

            /* renamed from: I */
            private void m147107I() {
            }
        }

        private void initFields() {
            this.flags_ = 6;
            this.name_ = 0;
            List list = Collections.EMPTY_LIST;
            this.typeParameter_ = list;
            this.underlyingType_ = Type.getDefaultInstance();
            this.underlyingTypeId_ = 0;
            this.expandedType_ = Type.getDefaultInstance();
            this.expandedTypeId_ = 0;
            this.annotation_ = list;
            this.versionRequirement_ = list;
        }

        public static C36173b newBuilder() {
            return C36173b.m147109u();
        }

        static {
            TypeAlias typeAlias = new TypeAlias(true);
            defaultInstance = typeAlias;
            typeAlias.initFields();
        }

        public static TypeAlias getDefaultInstance() {
            return defaultInstance;
        }

        public static C36173b newBuilder(TypeAlias typeAlias) {
            return newBuilder().mo146712g(typeAlias);
        }

        public static TypeAlias parseDelimitedFrom(InputStream inputStream, C36228f c36228f) throws IOException {
            return PARSER.mo147483a(inputStream, c36228f);
        }

        public Annotation getAnnotation(int i11) {
            return this.annotation_.get(i11);
        }

        public int getAnnotationCount() {
            return this.annotation_.size();
        }

        public List<Annotation> getAnnotationList() {
            return this.annotation_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public TypeAlias getDefaultInstanceForType() {
            return defaultInstance;
        }

        public Type getExpandedType() {
            return this.expandedType_;
        }

        public int getExpandedTypeId() {
            return this.expandedTypeId_;
        }

        public int getFlags() {
            return this.flags_;
        }

        public int getName() {
            return this.name_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<TypeAlias> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147403o = (this.bitField0_ & 1) == 1 ? CodedOutputStream.m147403o(1, this.flags_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                iM147403o += CodedOutputStream.m147403o(2, this.name_);
            }
            for (int i12 = 0; i12 < this.typeParameter_.size(); i12++) {
                iM147403o += CodedOutputStream.m147407s(3, this.typeParameter_.get(i12));
            }
            if ((this.bitField0_ & 4) == 4) {
                iM147403o += CodedOutputStream.m147407s(4, this.underlyingType_);
            }
            if ((this.bitField0_ & 8) == 8) {
                iM147403o += CodedOutputStream.m147403o(5, this.underlyingTypeId_);
            }
            if ((this.bitField0_ & 16) == 16) {
                iM147403o += CodedOutputStream.m147407s(6, this.expandedType_);
            }
            if ((this.bitField0_ & 32) == 32) {
                iM147403o += CodedOutputStream.m147403o(7, this.expandedTypeId_);
            }
            for (int i13 = 0; i13 < this.annotation_.size(); i13++) {
                iM147403o += CodedOutputStream.m147407s(8, this.annotation_.get(i13));
            }
            int iM147404p = 0;
            for (int i14 = 0; i14 < this.versionRequirement_.size(); i14++) {
                iM147404p += CodedOutputStream.m147404p(this.versionRequirement_.get(i14).intValue());
            }
            int size = iM147403o + iM147404p + (getVersionRequirementList().size() * 2) + extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = size;
            return size;
        }

        public TypeParameter getTypeParameter(int i11) {
            return this.typeParameter_.get(i11);
        }

        public int getTypeParameterCount() {
            return this.typeParameter_.size();
        }

        public List<TypeParameter> getTypeParameterList() {
            return this.typeParameter_;
        }

        public Type getUnderlyingType() {
            return this.underlyingType_;
        }

        public int getUnderlyingTypeId() {
            return this.underlyingTypeId_;
        }

        public List<Integer> getVersionRequirementList() {
            return this.versionRequirement_;
        }

        public boolean hasExpandedType() {
            return (this.bitField0_ & 16) == 16;
        }

        public boolean hasExpandedTypeId() {
            return (this.bitField0_ & 32) == 32;
        }

        public boolean hasFlags() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasName() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasUnderlyingType() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasUnderlyingTypeId() {
            return (this.bitField0_ & 8) == 8;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            if (!hasName()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            for (int i11 = 0; i11 < getTypeParameterCount(); i11++) {
                if (!getTypeParameter(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (hasUnderlyingType() && !getUnderlyingType().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (hasExpandedType() && !getExpandedType().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            for (int i12 = 0; i12 < getAnnotationCount(); i12++) {
                if (!getAnnotation(i12).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (extensionsAreInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36173b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36173b toBuilder() {
            return newBuilder(this);
        }

        private TypeAlias(GeneratedMessageLite.AbstractC36214c<TypeAlias, ?> abstractC36214c) {
            super(abstractC36214c);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36214c.m147459f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.C36211a c36211aNewExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.m147432a0(1, this.flags_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.m147432a0(2, this.name_);
            }
            for (int i11 = 0; i11 < this.typeParameter_.size(); i11++) {
                codedOutputStream.m147435d0(3, this.typeParameter_.get(i11));
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.m147435d0(4, this.underlyingType_);
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.m147432a0(5, this.underlyingTypeId_);
            }
            if ((this.bitField0_ & 16) == 16) {
                codedOutputStream.m147435d0(6, this.expandedType_);
            }
            if ((this.bitField0_ & 32) == 32) {
                codedOutputStream.m147432a0(7, this.expandedTypeId_);
            }
            for (int i12 = 0; i12 < this.annotation_.size(); i12++) {
                codedOutputStream.m147435d0(8, this.annotation_.get(i12));
            }
            for (int i13 = 0; i13 < this.versionRequirement_.size(); i13++) {
                codedOutputStream.m147432a0(31, this.versionRequirement_.get(i13).intValue());
            }
            c36211aNewExtensionWriter.m147458a(200, codedOutputStream);
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private TypeAlias(boolean z11) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
        private TypeAlias(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            Type.C36171b builder;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            int i11 = 0;
            while (true) {
                ?? unknownField = 128;
                if (!z11) {
                    try {
                        try {
                            int iM147539K = c36227e.m147539K();
                            switch (iM147539K) {
                                case 0:
                                    z11 = true;
                                case 8:
                                    this.bitField0_ |= 1;
                                    this.flags_ = c36227e.m147563s();
                                case 16:
                                    this.bitField0_ |= 2;
                                    this.name_ = c36227e.m147563s();
                                case 26:
                                    if ((i11 & 4) != 4) {
                                        this.typeParameter_ = new ArrayList();
                                        i11 |= 4;
                                    }
                                    this.typeParameter_.add(c36227e.m147565u(TypeParameter.PARSER, c36228f));
                                case 34:
                                    builder = (this.bitField0_ & 4) == 4 ? this.underlyingType_.toBuilder() : null;
                                    Type type = (Type) c36227e.m147565u(Type.PARSER, c36228f);
                                    this.underlyingType_ = type;
                                    if (builder != null) {
                                        builder.mo146712g(type);
                                        this.underlyingType_ = builder.m147100s();
                                    }
                                    this.bitField0_ |= 4;
                                case 40:
                                    this.bitField0_ |= 8;
                                    this.underlyingTypeId_ = c36227e.m147563s();
                                case 50:
                                    builder = (this.bitField0_ & 16) == 16 ? this.expandedType_.toBuilder() : null;
                                    Type type2 = (Type) c36227e.m147565u(Type.PARSER, c36228f);
                                    this.expandedType_ = type2;
                                    if (builder != null) {
                                        builder.mo146712g(type2);
                                        this.expandedType_ = builder.m147100s();
                                    }
                                    this.bitField0_ |= 16;
                                case 56:
                                    this.bitField0_ |= 32;
                                    this.expandedTypeId_ = c36227e.m147563s();
                                case 66:
                                    if ((i11 & 128) != 128) {
                                        this.annotation_ = new ArrayList();
                                        i11 |= 128;
                                    }
                                    this.annotation_.add(c36227e.m147565u(Annotation.PARSER, c36228f));
                                case C32365n.f125066m /* 248 */:
                                    if ((i11 & 256) != 256) {
                                        this.versionRequirement_ = new ArrayList();
                                        i11 |= 256;
                                    }
                                    this.versionRequirement_.add(Integer.valueOf(c36227e.m147563s()));
                                case 250:
                                    int iM147554j = c36227e.m147554j(c36227e.m147530A());
                                    if ((i11 & 256) != 256 && c36227e.m147551e() > 0) {
                                        this.versionRequirement_ = new ArrayList();
                                        i11 |= 256;
                                    }
                                    while (c36227e.m147551e() > 0) {
                                        this.versionRequirement_.add(Integer.valueOf(c36227e.m147563s()));
                                    }
                                    c36227e.m147553i(iM147554j);
                                    break;
                                default:
                                    unknownField = parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K);
                                    if (unknownField == 0) {
                                        z11 = true;
                                    }
                            }
                        } catch (Throwable th2) {
                            if ((i11 & 4) == 4) {
                                this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                            }
                            if ((i11 & 128) == unknownField) {
                                this.annotation_ = Collections.unmodifiableList(this.annotation_);
                            }
                            if ((i11 & 256) == 256) {
                                this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                            }
                            try {
                                codedOutputStreamM147388J.m147415I();
                            } catch (IOException unused) {
                            } catch (Throwable th3) {
                                this.unknownFields = bVarM147505s.m147524i();
                                throw th3;
                            }
                            this.unknownFields = bVarM147505s.m147524i();
                            makeExtensionsImmutable();
                            throw th2;
                        }
                    } catch (InvalidProtocolBufferException e11) {
                        throw e11.setUnfinishedMessage(this);
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                    }
                } else {
                    if ((i11 & 4) == 4) {
                        this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                    }
                    if ((i11 & 128) == 128) {
                        this.annotation_ = Collections.unmodifiableList(this.annotation_);
                    }
                    if ((i11 & 256) == 256) {
                        this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                    }
                    try {
                        codedOutputStreamM147388J.m147415I();
                    } catch (IOException unused2) {
                    } catch (Throwable th4) {
                        this.unknownFields = bVarM147505s.m147524i();
                        throw th4;
                    }
                    this.unknownFields = bVarM147505s.m147524i();
                    makeExtensionsImmutable();
                    return;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TypeParameter extends GeneratedMessageLite.ExtendableMessage<TypeParameter> implements InterfaceC33862t {
        public static InterfaceC36238p<TypeParameter> PARSER = new C36175a();
        private static final TypeParameter defaultInstance;
        private int bitField0_;
        private int id_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private int name_;
        private boolean reified_;
        private final AbstractC36226d unknownFields;
        private int upperBoundIdMemoizedSerializedSize;
        private List<Integer> upperBoundId_;
        private List<Type> upperBound_;
        private Variance variance_;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum Variance implements C36230h.a {
            IN(0, 0),
            OUT(1, 1),
            INV(2, 2);

            private static C36230h.b<Variance> internalValueMap = new C36174a();
            private final int value;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter$Variance$a */
            public static class C36174a implements C36230h.b<Variance> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.b
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public Variance mo146694a(int i11) {
                    return Variance.valueOf(i11);
                }
            }

            public static Variance valueOf(int i11) {
                if (i11 == 0) {
                    return IN;
                }
                if (i11 == 1) {
                    return OUT;
                }
                if (i11 != 2) {
                    return null;
                }
                return INV;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.a
            public final int getNumber() {
                return this.value;
            }

            Variance(int i11, int i12) {
                this.value = i12;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter$a */
        public static class C36175a extends AbstractC36224b<TypeParameter> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public TypeParameter mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new TypeParameter(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter$b */
        public static final class C36176b extends GeneratedMessageLite.AbstractC36214c<TypeParameter, C36176b> implements InterfaceC33862t {

            /* renamed from: d */
            public int f135218d;

            /* renamed from: e */
            public int f135219e;

            /* renamed from: f */
            public int f135220f;

            /* renamed from: g */
            public boolean f135221g;

            /* renamed from: h */
            public Variance f135222h = Variance.INV;

            /* renamed from: i */
            public List<Type> f135223i;

            /* renamed from: j */
            public List<Integer> f135224j;

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: E, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36176b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                TypeParameter typeParameter = null;
                try {
                    try {
                        TypeParameter typeParameterMo146696d = TypeParameter.PARSER.mo146696d(c36227e, c36228f);
                        if (typeParameterMo146696d != null) {
                            mo146712g(typeParameterMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        TypeParameter typeParameter2 = (TypeParameter) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            typeParameter = typeParameter2;
                            if (typeParameter != null) {
                                mo146712g(typeParameter);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (typeParameter != null) {
                    }
                    throw th;
                }
            }

            /* renamed from: u */
            public static C36176b m147138u() {
                return new C36176b();
            }

            /* renamed from: A */
            public boolean m147139A() {
                return (this.f135218d & 1) == 1;
            }

            /* renamed from: B */
            public boolean m147140B() {
                return (this.f135218d & 2) == 2;
            }

            /* renamed from: F */
            public C36176b m147143F(int i11) {
                this.f135218d |= 1;
                this.f135219e = i11;
                return this;
            }

            /* renamed from: G */
            public C36176b m147144G(int i11) {
                this.f135218d |= 2;
                this.f135220f = i11;
                return this;
            }

            /* renamed from: H */
            public C36176b m147145H(boolean z11) {
                this.f135218d |= 4;
                this.f135221g = z11;
                return this;
            }

            /* renamed from: s */
            public TypeParameter m147148s() {
                TypeParameter typeParameter = new TypeParameter(this);
                int i11 = this.f135218d;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                typeParameter.id_ = this.f135219e;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                typeParameter.name_ = this.f135220f;
                if ((i11 & 4) == 4) {
                    i12 |= 4;
                }
                typeParameter.reified_ = this.f135221g;
                if ((i11 & 8) == 8) {
                    i12 |= 8;
                }
                typeParameter.variance_ = this.f135222h;
                if ((this.f135218d & 16) == 16) {
                    this.f135223i = Collections.unmodifiableList(this.f135223i);
                    this.f135218d &= -17;
                }
                typeParameter.upperBound_ = this.f135223i;
                if ((this.f135218d & 32) == 32) {
                    this.f135224j = Collections.unmodifiableList(this.f135224j);
                    this.f135218d &= -33;
                }
                typeParameter.upperBoundId_ = this.f135224j;
                typeParameter.bitField0_ = i12;
                return typeParameter;
            }

            /* renamed from: v */
            public final void m147150v() {
                if ((this.f135218d & 32) != 32) {
                    this.f135224j = new ArrayList(this.f135224j);
                    this.f135218d |= 32;
                }
            }

            /* renamed from: w */
            public final void m147151w() {
                if ((this.f135218d & 16) != 16) {
                    this.f135223i = new ArrayList(this.f135223i);
                    this.f135218d |= 16;
                }
            }

            /* renamed from: y */
            public Type m147153y(int i11) {
                return this.f135223i.get(i11);
            }

            /* renamed from: z */
            public int m147154z() {
                return this.f135223i.size();
            }

            public C36176b() {
                List list = Collections.EMPTY_LIST;
                this.f135223i = list;
                this.f135224j = list;
                m147136C();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: D, reason: merged with bridge method [inline-methods] */
            public C36176b mo146712g(TypeParameter typeParameter) {
                if (typeParameter == TypeParameter.getDefaultInstance()) {
                    return this;
                }
                if (typeParameter.hasId()) {
                    m147143F(typeParameter.getId());
                }
                if (typeParameter.hasName()) {
                    m147144G(typeParameter.getName());
                }
                if (typeParameter.hasReified()) {
                    m147145H(typeParameter.getReified());
                }
                if (typeParameter.hasVariance()) {
                    m147146I(typeParameter.getVariance());
                }
                if (!typeParameter.upperBound_.isEmpty()) {
                    if (this.f135223i.isEmpty()) {
                        this.f135223i = typeParameter.upperBound_;
                        this.f135218d &= -17;
                    } else {
                        m147151w();
                        this.f135223i.addAll(typeParameter.upperBound_);
                    }
                }
                if (!typeParameter.upperBoundId_.isEmpty()) {
                    if (this.f135224j.isEmpty()) {
                        this.f135224j = typeParameter.upperBoundId_;
                        this.f135218d &= -33;
                    } else {
                        m147150v();
                        this.f135224j.addAll(typeParameter.upperBoundId_);
                    }
                }
                m147465p(typeParameter);
                m147460j(m147459f().m147508c(typeParameter.unknownFields));
                return this;
            }

            /* renamed from: I */
            public C36176b m147146I(Variance variance) {
                variance.getClass();
                this.f135218d |= 8;
                this.f135222h = variance;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                if (!m147139A() || !m147140B()) {
                    return false;
                }
                for (int i11 = 0; i11 < m147154z(); i11++) {
                    if (!m147153y(i11).isInitialized()) {
                        return false;
                    }
                }
                if (!m147464o()) {
                    return false;
                }
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public TypeParameter build() {
                TypeParameter typeParameterM147148s = m147148s();
                if (typeParameterM147148s.isInitialized()) {
                    return typeParameterM147148s;
                }
                throw AbstractC36223a.a.m147482c(typeParameterM147148s);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36214c
            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            public C36176b mo146800m() {
                return m147138u().mo146712g(m147148s());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: x, reason: merged with bridge method [inline-methods] */
            public TypeParameter getDefaultInstanceForType() {
                return TypeParameter.getDefaultInstance();
            }

            /* renamed from: C */
            private void m147136C() {
            }
        }

        private void initFields() {
            this.id_ = 0;
            this.name_ = 0;
            this.reified_ = false;
            this.variance_ = Variance.INV;
            List list = Collections.EMPTY_LIST;
            this.upperBound_ = list;
            this.upperBoundId_ = list;
        }

        public static C36176b newBuilder() {
            return C36176b.m147138u();
        }

        static {
            TypeParameter typeParameter = new TypeParameter(true);
            defaultInstance = typeParameter;
            typeParameter.initFields();
        }

        public static TypeParameter getDefaultInstance() {
            return defaultInstance;
        }

        public static C36176b newBuilder(TypeParameter typeParameter) {
            return newBuilder().mo146712g(typeParameter);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public TypeParameter getDefaultInstanceForType() {
            return defaultInstance;
        }

        public int getId() {
            return this.id_;
        }

        public int getName() {
            return this.name_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<TypeParameter> getParserForType() {
            return PARSER;
        }

        public boolean getReified() {
            return this.reified_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147403o = (this.bitField0_ & 1) == 1 ? CodedOutputStream.m147403o(1, this.id_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                iM147403o += CodedOutputStream.m147403o(2, this.name_);
            }
            if ((this.bitField0_ & 4) == 4) {
                iM147403o += CodedOutputStream.m147389a(3, this.reified_);
            }
            if ((this.bitField0_ & 8) == 8) {
                iM147403o += CodedOutputStream.m147396h(4, this.variance_.getNumber());
            }
            for (int i12 = 0; i12 < this.upperBound_.size(); i12++) {
                iM147403o += CodedOutputStream.m147407s(5, this.upperBound_.get(i12));
            }
            int iM147404p = 0;
            for (int i13 = 0; i13 < this.upperBoundId_.size(); i13++) {
                iM147404p += CodedOutputStream.m147404p(this.upperBoundId_.get(i13).intValue());
            }
            int iM147404p2 = iM147403o + iM147404p;
            if (!getUpperBoundIdList().isEmpty()) {
                iM147404p2 = iM147404p2 + 1 + CodedOutputStream.m147404p(iM147404p);
            }
            this.upperBoundIdMemoizedSerializedSize = iM147404p;
            int iExtensionsSerializedSize = iM147404p2 + extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = iExtensionsSerializedSize;
            return iExtensionsSerializedSize;
        }

        public Type getUpperBound(int i11) {
            return this.upperBound_.get(i11);
        }

        public int getUpperBoundCount() {
            return this.upperBound_.size();
        }

        public List<Integer> getUpperBoundIdList() {
            return this.upperBoundId_;
        }

        public List<Type> getUpperBoundList() {
            return this.upperBound_;
        }

        public Variance getVariance() {
            return this.variance_;
        }

        public boolean hasId() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasName() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasReified() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasVariance() {
            return (this.bitField0_ & 8) == 8;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            if (!hasId()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (!hasName()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            for (int i11 = 0; i11 < getUpperBoundCount(); i11++) {
                if (!getUpperBound(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (extensionsAreInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36176b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36176b toBuilder() {
            return newBuilder(this);
        }

        private TypeParameter(GeneratedMessageLite.AbstractC36214c<TypeParameter, ?> abstractC36214c) {
            super(abstractC36214c);
            this.upperBoundIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36214c.m147459f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.C36211a c36211aNewExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.m147432a0(1, this.id_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.m147432a0(2, this.name_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.m147417L(3, this.reified_);
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.m147424S(4, this.variance_.getNumber());
            }
            for (int i11 = 0; i11 < this.upperBound_.size(); i11++) {
                codedOutputStream.m147435d0(5, this.upperBound_.get(i11));
            }
            if (getUpperBoundIdList().size() > 0) {
                codedOutputStream.m147446o0(50);
                codedOutputStream.m147446o0(this.upperBoundIdMemoizedSerializedSize);
            }
            for (int i12 = 0; i12 < this.upperBoundId_.size(); i12++) {
                codedOutputStream.m147433b0(this.upperBoundId_.get(i12).intValue());
            }
            c36211aNewExtensionWriter.m147458a(1000, codedOutputStream);
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private TypeParameter(boolean z11) {
            this.upperBoundIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private TypeParameter(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            this.upperBoundIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            int i11 = 0;
            while (!z11) {
                try {
                    try {
                        int iM147539K = c36227e.m147539K();
                        if (iM147539K != 0) {
                            if (iM147539K == 8) {
                                this.bitField0_ |= 1;
                                this.id_ = c36227e.m147563s();
                            } else if (iM147539K == 16) {
                                this.bitField0_ |= 2;
                                this.name_ = c36227e.m147563s();
                            } else if (iM147539K == 24) {
                                this.bitField0_ |= 4;
                                this.reified_ = c36227e.m147555k();
                            } else if (iM147539K == 32) {
                                int iM147558n = c36227e.m147558n();
                                Variance varianceValueOf = Variance.valueOf(iM147558n);
                                if (varianceValueOf == null) {
                                    codedOutputStreamM147388J.m147446o0(iM147539K);
                                    codedOutputStreamM147388J.m147446o0(iM147558n);
                                } else {
                                    this.bitField0_ |= 8;
                                    this.variance_ = varianceValueOf;
                                }
                            } else if (iM147539K == 42) {
                                if ((i11 & 16) != 16) {
                                    this.upperBound_ = new ArrayList();
                                    i11 |= 16;
                                }
                                this.upperBound_.add(c36227e.m147565u(Type.PARSER, c36228f));
                            } else if (iM147539K == 48) {
                                if ((i11 & 32) != 32) {
                                    this.upperBoundId_ = new ArrayList();
                                    i11 |= 32;
                                }
                                this.upperBoundId_.add(Integer.valueOf(c36227e.m147563s()));
                            } else if (iM147539K != 50) {
                                if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                }
                            } else {
                                int iM147554j = c36227e.m147554j(c36227e.m147530A());
                                if ((i11 & 32) != 32 && c36227e.m147551e() > 0) {
                                    this.upperBoundId_ = new ArrayList();
                                    i11 |= 32;
                                }
                                while (c36227e.m147551e() > 0) {
                                    this.upperBoundId_.add(Integer.valueOf(c36227e.m147563s()));
                                }
                                c36227e.m147553i(iM147554j);
                            }
                        }
                        z11 = true;
                    } catch (InvalidProtocolBufferException e11) {
                        throw e11.setUnfinishedMessage(this);
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    if ((i11 & 16) == 16) {
                        this.upperBound_ = Collections.unmodifiableList(this.upperBound_);
                    }
                    if ((i11 & 32) == 32) {
                        this.upperBoundId_ = Collections.unmodifiableList(this.upperBoundId_);
                    }
                    try {
                        codedOutputStreamM147388J.m147415I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.unknownFields = bVarM147505s.m147524i();
                        throw th3;
                    }
                    this.unknownFields = bVarM147505s.m147524i();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            if ((i11 & 16) == 16) {
                this.upperBound_ = Collections.unmodifiableList(this.upperBound_);
            }
            if ((i11 & 32) == 32) {
                this.upperBoundId_ = Collections.unmodifiableList(this.upperBoundId_);
            }
            try {
                codedOutputStreamM147388J.m147415I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.unknownFields = bVarM147505s.m147524i();
                throw th4;
            }
            this.unknownFields = bVarM147505s.m147524i();
            makeExtensionsImmutable();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TypeTable extends GeneratedMessageLite implements InterfaceC33863u {
        public static InterfaceC36238p<TypeTable> PARSER = new C36177a();
        private static final TypeTable defaultInstance;
        private int bitField0_;
        private int firstNullable_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private List<Type> type_;
        private final AbstractC36226d unknownFields;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable$a */
        public static class C36177a extends AbstractC36224b<TypeTable> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public TypeTable mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new TypeTable(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable$b */
        public static final class C36178b extends GeneratedMessageLite.AbstractC36213b<TypeTable, C36178b> implements InterfaceC33863u {

            /* renamed from: b */
            public int f135225b;

            /* renamed from: c */
            public List<Type> f135226c = Collections.EMPTY_LIST;

            /* renamed from: d */
            public int f135227d = -1;

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                for (int i11 = 0; i11 < m147165s(); i11++) {
                    if (!m147164r(i11).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: v, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36178b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                TypeTable typeTable = null;
                try {
                    try {
                        TypeTable typeTableMo146696d = TypeTable.PARSER.mo146696d(c36227e, c36228f);
                        if (typeTableMo146696d != null) {
                            mo146712g(typeTableMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        TypeTable typeTable2 = (TypeTable) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            typeTable = typeTable2;
                            if (typeTable != null) {
                                mo146712g(typeTable);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (typeTable != null) {
                    }
                    throw th;
                }
            }

            /* renamed from: o */
            public static C36178b m147157o() {
                return new C36178b();
            }

            /* renamed from: m */
            public TypeTable m147160m() {
                TypeTable typeTable = new TypeTable(this);
                int i11 = this.f135225b;
                if ((i11 & 1) == 1) {
                    this.f135226c = Collections.unmodifiableList(this.f135226c);
                    this.f135225b &= -2;
                }
                typeTable.type_ = this.f135226c;
                int i12 = (i11 & 2) != 2 ? 0 : 1;
                typeTable.firstNullable_ = this.f135227d;
                typeTable.bitField0_ = i12;
                return typeTable;
            }

            /* renamed from: p */
            public final void m147162p() {
                if ((this.f135225b & 1) != 1) {
                    this.f135226c = new ArrayList(this.f135226c);
                    this.f135225b |= 1;
                }
            }

            /* renamed from: r */
            public Type m147164r(int i11) {
                return this.f135226c.get(i11);
            }

            /* renamed from: s */
            public int m147165s() {
                return this.f135226c.size();
            }

            /* renamed from: w */
            public C36178b m147168w(int i11) {
                this.f135225b |= 2;
                this.f135227d = i11;
                return this;
            }

            public C36178b() {
                m147158t();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: l, reason: merged with bridge method [inline-methods] */
            public TypeTable build() {
                TypeTable typeTableM147160m = m147160m();
                if (typeTableM147160m.isInitialized()) {
                    return typeTableM147160m;
                }
                throw AbstractC36223a.a.m147482c(typeTableM147160m);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: n, reason: merged with bridge method [inline-methods] */
            public C36178b mo146800m() {
                return m147157o().mo146712g(m147160m());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: q, reason: merged with bridge method [inline-methods] */
            public TypeTable getDefaultInstanceForType() {
                return TypeTable.getDefaultInstance();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: u, reason: merged with bridge method [inline-methods] */
            public C36178b mo146712g(TypeTable typeTable) {
                if (typeTable == TypeTable.getDefaultInstance()) {
                    return this;
                }
                if (!typeTable.type_.isEmpty()) {
                    if (this.f135226c.isEmpty()) {
                        this.f135226c = typeTable.type_;
                        this.f135225b &= -2;
                    } else {
                        m147162p();
                        this.f135226c.addAll(typeTable.type_);
                    }
                }
                if (typeTable.hasFirstNullable()) {
                    m147168w(typeTable.getFirstNullable());
                }
                m147460j(m147459f().m147508c(typeTable.unknownFields));
                return this;
            }

            /* renamed from: t */
            private void m147158t() {
            }
        }

        public static C36178b newBuilder() {
            return C36178b.m147157o();
        }

        static {
            TypeTable typeTable = new TypeTable(true);
            defaultInstance = typeTable;
            typeTable.initFields();
        }

        public static TypeTable getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.type_ = Collections.EMPTY_LIST;
            this.firstNullable_ = -1;
        }

        public static C36178b newBuilder(TypeTable typeTable) {
            return newBuilder().mo146712g(typeTable);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public TypeTable getDefaultInstanceForType() {
            return defaultInstance;
        }

        public int getFirstNullable() {
            return this.firstNullable_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<TypeTable> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147403o = 0;
            for (int i12 = 0; i12 < this.type_.size(); i12++) {
                iM147403o += CodedOutputStream.m147407s(1, this.type_.get(i12));
            }
            if ((this.bitField0_ & 1) == 1) {
                iM147403o += CodedOutputStream.m147403o(2, this.firstNullable_);
            }
            int size = iM147403o + this.unknownFields.size();
            this.memoizedSerializedSize = size;
            return size;
        }

        public Type getType(int i11) {
            return this.type_.get(i11);
        }

        public int getTypeCount() {
            return this.type_.size();
        }

        public List<Type> getTypeList() {
            return this.type_;
        }

        public boolean hasFirstNullable() {
            return (this.bitField0_ & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            for (int i11 = 0; i11 < getTypeCount(); i11++) {
                if (!getType(i11).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36178b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36178b toBuilder() {
            return newBuilder(this);
        }

        private TypeTable(GeneratedMessageLite.AbstractC36213b abstractC36213b) {
            super(abstractC36213b);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36213b.m147459f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            for (int i11 = 0; i11 < this.type_.size(); i11++) {
                codedOutputStream.m147435d0(1, this.type_.get(i11));
            }
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.m147432a0(2, this.firstNullable_);
            }
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private TypeTable(boolean z11) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private TypeTable(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            boolean z12 = false;
            while (!z11) {
                try {
                    try {
                        int iM147539K = c36227e.m147539K();
                        if (iM147539K != 0) {
                            if (iM147539K == 10) {
                                if (!z12) {
                                    this.type_ = new ArrayList();
                                    z12 = true;
                                }
                                this.type_.add(c36227e.m147565u(Type.PARSER, c36228f));
                            } else if (iM147539K != 16) {
                                if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                }
                            } else {
                                this.bitField0_ |= 1;
                                this.firstNullable_ = c36227e.m147563s();
                            }
                        }
                        z11 = true;
                    } catch (Throwable th2) {
                        if (z12) {
                            this.type_ = Collections.unmodifiableList(this.type_);
                        }
                        try {
                            codedOutputStreamM147388J.m147415I();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.unknownFields = bVarM147505s.m147524i();
                            throw th3;
                        }
                        this.unknownFields = bVarM147505s.m147524i();
                        makeExtensionsImmutable();
                        throw th2;
                    }
                } catch (InvalidProtocolBufferException e11) {
                    throw e11.setUnfinishedMessage(this);
                } catch (IOException e12) {
                    throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                }
            }
            if (z12) {
                this.type_ = Collections.unmodifiableList(this.type_);
            }
            try {
                codedOutputStreamM147388J.m147415I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.unknownFields = bVarM147505s.m147524i();
                throw th4;
            }
            this.unknownFields = bVarM147505s.m147524i();
            makeExtensionsImmutable();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ValueParameter extends GeneratedMessageLite.ExtendableMessage<ValueParameter> implements InterfaceC33864v {
        public static InterfaceC36238p<ValueParameter> PARSER = new C36179a();
        private static final ValueParameter defaultInstance;
        private int bitField0_;
        private int flags_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private int name_;
        private int typeId_;
        private Type type_;
        private final AbstractC36226d unknownFields;
        private int varargElementTypeId_;
        private Type varargElementType_;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter$a */
        public static class C36179a extends AbstractC36224b<ValueParameter> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public ValueParameter mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new ValueParameter(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter$b */
        public static final class C36180b extends GeneratedMessageLite.AbstractC36214c<ValueParameter, C36180b> implements InterfaceC33864v {

            /* renamed from: d */
            public int f135228d;

            /* renamed from: e */
            public int f135229e;

            /* renamed from: f */
            public int f135230f;

            /* renamed from: h */
            public int f135232h;

            /* renamed from: j */
            public int f135234j;

            /* renamed from: g */
            public Type f135231g = Type.getDefaultInstance();

            /* renamed from: i */
            public Type f135233i = Type.getDefaultInstance();

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: D, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36180b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                ValueParameter valueParameter = null;
                try {
                    try {
                        ValueParameter valueParameterMo146696d = ValueParameter.PARSER.mo146696d(c36227e, c36228f);
                        if (valueParameterMo146696d != null) {
                            mo146712g(valueParameterMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        ValueParameter valueParameter2 = (ValueParameter) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            valueParameter = valueParameter2;
                            if (valueParameter != null) {
                                mo146712g(valueParameter);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (valueParameter != null) {
                    }
                    throw th;
                }
            }

            /* renamed from: u */
            public static C36180b m147172u() {
                return new C36180b();
            }

            /* renamed from: A */
            public boolean m147173A() {
                return (this.f135228d & 16) == 16;
            }

            /* renamed from: E */
            public C36180b m147176E(Type type) {
                if ((this.f135228d & 4) != 4 || this.f135231g == Type.getDefaultInstance()) {
                    this.f135231g = type;
                } else {
                    this.f135231g = Type.newBuilder(this.f135231g).mo146712g(type).m147100s();
                }
                this.f135228d |= 4;
                return this;
            }

            /* renamed from: F */
            public C36180b m147177F(Type type) {
                if ((this.f135228d & 16) != 16 || this.f135233i == Type.getDefaultInstance()) {
                    this.f135233i = type;
                } else {
                    this.f135233i = Type.newBuilder(this.f135233i).mo146712g(type).m147100s();
                }
                this.f135228d |= 16;
                return this;
            }

            /* renamed from: G */
            public C36180b m147178G(int i11) {
                this.f135228d |= 1;
                this.f135229e = i11;
                return this;
            }

            /* renamed from: H */
            public C36180b m147179H(int i11) {
                this.f135228d |= 2;
                this.f135230f = i11;
                return this;
            }

            /* renamed from: I */
            public C36180b m147180I(int i11) {
                this.f135228d |= 8;
                this.f135232h = i11;
                return this;
            }

            /* renamed from: J */
            public C36180b m147181J(int i11) {
                this.f135228d |= 32;
                this.f135234j = i11;
                return this;
            }

            /* renamed from: s */
            public ValueParameter m147183s() {
                ValueParameter valueParameter = new ValueParameter(this);
                int i11 = this.f135228d;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                valueParameter.flags_ = this.f135229e;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                valueParameter.name_ = this.f135230f;
                if ((i11 & 4) == 4) {
                    i12 |= 4;
                }
                valueParameter.type_ = this.f135231g;
                if ((i11 & 8) == 8) {
                    i12 |= 8;
                }
                valueParameter.typeId_ = this.f135232h;
                if ((i11 & 16) == 16) {
                    i12 |= 16;
                }
                valueParameter.varargElementType_ = this.f135233i;
                if ((i11 & 32) == 32) {
                    i12 |= 32;
                }
                valueParameter.varargElementTypeId_ = this.f135234j;
                valueParameter.bitField0_ = i12;
                return valueParameter;
            }

            /* renamed from: w */
            public Type m147186w() {
                return this.f135231g;
            }

            /* renamed from: x */
            public Type m147187x() {
                return this.f135233i;
            }

            /* renamed from: y */
            public boolean m147188y() {
                return (this.f135228d & 2) == 2;
            }

            /* renamed from: z */
            public boolean m147189z() {
                return (this.f135228d & 4) == 4;
            }

            public C36180b() {
                m147170B();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: C, reason: merged with bridge method [inline-methods] */
            public C36180b mo146712g(ValueParameter valueParameter) {
                if (valueParameter == ValueParameter.getDefaultInstance()) {
                    return this;
                }
                if (valueParameter.hasFlags()) {
                    m147178G(valueParameter.getFlags());
                }
                if (valueParameter.hasName()) {
                    m147179H(valueParameter.getName());
                }
                if (valueParameter.hasType()) {
                    m147176E(valueParameter.getType());
                }
                if (valueParameter.hasTypeId()) {
                    m147180I(valueParameter.getTypeId());
                }
                if (valueParameter.hasVarargElementType()) {
                    m147177F(valueParameter.getVarargElementType());
                }
                if (valueParameter.hasVarargElementTypeId()) {
                    m147181J(valueParameter.getVarargElementTypeId());
                }
                m147465p(valueParameter);
                m147460j(m147459f().m147508c(valueParameter.unknownFields));
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                if (!m147188y()) {
                    return false;
                }
                if (m147189z() && !m147186w().isInitialized()) {
                    return false;
                }
                if ((m147173A() && !m147187x().isInitialized()) || !m147464o()) {
                    return false;
                }
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public ValueParameter build() {
                ValueParameter valueParameterM147183s = m147183s();
                if (valueParameterM147183s.isInitialized()) {
                    return valueParameterM147183s;
                }
                throw AbstractC36223a.a.m147482c(valueParameterM147183s);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36214c
            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            public C36180b mo146800m() {
                return m147172u().mo146712g(m147183s());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: v, reason: merged with bridge method [inline-methods] */
            public ValueParameter getDefaultInstanceForType() {
                return ValueParameter.getDefaultInstance();
            }

            /* renamed from: B */
            private void m147170B() {
            }
        }

        private void initFields() {
            this.flags_ = 0;
            this.name_ = 0;
            this.type_ = Type.getDefaultInstance();
            this.typeId_ = 0;
            this.varargElementType_ = Type.getDefaultInstance();
            this.varargElementTypeId_ = 0;
        }

        public static C36180b newBuilder() {
            return C36180b.m147172u();
        }

        static {
            ValueParameter valueParameter = new ValueParameter(true);
            defaultInstance = valueParameter;
            valueParameter.initFields();
        }

        public static ValueParameter getDefaultInstance() {
            return defaultInstance;
        }

        public static C36180b newBuilder(ValueParameter valueParameter) {
            return newBuilder().mo146712g(valueParameter);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public ValueParameter getDefaultInstanceForType() {
            return defaultInstance;
        }

        public int getFlags() {
            return this.flags_;
        }

        public int getName() {
            return this.name_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<ValueParameter> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147403o = (this.bitField0_ & 1) == 1 ? CodedOutputStream.m147403o(1, this.flags_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                iM147403o += CodedOutputStream.m147403o(2, this.name_);
            }
            if ((this.bitField0_ & 4) == 4) {
                iM147403o += CodedOutputStream.m147407s(3, this.type_);
            }
            if ((this.bitField0_ & 16) == 16) {
                iM147403o += CodedOutputStream.m147407s(4, this.varargElementType_);
            }
            if ((this.bitField0_ & 8) == 8) {
                iM147403o += CodedOutputStream.m147403o(5, this.typeId_);
            }
            if ((this.bitField0_ & 32) == 32) {
                iM147403o += CodedOutputStream.m147403o(6, this.varargElementTypeId_);
            }
            int iExtensionsSerializedSize = iM147403o + extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = iExtensionsSerializedSize;
            return iExtensionsSerializedSize;
        }

        public Type getType() {
            return this.type_;
        }

        public int getTypeId() {
            return this.typeId_;
        }

        public Type getVarargElementType() {
            return this.varargElementType_;
        }

        public int getVarargElementTypeId() {
            return this.varargElementTypeId_;
        }

        public boolean hasFlags() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasName() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasType() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasTypeId() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasVarargElementType() {
            return (this.bitField0_ & 16) == 16;
        }

        public boolean hasVarargElementTypeId() {
            return (this.bitField0_ & 32) == 32;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            if (!hasName()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (hasType() && !getType().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (hasVarargElementType() && !getVarargElementType().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (extensionsAreInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36180b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36180b toBuilder() {
            return newBuilder(this);
        }

        private ValueParameter(GeneratedMessageLite.AbstractC36214c<ValueParameter, ?> abstractC36214c) {
            super(abstractC36214c);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36214c.m147459f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.C36211a c36211aNewExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.m147432a0(1, this.flags_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.m147432a0(2, this.name_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.m147435d0(3, this.type_);
            }
            if ((this.bitField0_ & 16) == 16) {
                codedOutputStream.m147435d0(4, this.varargElementType_);
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.m147432a0(5, this.typeId_);
            }
            if ((this.bitField0_ & 32) == 32) {
                codedOutputStream.m147432a0(6, this.varargElementTypeId_);
            }
            c36211aNewExtensionWriter.m147458a(200, codedOutputStream);
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private ValueParameter(boolean z11) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        private ValueParameter(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            Type.C36171b builder;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            while (!z11) {
                try {
                    try {
                        int iM147539K = c36227e.m147539K();
                        if (iM147539K != 0) {
                            if (iM147539K == 8) {
                                this.bitField0_ |= 1;
                                this.flags_ = c36227e.m147563s();
                            } else if (iM147539K != 16) {
                                if (iM147539K == 26) {
                                    builder = (this.bitField0_ & 4) == 4 ? this.type_.toBuilder() : null;
                                    Type type = (Type) c36227e.m147565u(Type.PARSER, c36228f);
                                    this.type_ = type;
                                    if (builder != null) {
                                        builder.mo146712g(type);
                                        this.type_ = builder.m147100s();
                                    }
                                    this.bitField0_ |= 4;
                                } else if (iM147539K == 34) {
                                    builder = (this.bitField0_ & 16) == 16 ? this.varargElementType_.toBuilder() : null;
                                    Type type2 = (Type) c36227e.m147565u(Type.PARSER, c36228f);
                                    this.varargElementType_ = type2;
                                    if (builder != null) {
                                        builder.mo146712g(type2);
                                        this.varargElementType_ = builder.m147100s();
                                    }
                                    this.bitField0_ |= 16;
                                } else if (iM147539K == 40) {
                                    this.bitField0_ |= 8;
                                    this.typeId_ = c36227e.m147563s();
                                } else if (iM147539K != 48) {
                                    if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                    }
                                } else {
                                    this.bitField0_ |= 32;
                                    this.varargElementTypeId_ = c36227e.m147563s();
                                }
                            } else {
                                this.bitField0_ |= 2;
                                this.name_ = c36227e.m147563s();
                            }
                        }
                        z11 = true;
                    } catch (Throwable th2) {
                        try {
                            codedOutputStreamM147388J.m147415I();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.unknownFields = bVarM147505s.m147524i();
                            throw th3;
                        }
                        this.unknownFields = bVarM147505s.m147524i();
                        makeExtensionsImmutable();
                        throw th2;
                    }
                } catch (InvalidProtocolBufferException e11) {
                    throw e11.setUnfinishedMessage(this);
                } catch (IOException e12) {
                    throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                }
            }
            try {
                codedOutputStreamM147388J.m147415I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.unknownFields = bVarM147505s.m147524i();
                throw th4;
            }
            this.unknownFields = bVarM147505s.m147524i();
            makeExtensionsImmutable();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class VersionRequirement extends GeneratedMessageLite implements InterfaceC33865w {
        public static InterfaceC36238p<VersionRequirement> PARSER = new C36183a();
        private static final VersionRequirement defaultInstance;
        private int bitField0_;
        private int errorCode_;
        private Level level_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private int message_;
        private final AbstractC36226d unknownFields;
        private int versionFull_;
        private VersionKind versionKind_;
        private int version_;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum Level implements C36230h.a {
            WARNING(0, 0),
            ERROR(1, 1),
            HIDDEN(2, 2);

            private static C36230h.b<Level> internalValueMap = new C36181a();
            private final int value;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirement$Level$a */
            public static class C36181a implements C36230h.b<Level> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.b
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public Level mo146694a(int i11) {
                    return Level.valueOf(i11);
                }
            }

            public static Level valueOf(int i11) {
                if (i11 == 0) {
                    return WARNING;
                }
                if (i11 == 1) {
                    return ERROR;
                }
                if (i11 != 2) {
                    return null;
                }
                return HIDDEN;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.a
            public final int getNumber() {
                return this.value;
            }

            Level(int i11, int i12) {
                this.value = i12;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum VersionKind implements C36230h.a {
            LANGUAGE_VERSION(0, 0),
            COMPILER_VERSION(1, 1),
            API_VERSION(2, 2);

            private static C36230h.b<VersionKind> internalValueMap = new C36182a();
            private final int value;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirement$VersionKind$a */
            public static class C36182a implements C36230h.b<VersionKind> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.b
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public VersionKind mo146694a(int i11) {
                    return VersionKind.valueOf(i11);
                }
            }

            public static VersionKind valueOf(int i11) {
                if (i11 == 0) {
                    return LANGUAGE_VERSION;
                }
                if (i11 == 1) {
                    return COMPILER_VERSION;
                }
                if (i11 != 2) {
                    return null;
                }
                return API_VERSION;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.a
            public final int getNumber() {
                return this.value;
            }

            VersionKind(int i11, int i12) {
                this.value = i12;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirement$a */
        public static class C36183a extends AbstractC36224b<VersionRequirement> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public VersionRequirement mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new VersionRequirement(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirement$b */
        public static final class C36184b extends GeneratedMessageLite.AbstractC36213b<VersionRequirement, C36184b> implements InterfaceC33865w {

            /* renamed from: b */
            public int f135235b;

            /* renamed from: c */
            public int f135236c;

            /* renamed from: d */
            public int f135237d;

            /* renamed from: f */
            public int f135239f;

            /* renamed from: g */
            public int f135240g;

            /* renamed from: e */
            public Level f135238e = Level.ERROR;

            /* renamed from: h */
            public VersionKind f135241h = VersionKind.LANGUAGE_VERSION;

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: s, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36184b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                VersionRequirement versionRequirement = null;
                try {
                    try {
                        VersionRequirement versionRequirementMo146696d = VersionRequirement.PARSER.mo146696d(c36227e, c36228f);
                        if (versionRequirementMo146696d != null) {
                            mo146712g(versionRequirementMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        VersionRequirement versionRequirement2 = (VersionRequirement) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            versionRequirement = versionRequirement2;
                            if (versionRequirement != null) {
                                mo146712g(versionRequirement);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (versionRequirement != null) {
                    }
                    throw th;
                }
            }

            /* renamed from: o */
            public static C36184b m147194o() {
                return new C36184b();
            }

            /* renamed from: m */
            public VersionRequirement m147197m() {
                VersionRequirement versionRequirement = new VersionRequirement(this);
                int i11 = this.f135235b;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                versionRequirement.version_ = this.f135236c;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                versionRequirement.versionFull_ = this.f135237d;
                if ((i11 & 4) == 4) {
                    i12 |= 4;
                }
                versionRequirement.level_ = this.f135238e;
                if ((i11 & 8) == 8) {
                    i12 |= 8;
                }
                versionRequirement.errorCode_ = this.f135239f;
                if ((i11 & 16) == 16) {
                    i12 |= 16;
                }
                versionRequirement.message_ = this.f135240g;
                if ((i11 & 32) == 32) {
                    i12 |= 32;
                }
                versionRequirement.versionKind_ = this.f135241h;
                versionRequirement.bitField0_ = i12;
                return versionRequirement;
            }

            /* renamed from: t */
            public C36184b m147202t(int i11) {
                this.f135235b |= 8;
                this.f135239f = i11;
                return this;
            }

            /* renamed from: v */
            public C36184b m147204v(int i11) {
                this.f135235b |= 16;
                this.f135240g = i11;
                return this;
            }

            /* renamed from: w */
            public C36184b m147205w(int i11) {
                this.f135235b |= 1;
                this.f135236c = i11;
                return this;
            }

            /* renamed from: x */
            public C36184b m147206x(int i11) {
                this.f135235b |= 2;
                this.f135237d = i11;
                return this;
            }

            public C36184b() {
                m147195q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: l, reason: merged with bridge method [inline-methods] */
            public VersionRequirement build() {
                VersionRequirement versionRequirementM147197m = m147197m();
                if (versionRequirementM147197m.isInitialized()) {
                    return versionRequirementM147197m;
                }
                throw AbstractC36223a.a.m147482c(versionRequirementM147197m);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: n, reason: merged with bridge method [inline-methods] */
            public C36184b mo146800m() {
                return m147194o().mo146712g(m147197m());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: p, reason: merged with bridge method [inline-methods] */
            public VersionRequirement getDefaultInstanceForType() {
                return VersionRequirement.getDefaultInstance();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public C36184b mo146712g(VersionRequirement versionRequirement) {
                if (versionRequirement == VersionRequirement.getDefaultInstance()) {
                    return this;
                }
                if (versionRequirement.hasVersion()) {
                    m147205w(versionRequirement.getVersion());
                }
                if (versionRequirement.hasVersionFull()) {
                    m147206x(versionRequirement.getVersionFull());
                }
                if (versionRequirement.hasLevel()) {
                    m147203u(versionRequirement.getLevel());
                }
                if (versionRequirement.hasErrorCode()) {
                    m147202t(versionRequirement.getErrorCode());
                }
                if (versionRequirement.hasMessage()) {
                    m147204v(versionRequirement.getMessage());
                }
                if (versionRequirement.hasVersionKind()) {
                    m147207y(versionRequirement.getVersionKind());
                }
                m147460j(m147459f().m147508c(versionRequirement.unknownFields));
                return this;
            }

            /* renamed from: u */
            public C36184b m147203u(Level level) {
                level.getClass();
                this.f135235b |= 4;
                this.f135238e = level;
                return this;
            }

            /* renamed from: y */
            public C36184b m147207y(VersionKind versionKind) {
                versionKind.getClass();
                this.f135235b |= 32;
                this.f135241h = versionKind;
                return this;
            }

            /* renamed from: q */
            private void m147195q() {
            }
        }

        private void initFields() {
            this.version_ = 0;
            this.versionFull_ = 0;
            this.level_ = Level.ERROR;
            this.errorCode_ = 0;
            this.message_ = 0;
            this.versionKind_ = VersionKind.LANGUAGE_VERSION;
        }

        public static C36184b newBuilder() {
            return C36184b.m147194o();
        }

        static {
            VersionRequirement versionRequirement = new VersionRequirement(true);
            defaultInstance = versionRequirement;
            versionRequirement.initFields();
        }

        public static VersionRequirement getDefaultInstance() {
            return defaultInstance;
        }

        public static C36184b newBuilder(VersionRequirement versionRequirement) {
            return newBuilder().mo146712g(versionRequirement);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public VersionRequirement getDefaultInstanceForType() {
            return defaultInstance;
        }

        public int getErrorCode() {
            return this.errorCode_;
        }

        public Level getLevel() {
            return this.level_;
        }

        public int getMessage() {
            return this.message_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<VersionRequirement> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147403o = (this.bitField0_ & 1) == 1 ? CodedOutputStream.m147403o(1, this.version_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                iM147403o += CodedOutputStream.m147403o(2, this.versionFull_);
            }
            if ((this.bitField0_ & 4) == 4) {
                iM147403o += CodedOutputStream.m147396h(3, this.level_.getNumber());
            }
            if ((this.bitField0_ & 8) == 8) {
                iM147403o += CodedOutputStream.m147403o(4, this.errorCode_);
            }
            if ((this.bitField0_ & 16) == 16) {
                iM147403o += CodedOutputStream.m147403o(5, this.message_);
            }
            if ((this.bitField0_ & 32) == 32) {
                iM147403o += CodedOutputStream.m147396h(6, this.versionKind_.getNumber());
            }
            int size = iM147403o + this.unknownFields.size();
            this.memoizedSerializedSize = size;
            return size;
        }

        public int getVersion() {
            return this.version_;
        }

        public int getVersionFull() {
            return this.versionFull_;
        }

        public VersionKind getVersionKind() {
            return this.versionKind_;
        }

        public boolean hasErrorCode() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasLevel() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasMessage() {
            return (this.bitField0_ & 16) == 16;
        }

        public boolean hasVersion() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasVersionFull() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasVersionKind() {
            return (this.bitField0_ & 32) == 32;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36184b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36184b toBuilder() {
            return newBuilder(this);
        }

        private VersionRequirement(GeneratedMessageLite.AbstractC36213b abstractC36213b) {
            super(abstractC36213b);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36213b.m147459f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.m147432a0(1, this.version_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.m147432a0(2, this.versionFull_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.m147424S(3, this.level_.getNumber());
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.m147432a0(4, this.errorCode_);
            }
            if ((this.bitField0_ & 16) == 16) {
                codedOutputStream.m147432a0(5, this.message_);
            }
            if ((this.bitField0_ & 32) == 32) {
                codedOutputStream.m147424S(6, this.versionKind_.getNumber());
            }
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private VersionRequirement(boolean z11) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        private VersionRequirement(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            while (!z11) {
                try {
                    try {
                        int iM147539K = c36227e.m147539K();
                        if (iM147539K != 0) {
                            if (iM147539K == 8) {
                                this.bitField0_ |= 1;
                                this.version_ = c36227e.m147563s();
                            } else if (iM147539K == 16) {
                                this.bitField0_ |= 2;
                                this.versionFull_ = c36227e.m147563s();
                            } else if (iM147539K == 24) {
                                int iM147558n = c36227e.m147558n();
                                Level levelValueOf = Level.valueOf(iM147558n);
                                if (levelValueOf == null) {
                                    codedOutputStreamM147388J.m147446o0(iM147539K);
                                    codedOutputStreamM147388J.m147446o0(iM147558n);
                                } else {
                                    this.bitField0_ |= 4;
                                    this.level_ = levelValueOf;
                                }
                            } else if (iM147539K == 32) {
                                this.bitField0_ |= 8;
                                this.errorCode_ = c36227e.m147563s();
                            } else if (iM147539K == 40) {
                                this.bitField0_ |= 16;
                                this.message_ = c36227e.m147563s();
                            } else if (iM147539K != 48) {
                                if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                }
                            } else {
                                int iM147558n2 = c36227e.m147558n();
                                VersionKind versionKindValueOf = VersionKind.valueOf(iM147558n2);
                                if (versionKindValueOf == null) {
                                    codedOutputStreamM147388J.m147446o0(iM147539K);
                                    codedOutputStreamM147388J.m147446o0(iM147558n2);
                                } else {
                                    this.bitField0_ |= 32;
                                    this.versionKind_ = versionKindValueOf;
                                }
                            }
                        }
                        z11 = true;
                    } catch (Throwable th2) {
                        try {
                            codedOutputStreamM147388J.m147415I();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.unknownFields = bVarM147505s.m147524i();
                            throw th3;
                        }
                        this.unknownFields = bVarM147505s.m147524i();
                        makeExtensionsImmutable();
                        throw th2;
                    }
                } catch (InvalidProtocolBufferException e11) {
                    throw e11.setUnfinishedMessage(this);
                } catch (IOException e12) {
                    throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                }
            }
            try {
                codedOutputStreamM147388J.m147415I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.unknownFields = bVarM147505s.m147524i();
                throw th4;
            }
            this.unknownFields = bVarM147505s.m147524i();
            makeExtensionsImmutable();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class VersionRequirementTable extends GeneratedMessageLite implements InterfaceC33866x {
        public static InterfaceC36238p<VersionRequirementTable> PARSER = new C36185a();
        private static final VersionRequirementTable defaultInstance;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private List<VersionRequirement> requirement_;
        private final AbstractC36226d unknownFields;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirementTable$a */
        public static class C36185a extends AbstractC36224b<VersionRequirementTable> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public VersionRequirementTable mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new VersionRequirementTable(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirementTable$b */
        public static final class C36186b extends GeneratedMessageLite.AbstractC36213b<VersionRequirementTable, C36186b> implements InterfaceC33866x {

            /* renamed from: b */
            public int f135242b;

            /* renamed from: c */
            public List<VersionRequirement> f135243c = Collections.EMPTY_LIST;

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36186b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                VersionRequirementTable versionRequirementTable = null;
                try {
                    try {
                        VersionRequirementTable versionRequirementTableMo146696d = VersionRequirementTable.PARSER.mo146696d(c36227e, c36228f);
                        if (versionRequirementTableMo146696d != null) {
                            mo146712g(versionRequirementTableMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        VersionRequirementTable versionRequirementTable2 = (VersionRequirementTable) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            versionRequirementTable = versionRequirementTable2;
                            if (versionRequirementTable != null) {
                                mo146712g(versionRequirementTable);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (versionRequirementTable != null) {
                    }
                    throw th;
                }
            }

            /* renamed from: o */
            public static C36186b m147210o() {
                return new C36186b();
            }

            /* renamed from: m */
            public VersionRequirementTable m147213m() {
                VersionRequirementTable versionRequirementTable = new VersionRequirementTable(this);
                if ((this.f135242b & 1) == 1) {
                    this.f135243c = Collections.unmodifiableList(this.f135243c);
                    this.f135242b &= -2;
                }
                versionRequirementTable.requirement_ = this.f135243c;
                return versionRequirementTable;
            }

            /* renamed from: p */
            public final void m147215p() {
                if ((this.f135242b & 1) != 1) {
                    this.f135243c = new ArrayList(this.f135243c);
                    this.f135242b |= 1;
                }
            }

            public C36186b() {
                m147211r();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: l, reason: merged with bridge method [inline-methods] */
            public VersionRequirementTable build() {
                VersionRequirementTable versionRequirementTableM147213m = m147213m();
                if (versionRequirementTableM147213m.isInitialized()) {
                    return versionRequirementTableM147213m;
                }
                throw AbstractC36223a.a.m147482c(versionRequirementTableM147213m);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: n, reason: merged with bridge method [inline-methods] */
            public C36186b mo146800m() {
                return m147210o().mo146712g(m147213m());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: q, reason: merged with bridge method [inline-methods] */
            public VersionRequirementTable getDefaultInstanceForType() {
                return VersionRequirementTable.getDefaultInstance();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: s, reason: merged with bridge method [inline-methods] */
            public C36186b mo146712g(VersionRequirementTable versionRequirementTable) {
                if (versionRequirementTable == VersionRequirementTable.getDefaultInstance()) {
                    return this;
                }
                if (!versionRequirementTable.requirement_.isEmpty()) {
                    if (this.f135243c.isEmpty()) {
                        this.f135243c = versionRequirementTable.requirement_;
                        this.f135242b &= -2;
                    } else {
                        m147215p();
                        this.f135243c.addAll(versionRequirementTable.requirement_);
                    }
                }
                m147460j(m147459f().m147508c(versionRequirementTable.unknownFields));
                return this;
            }

            /* renamed from: r */
            private void m147211r() {
            }
        }

        public static C36186b newBuilder() {
            return C36186b.m147210o();
        }

        static {
            VersionRequirementTable versionRequirementTable = new VersionRequirementTable(true);
            defaultInstance = versionRequirementTable;
            versionRequirementTable.initFields();
        }

        public static VersionRequirementTable getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.requirement_ = Collections.EMPTY_LIST;
        }

        public static C36186b newBuilder(VersionRequirementTable versionRequirementTable) {
            return newBuilder().mo146712g(versionRequirementTable);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public VersionRequirementTable getDefaultInstanceForType() {
            return defaultInstance;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<VersionRequirementTable> getParserForType() {
            return PARSER;
        }

        public int getRequirementCount() {
            return this.requirement_.size();
        }

        public List<VersionRequirement> getRequirementList() {
            return this.requirement_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147407s = 0;
            for (int i12 = 0; i12 < this.requirement_.size(); i12++) {
                iM147407s += CodedOutputStream.m147407s(1, this.requirement_.get(i12));
            }
            int size = iM147407s + this.unknownFields.size();
            this.memoizedSerializedSize = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36186b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36186b toBuilder() {
            return newBuilder(this);
        }

        private VersionRequirementTable(GeneratedMessageLite.AbstractC36213b abstractC36213b) {
            super(abstractC36213b);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36213b.m147459f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            for (int i11 = 0; i11 < this.requirement_.size(); i11++) {
                codedOutputStream.m147435d0(1, this.requirement_.get(i11));
            }
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private VersionRequirementTable(boolean z11) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private VersionRequirementTable(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            boolean z12 = false;
            while (!z11) {
                try {
                    try {
                        try {
                            int iM147539K = c36227e.m147539K();
                            if (iM147539K != 0) {
                                if (iM147539K != 10) {
                                    if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                    }
                                } else {
                                    if (!z12) {
                                        this.requirement_ = new ArrayList();
                                        z12 = true;
                                    }
                                    this.requirement_.add(c36227e.m147565u(VersionRequirement.PARSER, c36228f));
                                }
                            }
                            z11 = true;
                        } catch (InvalidProtocolBufferException e11) {
                            throw e11.setUnfinishedMessage(this);
                        }
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    if (z12) {
                        this.requirement_ = Collections.unmodifiableList(this.requirement_);
                    }
                    try {
                        codedOutputStreamM147388J.m147415I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.unknownFields = bVarM147505s.m147524i();
                        throw th3;
                    }
                    this.unknownFields = bVarM147505s.m147524i();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            if (z12) {
                this.requirement_ = Collections.unmodifiableList(this.requirement_);
            }
            try {
                codedOutputStreamM147388J.m147415I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.unknownFields = bVarM147505s.m147524i();
                throw th4;
            }
            this.unknownFields = bVarM147505s.m147524i();
            makeExtensionsImmutable();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Visibility implements C36230h.a {
        INTERNAL(0, 0),
        PRIVATE(1, 1),
        PROTECTED(2, 2),
        PUBLIC(3, 3),
        PRIVATE_TO_THIS(4, 4),
        LOCAL(5, 5);

        private static C36230h.b<Visibility> internalValueMap = new C36187a();
        private final int value;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Visibility$a */
        public static class C36187a implements C36230h.b<Visibility> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.b
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Visibility mo146694a(int i11) {
                return Visibility.valueOf(i11);
            }
        }

        public static Visibility valueOf(int i11) {
            if (i11 == 0) {
                return INTERNAL;
            }
            if (i11 == 1) {
                return PRIVATE;
            }
            if (i11 == 2) {
                return PROTECTED;
            }
            if (i11 == 3) {
                return PUBLIC;
            }
            if (i11 == 4) {
                return PRIVATE_TO_THIS;
            }
            if (i11 != 5) {
                return null;
            }
            return LOCAL;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.a
        public final int getNumber() {
            return this.value;
        }

        Visibility(int i11, int i12) {
            this.value = i12;
        }
    }
}
