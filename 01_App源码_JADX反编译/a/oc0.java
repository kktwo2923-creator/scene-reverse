package a;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class oc0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ pc0 h;
    public final /* synthetic */ dd1 i;
    public final /* synthetic */ cd1 j;
    public final /* synthetic */ ArrayList k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc0(pc0 pc0Var, dd1 dd1Var, cd1 cd1Var, ArrayList arrayList, kz kzVar) {
        super(2, kzVar);
        this.h = pc0Var;
        this.i = dd1Var;
        this.j = cd1Var;
        this.k = arrayList;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new oc0(this.h, this.i, this.j, this.k, kzVar);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0024 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0022 -> B:5:0x0025). Please report as a decompilation issue!!! */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object e(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a.oc0.e(java.lang.Object):java.lang.Object");
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((oc0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
