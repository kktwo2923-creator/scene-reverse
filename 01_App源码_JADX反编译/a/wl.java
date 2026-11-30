package a;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class wl implements b1 {
    public final /* synthetic */ int c;
    public int d;
    public Object e;

    public wl(int i) {
        this.c = i;
        if (i != 6) {
            return;
        }
        this.d = 1;
        this.e = new ArrayList();
    }

    public wl(int i, pl0[] pl0VarArr) {
        this.c = 1;
        this.d = i;
        this.e = pl0VarArr;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public wl(Context context) {
        this(context, xl.l(context, 0));
        this.c = 0;
    }

    public wl(Context context, int i) {
        this.c = 0;
        this.e = new sl(new ContextThemeWrapper(context, xl.l(context, i)));
        this.d = i;
    }

    public wl(BottomSheetBehavior bottomSheetBehavior, int i) {
        this.c = 4;
        this.e = bottomSheetBehavior;
        this.d = i;
    }

    public wl(String str) {
        this.c = 5;
        if (str != null && str.startsWith("\ufeff")) {
            str = str.substring(1);
        }
        this.e = str;
    }

    public final xl a() {
        xl xlVar = new xl(((sl) this.e).f549a, this.d);
        sl slVar = (sl) this.e;
        View view = slVar.e;
        vl vlVar = xlVar.g;
        int i = 0;
        if (view != null) {
            vlVar.o = view;
        } else {
            CharSequence charSequence = slVar.d;
            if (charSequence != null) {
                vlVar.d = charSequence;
                TextView textView = vlVar.m;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = slVar.c;
            if (drawable != null) {
                vlVar.k = drawable;
                vlVar.j = 0;
                ImageView imageView = vlVar.l;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    vlVar.l.setImageDrawable(drawable);
                }
            }
        }
        if (slVar.g != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) slVar.b.inflate(vlVar.s, (ViewGroup) null);
            int i2 = slVar.i ? vlVar.t : vlVar.u;
            ListAdapter listAdapter = slVar.g;
            if (listAdapter == null) {
                listAdapter = new ul(slVar.f549a, i2, R.id.text1, null);
            }
            vlVar.p = listAdapter;
            vlVar.q = slVar.j;
            if (slVar.h != null) {
                alertController$RecycleListView.setOnItemClickListener(new rl(slVar, i, vlVar));
            }
            if (slVar.i) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            vlVar.e = alertController$RecycleListView;
        }
        ((sl) this.e).getClass();
        xlVar.setCancelable(true);
        ((sl) this.e).getClass();
        xlVar.setCanceledOnTouchOutside(true);
        ((sl) this.e).getClass();
        xlVar.setOnCancelListener(null);
        ((sl) this.e).getClass();
        xlVar.setOnDismissListener(null);
        DialogInterface.OnKeyListener onKeyListener = ((sl) this.e).f;
        if (onKeyListener != null) {
            xlVar.setOnKeyListener(onKeyListener);
        }
        return xlVar;
    }

    public final int b() {
        while (this.d < ((String) this.e).length()) {
            String str = (String) this.e;
            int i = this.d;
            this.d = i + 1;
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                if (charAt == '#') {
                    e();
                } else {
                    if (charAt != '/' || this.d == ((String) this.e).length()) {
                        return charAt;
                    }
                    char charAt2 = ((String) this.e).charAt(this.d);
                    if (charAt2 == '*') {
                        int i2 = this.d + 1;
                        this.d = i2;
                        int indexOf = ((String) this.e).indexOf("*/", i2);
                        if (indexOf == -1) {
                            throw f("Unterminated comment");
                        }
                        this.d = indexOf + 2;
                    } else {
                        if (charAt2 != '/') {
                            return charAt;
                        }
                        this.d++;
                        e();
                    }
                }
            }
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x01c9, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v41, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.lang.Integer] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c() {
        String str;
        String substring;
        int b = b();
        if (b == -1) {
            throw f("End of input");
        }
        StringBuilder sb = null;
        int i = 16;
        if (b == 34 || b == 39) {
            char c = (char) b;
            int i2 = this.d;
            while (this.d < ((String) this.e).length()) {
                String str2 = (String) this.e;
                int i3 = this.d;
                this.d = i3 + 1;
                char charAt = str2.charAt(i3);
                if (charAt == c) {
                    if (sb == null) {
                        return ((String) this.e).substring(i2, this.d - 1);
                    }
                    sb.append((CharSequence) this.e, i2, this.d - 1);
                    return sb.toString();
                }
                if (charAt == '\\') {
                    if (this.d == ((String) this.e).length()) {
                        throw f("Unterminated escape sequence");
                    }
                    if (sb == null) {
                        sb = new StringBuilder();
                    }
                    sb.append((CharSequence) this.e, i2, this.d - 1);
                    String str3 = (String) this.e;
                    int i4 = this.d;
                    this.d = i4 + 1;
                    char charAt2 = str3.charAt(i4);
                    if (charAt2 == 'b') {
                        charAt2 = '\b';
                    } else if (charAt2 == 'f') {
                        charAt2 = '\f';
                    } else if (charAt2 == 'n') {
                        charAt2 = '\n';
                    } else if (charAt2 == 'r') {
                        charAt2 = '\r';
                    } else if (charAt2 == 't') {
                        charAt2 = '\t';
                    } else if (charAt2 == 'u') {
                        if (this.d + 4 > ((String) this.e).length()) {
                            throw f("Unterminated escape sequence");
                        }
                        String str4 = (String) this.e;
                        int i5 = this.d;
                        String substring2 = str4.substring(i5, i5 + 4);
                        this.d += 4;
                        try {
                            charAt2 = (char) Integer.parseInt(substring2, 16);
                        } catch (NumberFormatException unused) {
                            throw f("Invalid escape sequence: " + substring2);
                        }
                    }
                    sb.append(charAt2);
                    i2 = this.d;
                }
            }
            throw f("Unterminated string");
        }
        if (b != 91) {
            if (b == 123) {
                jw0 jw0Var = new jw0();
                int b2 = b();
                if (b2 != 125) {
                    if (b2 != -1) {
                        this.d--;
                    }
                    while (true) {
                        Object c2 = c();
                        if (!(c2 instanceof String)) {
                            if (c2 == null) {
                                throw f("Names cannot be null");
                            }
                            throw f("Names must be strings, but " + c2 + " is of type " + c2.getClass().getName());
                        }
                        int b3 = b();
                        if (b3 != 58 && b3 != 61) {
                            throw f("Expected ':' after " + c2);
                        }
                        if (this.d < ((String) this.e).length() && ((String) this.e).charAt(this.d) == '>') {
                            this.d++;
                        }
                        jw0Var.o(c(), (String) c2);
                        int b4 = b();
                        if (b4 != 44 && b4 != 59) {
                            if (b4 != 125) {
                                throw f("Unterminated object");
                            }
                        }
                    }
                }
                return jw0Var;
            }
            int i6 = this.d - 1;
            this.d = i6;
            while (this.d < ((String) this.e).length()) {
                char charAt3 = ((String) this.e).charAt(this.d);
                if (charAt3 == '\r' || charAt3 == '\n' || "{}[]/\\:,=;# \t\f".indexOf(charAt3) != -1) {
                    str = ((String) this.e).substring(i6, this.d);
                    break;
                }
                this.d++;
            }
            str = ((String) this.e).substring(i6);
            if (str.length() == 0) {
                throw f("Expected literal value");
            }
            if ("null".equalsIgnoreCase(str)) {
                return jw0.c;
            }
            if ("true".equalsIgnoreCase(str)) {
                return Boolean.TRUE;
            }
            if ("false".equalsIgnoreCase(str)) {
                return Boolean.FALSE;
            }
            if (str.indexOf(46) == -1) {
                if (str.startsWith("0x") || str.startsWith("0X")) {
                    substring = str.substring(2);
                } else if (!str.startsWith("0") || str.length() <= 1) {
                    substring = str;
                    i = 10;
                } else {
                    substring = str.substring(1);
                    i = 8;
                }
                try {
                    long parseLong = Long.parseLong(substring, i);
                    str = (parseLong > 2147483647L || parseLong < -2147483648L) ? Long.valueOf(parseLong) : Integer.valueOf((int) parseLong);
                    return str;
                } catch (NumberFormatException unused2) {
                }
            }
            try {
                return Double.valueOf(str);
            } catch (NumberFormatException unused3) {
                return str;
            }
        }
        hw0 hw0Var = new hw0();
        boolean z = false;
        while (true) {
            int b5 = b();
            if (b5 == -1) {
                throw f("Unterminated array");
            }
            if (b5 == 44 || b5 == 59) {
                hw0Var.e(null);
            } else if (b5 != 93) {
                this.d--;
                hw0Var.e(c());
                int b6 = b();
                if (b6 != 44 && b6 != 59) {
                    if (b6 != 93) {
                        throw f("Unterminated array");
                    }
                }
            } else if (z) {
                hw0Var.e(null);
            }
            z = true;
        }
    }

    @Override // a.b1
    public final boolean d(View view) {
        ((BottomSheetBehavior) this.e).A(this.d);
        return true;
    }

    public final void e() {
        while (this.d < ((String) this.e).length()) {
            char charAt = ((String) this.e).charAt(this.d);
            if (charAt == '\r' || charAt == '\n') {
                this.d++;
                return;
            }
            this.d++;
        }
    }

    public final iw0 f(String str) {
        return new iw0(str + this);
    }

    public final String toString() {
        switch (this.c) {
            case 5:
                return " at character " + this.d + " of " + ((String) this.e);
            default:
                return super.toString();
        }
    }
}
