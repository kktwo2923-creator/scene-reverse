package a;

import com.omarea.krscript.model.ShellHandlerBase;
import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* loaded from: classes.dex */
public final class b2 extends HashMap {
    public final /* synthetic */ int c = 2;

    public b2() {
        put(20803, "Qualcomm");
        put(5045, "ARM");
        put(4112, "Imagination");
        put(4318, "NVIDIA");
        put(32902, "Intel");
        put(4098, "AMD");
    }

    public b2(String str) {
        put("state", str);
    }

    public b2(boolean z) {
        put("state", z ? "1" : "0");
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        boolean containsKey;
        boolean containsKey2;
        int i = this.c;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (!(obj instanceof String)) {
                    return false;
                }
                String str = (String) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        containsKey = super.containsKey(str);
                        break;
                    default:
                        containsKey = super.containsKey(str);
                        break;
                }
                return containsKey;
            case 1:
                if (!(obj instanceof String)) {
                    return false;
                }
                String str2 = (String) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        containsKey2 = super.containsKey(str2);
                        break;
                    default:
                        containsKey2 = super.containsKey(str2);
                        break;
                }
                return containsKey2;
            default:
                return super.containsKey(obj);
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        boolean containsValue;
        boolean containsValue2;
        int i = this.c;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (!(obj instanceof String)) {
                    return false;
                }
                String str = (String) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        containsValue = super.containsValue(str);
                        break;
                    default:
                        containsValue = super.containsValue(str);
                        break;
                }
                return containsValue;
            case 1:
                if (!(obj instanceof String)) {
                    return false;
                }
                String str2 = (String) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        containsValue2 = super.containsValue(str2);
                        break;
                    default:
                        containsValue2 = super.containsValue(str2);
                        break;
                }
                return containsValue2;
            default:
                return super.containsValue(obj);
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set entrySet() {
        int i = this.c;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                switch (i) {
                }
            case 1:
                switch (i) {
                }
        }
        return super.entrySet();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        String str;
        String str2;
        int i = this.c;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (!(obj instanceof String)) {
                    return null;
                }
                String str3 = (String) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        str = (String) super.get(str3);
                        break;
                    default:
                        str = (String) super.get(str3);
                        break;
                }
                return str;
            case 1:
                if (!(obj instanceof String)) {
                    return null;
                }
                String str4 = (String) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        str2 = (String) super.get(str4);
                        break;
                    default:
                        str2 = (String) super.get(str4);
                        break;
                }
                return str2;
            default:
                return super.get(obj);
        }
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        String str;
        String str2;
        int i = this.c;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (!(obj instanceof String)) {
                    return obj2;
                }
                String str3 = (String) obj;
                String str4 = (String) obj2;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        str = (String) super.getOrDefault(str3, str4);
                        break;
                    default:
                        str = (String) super.getOrDefault(str3, str4);
                        break;
                }
                return str;
            case 1:
                if (!(obj instanceof String)) {
                    return obj2;
                }
                String str5 = (String) obj;
                String str6 = (String) obj2;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        str2 = (String) super.getOrDefault(str5, str6);
                        break;
                    default:
                        str2 = (String) super.getOrDefault(str5, str6);
                        break;
                }
                return str2;
            default:
                return super.getOrDefault(obj, obj2);
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set keySet() {
        int i = this.c;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                switch (i) {
                }
            case 1:
                switch (i) {
                }
        }
        return super.keySet();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        String str;
        String str2;
        int i = this.c;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (!(obj instanceof String)) {
                    return null;
                }
                String str3 = (String) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        str = (String) super.remove(str3);
                        break;
                    default:
                        str = (String) super.remove(str3);
                        break;
                }
                return str;
            case 1:
                if (!(obj instanceof String)) {
                    return null;
                }
                String str4 = (String) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        str2 = (String) super.remove(str4);
                        break;
                    default:
                        str2 = (String) super.remove(str4);
                        break;
                }
                return str2;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        boolean remove;
        boolean remove2;
        int i = this.c;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (!(obj instanceof String) || !(obj2 instanceof String)) {
                    return false;
                }
                String str = (String) obj;
                String str2 = (String) obj2;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        remove = super.remove(str, str2);
                        break;
                    default:
                        remove = super.remove(str, str2);
                        break;
                }
                return remove;
            case 1:
                if (!(obj instanceof String) || !(obj2 instanceof String)) {
                    return false;
                }
                String str3 = (String) obj;
                String str4 = (String) obj2;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        remove2 = super.remove(str3, str4);
                        break;
                    default:
                        remove2 = super.remove(str3, str4);
                        break;
                }
                return remove2;
            default:
                return super.remove(obj, obj2);
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        int i = this.c;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                switch (i) {
                }
            case 1:
                switch (i) {
                }
        }
        return super.size();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection values() {
        int i = this.c;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                switch (i) {
                }
            case 1:
                switch (i) {
                }
        }
        return super.values();
    }
}
