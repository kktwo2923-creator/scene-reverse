// sub_30f860 at 0x30f860, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30f860()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_30f9b4:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_30f898:
    stack_38 = x0;
    stack_1e = w3;
    stack_24 = w4;
    x5 = *(void*)(x0 + 0x38);
    __asm("rbit x5, x5");
    __asm("clz x5, x5");
    while (true) {
        if (x5 != 0x40) {
            goto label_30f91c;
        } else {
            x2 += 0x40;
            x5 = x2 & 0xffc0;
            if (w4 > w5 /* unsigned */) {
                x2 &= -0x40;
                stack_20 = w2;
                __asm("ubfx x1, x2, #0x3, #0xd");
                sub_30f840();
                x0 = stack_38;
                x2 = *(void*)(x0 + 0x38);
                __asm("rbit x2, x2");
                __asm("clz x5, x2");
                w3 = stack_1e;
                w4 = stack_24;
                w2 = stack_20;
                continue;
            } else {
                break;
            }
        }
    }
    *(void*)(x0 + 0x30) = w3;
    x0 = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    w2 = *(void*)(x0 + 0x30);
    w3 = *(void*)(x0 + 0x32);
    x4 = x3;
    x5 = x2;
    if (w4 == w5) {
        x0 = x2;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (w5 > w4 /* unsigned */) {
            sub_365130("ut of memory/gc/scan/globals:bytes/gc/heap/frees:objectsscanstack - bad statusheadTailIndex overflowruntime.main not on ...", 0x16);
            goto label_30f9b4;
        } else {
            goto label_30f898;
        }
    }
label_30f91c:
    x2 += x5;
    __asm("ubfx x6, x2, #0x0, #0x10");
    if (w4 <= w6 /* unsigned */) {
        *(void*)(x0 + 0x30) = w3;
        x0 = x3;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x3 = *(void*)(x0 + 0x38);
        x5 += 1;
        __asm("lsr x3, x3, x5");
        x6 = x2 + 1;
        __asm("csel x3, x3, xzr, lo");
        *(void*)(x0 + 0x38) = x3;
        if ((w6 & 0x3f) == 0) {
            __asm("ubfx x3, x6, #0x0, #0x10");
            if (w3 != w4) {
                stack_20 = w6;
                __asm("ubfx x1, x6, #0x3, #0xd");
                sub_30f840(x0, x1, w2);
                x0 = stack_38;
                w2 = stack_22;
                w6 = stack_20;
            }
        }
        *(void*)(x0 + 0x30) = w6;
        x0 = x2;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

