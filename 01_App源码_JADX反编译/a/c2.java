package a;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Toast;
import com.omarea.krscript.model.ActionNode;
import com.omarea.krscript.model.ActionParamInfo;
import com.omarea.krscript.model.AutoRunTask;
import com.omarea.krscript.model.ClickableNode;
import com.omarea.krscript.model.GroupNode;
import com.omarea.krscript.model.KrScriptActionHandler;
import com.omarea.krscript.model.PickerNode;
import com.omarea.krscript.model.RunnableNode;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class c2 extends tm0 implements r61 {
    public static final /* synthetic */ int d0 = 0;
    public ArrayList W;
    public ta1 X;
    public KrScriptActionHandler Y;
    public AutoRunTask Z;
    public so1 a0;
    public dz0 b0;
    public boolean c0;

    @Override // a.tm0
    public final void D(View view, Bundle bundle) {
        String key;
        xk1.A(view, "view");
        this.X = new ta1(L(), null);
        this.b0 = new dz0(M(), true, new GroupNode(""));
        if (this.W != null) {
            Context M = M();
            ArrayList arrayList = this.W;
            xk1.x(arrayList);
            dz0 dz0Var = this.b0;
            if (dz0Var == null) {
                xk1.C1("rootGroup");
                throw null;
            }
            pn pnVar = new pn();
            pnVar.f467a = M;
            pnVar.b = arrayList;
            pnVar.c = this;
            pnVar.d = dz0Var;
            pnVar.e = new s61(pnVar);
            pnVar.f = new s61(pnVar);
            pnVar.h(dz0Var, arrayList);
            dz0 dz0Var2 = this.b0;
            if (dz0Var2 == null) {
                xk1.C1("rootGroup");
                throw null;
            }
            View view2 = dz0Var2.c;
            xk1.z(view2, "layout");
            View view3 = this.H;
            ScrollView scrollView = view3 != null ? (ScrollView) view3.findViewById(R.id.kr_content) : null;
            if (scrollView != null) {
                scrollView.removeAllViews();
            }
            if (scrollView != null) {
                scrollView.addView(view2);
            }
            AutoRunTask autoRunTask = this.Z;
            if (autoRunTask == null || (key = autoRunTask.getKey()) == null || key.length() == 0) {
                return;
            }
            dz0 dz0Var3 = this.b0;
            if (dz0Var3 == null) {
                xk1.C1("rootGroup");
                throw null;
            }
            String key2 = autoRunTask.getKey();
            xk1.x(key2);
            autoRunTask.onCompleted(Boolean.valueOf(dz0Var3.e(key2)));
        }
    }

    public final void T(final ActionNode actionNode, final Runnable runnable) {
        final String setState = actionNode.getSetState();
        if (setState == null) {
            return;
        }
        if (actionNode.getParams() != null) {
            final ArrayList<ActionParamInfo> params = actionNode.getParams();
            xk1.x(params);
            if (!params.isEmpty()) {
                View inflate = LayoutInflater.from(M()).inflate(R.layout.kr_params_list, (ViewGroup) null);
                xk1.y(inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
                final LinearLayout linearLayout = (LinearLayout) inflate;
                final Handler handler = new Handler();
                ta1 ta1Var = this.X;
                if (ta1Var == null) {
                    xk1.C1("progressBarDialog");
                    throw null;
                }
                String string = M().getString(R.string.onloading);
                xk1.z(string, "requireContext().getString(R.string.onloading)");
                ta1Var.b(string);
                new Thread(new Runnable() { // from class: a.r1
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i = c2.d0;
                        ArrayList arrayList = params;
                        xk1.A(arrayList, "$actionParamInfos");
                        Handler handler2 = handler;
                        xk1.A(handler2, "$handler");
                        final c2 c2Var = this;
                        xk1.A(c2Var, "this$0");
                        ActionNode actionNode2 = actionNode;
                        xk1.A(actionNode2, "$action");
                        LinearLayout linearLayout2 = linearLayout;
                        xk1.A(linearLayout2, "$linearLayout");
                        String str = setState;
                        xk1.A(str, "$script");
                        Runnable runnable2 = runnable;
                        xk1.A(runnable2, "$onExit");
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            final ActionParamInfo actionParamInfo = (ActionParamInfo) it.next();
                            final int i2 = 0;
                            handler2.post(new Runnable() { // from class: a.u1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i3 = i2;
                                    ActionParamInfo actionParamInfo2 = actionParamInfo;
                                    c2 c2Var2 = c2Var;
                                    switch (i3) {
                                        case ShellHandlerBase.EVENT_START /* 0 */:
                                            int i4 = c2.d0;
                                            xk1.A(c2Var2, "this$0");
                                            xk1.A(actionParamInfo2, "$actionParamInfo");
                                            ta1 ta1Var2 = c2Var2.X;
                                            if (ta1Var2 == null) {
                                                xk1.C1("progressBarDialog");
                                                throw null;
                                            }
                                            String string2 = c2Var2.M().getString(R.string.kr_param_load);
                                            String label = actionParamInfo2.getLabel();
                                            ta1Var2.b(string2 + ((label == null || label.length() == 0) ? actionParamInfo2.getName() : actionParamInfo2.getLabel()));
                                            return;
                                        default:
                                            int i5 = c2.d0;
                                            xk1.A(c2Var2, "this$0");
                                            xk1.A(actionParamInfo2, "$actionParamInfo");
                                            ta1 ta1Var3 = c2Var2.X;
                                            if (ta1Var3 == null) {
                                                xk1.C1("progressBarDialog");
                                                throw null;
                                            }
                                            String string3 = c2Var2.M().getString(R.string.kr_param_options_load);
                                            String label2 = actionParamInfo2.getLabel();
                                            ta1Var3.b(string3 + ((label2 == null || label2.length() == 0) ? actionParamInfo2.getName() : actionParamInfo2.getLabel()));
                                            return;
                                    }
                                }
                            });
                            if (actionParamInfo.getValueShell() != null) {
                                String valueShell = actionParamInfo.getValueShell();
                                xk1.x(valueShell);
                                String N = q30.N(c2Var.M(), valueShell, actionNode2);
                                xk1.z(N, "executeResultRoot(requir…hellScript, nodeInfoBase)");
                                actionParamInfo.setValueFromShell(N);
                            }
                            final int i3 = 1;
                            handler2.post(new Runnable() { // from class: a.u1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i32 = i3;
                                    ActionParamInfo actionParamInfo2 = actionParamInfo;
                                    c2 c2Var2 = c2Var;
                                    switch (i32) {
                                        case ShellHandlerBase.EVENT_START /* 0 */:
                                            int i4 = c2.d0;
                                            xk1.A(c2Var2, "this$0");
                                            xk1.A(actionParamInfo2, "$actionParamInfo");
                                            ta1 ta1Var2 = c2Var2.X;
                                            if (ta1Var2 == null) {
                                                xk1.C1("progressBarDialog");
                                                throw null;
                                            }
                                            String string2 = c2Var2.M().getString(R.string.kr_param_load);
                                            String label = actionParamInfo2.getLabel();
                                            ta1Var2.b(string2 + ((label == null || label.length() == 0) ? actionParamInfo2.getName() : actionParamInfo2.getLabel()));
                                            return;
                                        default:
                                            int i5 = c2.d0;
                                            xk1.A(c2Var2, "this$0");
                                            xk1.A(actionParamInfo2, "$actionParamInfo");
                                            ta1 ta1Var3 = c2Var2.X;
                                            if (ta1Var3 == null) {
                                                xk1.C1("progressBarDialog");
                                                throw null;
                                            }
                                            String string3 = c2Var2.M().getString(R.string.kr_param_options_load);
                                            String label2 = actionParamInfo2.getLabel();
                                            ta1Var3.b(string3 + ((label2 == null || label2.length() == 0) ? actionParamInfo2.getName() : actionParamInfo2.getLabel()));
                                            return;
                                    }
                                }
                            });
                            actionParamInfo.setOptionsFromShell(c2Var.V(actionParamInfo, actionNode2));
                        }
                        handler2.post(new lx(16, c2Var));
                        handler2.post(new v1(linearLayout2, c2Var, arrayList, actionNode2, str, runnable2, 0));
                    }
                }).start();
                return;
            }
        }
        U(actionNode, setState, runnable, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [a.t1] */
    /* JADX WARN: Type inference failed for: r6v2, types: [a.t1] */
    public final void U(final RunnableNode runnableNode, String str, Runnable runnable, HashMap hashMap) {
        Context M = M();
        String shell = runnableNode.getShell();
        RunnableNode.Companion companion = RunnableNode.Companion;
        final int i = 0;
        if (xk1.g(shell, companion.getShellModeBgTask())) {
            us.c.V(M, str, hashMap, runnableNode, runnable, new Runnable(this) { // from class: a.t1
                public final /* synthetic */ c2 d;

                {
                    this.d = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i2 = i;
                    RunnableNode runnableNode2 = runnableNode;
                    c2 c2Var = this.d;
                    switch (i2) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            int i3 = c2.d0;
                            xk1.A(c2Var, "this$0");
                            xk1.A(runnableNode2, "$nodeInfo");
                            KrScriptActionHandler krScriptActionHandler = c2Var.Y;
                            if (krScriptActionHandler != null) {
                                krScriptActionHandler.onActionCompleted(runnableNode2);
                                return;
                            }
                            return;
                        case 1:
                            int i4 = c2.d0;
                            xk1.A(c2Var, "this$0");
                            xk1.A(runnableNode2, "$nodeInfo");
                            c2Var.c0 = false;
                            ta1 ta1Var = c2Var.X;
                            if (ta1Var == null) {
                                xk1.C1("progressBarDialog");
                                throw null;
                            }
                            ta1Var.a();
                            KrScriptActionHandler krScriptActionHandler2 = c2Var.Y;
                            if (krScriptActionHandler2 != null) {
                                krScriptActionHandler2.onActionCompleted(runnableNode2);
                                return;
                            }
                            return;
                        default:
                            int i5 = c2.d0;
                            xk1.A(c2Var, "this$0");
                            xk1.A(runnableNode2, "$nodeInfo");
                            KrScriptActionHandler krScriptActionHandler3 = c2Var.Y;
                            if (krScriptActionHandler3 != null) {
                                krScriptActionHandler3.onActionCompleted(runnableNode2);
                                return;
                            }
                            return;
                    }
                }
            });
            return;
        }
        boolean g = xk1.g(runnableNode.getShell(), companion.getShellModeHidden());
        final int i2 = 1;
        if (g) {
            if (this.c0) {
                Toast.makeText(M, m(R.string.kr_hidden_task_running), 0).show();
                return;
            }
            this.c0 = true;
            ta1 ta1Var = this.X;
            if (ta1Var == null) {
                xk1.C1("progressBarDialog");
                throw null;
            }
            ta1.c(ta1Var);
            ju0.c.V(M, str, hashMap, runnableNode, runnable, new Runnable(this) { // from class: a.t1
                public final /* synthetic */ c2 d;

                {
                    this.d = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i22 = i2;
                    RunnableNode runnableNode2 = runnableNode;
                    c2 c2Var = this.d;
                    switch (i22) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            int i3 = c2.d0;
                            xk1.A(c2Var, "this$0");
                            xk1.A(runnableNode2, "$nodeInfo");
                            KrScriptActionHandler krScriptActionHandler = c2Var.Y;
                            if (krScriptActionHandler != null) {
                                krScriptActionHandler.onActionCompleted(runnableNode2);
                                return;
                            }
                            return;
                        case 1:
                            int i4 = c2.d0;
                            xk1.A(c2Var, "this$0");
                            xk1.A(runnableNode2, "$nodeInfo");
                            c2Var.c0 = false;
                            ta1 ta1Var2 = c2Var.X;
                            if (ta1Var2 == null) {
                                xk1.C1("progressBarDialog");
                                throw null;
                            }
                            ta1Var2.a();
                            KrScriptActionHandler krScriptActionHandler2 = c2Var.Y;
                            if (krScriptActionHandler2 != null) {
                                krScriptActionHandler2.onActionCompleted(runnableNode2);
                                return;
                            }
                            return;
                        default:
                            int i5 = c2.d0;
                            xk1.A(c2Var, "this$0");
                            xk1.A(runnableNode2, "$nodeInfo");
                            KrScriptActionHandler krScriptActionHandler3 = c2Var.Y;
                            if (krScriptActionHandler3 != null) {
                                krScriptActionHandler3.onActionCompleted(runnableNode2);
                                return;
                            }
                            return;
                    }
                }
            });
            return;
        }
        final int i3 = 2;
        Runnable runnable2 = new Runnable(this) { // from class: a.t1
            public final /* synthetic */ c2 d;

            {
                this.d = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i22 = i3;
                RunnableNode runnableNode2 = runnableNode;
                c2 c2Var = this.d;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        int i32 = c2.d0;
                        xk1.A(c2Var, "this$0");
                        xk1.A(runnableNode2, "$nodeInfo");
                        KrScriptActionHandler krScriptActionHandler = c2Var.Y;
                        if (krScriptActionHandler != null) {
                            krScriptActionHandler.onActionCompleted(runnableNode2);
                            return;
                        }
                        return;
                    case 1:
                        int i4 = c2.d0;
                        xk1.A(c2Var, "this$0");
                        xk1.A(runnableNode2, "$nodeInfo");
                        c2Var.c0 = false;
                        ta1 ta1Var2 = c2Var.X;
                        if (ta1Var2 == null) {
                            xk1.C1("progressBarDialog");
                            throw null;
                        }
                        ta1Var2.a();
                        KrScriptActionHandler krScriptActionHandler2 = c2Var.Y;
                        if (krScriptActionHandler2 != null) {
                            krScriptActionHandler2.onActionCompleted(runnableNode2);
                            return;
                        }
                        return;
                    default:
                        int i5 = c2.d0;
                        xk1.A(c2Var, "this$0");
                        xk1.A(runnableNode2, "$nodeInfo");
                        KrScriptActionHandler krScriptActionHandler3 = c2Var.Y;
                        if (krScriptActionHandler3 != null) {
                            krScriptActionHandler3.onActionCompleted(runnableNode2);
                            return;
                        }
                        return;
                }
            }
        };
        so1 so1Var = this.a0;
        boolean z = so1Var != null && so1Var.f553a;
        l90.A0.getClass();
        l90 h = mz.h(runnableNode, runnable, runnable2, str, hashMap, z);
        h.V(false);
        oo0 oo0Var = this.u;
        xk1.x(oo0Var);
        h.W(oo0Var, "");
    }

    public final ArrayList V(ActionParamInfo actionParamInfo, RunnableNode runnableNode) {
        String N;
        List list;
        List list2;
        List list3;
        List list4;
        ArrayList arrayList = new ArrayList();
        if (actionParamInfo.getOptionsSh().length() == 0) {
            N = "";
        } else {
            N = q30.N(M(), actionParamInfo.getOptionsSh(), runnableNode);
            xk1.z(N, "executeResultRoot(requir…hellScript, nodeInfoBase)");
        }
        if (xk1.g(N, "error") || xk1.g(N, "null") || N.length() == 0) {
            if (actionParamInfo.getOptions() == null) {
                return null;
            }
            ArrayList<mj1> options = actionParamInfo.getOptions();
            xk1.x(options);
            Iterator<mj1> it = options.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else {
            Pattern compile = Pattern.compile("\n");
            xk1.z(compile, "compile(pattern)");
            am1.u2(0);
            Matcher matcher = compile.matcher(N);
            if (matcher.find()) {
                ArrayList arrayList2 = new ArrayList(10);
                int i = 0;
                do {
                    arrayList2.add(N.subSequence(i, matcher.start()).toString());
                    i = matcher.end();
                } while (matcher.find());
                arrayList2.add(N.subSequence(i, N.length()).toString());
                list = arrayList2;
            } else {
                list = xk1.D0(N.toString());
            }
            boolean isEmpty = list.isEmpty();
            ud0 ud0Var = ud0.c;
            if (!isEmpty) {
                ListIterator listIterator = list.listIterator(list.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        list2 = ww.M2(list, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            }
            list2 = ud0Var;
            for (String str : (String[]) list2.toArray(new String[0])) {
                if (am1.d2(str, "|")) {
                    Pattern compile2 = Pattern.compile("\\|");
                    xk1.z(compile2, "compile(pattern)");
                    am1.u2(0);
                    Matcher matcher2 = compile2.matcher(str);
                    if (matcher2.find()) {
                        ArrayList arrayList3 = new ArrayList(10);
                        int i2 = 0;
                        do {
                            arrayList3.add(str.subSequence(i2, matcher2.start()).toString());
                            i2 = matcher2.end();
                        } while (matcher2.find());
                        arrayList3.add(str.subSequence(i2, str.length()).toString());
                        list3 = arrayList3;
                    } else {
                        list3 = xk1.D0(str.toString());
                    }
                    if (!list3.isEmpty()) {
                        ListIterator listIterator2 = list3.listIterator(list3.size());
                        while (listIterator2.hasPrevious()) {
                            if (((String) listIterator2.previous()).length() != 0) {
                                list4 = ww.M2(list3, listIterator2.nextIndex() + 1);
                                break;
                            }
                        }
                    }
                    list4 = ud0Var;
                    String[] strArr = (String[]) list4.toArray(new String[0]);
                    mj1 mj1Var = new mj1();
                    String str2 = strArr[0];
                    mj1Var.f378a = strArr.length > 0 ? strArr[1] : str2;
                    mj1Var.c = str2;
                    arrayList.add(mj1Var);
                } else {
                    mj1 mj1Var2 = new mj1();
                    mj1Var2.f378a = str;
                    mj1Var2.c = str;
                    arrayList.add(mj1Var2);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00fa, code lost:
    
        if (a.xk1.g(r10, "0") == false) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean W(ClickableNode clickableNode) {
        String str;
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (clickableNode.getTargetSdkVersion() > 0 && i != clickableNode.getTargetSdkVersion()) {
            int i2 = w80.f674a;
            Context M = M();
            String m = m(R.string.kr_sdk_discrepancy);
            xk1.z(m, "getString(R.string.kr_sdk_discrepancy)");
            String m2 = m(R.string.kr_sdk_discrepancy_message);
            xk1.z(m2, "getString(R.string.kr_sdk_discrepancy_message)");
            nv1.G(M, m, dl1.m(new Object[]{Integer.valueOf(clickableNode.getTargetSdkVersion())}, 1, m2, "format(this, *args)"), null);
            return false;
        }
        if (i > clickableNode.getMaxSdkVersion()) {
            int i3 = w80.f674a;
            Context M2 = M();
            String m3 = m(R.string.kr_sdk_overtop);
            xk1.z(m3, "getString(R.string.kr_sdk_overtop)");
            String m4 = m(R.string.kr_sdk_message);
            xk1.z(m4, "getString(R.string.kr_sdk_message)");
            nv1.G(M2, m3, dl1.m(new Object[]{Integer.valueOf(clickableNode.getMinSdkVersion()), Integer.valueOf(clickableNode.getMaxSdkVersion())}, 2, m4, "format(this, *args)"), null);
            return false;
        }
        if (i < clickableNode.getMinSdkVersion()) {
            int i4 = w80.f674a;
            Context M3 = M();
            String m5 = m(R.string.kr_sdk_too_low);
            xk1.z(m5, "getString(R.string.kr_sdk_too_low)");
            String m6 = m(R.string.kr_sdk_message);
            xk1.z(m6, "getString(R.string.kr_sdk_message)");
            nv1.G(M3, m5, dl1.m(new Object[]{Integer.valueOf(clickableNode.getMinSdkVersion()), Integer.valueOf(clickableNode.getMaxSdkVersion())}, 2, m6, "format(this, *args)"), null);
            return false;
        }
        if (clickableNode.getLockShell().length() > 0) {
            str = q30.N(f(), clickableNode.getLockShell(), clickableNode);
            xk1.z(str, "executeResultRoot(contex…lockShell, clickableNode)");
            if (!xk1.g(str, "unlock")) {
                if (!xk1.g(str, "unlocked")) {
                    if (!xk1.g(str, "false")) {
                    }
                }
            }
            z = true;
        } else if (clickableNode.getLocked()) {
            str = "";
        } else {
            str = "";
            z = true;
        }
        if (!z) {
            Context f = f();
            if (str.length() <= 0) {
                str = m(R.string.kr_lock_message);
                xk1.z(str, "{\n                getStr…ck_message)\n            }");
            }
            Toast.makeText(f, str, 1).show();
        }
        return z;
    }

    public final void X(PickerNode pickerNode, Runnable runnable) {
        ActionParamInfo actionParamInfo = new ActionParamInfo();
        actionParamInfo.setOptions(pickerNode.getOptions());
        actionParamInfo.setOptionsSh(pickerNode.getOptionsSh());
        actionParamInfo.setSeparator(pickerNode.getSeparator());
        Handler handler = new Handler();
        ta1 ta1Var = this.X;
        if (ta1Var == null) {
            xk1.C1("progressBarDialog");
            throw null;
        }
        String m = m(R.string.kr_param_options_load);
        xk1.z(m, "getString(R.string.kr_param_options_load)");
        ta1Var.b(m);
        new Thread(new s1(pickerNode, actionParamInfo, this, handler, runnable, 0)).start();
    }

    @Override // a.tm0
    public final View t(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        xk1.A(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.kr_action_list_fragment, viewGroup, false);
    }
}
