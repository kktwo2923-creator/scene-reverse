package a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import android.widget.Toast;
import androidx.activity.ComponentActivity;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.omarea.Scene;
import com.omarea.common.ui.SeekBar;
import com.omarea.data.customer.BatteryReceiver;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.TabBarView;
import com.omarea.ui.TreemapView;
import com.omarea.ui.bench.CyclesPowerView;
import com.omarea.ui.charge.ChargeCurveView;
import com.omarea.ui.files.BreadcrumbView;
import com.omarea.ui.power.PowerStatView;
import com.omarea.vtools.AccessibilitySceneMode;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityActionPage;
import com.omarea.vtools.activities.ActivityAppRetrieve;
import com.omarea.vtools.activities.ActivityAppXposedDetails;
import com.omarea.vtools.activities.ActivityFileSelector;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class lx implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lx(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wr0 wr0Var;
        int i = this.c;
        int i2 = 1;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((ComponentActivity) obj).invalidateMenu();
                return;
            case 1:
                ux.a((ux) obj);
                return;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ((androidx.activity.a) obj).b();
                return;
            case 3:
                ba1 ba1Var = (ba1) obj;
                ba1 ba1Var2 = ba1.k;
                xk1.A(ba1Var, "this$0");
                int i3 = ba1Var.d;
                androidx.lifecycle.a aVar = ba1Var.h;
                if (i3 == 0) {
                    ba1Var.e = true;
                    aVar.e(dy0.ON_PAUSE);
                }
                if (ba1Var.c == 0 && ba1Var.e) {
                    aVar.e(dy0.ON_STOP);
                    ba1Var.f = true;
                    return;
                }
                return;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
            default:
                String str = (String) obj;
                xk1.A(str, "$str");
                fq fqVar = Scene.e;
                nv1.Y(str, 0);
                return;
            case 5:
                ht htVar = (ht) obj;
                htVar.c = false;
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) htVar.e;
                wt1 wt1Var = sideSheetBehavior.i;
                if (wt1Var != null && wt1Var.g()) {
                    htVar.a(htVar.b);
                    return;
                } else {
                    if (sideSheetBehavior.h == 2) {
                        sideSheetBehavior.s(htVar.b);
                        return;
                    }
                    return;
                }
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                ((pw) obj).t(true);
                return;
            case 7:
                cc0 cc0Var = (cc0) obj;
                boolean isPopupShowing = cc0Var.h.isPopupShowing();
                cc0Var.t(isPopupShowing);
                cc0Var.m = isPopupShowing;
                return;
            case 8:
                ArrayList arrayList = (ArrayList) obj;
                f30 f30Var = f30.f142a;
                xk1.A(arrayList, "$callbacks");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    try {
                        ((gu) ((fu) it.next())).j("error");
                    } catch (Exception unused) {
                    }
                }
                return;
            case 9:
                EditText editText = (EditText) obj;
                xk1.A(editText, "$editText");
                if (editText.isAttachedToWindow()) {
                    editText.requestFocus();
                    Object systemService = editText.getContext().getSystemService("input_method");
                    InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                    if (inputMethodManager != null) {
                        inputMethodManager.showSoftInput(editText, 1);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                v80 v80Var = (v80) obj;
                xk1.A(v80Var, "this$0");
                v80Var.f638a.a();
                return;
            case 11:
                a90 a90Var = (a90) obj;
                int i4 = a90.y0;
                xk1.A(a90Var, "this$0");
                View view = a90Var.H;
                xk1.x(view);
                View findViewById = view.findViewById(R.id.btn_cancel);
                View view2 = a90Var.H;
                xk1.x(view2);
                View findViewById2 = view2.findViewById(R.id.btn_confirm);
                if (a90Var.v0) {
                    if (findViewById != null) {
                        findViewById.setVisibility(0);
                    }
                    if (findViewById2 == null) {
                        return;
                    }
                    findViewById2.setVisibility(0);
                    return;
                }
                if (findViewById != null) {
                    findViewById.setVisibility(8);
                }
                if (findViewById2 == null) {
                    return;
                }
                findViewById2.setVisibility(8);
                return;
            case 12:
                d90 d90Var = (d90) obj;
                xk1.A(d90Var, "this$0");
                if (d90Var.m) {
                    View view3 = d90Var.g;
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                    View view4 = d90Var.h;
                    if (view4 == null) {
                        return;
                    }
                    view4.setVisibility(0);
                    return;
                }
                View view5 = d90Var.g;
                if (view5 != null) {
                    view5.setVisibility(8);
                }
                View view6 = d90Var.h;
                if (view6 == null) {
                    return;
                }
                view6.setVisibility(8);
                return;
            case 13:
                SeekBar seekBar = (SeekBar) obj;
                int i5 = SeekBar.i;
                xk1.A(seekBar, "this$0");
                seekBar.a();
                return;
            case 14:
                BatteryReceiver.onReceive$lambda$0((BatteryReceiver) obj);
                return;
            case 15:
                hm1 hm1Var = (hm1) obj;
                xk1.A(hm1Var, "this$0");
                Activity activity = (Activity) hm1Var.c;
                Toast.makeText(activity, activity.getString(R.string.kr_page_sh_file_permission), 1).show();
                return;
            case 16:
                c2 c2Var = (c2) obj;
                int i6 = c2.d0;
                xk1.A(c2Var, "this$0");
                ta1 ta1Var = c2Var.X;
                if (ta1Var == null) {
                    xk1.C1("progressBarDialog");
                    throw null;
                }
                String string = c2Var.M().getString(R.string.kr_params_render);
                xk1.z(string, "requireContext().getStri….string.kr_params_render)");
                ta1Var.b(string);
                return;
            case 17:
                rv rvVar = (rv) obj;
                Runnable runnable = rvVar.c;
                String m0 = q30.m0(false);
                Context context = rvVar.f524a;
                String[] stringArray = context.getResources().getStringArray(R.array.su_alias_name);
                xk1.z(stringArray, "context.resources.getStr…ay(R.array.su_alias_name)");
                String[] stringArray2 = context.getResources().getStringArray(R.array.config_su_alias);
                xk1.z(stringArray2, "context.resources.getStr…(R.array.config_su_alias)");
                ArrayList arrayList2 = new ArrayList(stringArray2.length);
                int length = stringArray2.length;
                int i7 = 0;
                int i8 = 0;
                while (i7 < length) {
                    String str2 = stringArray2[i7];
                    mj1 mj1Var = new mj1();
                    mj1Var.f378a = stringArray[i8];
                    mj1Var.c = str2;
                    arrayList2.add(mj1Var);
                    i7++;
                    i8++;
                }
                ArrayList arrayList3 = new ArrayList(arrayList2);
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (xk1.g(((mj1) next).c, m0)) {
                        arrayList4.add(next);
                    }
                }
                d90 d90Var2 = new d90(context, arrayList3, new ArrayList(arrayList4), false);
                String string2 = context.getString(R.string.switch_root_cmd);
                xk1.z(string2, "context.getString(R.string.switch_root_cmd)");
                d90Var2.j = string2;
                d90Var2.e();
                d90Var2.l = new kx(runnable, i2, rvVar);
                d90Var2.c();
                return;
            case 18:
                TabBarView tabBarView = (TabBarView) obj;
                int i9 = TabBarView.o;
                xk1.A(tabBarView, "this$0");
                FrameLayout frameLayout = tabBarView.m;
                if (frameLayout == null) {
                    xk1.C1("scrollView");
                    throw null;
                }
                if (frameLayout instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) frameLayout).fullScroll(66);
                    return;
                } else {
                    if (frameLayout instanceof ScrollView) {
                        ((ScrollView) frameLayout).fullScroll(130);
                        return;
                    }
                    return;
                }
            case 19:
                TreemapView treemapView = (TreemapView) obj;
                int i10 = TreemapView.N;
                xk1.A(treemapView, "this$0");
                treemapView.K = true;
                br1 br1Var = treemapView.J;
                if (br1Var == null || (wr0Var = treemapView.z) == null) {
                    return;
                }
                wr0Var.i(br1Var);
                return;
            case 20:
                CyclesPowerView.setSamples$lambda$0((CyclesPowerView) obj);
                return;
            case 21:
                ChargeCurveView chargeCurveView = (ChargeCurveView) obj;
                int i11 = ChargeCurveView.E;
                xk1.A(chargeCurveView, "this$0");
                chargeCurveView.r = false;
                float f = chargeCurveView.q;
                if (f >= 0.0f) {
                    chargeCurveView.i = f;
                    ViewParent parent = chargeCurveView.getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                    chargeCurveView.invalidate();
                    return;
                }
                return;
            case 22:
                BreadcrumbView.setPath$lambda$2((BreadcrumbView) obj);
                return;
            case 23:
                PowerStatView powerStatView = (PowerStatView) obj;
                int i12 = PowerStatView.w;
                xk1.A(powerStatView, "this$0");
                powerStatView.invalidate();
                return;
            case 24:
                AccessibilitySceneMode accessibilitySceneMode = (AccessibilitySceneMode) obj;
                int i13 = AccessibilitySceneMode.D;
                xk1.A(accessibilitySceneMode, "this$0");
                if (accessibilitySceneMode.A) {
                    return;
                }
                fq fqVar2 = Scene.e;
                String string3 = accessibilitySceneMode.getString(R.string.accessibility_disconnected);
                xk1.z(string3, "getString(R.string.accessibility_disconnected)");
                nv1.Y(string3, 0);
                return;
            case 25:
                ActivityActionPage activityActionPage = (ActivityActionPage) obj;
                ex0[] ex0VarArr = ActivityActionPage.o;
                xk1.A(activityActionPage, "this$0");
                activityActionPage.e.a();
                return;
            case 26:
                ActivityAppRetrieve activityAppRetrieve = (ActivityAppRetrieve) obj;
                ex0[] ex0VarArr2 = ActivityAppRetrieve.k;
                xk1.A(activityAppRetrieve, "this$0");
                mz.j("/data/system/users/0/package-restrictions.xml.fallback");
                mz.j("/data/system/users/0/package-restrictions.xml.reservecopy");
                mz.j("/data/system/users/0/package-restrictions.xml");
                String str3 = "sync;" + activityAppRetrieve.getString(R.string.cmd_power_reboot);
                xk1.A(str3, "shell");
                f30 f30Var2 = f30.f142a;
                f30.m(str3);
                return;
            case 27:
                ActivityAppXposedDetails activityAppXposedDetails = (ActivityAppXposedDetails) obj;
                ex0[] ex0VarArr3 = ActivityAppXposedDetails.s;
                xk1.A(activityAppXposedDetails, "this$0");
                try {
                    activityAppXposedDetails.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://vtools.omarea.com/")));
                    return;
                } catch (Exception unused2) {
                    Toast.makeText(activityAppXposedDetails.getContext(), "启动在线页面失败！", 0).show();
                    return;
                }
            case 28:
                ActivityFileSelector activityFileSelector = (ActivityFileSelector) obj;
                fc0 fc0Var = ActivityFileSelector.m;
                xk1.A(activityFileSelector, "this$0");
                wj wjVar = activityFileSelector.g;
                xk1.x(wjVar);
                File file = wjVar.i;
                if (file != null) {
                    activityFileSelector.setResult(-1, new Intent().putExtra("file", file.getAbsolutePath()));
                    activityFileSelector.finish();
                    return;
                }
                return;
        }
    }
}
