package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;

/* loaded from: classes.dex */
public final class c4 extends tx0 implements as0 {
    public static final c4 e = new c4(0);
    public static final c4 f = new c4(1);
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c4(int i) {
        super(2);
        this.d = i;
    }

    public final Integer a(AppInfo appInfo, AppInfo appInfo2) {
        String obj;
        String obj2;
        String obj3;
        String obj4;
        int i = 1;
        int i2 = 0;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                try {
                    obj = appInfo.stateTags.toString();
                    obj2 = appInfo2.stateTags.toString();
                } catch (Exception unused) {
                }
                if (obj.compareTo(obj2) >= 0) {
                    if (obj.compareTo(obj2) <= 0) {
                        String packageName = appInfo.getPackageName();
                        String packageName2 = appInfo2.getPackageName();
                        if (packageName.compareTo(packageName2) >= 0) {
                            if (packageName.compareTo(packageName2) <= 0) {
                                i = 0;
                            }
                        }
                    }
                    i2 = i;
                    return Integer.valueOf(i2);
                }
                i = -1;
                i2 = i;
                return Integer.valueOf(i2);
            default:
                try {
                    obj3 = appInfo.stateTags.toString();
                    obj4 = appInfo2.stateTags.toString();
                } catch (Exception unused2) {
                }
                if (obj3.compareTo(obj4) >= 0) {
                    if (obj3.compareTo(obj4) <= 0) {
                        String packageName3 = appInfo.getPackageName();
                        String packageName4 = appInfo2.getPackageName();
                        if (packageName3.compareTo(packageName4) >= 0) {
                            if (packageName3.compareTo(packageName4) <= 0) {
                                i = 0;
                            }
                        }
                    }
                    i2 = i;
                    return Integer.valueOf(i2);
                }
                i = -1;
                i2 = i;
                return Integer.valueOf(i2);
        }
    }

    @Override // a.as0
    public final /* bridge */ /* synthetic */ Object g(Object obj, Object obj2) {
        switch (this.d) {
        }
        return a((AppInfo) obj, (AppInfo) obj2);
    }
}
