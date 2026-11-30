// sub_32c9c0 at 0x32c9c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32c9c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 16;
        if (x17 <= x16 /* unsigned */) {
label_32cc2c:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_32ca58:
    stack_70 = x6;
    stack_68 = x1;
    stack_50 = x8;
    x0 = sub_32f8c0(x8 + (x6 << 3), x8 + (x1 << 3), x2, x3, x4, x5, x6, x7);
    stack_60 = x0;
    stack_38 = x1;
    x2 = stack_50;
    x3 = stack_40;
    x3 = stack_48;
    sub_32f8c0(x2 + (x3 << 3), x2 + (x3 << 3));
    x0 = sub_32f930(x0, x1, stack_60, stack_38);
    if (x0 >= x1 /* unsigned */) {
        x5 = xzr;
    } else {
        x5 = x1 - x0;
    }
    if (x5 == 0) {
        x2 = x1;
        x1 = x0;
    } else {
        stack_60 = x1;
        if (/* AboveEq */ flags) {
            x5 = xzr;
        } else {
            x5 = x1 - x0;
        }
        stack_58 = x0;
        x6 = x0;
        sub_312ec0(x6, x5, stack_b0, "", 14);
        x0 = stack_58;
        x5 = stack_60;
        if (x0 >= x5 /* unsigned */) {
            x2 = xzr;
        } else {
            x2 = x5 - x0;
        }
        if (/* AboveEq */ flags) {
            x3 = xzr;
        } else {
            x3 = x5 - x0;
        }
        x4 = x0;
        w6 = *(uint64_t*)0x6e55b0;
        if (((w6 >> 0) & 1) == 0) {
            x6 += 0xa98;
            while (true) {
                __asm("ldaxr x7, [x6]");
                x7 += x3;
                __asm("stlxr w27, x7, [x6]");
                if (x27 == 0) break;
            }
        } else {
            x6 += 0xa98;
            __asm("ldaddal x3, x7, [x6]");
            x7 += x3;
        }
        sub_313190(x4, x2);
        x0 = stack_68;
        if (x0 != 0) {
            x1 = stack_70;
            x2 = stack_40;
            if (x1 > x2 /* unsigned */) {
label_32cba8:
                x1 = stack_80;
                *(void*)(x1) = x2;
            }
        } else {
            x2 = stack_40;
            goto label_32cba8;
        }
        x1 = stack_48;
        if (x0 >= x1 /* unsigned */) {
            x1 = stack_58;
            x2 = stack_60;
        } else {
            x2 = stack_78;
            *(void*)(x2) = x1;
            x1 = stack_58;
            x2 = stack_60;
        }
    }
    if (/* AboveEq */ flags) {
        x1 = xzr;
    } else {
        x1 = x2 - x1;
    }
    x0 = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_90 = x30;
    stack_8 = x29;
    if ((x1 & 0x3fffff) != 0) {
label_32cc18:
        sub_365130("t stopped (status != _Pgcstop)select on synctest channel from outside bubbleruntime: name offset base pointer out of ran...", 0x2e);
        goto label_32cc2c;
    }
    if ((x2 & 0x3fffff) != 0) {
        goto label_32cc18;
    }
    x27 = *(void*)(x0);
    x4 = x0 + 0x18;
    x5 = x0 + 0x20;
    __asm("lsr x2, x2, #0x16");
    x6 = *(void*)(x4);
    x7 = *(void*)(x5);
    x8 = *(uint64_t*)0x6e5748;
    x9 = xzr - ((uint64_t)x8 >> 3);
    x2 += ((uint64_t)x8 >> 3);
    x2 -= 1;
    x2 &= x9;
    x8 = x9 & ((uint64_t)x1 >> 22);
    __asm("csel x2, x6, x2, hi");
    if (x7 == 0) {
label_32ca48:
        x1 = x7;
        x7 = x8;
    } else {
        if (x7 >= x8 /* unsigned */) {
            goto label_32ca48;
        } else {
            x1 = x7;
        }
    }
    x8 = *(void*)(x0)[0]; x9 = *(void*)(x0)[1];
    if (x9 == 0) {
        sub_36bea0();
        goto label_32cc18;
    }
    goto label_32ca58;
}

