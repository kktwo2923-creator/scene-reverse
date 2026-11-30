package a;

import com.omarea.model.AppInfo;

/* loaded from: classes.dex */
public abstract /* synthetic */ class na0 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f406a;

    static {
        int[] iArr = new int[AppInfo.AppType.values().length];
        try {
            iArr[AppInfo.AppType.USER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AppInfo.AppType.SYSTEM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AppInfo.AppType.BACKUPFILE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f406a = iArr;
    }
}
