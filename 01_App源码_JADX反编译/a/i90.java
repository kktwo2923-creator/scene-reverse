package a;

/* loaded from: classes.dex */
public final class i90 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ j90 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i90(j90 j90Var, kz kzVar) {
        super(2, kzVar);
        this.h = j90Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new i90(this.h, kzVar);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0034 -> B:5:0x0037). Please report as a decompilation issue!!! */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object e(java.lang.Object r6) {
        /*
            r5 = this;
            a.m00 r0 = a.m00.c
            int r1 = r5.g
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Le
            a.xk1.B1(r6)
            r6 = r5
            goto L37
        Le:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L16:
            a.xk1.B1(r6)
            r6 = r5
        L1a:
            a.j90 r1 = r6.h
            boolean r3 = r1.l
            if (r3 != 0) goto L2c
            java.lang.StringBuffer r1 = r1.j
            int r1 = r1.length()
            if (r1 <= 0) goto L29
            goto L2c
        L29:
            a.ur1 r6 = a.ur1.f627a
            return r6
        L2c:
            r6.g = r2
            r3 = 16
            java.lang.Object r1 = a.q30.I(r3, r6)
            if (r1 != r0) goto L37
            return r0
        L37:
            int r1 = a.j90.m
            a.j90 r1 = r6.h
            r1.a()
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: a.i90.e(java.lang.Object):java.lang.Object");
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((i90) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
