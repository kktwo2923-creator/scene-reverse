// sub_31fd00 at 0x31fd00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31fd00()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, x4, w5);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            w5 = stack_30;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    __asm("scvtf d0, x2");
    __asm("fmov d1, #0.25");
    __asm("fmul d2, d0, d1");
    __asm("fmov d3, #0.5");
    __asm("fmadd d3, d1, d0, d3");
    __asm("fcvtzs x4, d3");
    __asm("scvtf d3, x4");
    __asm("fdiv d4, d3, d2");
    __asm("fmov d5, #1.0");
    __asm("fsub d4, d4, d5");
    x5 = x0 + 0xa0;
    x6 = x0 + 0xa8;
    x7 = x0 + 0xb0;
    x8 = x0 + 0xb8;
    x9 = x0 + 0xc0;
    x10 = x0 + 0xc8;
    x11 = x0 + 0xd0;
    x12 = x0 + 0xd8;
    x13 = x0 + 0x68;
    *(void*)(x5) = xzr;
    *(void*)(x6) = xzr;
    *(void*)(x7) = xzr;
    *(void*)(x8) = xzr;
    *(void*)(x9) = xzr;
    *(void*)(x10) = xzr;
    *(void*)(x11) = xzr;
    *(void*)(x12) = xzr;
    *(void*)(x0 + 0xe0) = x1;
    x5 = *(void*)(x13);
    *(void*)(x0 + 0x58) = x5;
    0 = *(uint64_t*)0xf04d0;
    __asm("fcmp d4, d5");
    if (0 < 0) {
label_31fdd0:
        __asm("fcmp d2, d3");
        __asm("cset x5, mi");
        x4 -= x5;
        __asm("scvtf d2, x4");
        __asm("fnmsub d1, d1, d0, d2");
        __asm("fdiv d0, d1, d0");
        *(void*)(x0 + 0x108) = 0;
    } else {
        0 = *(uint64_t*)0xeff48;
        __asm("fcmp d5, d4");
        if (0 >= 0) {
            __asm("fmov d0, xzr");
            *(void*)(x0 + 0x108) = 0;
        } else {
            goto label_31fdd0;
        }
    }
    x5 = *(uint64_t*)0x6e60c8;
    if (w5 <= 0) {
        x1 = x2;
        x2 = x4;
    } else {
        __asm("fmov d0, xzr");
        *(void*)(x0 + 0x108) = 0;
        x1 = x2;
    }
    x27 += 0x6d0;
    x4 = *(void*)(x27)[0]; x5 = *(void*)(x27)[1];
    x6 = xzr;
    while (true) {
        if (x6 < x5) {
            x7 = *(void*)(x4 + (x6 << 3));
            x27 = *(void*)(x7);
            *(void*)(x7 + 0x1228) = xzr;
            x8 = 0x1230;
            x7 += x8;
            *(void*)(x7) = xzr;
            x6 += 1;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_38 = x0;
    stack_18 = x2;
    if (x3 != 1) {
        x1 -= x2;
        sub_321470();
    } else {
        if (x2 <= 0) {
            sub_321470(x0, 1);
        } else {
            sub_321470(x0, xzr);
        }
    }
    x0 = stack_38;
    x1 = x0 + 0xe8;
    x2 = stack_18;
    sub_31ff30(x0, x1, x2);
    x1 = *(uint64_t*)0x6e60c0;
    if (w1 > 0) {
        x0 = stack_38;
        x1 = x0 + 0xf8;
        sub_320db0(x0, x1);
        x1 = stack_20;
        x1 = *(void*)(x1);
        x1 += 0x9d0;
        x1 = *(uint64_t*)0x6e69d0;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

