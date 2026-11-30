package a;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.omarea.Scene;
import com.omarea.common.ui.CapsuleToggle;
import com.omarea.common.ui.SeekBar;
import com.omarea.common.ui.TickSlider;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.SceneConfigInfo;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class sj0 {
    public static WindowManager n;
    public static Boolean o = Boolean.FALSE;

    /* renamed from: a, reason: collision with root package name */
    public final Context f547a;
    public final lr0 b;
    public final Context c;
    public View d;
    public final a41 e;
    public final ym1 f;
    public final ym1 g;
    public final ym1 h;
    public final SharedPreferences i;
    public final String j;
    public final pd1 k;
    public final ze0 l;
    public final ym1 m;

    public sj0(Context context, lr0 lr0Var) {
        this.f547a = context;
        this.b = lr0Var;
        Context applicationContext = context.getApplicationContext();
        xk1.z(applicationContext, "context.applicationContext");
        this.c = applicationContext;
        this.e = new a41();
        this.f = new ym1(new dj0(this, 3));
        this.g = new ym1(new dj0(this, 2));
        this.h = new ym1(new dj0(this, 0));
        SharedPreferences sharedPreferences = context.getSharedPreferences("powercfg", 0);
        this.i = sharedPreferences;
        this.j = sharedPreferences.getString("*", a41.l);
        this.k = new pd1();
        this.l = new ze0();
        this.m = new ym1(new dj0(this, 1));
    }

    public static void d(String str) {
        ArrayList arrayList = ge0.f180a;
        ne0 ne0Var = ne0.v;
        HashMap hashMap = new HashMap();
        hashMap.put("app", str);
        ge0.a(ne0Var, hashMap);
    }

    public final void a() {
        View view = this.d;
        if (view != null) {
            try {
                WindowManager windowManager = n;
                if (windowManager != null) {
                    windowManager.removeView(view);
                }
            } catch (Exception unused) {
            }
            this.d = null;
        }
        if (xk1.g(o, Boolean.TRUE)) {
            o = Boolean.FALSE;
            lr0 lr0Var = this.b;
            if (lr0Var != null) {
                lr0Var.b();
            }
        }
    }

    public final String b() {
        return (String) this.h.a();
    }

    public final boolean c() {
        this.e.getClass();
        rw b = a41.b();
        if (!(b != null ? b.b : false)) {
            return false;
        }
        fq fqVar = Scene.e;
        return nv1.E().getBoolean("pedestal_mode", false);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x057f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0449 A[LOOP:6: B:155:0x0447->B:156:0x0449, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0257 A[EDGE_INSN: B:57:0x0257->B:58:0x0257 BREAK  A[LOOP:0: B:44:0x0220->B:52:0x024e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x029a A[LOOP:1: B:62:0x0294->B:64:0x029a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x032a  */
    /* JADX WARN: Type inference failed for: r23v1, types: [a.yi0] */
    /* JADX WARN: Type inference failed for: r25v0, types: [a.xi0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View e(final Context context) {
        String k;
        ym1 ym1Var;
        ViewPager viewPager;
        View view;
        View findViewById;
        String[] split;
        int length;
        int i;
        View view2;
        String str;
        final boolean g;
        final TickSlider tickSlider;
        Iterator it;
        int length2;
        int i2;
        boolean z;
        int i3;
        mx1 mx1Var;
        String str2;
        final int i4;
        boolean z2;
        String[] strArr;
        String str3;
        String[] strArr2;
        String b;
        CharSequence loadLabel;
        fv fvVar = new fv(context, 2);
        final String str4 = (String) ww.w2(am1.w2(b(), new String[]{":"}, 0, 6));
        boolean z3 = str4.length() == 0 || xk1.g(str4, context.getPackageName()) || xk1.g(str4, "android");
        SceneConfigInfo d = fvVar.d(b());
        if (d == null) {
            return null;
        }
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        int i5 = configuration.uiMode & (-49);
        ym1 ym1Var2 = this.m;
        configuration.uiMode = i5 | (((Boolean) ym1Var2.a()).booleanValue() ? 32 : 16);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context.createConfigurationContext(configuration), ((Boolean) ym1Var2.a()).booleanValue() ? R.style.AppThemeNoActionBarNight : R.style.AppThemeWhite);
        View inflate = LayoutInflater.from(contextThemeWrapper).inflate(R.layout.fw_quick_panel, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.fw_title);
        ym1 ym1Var3 = this.g;
        final boolean booleanValue = ((Boolean) ym1Var3.a()).booleanValue();
        final ed1 ed1Var = new ed1();
        if (((Boolean) ym1Var3.a()).booleanValue()) {
            k = this.i.getString(b(), this.j);
            xk1.x(k);
        } else {
            ql qlVar = a41.c;
            k = ga1.k();
        }
        ed1Var.c = k;
        this.e.getClass();
        boolean d2 = a41.d();
        pd1 pd1Var = this.k;
        List c = pd1Var.c();
        boolean g2 = xk1.g(new bk(context).c(str4), Boolean.TRUE);
        try {
            PackageManager packageManager = context.getPackageManager();
            ym1Var = ym1Var3;
            try {
                ApplicationInfo applicationInfo = packageManager.getPackageInfo(str4, 0).applicationInfo;
                if (applicationInfo == null || (loadLabel = applicationInfo.loadLabel(packageManager)) == null || (b = loadLabel.toString()) == null) {
                    b = b();
                }
                textView.setText(b);
            } catch (Exception unused) {
                textView.setText(b());
                mx1 mx1Var2 = new mx1(inflate, 1);
                viewPager = (ViewPager) inflate.findViewById(R.id.fw_panel_pager);
                CapsuleToggle capsuleToggle = (CapsuleToggle) inflate.findViewById(R.id.fw_panel_toggle);
                List E0 = xk1.E0(LayoutInflater.from(contextThemeWrapper).inflate(R.layout.fw_quick_panel_basic, (ViewGroup) viewPager, false), LayoutInflater.from(contextThemeWrapper).inflate(R.layout.fw_quick_panel_perf, (ViewGroup) viewPager, false));
                viewPager.setAdapter(new fj0(E0));
                fq fqVar = Scene.e;
                if (nv1.E().getInt("quick_panel_page", 0) == 1) {
                }
                gj0 gj0Var = new gj0(capsuleToggle);
                if (viewPager.R == null) {
                }
                viewPager.R.add(gj0Var);
                if (((Boolean) ym1Var2.a()).booleanValue()) {
                }
                capsuleToggle.setOnCheckedChangeListener(new p20(13, viewPager));
                View view3 = (View) E0.get(0);
                view = (View) E0.get(1);
                CompoundButton compoundButton = (CompoundButton) view.findViewById(R.id.fw_fas_state);
                View findViewById2 = view.findViewById(R.id.btn_powersave);
                View findViewById3 = view.findViewById(R.id.btn_defaultmode);
                View findViewById4 = view.findViewById(R.id.btn_gamemode);
                View findViewById5 = view.findViewById(R.id.btn_fastmode);
                findViewById = view.findViewById(R.id.btn_pedestal);
                String d3 = sg0.d(nv1.u(), "features/refresh_rate.conf");
                HashMap hashMap = new HashMap();
                xk1.A(d3, "path");
                split = lx0.d(d3).split("\n");
                length = split.length;
                i = 0;
                while (true) {
                    view2 = findViewById;
                    str = "=";
                    if (i < length) {
                    }
                    i++;
                    findViewById = view2;
                    length = r34;
                    split = strArr2;
                }
                boolean equals = (!hashMap.containsKey("enable") ? (String) hashMap.get("enable") : "0").equals("1");
                g = new pd1().g();
                tickSlider = (TickSlider) view.findViewById(R.id.fw_refresh_rate);
                ArrayList arrayList = new ArrayList(sq.Y1(c, 10));
                it = c.iterator();
                while (it.hasNext()) {
                }
                final List K2 = ww.K2(ww.P2(new LinkedHashSet(arrayList)));
                fq fqVar2 = Scene.e;
                String d4 = sg0.d(nv1.u(), "features/refresh_rate.conf");
                HashMap hashMap2 = new HashMap();
                xk1.A(d4, "path");
                lx0 lx0Var = lx0.f363a;
                String[] split2 = lx0.d(d4).split("\n");
                length2 = split2.length;
                i2 = 0;
                while (i2 < length2) {
                }
                if (!hashMap2.containsKey("normal_peak_rr")) {
                }
                xk1.z(r4, "featureConf().getValue(\"…ORMAL_PEAK_RR.toString())");
                Integer Z1 = yl1.Z1(r4);
                int min = Math.min(Z1 == null ? Z1.intValue() : 240, pd1Var.d());
                if (K2.isEmpty() ^ true) {
                }
                final cd1 cd1Var = new cd1();
                if (g) {
                }
                view.findViewById(R.id.fw_refresh_rate_title).setVisibility(8);
                tickSlider.setVisibility(8);
                final View[] viewArr = {findViewById2, findViewById3, findViewById4, findViewById5, view2};
                View[] viewArr2 = {findViewById2, findViewById3, findViewById4, findViewById5};
                rw b2 = a41.b();
                if (b2 == null) {
                }
                if (to1.d(context)) {
                }
                final ?? r25 = new Runnable() { // from class: a.xi0
                    @Override // java.lang.Runnable
                    public final void run() {
                        TickSlider tickSlider2 = tickSlider;
                        sj0 sj0Var = sj0.this;
                        xk1.A(sj0Var, "this$0");
                        ed1 ed1Var2 = ed1Var;
                        xk1.A(ed1Var2, "$selectedMode");
                        View[] viewArr3 = viewArr;
                        xk1.A(viewArr3, "$perfActions");
                        List list = K2;
                        xk1.A(list, "$rrValues");
                        String str5 = str4;
                        xk1.A(str5, "$app");
                        cd1 cd1Var2 = cd1Var;
                        xk1.A(cd1Var2, "$rrLastValue");
                        String str6 = sj0Var.c() ? a41.m : (String) ed1Var2.c;
                        for (int i6 = 0; i6 < 5; i6++) {
                            View view4 = viewArr3[i6];
                            Object tag = view4.getTag();
                            xk1.x(tag);
                            view4.setSelected(xk1.g(tag.toString(), str6));
                        }
                        if (!g || list.size() <= 1) {
                            return;
                        }
                        q30.K0(q30.b(za0.b), null, new rj0(sj0Var, str5, list, tickSlider2, cd1Var2, null), 3);
                    }
                };
                final ?? r23 = new Runnable() { // from class: a.yi0
                    @Override // java.lang.Runnable
                    public final void run() {
                        Runnable runnable = r25;
                        xk1.A(runnable, "$updateUI");
                        String str5 = str4;
                        xk1.A(str5, "$app");
                        Context context2 = context;
                        xk1.A(context2, "$context");
                        ed1 ed1Var2 = ed1Var;
                        xk1.A(ed1Var2, "$selectedMode");
                        sj0 sj0Var = this;
                        xk1.A(sj0Var, "this$0");
                        runnable.run();
                        if (booleanValue && !xk1.g(str5, context2.getPackageName()) && !xk1.g(ed1Var2.c, a41.m)) {
                            boolean g3 = xk1.g(ed1Var2.c, sj0Var.j);
                            SharedPreferences sharedPreferences = sj0Var.i;
                            if (g3) {
                                sharedPreferences.edit().remove(sj0Var.b()).apply();
                            } else {
                                sharedPreferences.edit().putString(sj0Var.b(), (String) ed1Var2.c).apply();
                            }
                        }
                        fq fqVar3 = Scene.e;
                        Scene.g.postDelayed(new zb(sj0Var, 24, ed1Var2), 300L);
                    }
                };
                if (d2) {
                }
                while (i3 < 4) {
                }
                if (g) {
                }
                final int i6 = 3;
                q30.K0(q30.b(za0.b), null, new nj0(new rs(), (CompoundButton) view3.findViewById(R.id.fw_bypass_state), context, mx1Var, null), 3);
                if (g2) {
                }
                compoundButton.setEnabled(false);
                if (z) {
                }
                if (z3) {
                }
                inflate.setOnTouchListener(new vk(inflate.findViewById(R.id.popup_window), i4, this));
                inflate.setOnKeyListener(new cj0(0, this));
                inflate.findViewById(R.id.fw_float_close).setOnClickListener(new ma0(i4, this));
                final mx1 mx1Var3 = new mx1(view3, 2);
                final View findViewById6 = view3.findViewById(R.id.fw_float_monitor);
                Boolean j = qh0.c.j();
                Boolean bool = Boolean.TRUE;
                findViewById6.setSelected(xk1.g(j, bool));
                final int i7 = 0;
                findViewById6.setOnClickListener(new View.OnClickListener() { // from class: a.bj0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        int i8 = i7;
                        View view5 = findViewById6;
                        Runnable runnable = mx1Var3;
                        switch (i8) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(qh0.c.j(), Boolean.TRUE)) {
                                    Context context2 = view5.getContext();
                                    xk1.z(context2, "context");
                                    new qh0(context2).b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context3 = view5.getContext();
                                    xk1.z(context3, "context");
                                    new qh0(context3);
                                    qh0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case 1:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!bk0.g.h()) {
                                    Context context4 = view5.getContext();
                                    xk1.z(context4, "context");
                                    bk0 bk0Var = new bk0(context4);
                                    bk0Var.c.getClass();
                                    bk0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context5 = view5.getContext();
                                    xk1.z(context5, "context");
                                    new bk0(context5).a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!wi0.v.h()) {
                                    Context context6 = view5.getContext();
                                    xk1.z(context6, "context");
                                    wi0 wi0Var = new wi0(context6);
                                    wi0Var.i.getClass();
                                    wi0Var.c("", 0);
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context7 = view5.getContext();
                                    xk1.z(context7, "context");
                                    new wi0(context7).b();
                                    view4.setSelected(false);
                                    break;
                                }
                            case 3:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                                    Context context8 = view5.getContext();
                                    xk1.z(context8, "context");
                                    new gi0(context8).c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context9 = view5.getContext();
                                    xk1.z(context9, "context");
                                    new gi0(context9).b(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context10 = view5.getContext();
                                xk1.z(context10, "context");
                                li0 li0Var = new li0(context10);
                                if (!xk1.g(li0.z.g(), Boolean.TRUE)) {
                                    li0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    li0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            default:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context11 = view5.getContext();
                                xk1.z(context11, "context");
                                gk0 gk0Var = new gk0(context11);
                                if (!xk1.g(gk0.f.g(), Boolean.TRUE)) {
                                    gk0Var.c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    gk0.b();
                                    view4.setSelected(false);
                                    break;
                                }
                        }
                    }
                });
                final View findViewById7 = view3.findViewById(R.id.fw_float_task);
                findViewById7.setSelected(bk0.g.h());
                findViewById7.setOnClickListener(new View.OnClickListener() { // from class: a.bj0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        int i8 = i4;
                        View view5 = findViewById7;
                        Runnable runnable = mx1Var3;
                        switch (i8) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(qh0.c.j(), Boolean.TRUE)) {
                                    Context context2 = view5.getContext();
                                    xk1.z(context2, "context");
                                    new qh0(context2).b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context3 = view5.getContext();
                                    xk1.z(context3, "context");
                                    new qh0(context3);
                                    qh0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case 1:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!bk0.g.h()) {
                                    Context context4 = view5.getContext();
                                    xk1.z(context4, "context");
                                    bk0 bk0Var = new bk0(context4);
                                    bk0Var.c.getClass();
                                    bk0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context5 = view5.getContext();
                                    xk1.z(context5, "context");
                                    new bk0(context5).a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!wi0.v.h()) {
                                    Context context6 = view5.getContext();
                                    xk1.z(context6, "context");
                                    wi0 wi0Var = new wi0(context6);
                                    wi0Var.i.getClass();
                                    wi0Var.c("", 0);
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context7 = view5.getContext();
                                    xk1.z(context7, "context");
                                    new wi0(context7).b();
                                    view4.setSelected(false);
                                    break;
                                }
                            case 3:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                                    Context context8 = view5.getContext();
                                    xk1.z(context8, "context");
                                    new gi0(context8).c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context9 = view5.getContext();
                                    xk1.z(context9, "context");
                                    new gi0(context9).b(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context10 = view5.getContext();
                                xk1.z(context10, "context");
                                li0 li0Var = new li0(context10);
                                if (!xk1.g(li0.z.g(), Boolean.TRUE)) {
                                    li0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    li0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            default:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context11 = view5.getContext();
                                xk1.z(context11, "context");
                                gk0 gk0Var = new gk0(context11);
                                if (!xk1.g(gk0.f.g(), Boolean.TRUE)) {
                                    gk0Var.c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    gk0.b();
                                    view4.setSelected(false);
                                    break;
                                }
                        }
                    }
                });
                final View findViewById8 = view3.findViewById(R.id.fw_float_threads);
                findViewById8.setSelected(wi0.v.h());
                final int i8 = 2;
                findViewById8.setOnClickListener(new View.OnClickListener() { // from class: a.bj0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        int i82 = i8;
                        View view5 = findViewById8;
                        Runnable runnable = mx1Var3;
                        switch (i82) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(qh0.c.j(), Boolean.TRUE)) {
                                    Context context2 = view5.getContext();
                                    xk1.z(context2, "context");
                                    new qh0(context2).b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context3 = view5.getContext();
                                    xk1.z(context3, "context");
                                    new qh0(context3);
                                    qh0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case 1:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!bk0.g.h()) {
                                    Context context4 = view5.getContext();
                                    xk1.z(context4, "context");
                                    bk0 bk0Var = new bk0(context4);
                                    bk0Var.c.getClass();
                                    bk0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context5 = view5.getContext();
                                    xk1.z(context5, "context");
                                    new bk0(context5).a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!wi0.v.h()) {
                                    Context context6 = view5.getContext();
                                    xk1.z(context6, "context");
                                    wi0 wi0Var = new wi0(context6);
                                    wi0Var.i.getClass();
                                    wi0Var.c("", 0);
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context7 = view5.getContext();
                                    xk1.z(context7, "context");
                                    new wi0(context7).b();
                                    view4.setSelected(false);
                                    break;
                                }
                            case 3:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                                    Context context8 = view5.getContext();
                                    xk1.z(context8, "context");
                                    new gi0(context8).c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context9 = view5.getContext();
                                    xk1.z(context9, "context");
                                    new gi0(context9).b(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context10 = view5.getContext();
                                xk1.z(context10, "context");
                                li0 li0Var = new li0(context10);
                                if (!xk1.g(li0.z.g(), Boolean.TRUE)) {
                                    li0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    li0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            default:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context11 = view5.getContext();
                                xk1.z(context11, "context");
                                gk0 gk0Var = new gk0(context11);
                                if (!xk1.g(gk0.f.g(), Boolean.TRUE)) {
                                    gk0Var.c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    gk0.b();
                                    view4.setSelected(false);
                                    break;
                                }
                        }
                    }
                });
                final View findViewById9 = view3.findViewById(R.id.fw_float_fps);
                findViewById9.setSelected(xk1.g(gi0.z.g(), bool));
                findViewById9.setOnClickListener(new View.OnClickListener() { // from class: a.bj0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        int i82 = i6;
                        View view5 = findViewById9;
                        Runnable runnable = mx1Var3;
                        switch (i82) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(qh0.c.j(), Boolean.TRUE)) {
                                    Context context2 = view5.getContext();
                                    xk1.z(context2, "context");
                                    new qh0(context2).b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context3 = view5.getContext();
                                    xk1.z(context3, "context");
                                    new qh0(context3);
                                    qh0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case 1:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!bk0.g.h()) {
                                    Context context4 = view5.getContext();
                                    xk1.z(context4, "context");
                                    bk0 bk0Var = new bk0(context4);
                                    bk0Var.c.getClass();
                                    bk0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context5 = view5.getContext();
                                    xk1.z(context5, "context");
                                    new bk0(context5).a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!wi0.v.h()) {
                                    Context context6 = view5.getContext();
                                    xk1.z(context6, "context");
                                    wi0 wi0Var = new wi0(context6);
                                    wi0Var.i.getClass();
                                    wi0Var.c("", 0);
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context7 = view5.getContext();
                                    xk1.z(context7, "context");
                                    new wi0(context7).b();
                                    view4.setSelected(false);
                                    break;
                                }
                            case 3:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                                    Context context8 = view5.getContext();
                                    xk1.z(context8, "context");
                                    new gi0(context8).c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context9 = view5.getContext();
                                    xk1.z(context9, "context");
                                    new gi0(context9).b(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context10 = view5.getContext();
                                xk1.z(context10, "context");
                                li0 li0Var = new li0(context10);
                                if (!xk1.g(li0.z.g(), Boolean.TRUE)) {
                                    li0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    li0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            default:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context11 = view5.getContext();
                                xk1.z(context11, "context");
                                gk0 gk0Var = new gk0(context11);
                                if (!xk1.g(gk0.f.g(), Boolean.TRUE)) {
                                    gk0Var.c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    gk0.b();
                                    view4.setSelected(false);
                                    break;
                                }
                        }
                    }
                });
                final View findViewById10 = view3.findViewById(R.id.fw_float_monitor_mini);
                findViewById10.setSelected(xk1.g(li0.z.g(), bool));
                final int i9 = 4;
                findViewById10.setOnClickListener(new View.OnClickListener() { // from class: a.bj0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        int i82 = i9;
                        View view5 = findViewById10;
                        Runnable runnable = mx1Var3;
                        switch (i82) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(qh0.c.j(), Boolean.TRUE)) {
                                    Context context2 = view5.getContext();
                                    xk1.z(context2, "context");
                                    new qh0(context2).b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context3 = view5.getContext();
                                    xk1.z(context3, "context");
                                    new qh0(context3);
                                    qh0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case 1:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!bk0.g.h()) {
                                    Context context4 = view5.getContext();
                                    xk1.z(context4, "context");
                                    bk0 bk0Var = new bk0(context4);
                                    bk0Var.c.getClass();
                                    bk0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context5 = view5.getContext();
                                    xk1.z(context5, "context");
                                    new bk0(context5).a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!wi0.v.h()) {
                                    Context context6 = view5.getContext();
                                    xk1.z(context6, "context");
                                    wi0 wi0Var = new wi0(context6);
                                    wi0Var.i.getClass();
                                    wi0Var.c("", 0);
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context7 = view5.getContext();
                                    xk1.z(context7, "context");
                                    new wi0(context7).b();
                                    view4.setSelected(false);
                                    break;
                                }
                            case 3:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                                    Context context8 = view5.getContext();
                                    xk1.z(context8, "context");
                                    new gi0(context8).c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context9 = view5.getContext();
                                    xk1.z(context9, "context");
                                    new gi0(context9).b(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context10 = view5.getContext();
                                xk1.z(context10, "context");
                                li0 li0Var = new li0(context10);
                                if (!xk1.g(li0.z.g(), Boolean.TRUE)) {
                                    li0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    li0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            default:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context11 = view5.getContext();
                                xk1.z(context11, "context");
                                gk0 gk0Var = new gk0(context11);
                                if (!xk1.g(gk0.f.g(), Boolean.TRUE)) {
                                    gk0Var.c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    gk0.b();
                                    view4.setSelected(false);
                                    break;
                                }
                        }
                    }
                });
                final View findViewById11 = view3.findViewById(R.id.fw_float_monitor_temp);
                findViewById11.setSelected(xk1.g(gk0.f.g(), bool));
                final int i10 = 5;
                findViewById11.setOnClickListener(new View.OnClickListener() { // from class: a.bj0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        int i82 = i10;
                        View view5 = findViewById11;
                        Runnable runnable = mx1Var3;
                        switch (i82) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(qh0.c.j(), Boolean.TRUE)) {
                                    Context context2 = view5.getContext();
                                    xk1.z(context2, "context");
                                    new qh0(context2).b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context3 = view5.getContext();
                                    xk1.z(context3, "context");
                                    new qh0(context3);
                                    qh0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case 1:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!bk0.g.h()) {
                                    Context context4 = view5.getContext();
                                    xk1.z(context4, "context");
                                    bk0 bk0Var = new bk0(context4);
                                    bk0Var.c.getClass();
                                    bk0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context5 = view5.getContext();
                                    xk1.z(context5, "context");
                                    new bk0(context5).a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!wi0.v.h()) {
                                    Context context6 = view5.getContext();
                                    xk1.z(context6, "context");
                                    wi0 wi0Var = new wi0(context6);
                                    wi0Var.i.getClass();
                                    wi0Var.c("", 0);
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context7 = view5.getContext();
                                    xk1.z(context7, "context");
                                    new wi0(context7).b();
                                    view4.setSelected(false);
                                    break;
                                }
                            case 3:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                                    Context context8 = view5.getContext();
                                    xk1.z(context8, "context");
                                    new gi0(context8).c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context9 = view5.getContext();
                                    xk1.z(context9, "context");
                                    new gi0(context9).b(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context10 = view5.getContext();
                                xk1.z(context10, "context");
                                li0 li0Var = new li0(context10);
                                if (!xk1.g(li0.z.g(), Boolean.TRUE)) {
                                    li0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    li0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            default:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context11 = view5.getContext();
                                xk1.z(context11, "context");
                                gk0 gk0Var = new gk0(context11);
                                if (!xk1.g(gk0.f.g(), Boolean.TRUE)) {
                                    gk0Var.c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    gk0.b();
                                    view4.setSelected(false);
                                    break;
                                }
                        }
                    }
                });
                r25.run();
                return inflate;
            }
        } catch (Exception unused2) {
            ym1Var = ym1Var3;
        }
        mx1 mx1Var22 = new mx1(inflate, 1);
        viewPager = (ViewPager) inflate.findViewById(R.id.fw_panel_pager);
        CapsuleToggle capsuleToggle2 = (CapsuleToggle) inflate.findViewById(R.id.fw_panel_toggle);
        List E02 = xk1.E0(LayoutInflater.from(contextThemeWrapper).inflate(R.layout.fw_quick_panel_basic, (ViewGroup) viewPager, false), LayoutInflater.from(contextThemeWrapper).inflate(R.layout.fw_quick_panel_perf, (ViewGroup) viewPager, false));
        viewPager.setAdapter(new fj0(E02));
        fq fqVar3 = Scene.e;
        if (nv1.E().getInt("quick_panel_page", 0) == 1) {
            viewPager.v = false;
            viewPager.u(1, 0, false, false);
            capsuleToggle2.c(1, false);
        }
        gj0 gj0Var2 = new gj0(capsuleToggle2);
        if (viewPager.R == null) {
            viewPager.R = new ArrayList();
        }
        viewPager.R.add(gj0Var2);
        if (((Boolean) ym1Var2.a()).booleanValue()) {
            capsuleToggle2.setThumbColor(-10263706);
            capsuleToggle2.setTextColorActive(-1);
        }
        capsuleToggle2.setOnCheckedChangeListener(new p20(13, viewPager));
        View view32 = (View) E02.get(0);
        view = (View) E02.get(1);
        CompoundButton compoundButton2 = (CompoundButton) view.findViewById(R.id.fw_fas_state);
        View findViewById22 = view.findViewById(R.id.btn_powersave);
        View findViewById32 = view.findViewById(R.id.btn_defaultmode);
        View findViewById42 = view.findViewById(R.id.btn_gamemode);
        View findViewById52 = view.findViewById(R.id.btn_fastmode);
        findViewById = view.findViewById(R.id.btn_pedestal);
        String d32 = sg0.d(nv1.u(), "features/refresh_rate.conf");
        HashMap hashMap3 = new HashMap();
        xk1.A(d32, "path");
        split = lx0.d(d32).split("\n");
        length = split.length;
        i = 0;
        while (true) {
            view2 = findViewById;
            str = "=";
            if (i < length) {
                break;
            }
            int i11 = length;
            String str5 = split[i];
            if (str5.contains("=")) {
                String[] split3 = str5.split("=");
                strArr2 = split;
                if (split3.length > 1) {
                    hashMap3.put(split3[0], split3[1]);
                } else {
                    hashMap3.put(split3[0], "");
                }
            } else {
                strArr2 = split;
            }
            i++;
            findViewById = view2;
            length = i11;
            split = strArr2;
        }
        boolean equals2 = (!hashMap3.containsKey("enable") ? (String) hashMap3.get("enable") : "0").equals("1");
        g = new pd1().g();
        tickSlider = (TickSlider) view.findViewById(R.id.fw_refresh_rate);
        ArrayList arrayList2 = new ArrayList(sq.Y1(c, 10));
        it = c.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(xk1.m1(((md1) it.next()).d)));
        }
        final List K22 = ww.K2(ww.P2(new LinkedHashSet(arrayList2)));
        fq fqVar22 = Scene.e;
        String d42 = sg0.d(nv1.u(), "features/refresh_rate.conf");
        HashMap hashMap22 = new HashMap();
        xk1.A(d42, "path");
        lx0 lx0Var2 = lx0.f363a;
        String[] split22 = lx0.d(d42).split("\n");
        length2 = split22.length;
        i2 = 0;
        while (i2 < length2) {
            String str6 = split22[i2];
            if (str6.contains(str)) {
                String[] split4 = str6.split(str);
                strArr = split22;
                if (split4.length > 1) {
                    str3 = str;
                    hashMap22.put(split4[0], split4[1]);
                } else {
                    str3 = str;
                    hashMap22.put(split4[0], "");
                }
            } else {
                strArr = split22;
                str3 = str;
            }
            i2++;
            split22 = strArr;
            str = str3;
        }
        String str7 = !hashMap22.containsKey("normal_peak_rr") ? (String) hashMap22.get("normal_peak_rr") : "240";
        xk1.z(str7, "featureConf().getValue(\"…ORMAL_PEAK_RR.toString())");
        Integer Z12 = yl1.Z1(str7);
        int min2 = Math.min(Z12 == null ? Z12.intValue() : 240, pd1Var.d());
        boolean z4 = !(K22.isEmpty() ^ true) && min2 < ((Number) ww.D2(K22)).intValue();
        final cd1 cd1Var2 = new cd1();
        if (g || K22.size() <= 1) {
            view.findViewById(R.id.fw_refresh_rate_title).setVisibility(8);
            tickSlider.setVisibility(8);
        } else {
            ArrayList arrayList3 = new ArrayList(sq.Y1(K22, 10));
            Iterator it2 = K22.iterator();
            while (it2.hasNext()) {
                arrayList3.add(String.valueOf(((Number) it2.next()).intValue()));
            }
            tickSlider.setOptions(arrayList3);
            tickSlider.setSelectedIndex(K22.size() - 1);
        }
        final View[] viewArr3 = {findViewById22, findViewById32, findViewById42, findViewById52, view2};
        View[] viewArr22 = {findViewById22, findViewById32, findViewById42, findViewById52};
        rw b22 = a41.b();
        z = b22 == null && b22.b && booleanValue;
        if (to1.d(context)) {
            ((ImageView) inflate.findViewById(R.id.fw_float_close)).setColorFilter(-1);
        }
        final xi0 r252 = new Runnable() { // from class: a.xi0
            @Override // java.lang.Runnable
            public final void run() {
                TickSlider tickSlider2 = tickSlider;
                sj0 sj0Var = sj0.this;
                xk1.A(sj0Var, "this$0");
                ed1 ed1Var2 = ed1Var;
                xk1.A(ed1Var2, "$selectedMode");
                View[] viewArr32 = viewArr3;
                xk1.A(viewArr32, "$perfActions");
                List list = K22;
                xk1.A(list, "$rrValues");
                String str52 = str4;
                xk1.A(str52, "$app");
                cd1 cd1Var22 = cd1Var2;
                xk1.A(cd1Var22, "$rrLastValue");
                String str62 = sj0Var.c() ? a41.m : (String) ed1Var2.c;
                for (int i62 = 0; i62 < 5; i62++) {
                    View view4 = viewArr32[i62];
                    Object tag = view4.getTag();
                    xk1.x(tag);
                    view4.setSelected(xk1.g(tag.toString(), str62));
                }
                if (!g || list.size() <= 1) {
                    return;
                }
                q30.K0(q30.b(za0.b), null, new rj0(sj0Var, str52, list, tickSlider2, cd1Var22, null), 3);
            }
        };
        final ?? r232 = new Runnable() { // from class: a.yi0
            @Override // java.lang.Runnable
            public final void run() {
                Runnable runnable = r252;
                xk1.A(runnable, "$updateUI");
                String str52 = str4;
                xk1.A(str52, "$app");
                Context context2 = context;
                xk1.A(context2, "$context");
                ed1 ed1Var2 = ed1Var;
                xk1.A(ed1Var2, "$selectedMode");
                sj0 sj0Var = this;
                xk1.A(sj0Var, "this$0");
                runnable.run();
                if (booleanValue && !xk1.g(str52, context2.getPackageName()) && !xk1.g(ed1Var2.c, a41.m)) {
                    boolean g3 = xk1.g(ed1Var2.c, sj0Var.j);
                    SharedPreferences sharedPreferences = sj0Var.i;
                    if (g3) {
                        sharedPreferences.edit().remove(sj0Var.b()).apply();
                    } else {
                        sharedPreferences.edit().putString(sj0Var.b(), (String) ed1Var2.c).apply();
                    }
                }
                fq fqVar32 = Scene.e;
                Scene.g.postDelayed(new zb(sj0Var, 24, ed1Var2), 300L);
            }
        };
        if (d2 || !((Boolean) ym1Var.a()).booleanValue()) {
            for (i3 = 0; i3 < 4; i3++) {
                viewArr22[i3].setOnClickListener(new b71(13));
            }
        } else {
            for (int i12 = 0; i12 < 4; i12++) {
                viewArr22[i12].setOnClickListener(new zi0(this, z3, mx1Var22, ed1Var, (yi0) r232));
            }
        }
        if (g) {
            mx1Var = mx1Var22;
            str2 = str4;
            i4 = 1;
        } else {
            i4 = 1;
            if (K22.size() > 1) {
                str2 = str4;
                mx1Var = mx1Var22;
                tickSlider.setOnSelect(new jj0(K22, equals2, z3, booleanValue, this, context, z4, min2, cd1Var2, str2, r252));
            } else {
                mx1Var = mx1Var22;
                str2 = str4;
            }
        }
        final int i62 = 3;
        q30.K0(q30.b(za0.b), null, new nj0(new rs(), (CompoundButton) view32.findViewById(R.id.fw_bypass_state), context, mx1Var, null), 3);
        if (g2) {
            ze0 ze0Var = this.l;
            ze0Var.getClass();
            if (ze0.h() && booleanValue) {
                final boolean z5 = !ze0Var.e();
                final View findViewById12 = view.findViewById(R.id.fw_fas_adjust);
                compoundButton2.setChecked(ze0Var.g(str2));
                if (z5) {
                    SeekBar seekBar = (SeekBar) view.findViewById(R.id.fw_fas_adjust_fps);
                    seekBar.setFormatter(oj0.d);
                    Integer b3 = ze0Var.b(str2);
                    seekBar.setProgress(b3 != null ? b3.intValue() : -50);
                    seekBar.setOnChange(new ef1(this, 11, str2));
                    findViewById12.setVisibility(compoundButton2.isChecked() ? 0 : 8);
                }
                final String str8 = str2;
                final mx1 mx1Var4 = mx1Var;
                compoundButton2.setOnClickListener(new View.OnClickListener() { // from class: a.aj0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        sj0 sj0Var = sj0.this;
                        xk1.A(sj0Var, "this$0");
                        String str9 = str8;
                        xk1.A(str9, "$app");
                        Runnable runnable = r232;
                        xk1.A(runnable, "$switchMode");
                        Runnable runnable2 = mx1Var4;
                        xk1.A(runnable2, "$hapticFeedback");
                        xk1.y(view4, "null cannot be cast to non-null type android.widget.CompoundButton");
                        boolean isChecked = ((CompoundButton) view4).isChecked();
                        sj0Var.l.i(str9, isChecked);
                        if (z5) {
                            findViewById12.setVisibility(isChecked ? 0 : 8);
                        }
                        runnable.run();
                        runnable2.run();
                    }
                });
                if (z) {
                    view2.setOnClickListener(new zi0(z3, mx1Var, this, ed1Var, (yi0) r232));
                    z2 = false;
                } else {
                    z2 = false;
                    view2.setEnabled(false);
                }
                if (z3) {
                    Integer[] numArr = new Integer[3];
                    numArr[z2 ? 1 : 0] = Integer.valueOf(R.id.fw_app_light);
                    numArr[i4] = Integer.valueOf(R.id.fw_app_dis_notice);
                    numArr[2] = Integer.valueOf(R.id.fw_app_gps);
                    int i13 = z2 ? 1 : 0;
                    while (i13 < 3) {
                        ((CompoundButton) view32.findViewById(numArr[i13].intValue())).setEnabled(z2);
                        i13++;
                        z2 = false;
                    }
                } else {
                    CompoundButton compoundButton3 = (CompoundButton) view32.findViewById(R.id.fw_app_light);
                    compoundButton3.setChecked(d.aloneLight);
                    mx1 mx1Var5 = mx1Var;
                    compoundButton3.setOnClickListener(new a9(mx1Var5, (Object) d, (Object) fvVar, (Object) this, (Object) ed1Var, 9));
                    CompoundButton compoundButton4 = (CompoundButton) view32.findViewById(R.id.fw_app_dis_notice);
                    compoundButton4.setChecked(d.disNotice);
                    compoundButton4.setOnClickListener(new a9(mx1Var5, (Object) context, (Object) d, (Object) fvVar, (Object) this, 10));
                    CompoundButton compoundButton5 = (CompoundButton) view32.findViewById(R.id.fw_app_gps);
                    compoundButton5.setChecked(d.gpsOn);
                    compoundButton5.setOnClickListener(new d71(mx1Var5, d, fvVar, this, 11));
                }
                inflate.setOnTouchListener(new vk(inflate.findViewById(R.id.popup_window), i4, this));
                inflate.setOnKeyListener(new cj0(0, this));
                inflate.findViewById(R.id.fw_float_close).setOnClickListener(new ma0(i4, this));
                final mx1 mx1Var32 = new mx1(view32, 2);
                final View findViewById62 = view32.findViewById(R.id.fw_float_monitor);
                Boolean j2 = qh0.c.j();
                Boolean bool2 = Boolean.TRUE;
                findViewById62.setSelected(xk1.g(j2, bool2));
                final int i72 = 0;
                findViewById62.setOnClickListener(new View.OnClickListener() { // from class: a.bj0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        int i82 = i72;
                        View view5 = findViewById62;
                        Runnable runnable = mx1Var32;
                        switch (i82) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(qh0.c.j(), Boolean.TRUE)) {
                                    Context context2 = view5.getContext();
                                    xk1.z(context2, "context");
                                    new qh0(context2).b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context3 = view5.getContext();
                                    xk1.z(context3, "context");
                                    new qh0(context3);
                                    qh0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case 1:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!bk0.g.h()) {
                                    Context context4 = view5.getContext();
                                    xk1.z(context4, "context");
                                    bk0 bk0Var = new bk0(context4);
                                    bk0Var.c.getClass();
                                    bk0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context5 = view5.getContext();
                                    xk1.z(context5, "context");
                                    new bk0(context5).a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!wi0.v.h()) {
                                    Context context6 = view5.getContext();
                                    xk1.z(context6, "context");
                                    wi0 wi0Var = new wi0(context6);
                                    wi0Var.i.getClass();
                                    wi0Var.c("", 0);
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context7 = view5.getContext();
                                    xk1.z(context7, "context");
                                    new wi0(context7).b();
                                    view4.setSelected(false);
                                    break;
                                }
                            case 3:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                                    Context context8 = view5.getContext();
                                    xk1.z(context8, "context");
                                    new gi0(context8).c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context9 = view5.getContext();
                                    xk1.z(context9, "context");
                                    new gi0(context9).b(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context10 = view5.getContext();
                                xk1.z(context10, "context");
                                li0 li0Var = new li0(context10);
                                if (!xk1.g(li0.z.g(), Boolean.TRUE)) {
                                    li0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    li0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            default:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context11 = view5.getContext();
                                xk1.z(context11, "context");
                                gk0 gk0Var = new gk0(context11);
                                if (!xk1.g(gk0.f.g(), Boolean.TRUE)) {
                                    gk0Var.c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    gk0.b();
                                    view4.setSelected(false);
                                    break;
                                }
                        }
                    }
                });
                final View findViewById72 = view32.findViewById(R.id.fw_float_task);
                findViewById72.setSelected(bk0.g.h());
                findViewById72.setOnClickListener(new View.OnClickListener() { // from class: a.bj0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        int i82 = i4;
                        View view5 = findViewById72;
                        Runnable runnable = mx1Var32;
                        switch (i82) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(qh0.c.j(), Boolean.TRUE)) {
                                    Context context2 = view5.getContext();
                                    xk1.z(context2, "context");
                                    new qh0(context2).b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context3 = view5.getContext();
                                    xk1.z(context3, "context");
                                    new qh0(context3);
                                    qh0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case 1:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!bk0.g.h()) {
                                    Context context4 = view5.getContext();
                                    xk1.z(context4, "context");
                                    bk0 bk0Var = new bk0(context4);
                                    bk0Var.c.getClass();
                                    bk0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context5 = view5.getContext();
                                    xk1.z(context5, "context");
                                    new bk0(context5).a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!wi0.v.h()) {
                                    Context context6 = view5.getContext();
                                    xk1.z(context6, "context");
                                    wi0 wi0Var = new wi0(context6);
                                    wi0Var.i.getClass();
                                    wi0Var.c("", 0);
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context7 = view5.getContext();
                                    xk1.z(context7, "context");
                                    new wi0(context7).b();
                                    view4.setSelected(false);
                                    break;
                                }
                            case 3:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                                    Context context8 = view5.getContext();
                                    xk1.z(context8, "context");
                                    new gi0(context8).c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context9 = view5.getContext();
                                    xk1.z(context9, "context");
                                    new gi0(context9).b(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context10 = view5.getContext();
                                xk1.z(context10, "context");
                                li0 li0Var = new li0(context10);
                                if (!xk1.g(li0.z.g(), Boolean.TRUE)) {
                                    li0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    li0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            default:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context11 = view5.getContext();
                                xk1.z(context11, "context");
                                gk0 gk0Var = new gk0(context11);
                                if (!xk1.g(gk0.f.g(), Boolean.TRUE)) {
                                    gk0Var.c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    gk0.b();
                                    view4.setSelected(false);
                                    break;
                                }
                        }
                    }
                });
                final View findViewById82 = view32.findViewById(R.id.fw_float_threads);
                findViewById82.setSelected(wi0.v.h());
                final int i82 = 2;
                findViewById82.setOnClickListener(new View.OnClickListener() { // from class: a.bj0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        int i822 = i82;
                        View view5 = findViewById82;
                        Runnable runnable = mx1Var32;
                        switch (i822) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(qh0.c.j(), Boolean.TRUE)) {
                                    Context context2 = view5.getContext();
                                    xk1.z(context2, "context");
                                    new qh0(context2).b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context3 = view5.getContext();
                                    xk1.z(context3, "context");
                                    new qh0(context3);
                                    qh0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case 1:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!bk0.g.h()) {
                                    Context context4 = view5.getContext();
                                    xk1.z(context4, "context");
                                    bk0 bk0Var = new bk0(context4);
                                    bk0Var.c.getClass();
                                    bk0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context5 = view5.getContext();
                                    xk1.z(context5, "context");
                                    new bk0(context5).a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!wi0.v.h()) {
                                    Context context6 = view5.getContext();
                                    xk1.z(context6, "context");
                                    wi0 wi0Var = new wi0(context6);
                                    wi0Var.i.getClass();
                                    wi0Var.c("", 0);
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context7 = view5.getContext();
                                    xk1.z(context7, "context");
                                    new wi0(context7).b();
                                    view4.setSelected(false);
                                    break;
                                }
                            case 3:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                                    Context context8 = view5.getContext();
                                    xk1.z(context8, "context");
                                    new gi0(context8).c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context9 = view5.getContext();
                                    xk1.z(context9, "context");
                                    new gi0(context9).b(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context10 = view5.getContext();
                                xk1.z(context10, "context");
                                li0 li0Var = new li0(context10);
                                if (!xk1.g(li0.z.g(), Boolean.TRUE)) {
                                    li0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    li0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            default:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context11 = view5.getContext();
                                xk1.z(context11, "context");
                                gk0 gk0Var = new gk0(context11);
                                if (!xk1.g(gk0.f.g(), Boolean.TRUE)) {
                                    gk0Var.c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    gk0.b();
                                    view4.setSelected(false);
                                    break;
                                }
                        }
                    }
                });
                final View findViewById92 = view32.findViewById(R.id.fw_float_fps);
                findViewById92.setSelected(xk1.g(gi0.z.g(), bool2));
                findViewById92.setOnClickListener(new View.OnClickListener() { // from class: a.bj0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        int i822 = i62;
                        View view5 = findViewById92;
                        Runnable runnable = mx1Var32;
                        switch (i822) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(qh0.c.j(), Boolean.TRUE)) {
                                    Context context2 = view5.getContext();
                                    xk1.z(context2, "context");
                                    new qh0(context2).b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context3 = view5.getContext();
                                    xk1.z(context3, "context");
                                    new qh0(context3);
                                    qh0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case 1:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!bk0.g.h()) {
                                    Context context4 = view5.getContext();
                                    xk1.z(context4, "context");
                                    bk0 bk0Var = new bk0(context4);
                                    bk0Var.c.getClass();
                                    bk0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context5 = view5.getContext();
                                    xk1.z(context5, "context");
                                    new bk0(context5).a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!wi0.v.h()) {
                                    Context context6 = view5.getContext();
                                    xk1.z(context6, "context");
                                    wi0 wi0Var = new wi0(context6);
                                    wi0Var.i.getClass();
                                    wi0Var.c("", 0);
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context7 = view5.getContext();
                                    xk1.z(context7, "context");
                                    new wi0(context7).b();
                                    view4.setSelected(false);
                                    break;
                                }
                            case 3:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                                    Context context8 = view5.getContext();
                                    xk1.z(context8, "context");
                                    new gi0(context8).c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context9 = view5.getContext();
                                    xk1.z(context9, "context");
                                    new gi0(context9).b(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context10 = view5.getContext();
                                xk1.z(context10, "context");
                                li0 li0Var = new li0(context10);
                                if (!xk1.g(li0.z.g(), Boolean.TRUE)) {
                                    li0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    li0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            default:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context11 = view5.getContext();
                                xk1.z(context11, "context");
                                gk0 gk0Var = new gk0(context11);
                                if (!xk1.g(gk0.f.g(), Boolean.TRUE)) {
                                    gk0Var.c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    gk0.b();
                                    view4.setSelected(false);
                                    break;
                                }
                        }
                    }
                });
                final View findViewById102 = view32.findViewById(R.id.fw_float_monitor_mini);
                findViewById102.setSelected(xk1.g(li0.z.g(), bool2));
                final int i92 = 4;
                findViewById102.setOnClickListener(new View.OnClickListener() { // from class: a.bj0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        int i822 = i92;
                        View view5 = findViewById102;
                        Runnable runnable = mx1Var32;
                        switch (i822) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(qh0.c.j(), Boolean.TRUE)) {
                                    Context context2 = view5.getContext();
                                    xk1.z(context2, "context");
                                    new qh0(context2).b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context3 = view5.getContext();
                                    xk1.z(context3, "context");
                                    new qh0(context3);
                                    qh0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case 1:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!bk0.g.h()) {
                                    Context context4 = view5.getContext();
                                    xk1.z(context4, "context");
                                    bk0 bk0Var = new bk0(context4);
                                    bk0Var.c.getClass();
                                    bk0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context5 = view5.getContext();
                                    xk1.z(context5, "context");
                                    new bk0(context5).a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!wi0.v.h()) {
                                    Context context6 = view5.getContext();
                                    xk1.z(context6, "context");
                                    wi0 wi0Var = new wi0(context6);
                                    wi0Var.i.getClass();
                                    wi0Var.c("", 0);
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context7 = view5.getContext();
                                    xk1.z(context7, "context");
                                    new wi0(context7).b();
                                    view4.setSelected(false);
                                    break;
                                }
                            case 3:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                                    Context context8 = view5.getContext();
                                    xk1.z(context8, "context");
                                    new gi0(context8).c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context9 = view5.getContext();
                                    xk1.z(context9, "context");
                                    new gi0(context9).b(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context10 = view5.getContext();
                                xk1.z(context10, "context");
                                li0 li0Var = new li0(context10);
                                if (!xk1.g(li0.z.g(), Boolean.TRUE)) {
                                    li0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    li0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            default:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context11 = view5.getContext();
                                xk1.z(context11, "context");
                                gk0 gk0Var = new gk0(context11);
                                if (!xk1.g(gk0.f.g(), Boolean.TRUE)) {
                                    gk0Var.c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    gk0.b();
                                    view4.setSelected(false);
                                    break;
                                }
                        }
                    }
                });
                final View findViewById112 = view32.findViewById(R.id.fw_float_monitor_temp);
                findViewById112.setSelected(xk1.g(gk0.f.g(), bool2));
                final int i102 = 5;
                findViewById112.setOnClickListener(new View.OnClickListener() { // from class: a.bj0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        int i822 = i102;
                        View view5 = findViewById112;
                        Runnable runnable = mx1Var32;
                        switch (i822) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(qh0.c.j(), Boolean.TRUE)) {
                                    Context context2 = view5.getContext();
                                    xk1.z(context2, "context");
                                    new qh0(context2).b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context3 = view5.getContext();
                                    xk1.z(context3, "context");
                                    new qh0(context3);
                                    qh0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case 1:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!bk0.g.h()) {
                                    Context context4 = view5.getContext();
                                    xk1.z(context4, "context");
                                    bk0 bk0Var = new bk0(context4);
                                    bk0Var.c.getClass();
                                    bk0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context5 = view5.getContext();
                                    xk1.z(context5, "context");
                                    new bk0(context5).a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!wi0.v.h()) {
                                    Context context6 = view5.getContext();
                                    xk1.z(context6, "context");
                                    wi0 wi0Var = new wi0(context6);
                                    wi0Var.i.getClass();
                                    wi0Var.c("", 0);
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context7 = view5.getContext();
                                    xk1.z(context7, "context");
                                    new wi0(context7).b();
                                    view4.setSelected(false);
                                    break;
                                }
                            case 3:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                                    Context context8 = view5.getContext();
                                    xk1.z(context8, "context");
                                    new gi0(context8).c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    Context context9 = view5.getContext();
                                    xk1.z(context9, "context");
                                    new gi0(context9).b(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context10 = view5.getContext();
                                xk1.z(context10, "context");
                                li0 li0Var = new li0(context10);
                                if (!xk1.g(li0.z.g(), Boolean.TRUE)) {
                                    li0Var.b();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    li0.a(true);
                                    view4.setSelected(false);
                                    break;
                                }
                            default:
                                xk1.A(runnable, "$hapticFeedback");
                                runnable.run();
                                Context context11 = view5.getContext();
                                xk1.z(context11, "context");
                                gk0 gk0Var = new gk0(context11);
                                if (!xk1.g(gk0.f.g(), Boolean.TRUE)) {
                                    gk0Var.c();
                                    view4.setSelected(true);
                                    break;
                                } else {
                                    gk0.b();
                                    view4.setSelected(false);
                                    break;
                                }
                        }
                    }
                });
                r252.run();
                return inflate;
            }
        }
        compoundButton2.setEnabled(false);
        if (z) {
        }
        if (z3) {
        }
        inflate.setOnTouchListener(new vk(inflate.findViewById(R.id.popup_window), i4, this));
        inflate.setOnKeyListener(new cj0(0, this));
        inflate.findViewById(R.id.fw_float_close).setOnClickListener(new ma0(i4, this));
        final mx1 mx1Var322 = new mx1(view32, 2);
        final View findViewById622 = view32.findViewById(R.id.fw_float_monitor);
        Boolean j22 = qh0.c.j();
        Boolean bool22 = Boolean.TRUE;
        findViewById622.setSelected(xk1.g(j22, bool22));
        final int i722 = 0;
        findViewById622.setOnClickListener(new View.OnClickListener() { // from class: a.bj0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                int i822 = i722;
                View view5 = findViewById622;
                Runnable runnable = mx1Var322;
                switch (i822) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!xk1.g(qh0.c.j(), Boolean.TRUE)) {
                            Context context2 = view5.getContext();
                            xk1.z(context2, "context");
                            new qh0(context2).b();
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context3 = view5.getContext();
                            xk1.z(context3, "context");
                            new qh0(context3);
                            qh0.a(true);
                            view4.setSelected(false);
                            break;
                        }
                    case 1:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!bk0.g.h()) {
                            Context context4 = view5.getContext();
                            xk1.z(context4, "context");
                            bk0 bk0Var = new bk0(context4);
                            bk0Var.c.getClass();
                            bk0Var.b();
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context5 = view5.getContext();
                            xk1.z(context5, "context");
                            new bk0(context5).a(true);
                            view4.setSelected(false);
                            break;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!wi0.v.h()) {
                            Context context6 = view5.getContext();
                            xk1.z(context6, "context");
                            wi0 wi0Var = new wi0(context6);
                            wi0Var.i.getClass();
                            wi0Var.c("", 0);
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context7 = view5.getContext();
                            xk1.z(context7, "context");
                            new wi0(context7).b();
                            view4.setSelected(false);
                            break;
                        }
                    case 3:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                            Context context8 = view5.getContext();
                            xk1.z(context8, "context");
                            new gi0(context8).c();
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context9 = view5.getContext();
                            xk1.z(context9, "context");
                            new gi0(context9).b(true);
                            view4.setSelected(false);
                            break;
                        }
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        Context context10 = view5.getContext();
                        xk1.z(context10, "context");
                        li0 li0Var = new li0(context10);
                        if (!xk1.g(li0.z.g(), Boolean.TRUE)) {
                            li0Var.b();
                            view4.setSelected(true);
                            break;
                        } else {
                            li0.a(true);
                            view4.setSelected(false);
                            break;
                        }
                    default:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        Context context11 = view5.getContext();
                        xk1.z(context11, "context");
                        gk0 gk0Var = new gk0(context11);
                        if (!xk1.g(gk0.f.g(), Boolean.TRUE)) {
                            gk0Var.c();
                            view4.setSelected(true);
                            break;
                        } else {
                            gk0.b();
                            view4.setSelected(false);
                            break;
                        }
                }
            }
        });
        final View findViewById722 = view32.findViewById(R.id.fw_float_task);
        findViewById722.setSelected(bk0.g.h());
        findViewById722.setOnClickListener(new View.OnClickListener() { // from class: a.bj0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                int i822 = i4;
                View view5 = findViewById722;
                Runnable runnable = mx1Var322;
                switch (i822) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!xk1.g(qh0.c.j(), Boolean.TRUE)) {
                            Context context2 = view5.getContext();
                            xk1.z(context2, "context");
                            new qh0(context2).b();
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context3 = view5.getContext();
                            xk1.z(context3, "context");
                            new qh0(context3);
                            qh0.a(true);
                            view4.setSelected(false);
                            break;
                        }
                    case 1:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!bk0.g.h()) {
                            Context context4 = view5.getContext();
                            xk1.z(context4, "context");
                            bk0 bk0Var = new bk0(context4);
                            bk0Var.c.getClass();
                            bk0Var.b();
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context5 = view5.getContext();
                            xk1.z(context5, "context");
                            new bk0(context5).a(true);
                            view4.setSelected(false);
                            break;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!wi0.v.h()) {
                            Context context6 = view5.getContext();
                            xk1.z(context6, "context");
                            wi0 wi0Var = new wi0(context6);
                            wi0Var.i.getClass();
                            wi0Var.c("", 0);
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context7 = view5.getContext();
                            xk1.z(context7, "context");
                            new wi0(context7).b();
                            view4.setSelected(false);
                            break;
                        }
                    case 3:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                            Context context8 = view5.getContext();
                            xk1.z(context8, "context");
                            new gi0(context8).c();
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context9 = view5.getContext();
                            xk1.z(context9, "context");
                            new gi0(context9).b(true);
                            view4.setSelected(false);
                            break;
                        }
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        Context context10 = view5.getContext();
                        xk1.z(context10, "context");
                        li0 li0Var = new li0(context10);
                        if (!xk1.g(li0.z.g(), Boolean.TRUE)) {
                            li0Var.b();
                            view4.setSelected(true);
                            break;
                        } else {
                            li0.a(true);
                            view4.setSelected(false);
                            break;
                        }
                    default:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        Context context11 = view5.getContext();
                        xk1.z(context11, "context");
                        gk0 gk0Var = new gk0(context11);
                        if (!xk1.g(gk0.f.g(), Boolean.TRUE)) {
                            gk0Var.c();
                            view4.setSelected(true);
                            break;
                        } else {
                            gk0.b();
                            view4.setSelected(false);
                            break;
                        }
                }
            }
        });
        final View findViewById822 = view32.findViewById(R.id.fw_float_threads);
        findViewById822.setSelected(wi0.v.h());
        final int i822 = 2;
        findViewById822.setOnClickListener(new View.OnClickListener() { // from class: a.bj0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                int i8222 = i822;
                View view5 = findViewById822;
                Runnable runnable = mx1Var322;
                switch (i8222) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!xk1.g(qh0.c.j(), Boolean.TRUE)) {
                            Context context2 = view5.getContext();
                            xk1.z(context2, "context");
                            new qh0(context2).b();
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context3 = view5.getContext();
                            xk1.z(context3, "context");
                            new qh0(context3);
                            qh0.a(true);
                            view4.setSelected(false);
                            break;
                        }
                    case 1:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!bk0.g.h()) {
                            Context context4 = view5.getContext();
                            xk1.z(context4, "context");
                            bk0 bk0Var = new bk0(context4);
                            bk0Var.c.getClass();
                            bk0Var.b();
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context5 = view5.getContext();
                            xk1.z(context5, "context");
                            new bk0(context5).a(true);
                            view4.setSelected(false);
                            break;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!wi0.v.h()) {
                            Context context6 = view5.getContext();
                            xk1.z(context6, "context");
                            wi0 wi0Var = new wi0(context6);
                            wi0Var.i.getClass();
                            wi0Var.c("", 0);
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context7 = view5.getContext();
                            xk1.z(context7, "context");
                            new wi0(context7).b();
                            view4.setSelected(false);
                            break;
                        }
                    case 3:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                            Context context8 = view5.getContext();
                            xk1.z(context8, "context");
                            new gi0(context8).c();
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context9 = view5.getContext();
                            xk1.z(context9, "context");
                            new gi0(context9).b(true);
                            view4.setSelected(false);
                            break;
                        }
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        Context context10 = view5.getContext();
                        xk1.z(context10, "context");
                        li0 li0Var = new li0(context10);
                        if (!xk1.g(li0.z.g(), Boolean.TRUE)) {
                            li0Var.b();
                            view4.setSelected(true);
                            break;
                        } else {
                            li0.a(true);
                            view4.setSelected(false);
                            break;
                        }
                    default:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        Context context11 = view5.getContext();
                        xk1.z(context11, "context");
                        gk0 gk0Var = new gk0(context11);
                        if (!xk1.g(gk0.f.g(), Boolean.TRUE)) {
                            gk0Var.c();
                            view4.setSelected(true);
                            break;
                        } else {
                            gk0.b();
                            view4.setSelected(false);
                            break;
                        }
                }
            }
        });
        final View findViewById922 = view32.findViewById(R.id.fw_float_fps);
        findViewById922.setSelected(xk1.g(gi0.z.g(), bool22));
        findViewById922.setOnClickListener(new View.OnClickListener() { // from class: a.bj0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                int i8222 = i62;
                View view5 = findViewById922;
                Runnable runnable = mx1Var322;
                switch (i8222) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!xk1.g(qh0.c.j(), Boolean.TRUE)) {
                            Context context2 = view5.getContext();
                            xk1.z(context2, "context");
                            new qh0(context2).b();
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context3 = view5.getContext();
                            xk1.z(context3, "context");
                            new qh0(context3);
                            qh0.a(true);
                            view4.setSelected(false);
                            break;
                        }
                    case 1:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!bk0.g.h()) {
                            Context context4 = view5.getContext();
                            xk1.z(context4, "context");
                            bk0 bk0Var = new bk0(context4);
                            bk0Var.c.getClass();
                            bk0Var.b();
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context5 = view5.getContext();
                            xk1.z(context5, "context");
                            new bk0(context5).a(true);
                            view4.setSelected(false);
                            break;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!wi0.v.h()) {
                            Context context6 = view5.getContext();
                            xk1.z(context6, "context");
                            wi0 wi0Var = new wi0(context6);
                            wi0Var.i.getClass();
                            wi0Var.c("", 0);
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context7 = view5.getContext();
                            xk1.z(context7, "context");
                            new wi0(context7).b();
                            view4.setSelected(false);
                            break;
                        }
                    case 3:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                            Context context8 = view5.getContext();
                            xk1.z(context8, "context");
                            new gi0(context8).c();
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context9 = view5.getContext();
                            xk1.z(context9, "context");
                            new gi0(context9).b(true);
                            view4.setSelected(false);
                            break;
                        }
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        Context context10 = view5.getContext();
                        xk1.z(context10, "context");
                        li0 li0Var = new li0(context10);
                        if (!xk1.g(li0.z.g(), Boolean.TRUE)) {
                            li0Var.b();
                            view4.setSelected(true);
                            break;
                        } else {
                            li0.a(true);
                            view4.setSelected(false);
                            break;
                        }
                    default:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        Context context11 = view5.getContext();
                        xk1.z(context11, "context");
                        gk0 gk0Var = new gk0(context11);
                        if (!xk1.g(gk0.f.g(), Boolean.TRUE)) {
                            gk0Var.c();
                            view4.setSelected(true);
                            break;
                        } else {
                            gk0.b();
                            view4.setSelected(false);
                            break;
                        }
                }
            }
        });
        final View findViewById1022 = view32.findViewById(R.id.fw_float_monitor_mini);
        findViewById1022.setSelected(xk1.g(li0.z.g(), bool22));
        final int i922 = 4;
        findViewById1022.setOnClickListener(new View.OnClickListener() { // from class: a.bj0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                int i8222 = i922;
                View view5 = findViewById1022;
                Runnable runnable = mx1Var322;
                switch (i8222) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!xk1.g(qh0.c.j(), Boolean.TRUE)) {
                            Context context2 = view5.getContext();
                            xk1.z(context2, "context");
                            new qh0(context2).b();
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context3 = view5.getContext();
                            xk1.z(context3, "context");
                            new qh0(context3);
                            qh0.a(true);
                            view4.setSelected(false);
                            break;
                        }
                    case 1:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!bk0.g.h()) {
                            Context context4 = view5.getContext();
                            xk1.z(context4, "context");
                            bk0 bk0Var = new bk0(context4);
                            bk0Var.c.getClass();
                            bk0Var.b();
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context5 = view5.getContext();
                            xk1.z(context5, "context");
                            new bk0(context5).a(true);
                            view4.setSelected(false);
                            break;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!wi0.v.h()) {
                            Context context6 = view5.getContext();
                            xk1.z(context6, "context");
                            wi0 wi0Var = new wi0(context6);
                            wi0Var.i.getClass();
                            wi0Var.c("", 0);
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context7 = view5.getContext();
                            xk1.z(context7, "context");
                            new wi0(context7).b();
                            view4.setSelected(false);
                            break;
                        }
                    case 3:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                            Context context8 = view5.getContext();
                            xk1.z(context8, "context");
                            new gi0(context8).c();
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context9 = view5.getContext();
                            xk1.z(context9, "context");
                            new gi0(context9).b(true);
                            view4.setSelected(false);
                            break;
                        }
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        Context context10 = view5.getContext();
                        xk1.z(context10, "context");
                        li0 li0Var = new li0(context10);
                        if (!xk1.g(li0.z.g(), Boolean.TRUE)) {
                            li0Var.b();
                            view4.setSelected(true);
                            break;
                        } else {
                            li0.a(true);
                            view4.setSelected(false);
                            break;
                        }
                    default:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        Context context11 = view5.getContext();
                        xk1.z(context11, "context");
                        gk0 gk0Var = new gk0(context11);
                        if (!xk1.g(gk0.f.g(), Boolean.TRUE)) {
                            gk0Var.c();
                            view4.setSelected(true);
                            break;
                        } else {
                            gk0.b();
                            view4.setSelected(false);
                            break;
                        }
                }
            }
        });
        final View findViewById1122 = view32.findViewById(R.id.fw_float_monitor_temp);
        findViewById1122.setSelected(xk1.g(gk0.f.g(), bool22));
        final int i1022 = 5;
        findViewById1122.setOnClickListener(new View.OnClickListener() { // from class: a.bj0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                int i8222 = i1022;
                View view5 = findViewById1122;
                Runnable runnable = mx1Var322;
                switch (i8222) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!xk1.g(qh0.c.j(), Boolean.TRUE)) {
                            Context context2 = view5.getContext();
                            xk1.z(context2, "context");
                            new qh0(context2).b();
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context3 = view5.getContext();
                            xk1.z(context3, "context");
                            new qh0(context3);
                            qh0.a(true);
                            view4.setSelected(false);
                            break;
                        }
                    case 1:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!bk0.g.h()) {
                            Context context4 = view5.getContext();
                            xk1.z(context4, "context");
                            bk0 bk0Var = new bk0(context4);
                            bk0Var.c.getClass();
                            bk0Var.b();
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context5 = view5.getContext();
                            xk1.z(context5, "context");
                            new bk0(context5).a(true);
                            view4.setSelected(false);
                            break;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!wi0.v.h()) {
                            Context context6 = view5.getContext();
                            xk1.z(context6, "context");
                            wi0 wi0Var = new wi0(context6);
                            wi0Var.i.getClass();
                            wi0Var.c("", 0);
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context7 = view5.getContext();
                            xk1.z(context7, "context");
                            new wi0(context7).b();
                            view4.setSelected(false);
                            break;
                        }
                    case 3:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                            Context context8 = view5.getContext();
                            xk1.z(context8, "context");
                            new gi0(context8).c();
                            view4.setSelected(true);
                            break;
                        } else {
                            Context context9 = view5.getContext();
                            xk1.z(context9, "context");
                            new gi0(context9).b(true);
                            view4.setSelected(false);
                            break;
                        }
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        Context context10 = view5.getContext();
                        xk1.z(context10, "context");
                        li0 li0Var = new li0(context10);
                        if (!xk1.g(li0.z.g(), Boolean.TRUE)) {
                            li0Var.b();
                            view4.setSelected(true);
                            break;
                        } else {
                            li0.a(true);
                            view4.setSelected(false);
                            break;
                        }
                    default:
                        xk1.A(runnable, "$hapticFeedback");
                        runnable.run();
                        Context context11 = view5.getContext();
                        xk1.z(context11, "context");
                        gk0 gk0Var = new gk0(context11);
                        if (!xk1.g(gk0.f.g(), Boolean.TRUE)) {
                            gk0Var.c();
                            view4.setSelected(true);
                            break;
                        } else {
                            gk0.b();
                            view4.setSelected(false);
                            break;
                        }
                }
            }
        });
        r252.run();
        return inflate;
    }
}
