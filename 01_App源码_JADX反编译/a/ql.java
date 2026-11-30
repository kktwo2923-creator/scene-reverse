package a;

import android.app.Activity;
import android.app.AppOpsManager;
import android.app.Application;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.UserManager;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.krscript.model.ActionParamInfo;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.ProcessInfo;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAppDetails;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class ql implements w41, iv0 {
    public static ql g;
    public final /* synthetic */ int c;
    public Object d;
    public Object e;
    public Object f;

    public ql(int i) {
        this.c = 6;
        this.d = new StringBuilder();
        this.e = new ArrayList();
        char[] cArr = new char[i];
        Arrays.fill(cArr, ' ');
        this.f = new String(cArr);
    }

    public ql(int i, int i2) {
        this.c = i;
        if (i != 15) {
            if (i == 22) {
                fq fqVar = Scene.e;
                this.d = nv1.u();
                this.e = nv1.E();
                Object systemService = ((Application) this.d).getSystemService("batterymanager");
                xk1.y(systemService, "null cannot be cast to non-null type android.os.BatteryManager");
                this.f = (BatteryManager) systemService;
                return;
            }
            if (i != 24) {
                this.d = new StringBuilder();
                this.e = new ArrayList();
                this.f = null;
                return;
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.height = 0;
            layoutParams.width = 0;
            layoutParams.screenOrientation = -1;
            layoutParams.format = -3;
            layoutParams.x = 0;
            layoutParams.y = 0;
            layoutParams.flags = 56;
            if (Build.VERSION.SDK_INT >= 28) {
                layoutParams.layoutInDisplayCutoutMode = 1;
            }
            this.e = layoutParams;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ql(mu1 mu1Var, fc0 fc0Var) {
        this(mu1Var, fc0Var, f10.b);
        this.c = 5;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ql(mu1 mu1Var, fc0 fc0Var, int i) {
        this(mu1Var, fc0Var);
        this.c = 5;
        xk1.A(mu1Var, "store");
        xk1.A(fc0Var, "factory");
    }

    public ql(mu1 mu1Var, ku1 ku1Var, g10 g10Var) {
        this.c = 5;
        xk1.A(mu1Var, "store");
        xk1.A(ku1Var, "factory");
        xk1.A(g10Var, "defaultCreationExtras");
        this.d = mu1Var;
        this.e = ku1Var;
        this.f = g10Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ql(nu1 nu1Var, gv0 gv0Var) {
        this(nu1Var.getViewModelStore(), gv0Var, nu1Var instanceof bu0 ? ((bu0) nu1Var).getDefaultViewModelCreationExtras() : f10.b);
        this.c = 5;
        xk1.A(nu1Var, "owner");
    }

    public ql(p5 p5Var, String str, g60 g60Var) {
        this.c = 21;
        this.d = p5Var;
        this.e = str;
        this.f = g60Var;
    }

    public ql(qy qyVar) {
        this.c = 3;
        this.d = new ArrayList();
        this.e = new cs();
        this.f = qyVar;
    }

    public ql(xm0 xm0Var, x90 x90Var) {
        this.c = 23;
        xk1.A(xm0Var, "context");
        this.d = xm0Var;
        this.e = x90Var;
    }

    public ql(Context context, int i) {
        this.c = i;
        if (i == 12) {
            xk1.A(context, "context");
            this.d = context;
            this.e = context.getPackageManager();
            this.f = new g3((Context) this.d, 0);
            return;
        }
        if (i == 14) {
            xk1.A(context, "context");
            this.d = context;
            this.e = new z2(3);
            this.f = new sd1(".*\\..*");
            return;
        }
        if (i == 17) {
            xk1.A(context, "context");
            this.d = context;
        } else {
            if (i != 19) {
                xk1.A(context, "context");
                this.d = context;
                this.e = new jw0(xk1.s0((Context) this.d, R.raw.static_ops_map));
                this.f = ((Context) this.d).getPackageManager();
                return;
            }
            xk1.A(context, "context");
            this.d = context;
            this.e = context.getResources();
            this.f = new ArrayList();
        }
    }

    public ql(Context context, TypedArray typedArray) {
        this.c = 2;
        this.d = context;
        this.e = typedArray;
    }

    public ql(Context context, LocationManager locationManager) {
        this.c = 1;
        this.f = new jr1();
        this.d = context;
        this.e = locationManager;
    }

    public ql(Context context, String str) {
        this.c = 16;
        if (str.startsWith("/")) {
            this.d = str;
        } else {
            this.d = sg0.d(context, str);
        }
        this.f = context;
        HashMap hashMap = new HashMap();
        String str2 = (String) this.d;
        xk1.A(str2, "path");
        lx0 lx0Var = lx0.f363a;
        for (String str3 : lx0.d(str2).split("\n")) {
            if (str3.contains("=")) {
                String[] split = str3.split("=");
                if (split.length > 1) {
                    hashMap.put(split[0], split[1]);
                } else {
                    hashMap.put(split[0], "");
                }
            }
        }
        this.e = hashMap;
    }

    public ql(WebView webView, y1 y1Var) {
        this.c = 8;
        this.d = webView;
        this.e = webView.getContext();
        this.f = y1Var;
    }

    public ql(ActionParamInfo actionParamInfo, xm0 xm0Var, y1 y1Var) {
        this.c = 10;
        xk1.A(xm0Var, "context");
        this.d = actionParamInfo;
        this.e = xm0Var;
        this.f = y1Var;
    }

    public ql(ActivityAppDetails activityAppDetails, Integer num, n4 n4Var) {
        this.c = 20;
        this.d = activityAppDetails;
        this.e = num;
        this.f = n4Var;
    }

    public ql(String str, lr0 lr0Var) {
        this.c = 13;
        this.d = lr0Var;
        this.e = str;
    }

    public ql(ArrayList arrayList, float[] fArr, float[] fArr2) {
        this.c = 18;
        this.d = arrayList;
        this.e = fArr;
        this.f = fArr2;
    }

    public static ql G(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new ql(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public static void O(final ql qlVar) {
        View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_powercfg, (ViewGroup) null);
        int i = w80.f674a;
        Activity activity = (Activity) qlVar.d;
        xk1.z(inflate, "view");
        final int i2 = 1;
        final u80 m = nv1.m(activity, inflate, true);
        final int i3 = 0;
        inflate.findViewById(R.id.mode_powersave).setOnClickListener(new View.OnClickListener() { // from class: a.f60
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                ql qlVar2 = qlVar;
                u80 u80Var = m;
                switch (i4) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.i);
                        break;
                    case 1:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.l);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.j);
                        break;
                    case 3:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.k);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H("");
                        break;
                    default:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.o);
                        break;
                }
            }
        });
        inflate.findViewById(R.id.mode_balance).setOnClickListener(new View.OnClickListener() { // from class: a.f60
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i2;
                ql qlVar2 = qlVar;
                u80 u80Var = m;
                switch (i4) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.i);
                        break;
                    case 1:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.l);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.j);
                        break;
                    case 3:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.k);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H("");
                        break;
                    default:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.o);
                        break;
                }
            }
        });
        final int i4 = 2;
        inflate.findViewById(R.id.mode_performance).setOnClickListener(new View.OnClickListener() { // from class: a.f60
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i4;
                ql qlVar2 = qlVar;
                u80 u80Var = m;
                switch (i42) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.i);
                        break;
                    case 1:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.l);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.j);
                        break;
                    case 3:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.k);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H("");
                        break;
                    default:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.o);
                        break;
                }
            }
        });
        final int i5 = 3;
        inflate.findViewById(R.id.mode_fast).setOnClickListener(new View.OnClickListener() { // from class: a.f60
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i5;
                ql qlVar2 = qlVar;
                u80 u80Var = m;
                switch (i42) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.i);
                        break;
                    case 1:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.l);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.j);
                        break;
                    case 3:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.k);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H("");
                        break;
                    default:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.o);
                        break;
                }
            }
        });
        final int i6 = 4;
        inflate.findViewById(R.id.mode_empty).setOnClickListener(new View.OnClickListener() { // from class: a.f60
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i6;
                ql qlVar2 = qlVar;
                u80 u80Var = m;
                switch (i42) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.i);
                        break;
                    case 1:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.l);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.j);
                        break;
                    case 3:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.k);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H("");
                        break;
                    default:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.o);
                        break;
                }
            }
        });
        final int i7 = 5;
        inflate.findViewById(R.id.mode_keep).setOnClickListener(new View.OnClickListener() { // from class: a.f60
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i7;
                ql qlVar2 = qlVar;
                u80 u80Var = m;
                switch (i42) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.i);
                        break;
                    case 1:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.l);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.j);
                        break;
                    case 3:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.k);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H("");
                        break;
                    default:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(qlVar2, "this$0");
                        u80Var.a();
                        qlVar2.H(a41.o);
                        break;
                }
            }
        });
    }

    public final CharSequence A(int i) {
        return ((TypedArray) this.e).getText(i);
    }

    public final String B(String str, String str2) {
        return ((HashMap) this.e).containsKey(str) ? (String) ((HashMap) this.e).get(str) : str2;
    }

    public final boolean C(int i) {
        return ((TypedArray) this.e).hasValue(i);
    }

    public final void D(Activity activity, boolean z) {
        WebView webView = (WebView) this.d;
        if (webView != null) {
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setAllowFileAccess(z);
            settings.setAllowUniversalAccessFromFileURLs(z);
            settings.setAllowFileAccessFromFileURLs(z);
            settings.setAllowContentAccess(true);
            settings.setUseWideViewPort(true);
            ((WebView) this.d).addJavascriptInterface(new dw1(this, (Context) this.e), "KrScriptCore");
            ((WebView) this.d).setDownloadListener(new yv1(this, activity));
        }
    }

    public final boolean E(gy gyVar, py pyVar, boolean z) {
        cs csVar = (cs) this.e;
        int[] iArr = pyVar.c0;
        csVar.f85a = iArr[0];
        csVar.b = iArr[1];
        csVar.c = pyVar.m();
        ((cs) this.e).d = pyVar.j();
        cs csVar2 = (cs) this.e;
        csVar2.i = false;
        csVar2.j = z;
        boolean z2 = csVar2.f85a == 3;
        boolean z3 = csVar2.b == 3;
        boolean z4 = z2 && pyVar.L > 0.0f;
        boolean z5 = z3 && pyVar.L > 0.0f;
        int[] iArr2 = pyVar.l;
        if (z4 && iArr2[0] == 4) {
            csVar2.f85a = 1;
        }
        if (z5 && iArr2[1] == 4) {
            csVar2.b = 1;
        }
        gyVar.a(pyVar, csVar2);
        pyVar.z(((cs) this.e).e);
        pyVar.w(((cs) this.e).f);
        Object obj = this.e;
        cs csVar3 = (cs) obj;
        pyVar.w = csVar3.h;
        int i = csVar3.g;
        pyVar.P = i;
        pyVar.w = i > 0;
        cs csVar4 = (cs) obj;
        csVar4.j = false;
        return csVar4.i;
    }

    public final void F() {
        if (((String) this.f) == null) {
            return;
        }
        ((StringBuilder) this.d).append("\n");
        for (int i = 0; i < ((List) this.e).size(); i++) {
            ((StringBuilder) this.d).append((String) this.f);
        }
    }

    public final void H(String str) {
        if (xk1.g(str, (String) this.e)) {
            return;
        }
        ((g60) this.f).a(str);
    }

    public final void I(kw0 kw0Var, String str) {
        if (((List) this.e).isEmpty() && ((StringBuilder) this.d).length() > 0) {
            throw new iw0("Nesting problem: multiple top-level roots");
        }
        a();
        ((List) this.e).add(kw0Var);
        ((StringBuilder) this.d).append(str);
    }

    public final kw0 J() {
        if (((List) this.e).isEmpty()) {
            throw new iw0("Nesting problem");
        }
        return (kw0) ((List) this.e).get(((List) r0).size() - 1);
    }

    public final void K() {
        ((TypedArray) this.e).recycle();
    }

    public final void L() {
        Object obj = this.d;
        if (((View) obj) != null) {
            WindowManager windowManager = (WindowManager) this.f;
            if (windowManager == null) {
                xk1.C1("wm");
                throw null;
            }
            windowManager.removeViewImmediate((View) obj);
        }
        this.d = null;
        ((WindowManager.LayoutParams) this.e).screenOrientation = -1;
    }

    public final void M() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : ((HashMap) this.e).entrySet()) {
            sb.append((String) entry.getKey());
            sb.append("=");
            sb.append((String) entry.getValue());
            sb.append("\n");
        }
        mz.Y((String) this.d, sb.toString());
    }

    public final void N(String str, String str2) {
        if (str.isEmpty()) {
            return;
        }
        ((HashMap) this.e).put(str, str2);
        M();
    }

    public final void P() {
        u80 u80Var = (u80) this.f;
        if (u80Var != null) {
            u80Var.a();
        }
        this.f = null;
        View inflate = LayoutInflater.from((Context) this.d).inflate(R.layout.dialog_password_verify, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.dialog_email);
        TextView textView2 = (TextView) inflate.findViewById(R.id.dialog_password);
        fq fqVar = Scene.e;
        textView.setText(nv1.E().getString("user_name", ""));
        int i = w80.f674a;
        Context context = (Context) this.d;
        String string = context.getString(R.string.btn_confirm);
        xk1.z(string, "context.getString(R.string.btn_confirm)");
        this.f = nv1.k(context, inflate, new t80(string, (Runnable) new yc0(textView, textView2, this, 27), false));
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005e, code lost:
    
        if (r0 > 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0060, code lost:
    
        r2 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0062, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0074, code lost:
    
        if (r0 > 0) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q(Context context) {
        final dd1 dd1Var = new dd1();
        dd1Var.c = ((BatteryManager) this.f).getLongProperty(2);
        String str = Build.MANUFACTURER;
        xk1.z(str, "MANUFACTURER");
        Locale locale = Locale.ENGLISH;
        xk1.z(locale, "ENGLISH");
        String upperCase = str.toUpperCase(locale);
        xk1.z(upperCase, "this as java.lang.String).toUpperCase(locale)");
        int i = -1000;
        if (!xk1.g(upperCase, "XIAOMI")) {
            ym1 ym1Var = jt0.c;
            int i2 = jt0.i;
            if (i2 == 3 || i2 == 4) {
                long j = dd1Var.c;
                if (j <= 20000) {
                    if (j >= -20000) {
                    }
                    i = 1000;
                }
            } else if (i2 == 2) {
                long j2 = dd1Var.c;
                if (j2 <= 20000) {
                    if (j2 >= -20000) {
                    }
                }
                i = 1000;
            }
        }
        final cd1 cd1Var = new cd1();
        cd1Var.c = ((SharedPreferences) this.e).getInt((String) pc0.c.a(), i);
        final boolean z = ((SharedPreferences) this.e).getBoolean((String) pc0.e.a(), false);
        final int i3 = cd1Var.c;
        ed1 ed1Var = new ed1();
        View inflate = LayoutInflater.from(context).inflate(R.layout.dialog_electricity_unit, (ViewGroup) null);
        final TextView textView = (TextView) inflate.findViewById(R.id.electricity_adj_unit);
        final TextView textView2 = (TextView) inflate.findViewById(R.id.electricity_adj_sample);
        CompoundButton compoundButton = (CompoundButton) inflate.findViewById(R.id.electricity_double);
        compoundButton.setChecked(z);
        final zc1 zc1Var = new zc1();
        zc1Var.c = z;
        compoundButton.setOnClickListener(new d71(zc1Var, dd1Var, cd1Var, textView2, 6));
        final int i4 = 0;
        ((ImageView) inflate.findViewById(R.id.electricity_adj_minus)).setOnClickListener(new View.OnClickListener() { // from class: a.q60
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = i4;
                TextView textView3 = textView2;
                TextView textView4 = textView;
                zc1 zc1Var2 = zc1Var;
                dd1 dd1Var2 = dd1Var;
                cd1 cd1Var2 = cd1Var;
                switch (i5) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(cd1Var2, "$unit");
                        xk1.A(dd1Var2, "$currentNow");
                        xk1.A(zc1Var2, "$double");
                        int i6 = cd1Var2.c;
                        if (i6 == -1) {
                            cd1Var2.c = -10;
                        } else if (i6 == 1) {
                            cd1Var2.c = -1;
                        } else if (i6 > 0) {
                            cd1Var2.c = i6 / 10;
                        } else if (i6 > -100000000) {
                            cd1Var2.c = i6 * 10;
                        }
                        textView4.setText(String.valueOf(cd1Var2.c));
                        long j3 = (dd1Var2.c / cd1Var2.c) * (zc1Var2.c ? 2 : 1);
                        textView3.setText((j3 >= 0 ? "+" : "") + j3 + "mA");
                        break;
                    default:
                        xk1.A(cd1Var2, "$unit");
                        xk1.A(dd1Var2, "$currentNow");
                        xk1.A(zc1Var2, "$double");
                        int i7 = cd1Var2.c;
                        if (i7 == -1) {
                            cd1Var2.c = 1;
                        } else if (i7 < 0) {
                            cd1Var2.c = i7 / 10;
                        } else if (i7 < 100000000) {
                            cd1Var2.c = i7 * 10;
                        }
                        textView4.setText(String.valueOf(cd1Var2.c));
                        long j4 = (dd1Var2.c / cd1Var2.c) * (zc1Var2.c ? 2 : 1);
                        textView3.setText((j4 >= 0 ? "+" : "") + j4 + "mA");
                        break;
                }
            }
        });
        final int i5 = 1;
        ((ImageView) inflate.findViewById(R.id.electricity_adj_plus)).setOnClickListener(new View.OnClickListener() { // from class: a.q60
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i52 = i5;
                TextView textView3 = textView2;
                TextView textView4 = textView;
                zc1 zc1Var2 = zc1Var;
                dd1 dd1Var2 = dd1Var;
                cd1 cd1Var2 = cd1Var;
                switch (i52) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(cd1Var2, "$unit");
                        xk1.A(dd1Var2, "$currentNow");
                        xk1.A(zc1Var2, "$double");
                        int i6 = cd1Var2.c;
                        if (i6 == -1) {
                            cd1Var2.c = -10;
                        } else if (i6 == 1) {
                            cd1Var2.c = -1;
                        } else if (i6 > 0) {
                            cd1Var2.c = i6 / 10;
                        } else if (i6 > -100000000) {
                            cd1Var2.c = i6 * 10;
                        }
                        textView4.setText(String.valueOf(cd1Var2.c));
                        long j3 = (dd1Var2.c / cd1Var2.c) * (zc1Var2.c ? 2 : 1);
                        textView3.setText((j3 >= 0 ? "+" : "") + j3 + "mA");
                        break;
                    default:
                        xk1.A(cd1Var2, "$unit");
                        xk1.A(dd1Var2, "$currentNow");
                        xk1.A(zc1Var2, "$double");
                        int i7 = cd1Var2.c;
                        if (i7 == -1) {
                            cd1Var2.c = 1;
                        } else if (i7 < 0) {
                            cd1Var2.c = i7 / 10;
                        } else if (i7 < 100000000) {
                            cd1Var2.c = i7 * 10;
                        }
                        textView4.setText(String.valueOf(cd1Var2.c));
                        long j4 = (dd1Var2.c / cd1Var2.c) * (zc1Var2.c ? 2 : 1);
                        textView3.setText((j4 >= 0 ? "+" : "") + j4 + "mA");
                        break;
                }
            }
        });
        ym1 ym1Var2 = jt0.c;
        if (jt0.f() > 5.0d) {
            zc1Var.c = false;
            compoundButton.setEnabled(false);
        }
        ((Button) inflate.findViewById(R.id.btn_confirm)).setOnClickListener(new a9(zc1Var, compoundButton, this, cd1Var, ed1Var, 8));
        textView.setText(String.valueOf(cd1Var.c));
        final ql qlVar = new ql("ElectricityAdj", new s60(new Handler(Looper.getMainLooper()), dd1Var, this, cd1Var, zc1Var, textView2));
        qlVar.S(10L, 1000L);
        int i6 = w80.f674a;
        u80 m = nv1.m(context, inflate, false);
        m.b.add(new DialogInterface.OnDismissListener() { // from class: a.r60
            /* JADX WARN: Code restructure failed: missing block: B:4:0x001f, code lost:
            
                if (r3 != r0.c) goto L6;
             */
            @Override // android.content.DialogInterface.OnDismissListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onDismiss(DialogInterface dialogInterface) {
                cd1 cd1Var2 = cd1Var;
                xk1.A(cd1Var2, "$unit");
                zc1 zc1Var2 = zc1Var;
                xk1.A(zc1Var2, "$double");
                ql qlVar2 = qlVar;
                xk1.A(qlVar2, "$timer");
                if (i3 == cd1Var2.c) {
                }
                fv.f().b();
                Timer timer = (Timer) qlVar2.f;
                if (timer != null) {
                    timer.cancel();
                }
                qlVar2.f = null;
            }
        });
        ed1Var.c = m;
    }

    public final void R(qy qyVar, int i, int i2) {
        int i3 = qyVar.Q;
        int i4 = qyVar.R;
        qyVar.Q = 0;
        qyVar.R = 0;
        qyVar.z(i);
        qyVar.w(i2);
        if (i3 < 0) {
            qyVar.Q = 0;
        } else {
            qyVar.Q = i3;
        }
        if (i4 < 0) {
            qyVar.R = 0;
        } else {
            qyVar.R = i4;
        }
        ((qy) this.f).F();
    }

    public final boolean S(long j, long j2) {
        if (((Timer) this.f) != null) {
            return false;
        }
        Timer timer = new Timer((String) this.e);
        this.f = timer;
        timer.schedule(new zh1(this, timer), j, j2);
        return true;
    }

    public final long T(String str) {
        double parseDouble;
        double d;
        double d2;
        if (str.length() == 0) {
            return 0L;
        }
        if (am1.d2(str, "K")) {
            String substring = str.substring(0, am1.j2(str, "K", 0, false, 6));
            xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            d2 = Double.parseDouble(substring);
        } else {
            if (am1.d2(str, "M")) {
                String substring2 = str.substring(0, am1.j2(str, "M", 0, false, 6));
                xk1.z(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                parseDouble = Double.parseDouble(substring2);
                d = 1024;
            } else {
                if (!am1.d2(str, "G")) {
                    return Long.parseLong(str) / 1024;
                }
                String substring3 = str.substring(0, am1.j2(str, "G", 0, false, 6));
                xk1.z(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                parseDouble = Double.parseDouble(substring3);
                d = 1048576;
            }
            d2 = parseDouble * d;
        }
        return (long) d2;
    }

    public final void U(String str) {
        ((StringBuilder) this.d).append("\"");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt == '\f') {
                ((StringBuilder) this.d).append("\\f");
            } else if (charAt == '\r') {
                ((StringBuilder) this.d).append("\\r");
            } else if (charAt != '\"' && charAt != '\\') {
                switch (charAt) {
                    case '\b':
                        ((StringBuilder) this.d).append("\\b");
                        break;
                    case '\t':
                        ((StringBuilder) this.d).append("\\t");
                        break;
                    case '\n':
                        ((StringBuilder) this.d).append("\\n");
                        break;
                    default:
                        if (charAt <= 31) {
                            ((StringBuilder) this.d).append(String.format("\\u%04x", Integer.valueOf(charAt)));
                            break;
                        } else {
                            ((StringBuilder) this.d).append(charAt);
                            break;
                        }
                }
            } else {
                StringBuilder sb = (StringBuilder) this.d;
                sb.append('\\');
                sb.append(charAt);
            }
        }
        ((StringBuilder) this.d).append("\"");
    }

    public final void V() {
        this.d = "";
        this.e = "";
        this.f = "";
        f30 f30Var = f30.f142a;
        if (xk1.g(f30.u(), "root")) {
            try {
                jw0 jw0Var = new jw0(f30.M("scheduler-status", "", 2000L));
                LinkedHashMap linkedHashMap = jw0Var.f295a;
                if (linkedHashMap.containsKey("mode")) {
                    this.d = jw0Var.h("mode");
                }
                if (linkedHashMap.containsKey("scene")) {
                    this.e = jw0Var.h("scene");
                }
                if (linkedHashMap.containsKey("category")) {
                    this.f = jw0Var.h("category");
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void W() {
        try {
            if (((qu0) this.e) != null) {
                Context context = (Context) this.d;
                ServiceConnection serviceConnection = (ServiceConnection) this.f;
                if (serviceConnection == null) {
                    xk1.C1("conn");
                    throw null;
                }
                context.unbindService(serviceConnection);
                this.e = null;
            }
        } catch (Exception unused) {
        }
    }

    public final void X(Object obj) {
        String l;
        if (((List) this.e).isEmpty()) {
            throw new iw0("Nesting problem");
        }
        if (obj instanceof hw0) {
            ((hw0) obj).f(this);
            return;
        }
        if (obj instanceof jw0) {
            ((jw0) obj).t(this);
            return;
        }
        a();
        if (obj == null || (obj instanceof Boolean) || obj == jw0.c) {
            ((StringBuilder) this.d).append(obj);
            return;
        }
        if (!(obj instanceof Number)) {
            U(obj.toString());
            return;
        }
        StringBuilder sb = (StringBuilder) this.d;
        Number number = (Number) obj;
        double doubleValue = number.doubleValue();
        xk1.w(doubleValue);
        if (number.equals(jw0.b)) {
            l = "-0";
        } else {
            long longValue = number.longValue();
            l = doubleValue == ((double) longValue) ? Long.toString(longValue) : number.toString();
        }
        sb.append(l);
    }

    public final void a() {
        if (((List) this.e).isEmpty()) {
            return;
        }
        kw0 J = J();
        kw0 kw0Var = kw0.c;
        kw0 kw0Var2 = kw0.d;
        if (J == kw0Var) {
            ((List) this.e).set(r0.size() - 1, kw0Var2);
            F();
        } else if (J == kw0Var2) {
            ((StringBuilder) this.d).append(',');
            F();
        } else if (J != kw0.f) {
            if (J != kw0.h) {
                throw new iw0("Nesting problem");
            }
        } else {
            ((StringBuilder) this.d).append(((String) this.f) == null ? ":" : ": ");
            kw0 kw0Var3 = kw0.g;
            ((List) this.e).set(r1.size() - 1, kw0Var3);
        }
    }

    @Override // a.iv0
    public final void b() {
    }

    public final void c(Runnable runnable) {
        try {
            PackageManager packageManager = ((Context) this.d).getPackageManager();
            if ((packageManager != null ? packageManager.getPackageInfo("com.omarea.vaddin", 0) : null) == null) {
                return;
            }
            if (((qu0) this.e) != null) {
                runnable.run();
                return;
            }
            try {
                this.f = new zx1(this, runnable);
                Intent intent = new Intent();
                intent.setAction("com.omarea.vaddin.ConfigUpdateService");
                intent.setComponent(new ComponentName("com.omarea.vaddin", "com.omarea.vaddin.ConfigUpdateService"));
                Context context = (Context) this.d;
                ServiceConnection serviceConnection = (ServiceConnection) this.f;
                if (serviceConnection == null) {
                    xk1.C1("conn");
                    throw null;
                }
                if (!context.bindService(intent, serviceConnection, 1)) {
                    throw new Exception("");
                }
            } catch (Exception unused) {
                Toast.makeText((Context) this.d, "连接到“Scene-高级设定”插件失败，请不要阻止插件自启动！", 1).show();
            }
        } catch (Exception unused2) {
            Toast.makeText((Context) this.d, "未安装“Scene-高级设定”插件！", 1).show();
        }
    }

    public final void d(kw0 kw0Var, kw0 kw0Var2, String str) {
        kw0 J = J();
        if (J != kw0Var2 && J != kw0Var) {
            throw new iw0("Nesting problem");
        }
        ((List) this.e).remove(r3.size() - 1);
        if (J == kw0Var2) {
            F();
        }
        ((StringBuilder) this.d).append(str);
    }

    @Override // a.iv0
    public final Uri e() {
        return (Uri) this.f;
    }

    public final hu1 f(Class cls, String str) {
        hu1 b;
        xk1.A(str, "key");
        mu1 mu1Var = (mu1) this.d;
        mu1Var.getClass();
        hu1 hu1Var = (hu1) mu1Var.f388a.get(str);
        if (!cls.isInstance(hu1Var)) {
            q41 q41Var = new q41((g10) this.f);
            q41Var.f170a.put(mz.k, str);
            try {
                b = ((ku1) this.e).d(cls, q41Var);
            } catch (AbstractMethodError unused) {
                b = ((ku1) this.e).b(cls);
            }
            mu1 mu1Var2 = (mu1) this.d;
            mu1Var2.getClass();
            xk1.A(b, "viewModel");
            hu1 hu1Var2 = (hu1) mu1Var2.f388a.put(str, b);
            if (hu1Var2 != null) {
                hu1Var2.b();
            }
            return b;
        }
        Object obj = (ku1) this.e;
        lu1 lu1Var = obj instanceof lu1 ? (lu1) obj : null;
        if (lu1Var != null) {
            xk1.x(hu1Var);
            fg1 fg1Var = (fg1) lu1Var;
            fy0 fy0Var = fg1Var.f;
            if (fy0Var != null) {
                cg1 cg1Var = fg1Var.g;
                xk1.x(cg1Var);
                xk1.j(hu1Var, cg1Var, fy0Var);
            }
        }
        xk1.y(hu1Var, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
        return hu1Var;
    }

    public final ArrayList g() {
        ca1 ca1Var = ca1.f;
        xw0 xw0Var = new xw0();
        ca1Var.i(xw0Var);
        String jw0Var = xw0Var.toString();
        xk1.z(jw0Var, "json{\n                \"m…\n            }.toString()");
        f30 f30Var = f30.f142a;
        List w2 = am1.w2(f30.M("top", jw0Var, 1000L), new String[]{"\n"}, 0, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = w2.iterator();
        while (it.hasNext()) {
            List w22 = am1.w2((String) it.next(), new String[]{"|"}, 0, 6);
            ProcessInfo processInfo = null;
            try {
                ProcessInfo processInfo2 = new ProcessInfo();
                processInfo2.cpu = Float.parseFloat((String) w22.get(0));
                processInfo2.res = T((String) w22.get(1));
                processInfo2.shr = T((String) w22.get(2));
                processInfo2.swap = T((String) w22.get(3));
                String str = (String) w22.get(4);
                processInfo2.name = str;
                if (!((ArrayList) this.e).contains(str)) {
                    processInfo2.pid = Integer.parseInt((String) w22.get(5));
                    processInfo2.user = (String) w22.get(6);
                    processInfo2.state = (String) w22.get(7);
                    processInfo2.command = (String) w22.get(8);
                    processInfo2.cmdline = (String) w22.get(9);
                    processInfo = processInfo2;
                }
            } catch (Exception unused) {
            }
            if (processInfo != null) {
                arrayList.add(processInfo);
            }
        }
        return arrayList;
    }

    public final boolean h(int i, boolean z) {
        return ((TypedArray) this.e).getBoolean(i, z);
    }

    public final ColorStateList i(int i) {
        int resourceId;
        ColorStateList b;
        return (!((TypedArray) this.e).hasValue(i) || (resourceId = ((TypedArray) this.e).getResourceId(i, 0)) == 0 || (b = gz.b((Context) this.d, resourceId)) == null) ? ((TypedArray) this.e).getColorStateList(i) : b;
    }

    public final int j(int i, int i2) {
        return ((TypedArray) this.e).getDimensionPixelOffset(i, i2);
    }

    public final int k(int i, int i2) {
        return ((TypedArray) this.e).getDimensionPixelSize(i, i2);
    }

    public final Drawable l(int i) {
        int resourceId;
        return (!((TypedArray) this.e).hasValue(i) || (resourceId = ((TypedArray) this.e).getResourceId(i, 0)) == 0) ? ((TypedArray) this.e).getDrawable(i) : q30.V((Context) this.d, resourceId);
    }

    public final Drawable m(int i) {
        int resourceId;
        Drawable e;
        if (!((TypedArray) this.e).hasValue(i) || (resourceId = ((TypedArray) this.e).getResourceId(i, 0)) == 0) {
            return null;
        }
        qn a2 = qn.a();
        Context context = (Context) this.d;
        synchronized (a2) {
            e = a2.f495a.e(resourceId, context, true);
        }
        return e;
    }

    public final Typeface n(int i, int i2, po poVar) {
        int resourceId = ((TypedArray) this.e).getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.f) == null) {
            this.f = new TypedValue();
        }
        Context context = (Context) this.d;
        TypedValue typedValue = (TypedValue) this.f;
        ThreadLocal threadLocal = oe1.f435a;
        if (context.isRestricted()) {
            return null;
        }
        return oe1.b(context, resourceId, typedValue, i2, poVar, true, false);
    }

    public final int o(int i, int i2) {
        return ((TypedArray) this.e).getInt(i, i2);
    }

    @Override // a.iv0
    public final ClipDescription p() {
        return (ClipDescription) this.e;
    }

    public final Location q(String str) {
        try {
            if (((LocationManager) this.e).isProviderEnabled(str)) {
                return ((LocationManager) this.e).getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e) {
            Log.d("TwilightManager", "Failed to get last known location", e);
            return null;
        }
    }

    public final String r() {
        if (((String) this.d) == null) {
            V();
        }
        return (String) this.d;
    }

    @Override // a.iv0
    public final Object s() {
        return null;
    }

    @Override // a.iv0
    public final Uri t() {
        return (Uri) this.d;
    }

    public final String toString() {
        switch (this.c) {
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                if (((StringBuilder) this.d).length() == 0) {
                    return null;
                }
                return ((StringBuilder) this.d).toString();
            default:
                return super.toString();
        }
    }

    public final String u(Integer num) {
        switch (this.c) {
            case 19:
                if (num != null && num.intValue() == -1) {
                    String string = ((Context) this.d).getString(R.string.orientation_default);
                    xk1.z(string, "context.getString(R.string.orientation_default)");
                    return string;
                }
                if (num != null && num.intValue() == 10) {
                    String string2 = ((Context) this.d).getString(R.string.orientation_force_auto);
                    xk1.z(string2, "context.getString(R.string.orientation_force_auto)");
                    return string2;
                }
                if (num != null && num.intValue() == 13) {
                    String string3 = ((Context) this.d).getString(R.string.orientation_auto);
                    xk1.z(string3, "context.getString(R.string.orientation_auto)");
                    return string3;
                }
                if (num != null && num.intValue() == 6) {
                    String string4 = ((Context) this.d).getString(R.string.orientation_horizontal);
                    xk1.z(string4, "context.getString(R.string.orientation_horizontal)");
                    return string4;
                }
                if (num != null && num.intValue() == 7) {
                    String string5 = ((Context) this.d).getString(R.string.orientation_vertical);
                    xk1.z(string5, "context.getString(R.string.orientation_vertical)");
                    return string5;
                }
                String string6 = ((Context) this.d).getString(R.string.orientation_unknown);
                xk1.z(string6, "context.getString(R.string.orientation_unknown)");
                return string6;
            default:
                return new ql((Activity) this.d, 19).u(num);
        }
    }

    public final String[] v(String str) {
        PackageInfo packageInfo;
        String[] strArr;
        xk1.A(str, "packageName");
        try {
            packageInfo = ((PackageManager) this.f).getPackageInfo(str, 4096);
        } catch (Exception unused) {
            packageInfo = null;
        }
        if (packageInfo == null || (strArr = packageInfo.requestedPermissions) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArr) {
            xk1.z(str2, "it");
            if (am1.z2(str2, "android.permission")) {
                arrayList.add(str2);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x02ad, code lost:
    
        r11 = (a.i81) r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x02af, code lost:
    
        if (r11 == null) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x02b1, code lost:
    
        r5 = r11.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x02b3, code lost:
    
        if (r5 == 0) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02b6, code lost:
    
        a.xk1.C1("mode");
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02bb, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02c9, code lost:
    
        r7.c = r5;
        r6.add(r7);
        r8 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02bc, code lost:
    
        r5 = r7.f239a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x02be, code lost:
    
        if (r5 == null) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x02c4, code lost:
    
        if (r4.contains(r5) == false) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x02c6, code lost:
    
        r5 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02c8, code lost:
    
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02d1, code lost:
    
        a.xk1.C1("name");
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02d4, code lost:
    
        throw null;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList w(String str) {
        ArrayList<String> arrayList;
        int i;
        String str2;
        Object obj;
        xk1.A(str, "packageName");
        String[] v = v(str);
        hw0 hw0Var = new hw0(xk1.s0((Context) this.d, R.raw.static_ops));
        ArrayList arrayList2 = new ArrayList();
        int size = hw0Var.f227a.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(hw0Var.d(i2));
        }
        if (v != null) {
            ArrayList arrayList3 = new ArrayList();
            for (String str3 : v) {
                String permissionToOp = AppOpsManager.permissionToOp(str3);
                if (permissionToOp == null) {
                    permissionToOp = ((jw0) this.e).f295a.containsKey(str3) ? ((jw0) this.e).h(str3) : null;
                }
                if (permissionToOp != null) {
                    arrayList3.add(str3);
                }
            }
            arrayList = ww.Q2(arrayList3);
        } else {
            arrayList = new ArrayList();
        }
        arrayList.addAll(arrayList2);
        Pattern compile = Pattern.compile(".*:.*:.*");
        xk1.z(compile, "compile(pattern)");
        Pattern compile2 = Pattern.compile(".*:.*");
        xk1.z(compile2, "compile(pattern)");
        try {
            i = (int) ((UserManager) ((Context) this.d).getSystemService("user")).getSerialNumberForUser(Process.myUserHandle());
        } catch (Exception unused) {
            i = 0;
        }
        String str4 = "appops get --user " + i + " " + str;
        xk1.A(str4, "cmd");
        f30 f30Var = f30.f142a;
        List w2 = am1.w2(am1.t2(f30.l(2000L, str4), "Uid mode:", ""), new String[]{"\n"}, 0, 6);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : w2) {
            String str5 = (String) obj2;
            xk1.A(str5, "input");
            if (compile2.matcher(str5).matches() && !compile.matcher(str5).matches()) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList(sq.Y1(arrayList4, 10));
        Iterator it = arrayList4.iterator();
        while (it.hasNext()) {
            String str6 = (String) it.next();
            if (am1.c2(str6, ';')) {
                str6 = str6.substring(0, am1.i2(str6, ';', false, 6));
                xk1.z(str6, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            arrayList5.add(str6);
        }
        ArrayList arrayList6 = new ArrayList(sq.Y1(arrayList5, 10));
        Iterator it2 = arrayList5.iterator();
        while (it2.hasNext()) {
            List w22 = am1.w2((String) it2.next(), new String[]{":"}, 0, 6);
            ArrayList arrayList7 = new ArrayList(sq.Y1(w22, 10));
            Iterator it3 = w22.iterator();
            while (it3.hasNext()) {
                arrayList7.add(am1.D2((String) it3.next()).toString());
            }
            arrayList6.add(arrayList7);
        }
        ArrayList arrayList8 = new ArrayList(sq.Y1(arrayList6, 10));
        Iterator it4 = arrayList6.iterator();
        while (true) {
            int i3 = 1;
            if (!it4.hasNext()) {
                ArrayList arrayList9 = new ArrayList(sq.Y1(arrayList, 10));
                for (String str7 : arrayList) {
                    i81 i81Var = new i81();
                    if (am1.d2(str7, ".")) {
                        str2 = str7.substring(am1.m2(str7, '.') + i3);
                        xk1.z(str2, "this as java.lang.String).substring(startIndex)");
                    } else {
                        str2 = str7;
                    }
                    String permissionToOp2 = AppOpsManager.permissionToOp(str7);
                    if (permissionToOp2 == null) {
                        permissionToOp2 = ((jw0) this.e).f295a.containsKey(str7) ? ((jw0) this.e).h(str7) : null;
                    }
                    String t2 = am1.t2(permissionToOp2 == null ? str7 : permissionToOp2, "android:", "");
                    Locale locale = Locale.ENGLISH;
                    xk1.z(locale, "ENGLISH");
                    String upperCase = t2.toUpperCase(locale);
                    xk1.z(upperCase, "this as java.lang.String).toUpperCase(locale)");
                    i81Var.b = str7;
                    i81Var.f239a = str2;
                    Iterator it5 = arrayList8.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            obj = it5.next();
                            i81 i81Var2 = (i81) obj;
                            String str8 = i81Var2.f239a;
                            if (str8 == null) {
                                xk1.C1("name");
                                throw null;
                            }
                            if (!xk1.g(str8, permissionToOp2)) {
                                String str9 = i81Var2.f239a;
                                if (str9 == null) {
                                    xk1.C1("name");
                                    throw null;
                                }
                                if (xk1.g(str9, upperCase)) {
                                }
                            }
                        } else {
                            obj = null;
                        }
                    }
                }
                return arrayList9;
            }
            List list = (List) it4.next();
            i81 i81Var3 = new i81();
            String str10 = (String) ww.w2(list);
            xk1.A(str10, "<set-?>");
            i81Var3.f239a = str10;
            String str11 = (String) ww.D2(list);
            Locale locale2 = Locale.getDefault();
            xk1.z(locale2, "getDefault()");
            String lowerCase = str11.toLowerCase(locale2);
            xk1.z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            switch (lowerCase.hashCode()) {
                case -1190396462:
                    if (lowerCase.equals("ignore")) {
                        i3 = 3;
                        break;
                    } else {
                        break;
                    }
                case 3079692:
                    if (lowerCase.equals("deny")) {
                        i3 = 5;
                        break;
                    } else {
                        break;
                    }
                case 92906313:
                    if (lowerCase.equals("allow")) {
                        i3 = 2;
                        break;
                    } else {
                        break;
                    }
                case 1984457027:
                    if (lowerCase.equals("foreground")) {
                        i3 = 4;
                        break;
                    } else {
                        break;
                    }
            }
            i81Var3.c = i3;
            arrayList8.add(i81Var3);
        }
    }

    public final int x(int i, int i2) {
        return ((TypedArray) this.e).getResourceId(i, i2);
    }

    public final String y() {
        if (((String) this.e) == null) {
            V();
        }
        String str = (String) this.e;
        xk1.x(str);
        return str;
    }

    public final String z(int i) {
        return ((TypedArray) this.e).getString(i);
    }
}
