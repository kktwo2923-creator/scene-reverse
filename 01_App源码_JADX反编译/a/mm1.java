package a;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class mm1 extends MenuInflater {
    public static final Class[] e;
    public static final Class[] f;

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f383a;
    public final Object[] b;
    public final Context c;
    public Object d;

    static {
        Class[] clsArr = {Context.class};
        e = clsArr;
        f = clsArr;
    }

    public mm1(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.f383a = objArr;
        this.b = objArr;
    }

    public static Object a(Context context) {
        return (!(context instanceof Activity) && (context instanceof ContextWrapper)) ? a(((ContextWrapper) context).getBaseContext()) : context;
    }

    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) {
        int i;
        ColorStateList colorStateList;
        lm1 lm1Var = new lm1(this, menu);
        int eventType = xmlResourceParser.getEventType();
        while (true) {
            i = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
            } else {
                eventType = xmlResourceParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != i) {
                if (eventType == 3) {
                    String name2 = xmlResourceParser.getName();
                    if (z2 && name2.equals(str)) {
                        z2 = false;
                        str = null;
                        eventType = xmlResourceParser.next();
                        i = 2;
                        z = z;
                        z2 = z2;
                    } else if (name2.equals("group")) {
                        lm1Var.b = 0;
                        lm1Var.c = 0;
                        lm1Var.d = 0;
                        lm1Var.e = 0;
                        lm1Var.f = true;
                        lm1Var.g = true;
                    } else if (name2.equals("item")) {
                        if (!lm1Var.h) {
                            x21 x21Var = lm1Var.z;
                            if (x21Var == null || !x21Var.f698a.hasSubMenu()) {
                                lm1Var.h = true;
                                lm1Var.b(lm1Var.f352a.add(lm1Var.b, lm1Var.i, lm1Var.j, lm1Var.k));
                            } else {
                                lm1Var.h = true;
                                lm1Var.b(lm1Var.f352a.addSubMenu(lm1Var.b, lm1Var.i, lm1Var.j, lm1Var.k).getItem());
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z = true;
                    }
                }
                z = z;
            } else {
                if (!z2) {
                    String name3 = xmlResourceParser.getName();
                    boolean equals = name3.equals("group");
                    mm1 mm1Var = lm1Var.E;
                    if (equals) {
                        TypedArray obtainStyledAttributes = mm1Var.c.obtainStyledAttributes(attributeSet, mb1.p);
                        lm1Var.b = obtainStyledAttributes.getResourceId(1, 0);
                        lm1Var.c = obtainStyledAttributes.getInt(3, 0);
                        lm1Var.d = obtainStyledAttributes.getInt(4, 0);
                        lm1Var.e = obtainStyledAttributes.getInt(5, 0);
                        lm1Var.f = obtainStyledAttributes.getBoolean(2, true);
                        lm1Var.g = obtainStyledAttributes.getBoolean(0, true);
                        obtainStyledAttributes.recycle();
                    } else {
                        if (name3.equals("item")) {
                            Context context = mm1Var.c;
                            ql qlVar = new ql(context, context.obtainStyledAttributes(attributeSet, mb1.q));
                            lm1Var.i = qlVar.x(2, 0);
                            lm1Var.j = (qlVar.o(5, lm1Var.c) & (-65536)) | (qlVar.o(6, lm1Var.d) & 65535);
                            lm1Var.k = qlVar.A(7);
                            lm1Var.l = qlVar.A(8);
                            lm1Var.m = qlVar.x(0, 0);
                            String z3 = qlVar.z(9);
                            lm1Var.n = z3 == null ? (char) 0 : z3.charAt(0);
                            lm1Var.o = qlVar.o(16, 4096);
                            String z4 = qlVar.z(10);
                            lm1Var.p = z4 == null ? (char) 0 : z4.charAt(0);
                            lm1Var.q = qlVar.o(20, 4096);
                            if (qlVar.C(11)) {
                                lm1Var.r = qlVar.h(11, false) ? 1 : 0;
                            } else {
                                lm1Var.r = lm1Var.e;
                            }
                            lm1Var.s = qlVar.h(3, false);
                            lm1Var.t = qlVar.h(4, lm1Var.f);
                            lm1Var.u = qlVar.h(1, lm1Var.g);
                            lm1Var.v = qlVar.o(21, -1);
                            lm1Var.y = qlVar.z(12);
                            lm1Var.w = qlVar.x(13, 0);
                            lm1Var.x = qlVar.z(15);
                            String z5 = qlVar.z(14);
                            boolean z6 = z5 != null;
                            if (z6 && lm1Var.w == 0 && lm1Var.x == null) {
                                lm1Var.z = (x21) lm1Var.a(z5, f, mm1Var.b);
                            } else {
                                if (z6) {
                                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                                }
                                lm1Var.z = null;
                            }
                            lm1Var.A = qlVar.A(17);
                            lm1Var.B = qlVar.A(22);
                            if (qlVar.C(19)) {
                                lm1Var.D = mb0.b(qlVar.o(19, -1), lm1Var.D);
                                colorStateList = null;
                            } else {
                                colorStateList = null;
                                lm1Var.D = null;
                            }
                            if (qlVar.C(18)) {
                                lm1Var.C = qlVar.i(18);
                            } else {
                                lm1Var.C = colorStateList;
                            }
                            qlVar.K();
                            lm1Var.h = false;
                        } else if (name3.equals("menu")) {
                            lm1Var.h = true;
                            SubMenu addSubMenu = lm1Var.f352a.addSubMenu(lm1Var.b, lm1Var.i, lm1Var.j, lm1Var.k);
                            lm1Var.b(addSubMenu.getItem());
                            b(xmlResourceParser, attributeSet, addSubMenu);
                        } else {
                            str = name3;
                            z2 = true;
                        }
                        eventType = xmlResourceParser.next();
                        i = 2;
                        z = z;
                        z2 = z2;
                    }
                }
                z = z;
            }
            eventType = xmlResourceParser.next();
            i = 2;
            z = z;
            z2 = z2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof jm1)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = this.c.getResources().getLayout(i);
                    b(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
                    xmlResourceParser.close();
                } catch (IOException e2) {
                    throw new InflateException("Error inflating menu XML", e2);
                }
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}
