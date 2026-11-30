package a;

import android.widget.TextView;
import android.widget.Toast;
import com.omarea.krscript.model.PickerNode;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.fps.CpuLoadsView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFpsSession;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class a2 implements x80 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ a2(Object obj, Object obj2, Object obj3, int i) {
        this.c = i;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
    }

    @Override // a.x80
    public final void a(ArrayList arrayList, boolean[] zArr) {
        String str;
        int i = this.c;
        int i2 = 0;
        Object obj = this.f;
        Object obj2 = this.d;
        Object obj3 = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                PickerNode pickerNode = (PickerNode) obj2;
                if (!pickerNode.getMultiple()) {
                    if (arrayList.size() <= 0) {
                        c2 c2Var = (c2) obj3;
                        Toast.makeText(c2Var.f(), c2Var.m(R.string.picker_select_none), 0).show();
                        break;
                    } else {
                        c2 c2Var2 = (c2) obj3;
                        if (arrayList.size() > 0) {
                            str = ((mj1) arrayList.get(0)).c;
                        } else {
                            str = "";
                        }
                        String str2 = str;
                        Runnable runnable = (Runnable) obj;
                        int i3 = c2.d0;
                        c2Var2.getClass();
                        String setState = pickerNode.getSetState();
                        if (setState != null) {
                            c2Var2.U(pickerNode, setState, runnable, new b2(str2));
                            break;
                        }
                    }
                } else {
                    c2 c2Var3 = (c2) obj3;
                    ArrayList arrayList2 = new ArrayList(sq.Y1(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((mj1) it.next()).c);
                    }
                    String B2 = ww.B2(arrayList2, pickerNode.getSeparator(), null, null, null, 62);
                    Runnable runnable2 = (Runnable) obj;
                    int i4 = c2.d0;
                    c2Var3.getClass();
                    String setState2 = pickerNode.getSetState();
                    if (setState2 != null) {
                        c2Var3.U(pickerNode, setState2, runnable2, new b2(B2));
                        break;
                    }
                }
                break;
            case 1:
                o71 o71Var = (o71) obj2;
                int length = zArr.length;
                while (true) {
                    if (i2 >= length) {
                        i2 = -1;
                    } else if (true != zArr[i2]) {
                        i2++;
                    }
                }
                o71Var.e = i2;
                o71Var.a((TextView) obj3, (TextView) obj);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = (ArrayList) obj3;
                int length2 = zArr.length;
                int i5 = 0;
                while (i2 < length2) {
                    int i6 = i5 + 1;
                    if (!zArr[i2]) {
                        String str3 = ((mj1) arrayList4.get(i5)).c;
                        xk1.x(str3);
                        arrayList3.add(Integer.valueOf(Integer.parseInt(str3)));
                    }
                    i2++;
                    i5 = i6;
                }
                ex0[] ex0VarArr = ActivityFpsSession.R0;
                CpuLoadsView w = ((ActivityFpsSession) obj2).w();
                ArrayList arrayList5 = (ArrayList) obj;
                arrayList5.clear();
                arrayList5.addAll(arrayList3);
                if (w.g >= 1) {
                    q30.K0(q30.b(za0.f763a), null, new c10(w, null), 3);
                    break;
                }
                break;
            case 3:
                if (!arrayList.isEmpty()) {
                    String str4 = ((String[]) obj)[((ArrayList) obj2).indexOf(ww.w2(arrayList))];
                    xk1.z(str4, "values.get(this)");
                    ((p60) obj3).b(str4);
                    break;
                }
                break;
            default:
                if (!arrayList.isEmpty()) {
                    ed1 ed1Var = new ed1();
                    ArrayList arrayList6 = (ArrayList) obj3;
                    int length3 = zArr.length;
                    int i7 = 0;
                    while (i2 < length3) {
                        int i8 = i7 + 1;
                        if (zArr[i2]) {
                            ed1Var.c = arrayList6.get(i7);
                        }
                        i2++;
                        i7 = i8;
                    }
                    new ql((p5) obj2, new iq0((String) obj, ed1Var)).P();
                    break;
                }
                break;
        }
    }
}
