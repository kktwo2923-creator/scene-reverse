package a;

import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class l71 implements x80 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ l71(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.c = i;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
    }

    @Override // a.x80
    public final void a(ArrayList arrayList, boolean[] zArr) {
        int i = this.c;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                pn pnVar = (pn) obj4;
                int length = zArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    ((boolean[]) pnVar.d)[i3] = zArr[i2];
                    i2++;
                    i3++;
                }
                pnVar.j((TextView) obj3, (TextView) obj2, (TextView) obj);
                break;
            default:
                ed1 ed1Var = (ed1) obj4;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj5 : (ArrayList) obj3) {
                    if (arrayList.contains((mj1) obj5)) {
                        arrayList2.add(obj5);
                    }
                }
                ArrayList arrayList3 = new ArrayList(sq.Y1(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    String str = ((mj1) it.next()).c;
                    xk1.x(str);
                    arrayList3.add(str);
                }
                ed1Var.c = arrayList3;
                fq fqVar = Scene.e;
                nv1.P((String) obj2, ww.B2(arrayList3, ",", null, null, null, 62));
                ((Runnable) obj).run();
                break;
        }
    }
}
