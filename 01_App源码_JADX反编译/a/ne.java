package a;

import com.omarea.vtools.activities.ActivityPowerBench;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class ne extends tx0 implements lr0 {
    public final /* synthetic */ cd1 d;
    public final /* synthetic */ cd1 e;
    public final /* synthetic */ ActivityPowerBench f;
    public final /* synthetic */ ArrayList g;
    public final /* synthetic */ HashSet h;
    public final /* synthetic */ int[] i;
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne(cd1 cd1Var, cd1 cd1Var2, ActivityPowerBench activityPowerBench, ArrayList arrayList, HashSet hashSet, int[] iArr, int i) {
        super(0);
        this.d = cd1Var;
        this.e = cd1Var2;
        this.f = activityPowerBench;
        this.g = arrayList;
        this.h = hashSet;
        this.i = iArr;
        this.j = i;
    }

    @Override // a.lr0
    public final Object b() {
        int[] iArr;
        int i;
        Integer valueOf;
        cd1 cd1Var = this.d;
        int i2 = cd1Var.c;
        while (i2 <= cd1Var.c) {
            cd1 cd1Var2 = this.e;
            int i3 = cd1Var2.c;
            ActivityPowerBench activityPowerBench = this.f;
            if (i3 > ((Number) activityPowerBench.M.a()).intValue()) {
                break;
            }
            ArrayList arrayList = this.g;
            xk1.z(arrayList, "clusters");
            Iterator it = ww.T2(arrayList).iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                iArr = this.i;
                i = 0;
                if (!hasNext) {
                    break;
                }
                av0 av0Var = (av0) it.next();
                if (this.h.contains(Integer.valueOf(av0Var.f31a))) {
                    activityPowerBench.F.getClass();
                    int i4 = av0Var.f31a;
                    String[] c = rt.c(i4);
                    xk1.z(c, "cpuUtil.getAvailableFrequencies(cluster.index)");
                    ArrayList arrayList2 = new ArrayList(c.length);
                    int length = c.length;
                    while (i < length) {
                        String str = c[i];
                        xk1.z(str, "it");
                        arrayList2.add(Integer.valueOf(Integer.parseInt(str)));
                        i++;
                    }
                    List L2 = ww.L2(arrayList2, new vz(26));
                    iArr[i4] = ((Number) ww.D2(L2)).intValue();
                    Iterator it2 = L2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        int intValue = ((Number) it2.next()).intValue();
                        if (intValue >= cd1Var2.c && intValue <= this.j) {
                            iArr[i4] = intValue;
                            break;
                        }
                    }
                }
            }
            xk1.A(iArr, "<this>");
            int i5 = 0;
            for (int i6 : iArr) {
                i5 += i6;
            }
            int i7 = cd1Var2.c;
            if (iArr.length == 0) {
                valueOf = null;
            } else {
                int i8 = iArr[0];
                pv0 it3 = new qv0(1, iArr.length - 1, 1).iterator();
                while (it3.e) {
                    int i9 = iArr[it3.b()];
                    if (i8 > i9) {
                        i8 = i9;
                    }
                }
                valueOf = Integer.valueOf(i8);
            }
            if (valueOf != null) {
                i = valueOf.intValue();
            }
            cd1Var2.c = Math.max(i7, i) + 100000;
            i2 = i5;
        }
        cd1Var.c = i2;
        return ur1.f627a;
    }
}
