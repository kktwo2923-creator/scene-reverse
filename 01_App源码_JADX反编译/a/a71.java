package a;

import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.omarea.krscript.model.ActionParamInfo;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class a71 implements m50 {

    /* renamed from: a, reason: collision with root package name */
    public final ActionParamInfo f16a;
    public final xm0 b;
    public final boolean c;
    public TextView d;
    public TextView e;
    public ArrayList f;

    public a71(ActionParamInfo actionParamInfo, xm0 xm0Var) {
        View decorView;
        xk1.A(xm0Var, "context");
        this.f16a = actionParamInfo;
        this.b = xm0Var;
        Window window = xm0Var.getWindow();
        Integer valueOf = (window == null || (decorView = window.getDecorView()) == null) ? null : Integer.valueOf(decorView.getSystemUiVisibility());
        this.c = valueOf != null && (valueOf.intValue() & 8192) == 0;
    }

    public final void a() {
        Object obj;
        int i;
        Object obj2;
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            xk1.C1("packages");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((wh) it.next()).setSelected(false);
        }
        TextView textView = this.d;
        if (textView == null) {
            xk1.C1("valueView");
            throw null;
        }
        CharSequence text = textView.getText();
        ActionParamInfo actionParamInfo = this.f16a;
        if (actionParamInfo.getMultiple()) {
            xk1.z(text, "currentValue");
            for (String str : am1.w2(text, new String[]{actionParamInfo.getSeparator()}, 0, 6)) {
                ArrayList arrayList2 = this.f;
                if (arrayList2 == null) {
                    xk1.C1("packages");
                    throw null;
                }
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj2 = it2.next();
                        if (xk1.g(((wh) obj2).getPackageName(), str)) {
                            break;
                        }
                    } else {
                        obj2 = null;
                        break;
                    }
                }
                wh whVar = (wh) obj2;
                if (whVar != null) {
                    whVar.setSelected(true);
                }
            }
        } else {
            ArrayList arrayList3 = this.f;
            if (arrayList3 == null) {
                xk1.C1("packages");
                throw null;
            }
            Iterator it3 = arrayList3.iterator();
            while (true) {
                if (it3.hasNext()) {
                    obj = it3.next();
                    if (xk1.g(((wh) obj).getPackageName(), text)) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            wh whVar2 = (wh) obj;
            if (whVar2 != null) {
                ArrayList arrayList4 = this.f;
                if (arrayList4 == null) {
                    xk1.C1("packages");
                    throw null;
                }
                i = arrayList4.indexOf(whVar2);
            } else {
                i = -1;
            }
            if (i > -1) {
                ArrayList arrayList5 = this.f;
                if (arrayList5 == null) {
                    xk1.C1("packages");
                    throw null;
                }
                ((wh) arrayList5.get(i)).setSelected(true);
            }
        }
        ArrayList arrayList6 = this.f;
        if (arrayList6 == null) {
            xk1.C1("packages");
            throw null;
        }
        new p50(this.c, arrayList6, actionParamInfo.getMultiple(), this).W(this.b.getSupportFragmentManager(), "app-chooser");
    }

    @Override // a.m50
    public final void b(ArrayList arrayList) {
        ActionParamInfo actionParamInfo = this.f16a;
        if (actionParamInfo.getMultiple()) {
            ArrayList arrayList2 = new ArrayList(sq.Y1(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((wh) it.next()).getPackageName());
            }
            String B2 = ww.B2(arrayList2, actionParamInfo.getSeparator(), null, null, null, 62);
            ArrayList arrayList3 = new ArrayList(sq.Y1(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((wh) it2.next()).getAppName());
            }
            String B22 = ww.B2(arrayList3, "，", null, null, null, 62);
            TextView textView = this.d;
            if (textView == null) {
                xk1.C1("valueView");
                throw null;
            }
            textView.setText(B2);
            TextView textView2 = this.e;
            if (textView2 != null) {
                textView2.setText(B22);
                return;
            } else {
                xk1.C1("nameView");
                throw null;
            }
        }
        wh whVar = (wh) ww.y2(arrayList);
        if (whVar == null) {
            TextView textView3 = this.d;
            if (textView3 == null) {
                xk1.C1("valueView");
                throw null;
            }
            textView3.setText("");
            TextView textView4 = this.e;
            if (textView4 != null) {
                textView4.setText("");
                return;
            } else {
                xk1.C1("nameView");
                throw null;
            }
        }
        TextView textView5 = this.d;
        if (textView5 == null) {
            xk1.C1("valueView");
            throw null;
        }
        textView5.setText(whVar.getPackageName());
        TextView textView6 = this.e;
        if (textView6 != null) {
            textView6.setText(whVar.getAppName());
        } else {
            xk1.C1("nameView");
            throw null;
        }
    }
}
