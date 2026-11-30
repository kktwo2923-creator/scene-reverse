// sub_321470 at 0x321470, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_321470()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_321500:
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            x1 = stack_10;
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    while (true) {
label_321488:
        x27 = *(void*)(x0);
        x2 = x0 + 0xf0;
        x3 = *(void*)(x2);
        if (((w3 >> 31) & 1) != 0) {
            goto label_3214ec;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    w4 = w3;
    __asm("sxtw x5, w1");
    x4 |= (x5 << 32);
    w5 = *(uint64_t*)0x6e65b0;
    if (((w5 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr x27, [x2]");
            if (x27 != x3) {
                break;
            } else {
                __asm("stlxr w27, x4, [x2]");
                if (x27 == 0) break;
                continue;
            }
            break;
        }
        __asm("cset x5, eq");
    } else {
        x27 = x3;
        __asm("casal x27, x4, [x2]");
        __asm("cset x5, eq");
    }
    if (((w5 >> 0) & 1) == 0) {
        goto label_321488;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_3214ec:
    sub_365130("", 0x1a);
    goto label_321500;
}

