package a;

import android.accessibilityservice.AccessibilityService;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.AccessibilitySceneMode;
import com.omarea.vtools.R;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

/* loaded from: classes.dex */
public final class uh0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f618a;

    public /* synthetic */ uh0(int i) {
        this.f618a = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uh0(int i, int i2) {
        this(0);
        this.f618a = i;
        switch (i) {
            case 1:
                this(1);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                this(2);
                break;
            case 3:
                this(3);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                this(4);
                break;
            case 5:
                this(5);
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                this(6);
                break;
            case 7:
                this(7);
                break;
            case 8:
                this(8);
                break;
            case 9:
                this(9);
                break;
            case 10:
                this(10);
                break;
            case 11:
                this(11);
                break;
            case 12:
                this(12);
                break;
            default:
                switch (i) {
                    case 22:
                        this(22);
                        break;
                    case 23:
                        this(23);
                        break;
                    case 24:
                        this(24);
                        break;
                    case 25:
                        this(25);
                        break;
                    case 26:
                        this(26);
                        break;
                    case 27:
                        this(27);
                        break;
                    case 28:
                        this(28);
                        break;
                    case 29:
                        this(29);
                        break;
                    default:
                        break;
                }
        }
    }

    public static Context a(Context context) {
        AccessibilitySceneMode accessibilitySceneMode;
        xk1.A(context, "context");
        fq fqVar = Scene.e;
        return (!nv1.E().getBoolean("float_accessibility_overlay", false) || (accessibilitySceneMode = Scene.f) == null) ? context : accessibilitySceneMode;
    }

    public static void b(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
        }
    }

    public static void c(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
        }
    }

    public static boolean d(Context context) {
        xk1.A(context, "context");
        if ((context instanceof AccessibilityService) || Settings.canDrawOverlays(context)) {
            return true;
        }
        dl1.r(context, R.string.permission_float, context, 1);
        return false;
    }

    public static RelativeLayout e(View view, int i) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getClass().getName().equals("com.tencent.mm.plugin.scanner.ui.ScanMaskView")) {
                int i3 = i2 + 1;
                if (i3 < viewGroup.getChildCount()) {
                    return (RelativeLayout) viewGroup.getChildAt(i3);
                }
            } else {
                RelativeLayout e = e(childAt, i + 1);
                if (e != null) {
                    return e;
                }
            }
        }
        return null;
    }

    public static RelativeLayout f(View view, int i) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt.getClass().getName().equals("com.tencent.mm.plugin.scanner.ui.widget.ScanSharedMaskView")) {
                    ViewGroup viewGroup2 = (ViewGroup) childAt;
                    for (int i3 = 0; i3 < viewGroup2.getChildCount(); i3++) {
                        View childAt2 = viewGroup2.getChildAt(i3);
                        if (childAt2.getClass().getName().equals("android.widget.RelativeLayout")) {
                            return (RelativeLayout) childAt2;
                        }
                    }
                    return null;
                }
                RelativeLayout f = f(childAt, i + 1);
                if (f != null) {
                    return f;
                }
            }
        }
        return null;
    }

    public static WindowManager.LayoutParams j(Context context, int i) {
        xk1.A(context, "context");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        int i2 = hk0.t;
        layoutParams.type = context instanceof AccessibilityService ? 2032 : 2038;
        layoutParams.format = -3;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.gravity = i;
        layoutParams.flags = 1064;
        if (Build.VERSION.SDK_INT >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 1;
        }
        return layoutParams;
    }

    public static boolean k(Context context, lr0 lr0Var) {
        xk1.A(context, "context");
        Context applicationContext = context.getApplicationContext();
        if (!Settings.canDrawOverlays(applicationContext)) {
            dl1.r(applicationContext, R.string.permission_float, applicationContext, 1);
            return false;
        }
        f30 f30Var = f30.f142a;
        View view = null;
        if (xk1.g(f30.u(), "root")) {
            xk1.z(applicationContext, "appContext");
            sj0 sj0Var = new sj0(applicationContext, lr0Var);
            Boolean bool = sj0.o;
            Boolean bool2 = Boolean.TRUE;
            if (xk1.g(bool, bool2)) {
                return false;
            }
            sj0.o = bool2;
            Context context2 = sj0Var.c;
            Object systemService = context2.getSystemService("window");
            xk1.y(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            sj0.n = (WindowManager) systemService;
            try {
                view = sj0Var.e(context2);
            } catch (Exception unused) {
            }
            if (view == null) {
                sj0.o = Boolean.FALSE;
                return false;
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            if (Settings.canDrawOverlays(context2)) {
                layoutParams.type = 2038;
            } else {
                layoutParams.type = 2032;
            }
            layoutParams.flags = 131072;
            layoutParams.format = -3;
            layoutParams.width = -1;
            layoutParams.height = -1;
            layoutParams.gravity = 17;
            layoutParams.windowAnimations = R.style.windowAnim;
            try {
                WindowManager windowManager = sj0.n;
                xk1.x(windowManager);
                windowManager.addView(view, layoutParams);
                sj0Var.d = view;
            } catch (Exception unused2) {
                sj0.o = Boolean.FALSE;
                return false;
            }
        } else {
            xk1.z(applicationContext, "appContext");
            uj0 uj0Var = new uj0(applicationContext, lr0Var);
            Boolean bool3 = uj0.f;
            Boolean bool4 = Boolean.TRUE;
            if (xk1.g(bool3, bool4)) {
                return false;
            }
            uj0.f = bool4;
            Context context3 = uj0Var.b;
            Object systemService2 = context3.getSystemService("window");
            xk1.y(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
            uj0.e = (WindowManager) systemService2;
            try {
                view = uj0Var.b(context3);
            } catch (Exception unused3) {
            }
            if (view == null) {
                uj0.f = Boolean.FALSE;
                return false;
            }
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
            if (Settings.canDrawOverlays(context3)) {
                layoutParams2.type = 2038;
            } else {
                layoutParams2.type = 2032;
            }
            layoutParams2.flags = 131072;
            layoutParams2.format = -3;
            layoutParams2.width = -1;
            layoutParams2.height = -1;
            layoutParams2.gravity = 17;
            layoutParams2.windowAnimations = R.style.windowAnim;
            try {
                WindowManager windowManager2 = uj0.e;
                xk1.x(windowManager2);
                windowManager2.addView(view, layoutParams2);
                uj0Var.c = view;
            } catch (Exception unused4) {
                uj0.f = Boolean.FALSE;
                return false;
            }
        }
        return true;
    }

    public final Boolean g() {
        switch (this.f618a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return gi0.B;
            case 1:
                return li0.B;
            default:
                return gk0.h;
        }
    }

    public final boolean h() {
        View view;
        View view2;
        int i = this.f618a;
        switch (i) {
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                switch (i) {
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        view = wi0.y;
                        break;
                    default:
                        view = bk0.h;
                        break;
                }
                if (view != null) {
                    break;
                }
                break;
            default:
                switch (i) {
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        view2 = wi0.y;
                        break;
                    default:
                        view2 = bk0.h;
                        break;
                }
                if (view2 != null) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void i(XC_LoadPackage.LoadPackageParam loadPackageParam) {
        switch (this.f618a) {
            case 14:
                XposedHelpers.findAndHookMethod("android.app.Activity", loadPackageParam.classLoader, "onCreate", new Object[]{Bundle.class, new e3(2, this)});
                break;
            default:
                XposedBridge.hookAllConstructors(RecyclerView.class, new ue1(0));
                Class cls = Integer.TYPE;
                XposedHelpers.findAndHookMethod(RecyclerView.class, "setItemViewCacheSize", new Object[]{cls, new ue1(1)});
                XposedBridge.hookAllConstructors(Window.class, new ue1(2));
                XposedHelpers.findAndHookMethod(Window.class, "setWindowManager", new Object[]{WindowManager.class, IBinder.class, String.class, Boolean.TYPE, new ue1(3)});
                XposedHelpers.findAndHookMethod(Window.class, "setFlags", new Object[]{cls, cls, new ue1(4)});
                break;
        }
    }
}
