package a;

/* loaded from: classes.dex */
public abstract /* synthetic */ class i40 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f237a;

    static {
        int[] iArr = new int[dy0.values().length];
        try {
            iArr[dy0.ON_CREATE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dy0.ON_START.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[dy0.ON_RESUME.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[dy0.ON_PAUSE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[dy0.ON_STOP.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[dy0.ON_DESTROY.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[dy0.ON_ANY.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        f237a = iArr;
    }
}
