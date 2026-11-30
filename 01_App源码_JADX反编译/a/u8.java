package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.TreemapView;
import com.omarea.ui.files.BreadcrumbView;
import com.omarea.vtools.activities.ActivityFilesTreemap;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class u8 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ActivityFilesTreemap e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u8(ActivityFilesTreemap activityFilesTreemap, int i) {
        super(1);
        this.d = i;
        this.e = activityFilesTreemap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object] */
    public final void a(String str) {
        br1 br1Var;
        int i = this.d;
        ActivityFilesTreemap activityFilesTreemap = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(str, "path");
                String name = new File(str).getName();
                if (name == null) {
                    name = "";
                }
                activityFilesTreemap.setTitle(name);
                ((BreadcrumbView) activityFilesTreemap.d.a(ActivityFilesTreemap.h[0])).setPath("/".concat(str));
                break;
            default:
                xk1.A(str, "path");
                ex0[] ex0VarArr = ActivityFilesTreemap.h;
                TreemapView p = activityFilesTreemap.p();
                br1 br1Var2 = p.e;
                if (br1Var2 != null) {
                    List w2 = am1.w2(str, new String[]{"/"}, 0, 6);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : w2) {
                        if (((String) obj).length() > 0) {
                            arrayList.add(obj);
                        }
                    }
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = p.f;
                    if (!isEmpty) {
                        int size = arrayList.size();
                        String str2 = br1Var2.f56a;
                        if (size != 1 || !xk1.g(arrayList.get(0), str2)) {
                            if (xk1.g(arrayList.get(0), str2)) {
                                ArrayList arrayList3 = new ArrayList();
                                int size2 = arrayList.size();
                                for (int i2 = 1; i2 < size2; i2++) {
                                    ArrayList arrayList4 = br1Var2.c;
                                    if (arrayList4 == null) {
                                        break;
                                    } else {
                                        Iterator it = arrayList4.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                br1Var = it.next();
                                                if (xk1.g(((br1) br1Var).f56a, arrayList.get(i2))) {
                                                }
                                            } else {
                                                br1Var = 0;
                                            }
                                        }
                                        br1Var2 = br1Var;
                                        if (br1Var2 == null) {
                                            break;
                                        } else {
                                            arrayList3.add(br1Var2);
                                        }
                                    }
                                }
                                arrayList2.clear();
                                arrayList2.addAll(arrayList3);
                                p.i++;
                                wr0 wr0Var = p.A;
                                if (wr0Var != null) {
                                    wr0Var.i(p.getCurrentPath());
                                }
                                p.invalidate();
                                br1 a2 = p.a();
                                if (a2 != null) {
                                    p.b(a2);
                                    break;
                                }
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        arrayList2.clear();
                        p.i++;
                        wr0 wr0Var2 = p.A;
                        if (wr0Var2 != null) {
                            wr0Var2.i(p.getCurrentPath());
                        }
                        p.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a((String) obj);
                break;
            case 1:
                a((String) obj);
                break;
            default:
                br1 br1Var = (br1) obj;
                xk1.A(br1Var, "node");
                Object obj2 = br1Var.e;
                ff1 ff1Var = obj2 instanceof ff1 ? (ff1) obj2 : null;
                if (ff1Var != null) {
                    ActivityFilesTreemap activityFilesTreemap = this.e;
                    new a80(activityFilesTreemap, new wf1(19, activityFilesTreemap), null).e(ff1Var);
                    break;
                }
                break;
        }
        return ur1Var;
    }
}
