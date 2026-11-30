// sub_3479f0 at 0x3479f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3479f0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_347c4c:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x2 = 0x2a;
    *(uint64_t*)0x6e5868 = x2;
    *(uint64_t*)0x6e5870 = xzr;
    w3 = *(uint64_t*)0x6e55b0;
    if (((w3 >> 0) & 1) == 0) {
        x3 = 1;
        x4 += 0x868;
        while (true) {
            __asm("ldaxr x27, [x4]");
            if (x27 != xzr) {
                break;
            } else {
                __asm("stlxr w27, x3, [x4]");
                if (x27 == 0) break;
                continue;
            }
            break;
        }
        __asm("cset x5, eq");
    } else {
        x3 = 1;
        x4 += 0x868;
        x27 = xzr;
        __asm("casal x27, x3, [x4]");
        __asm("cset x5, eq");
    }
    if (((w5 >> 0) & 1) != 0) {
label_347c38:
        sub_365130("", 12);
        goto label_347c4c;
    }
    x5 = *(uint64_t*)0x6e5870;
    if (x5 != 0) {
label_347c28:
        sub_365130("", 12);
        goto label_347c38;
    }
    *(uint64_t*)0x6e5870 = x2;
    w5 = *(uint64_t*)0x6e55b0;
    if (((w5 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr x27, [x4]");
            if (x27 != x2) {
                break;
            } else {
                __asm("stlxr w27, x3, [x4]");
                if (x27 == 0) break;
                continue;
            }
            break;
        }
        __asm("cset x5, eq");
    } else {
        x27 = x2;
        __asm("casal x27, x3, [x4]");
        __asm("cset x5, eq");
    }
    if (((w5 >> 0) & 1) == 0) {
label_347c18:
        sub_365130("", 12);
        goto label_347c28;
    }
    x2 = *(uint64_t*)0x6e5870;
    if (x2 != 0x2a) {
label_347c08:
        sub_365130("", 12);
        goto label_347c18;
    }
    x2 = *(uint64_t*)0x6e5868;
    if (x2 != 1) {
        goto label_347c08;
    }
    x2 = *(void*)(x4);
    if (x2 != 1) {
label_347bf8:
        sub_365130("", 13);
        goto label_347c08;
    }
    x2 = 0x10000000001;
    *(void*)(x4) = x2;
    x3 = *(void*)(x4);
    if (x3 != x2) {
label_347be8:
        sub_365130("", 14);
        goto label_347bf8;
    }
    w2 = *(uint64_t*)0x6e55b0;
    if (((w2 >> 0) & 1) == 0) {
        x2 = 0x10000000001;
        while (true) {
            __asm("ldaxr x3, [x4]");
            x3 += x2;
            __asm("stlxr w27, x3, [x4]");
            if (x27 == 0) break;
        }
    } else {
        x2 = 0x10000000001;
        __asm("ldaddal x2, x3, [x4]");
        x3 += x2;
    }
    x2 = 0x20000000002;
    if (x3 != x2) {
label_347bd8:
        sub_365130("", 13);
        goto label_347be8;
    }
    x3 = *(void*)(x4);
    if (x3 != x2) {
label_347bc8:
        sub_365130("", 13);
        goto label_347bd8;
    }
    w3 = *(uint64_t*)0x6e55b0;
    if (((w3 >> 0) & 1) == 0) {
        x3 = 0x30000000003;
        while (true) {
            __asm("ldaxr x5, [x4]");
            __asm("stlxr w27, x3, [x4]");
            if (x27 == 0) break;
        }
    } else {
        x3 = 0x30000000003;
        __asm("swpal x3, x5, [x4]");
    }
    if (x5 != x2) {
label_347bb8:
        sub_365130("", 13);
        goto label_347bc8;
    }
    x2 = *(void*)(x4);
    if (x2 != x3) {
        sub_365130("", 13);
        goto label_347bb8;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

