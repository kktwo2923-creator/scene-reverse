package a;

import com.omarea.model.FasAction;

/* loaded from: classes.dex */
public abstract /* synthetic */ class hr0 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f219a;

    static {
        int[] iArr = new int[FasAction.values().length];
        try {
            iArr[FasAction.None.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FasAction.FreqUp.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FasAction.FreqDown.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[FasAction.LightBoost.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[FasAction.RecBoost.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[FasAction.ExitBoost.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[FasAction.ThreadBoost.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        f219a = iArr;
    }
}
