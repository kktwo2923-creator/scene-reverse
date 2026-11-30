// sub_32d560 at 0x32d560, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32d560()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32d6a8:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_32d5ac:
    x2 = *(void*)(x0 + (x3 << 3));
    __asm("lsr x1, x2, x1");
    __asm("fmov d0, x1");
    __asm("cnt v0.8b, v0.8b");
    __asm("uaddlv h0, v0.8b");
    __asm("fmov x1, d0");
    x2 = x3 + 1;
label_32d650:
    if (x2 < ((uint64_t)x4 >> 6) /* unsigned */) {
label_32d634:
        x3 = *(void*)(x0 + (x2 << 3));
        __asm("fmov d0, x3");
        __asm("cnt v0.8b, v0.8b");
        __asm("uaddlv h0, v0.8b");
        __asm("fmov x3, d0");
        x1 += x3;
        x2 += 1;
        goto label_32d650;
    }
    x2 = *(void*)(x0 + (x5 << 3));
    x3 = x4 & 0x3f;
    x3 += 1;
    x4 = 1;
    __asm("lsl x4, x4, x3");
    __asm("csel x3, x4, xzr, lo");
    x3 -= 1;
    x2 = x3 & x2;
    __asm("fmov d0, x2");
    __asm("cnt v0.8b, v0.8b");
    __asm("uaddlv h0, v0.8b");
    __asm("fmov x2, d0");
    x0 = x1 + x2;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_10 = x30;
    stack_8 = x29;
    if (x2 == 1) {
        x27 = *(void*)(x0);
        __asm("lsr x2, x1, #0x6");
        if (x2 >= 8 /* unsigned */) {
            sub_36bea0();
            goto label_32d634;
        } else {
            x2 = *(void*)(x0 + (x2 << 3));
            __asm("lsr x1, x2, x1");
            x0 = x1 & 1;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    } else {
        x27 = *(void*)(x0);
        __asm("lsr x3, x1, #0x6");
        if (x3 >= 8 /* unsigned */) {
label_32d6a0:
            sub_36bea0();
            goto label_32d6a8;
        } else {
            x4 = x2 + x1;
            x4 -= 1;
            __asm("lsr x5, x4, #0x6");
            if (x5 == ((uint64_t)x1 >> 6)) {
                x3 = *(void*)(x0 + (x3 << 3));
                __asm("lsr x1, x3, x1");
                x3 = 1;
                __asm("lsl x3, x3, x2");
                __asm("csel x2, x3, xzr, lo");
                x2 -= 1;
                x1 = x2 & x1;
                __asm("fmov d0, x1");
                __asm("cnt v0.8b, v0.8b");
                __asm("uaddlv h0, v0.8b");
                __asm("fmov x0, d0");
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                if (x5 >= 8 /* unsigned */) {
                    sub_36bea0();
                    goto label_32d6a0;
                } else {
                    goto label_32d5ac;
                }
            }
        }
    }
}

