package a;

import android.accessibilityservice.AccessibilityService;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Toast;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.TabBarView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFpsSession;
import com.omarea.vtools.activities.ActivitySwap;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final /* synthetic */ class le1 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ le1(int i, int i2, Object obj) {
        this.c = i2;
        this.e = obj;
        this.d = i;
    }

    public /* synthetic */ le1(int i, tb1 tb1Var) {
        this.c = 4;
        this.d = i;
        this.e = tb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sn snVar;
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((xk1) this.e).O0(this.d);
                return;
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.e;
                View view = (View) sideSheetBehavior.o.get();
                if (view != null) {
                    sideSheetBehavior.u(view, this.d, false);
                    return;
                }
                return;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                String str = (String) this.e;
                xk1.A(str, "$message");
                fq fqVar = Scene.e;
                Toast.makeText(nv1.u(), str, this.d).show();
                return;
            case 3:
                TabBarView tabBarView = (TabBarView) this.e;
                int i = TabBarView.o;
                xk1.A(tabBarView, "this$0");
                View childAt = tabBarView.n.getChildAt(this.d);
                if (childAt == null) {
                    return;
                }
                FrameLayout frameLayout = tabBarView.m;
                if (frameLayout == null) {
                    xk1.C1("scrollView");
                    throw null;
                }
                if (frameLayout instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) frameLayout).smoothScrollTo(childAt.getLeft() - tabBarView.b(48), 0);
                    return;
                } else {
                    if (frameLayout instanceof ScrollView) {
                        ((ScrollView) frameLayout).smoothScrollTo(0, childAt.getTop() - tabBarView.b(48));
                        return;
                    }
                    return;
                }
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                int i2 = this.d;
                tb1 tb1Var = (tb1) this.e;
                ExecutorService executorService = tb1.q;
                xk1.A(tb1Var, "this$0");
                if (i2 == tb1Var.l && tb1Var.f580a.isAttachedToWindow()) {
                    synchronized (tb1Var.i) {
                        snVar = tb1Var.j;
                    }
                    if (snVar == null) {
                        return;
                    }
                    BitmapDrawable bitmapDrawable = tb1Var.h;
                    if (bitmapDrawable != null && bitmapDrawable.getBitmap() == ((Bitmap) snVar.e)) {
                        tb1Var.f580a.invalidate();
                        return;
                    }
                    BitmapDrawable bitmapDrawable2 = new BitmapDrawable(tb1Var.f580a.getResources(), (Bitmap) snVar.e);
                    tb1Var.f580a.setBackground(bitmapDrawable2);
                    tb1Var.h = bitmapDrawable2;
                    return;
                }
                return;
            case 5:
                ActivityFpsSession activityFpsSession = (ActivityFpsSession) this.e;
                ex0[] ex0VarArr = ActivityFpsSession.R0;
                xk1.A(activityFpsSession, "this$0");
                LinearLayout A = activityFpsSession.A();
                int paddingLeft = activityFpsSession.A().getPaddingLeft();
                int paddingRight = activityFpsSession.A().getPaddingRight();
                int i3 = this.d;
                A.setPadding(paddingLeft, i3, paddingRight, i3);
                return;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                final ActivitySwap activitySwap = (ActivitySwap) this.e;
                ex0[] ex0VarArr2 = ActivitySwap.X;
                xk1.A(activitySwap, "this$0");
                long currentTimeMillis = System.currentTimeMillis();
                fq fqVar2 = Scene.e;
                nv1.M(new yg(activitySwap, 2));
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder("swapoff ");
                String str2 = activitySwap.Q.b;
                sb2.append(str2);
                sb2.append(" >/dev/null 2>&1\n");
                sb.append(sb2.toString());
                sb.append("rm -f " + str2 + " >/dev/null 2>&1\n");
                lx0 lx0Var = lx0.f363a;
                boolean h = lx0.h();
                final int i4 = this.d;
                if (h) {
                    sb.append("fallocate -l " + i4 + "M " + str2 + " || dd if=/dev/zero of=" + str2 + " bs=1048576 count=" + i4 + "\n");
                } else {
                    sb.append("dd if=/dev/zero of=" + str2 + " bs=1048576 count=" + i4 + "\n");
                }
                String sb3 = sb.toString();
                xk1.z(sb3, "sb.toString()");
                f30 f30Var = f30.f142a;
                f30.m(sb3);
                SharedPreferences sharedPreferences = activitySwap.O;
                if (sharedPreferences == null) {
                    xk1.C1("swapConfig");
                    throw null;
                }
                sharedPreferences.edit().putInt("swap_size", i4).apply();
                activitySwap.V.b();
                final long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                nv1.M(new Runnable() { // from class: a.ah
                    @Override // java.lang.Runnable
                    public final void run() {
                        ex0[] ex0VarArr3 = ActivitySwap.X;
                        ActivitySwap activitySwap2 = ActivitySwap.this;
                        xk1.A(activitySwap2, "this$0");
                        ta1 ta1Var = activitySwap2.N;
                        if (ta1Var == null) {
                            xk1.C1("processBarDialog");
                            throw null;
                        }
                        ta1Var.a();
                        long j = currentTimeMillis2;
                        int i5 = (int) ((i4 * 1000.0d) / j);
                        Context context = activitySwap2.getContext();
                        String string = activitySwap2.getString(R.string.swap_swapfile_speed);
                        xk1.z(string, "getString(R.string.swap_swapfile_speed)");
                        Toast.makeText(context, dl1.m(new Object[]{Long.valueOf(j / 1000), Integer.valueOf(i5)}, 2, string, "format(this, *args)"), 1).show();
                        activitySwap2.u();
                    }
                });
                return;
            default:
                ql qlVar = (ql) this.e;
                xk1.A(qlVar, "this$0");
                View view2 = (View) qlVar.d;
                int i5 = this.d;
                if (view2 != null) {
                    WindowManager windowManager = (WindowManager) qlVar.f;
                    if (windowManager == null) {
                        xk1.C1("wm");
                        throw null;
                    }
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    xk1.y(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
                    WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
                    layoutParams2.screenOrientation = i5;
                    windowManager.updateViewLayout(view2, layoutParams2);
                    return;
                }
                fq fqVar3 = Scene.e;
                Context context = Scene.f;
                if (context == null && i5 == -1) {
                    qlVar.L();
                    return;
                }
                if (context == null) {
                    context = nv1.u();
                }
                Object systemService = context.getSystemService("window");
                xk1.y(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                WindowManager windowManager2 = (WindowManager) systemService;
                try {
                    View view3 = new View(context);
                    qlVar.d = view3;
                    WindowManager.LayoutParams layoutParams3 = (WindowManager.LayoutParams) qlVar.e;
                    layoutParams3.type = context instanceof AccessibilityService ? 2032 : 2038;
                    windowManager2.addView(view3, layoutParams3);
                    return;
                } catch (Throwable th) {
                    xk1.R(th);
                    return;
                }
        }
    }
}
