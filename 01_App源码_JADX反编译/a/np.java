package a;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class np extends om1 implements as0 {
    public final /* synthetic */ String g;
    public final /* synthetic */ pp h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public np(pp ppVar, String str, kz kzVar) {
        super(2, kzVar);
        this.g = str;
        this.h = ppVar;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new np(this.h, this.g, kzVar);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:(2:2|3)|(8:5|(1:7)|8|9|10|(1:17)|14|15)|22|8|9|10|(1:12)|17|14|15) */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        r5 = r0.X1(r1);
     */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        String str;
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        CharSequence charSequence;
        ApplicationInfo applicationInfo2;
        pp ppVar = this.h;
        String str2 = this.g;
        xk1.B1(obj);
        try {
            try {
                packageInfo = ppVar.Y1().getPackageInfo(str2, 0);
                applicationInfo = packageInfo.applicationInfo;
            } catch (Exception unused) {
                str = str2;
            }
            if (applicationInfo != null) {
                charSequence = applicationInfo.loadLabel(ppVar.Y1());
                if (charSequence == null) {
                }
                StringBuilder sb = new StringBuilder();
                sb.append((Object) charSequence);
                str = sb.toString();
                applicationInfo2 = packageInfo.applicationInfo;
                if (applicationInfo2 != null || (r5 = applicationInfo2.loadIcon(ppVar.Y1())) == null) {
                    Drawable X1 = ppVar.X1(str2);
                }
                return new lp(X1, str);
            }
            charSequence = str2;
            StringBuilder sb2 = new StringBuilder();
            sb2.append((Object) charSequence);
            str = sb2.toString();
            applicationInfo2 = packageInfo.applicationInfo;
            if (applicationInfo2 != null) {
            }
            Drawable X12 = ppVar.X1(str2);
            return new lp(X12, str);
        } finally {
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((np) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
