package a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.omarea.vtools.AccessibilitySceneMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class r0 extends om1 implements as0 {
    public final /* synthetic */ AccessibilitySceneMode g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(AccessibilitySceneMode accessibilitySceneMode, kz kzVar) {
        super(2, kzVar);
        this.g = accessibilitySceneMode;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new r0(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        AccessibilitySceneMode accessibilitySceneMode = this.g;
        Context applicationContext = accessibilitySceneMode.getApplicationContext();
        xk1.z(applicationContext, "applicationContext");
        ArrayList c = new n1(applicationContext, 6).c();
        accessibilitySceneMode.e = c;
        c.add("com.oplus.pscanvas");
        ArrayList arrayList = accessibilitySceneMode.j;
        Context applicationContext2 = accessibilitySceneMode.getApplicationContext();
        xk1.z(applicationContext2, "applicationContext");
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.addCategory("android.intent.category.HOME");
        List<ResolveInfo> queryIntentActivities = applicationContext2.getPackageManager().queryIntentActivities(intent, 0);
        xk1.z(queryIntentActivities, "context.packageManager.q…ivities(resolveIntent, 0)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<ResolveInfo> it = queryIntentActivities.iterator();
        while (it.hasNext()) {
            String str = it.next().activityInfo.packageName;
            if (!xk1.g("com.android.settings", str)) {
                arrayList2.add(str);
            }
        }
        arrayList.addAll(arrayList2);
        accessibilitySceneMode.j.addAll(accessibilitySceneMode.e);
        f30 f30Var = f30.f142a;
        if (f30.r()) {
            f30.P(true);
            a41.c.V();
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        r0 r0Var = (r0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        r0Var.e(ur1Var);
        return ur1Var;
    }
}
