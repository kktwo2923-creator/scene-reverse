package a;

import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.omarea.vtools.AccessibilitySceneMode;

/* loaded from: classes.dex */
public final class t0 extends om1 implements as0 {
    public final /* synthetic */ AccessibilityWindowInfo g;
    public final /* synthetic */ long h;
    public final /* synthetic */ AccessibilitySceneMode i;
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(AccessibilityWindowInfo accessibilityWindowInfo, long j, AccessibilitySceneMode accessibilitySceneMode, int i, kz kzVar) {
        super(2, kzVar);
        this.g = accessibilityWindowInfo;
        this.h = j;
        this.i = accessibilitySceneMode;
        this.j = i;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new t0(this.g, this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        CharSequence packageName;
        AccessibilitySceneMode accessibilitySceneMode = this.i;
        xk1.B1(obj);
        CharSequence charSequence = null;
        try {
            AccessibilityNodeInfo root = this.g.getRoot();
            if (root != null && (packageName = root.getPackageName()) != null) {
                accessibilitySceneMode.u.put(new Integer(this.j), packageName.toString());
                charSequence = packageName;
            }
        } catch (Exception unused) {
        }
        if (AccessibilitySceneMode.C == this.h && charSequence != null) {
            accessibilitySceneMode.c(charSequence.toString());
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        t0 t0Var = (t0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        t0Var.e(ur1Var);
        return ur1Var;
    }
}
