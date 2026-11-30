package a;

import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.common.ui.SelectView;
import com.omarea.krscript.model.ActionNode;
import com.omarea.krscript.model.ActionParamInfo;
import com.omarea.krscript.model.KrScriptActionHandler;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.BlurViewLinearLayout;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityChargeControl;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class v1 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Serializable g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ v1(so1 so1Var, ArrayList arrayList, zq0 zq0Var, p5 p5Var, ArrayList arrayList2, String str) {
        this.c = 3;
        this.i = so1Var;
        this.d = arrayList;
        this.e = zq0Var;
        this.f = p5Var;
        this.h = arrayList2;
        this.g = str;
    }

    public /* synthetic */ v1(y2 y2Var, ArrayList arrayList, c2 c2Var, ActionNode actionNode, String str, Runnable runnable) {
        this.c = 1;
        this.i = y2Var;
        this.d = arrayList;
        this.e = c2Var;
        this.f = actionNode;
        this.g = str;
        this.h = runnable;
    }

    public /* synthetic */ v1(KeyEvent.Callback callback, Object obj, Serializable serializable, Serializable serializable2, Serializable serializable3, Object obj2, int i) {
        this.c = i;
        this.i = callback;
        this.e = obj;
        this.d = serializable;
        this.f = serializable2;
        this.g = serializable3;
        this.h = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:313:0x0926  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x094f  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x09b2  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x09d8  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x09e4  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x09be  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0988  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x092b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        LinearLayout linearLayout;
        ActionNode actionNode;
        Boolean bool;
        int i;
        AlertDialog alertDialog;
        Iterator it;
        LinearLayout linearLayout2;
        String str;
        Runnable runnable;
        ActionNode actionNode2;
        ArrayList arrayList;
        Object obj;
        CharSequence charSequence;
        View view;
        int i2 = this.c;
        int i3 = 0;
        Serializable serializable = this.g;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Serializable serializable2 = this.d;
        Object obj5 = this.i;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                LinearLayout linearLayout3 = (LinearLayout) obj5;
                final c2 c2Var = (c2) obj4;
                final ArrayList arrayList2 = (ArrayList) serializable2;
                ActionNode actionNode3 = (ActionNode) obj3;
                String str2 = (String) serializable;
                Runnable runnable2 = (Runnable) obj2;
                int i4 = c2.d0;
                xk1.A(linearLayout3, "$linearLayout");
                xk1.A(c2Var, "this$0");
                xk1.A(arrayList2, "$actionParamInfos");
                xk1.A(actionNode3, "$action");
                xk1.A(str2, "$script");
                xk1.A(runnable2, "$onExit");
                final y2 y2Var = new y2(linearLayout3, c2Var.L());
                y1 y1Var = new y1(0, c2Var);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ActionParamInfo actionParamInfo = (ActionParamInfo) it2.next();
                    ArrayList<mj1> optionsFromShell = actionParamInfo.getOptionsFromShell();
                    xm0 xm0Var = y2Var.b;
                    if (optionsFromShell == null || xk1.g(actionParamInfo.getType(), "app") || xk1.g(actionParamInfo.getType(), "packages")) {
                        it = it2;
                        if (xk1.g(actionParamInfo.getType(), "bool") || xk1.g(actionParamInfo.getType(), "checkbox")) {
                            LinearLayout linearLayout4 = linearLayout3;
                            String str3 = str2;
                            Runnable runnable3 = runnable2;
                            ActionNode actionNode4 = actionNode3;
                            y2Var.a(new c71(actionParamInfo, xm0Var, 0).c(), actionParamInfo);
                            i3 = 0;
                            it2 = it;
                            linearLayout3 = linearLayout4;
                            runnable2 = runnable3;
                            str2 = str3;
                            actionNode3 = actionNode4;
                        } else if (xk1.g(actionParamInfo.getType(), "switch")) {
                            y2Var.a(new c71(actionParamInfo, xm0Var, 4).c(), actionParamInfo);
                        } else if (xk1.g(actionParamInfo.getType(), "seekbar")) {
                            y2Var.a(new c71(actionParamInfo, xm0Var, 3).c(), actionParamInfo);
                        } else {
                            if (xk1.g(actionParamInfo.getType(), "file") || xk1.g(actionParamInfo.getType(), "folder")) {
                                linearLayout2 = linearLayout3;
                                str = str2;
                                runnable = runnable2;
                                actionNode2 = actionNode3;
                                ql qlVar = new ql(actionParamInfo, xm0Var, y1Var);
                                View inflate = LayoutInflater.from((Context) qlVar.e).inflate(R.layout.kr_param_file, (ViewGroup) null);
                                TextView textView = (TextView) inflate.findViewById(R.id.kr_param_file_text);
                                EditText editText = (EditText) inflate.findViewById(R.id.kr_param_file_path);
                                View findViewById = inflate.findViewById(R.id.kr_param_file_btn);
                                if (((ActionParamInfo) qlVar.d).getEditable()) {
                                    textView.setVisibility(8);
                                    editText.setVisibility(0);
                                    editText.setHint(xk1.g(((ActionParamInfo) qlVar.d).getType(), "folder") ? ((Context) qlVar.e).getString(R.string.kr_please_choose_folder) : ((Context) qlVar.e).getString(R.string.kr_please_choose_file));
                                } else {
                                    xk1.z(editText, "pathView");
                                    editText.setCursorVisible(false);
                                    editText.setFocusable(false);
                                    editText.setFocusableInTouchMode(false);
                                }
                                findViewById.setOnClickListener(new vh(qlVar, textView, editText, 4));
                                if (((ActionParamInfo) qlVar.d).getValueFromShell() != null) {
                                    textView.setText(((ActionParamInfo) qlVar.d).getValueFromShell());
                                    editText.setText(((ActionParamInfo) qlVar.d).getValueFromShell());
                                } else {
                                    String value = ((ActionParamInfo) qlVar.d).getValue();
                                    if (value != null && value.length() != 0) {
                                        textView.setText(((ActionParamInfo) qlVar.d).getValue());
                                        editText.setText(((ActionParamInfo) qlVar.d).getValue());
                                    }
                                }
                                editText.setTag(((ActionParamInfo) qlVar.d).getName());
                                y2Var.a(inflate, actionParamInfo);
                            } else if (xk1.g(actionParamInfo.getType(), "app") || xk1.g(actionParamInfo.getType(), "packages")) {
                                final a71 a71Var = new a71(actionParamInfo, xm0Var);
                                xm0 xm0Var2 = a71Var.b;
                                View inflate2 = LayoutInflater.from(xm0Var2).inflate(R.layout.kr_param_app, (ViewGroup) null);
                                View findViewById2 = inflate2.findViewById(R.id.kr_param_app_package);
                                xk1.z(findViewById2, "layout.findViewById(R.id.kr_param_app_package)");
                                a71Var.d = (TextView) findViewById2;
                                View findViewById3 = inflate2.findViewById(R.id.kr_param_app_name);
                                xk1.z(findViewById3, "layout.findViewById(R.id.kr_param_app_name)");
                                a71Var.e = (TextView) findViewById3;
                                ActionParamInfo actionParamInfo2 = a71Var.f16a;
                                boolean g = xk1.g(actionParamInfo2.getType(), "packages");
                                PackageManager packageManager = xm0Var2.getPackageManager();
                                linearLayout2 = linearLayout3;
                                ArrayList<mj1> optionsFromShell2 = actionParamInfo2.getOptionsFromShell();
                                if (optionsFromShell2 != null) {
                                    runnable = runnable2;
                                    str = str2;
                                    actionNode2 = actionNode3;
                                    arrayList = new ArrayList(sq.Y1(optionsFromShell2, 10));
                                    Iterator<T> it3 = optionsFromShell2.iterator();
                                    while (it3.hasNext()) {
                                        arrayList.add(((mj1) it3.next()).c);
                                    }
                                } else {
                                    str = str2;
                                    runnable = runnable2;
                                    actionNode2 = actionNode3;
                                    arrayList = null;
                                }
                                List<PackageInfo> installedPackages = packageManager.getInstalledPackages(8192);
                                xk1.z(installedPackages, "pm.getInstalledPackages(…GET_UNINSTALLED_PACKAGES)");
                                ArrayList arrayList3 = new ArrayList();
                                Iterator it4 = installedPackages.iterator();
                                while (it4.hasNext()) {
                                    Object next = it4.next();
                                    Iterator it5 = it4;
                                    PackageInfo packageInfo = (PackageInfo) next;
                                    if (arrayList == null || arrayList.contains(packageInfo.packageName)) {
                                        arrayList3.add(next);
                                    }
                                    it4 = it5;
                                }
                                ArrayList arrayList4 = new ArrayList(sq.Y1(arrayList3, 10));
                                Iterator it6 = arrayList3.iterator();
                                while (it6.hasNext()) {
                                    PackageInfo packageInfo2 = (PackageInfo) it6.next();
                                    wh whVar = new wh();
                                    Iterator it7 = it6;
                                    ApplicationInfo applicationInfo = packageInfo2.applicationInfo;
                                    if (applicationInfo == null || (charSequence = applicationInfo.loadLabel(packageManager)) == null) {
                                        charSequence = packageInfo2.packageName;
                                    }
                                    PackageManager packageManager2 = packageManager;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append((Object) charSequence);
                                    whVar.setAppName(sb.toString());
                                    String str4 = packageInfo2.packageName;
                                    xk1.z(str4, "it.packageName");
                                    whVar.setPackageName(str4);
                                    arrayList4.add(whVar);
                                    it6 = it7;
                                    packageManager = packageManager2;
                                }
                                ArrayList arrayList5 = new ArrayList(arrayList4);
                                if (g && actionParamInfo2.getOptionsFromShell() != null) {
                                    ArrayList<mj1> optionsFromShell3 = actionParamInfo2.getOptionsFromShell();
                                    xk1.x(optionsFromShell3);
                                    Iterator<mj1> it8 = optionsFromShell3.iterator();
                                    while (it8.hasNext()) {
                                        mj1 next2 = it8.next();
                                        ArrayList arrayList6 = new ArrayList();
                                        Iterator it9 = arrayList5.iterator();
                                        while (it9.hasNext()) {
                                            Object next3 = it9.next();
                                            Iterator<mj1> it10 = it8;
                                            Iterator it11 = it9;
                                            if (xk1.g(((wh) next3).getPackageName(), next2.c)) {
                                                arrayList6.add(next3);
                                            }
                                            it9 = it11;
                                            it8 = it10;
                                        }
                                        Iterator<mj1> it12 = it8;
                                        if (arrayList6.isEmpty()) {
                                            wh whVar2 = new wh();
                                            CharSequence charSequence2 = next2.f378a;
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append((Object) charSequence2);
                                            whVar2.setAppName(sb2.toString());
                                            whVar2.setPackageName(next2.c);
                                            arrayList5.add(whVar2);
                                        }
                                        it8 = it12;
                                    }
                                }
                                ArrayList arrayList7 = new ArrayList(arrayList5);
                                a71Var.f = arrayList7;
                                ArrayList arrayList8 = new ArrayList(sq.Y1(arrayList7, 10));
                                Iterator it13 = arrayList7.iterator();
                                while (it13.hasNext()) {
                                    arrayList8.add(((wh) it13.next()).getAppName());
                                }
                                String[] strArr = (String[]) arrayList8.toArray(new String[0]);
                                ArrayList arrayList9 = new ArrayList(sq.Y1(arrayList7, 10));
                                Iterator it14 = arrayList7.iterator();
                                while (it14.hasNext()) {
                                    arrayList9.add(((wh) it14.next()).getPackageName());
                                }
                                String[] strArr2 = (String[]) arrayList9.toArray(new String[0]);
                                if (actionParamInfo2.getMultiple()) {
                                    ArrayList<String> B = nv1.B(actionParamInfo2);
                                    if (B != null) {
                                        for (String str5 : B) {
                                            ArrayList arrayList10 = a71Var.f;
                                            if (arrayList10 == null) {
                                                xk1.C1("packages");
                                                throw null;
                                            }
                                            Iterator it15 = arrayList10.iterator();
                                            while (true) {
                                                if (it15.hasNext()) {
                                                    obj = it15.next();
                                                    if (xk1.g(((wh) obj).getPackageName(), str5)) {
                                                    }
                                                } else {
                                                    obj = null;
                                                }
                                            }
                                            wh whVar3 = (wh) obj;
                                            if (whVar3 != null) {
                                                whVar3.setSelected(true);
                                            }
                                        }
                                    }
                                    ArrayList arrayList11 = a71Var.f;
                                    if (arrayList11 == null) {
                                        xk1.C1("packages");
                                        throw null;
                                    }
                                    ArrayList arrayList12 = new ArrayList();
                                    Iterator it16 = arrayList11.iterator();
                                    while (it16.hasNext()) {
                                        Object next4 = it16.next();
                                        if (((wh) next4).getSelected()) {
                                            arrayList12.add(next4);
                                        }
                                    }
                                    a71Var.b(arrayList12);
                                } else {
                                    ArrayList arrayList13 = a71Var.f;
                                    if (arrayList13 == null) {
                                        xk1.C1("packages");
                                        throw null;
                                    }
                                    ArrayList arrayList14 = new ArrayList(sq.Y1(arrayList13, 10));
                                    for (Iterator it17 = arrayList13.iterator(); it17.hasNext(); it17 = it17) {
                                        wh whVar4 = (wh) it17.next();
                                        mj1 mj1Var = new mj1();
                                        mj1Var.f378a = whVar4.getAppName();
                                        mj1Var.c = whVar4.getPackageName();
                                        arrayList14.add(mj1Var);
                                    }
                                    int A = nv1.A(actionParamInfo2, new ArrayList(ww.P2(arrayList14)));
                                    if (A > -1) {
                                        TextView textView2 = a71Var.d;
                                        if (textView2 == null) {
                                            xk1.C1("valueView");
                                            throw null;
                                        }
                                        textView2.setText(strArr2[A]);
                                        TextView textView3 = a71Var.e;
                                        if (textView3 == null) {
                                            xk1.C1("nameView");
                                            throw null;
                                        }
                                        textView3.setText(strArr[A]);
                                    } else {
                                        TextView textView4 = a71Var.d;
                                        if (textView4 == null) {
                                            xk1.C1("valueView");
                                            throw null;
                                        }
                                        textView4.setText("");
                                        TextView textView5 = a71Var.e;
                                        if (textView5 == null) {
                                            xk1.C1("nameView");
                                            throw null;
                                        }
                                        textView5.setText("");
                                    }
                                }
                                final int i5 = 0;
                                inflate2.findViewById(R.id.kr_param_app_btn).setOnClickListener(new View.OnClickListener() { // from class: a.z61
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i6 = i5;
                                        a71 a71Var2 = a71Var;
                                        switch (i6) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                xk1.A(a71Var2, "this$0");
                                                a71Var2.a();
                                                break;
                                            default:
                                                xk1.A(a71Var2, "this$0");
                                                a71Var2.a();
                                                break;
                                        }
                                    }
                                });
                                TextView textView6 = a71Var.e;
                                if (textView6 == null) {
                                    xk1.C1("nameView");
                                    throw null;
                                }
                                final int i6 = 1;
                                textView6.setOnClickListener(new View.OnClickListener() { // from class: a.z61
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i62 = i6;
                                        a71 a71Var2 = a71Var;
                                        switch (i62) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                xk1.A(a71Var2, "this$0");
                                                a71Var2.a();
                                                break;
                                            default:
                                                xk1.A(a71Var2, "this$0");
                                                a71Var2.a();
                                                break;
                                        }
                                    }
                                });
                                TextView textView7 = a71Var.d;
                                if (textView7 == null) {
                                    xk1.C1("valueView");
                                    throw null;
                                }
                                textView7.setTag(actionParamInfo2.getName());
                                y2Var.a(inflate2, actionParamInfo);
                            } else if (xk1.g(actionParamInfo.getType(), "color")) {
                                y2Var.a(new c71(actionParamInfo, xm0Var, 1).c(), actionParamInfo);
                            } else {
                                y2Var.a(new c71(actionParamInfo, xm0Var, 2).c(), actionParamInfo);
                            }
                            it2 = it;
                            linearLayout3 = linearLayout2;
                            runnable2 = runnable;
                            str2 = str;
                            actionNode3 = actionNode2;
                            i3 = 0;
                        }
                    } else if (actionParamInfo.getMultiple()) {
                        xk1.A(xm0Var, "context");
                        pn pnVar = new pn();
                        pnVar.f467a = actionParamInfo;
                        pnVar.b = xm0Var;
                        pnVar.d = new boolean[i3];
                        pnVar.e = new String[i3];
                        pnVar.f = new String[i3];
                        ArrayList<mj1> optionsFromShell4 = actionParamInfo.getOptionsFromShell();
                        pnVar.c = optionsFromShell4;
                        if (optionsFromShell4 != null) {
                            ArrayList arrayList15 = new ArrayList(sq.Y1(optionsFromShell4, 10));
                            Iterator<T> it18 = optionsFromShell4.iterator();
                            while (it18.hasNext()) {
                                CharSequence charSequence3 = ((mj1) it18.next()).f378a;
                                arrayList15.add(charSequence3 != null ? charSequence3.toString() : null);
                            }
                            pnVar.e = (String[]) arrayList15.toArray(new String[0]);
                            ArrayList arrayList16 = new ArrayList(sq.Y1(optionsFromShell4, 10));
                            Iterator<T> it19 = optionsFromShell4.iterator();
                            while (it19.hasNext()) {
                                arrayList16.add(((mj1) it19.next()).c);
                            }
                            pnVar.f = (String[]) arrayList16.toArray(new String[0]);
                            ActionParamInfo actionParamInfo3 = (ActionParamInfo) pnVar.f467a;
                            xk1.A(actionParamInfo3, "actionParamInfo");
                            boolean[] zArr = new boolean[optionsFromShell4.size()];
                            ArrayList B2 = nv1.B(actionParamInfo3);
                            int size = optionsFromShell4.size();
                            it = it2;
                            int i7 = 0;
                            while (i7 < size) {
                                int i8 = size;
                                mj1 mj1Var2 = optionsFromShell4.get(i7);
                                ArrayList<mj1> arrayList17 = optionsFromShell4;
                                xk1.z(mj1Var2, "options[index]");
                                zArr[i7] = B2 != null && ww.v2(B2, mj1Var2.c);
                                i7++;
                                size = i8;
                                optionsFromShell4 = arrayList17;
                            }
                            pnVar.d = zArr;
                        } else {
                            it = it2;
                        }
                        View inflate3 = LayoutInflater.from((xm0) pnVar.b).inflate(R.layout.kr_param_multiple_select, (ViewGroup) null);
                        TextView textView8 = (TextView) inflate3.findViewById(R.id.kr_param_label_text);
                        TextView textView9 = (TextView) inflate3.findViewById(R.id.kr_param_value_text);
                        TextView textView10 = (TextView) inflate3.findViewById(R.id.kr_param_count_text);
                        textView9.setTag(((ActionParamInfo) pnVar.f467a).getName());
                        xk1.z(textView8, "textView");
                        xk1.z(textView10, "countView");
                        pnVar.j(textView8, textView9, textView10);
                        textView8.setOnClickListener(new d71(pnVar, textView8, textView9, textView10, 1));
                        y2Var.a(inflate3, actionParamInfo);
                    } else {
                        it = it2;
                        o71 o71Var = new o71(actionParamInfo, xm0Var);
                        ArrayList arrayList18 = o71Var.d;
                        int size2 = arrayList18.size();
                        xm0 xm0Var3 = o71Var.b;
                        ActionParamInfo actionParamInfo4 = o71Var.f434a;
                        if (size2 > 5) {
                            view = LayoutInflater.from(xm0Var3).inflate(R.layout.kr_param_single_select, (ViewGroup) null);
                            TextView textView11 = (TextView) view.findViewById(R.id.kr_param_single_select);
                            TextView textView12 = (TextView) view.findViewById(R.id.kr_param_value);
                            textView12.setTag(actionParamInfo4.getName());
                            xk1.z(textView11, "textView");
                            o71Var.a(textView12, textView11);
                            textView11.setOnClickListener(new vh(o71Var, textView12, textView11, 5));
                        } else {
                            View inflate4 = LayoutInflater.from(xm0Var3).inflate(R.layout.kr_param_spinner, (ViewGroup) null);
                            SelectView selectView = (SelectView) inflate4.findViewById(R.id.kr_param_spinner);
                            selectView.setTag(actionParamInfo4.getName());
                            selectView.setPlaceholder(selectView.getContext().getString(R.string.kr_please_select));
                            selectView.setItems(arrayList18);
                            selectView.setEnabled(!actionParamInfo4.getReadonly());
                            int i9 = o71Var.e;
                            if (i9 > -1 && i9 < arrayList18.size()) {
                                selectView.setValue(((mj1) arrayList18.get(o71Var.e)).c);
                            }
                            view = inflate4;
                        }
                        y2Var.a(view, actionParamInfo);
                    }
                    it2 = it;
                    i3 = 0;
                }
                int i10 = i3;
                LinearLayout linearLayout5 = linearLayout3;
                final String str6 = str2;
                final Runnable runnable4 = runnable2;
                ActionNode actionNode5 = actionNode3;
                ta1 ta1Var = c2Var.X;
                if (ta1Var == null) {
                    xk1.C1("progressBarDialog");
                    throw null;
                }
                ta1Var.a();
                KrScriptActionHandler krScriptActionHandler = c2Var.Y;
                if (krScriptActionHandler != null) {
                    linearLayout = linearLayout5;
                    actionNode = actionNode5;
                    bool = Boolean.valueOf(krScriptActionHandler.openParamsPage(actionNode, linearLayout, new v1(y2Var, arrayList2, c2Var, actionNode5, str6, runnable4)));
                } else {
                    linearLayout = linearLayout5;
                    actionNode = actionNode5;
                    bool = null;
                }
                if (xk1.g(bool, Boolean.TRUE)) {
                    return;
                }
                if (actionNode.getParams() != null) {
                    ArrayList<ActionParamInfo> params = actionNode.getParams();
                    xk1.x(params);
                    if (params.size() > 4) {
                        i = 1;
                        View inflate5 = LayoutInflater.from(c2Var.f()).inflate(i == 0 ? R.layout.kr_dialog_params : R.layout.kr_dialog_params_small, (ViewGroup) null);
                        ViewGroup viewGroup = (ViewGroup) inflate5.findViewById(R.id.kr_params_center);
                        viewGroup.removeAllViews();
                        viewGroup.addView(linearLayout);
                        so1 so1Var = c2Var.a0;
                        int i11 = (so1Var == null && so1Var.f553a) ? 1 : i10;
                        if (i == 0) {
                            alertDialog = new AlertDialog.Builder(c2Var.f(), i11 != 0 ? R.style.kr_full_screen_dialog_dark : R.style.kr_full_screen_dialog_light).setOnDismissListener(new o80(2, c2Var)).setView(inflate5).create();
                            alertDialog.show();
                            Window window = alertDialog.getWindow();
                            xm0 d = c2Var.d();
                            if (window != null && d != null) {
                                int i12 = w80.f674a;
                                nv1.R(window, d);
                            }
                        } else {
                            int i13 = w80.f674a;
                            alertDialog = nv1.m(c2Var.L(), inflate5, true).f609a;
                        }
                        ((TextView) inflate5.findViewById(R.id.title)).setText(actionNode.getTitle());
                        if (actionNode.getDesc().length() != 0) {
                            ((TextView) inflate5.findViewById(R.id.desc)).setVisibility(8);
                        } else {
                            ((TextView) inflate5.findViewById(R.id.desc)).setText(actionNode.getDesc());
                        }
                        if (actionNode.getWarning().length() != 0) {
                            ((TextView) inflate5.findViewById(R.id.warn)).setVisibility(8);
                        } else {
                            ((TextView) inflate5.findViewById(R.id.warn)).setText(actionNode.getWarning());
                        }
                        inflate5.findViewById(R.id.btn_cancel).setOnClickListener(new mw(12, alertDialog));
                        final ActionNode actionNode6 = actionNode;
                        final AlertDialog alertDialog2 = alertDialog;
                        inflate5.findViewById(R.id.btn_confirm).setOnClickListener(new View.OnClickListener() { // from class: a.x1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                AlertDialog alertDialog3 = alertDialog2;
                                int i14 = c2.d0;
                                y2 y2Var2 = y2.this;
                                xk1.A(y2Var2, "$render");
                                ArrayList arrayList19 = arrayList2;
                                xk1.A(arrayList19, "$actionParamInfos");
                                c2 c2Var2 = c2Var;
                                xk1.A(c2Var2, "this$0");
                                ActionNode actionNode7 = actionNode6;
                                xk1.A(actionNode7, "$action");
                                String str7 = str6;
                                xk1.A(str7, "$script");
                                Runnable runnable5 = runnable4;
                                xk1.A(runnable5, "$onExit");
                                try {
                                    c2Var2.U(actionNode7, str7, runnable5, y2Var2.c(arrayList19));
                                    xk1.x(alertDialog3);
                                    alertDialog3.dismiss();
                                } catch (Exception e) {
                                    Toast.makeText(c2Var2.M(), e.getMessage(), 1).show();
                                }
                            }
                        });
                        return;
                    }
                }
                i = i10;
                View inflate52 = LayoutInflater.from(c2Var.f()).inflate(i == 0 ? R.layout.kr_dialog_params : R.layout.kr_dialog_params_small, (ViewGroup) null);
                ViewGroup viewGroup2 = (ViewGroup) inflate52.findViewById(R.id.kr_params_center);
                viewGroup2.removeAllViews();
                viewGroup2.addView(linearLayout);
                so1 so1Var2 = c2Var.a0;
                if (so1Var2 == null) {
                }
                if (i == 0) {
                }
                ((TextView) inflate52.findViewById(R.id.title)).setText(actionNode.getTitle());
                if (actionNode.getDesc().length() != 0) {
                }
                if (actionNode.getWarning().length() != 0) {
                }
                inflate52.findViewById(R.id.btn_cancel).setOnClickListener(new mw(12, alertDialog));
                final ActionNode actionNode62 = actionNode;
                final AlertDialog alertDialog22 = alertDialog;
                inflate52.findViewById(R.id.btn_confirm).setOnClickListener(new View.OnClickListener() { // from class: a.x1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AlertDialog alertDialog3 = alertDialog22;
                        int i14 = c2.d0;
                        y2 y2Var2 = y2.this;
                        xk1.A(y2Var2, "$render");
                        ArrayList arrayList19 = arrayList2;
                        xk1.A(arrayList19, "$actionParamInfos");
                        c2 c2Var2 = c2Var;
                        xk1.A(c2Var2, "this$0");
                        ActionNode actionNode7 = actionNode62;
                        xk1.A(actionNode7, "$action");
                        String str7 = str6;
                        xk1.A(str7, "$script");
                        Runnable runnable5 = runnable4;
                        xk1.A(runnable5, "$onExit");
                        try {
                            c2Var2.U(actionNode7, str7, runnable5, y2Var2.c(arrayList19));
                            xk1.x(alertDialog3);
                            alertDialog3.dismiss();
                        } catch (Exception e) {
                            Toast.makeText(c2Var2.M(), e.getMessage(), 1).show();
                        }
                    }
                });
                return;
            case 1:
                y2 y2Var2 = (y2) obj5;
                ArrayList arrayList19 = (ArrayList) serializable2;
                c2 c2Var2 = (c2) obj4;
                ActionNode actionNode7 = (ActionNode) obj3;
                String str7 = (String) serializable;
                Runnable runnable5 = (Runnable) obj2;
                int i14 = c2.d0;
                xk1.A(y2Var2, "$render");
                xk1.A(arrayList19, "$actionParamInfos");
                xk1.A(c2Var2, "this$0");
                xk1.A(actionNode7, "$action");
                xk1.A(str7, "$script");
                xk1.A(runnable5, "$onExit");
                try {
                    c2Var2.U(actionNode7, str7, runnable5, y2Var2.c(arrayList19));
                    return;
                } catch (Exception e) {
                    Toast.makeText(c2Var2.M(), e.getMessage(), 1).show();
                    return;
                }
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ActivityChargeControl activityChargeControl = (ActivityChargeControl) obj5;
                ed1 ed1Var = (ed1) obj4;
                ed1 ed1Var2 = (ed1) serializable2;
                ed1 ed1Var3 = (ed1) obj3;
                zc1 zc1Var = (zc1) serializable;
                zc1 zc1Var2 = (zc1) obj2;
                int i15 = x5.h;
                xk1.A(activityChargeControl, "this$0");
                xk1.A(ed1Var, "$limit");
                xk1.A(ed1Var2, "$batteryInfo");
                xk1.A(ed1Var3, "$usbInfo");
                xk1.A(zc1Var, "$pdAllowed");
                xk1.A(zc1Var2, "$pdActive");
                try {
                    if (activityChargeControl.I) {
                        ((TextView) activityChargeControl.z.a(ActivityChargeControl.L[22])).setText(activityChargeControl.getString(R.string.battery_reality_limit) + ed1Var.c);
                    }
                    Switch p = activityChargeControl.p();
                    SharedPreferences sharedPreferences = activityChargeControl.H;
                    if (sharedPreferences == null) {
                        xk1.C1("spf");
                        throw null;
                    }
                    p.setChecked(sharedPreferences.getBoolean("qc_booster", false));
                    ex0[] ex0VarArr = ActivityChargeControl.L;
                    ((TextView) activityChargeControl.l.a(ex0VarArr[8])).setText((CharSequence) ed1Var2.c);
                    int size3 = am1.w2(am1.D2((String) ed1Var3.c).toString(), new String[]{"\n"}, 0, 6).size();
                    gu1 gu1Var = activityChargeControl.m;
                    if (size3 > 1) {
                        ((TextView) activityChargeControl.n.a(ex0VarArr[10])).setText((CharSequence) ed1Var3.c);
                        ((BlurViewLinearLayout) gu1Var.a(ex0VarArr[9])).setVisibility(0);
                    } else {
                        ((BlurViewLinearLayout) gu1Var.a(ex0VarArr[9])).setVisibility(8);
                    }
                    if (activityChargeControl.J) {
                        ((Switch) activityChargeControl.u.a(ex0VarArr[17])).setChecked(zc1Var.c);
                        ((TextView) activityChargeControl.v.a(ex0VarArr[18])).setText(zc1Var2.c ? activityChargeControl.getString(R.string.battery_pd_active_1) : activityChargeControl.getString(R.string.battery_pd_active_0));
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            default:
                zq0 zq0Var = (zq0) obj4;
                p5 p5Var = (p5) obj3;
                a90 a90Var = new a90(((so1) obj5).f553a, (ArrayList) serializable2, false, new a2(p5Var, (ArrayList) obj2, (String) serializable, 4));
                String m = zq0Var.m(R.string.user_devices);
                xk1.z(m, "getString(R.string.user_devices)");
                a90Var.t0 = m;
                a90Var.Z();
                String m2 = zq0Var.m(R.string.user_device_remove);
                xk1.z(m2, "getString(R.string.user_device_remove)");
                a90Var.u0 = m2;
                a90Var.Y();
                a90Var.W(p5Var.getSupportFragmentManager(), "devices-manager");
                return;
        }
    }
}
