package androidx.constraintlayout.core.parser;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class CLParser {
    static boolean DEBUG;
    private boolean hasComment = false;
    private int lineNumber;
    private String mContent;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum TYPE {
        UNKNOWN,
        OBJECT,
        ARRAY,
        NUMBER,
        STRING,
        KEY,
        TOKEN
    }

    public static CLObject parse(String str) throws CLParsingException {
        return new CLParser(str).parse();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.constraintlayout.core.parser.CLParser$1 */
    public static /* synthetic */ class C10111 {
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE;

        static {
            int[] iArr = new int[TYPE.values().length];
            $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE = iArr;
            try {
                iArr[TYPE.OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[TYPE.ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[TYPE.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[TYPE.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[TYPE.KEY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[TYPE.TOKEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private CLElement createElement(CLElement cLElement, int i11, TYPE type, boolean z11, char[] cArr) {
        CLElement cLElementAllocate;
        if (DEBUG) {
            System.out.println("CREATE " + type + " at " + cArr[i11]);
        }
        switch (C10111.$SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[type.ordinal()]) {
            case 1:
                cLElementAllocate = CLObject.allocate(cArr);
                i11++;
                break;
            case 2:
                cLElementAllocate = CLArray.allocate(cArr);
                i11++;
                break;
            case 3:
                cLElementAllocate = CLString.allocate(cArr);
                break;
            case 4:
                cLElementAllocate = CLNumber.allocate(cArr);
                break;
            case 5:
                cLElementAllocate = CLKey.allocate(cArr);
                break;
            case 6:
                cLElementAllocate = CLToken.allocate(cArr);
                break;
            default:
                cLElementAllocate = null;
                break;
        }
        if (cLElementAllocate == null) {
            return null;
        }
        cLElementAllocate.setLine(this.lineNumber);
        if (z11) {
            cLElementAllocate.setStart(i11);
        }
        if (cLElement instanceof CLContainer) {
            cLElementAllocate.setContainer((CLContainer) cLElement);
        }
        return cLElementAllocate;
    }

    private CLElement getNextJsonElement(int i11, char c11, CLElement cLElement, char[] cArr) throws CLParsingException {
        if (c11 != '\t' && c11 != '\n' && c11 != '\r' && c11 != ' ') {
            if (c11 == '\"' || c11 == '\'') {
                return cLElement instanceof CLObject ? createElement(cLElement, i11, TYPE.KEY, true, cArr) : createElement(cLElement, i11, TYPE.STRING, true, cArr);
            }
            if (c11 == '[') {
                return createElement(cLElement, i11, TYPE.ARRAY, true, cArr);
            }
            if (c11 != ']') {
                if (c11 == '{') {
                    return createElement(cLElement, i11, TYPE.OBJECT, true, cArr);
                }
                if (c11 != '}') {
                    switch (c11) {
                        case '+':
                        case '-':
                        case '.':
                        case '0':
                        case '1':
                        case '2':
                        case '3':
                        case '4':
                        case '5':
                        case '6':
                        case '7':
                        case '8':
                        case '9':
                            return createElement(cLElement, i11, TYPE.NUMBER, true, cArr);
                        case ',':
                        case ':':
                            break;
                        case '/':
                            int i12 = i11 + 1;
                            if (i12 >= cArr.length || cArr[i12] != '/') {
                                return cLElement;
                            }
                            this.hasComment = true;
                            return cLElement;
                        default:
                            if (!(cLElement instanceof CLContainer) || (cLElement instanceof CLObject)) {
                                return createElement(cLElement, i11, TYPE.KEY, true, cArr);
                            }
                            CLElement cLElementCreateElement = createElement(cLElement, i11, TYPE.TOKEN, true, cArr);
                            CLToken cLToken = (CLToken) cLElementCreateElement;
                            if (cLToken.validate(c11, i11)) {
                                return cLElementCreateElement;
                            }
                            throw new CLParsingException("incorrect token <" + c11 + "> at line " + this.lineNumber, cLToken);
                    }
                }
            }
            cLElement.setEnd(i11 - 1);
            CLElement container = cLElement.getContainer();
            container.setEnd(i11);
            return container;
        }
        return cLElement;
    }

    public CLObject parse() throws CLParsingException {
        char[] charArray = this.mContent.toCharArray();
        int length = charArray.length;
        int i11 = 1;
        this.lineNumber = 1;
        boolean z11 = false;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                i12 = -1;
                break;
            }
            char c11 = charArray[i12];
            if (c11 == '{') {
                break;
            }
            if (c11 == '\n') {
                this.lineNumber++;
            }
            i12++;
        }
        if (i12 == -1) {
            throw new CLParsingException("invalid json content", null);
        }
        CLObject cLObjectAllocate = CLObject.allocate(charArray);
        cLObjectAllocate.setLine(this.lineNumber);
        cLObjectAllocate.setStart(i12);
        int i13 = i12 + 1;
        CLElement container = cLObjectAllocate;
        while (i13 < length) {
            char c12 = charArray[i13];
            if (c12 == '\n') {
                this.lineNumber += i11;
            }
            if (this.hasComment) {
                if (c12 == '\n') {
                    this.hasComment = z11;
                } else {
                    i13++;
                    i11 = 1;
                    z11 = false;
                }
            }
            if (container == null) {
                break;
            }
            if (container.isDone()) {
                container = getNextJsonElement(i13, c12, container, charArray);
            } else if (container instanceof CLObject) {
                if (c12 == '}') {
                    container.setEnd(i13 - 1);
                } else {
                    container = getNextJsonElement(i13, c12, container, charArray);
                }
            } else if (!(container instanceof CLArray)) {
                boolean z12 = container instanceof CLString;
                if (z12) {
                    long j11 = container.start;
                    if (charArray[(int) j11] == c12) {
                        container.setStart(j11 + 1);
                        container.setEnd(i13 - 1);
                    }
                } else {
                    if (container instanceof CLToken) {
                        CLToken cLToken = (CLToken) container;
                        if (!cLToken.validate(c12, i13)) {
                            throw new CLParsingException("parsing incorrect token " + cLToken.content() + " at line " + this.lineNumber, cLToken);
                        }
                    }
                    if ((container instanceof CLKey) || z12) {
                        long j12 = container.start;
                        char c13 = charArray[(int) j12];
                        if ((c13 == '\'' || c13 == '\"') && c13 == c12) {
                            container.setStart(j12 + 1);
                            container.setEnd(i13 - 1);
                        }
                    }
                    if (!container.isDone() && (c12 == '}' || c12 == ']' || c12 == ',' || c12 == ' ' || c12 == '\t' || c12 == '\r' || c12 == '\n' || c12 == ':')) {
                        long j13 = i13 - 1;
                        container.setEnd(j13);
                        if (c12 == '}' || c12 == ']') {
                            container = container.getContainer();
                            container.setEnd(j13);
                            if (container instanceof CLKey) {
                                container = container.getContainer();
                                container.setEnd(j13);
                            }
                        }
                    }
                    if (!container.isDone() && (!(container instanceof CLKey) || ((CLKey) container).mElements.size() > 0)) {
                        container = container.getContainer();
                    }
                    i13++;
                    i11 = 1;
                    z11 = false;
                }
            } else if (c12 == ']') {
                container.setEnd(i13 - 1);
            } else {
                container = getNextJsonElement(i13, c12, container, charArray);
            }
            if (!container.isDone()) {
            }
            i13++;
            i11 = 1;
            z11 = false;
        }
        while (container != null && !container.isDone()) {
            if (container instanceof CLString) {
                container.setStart(((int) container.start) + 1);
            }
            container.setEnd(length - 1);
            container = container.getContainer();
        }
        if (DEBUG) {
            System.out.println("Root: " + cLObjectAllocate.toJSON());
        }
        return cLObjectAllocate;
    }

    public CLParser(String str) {
        this.mContent = str;
    }
}
