package a;

import android.content.res.Resources;

/* loaded from: classes.dex */
public final class tg1 extends Resources {

    /* renamed from: a, reason: collision with root package name */
    public final Resources f585a;
    public final fe1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tg1(Resources resources, fe1 fe1Var) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        xk1.A(fe1Var, "override");
        this.f585a = resources;
        this.b = fe1Var;
    }

    @Override // android.content.res.Resources
    public final String getString(int i) {
        Resources resources = this.f585a;
        String resourceEntryName = resources.getResourceEntryName(i);
        xk1.z(resourceEntryName, "original.getResourceEntryName(id)");
        String str = (String) this.b.b.get(resourceEntryName);
        if (str != null) {
            return str;
        }
        String string = resources.getString(i);
        xk1.z(string, "original.getString(id)");
        return string;
    }

    @Override // android.content.res.Resources
    public final String[] getStringArray(int i) {
        Resources resources = this.f585a;
        String resourceEntryName = resources.getResourceEntryName(i);
        xk1.z(resourceEntryName, "original.getResourceEntryName(id)");
        String[] strArr = (String[]) this.b.c.get(resourceEntryName);
        if (strArr != null) {
            return strArr;
        }
        String[] stringArray = resources.getStringArray(i);
        xk1.z(stringArray, "original.getStringArray(id)");
        return stringArray;
    }
}
