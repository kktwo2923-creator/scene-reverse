package a;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.krscript.model.NodeInfoBase;
import com.omarea.krscript.model.PickerNode;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.model.ExchangeResponse;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAppRetrieve;
import com.omarea.vtools.activities.ActivityChargeControl;
import com.omarea.vtools.activities.ActivityStartSplash;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Timer;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final /* synthetic */ class w1 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ w1(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.c = i;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View decorView;
        int i;
        int i2;
        int i3 = this.c;
        Integer num = null;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (i3) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                c2 c2Var = (c2) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                PickerNode pickerNode = (PickerNode) obj2;
                Runnable runnable = (Runnable) obj;
                int i4 = c2.d0;
                xk1.A(c2Var, "this$0");
                xk1.A(pickerNode, "$item");
                xk1.A(runnable, "$onCompleted");
                ta1 ta1Var = c2Var.X;
                if (ta1Var == null) {
                    xk1.C1("progressBarDialog");
                    throw null;
                }
                ta1Var.a();
                if (arrayList == null) {
                    Toast.makeText(c2Var.f(), c2Var.m(R.string.picker_not_item), 0).show();
                    return;
                }
                Window window = c2Var.L().getWindow();
                if (window != null && (decorView = window.getDecorView()) != null) {
                    num = Integer.valueOf(decorView.getSystemUiVisibility());
                }
                new a90(num != null && (num.intValue() & 8192) == 0, arrayList, pickerNode.getMultiple(), new a2(pickerNode, c2Var, runnable, r7), 7).W(c2Var.L().getSupportFragmentManager(), "picker-item-chooser");
                return;
            case 1:
                Handler handler = (Handler) obj4;
                cz0 cz0Var = (cz0) obj3;
                NodeInfoBase nodeInfoBase = (NodeInfoBase) obj2;
                pn pnVar = (pn) obj;
                xk1.A(handler, "$handler");
                xk1.A(cz0Var, "$node");
                xk1.A(nodeInfoBase, "$item");
                xk1.A(pnVar, "this$0");
                handler.post(new yc0(cz0Var, nodeInfoBase, pnVar, 2));
                return;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ((View) obj4).setBackground((Drawable) obj3);
                ((v80) obj2).a();
                fq fqVar = Scene.e;
                nv1.Y("OK ^_^", 0);
                Runnable runnable2 = (Runnable) ((hm1) obj).e;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 3:
                ActivityAppRetrieve activityAppRetrieve = (ActivityAppRetrieve) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj;
                ex0[] ex0VarArr = ActivityAppRetrieve.k;
                xk1.A(activityAppRetrieve, "this$0");
                xk1.A(arrayList2, "$fail");
                xk1.A(arrayList4, "$items");
                ta1 ta1Var2 = activityAppRetrieve.g;
                if (ta1Var2 == null) {
                    xk1.C1("progressBarDialog");
                    throw null;
                }
                ta1Var2.a();
                activityAppRetrieve.setResult(-1);
                if (arrayList2.size() <= 0) {
                    activityAppRetrieve.s();
                    return;
                }
                StringBuilder sb = new StringBuilder();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    sb.append(((AppInfo) it.next()).getAppName());
                    sb.append("\n");
                }
                int i5 = w80.f674a;
                String string = activityAppRetrieve.getString(R.string.apps_retrieve_fail);
                xk1.z(string, "getString(R.string.apps_retrieve_fail)");
                nv1.G(activityAppRetrieve, string, wk1.f(sb.toString(), "\n\n", activityAppRetrieve.getString(R.string.apps_retrieve_fail)), null);
                if (arrayList3.size() != arrayList4.size()) {
                    activityAppRetrieve.s();
                    return;
                }
                return;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                cd1 cd1Var = (cd1) obj4;
                Button button = (Button) obj3;
                Timer timer = (Timer) obj2;
                ActivityStartSplash activityStartSplash = (ActivityStartSplash) obj;
                int i6 = x5.h;
                xk1.A(cd1Var, "$timeout");
                xk1.A(timer, "$timer");
                xk1.A(activityStartSplash, "this$0");
                try {
                    int i7 = cd1Var.c;
                    if (i7 > 0) {
                        int i8 = i7 - 1;
                        cd1Var.c = i8;
                        button.setText(i8 + "s");
                    } else {
                        timer.cancel();
                        button.setText(activityStartSplash.getString(R.string.agree));
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 5:
                EditText editText = (EditText) obj4;
                EditText editText2 = (EditText) obj3;
                EditText editText3 = (EditText) obj2;
                k50 k50Var = (k50) obj;
                xk1.A(editText, "$dpiInput");
                xk1.A(editText2, "$widthInput");
                xk1.A(editText3, "$heightInput");
                xk1.A(k50Var, "this$0");
                Editable text = editText.getText();
                xk1.z(text, "dpiInput.text");
                int parseInt = text.length() > 0 ? Integer.parseInt(editText.getText().toString()) : 0;
                Editable text2 = editText2.getText();
                xk1.z(text2, "widthInput.text");
                int parseInt2 = text2.length() > 0 ? Integer.parseInt(editText2.getText().toString()) : 0;
                Editable text3 = editText3.getText();
                xk1.z(text3, "heightInput.text");
                r7 = text3.length() > 0 ? Integer.parseInt(editText3.getText().toString()) : 0;
                StringBuilder sb2 = new StringBuilder();
                if (parseInt2 >= 320 && r7 >= 480) {
                    sb2.append("wm size " + parseInt2 + "x" + r7);
                    sb2.append("\n");
                }
                if (parseInt >= 96) {
                    sb2.append("wm density " + parseInt);
                    sb2.append("\n");
                }
                if (sb2.length() > 0) {
                    String sb3 = sb2.toString();
                    xk1.z(sb3, "cmd.toString()");
                    f30 f30Var = f30.f142a;
                    f30.m(sb3);
                }
                Handler handler2 = new Handler(Looper.getMainLooper());
                handler2.postDelayed(new zb(k50Var, 7, handler2), 2000L);
                return;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                c70 c70Var = (c70) obj4;
                try {
                    c70.a(c70Var, (u80) obj3, (String) obj2, (ExchangeResponse) obj);
                    return;
                } catch (Exception e) {
                    fq fqVar2 = Scene.e;
                    nv1.Y(c70Var.f70a.getString(R.string.user_exchange_unknown_error) + " " + e.getMessage(), 0);
                    return;
                }
            case 7:
                int i9 = w80.f674a;
                ((ed1) obj4).c = nv1.K(((a80) obj3).f17a, null);
                ((zc1) obj2).c = true;
                ((lr0) obj).b();
                return;
            default:
                TextView textView = (TextView) obj4;
                cd1 cd1Var2 = (cd1) obj3;
                w90 w90Var = (w90) obj2;
                ed1 ed1Var = (ed1) obj;
                xk1.A(cd1Var2, "$current");
                xk1.A(w90Var, "$dialogRequest");
                xk1.A(ed1Var, "$alertDialog");
                String obj5 = textView.getText().toString();
                if (!xk1.g(obj5, String.valueOf(cd1Var2.c))) {
                    Pattern compile = Pattern.compile("^[-0-9]{1,10}");
                    xk1.z(compile, "compile(pattern)");
                    xk1.A(obj5, "input");
                    if (compile.matcher(obj5).matches()) {
                        try {
                            int parseInt3 = Integer.parseInt(textView.getText().toString());
                            u5 u5Var = (u5) w90Var;
                            int i10 = u5Var.f606a;
                            switch (i10) {
                                case ShellHandlerBase.EVENT_START /* 0 */:
                                    i = u5Var.b;
                                    break;
                                default:
                                    i = u5Var.b;
                                    break;
                            }
                            if (parseInt3 >= i) {
                                switch (i10) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        i2 = u5Var.c;
                                        break;
                                    default:
                                        i2 = u5Var.c;
                                        break;
                                }
                                if (parseInt3 <= i2) {
                                    cd1Var2.c = parseInt3;
                                }
                            }
                        } catch (Exception unused2) {
                        }
                    }
                }
                if (!xk1.g(obj5, String.valueOf(cd1Var2.c))) {
                    textView.setText(String.valueOf(cd1Var2.c));
                    return;
                }
                int i11 = cd1Var2.c;
                u5 u5Var2 = (u5) w90Var;
                int i12 = u5Var2.f606a;
                ActivityChargeControl activityChargeControl = u5Var2.e;
                switch (i12) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        activityChargeControl.G.getClass();
                        lx0 lx0Var = lx0.f363a;
                        lx0.l("/sys/class/power_supply/bms/charge_full", String.valueOf(i11 * 1000));
                        activityChargeControl.t();
                        break;
                    default:
                        activityChargeControl.G.getClass();
                        lx0 lx0Var2 = lx0.f363a;
                        lx0.i("/sys/class/power_supply/battery/capacity", String.valueOf(i11));
                        lx0.i("/sys/class/power_supply/maxfg/capacity", String.valueOf(i11));
                        activityChargeControl.t();
                        break;
                }
                u80 u80Var = (u80) ed1Var.c;
                if (u80Var != null) {
                    u80Var.a();
                    return;
                }
                return;
        }
    }
}
