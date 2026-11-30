package a;

import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;

/* loaded from: classes.dex */
public final class sc0 extends ux0 {
    public volatile kd0 e;
    public volatile hm1 f;

    public final void E() {
        try {
            ((xc0) this.d).f.a(new rc0(this));
        } catch (Throwable th) {
            ((xc0) this.d).d(th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0050 A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:103:0x0013, B:106:0x0018, B:108:0x001c, B:110:0x0029, B:9:0x003f, B:11:0x0049, B:13:0x004c, B:15:0x0050, B:17:0x0060, B:19:0x0063, B:23:0x0070, B:26:0x0078, B:31:0x009e, B:56:0x00ac, B:60:0x00b8, B:61:0x00c2, B:43:0x00d8, B:46:0x00df, B:34:0x00e4, B:36:0x00ef, B:67:0x00f6, B:69:0x00fa, B:71:0x0100, B:73:0x0104, B:77:0x010e, B:80:0x011a, B:81:0x011f, B:83:0x0134, B:6:0x0034), top: B:102:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011a A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:103:0x0013, B:106:0x0018, B:108:0x001c, B:110:0x0029, B:9:0x003f, B:11:0x0049, B:13:0x004c, B:15:0x0050, B:17:0x0060, B:19:0x0063, B:23:0x0070, B:26:0x0078, B:31:0x009e, B:56:0x00ac, B:60:0x00b8, B:61:0x00c2, B:43:0x00d8, B:46:0x00df, B:34:0x00e4, B:36:0x00ef, B:67:0x00f6, B:69:0x00fa, B:71:0x0100, B:73:0x0104, B:77:0x010e, B:80:0x011a, B:81:0x011f, B:83:0x0134, B:6:0x0034), top: B:102:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0134 A[Catch: all -> 0x002f, TRY_LEAVE, TryCatch #0 {all -> 0x002f, blocks: (B:103:0x0013, B:106:0x0018, B:108:0x001c, B:110:0x0029, B:9:0x003f, B:11:0x0049, B:13:0x004c, B:15:0x0050, B:17:0x0060, B:19:0x0063, B:23:0x0070, B:26:0x0078, B:31:0x009e, B:56:0x00ac, B:60:0x00b8, B:61:0x00c2, B:43:0x00d8, B:46:0x00df, B:34:0x00e4, B:36:0x00ef, B:67:0x00f6, B:69:0x00fa, B:71:0x0100, B:73:0x0104, B:77:0x010e, B:80:0x011a, B:81:0x011f, B:83:0x0134, B:6:0x0034), top: B:102:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence F(CharSequence charSequence, int i, int i2, boolean z) {
        yr1 yr1Var;
        jd0 jd0Var;
        int codePointAt;
        yr1 yr1Var2;
        int i3;
        int a2;
        qr1[] qr1VarArr;
        kd0 kd0Var = this.e;
        kd0Var.getClass();
        boolean z2 = charSequence instanceof hl1;
        if (z2) {
            ((hl1) charSequence).a();
        }
        if (!z2) {
            try {
                if (!(charSequence instanceof Spannable)) {
                    yr1Var = (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i + (-1), i2 + 1, qr1.class) > i2) ? null : new yr1(charSequence);
                    if (yr1Var != null && (qr1VarArr = (qr1[]) yr1Var.d.getSpans(i, i2, qr1.class)) != null && qr1VarArr.length > 0) {
                        for (qr1 qr1Var : qr1VarArr) {
                            int spanStart = yr1Var.d.getSpanStart(qr1Var);
                            int spanEnd = yr1Var.d.getSpanEnd(qr1Var);
                            if (spanStart != i2) {
                                yr1Var.removeSpan(qr1Var);
                            }
                            i = Math.min(spanStart, i);
                            i2 = Math.max(spanEnd, i2);
                        }
                    }
                    if (i != i2 && i < charSequence.length()) {
                        jd0Var = new jd0((v31) ((hm1) kd0Var.c).e, kd0Var.f310a, (int[]) kd0Var.e);
                        codePointAt = Character.codePointAt(charSequence, i);
                        int i4 = 0;
                        yr1Var2 = yr1Var;
                        loop1: while (true) {
                            i3 = i;
                            while (i < i2 && i4 < Integer.MAX_VALUE) {
                                a2 = jd0Var.a(codePointAt);
                                if (a2 != 1) {
                                    i3 += Character.charCount(Character.codePointAt(charSequence, i3));
                                    if (i3 < i2) {
                                        codePointAt = Character.codePointAt(charSequence, i3);
                                    }
                                    i = i3;
                                } else if (a2 == 2) {
                                    i += Character.charCount(codePointAt);
                                    if (i < i2) {
                                        codePointAt = Character.codePointAt(charSequence, i);
                                    }
                                } else if (a2 == 3) {
                                    if (z || !kd0Var.e(charSequence, i3, i, jd0Var.d.b)) {
                                        if (yr1Var2 == null) {
                                            yr1Var2 = new yr1((Spannable) new SpannableString(charSequence));
                                        }
                                        id0 id0Var = jd0Var.d.b;
                                        ((fc0) kd0Var.b).getClass();
                                        yr1Var2.setSpan(new qr1(id0Var), i3, i, 33);
                                        i4++;
                                    }
                                }
                            }
                        }
                        if (jd0Var.f278a == 2 && jd0Var.c.b != null && ((jd0Var.f > 1 || jd0Var.c()) && i4 < Integer.MAX_VALUE && (z || !kd0Var.e(charSequence, i3, i, jd0Var.c.b)))) {
                            if (yr1Var2 == null) {
                                yr1Var2 = new yr1(charSequence);
                            }
                            id0 id0Var2 = jd0Var.c.b;
                            ((fc0) kd0Var.b).getClass();
                            yr1Var2.setSpan(new qr1(id0Var2), i3, i, 33);
                        }
                        if (yr1Var2 != null) {
                            if (!z2) {
                                return charSequence;
                            }
                            return charSequence;
                        }
                        Spannable spannable = yr1Var2.d;
                        if (z2) {
                            ((hl1) charSequence).b();
                        }
                        return spannable;
                    }
                    return charSequence;
                }
            } finally {
                if (z2) {
                    ((hl1) charSequence).b();
                }
            }
        }
        yr1Var = new yr1((Spannable) charSequence);
        if (yr1Var != null) {
            while (r6 < r5) {
            }
        }
        if (i != i2) {
            jd0Var = new jd0((v31) ((hm1) kd0Var.c).e, kd0Var.f310a, (int[]) kd0Var.e);
            codePointAt = Character.codePointAt(charSequence, i);
            int i42 = 0;
            yr1Var2 = yr1Var;
            loop1: while (true) {
                i3 = i;
                while (i < i2) {
                    a2 = jd0Var.a(codePointAt);
                    if (a2 != 1) {
                    }
                }
            }
            if (jd0Var.f278a == 2) {
                if (yr1Var2 == null) {
                }
                id0 id0Var22 = jd0Var.c.b;
                ((fc0) kd0Var.b).getClass();
                yr1Var2.setSpan(new qr1(id0Var22), i3, i, 33);
            }
            if (yr1Var2 != null) {
            }
        }
        return charSequence;
    }

    public final void G(EditorInfo editorInfo) {
        Bundle bundle = editorInfo.extras;
        t31 t31Var = (t31) this.f.c;
        int a2 = t31Var.a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", a2 != 0 ? t31Var.b.getInt(a2 + t31Var.f416a) : 0);
        Bundle bundle2 = editorInfo.extras;
        ((xc0) this.d).getClass();
        bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
