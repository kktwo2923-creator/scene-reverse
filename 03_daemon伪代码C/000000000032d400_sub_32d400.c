// sub_32d400 at 0x32d400, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32d400()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32d538:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_32d46c:
    x3 = x5 - ((uint64_t)x1 >> 6);
    x2 = x0 + (x2 << 3);
    x3 -= 1;
    if (x3 != 0) {
        stack_38 = x0;
        __asm("lsl x1, x3, #0x3");
        sub_36bf00(x2, x1, x2, x3, x4, x5);
        x0 = stack_38;
        x4 = stack_18;
        x5 = stack_20;
    }
    x1 = *(void*)(x0 + (x5 << 3));
    x2 = x4 & 0x3f;
    x2 += 1;
    x3 = 1;
    __asm("lsl x3, x3, x2");
    __asm("csel x2, x3, xzr, lo");
    x2 = xzr - x2;
    x1 = x2 & x1;
    *(void*)(x0 + (x5 << 3)) = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    __asm("lsr x3, x1, #0x6");
    if (x3 >= 8 /* unsigned */) {
label_32d530:
        sub_36bea0();
        goto label_32d538;
    }
    if (x2 == 1) {
        x2 = *(void*)(x0 + (x3 << 3));
        x4 = 1;
        __asm("lsl x1, x4, x1");
        __asm("bic x1, x2, x1");
        *(void*)(x0 + (x3 << 3)) = x1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x4 = x2 + x1;
        x4 -= 1;
        __asm("lsr x5, x4, #0x6");
        if (x5 == ((uint64_t)x1 >> 6)) {
            x4 = *(void*)(x0 + (x3 << 3));
            x5 = 1;
            __asm("lsl x5, x5, x2");
            __asm("csel x2, x5, xzr, lo");
            x2 -= 1;
            __asm("lsl x1, x2, x1");
            __asm("bic x1, x4, x1");
            *(void*)(x0 + (x3 << 3)) = x1;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            if (x5 >= 8 /* unsigned */) {
label_32d52c:
                sub_36bea0();
                goto label_32d530;
            } else {
                x2 = *(void*)(x0 + (x3 << 3));
                x6 = -1;
                __asm("lsl x6, x6, x1");
                __asm("bic x2, x2, x6");
                *(void*)(x0 + (x3 << 3)) = x2;
                x2 = x3 + 1;
                if (x2 > ((uint64_t)x4 >> 6) /* unsigned */) {
                    sub_36bea0();
                    goto label_32d52c;
                } else {
                    goto label_32d46c;
                }
            }
        }
    }
}

