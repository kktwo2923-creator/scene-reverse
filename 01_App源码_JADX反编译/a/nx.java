package a;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.omarea.Scene;
import com.omarea.krscript.model.PageNode;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.UMExpandLayout;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityImg;
import com.omarea.vtools.activities.ActivityStartSplash;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class nx implements Runnable {
    public final /* synthetic */ int c;
    public final Object d;

    public /* synthetic */ nx(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    public nx(ActivityStartSplash activityStartSplash) {
        this.c = 16;
        xk1.A(activityStartSplash, "context");
        this.d = activityStartSplash;
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        View d;
        int width;
        int i;
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e) {
                    if (!TextUtils.equals(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e;
                    }
                    return;
                }
            case 1:
                eq1 eq1Var = (eq1) this.d;
                Window.Callback callback = eq1Var.b;
                Menu r = eq1Var.r();
                o21 o21Var = r instanceof o21 ? (o21) r : null;
                if (o21Var != null) {
                    o21Var.x();
                }
                try {
                    r.clear();
                    if (callback.onCreatePanelMenu(0, r)) {
                        if (!callback.onPreparePanel(0, null, r)) {
                        }
                        if (o21Var == null) {
                            o21Var.w();
                            return;
                        }
                        return;
                    }
                    r.clear();
                    if (o21Var == null) {
                    }
                } catch (Throwable th) {
                    if (o21Var != null) {
                        o21Var.w();
                    }
                    throw th;
                }
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                lb0 lb0Var = (lb0) this.d;
                lb0Var.a(true);
                lb0Var.invalidateSelf();
                return;
            case 3:
                yb0 yb0Var = (yb0) this.d;
                yb0Var.n = null;
                yb0Var.drawableStateChanged();
                return;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ((Toolbar) this.d).w();
                return;
            case 5:
                wz0 wz0Var = (wz0) this.d;
                if (wz0Var.q) {
                    if (wz0Var.o) {
                        wz0Var.o = false;
                        zq zqVar = wz0Var.c;
                        zqVar.getClass();
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        zqVar.e = currentAnimationTimeMillis;
                        zqVar.g = -1L;
                        zqVar.f = currentAnimationTimeMillis;
                        zqVar.h = 0.5f;
                    }
                    zq zqVar2 = wz0Var.c;
                    if ((zqVar2.g > 0 && AnimationUtils.currentAnimationTimeMillis() > zqVar2.g + zqVar2.i) || !wz0Var.f()) {
                        wz0Var.q = false;
                        return;
                    }
                    if (wz0Var.p) {
                        wz0Var.p = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        wz0Var.e.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (zqVar2.f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float a2 = zqVar2.a(currentAnimationTimeMillis2);
                    long j = currentAnimationTimeMillis2 - zqVar2.f;
                    zqVar2.f = currentAnimationTimeMillis2;
                    yz0.b(wz0Var.s, (int) (j * ((a2 * 4.0f) + ((-4.0f) * a2 * a2)) * zqVar2.d));
                    View view = wz0Var.e;
                    WeakHashMap weakHashMap = qt1.f501a;
                    ys1.m(view, this);
                    return;
                }
                return;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                ((wt1) this.d).p(0);
                return;
            case 7:
                sb0 sb0Var = (sb0) this.d;
                int i2 = sb0Var.b.o;
                boolean z = sb0Var.f543a == 3;
                DrawerLayout drawerLayout = sb0Var.d;
                if (z) {
                    d = drawerLayout.d(3);
                    width = (d != null ? -d.getWidth() : 0) + i2;
                } else {
                    d = drawerLayout.d(5);
                    width = drawerLayout.getWidth() - i2;
                }
                if (d != null) {
                    if (((!z || d.getLeft() >= width) && (z || d.getLeft() <= width)) || drawerLayout.g(d) != 0) {
                        return;
                    }
                    qb0 qb0Var = (qb0) d.getLayoutParams();
                    sb0Var.b.s(d, width, d.getTop());
                    qb0Var.c = true;
                    drawerLayout.invalidate();
                    int i3 = sb0Var.f543a == 3 ? 5 : 3;
                    DrawerLayout drawerLayout2 = sb0Var.d;
                    View d2 = drawerLayout2.d(i3);
                    if (d2 != null) {
                        drawerLayout2.b(d2);
                    }
                    if (drawerLayout.t) {
                        return;
                    }
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    MotionEvent obtain2 = MotionEvent.obtain(uptimeMillis2, uptimeMillis2, 3, 0.0f, 0.0f, 0);
                    int childCount = drawerLayout.getChildCount();
                    while (r4 < childCount) {
                        drawerLayout.getChildAt(r4).dispatchTouchEvent(obtain2);
                        r4++;
                    }
                    obtain2.recycle();
                    drawerLayout.t = true;
                    return;
                }
                return;
            case 8:
            default:
                zq0 zq0Var = (zq0) this.d;
                ex0[] ex0VarArr = zq0.v0;
                zq0Var.getClass();
                fq fqVar = Scene.e;
                String string = nv1.E().getString("user_name", "");
                if (string == null || string.length() == 0) {
                    return;
                }
                ta1.c(zq0Var.V());
                q30.K0(q30.b(za0.b), null, new yq0(zq0Var, string, null), 3);
                return;
            case 9:
                ViewPager viewPager = (ViewPager) this.d;
                viewPager.setScrollState(0);
                viewPager.p();
                return;
            case 10:
                ht htVar = (ht) this.d;
                htVar.c = false;
                wt1 wt1Var = ((BottomSheetBehavior) htVar.e).M;
                if (wt1Var != null && wt1Var.g()) {
                    htVar.a(htVar.b);
                    return;
                }
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) htVar.e;
                if (bottomSheetBehavior.L == 2) {
                    bottomSheetBehavior.B(htVar.b);
                    return;
                }
                return;
            case 11:
                View view2 = (View) this.d;
                ((InputMethodManager) view2.getContext().getSystemService("input_method")).showSoftInput(view2, 1);
                return;
            case 12:
                return;
            case 13:
                yc1 yc1Var = (yc1) this.d;
                if (yc1Var.h) {
                    int height = yc1Var.f740a.getHeight();
                    if (height > 0) {
                        float f = yc1Var.l - yc1Var.k[1];
                        float f2 = yc1Var.f;
                        if (f < f2) {
                            float f3 = (f2 - f) / f2;
                            int i4 = (int) ((f3 <= 1.0f ? f3 : 1.0f) * yc1Var.g);
                            i = -(i4 >= 1 ? i4 : 1);
                        } else {
                            float f4 = height - f2;
                            if (f > f4) {
                                float f5 = (f - f4) / f2;
                                int i5 = (int) ((f5 <= 1.0f ? f5 : 1.0f) * yc1Var.g);
                                i = i5 >= 1 ? i5 : 1;
                            } else {
                                i = 0;
                            }
                        }
                        if (i != 0) {
                            yc1Var.f740a.scrollBy(0, i);
                            yc1Var.a(yc1Var.b());
                        }
                    }
                    yc1Var.f740a.postOnAnimation(this);
                    return;
                }
                return;
            case 14:
                UMExpandLayout uMExpandLayout = (UMExpandLayout) this.d;
                if (uMExpandLayout.d <= 0) {
                    uMExpandLayout.d = uMExpandLayout.c.getMeasuredHeight();
                    return;
                }
                return;
            case 15:
                PageNode pageNode = new PageNode("");
                pageNode.setTitle(" ");
                pageNode.setPageConfigPath("file:///android_asset/kr-script/img/img.xml");
                new sn((ActivityImg) this.d).C(pageNode, "install");
                return;
            case 16:
                fq fqVar2 = Scene.e;
                nv1.M(new Runnable(this) { // from class: a.bg
                    public final /* synthetic */ nx d;

                    {
                        this.d = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i6 = r2;
                        nx nxVar = this.d;
                        switch (i6) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(nxVar, "this$0");
                                ActivityStartSplash activityStartSplash = (ActivityStartSplash) nxVar.d;
                                fc0 fc0Var = ActivityStartSplash.q;
                                activityStartSplash.r().setText(activityStartSplash.getString(R.string.scene_permissions_checking));
                                activityStartSplash.u();
                                break;
                            default:
                                xk1.A(nxVar, "this$0");
                                f30 f30Var = f30.f142a;
                                if (xk1.g(f30.u(), "root")) {
                                    q30.K0(q30.b(za0.b), null, new cg(nxVar, null), 3);
                                    break;
                                }
                                break;
                        }
                    }
                });
                ActivityStartSplash activityStartSplash = (ActivityStartSplash) this.d;
                Runnable runnable = new Runnable(this) { // from class: a.bg
                    public final /* synthetic */ nx d;

                    {
                        this.d = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i6 = r2;
                        nx nxVar = this.d;
                        switch (i6) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(nxVar, "this$0");
                                ActivityStartSplash activityStartSplash2 = (ActivityStartSplash) nxVar.d;
                                fc0 fc0Var = ActivityStartSplash.q;
                                activityStartSplash2.r().setText(activityStartSplash2.getString(R.string.scene_permissions_checking));
                                activityStartSplash2.u();
                                break;
                            default:
                                xk1.A(nxVar, "this$0");
                                f30 f30Var = f30.f142a;
                                if (xk1.g(f30.u(), "root")) {
                                    q30.K0(q30.b(za0.b), null, new cg(nxVar, null), 3);
                                    break;
                                }
                                break;
                        }
                    }
                };
                fc0 fc0Var = ActivityStartSplash.q;
                activityStartSplash.getClass();
                j40 j40Var = za0.f763a;
                c00 c00Var = a11.f10a;
                dg dgVar = new dg(activityStartSplash, activityStartSplash, runnable, null);
                if ((2 & 1) != 0) {
                    c00Var = sd0.c;
                }
                r4 = (2 & 2) != 0 ? 1 : 0;
                c00 O = q30.O(sd0.c, c00Var, true);
                j40 j40Var2 = za0.f763a;
                if (O != j40Var2 && O.g(mz.c) == null) {
                    O = O.c(j40Var2);
                }
                f zx0Var = r4 == 2 ? new zx0(O, dgVar) : new sl1(O, true);
                zx0Var.S(r4, zx0Var, dgVar);
                return;
        }
    }
}
