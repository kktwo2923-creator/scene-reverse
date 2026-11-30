package a;

import android.util.Log;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class up1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f625a;
    public final String b;

    public up1(int i) {
        this.f625a = i;
        if (i == 1) {
            this.b = "/sys/module/lowmemorykiller/parameters/minfree";
        } else if (i != 2) {
            this.b = "yyyy-MM-dd";
        } else {
            this.b = "JSONHelper";
        }
    }

    public up1(String str) {
        this.f625a = 3;
        this.b = str;
    }

    public static boolean b(Object obj) {
        return obj instanceof jw0 ? jw0.c.equals(obj) : obj == null;
    }

    public static boolean c(Class cls) {
        return (cls != null && (Boolean.TYPE.isAssignableFrom(cls) || Boolean.class.isAssignableFrom(cls))) || (cls != null && (Byte.TYPE.isAssignableFrom(cls) || Short.TYPE.isAssignableFrom(cls) || Integer.TYPE.isAssignableFrom(cls) || Long.TYPE.isAssignableFrom(cls) || Float.TYPE.isAssignableFrom(cls) || Double.TYPE.isAssignableFrom(cls) || Number.class.isAssignableFrom(cls))) || (cls != null && (String.class.isAssignableFrom(cls) || Character.TYPE.isAssignableFrom(cls) || Character.class.isAssignableFrom(cls)));
    }

    public static boolean d(long j) {
        Date date = new Date(j);
        Date date2 = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        return simpleDateFormat.format(date).equals(simpleDateFormat.format(date2));
    }

    public static Object e(Class cls) {
        if (cls == null) {
            return null;
        }
        if (!cls.isInterface()) {
            try {
                return cls.newInstance();
            } catch (Exception unused) {
                throw new iw0("unknown class type: " + cls);
            }
        }
        if (cls.equals(Map.class)) {
            return new HashMap();
        }
        if (cls.equals(List.class)) {
            return new ArrayList();
        }
        if (cls.equals(Set.class)) {
            return new HashSet();
        }
        throw new iw0("unknown interface: " + cls);
    }

    public static Object f(jw0 jw0Var, Class cls) {
        Object e;
        if (cls == null || b(jw0Var) || (e = e(cls)) == null) {
            return null;
        }
        if (Map.class.isAssignableFrom(cls)) {
            try {
                Iterator j = jw0Var.j();
                Map map = (Map) e;
                while (j.hasNext()) {
                    String str = (String) j.next();
                    map.put(str, jw0Var.a(str));
                }
            } catch (iw0 e2) {
                e2.printStackTrace();
            }
        } else {
            Method[] declaredMethods = cls.getDeclaredMethods();
            for (Field field : cls.getDeclaredFields()) {
                String name = field.getName();
                String str2 = (name == null || "".equals(name)) ? null : "set" + name.substring(0, 1).toUpperCase() + name.substring(1);
                int length = declaredMethods.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    if (str2.equals(declaredMethods[i].getName())) {
                        try {
                            h(e, cls.getMethod(str2, field.getType()), field, jw0Var);
                            break;
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    } else {
                        i++;
                    }
                }
            }
        }
        return e;
    }

    public static void g(Object obj, Method method, String str, Object obj2) {
        if (obj2 != null) {
            try {
                if (!"".equals(obj2)) {
                    if ("String".equals(str)) {
                        method.invoke(obj, obj2.toString());
                    } else if ("Date".equals(str)) {
                        method.invoke(obj, new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA).parse(obj2.toString()));
                    } else {
                        if (!"Integer".equals(str) && !"int".equals(str)) {
                            if ("Long".equalsIgnoreCase(str)) {
                                method.invoke(obj, Long.valueOf(Long.parseLong(obj2.toString())));
                            } else if ("Double".equalsIgnoreCase(str)) {
                                method.invoke(obj, Double.valueOf(Double.parseDouble(obj2.toString())));
                            } else if ("Boolean".equalsIgnoreCase(str)) {
                                method.invoke(obj, Boolean.valueOf(Boolean.parseBoolean(obj2.toString())));
                            } else {
                                method.invoke(obj, obj2);
                                Log.e("JSONHelper", "JSONHelper>>>>setFiedlValue -> not supper type".concat(str));
                            }
                        }
                        method.invoke(obj, Integer.valueOf(Integer.parseInt(obj2.toString())));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x011a, code lost:
    
        if (java.util.List.class.isAssignableFrom(r1) == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0017 A[Catch: Exception -> 0x0058, TryCatch #1 {Exception -> 0x0058, blocks: (B:99:0x000b, B:6:0x0017, B:9:0x0027, B:12:0x002e, B:15:0x003d, B:18:0x004c, B:20:0x0049, B:27:0x004f, B:32:0x005f, B:34:0x0065, B:36:0x006d, B:38:0x0075, B:40:0x0078, B:41:0x007e, B:45:0x008c, B:48:0x0093, B:49:0x009a, B:52:0x00a2, B:55:0x00b2, B:57:0x00af, B:60:0x00b5, B:64:0x00be, B:66:0x00c4, B:68:0x00cc, B:72:0x00d6, B:74:0x00dc, B:77:0x00e3, B:80:0x00ea, B:83:0x00f3, B:85:0x00fd, B:86:0x0100, B:88:0x0106, B:92:0x0114, B:96:0x011d, B:97:0x0124), top: B:98:0x000b, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void h(Object obj, Method method, Field field, jw0 jw0Var) {
        boolean z;
        Type[] actualTypeArguments;
        String name = field.getName();
        Class<?> type = field.getType();
        int i = 0;
        if (type != null) {
            try {
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (type.isArray()) {
                z = true;
                r4 = null;
                Object[] objArr = null;
                r4 = null;
                r4 = null;
                Collection collection = null;
                if (!z) {
                    Class<?> componentType = type.getComponentType();
                    hw0 l = jw0Var.l(name);
                    if (b(l)) {
                        return;
                    }
                    if (componentType != null && !b(l)) {
                        int size = l.f227a.size();
                        objArr = (Object[]) Array.newInstance(componentType, size);
                        while (i < size) {
                            try {
                                objArr[i] = f(l.c(i), componentType);
                            } catch (iw0 e2) {
                                e2.printStackTrace();
                            }
                            i++;
                        }
                    }
                    g(obj, method, type.getSimpleName(), objArr);
                    return;
                }
                if (type != null && Collection.class.isAssignableFrom(type)) {
                    Type genericType = field.getGenericType();
                    Class cls = (!(genericType instanceof ParameterizedType) || (actualTypeArguments = ((ParameterizedType) genericType).getActualTypeArguments()) == null || actualTypeArguments.length <= 0) ? null : (Class) actualTypeArguments[0];
                    hw0 l2 = jw0Var.l(name);
                    if (b(l2)) {
                        return;
                    }
                    if (type != null && cls != null && !b(l2)) {
                        collection = (Collection) e(type);
                        while (i < l2.f227a.size()) {
                            try {
                                collection.add(f(l2.c(i), cls));
                            } catch (iw0 e3) {
                                e3.printStackTrace();
                            }
                            i++;
                        }
                    }
                    g(obj, method, type.getSimpleName(), collection);
                    return;
                }
                if (c(type)) {
                    Object obj2 = jw0Var.f295a.get(name);
                    if (obj2 != null) {
                        g(obj, method, type.getSimpleName(), obj2);
                        return;
                    }
                    return;
                }
                if (type != null && !c(type) && !type.isArray() && !Collection.class.isAssignableFrom(type) && !Map.class.isAssignableFrom(type)) {
                    Object obj3 = jw0Var.f295a.get(name);
                    jw0 jw0Var2 = obj3 instanceof jw0 ? (jw0) obj3 : null;
                    if (b(jw0Var2)) {
                        return;
                    }
                    g(obj, method, type.getSimpleName(), f(jw0Var2, type));
                    return;
                }
                throw new Exception("unknow type!");
                e.printStackTrace();
            }
        }
        z = false;
        objArr = null;
        Object[] objArr2 = null;
        collection = null;
        collection = null;
        Collection collection2 = null;
        if (!z) {
        }
        e.printStackTrace();
    }

    public final void a(long j) {
        float f = j > 8589934592L ? 2.0f : j > 6442450944L ? 1.5f : (j <= 4294967296L && j <= 3221225472L) ? j > 2147483648L ? 0.7f : j > 1073741824 ? 0.5f : j > 1073741824 ? 0.25f : 0.2f : 1.0f;
        lx0 lx0Var = lx0.f363a;
        lx0.l(this.b, ((int) (10240 * f)) + "," + ((int) (16384 * f)) + "," + ((int) (18432 * f)) + "," + ((int) (20480 * f)) + "," + ((int) (30720 * f)) + "," + ((int) (33280 * f)));
        lx0.l("/sys/module/lowmemorykiller/parameters/enable_adaptive_lmk", "0");
    }

    public final String toString() {
        switch (this.f625a) {
            case 3:
                return "<" + this.b + '>';
            default:
                return super.toString();
        }
    }
}
