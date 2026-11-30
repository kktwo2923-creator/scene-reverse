package a;

import android.content.Intent;
import androidx.activity.ComponentActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class qf extends pf {
    @Override // a.pf
    public final Intent a(ComponentActivity componentActivity, Object obj) {
        String[] strArr = (String[]) obj;
        xk1.A(componentActivity, "context");
        xk1.A(strArr, "input");
        Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
        xk1.z(putExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
        return putExtra;
    }

    @Override // a.pf
    public final of b(ComponentActivity componentActivity, Object obj) {
        String[] strArr = (String[]) obj;
        xk1.A(componentActivity, "context");
        xk1.A(strArr, "input");
        if (strArr.length == 0) {
            return new of(vd0.c);
        }
        for (String str : strArr) {
            if (gz.a(componentActivity, str) != 0) {
                return null;
            }
        }
        int G0 = xk1.G0(strArr.length);
        if (G0 < 16) {
            G0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(G0);
        for (String str2 : strArr) {
            linkedHashMap.put(str2, Boolean.TRUE);
        }
        return new of(linkedHashMap);
    }

    @Override // a.pf
    public final Object c(Intent intent, int i) {
        vd0 vd0Var = vd0.c;
        if (i != -1 || intent == null) {
            return vd0Var;
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            return vd0Var;
        }
        ArrayList arrayList = new ArrayList(intArrayExtra.length);
        for (int i2 : intArrayExtra) {
            arrayList.add(Boolean.valueOf(i2 == 0));
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str : stringArrayExtra) {
            if (str != null) {
                arrayList2.add(str);
            }
        }
        Iterator it = arrayList2.iterator();
        Iterator it2 = arrayList.iterator();
        ArrayList arrayList3 = new ArrayList(Math.min(sq.Y1(arrayList2, 10), sq.Y1(arrayList, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList3.add(new y61(it.next(), it2.next()));
        }
        return sq.o2(arrayList3);
    }
}
