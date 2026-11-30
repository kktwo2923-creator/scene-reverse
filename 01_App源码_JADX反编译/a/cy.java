package a;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import android.util.Xml;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class cy {

    /* renamed from: a, reason: collision with root package name */
    public int f92a;
    public int b;
    public float c;
    public String d;
    public boolean e;
    public int f;

    public cy(cy cyVar, Object obj) {
        cyVar.getClass();
        this.f92a = cyVar.f92a;
        b(obj);
    }

    public static void a(Context context, XmlResourceParser xmlResourceParser, HashMap hashMap) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), eb1.c);
        int indexCount = obtainStyledAttributes.getIndexCount();
        String str = null;
        int i = 0;
        Object obj = null;
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 0) {
                str = obtainStyledAttributes.getString(index);
                if (str != null && str.length() > 0) {
                    str = Character.toUpperCase(str.charAt(0)) + str.substring(1);
                }
            } else if (index == 1) {
                obj = Boolean.valueOf(obtainStyledAttributes.getBoolean(index, false));
                i = 6;
            } else {
                int i3 = 3;
                if (index == 3) {
                    obj = Integer.valueOf(obtainStyledAttributes.getColor(index, 0));
                } else {
                    i3 = 4;
                    if (index == 2) {
                        obj = Integer.valueOf(obtainStyledAttributes.getColor(index, 0));
                    } else {
                        if (index == 7) {
                            obj = Float.valueOf(TypedValue.applyDimension(1, obtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                        } else if (index == 4) {
                            obj = Float.valueOf(obtainStyledAttributes.getDimension(index, 0.0f));
                        } else {
                            i3 = 5;
                            if (index == 5) {
                                obj = Float.valueOf(obtainStyledAttributes.getFloat(index, Float.NaN));
                                i = 2;
                            } else if (index == 6) {
                                obj = Integer.valueOf(obtainStyledAttributes.getInteger(index, -1));
                                i = 1;
                            } else if (index == 8) {
                                obj = obtainStyledAttributes.getString(index);
                            }
                        }
                        i = 7;
                    }
                }
                i = i3;
            }
        }
        if (str != null && obj != null) {
            cy cyVar = new cy();
            cyVar.f92a = i;
            cyVar.b(obj);
            hashMap.put(str, cyVar);
        }
        obtainStyledAttributes.recycle();
    }

    public final void b(Object obj) {
        switch (dl1.C(this.f92a)) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                this.b = ((Integer) obj).intValue();
                break;
            case 1:
                this.c = ((Float) obj).floatValue();
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
            case 3:
                this.f = ((Integer) obj).intValue();
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                this.d = (String) obj;
                break;
            case 5:
                this.e = ((Boolean) obj).booleanValue();
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                this.c = ((Float) obj).floatValue();
                break;
        }
    }
}
