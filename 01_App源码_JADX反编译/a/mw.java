package a;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.PopupWindow;
import com.omarea.Scene;
import com.omarea.common.ui.CapsuleToggle;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.SearchInput;
import com.omarea.ui.SearchInputEditText;
import com.omarea.ui.TabBarView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAppActivity;
import com.omarea.vtools.activities.ActivityAppConfig2;
import com.omarea.vtools.activities.ActivityApplications;
import com.omarea.vtools.activities.ActivityCommandList;
import com.omarea.vtools.activities.ActivityCustomCommand;
import com.omarea.vtools.activities.ActivityMiuiThermal;
import com.omarea.vtools.activities.ActivityModuleUpload;
import com.omarea.vtools.activities.ActivityModules;
import com.omarea.vtools.activities.ActivityMonitorDesigner;
import com.omarea.vtools.activities.ActivityOplusORMS;
import com.omarea.vtools.activities.ActivityScreenTest;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class mw implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mw(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0290  */
    /* JADX WARN: Type inference failed for: r0v31, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r13v0, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v20, types: [android.view.View] */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int i;
        int width;
        int i2 = this.c;
        int i3 = 3;
        int i4 = 1;
        int i5 = 0;
        Object obj = this.d;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                pw pwVar = (pw) obj;
                EditText editText = pwVar.i;
                if (editText == null) {
                    return;
                }
                Editable text = editText.getText();
                if (text != null) {
                    text.clear();
                }
                pwVar.q();
                return;
            case 1:
                ((cc0) obj).u();
                return;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                q71 q71Var = (q71) obj;
                EditText editText2 = q71Var.f;
                if (editText2 == null) {
                    return;
                }
                int selectionEnd = editText2.getSelectionEnd();
                EditText editText3 = q71Var.f;
                if (editText3 == null || !(editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                    q71Var.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    q71Var.f.setTransformationMethod(null);
                }
                if (selectionEnd >= 0) {
                    q71Var.f.setSelection(selectionEnd);
                }
                q71Var.q();
                return;
            case 3:
                CapsuleToggle.a((CapsuleToggle) obj);
                return;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                p50 p50Var = (p50) obj;
                int i6 = p50.t0;
                xk1.A(p50Var, "this$0");
                p50Var.T(false, false);
                return;
            case 5:
                ai aiVar = (ai) obj;
                int i7 = p50.t0;
                if (aiVar != null) {
                    xk1.y(view, "null cannot be cast to non-null type android.widget.CompoundButton");
                    boolean isChecked = ((CompoundButton) view).isChecked();
                    Iterator it = aiVar.d.iterator();
                    while (it.hasNext()) {
                        ((wh) it.next()).setSelected(isChecked);
                    }
                    aiVar.notifyDataSetChanged();
                    return;
                }
                return;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                a90 a90Var = (a90) obj;
                int i8 = a90.y0;
                xk1.A(a90Var, "this$0");
                a90Var.T(false, false);
                return;
            case 7:
                dk dkVar = (dk) obj;
                int i9 = a90.y0;
                if (dkVar != null) {
                    xk1.y(view, "null cannot be cast to non-null type android.widget.CompoundButton");
                    boolean isChecked2 = ((CompoundButton) view).isChecked();
                    Iterator it2 = dkVar.d.iterator();
                    while (it2.hasNext()) {
                        ((mj1) it2.next()).d = isChecked2;
                    }
                    dkVar.notifyDataSetChanged();
                    return;
                }
                return;
            case 8:
                d90 d90Var = (d90) obj;
                xk1.A(d90Var, "this$0");
                u80 u80Var = d90Var.i;
                if (u80Var != null) {
                    u80Var.a();
                    return;
                }
                return;
            case 9:
                f90 f90Var = (f90) obj;
                int i10 = f90.u0;
                xk1.A(f90Var, "this$0");
                f90Var.T(false, false);
                return;
            case 10:
                pb1 pb1Var = (pb1) obj;
                xk1.A(pb1Var, "this$0");
                xk1.y(view, "null cannot be cast to non-null type T of com.omarea.common.ui.RadioGroupSimulator.setup$lambda$2$lambda$0");
                Checkable checkable = (Checkable) view;
                if (checkable.isChecked()) {
                    pb1Var.a(view);
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it3 = pb1Var.f457a.iterator();
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        KeyEvent.Callback callback = (View) next;
                        if (((Checkable) callback).isChecked() && !xk1.g(callback, view)) {
                            arrayList.add(next);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        checkable.setChecked(true);
                    }
                }
                pb1Var.b.i(pb1Var);
                return;
            case 11:
                qj1 qj1Var = (qj1) obj;
                xk1.A(qj1Var, "this$0");
                if (qj1Var.f491a.isEnabled()) {
                    PopupWindow popupWindow = qj1Var.k;
                    if (popupWindow == null || !popupWindow.isShowing()) {
                        qj1Var.c();
                        return;
                    }
                    PopupWindow popupWindow2 = qj1Var.k;
                    if (popupWindow2 != null) {
                        popupWindow2.dismiss();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                AlertDialog alertDialog = (AlertDialog) obj;
                int i11 = c2.d0;
                try {
                    xk1.x(alertDialog);
                    alertDialog.dismiss();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 13:
                cz0 cz0Var = (cz0) obj;
                xk1.A(cz0Var, "this$0");
                s61 s61Var = cz0Var.g;
                if (s61Var != null) {
                    s61Var.a(cz0Var);
                    return;
                }
                return;
            case 14:
                vl0 vl0Var = (vl0) obj;
                xk1.A(vl0Var, "$inputHandler");
                xk1.y(view, "null cannot be cast to non-null type android.widget.CompoundButton");
                vl0Var.setValue(Boolean.valueOf(((CompoundButton) view).isChecked()));
                return;
            case 15:
                SearchInput searchInput = (SearchInput) obj;
                int i12 = SearchInput.m;
                xk1.A(searchInput, "this$0");
                boolean z = searchInput.i;
                if (z) {
                    SearchInputEditText searchInputEditText = searchInput.l;
                    if (searchInputEditText == null) {
                        xk1.C1("editText");
                        throw null;
                    }
                    searchInputEditText.requestFocus();
                    searchInput.d();
                    return;
                }
                if (z || searchInput.j) {
                    return;
                }
                searchInput.i = true;
                searchInput.k = searchInput.getWidth();
                searchInput.setBackgroundResource(R.drawable.search_bar_bg);
                SearchInputEditText searchInputEditText2 = searchInput.l;
                if (searchInputEditText2 == null) {
                    xk1.C1("editText");
                    throw null;
                }
                searchInputEditText2.setVisibility(0);
                int i13 = searchInput.f;
                if (i13 == -1) {
                    i = searchInput.getWidth();
                    Object parent = searchInput.getParent();
                    SearchInput searchInput2 = searchInput;
                    SearchInput searchInput3 = parent instanceof View ? (View) parent : null;
                    while (searchInput3 != null) {
                        i += searchInput2.getLeft();
                        ViewGroup.LayoutParams layoutParams = searchInput3.getLayoutParams();
                        if ((searchInput3.getParent() instanceof View) && (layoutParams == null || layoutParams.width == -2)) {
                            Object parent2 = searchInput3.getParent();
                            SearchInput searchInput4 = parent2 instanceof View ? (View) parent2 : null;
                            searchInput2 = searchInput3;
                            searchInput3 = searchInput4;
                        } else {
                            i -= searchInput3.getPaddingLeft();
                            width = searchInput.getWidth();
                            if (i < width) {
                                i = width;
                            }
                        }
                    }
                    width = searchInput.getWidth();
                    if (i < width) {
                    }
                } else {
                    i = (int) ((i13 * searchInput.getResources().getDisplayMetrics().density) + 0.5f);
                }
                searchInput.a(searchInput.getWidth(), i, new vi1(searchInput, i4));
                return;
            case 16:
                TabBarView tabBarView = (TabBarView) obj;
                int i14 = TabBarView.o;
                xk1.A(tabBarView, "this$0");
                lr0 lr0Var = tabBarView.e;
                if (lr0Var != null) {
                    lr0Var.b();
                    return;
                }
                return;
            case 17:
                ActivityAppActivity activityAppActivity = (ActivityAppActivity) obj;
                ex0[] ex0VarArr = ActivityAppActivity.n;
                xk1.A(activityAppActivity, "this$0");
                activityAppActivity.finishAfterTransition();
                return;
            case 18:
                ActivityAppConfig2 activityAppConfig2 = (ActivityAppConfig2) obj;
                ex0[] ex0VarArr2 = ActivityAppConfig2.s;
                xk1.A(activityAppConfig2, "this$0");
                int i15 = w80.f674a;
                String string = activityAppConfig2.getString(R.string.detail_reset_title);
                xk1.z(string, "getString(R.string.detail_reset_title)");
                String string2 = activityAppConfig2.getString(R.string.detail_reset_desc);
                xk1.z(string2, "getString(R.string.detail_reset_desc)");
                nv1.j(activityAppConfig2, string, string2, new x3(activityAppConfig2, i5), null);
                return;
            case 19:
                ActivityApplications activityApplications = (ActivityApplications) obj;
                ex0[] ex0VarArr3 = ActivityApplications.o;
                xk1.A(activityApplications, "this$0");
                xk1.z(view, "it");
                Context context = activityApplications.getContext();
                t81 t81Var = new t81(context, view, 8388613);
                mm1 mm1Var = new mm1(context);
                o21 o21Var = t81Var.b;
                mm1Var.inflate(R.menu.menu_app_retrieve, o21Var);
                MenuItem findItem = o21Var.findItem(R.id.action_batch_uninstall);
                if (findItem != null) {
                    f30 f30Var = f30.f142a;
                    findItem.setVisible(xk1.g(f30.u(), "root"));
                }
                t81Var.d = new kf1(i4, activityApplications);
                t81Var.b();
                xk1.C(t81Var);
                return;
            case 20:
                p5 p5Var = (p5) obj;
                int i16 = p5.c;
                xk1.A(p5Var, "this$0");
                p5Var.finishAfterTransition();
                return;
            case 21:
                ActivityCommandList activityCommandList = (ActivityCommandList) obj;
                ex0[] ex0VarArr4 = ActivityCommandList.f;
                xk1.A(activityCommandList, "this$0");
                activityCommandList.startActivity(new Intent(activityCommandList, (Class<?>) ActivityCustomCommand.class));
                return;
            case 22:
                ActivityMiuiThermal activityMiuiThermal = (ActivityMiuiThermal) obj;
                ex0[] ex0VarArr5 = ActivityMiuiThermal.j;
                xk1.A(activityMiuiThermal, "this$0");
                xk1.z(view, "it");
                Context context2 = activityMiuiThermal.getContext();
                t81 t81Var2 = new t81(context2, view, 8388613);
                mm1 mm1Var2 = new mm1(context2);
                o21 o21Var2 = t81Var2.b;
                mm1Var2.inflate(R.menu.menu_miui_thermal, o21Var2);
                MenuItem findItem2 = o21Var2.findItem(R.id.action_save);
                if (findItem2 != null) {
                    findItem2.setVisible(new File(activityMiuiThermal.g).canWrite());
                }
                t81Var2.d = new kf1(i3, activityMiuiThermal);
                t81Var2.b();
                xk1.C(t81Var2);
                return;
            case 23:
                ActivityModuleUpload activityModuleUpload = (ActivityModuleUpload) obj;
                ex0[] ex0VarArr6 = ActivityModuleUpload.q;
                xk1.A(activityModuleUpload, "this$0");
                activityModuleUpload.finishAfterTransition();
                return;
            case 24:
                ActivityModules activityModules = (ActivityModules) obj;
                ex0[] ex0VarArr7 = ActivityModules.o;
                xk1.A(activityModules, "this$0");
                activityModules.r();
                activityModules.q();
                return;
            case 25:
                ActivityMonitorDesigner activityMonitorDesigner = (ActivityMonitorDesigner) obj;
                ex0[] ex0VarArr8 = ActivityMonitorDesigner.o;
                xk1.A(activityMonitorDesigner, "this$0");
                fq fqVar = Scene.e;
                String string3 = activityMonitorDesigner.getString(R.string.md_reset_done);
                xk1.z(string3, "getString(R.string.md_reset_done)");
                nv1.Y(string3, 0);
                activityMonitorDesigner.q().setFlags(6391);
                activityMonitorDesigner.p();
                activityMonitorDesigner.r();
                return;
            case 26:
                ActivityOplusORMS activityOplusORMS = (ActivityOplusORMS) obj;
                ex0[] ex0VarArr9 = ActivityOplusORMS.i;
                xk1.A(activityOplusORMS, "this$0");
                xk1.z(view, "it");
                Context context3 = activityOplusORMS.getContext();
                t81 t81Var3 = new t81(context3, view, 8388613);
                mm1 mm1Var3 = new mm1(context3);
                o21 o21Var3 = t81Var3.b;
                mm1Var3.inflate(R.menu.menu_miui_cloud, o21Var3);
                int i17 = 4;
                Integer[] numArr = {Integer.valueOf(R.id.action_save), Integer.valueOf(R.id.action_auto), Integer.valueOf(R.id.action_import), Integer.valueOf(R.id.action_export), Integer.valueOf(R.id.action_mt), Integer.valueOf(R.id.action_reset)};
                while (i5 < 6) {
                    MenuItem findItem3 = o21Var3.findItem(numArr[i5].intValue());
                    if (findItem3 != null) {
                        findItem3.setVisible(true);
                    }
                    i5++;
                }
                t81Var3.d = new kf1(i17, activityOplusORMS);
                t81Var3.b();
                xk1.C(t81Var3);
                return;
            case 27:
                ActivityScreenTest activityScreenTest = (ActivityScreenTest) obj;
                ex0[] ex0VarArr10 = ActivityScreenTest.g;
                xk1.A(activityScreenTest, "this$0");
                activityScreenTest.p().setVisibility(0);
                return;
            case 28:
                n1 n1Var = (n1) obj;
                xk1.A(n1Var, "this$0");
                view.performHapticFeedback(1);
                try {
                    Intent intent = new Intent("android.intent.action.SENDTO");
                    intent.setData(Uri.parse("mailto:1191634433@qq.com"));
                    intent.putExtra("android.intent.extra.SUBJECT", "Scene(Feedback)");
                    intent.putExtra("android.intent.extra.TEXT", "");
                    n1Var.b.startActivity(Intent.createChooser(intent, "Scene(Feedback)"));
                    return;
                } catch (Exception unused2) {
                    int i18 = w80.f674a;
                    nv1.H(n1Var.b, "Failed to launch mail app!", null);
                    return;
                }
            default:
                d80 d80Var = (d80) obj;
                xk1.A(d80Var, "this$0");
                p5 p5Var2 = d80Var.f100a;
                p5Var2.startActivity(new Intent(p5Var2, (Class<?>) ActivityCommandList.class));
                return;
        }
    }
}
